package com.posthog.android.replay;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogMaskModifier.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000b\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0006J\u0014\u0010\u000e\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/posthog/android/replay/PostHogMaskModifier;", "", "<init>", "()V", "PostHogReplayMask", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "getPostHogReplayMask$posthog_android_release", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "PostHogReplayUnmask", "getPostHogReplayUnmask$posthog_android_release", "postHogMask", "Landroidx/compose/ui/Modifier;", "isEnabled", "postHogUnmask", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogMaskModifier {
    public static final PostHogMaskModifier INSTANCE = new PostHogMaskModifier();
    private static final SemanticsPropertyKey<Boolean> PostHogReplayMask = new SemanticsPropertyKey<>(PostHogReplayIntegration.PH_NO_CAPTURE_LABEL, (Function2) null, 2, (DefaultConstructorMarker) null);
    private static final SemanticsPropertyKey<Boolean> PostHogReplayUnmask = new SemanticsPropertyKey<>(PostHogReplayIntegration.PH_NO_MASK_LABEL, (Function2) null, 2, (DefaultConstructorMarker) null);

    private PostHogMaskModifier() {
    }

    public final SemanticsPropertyKey<Boolean> getPostHogReplayMask$posthog_android_release() {
        return PostHogReplayMask;
    }

    public final SemanticsPropertyKey<Boolean> getPostHogReplayUnmask$posthog_android_release() {
        return PostHogReplayUnmask;
    }

    public static /* synthetic */ Modifier postHogMask$default(PostHogMaskModifier postHogMaskModifier, Modifier modifier, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return postHogMaskModifier.postHogMask(modifier, z);
    }

    public final Modifier postHogMask(Modifier modifier, final boolean z) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return SemanticsModifierKt.semantics$default(modifier, false, new Function1() { // from class: com.posthog.android.replay.PostHogMaskModifier$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogMaskModifier.postHogMask$lambda$0(z, (SemanticsPropertyReceiver) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postHogMask$lambda$0(boolean z, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        semantics.set(PostHogReplayMask, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Modifier postHogUnmask$default(PostHogMaskModifier postHogMaskModifier, Modifier modifier, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return postHogMaskModifier.postHogUnmask(modifier, z);
    }

    public final Modifier postHogUnmask(Modifier modifier, final boolean z) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return SemanticsModifierKt.semantics$default(modifier, false, new Function1() { // from class: com.posthog.android.replay.PostHogMaskModifier$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogMaskModifier.postHogUnmask$lambda$1(z, (SemanticsPropertyReceiver) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit postHogUnmask$lambda$1(boolean z, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        semantics.set(PostHogReplayUnmask, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }
}
