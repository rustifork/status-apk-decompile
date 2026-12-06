package com.moloco.sdk.internal.publisher;

import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes14.dex */
public interface s {

    public static final class a {
        public static void a(s sVar, long j, long j2) {
            sVar.mo12808setCreateAdObjectDurationLRDsOJo(DurationKt.toDuration(j2 - j, DurationUnit.MILLISECONDS));
        }
    }

    void a(long j, long j2);

    /* JADX INFO: renamed from: getCreateAdObjectDuration-UwyO8pc */
    long mo12807getCreateAdObjectDurationUwyO8pc();

    /* JADX INFO: renamed from: setCreateAdObjectDuration-LRDsOJo */
    void mo12808setCreateAdObjectDurationLRDsOJo(long j);
}
