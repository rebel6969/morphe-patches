/* Copyright 2026 Rebel6969 contributors. GPL-3.0.
 * https://github.com/rebel6969/morphe-patches
 */
import com.android.tools.smali.dexlib2.Opcode;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.instruction.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/** Checks the actual 22740 APK's Premium changes, including anonymous and other-user behavior. */
public class PlusPremiumCheck {
    static void require(boolean ok, String message) {
        if (!ok) throw new IllegalStateException(message);
    }

    static Method method(Map<String, ClassDef> classes, String owner, String name) {
        var found = new ArrayList<Method>();
        for (var m : classes.get(owner).getMethods()) if (m.getName().equals(name)) found.add(m);
        require(found.size() == 1, "Missing or ambiguous " + owner + "->" + name);
        return found.getFirst();
    }

    static List<Instruction> body(Method method) {
        var result = new ArrayList<Instruction>();
        method.getImplementation().getInstructions().forEach(result::add);
        return result;
    }

    static List<Integer> registers(Instruction i) {
        if (i instanceof FiveRegisterInstruction r)
            return List.of(r.getRegisterC(), r.getRegisterD(), r.getRegisterE(), r.getRegisterF(), r.getRegisterG()).subList(0, r.getRegisterCount());
        if (i instanceof RegisterRangeInstruction r) {
            var values = new ArrayList<Integer>();
            for (int n = 0; n < r.getRegisterCount(); n++) values.add(r.getStartRegister() + n);
            return values;
        }
        if (i instanceof ThreeRegisterInstruction r) return List.of(r.getRegisterA(), r.getRegisterB(), r.getRegisterC());
        if (i instanceof TwoRegisterInstruction r) return List.of(r.getRegisterA(), r.getRegisterB());
        if (i instanceof OneRegisterInstruction r) return List.of(r.getRegisterA());
        return List.of();
    }

    static List<String> normalized(Method method, int skip) {
        var code = body(method);
        var indices = new HashMap<Integer, Integer>();
        int address = 0;
        for (int n = 0; n < code.size(); n++) { indices.put(address, n); address += code.get(n).getCodeUnits(); }
        indices.put(address, code.size());
        var lines = new ArrayList<String>();
        address = 0;
        for (int n = 0; n < code.size(); n++) {
            var i = code.get(n);
            String opcode = i.getOpcode().name().replace("CONST_STRING_JUMBO", "CONST_STRING");
            if (n >= skip) lines.add(opcode + " " + registers(i) +
                (i instanceof ReferenceInstruction r ? " " + r.getReference() : "") +
                (i instanceof NarrowLiteralInstruction r ? " #" + r.getNarrowLiteral() : "") +
                (i instanceof OffsetInstruction r ? " ->" + (indices.get(address + r.getCodeOffset()) - skip) : ""));
            address += i.getCodeUnits();
        }
        return lines;
    }

    public static void main(String[] args) throws Exception {
        var before = NameTable.load(args[0]);
        var after = NameTable.load(args[1]);
        String config = "Lorg/telegram/messenger/e50;", controller = "Lorg/telegram/messenger/br;";
        var oldGetter = method(before, config, "t");
        var newGetter = method(after, config, "t");
        var oldCode = normalized(oldGetter, 0);
        var newCode = normalized(newGetter, 0);
        require(oldCode.size() == newCode.size(), "Account getter unexpectedly changed length");
        for (int n = 0; n < oldCode.size(); n++) if (n != 4)
            require(oldCode.get(n).equals(newCode.get(n)), "Account getter changed outside its Premium read at " + n);
        var flag = body(newGetter).get(4);
        require(flag.getOpcode() == Opcode.CONST_16 && ((NarrowLiteralInstruction) flag).getNarrowLiteral() == 1 &&
            registers(flag).getFirst().equals(registers(body(oldGetter).get(4)).getFirst()), "Configured account Premium flag is not true");
        require(normalized(method(before, config, "q"), 0).equals(normalized(method(after, config, "q"), 0)), "Native account scan changed");
        require(normalized(method(before, config, "<clinit>"), 0).equals(normalized(method(after, config, "<clinit>"), 0)), "Account allocation changed");
        var oldUser = method(before, controller, "V2");
        var newUser = method(after, controller, "V2");
        var userBody = body(newUser);
        require(userBody.size() == body(oldUser).size() + 5, "Unexpected own-user guard length");
        require(normalized(oldUser, 0).equals(normalized(newUser, 5)), "Other users' stock Premium logic changed");
        var userLines = normalized(newUser, 0);
        int userRegister = newUser.getImplementation().getRegisterCount() - 1;
        require(userBody.get(0).getOpcode() == Opcode.IF_EQZ && userLines.get(0).endsWith(" ->5") &&
            registers(userBody.get(0)).equals(List.of(userRegister)) &&
            userBody.get(1).getOpcode() == Opcode.IGET_BOOLEAN && userLines.get(1).contains("TLRPC$User;->self:Z") &&
            registers(userBody.get(1)).equals(List.of(0, userRegister)) &&
            userBody.get(2).getOpcode() == Opcode.IF_EQZ && userLines.get(2).endsWith(" ->5") &&
            registers(userBody.get(2)).equals(List.of(0)) &&
            ((NarrowLiteralInstruction) userBody.get(3)).getNarrowLiteral() == 1 && registers(userBody.get(3)).equals(List.of(0)) &&
            userBody.get(4).getOpcode() == Opcode.RETURN && registers(userBody.get(4)).equals(List.of(0)),
            "Own-user guard no longer delegates null and other users to stock logic");
        var result = new LinkedHashMap<String, Object>();
        result.put("passed", true);
        result.put("target_version_code", 22740);
        result.put("anonymous_account_guard_preserved", true);
        result.put("configured_account_premium_read_true", true);
        result.put("native_account_scan_unchanged", true);
        result.put("native_account_allocation_unchanged", true);
        result.put("other_users_stock_premium_logic_preserved", true);
        var rows = result.entrySet().stream().map(entry -> "  \"" + entry.getKey() + "\": " + entry.getValue()).toList();
        Files.writeString(Path.of(args[2]), "{\n" + String.join(",\n", rows) + "\n}\n");
        System.out.println("Plus Premium verification passed: anonymous guard, account scan/allocation and other-user logic preserved");
    }
}
