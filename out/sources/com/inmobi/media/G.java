package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f5880a;
    public final String b;
    public final int c;
    public final int d;

    public G(byte b, String impressionId, int i, int i2, int[] viewableFrameArray) {
        Intrinsics.checkNotNullParameter(impressionId, "impressionId");
        Intrinsics.checkNotNullParameter(viewableFrameArray, "viewableFrameArray");
        this.f5880a = b;
        this.b = impressionId;
        this.c = i;
        this.d = i2;
    }
}
