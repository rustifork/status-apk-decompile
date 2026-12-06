package com.posthog.internal.replay;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RRRemovedNode.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/posthog/internal/replay/RRRemovedNode;", "", "id", "", "parentId", "<init>", "(ILjava/lang/Integer;)V", "getId", "()I", "getParentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRRemovedNode {
    private final int id;
    private final Integer parentId;

    public RRRemovedNode(int i, Integer num) {
        this.id = i;
        this.parentId = num;
    }

    public /* synthetic */ RRRemovedNode(int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : num);
    }

    public final int getId() {
        return this.id;
    }

    public final Integer getParentId() {
        return this.parentId;
    }
}
