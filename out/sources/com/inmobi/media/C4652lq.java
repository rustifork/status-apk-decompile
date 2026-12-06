package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4652lq extends Ca {
    public final StackTraceElement[] g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4652lq(StackTraceElement[] stackTrace) {
        super("ANRWatchDog", "ANRWatchDogEvent", AbstractC4903un.a(stackTrace));
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        this.g = stackTrace;
    }
}
