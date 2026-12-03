/* Copyright2026 Rebel6969. https://github.com/rebel6969/morphe-patches */
package app.morphe

import com.google.gson.JsonParser
import java.io.File
import org.junit.Assert.*
import org.junit.Test
import app.template.patches.truecaller.layout.reachingObjectFields
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.MethodImplementationBuilder
import com.android.tools.smali.dexlib2.builder.BuilderInstruction
import com.android.tools.smali.dexlib2.builder.instruction.*
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableFieldReference

class TruecallerContractsTest {
    @Test fun `Truecaller defaults preserve SMS onboarding and every directory entry is accounted for`() {
        val catalog = JsonParser.parseString(File(RepoFiles.root,"patches-list.json").readText()).asJsonObject.getAsJsonArray("patches")
        val rows = catalog.map { it.asJsonObject }.filter { it["compatiblePackages"]?.takeUnless { it.isJsonNull }?.asJsonObject?.has("com.truecaller") == true }
        val ledger = JsonParser.parseString(File(RepoFiles.root,"docs/truecaller-provider-coverage.json").readText()).asJsonObject
        assertEquals(40,rows.size)
        assertEquals(35,rows.count { it["use"].asBoolean })
        assertEquals(ledger.getAsJsonObject("selection_exclusions").keySet(),rows.filter { !it["use"].asBoolean }.map { it["name"].asString }.toSet())
        val names = rows.map { it["name"].asString }.toSet()
        assertEquals(rows.size,names.size)
        assertTrue("Use SMS for verification codes" in rows.filter { it["use"].asBoolean }.map { it["name"].asString })
        val entries = ledger.getAsJsonArray("entries")
        assertEquals(67,entries.size())
        val mapped = mutableSetOf<String>()
        entries.forEach { raw ->
            val entry = raw.asJsonObject
            if (entry["status"].asString == "unavailable_on_latest") assertTrue(entry["reason"].asString.length > 50)
            else {
                val targets = entry.getAsJsonArray("canonical_patches").map { it.asString }
                assertTrue(names.containsAll(targets));mapped.addAll(targets)
            }
        }
        assertEquals(names,mapped)
        rows.forEach { assertEquals(listOf("26.48.6"),it.getAsJsonObject("compatiblePackages").getAsJsonArray("com.truecaller").map { it.asString }) }
    }

    private val first = ImmutableFieldReference("LState;","senders","Ljava/util/List;")
    private val second = ImmutableFieldReference("LState;","other","Ljava/util/List;")
    private fun branchOrigins(alternateField: Boolean, unknown: Boolean = false) = MethodImplementationBuilder(4).run {
        addInstruction(BuilderInstruction21t(Opcode.IF_EQZ,0,getLabel("alternate")))
        addInstruction(BuilderInstruction22c(Opcode.IGET_OBJECT,1,0,first))
        addInstruction(BuilderInstruction10t(Opcode.GOTO,getLabel("join")))
        addLabel("alternate")
        if (unknown) addInstruction(BuilderInstruction11n(Opcode.CONST_4,1,0))
        else addInstruction(BuilderInstruction22c(Opcode.IGET_OBJECT,1,0,if (alternateField) second else first))
        addLabel("join")
        addInstruction(BuilderInstruction12x(Opcode.MOVE_OBJECT,2,1))
        addInstruction(BuilderInstruction10x(Opcode.RETURN_VOID))
        methodImplementation.instructions.map { it as BuilderInstruction }.toList().let { it.reachingObjectFields(it.lastIndex,2) }
    }
    @Test fun `copy at branch join resolves the same field on both paths`() { assertEquals(setOf(first),branchOrigins(false)) }
    @Test fun `mixed fields cannot pass the important senders guard`() { assertEquals(setOf(first,second),branchOrigins(true)) }
    @Test fun `constant input is retained as unknown rather than silently accepted`() { assertEquals(setOf(first,null),branchOrigins(false,true)) }
}
