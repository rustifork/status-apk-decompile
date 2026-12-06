package com.posthog.internal.replay;

import kotlin.Metadata;

/* JADX INFO: compiled from: RRDomContentLoadedEvent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/posthog/internal/replay/RRDomContentLoadedEvent;", "Lcom/posthog/internal/replay/RREvent;", "timestamp", "", "<init>", "(J)V", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRDomContentLoadedEvent extends RREvent {
    public RRDomContentLoadedEvent(long j) {
        super(RREventType.DomContentLoaded, j, null, 4, null);
    }
}
