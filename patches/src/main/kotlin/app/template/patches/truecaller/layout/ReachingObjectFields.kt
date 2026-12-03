/* Copyright2026 Rebel6969. https://github.com/rebel6969/morphe-patches */
package app.template.patches.truecaller.layout

import app.morphe.patcher.patch.PatchException
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.BuilderInstruction
import com.android.tools.smali.dexlib2.builder.BuilderOffsetInstruction
import com.android.tools.smali.dexlib2.builder.BuilderSwitchPayload
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference

/** Resolve object copies across every incoming branch; unknown or mixed origins fail the caller. */
internal fun List<BuilderInstruction>.reachingObjectFields(before: Int, register: Int): Set<FieldReference?> {
    val predecessors = Array(size) { mutableSetOf<Int>() }
    fun edge(from: Int, to: Int) { if (to in indices) predecessors[to] += from }
    forEachIndexed { index, instruction ->
        when {
            instruction is BuilderSwitchPayload -> Unit
            instruction.opcode in setOf(Opcode.PACKED_SWITCH, Opcode.SPARSE_SWITCH) -> {
                val payload = this[(instruction as BuilderOffsetInstruction).target.location.index] as? BuilderSwitchPayload
                    ?: throw PatchException("Invalid switch payload in important-senders builder")
                payload.switchElements.forEach { edge(index, it.target.location.index) }
                edge(index, index + 1)
            }
            instruction is BuilderOffsetInstruction -> {
                edge(index, instruction.target.location.index)
                if (instruction.opcode.name.startsWith("if-")) edge(index, index + 1)
            }
            instruction.opcode.name.startsWith("return") || instruction.opcode == Opcode.THROW -> Unit
            else -> edge(index, index + 1)
        }
    }
    val pending = ArrayDeque<Pair<Int, Int>>()
    predecessors[before].forEach { pending.add(it to register) }
    val visited = mutableSetOf<Pair<Int, Int>>()
    val fields = mutableSetOf<FieldReference?>()
    while (pending.isNotEmpty()) {
        val state = pending.removeFirst()
        if (!visited.add(state)) continue
        val (index, tracked) = state
        val instruction = this[index]
        var source = tracked
        val writes = instruction.opcode.setsRegister() && (instruction as? OneRegisterInstruction)?.registerA == tracked
        if (writes && instruction.opcode != Opcode.CHECK_CAST) {
            if (instruction.opcode in setOf(Opcode.MOVE_OBJECT, Opcode.MOVE_OBJECT_FROM16, Opcode.MOVE_OBJECT_16)) {
                source = (instruction as TwoRegisterInstruction).registerB
            } else {
                fields += if (instruction.opcode == Opcode.IGET_OBJECT)
                    (instruction as ReferenceInstruction).reference as? FieldReference else null
                continue
            }
        }
        if (predecessors[index].isEmpty()) fields += null
        predecessors[index].forEach { pending.add(it to source) }
    }
    return fields
}
