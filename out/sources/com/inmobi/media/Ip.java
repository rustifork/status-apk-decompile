package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Ip {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5949a;
    public final boolean b;
    public final C4320a6 c;
    public final C4320a6 d;
    public final C4672mi e;

    public Ip(boolean z, boolean z2, C4320a6 iconMinDimension, C4320a6 mediaMinDimension, C4672mi nativeViewData) {
        Intrinsics.checkNotNullParameter(iconMinDimension, "iconMinDimension");
        Intrinsics.checkNotNullParameter(mediaMinDimension, "mediaMinDimension");
        Intrinsics.checkNotNullParameter(nativeViewData, "nativeViewData");
        this.f5949a = z;
        this.b = z2;
        this.c = iconMinDimension;
        this.d = mediaMinDimension;
        this.e = nativeViewData;
    }
}
