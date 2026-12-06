package com.posthog.internal;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PostHogQueue.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/posthog/internal/BatchLimits;", "", "cap", "", "flushAt", "<init>", "(II)V", "getCap", "()I", "setCap", "(I)V", "getFlushAt", "setFlushAt", "halve", "", "actualBatchSize", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BatchLimits {
    private int cap;
    private int flushAt;

    public BatchLimits(int i, int i2) {
        this.cap = i;
        this.flushAt = i2;
    }

    public final int getCap() {
        return this.cap;
    }

    public final void setCap(int i) {
        this.cap = i;
    }

    public final int getFlushAt() {
        return this.flushAt;
    }

    public final void setFlushAt(int i) {
        this.flushAt = i;
    }

    public final void halve(int actualBatchSize) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(this.cap, actualBatchSize) / 2, 1);
        this.cap = iCoerceAtLeast;
        this.flushAt = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(this.flushAt / 2, iCoerceAtLeast), 1);
    }
}
