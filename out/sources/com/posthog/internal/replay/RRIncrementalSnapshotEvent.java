package com.posthog.internal.replay;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RRIncrementalSnapshotEvent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/internal/replay/RRIncrementalSnapshotEvent;", "Lcom/posthog/internal/replay/RREvent;", "mutationData", "Lcom/posthog/internal/replay/RRIncrementalMutationData;", "timestamp", "", "<init>", "(Lcom/posthog/internal/replay/RRIncrementalMutationData;J)V", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRIncrementalSnapshotEvent extends RREvent {
    public /* synthetic */ RRIncrementalSnapshotEvent(RRIncrementalMutationData rRIncrementalMutationData, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : rRIncrementalMutationData, j);
    }

    public RRIncrementalSnapshotEvent(RRIncrementalMutationData rRIncrementalMutationData, long j) {
        super(RREventType.IncrementalSnapshot, j, rRIncrementalMutationData);
    }
}
