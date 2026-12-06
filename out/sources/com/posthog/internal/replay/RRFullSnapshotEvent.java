package com.posthog.internal.replay;

import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RRFullSnapshotEvent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/posthog/internal/replay/RRFullSnapshotEvent;", "Lcom/posthog/internal/replay/RREvent;", "wireframes", "", "Lcom/posthog/internal/replay/RRWireframe;", "initialOffsetTop", "", "initialOffsetLeft", "timestamp", "", "<init>", "(Ljava/util/List;IIJ)V", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRFullSnapshotEvent extends RREvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RRFullSnapshotEvent(List<RRWireframe> wireframes, int i, int i2, long j) {
        super(RREventType.FullSnapshot, j, MapsKt.mapOf(TuplesKt.to("wireframes", wireframes), TuplesKt.to("initialOffset", MapsKt.mapOf(TuplesKt.to("top", Integer.valueOf(i)), TuplesKt.to("left", Integer.valueOf(i2))))));
        Intrinsics.checkNotNullParameter(wireframes, "wireframes");
    }
}
