package com.posthog.internal.replay;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RRMutatedNode.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/posthog/internal/replay/RRMutatedNode;", "", "wireframe", "Lcom/posthog/internal/replay/RRWireframe;", "parentId", "", "<init>", "(Lcom/posthog/internal/replay/RRWireframe;Ljava/lang/Integer;)V", "getWireframe", "()Lcom/posthog/internal/replay/RRWireframe;", "getParentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRMutatedNode {
    private final Integer parentId;
    private final RRWireframe wireframe;

    public RRMutatedNode(RRWireframe wireframe, Integer num) {
        Intrinsics.checkNotNullParameter(wireframe, "wireframe");
        this.wireframe = wireframe;
        this.parentId = num;
    }

    public /* synthetic */ RRMutatedNode(RRWireframe rRWireframe, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(rRWireframe, (i & 2) != 0 ? null : num);
    }

    public final RRWireframe getWireframe() {
        return this.wireframe;
    }

    public final Integer getParentId() {
        return this.parentId;
    }
}
