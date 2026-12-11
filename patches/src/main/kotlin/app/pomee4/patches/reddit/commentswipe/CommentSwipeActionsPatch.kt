/*
 * Copyright 2026 Morphe.
 * https://github.com/MorpheApp/morphe-patches
 *
 * See the included NOTICE file for GPLv3 Section 7 terms that apply to Morphe contributions.
 */

package app.pomee4.patches.reddit.commentswipe

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.patch.classDefBy
import app.morphe.patcher.patch.classDefByOrNull
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.BytecodePatchContext
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.resourcePatch
import app.pomee4.patches.reddit.shared.Constants.COMPATIBILITY_REDDIT
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.RegisterRangeInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import com.android.tools.smali.dexlib2.iface.reference.TypeReference
import org.w3c.dom.Element

private const val EXTENSION_CLASS =
    "Lapp/pomee4/extension/commentswipe/CommentSwipeActionsPatch;"

private const val VOTE_DIRECTION = "Lcom/reddit/domain/model/vote/VoteDirection;"
private const val SHARE_SOURCE = "Lcom/reddit/comments/events/OnClickShareEvent\$Source;"

private const val SETTINGS_ACTIVITY = "app.pomee4.extension.commentswipe.SettingsActivity"

/**
 * Declares the settings screen of the extension in the manifest.
 */
private val settingsActivityPatch = resourcePatch {
    execute {
        document("AndroidManifest.xml").use { document ->
            val application = document.getElementsByTagName("application").item(0) as Element
            application.appendChild(
                document.createElement("activity").apply {
                    setAttribute("android:name", SETTINGS_ACTIVITY)
                    setAttribute("android:exported", "false")
                    setAttribute("android:label", "Comment swipe actions")
                }
            )
        }
    }
}

@Suppress("unused")
val commentSwipeActionsPatch = bytecodePatch(
    name = "Swipe actions",
    description = "Adds swipe actions to comments and posts: swipe left or right to vote, save, " +
        "reply, hide, share, collapse and more. Each direction has a first and a second action, picked by " +
        "how far it is swiped. Posts swipe in feeds, subreddits, profiles, saved posts and history. " +
        "Settings: Reddit settings, General, Swipe actions."
) {
    compatibleWith(COMPATIBILITY_REDDIT)

    dependsOn(settingsActivityPatch, settingsRowPatch, postSwipePatch)

    // The extension is added by settingsRowPatch.

    execute {
        // Watch the window's touch events, to take over a sideways swipe on a comment.
        RedditActivityOnCreateFingerprint.method.addInstruction(
            0,
            "invoke-static/range { p0 .. p0 }, $EXTENSION_CLASS->onActivityCreated(Landroid/app/Activity;)V"
        )

        // The comment row's touch scope, which has its size, and the row's callbacks,
        // which have the comment id and the event sink.
        if (classDefByOrNull(
                "Lcom/reddit/comments/elements/usercomment/composables/UserCommentElement\$commentGestureHandling\$1\$3;"
            ) != null
        ) {
            CommentGestureHandlerFingerprint.method.addInstruction(
                0,
                "invoke-static { p0, p1 }, $EXTENSION_CLASS->" +
                    "onCommentGestureScope(Ljava/lang/Object;Ljava/lang/Object;)V"
            )

            // Where in the comment the finger went down.
            CommentPressFingerprint.method.addInstruction(
                0,
                "invoke-static { p0, p2, p3 }, $EXTENSION_CLASS->onCommentPress(Ljava/lang/Object;J)V"
            )
        } else {
            hookCommentGesturesViaTapDetector()
        }

        // Comments, for their saved state and author.
        CommentConstructorFingerprint.method.apply {
            instructions.withIndex()
                .filter { it.value.opcode == Opcode.RETURN_VOID }
                .map { it.index }
                .reversed()
                .forEach { index ->
                    addInstruction(
                        index,
                        "invoke-static { p0 }, $EXTENSION_CLASS->" +
                            "onCommentCreated(Ljava/lang/Object;)V"
                    )
                }
        }

        // Event factories, so the extension can send the events the comment buttons send.
        fillEventFactory(
            "createVoteEvent",
            VoteEventFingerprint,
            listOf(VOTE_DIRECTION, "Ljava/lang/String;")
        ) { event, constructor ->
            """
                if-eqz p0, :downvote
                sget-object p0, $VOTE_DIRECTION->UP:$VOTE_DIRECTION
                goto :create
                :downvote
                sget-object p0, $VOTE_DIRECTION->DOWN:$VOTE_DIRECTION
                :create
                new-instance p2, $event
                invoke-direct { p2, p0, p1 }, $constructor
                return-object p2
            """
        }

        mapOf(
            "createReplyEvent" to ReplyEventFingerprint,
            "createSaveEvent" to SaveEventFingerprint,
            "createUnsaveEvent" to UnsaveEventFingerprint,
            "createCollapseEvent" to CollapseThreadEventFingerprint,
            "createOverflowEvent" to OverflowMenuEventFingerprint,
            "createToggleCollapseEvent" to ClickCommentEventFingerprint,
        ).forEach { (factory, fingerprint) ->
            fillEventFactory(factory, fingerprint, listOf("Ljava/lang/String;")) { event, constructor ->
                """
                    new-instance p1, $event
                    invoke-direct { p1, p0 }, $constructor
                    return-object p1
                """
            }
        }

        // The same event the Share button of a comment sends.
        fillEventFactory(
            "createShareEvent",
            ShareEventFingerprint,
            listOf("I", "Ljava/lang/String;", SHARE_SOURCE)
        ) { event, constructor ->
            """
                new-instance p3, $event
                const/4 p1, -0x1
                sget-object p2, $SHARE_SOURCE->CommentActionBar:$SHARE_SOURCE
                invoke-direct { p3, p1, p0, p2 }, $constructor
                return-object p3
            """
        }
    }
}

/**
 * Replaces the body of an event factory of the extension with one that creates the event.
 * The factories have no local registers, so the smali uses only parameter registers.
 *
 * @param smali Smali creating the event, given the event type and its constructor.
 */
private fun BytecodePatchContext.fillEventFactory(
    factoryName: String,
    eventFingerprint: Fingerprint,
    constructorParameters: List<String>,
    smali: (event: String, constructor: String) -> String,
) {
    val eventClass = eventFingerprint.originalClassDef
    val constructor = eventClass.methods.firstOrNull { method ->
        method.name == "<init>" && method.parameterTypes.map { it.toString() } == constructorParameters
    } ?: throw PatchException("No constructor ${constructorParameters.joinToString("")} in ${eventClass.type}")

    val constructorReference = "${eventClass.type}-><init>(${constructorParameters.joinToString("")})V"

    Fingerprint(
        definingClass = EXTENSION_CLASS,
        name = factoryName,
    ).method.addInstructions(0, smali(eventClass.type, constructorReference))
}

/**
 * Reddit 2026.50.0+ removed the dedicated comment onPress coroutine and passes a merged
 * PointerInputEventHandler to detectTapGestures with NoPressGesture. Track comment handlers
 * where comment_layout binds pointerInput and read down.position from TapGestureDetectorKt.
 */
private fun hookCommentGesturesViaTapDetector() {
    val pointerInputHandlerInterface = "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;"
    val commentLayoutClass = classDefBy { classDef ->
        classDef.type.startsWith("Lcom/reddit/comments/elements/usercomment/composables/") &&
            classDef.methods.any { method ->
                val insns = method.implementation?.instructions ?: return@any false
                insns.any {
                    it.opcode == Opcode.CONST_STRING &&
                        ((it as ReferenceInstruction).reference as StringReference).string == "comment_layout"
                } && insns.any {
                    (it.opcode == Opcode.INVOKE_STATIC || it.opcode == Opcode.INVOKE_STATIC_RANGE) &&
                        ((it as ReferenceInstruction).reference as MethodReference).let { ref ->
                            ref.parameterTypes.size == 3 &&
                                ref.parameterTypes[1].toString() == "Ljava/lang/Object;" &&
                                ref.parameterTypes[2].toString() == pointerInputHandlerInterface
                        }
                }
            }
    }
    val commentLayoutMethod = mutableClassDefBy(commentLayoutClass.type).methods.single { method ->
        val insns = method.implementation?.instructions ?: return@single false
        insns.any {
            it.opcode == Opcode.CONST_STRING &&
                ((it as ReferenceInstruction).reference as StringReference).string == "comment_layout"
        }
    }
    val layoutInstructions = commentLayoutMethod.implementation!!.instructions.toList()
    val pointerInputIndex = layoutInstructions.indexOfFirst {
        (it.opcode == Opcode.INVOKE_STATIC || it.opcode == Opcode.INVOKE_STATIC_RANGE) &&
            ((it as ReferenceInstruction).reference as MethodReference).let { ref ->
                ref.parameterTypes.size == 3 &&
                    ref.parameterTypes[1].toString() == "Ljava/lang/Object;" &&
                    ref.parameterTypes[2].toString() == pointerInputHandlerInterface
            }
    }
    if (pointerInputIndex < 0) {
        throw PatchException("No pointerInput call in ${commentLayoutClass.type}")
    }
    val handlerReg = when (val call = layoutInstructions[pointerInputIndex]) {
        is FiveRegisterInstruction -> call.registerE
        is RegisterRangeInstruction -> call.startRegister + 2
        else -> throw PatchException("Unexpected pointerInput call format: ${call.opcode}")
    }
    val handlerType = (pointerInputIndex - 1 downTo 0).firstNotNullOfOrNull { idx ->
        val ins = layoutInstructions[idx]
        if (ins.opcode == Opcode.NEW_INSTANCE && (ins as OneRegisterInstruction).registerA == handlerReg) {
            ((ins as ReferenceInstruction).reference as TypeReference).type
        } else {
            null
        }
    } ?: throw PatchException("Could not resolve PointerInputEventHandler type for v$handlerReg")

    if (pointerInputHandlerInterface !in classDefBy(handlerType).interfaces) {
        throw PatchException("Resolved $handlerType does not implement $pointerInputHandlerInterface")
    }

    val createdCall = if (handlerReg <= 15) {
        "invoke-static { v$handlerReg }, $EXTENSION_CLASS->onCommentGestureHandlerCreated(Ljava/lang/Object;)V"
    } else {
        "invoke-static/range { v$handlerReg .. v$handlerReg }, $EXTENSION_CLASS->onCommentGestureHandlerCreated(Ljava/lang/Object;)V"
    }
    commentLayoutMethod.addInstruction(pointerInputIndex, createdCall)

    val handlerInvoke = mutableClassDefBy(handlerType).methods.single {
        it.name == "invoke" && it.parameterTypes.size == 2 && it.returnType == "Ljava/lang/Object;"
    }
    handlerInvoke.addInstruction(
        0,
        "invoke-static/range { p0 .. p1 }, $EXTENSION_CLASS->onCommentGestureScope(Ljava/lang/Object;Ljava/lang/Object;)V"
    )

    val resetJobClass = "Landroidx/compose/foundation/gestures/TapGestureDetectorKt\$processTapGesture\$resetJob\$1;"
    val tapDetectorClass = classDefBy { classDef ->
        classDef.type.startsWith("Landroidx/compose/foundation/gestures/") &&
            classDef.type != resetJobClass &&
            classDef.methods.any { method ->
                method.implementation?.instructions?.any {
                    it.opcode == Opcode.NEW_INSTANCE &&
                        ((it as ReferenceInstruction).reference as TypeReference).type == resetJobClass
                } == true
            }
    }
    val processTapMethod = mutableClassDefBy(tapDetectorClass.type).methods.single { method ->
        method.implementation?.instructions?.any {
            it.opcode == Opcode.NEW_INSTANCE &&
                ((it as ReferenceInstruction).reference as TypeReference).type == resetJobClass
        } == true
    }
    val tapInstructions = processTapMethod.implementation!!.instructions.toList()
    val resetJobInitIndex = tapInstructions.indexOfFirst {
        (it.opcode == Opcode.INVOKE_DIRECT || it.opcode == Opcode.INVOKE_DIRECT_RANGE) &&
            ((it as ReferenceInstruction).reference as MethodReference).let { ref ->
                ref.definingClass == resetJobClass && ref.name == "<init>" && ref.parameterTypes.size == 2
            }
    }
    if (resetJobInitIndex < 0) {
        throw PatchException("No resetJob <init> in ${tapDetectorClass.type}->${processTapMethod.name}")
    }
    val resetJobCall = tapInstructions[resetJobInitIndex]
    val resetJobRef = (resetJobCall as ReferenceInstruction).reference as MethodReference
    val pressScopeType = resetJobRef.parameterTypes[0].toString()
    val pressScopeReg = when (resetJobCall) {
        is FiveRegisterInstruction -> resetJobCall.registerD
        is RegisterRangeInstruction -> resetJobCall.startRegister + 1
        else -> throw PatchException("Unexpected resetJob init format: ${resetJobCall.opcode}")
    }

    val consumeIndex = (resetJobInitIndex - 1 downTo 0).firstOrNull { idx ->
        val ins = tapInstructions[idx]
        (ins.opcode == Opcode.INVOKE_VIRTUAL || ins.opcode == Opcode.INVOKE_VIRTUAL_RANGE) &&
            ((ins as ReferenceInstruction).reference as MethodReference).let { ref ->
                ref.parameterTypes.isEmpty() && ref.returnType == "V"
            }
    } ?: throw PatchException("No PointerInputChange.consume() call before resetJob init")
    val consumeCall = tapInstructions[consumeIndex]
    val pointerChangeType = ((consumeCall as ReferenceInstruction).reference as MethodReference).definingClass
    val downReg = when (consumeCall) {
        is FiveRegisterInstruction -> consumeCall.registerC
        is RegisterRangeInstruction -> consumeCall.startRegister
        else -> throw PatchException("Unexpected consume call format: ${consumeCall.opcode}")
    }
    if (pressScopeReg > 15 || downReg > 15) {
        throw PatchException("Registers out of 4-bit range in processTapGesture: pressScope=v$pressScopeReg down=v$downReg")
    }

    val positionField = tapInstructions
        .filter { it.opcode == Opcode.IGET_WIDE }
        .map { (it as ReferenceInstruction).reference as FieldReference }
        .filter { it.definingClass == pointerChangeType && it.type == "J" }
        .distinct()
        .singleOrNull()
        ?: throw PatchException("Could not uniquely resolve position field on $pointerChangeType")

    val densityField = classDefBy(pressScopeType).methods
        .single { it.name == "<init>" && it.parameterTypes.size == 1 }
        .implementation!!.instructions
        .filter { it.opcode == Opcode.IPUT_OBJECT }
        .map { (it as ReferenceInstruction).reference as FieldReference }
        .single { it.definingClass == pressScopeType && it.type == classDefBy(pressScopeType).methods.single { m -> m.name == "<init>" && m.parameterTypes.size == 1 }.parameterTypes[0].toString() }

    Fingerprint(
        definingClass = EXTENSION_CLASS,
        name = "pressScopeDensity",
    ).method.addInstructions(
        0,
        """
            check-cast p0, $pressScopeType
            iget-object p1, p0, $densityField
            return-object p1
        """
    )

    Fingerprint(
        definingClass = EXTENSION_CLASS,
        name = "pointerInputPosition",
    ).method.addInstructions(
        0,
        """
            check-cast p0, $pointerChangeType
            iget-wide p1, p0, $positionField
            return-wide p1
        """
    )

    processTapMethod.addInstruction(
        consumeIndex,
        "invoke-static { v$pressScopeReg, v$downReg }, $EXTENSION_CLASS->onTapGestureDown(Ljava/lang/Object;Ljava/lang/Object;)V"
    )
}
