package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5793a;
    public final int b;
    public final String c;
    public final int d;

    public Bn(int i, int i2, String mediaUrl, String delivery, String type, int i3) {
        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f5793a = i;
        this.b = i2;
        this.c = mediaUrl;
        this.d = i3;
    }
}
