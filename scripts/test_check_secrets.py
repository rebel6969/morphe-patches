"""Behavioral controls for source and compiled-artifact credential scanning."""

import importlib.util
import subprocess
import tempfile
import unittest
import zipfile
from pathlib import Path
from typing import Protocol, cast


class Scanner(Protocol):
    def findings(self, data: bytes, label: str) -> list[str]: ...

    def scan_artifact(self, path: Path) -> list[str]: ...


SCRIPT = Path(__file__).with_name("check-secrets.py")
SPEC = importlib.util.spec_from_file_location("check_secrets", SCRIPT)
if SPEC is None or SPEC.loader is None:
    raise RuntimeError("Cannot load the secret scanner")
MODULE = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(MODULE)
SCANNER = cast(Scanner, MODULE)


class SecretScannerTest(unittest.TestCase):
    def test_google_literal_is_reported_without_echoing_it(self) -> None:
        token = b"AIza" + b"A" * 35
        result = SCANNER.findings(b"first\n" + token, "source.java")
        self.assertEqual(result, ["source.java:2: Google API key literal"])
        self.assertNotIn(token.decode(), str(result))

    def test_telegram_token_ending_in_hyphen_is_detected(self) -> None:
        token = b"123456:" + b"A" * 34 + b"-"
        self.assertEqual(
            SCANNER.findings(b'"' + token + b'"', "test.java"),
            ["test.java:1: Telegram bot token literal"],
        )

    def test_short_values_and_runtime_fixture_construction_are_safe(self) -> None:
        self.assertEqual(
            SCANNER.findings(b'"123:short"; "AIza" + "A".repeat(35)', "fixture"), []
        )

    def test_compiled_dex_in_bundle_is_scanned(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "patches.mpp"
            with zipfile.ZipFile(path, "w") as archive:
                archive.writestr(
                    "extensions/shared.mpe", b"dex\n" + b"AIza" + b"B" * 35
                )
            self.assertEqual(
                SCANNER.scan_artifact(path),
                ["patches.mpp!extensions/shared.mpe:2: Google API key literal"],
            )

    def test_cli_fails_on_untracked_source_without_printing_value(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            subprocess.run(["git", "init", "-q", str(root)], check=True)
            token = b"123456:" + b"Z" * 35
            (root / "example.txt").write_bytes(token)
            result = subprocess.run(
                ["/usr/bin/python3", "-I", "-B", str(SCRIPT), "--root", str(root)],
                capture_output=True,
                check=False,
            )
            self.assertEqual(result.returncode, 1)
            self.assertIn(b"example.txt:1: Telegram bot token literal", result.stderr)
            self.assertNotIn(token, result.stdout + result.stderr)


if __name__ == "__main__":
    unittest.main()
