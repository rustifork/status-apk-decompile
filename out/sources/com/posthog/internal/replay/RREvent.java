package com.posthog.internal.replay;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RREvent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/posthog/internal/replay/RREvent;", "", "type", "Lcom/posthog/internal/replay/RREventType;", "timestamp", "", "data", "<init>", "(Lcom/posthog/internal/replay/RREventType;JLjava/lang/Object;)V", "getType", "()Lcom/posthog/internal/replay/RREventType;", "getTimestamp", "()J", "getData", "()Ljava/lang/Object;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class RREvent {
    private final Object data;
    private final long timestamp;
    private final RREventType type;

    public RREvent(RREventType type, long j, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.timestamp = j;
        this.data = obj;
    }

    public /* synthetic */ RREvent(RREventType rREventType, long j, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(rREventType, j, (i & 4) != 0 ? null : obj);
    }

    public final RREventType getType() {
        return this.type;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final Object getData() {
        return this.data;
    }
}
