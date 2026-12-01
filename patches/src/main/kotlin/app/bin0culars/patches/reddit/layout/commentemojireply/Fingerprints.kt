/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/patches/src/main/kotlin/app/bin0culars/patches/reddit/layout/commentemojireply/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.patches.reddit.layout.commentemojireply

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.newInstance
import app.morphe.patcher.string

internal const val EXTENSION_CLASS = "Lapp/bin0culars/extension/reddit/CommentEmojiReplyPatch;"

internal object CommentGestureInvokeFingerprint : Fingerprint(
    definingClass = "Lcom/reddit/comments/elements/usercomment/composables/",
    name = "invoke",
    filters = listOf(
        newInstance("Lcom/reddit/comments/elements/usercomment/composables/UserCommentElement\$commentGestureHandling\$1\$3;"),
    ),
)

internal object CommentGestureConstructorFingerprint : Fingerprint(
    classFingerprint = CommentGestureInvokeFingerprint,
    name = "<init>",
    parameters = listOf(
        "Lkotlin/jvm/functions/Function0;",
        "L",
        "Lkotlin/jvm/functions/Function0;",
        "Lkotlin/jvm/functions/Function0;",
        "Lkotlin/jvm/functions/Function0;",
    ),
)

internal object CommentRepositoryCreateMarkdownFingerprint : Fingerprint(
    definingClass = "Lcom/reddit/comment/data/repository/",
    returnType = "Ljava/lang/Object;",
    filters = listOf(
        newInstance("Lcom/reddit/comment/data/repository/RedditCommentRepository\$createMarkdown\$1;"),
    ),
)

internal object ReceiveCommentReplyEventFingerprint : Fingerprint(
    name = "toString",
    returnType = "Ljava/lang/String;",
    parameters = emptyList(),
    filters = listOf(
        string("OnReceiveCommentReplyEvent(comment="),
    ),
)
