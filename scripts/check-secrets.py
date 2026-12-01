"""Reject Google API-key and Telegram bot-token literals without printing values."""

import argparse
import re
import subprocess
import sys
import zipfile
from collections.abc import Sequence
from pathlib import Path

RULES = {
    "Google API key": re.compile(rb"AIza[0-9A-Za-z_-]{35}(?![0-9A-Za-z_-])"),
    "Telegram bot token": re.compile(
        rb"(?<![0-9A-Za-z_])[0-9]{6,15}:[A-Za-z0-9_-]{35}(?![A-Za-z0-9_-])"
    ),
}


class Options(argparse.Namespace):
    root: Path
    artifact: list[Path]


def findings(data: bytes, label: str) -> list[str]:
    return [
        f"{label}:{data[: match.start()].count(b'\n') + 1}: {kind} literal"
        for kind, pattern in RULES.items()
        for match in pattern.finditer(data)
    ]


def scan_artifact(path: Path) -> list[str]:
    if not zipfile.is_zipfile(path):
        return findings(path.read_bytes(), str(path))
    problems: list[str] = []
    with zipfile.ZipFile(path) as archive:
        for entry in archive.infolist():
            if not entry.is_dir():
                problems.extend(
                    findings(archive.read(entry), f"{path.name}!{entry.filename}")
                )
    return problems


def main(argv: Sequence[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--root", type=Path, default=Path(__file__).resolve().parents[1]
    )
    parser.add_argument("--artifact", action="append", type=Path, default=[])
    args = parser.parse_args(argv, namespace=Options())
    root = args.root.resolve()
    paths = subprocess.check_output(
        [
            "git",
            "-C",
            str(root),
            "ls-files",
            "--cached",
            "--others",
            "--exclude-standard",
            "-z",
        ]
    )
    problems: list[str] = []
    checked = 0
    for raw in sorted(set(paths.split(b"\0")) - {b""}):
        relative = Path(raw.decode("utf-8", errors="surrogateescape"))
        path = root / relative
        if path.is_file() and not path.is_symlink():
            problems.extend(findings(path.read_bytes(), str(relative)))
            checked += 1
    for artifact in args.artifact:
        problems.extend(scan_artifact(artifact))
    if problems:
        print("\n".join(problems), file=sys.stderr)
        return 1
    print(
        f"Checked {checked} source files and {len(args.artifact)} artifact(s): "
        "no Google API-key or Telegram bot-token literals."
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
