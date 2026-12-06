package com.posthog.android.replay.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.posthog.internal.replay.RRWireframe;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewTreeSnapshotStatus.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/posthog/android/replay/internal/ViewTreeSnapshotStatus;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/posthog/android/replay/internal/NextDrawListener;", "sentFullSnapshot", "", "sentMetaEvent", "keyboardVisible", "lastSnapshot", "Lcom/posthog/internal/replay/RRWireframe;", "<init>", "(Lcom/posthog/android/replay/internal/NextDrawListener;ZZZLcom/posthog/internal/replay/RRWireframe;)V", "getListener", "()Lcom/posthog/android/replay/internal/NextDrawListener;", "getSentFullSnapshot", "()Z", "setSentFullSnapshot", "(Z)V", "getSentMetaEvent", "setSentMetaEvent", "getKeyboardVisible", "setKeyboardVisible", "getLastSnapshot", "()Lcom/posthog/internal/replay/RRWireframe;", "setLastSnapshot", "(Lcom/posthog/internal/replay/RRWireframe;)V", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewTreeSnapshotStatus {
    private boolean keyboardVisible;
    private RRWireframe lastSnapshot;
    private final NextDrawListener listener;
    private boolean sentFullSnapshot;
    private boolean sentMetaEvent;

    public ViewTreeSnapshotStatus(NextDrawListener listener, boolean z, boolean z2, boolean z3, RRWireframe rRWireframe) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.sentFullSnapshot = z;
        this.sentMetaEvent = z2;
        this.keyboardVisible = z3;
        this.lastSnapshot = rRWireframe;
    }

    public /* synthetic */ ViewTreeSnapshotStatus(NextDrawListener nextDrawListener, boolean z, boolean z2, boolean z3, RRWireframe rRWireframe, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(nextDrawListener, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? null : rRWireframe);
    }

    public final NextDrawListener getListener() {
        return this.listener;
    }

    public final boolean getSentFullSnapshot() {
        return this.sentFullSnapshot;
    }

    public final void setSentFullSnapshot(boolean z) {
        this.sentFullSnapshot = z;
    }

    public final boolean getSentMetaEvent() {
        return this.sentMetaEvent;
    }

    public final void setSentMetaEvent(boolean z) {
        this.sentMetaEvent = z;
    }

    public final boolean getKeyboardVisible() {
        return this.keyboardVisible;
    }

    public final void setKeyboardVisible(boolean z) {
        this.keyboardVisible = z;
    }

    public final RRWireframe getLastSnapshot() {
        return this.lastSnapshot;
    }

    public final void setLastSnapshot(RRWireframe rRWireframe) {
        this.lastSnapshot = rRWireframe;
    }
}
