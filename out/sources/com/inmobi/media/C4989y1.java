package com.inmobi.media;

import io.ktor.sse.ServerSentEventKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4989y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6828a = "y1";
    public String b;
    public Boolean c;

    public C4989y1() {
        Intrinsics.checkNotNullExpressionValue("y1", "TAG");
    }

    public final void a(boolean z) {
        String TAG = this.f6828a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setLimitAdTracking " + this.c + ServerSentEventKt.SPACE + z;
        this.c = Boolean.valueOf(z);
    }
}
