package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f5853a;
    public final boolean[] b;

    public Ep(H adContext) {
        Intrinsics.checkNotNullParameter(adContext, "adContext");
        this.f5853a = adContext;
        boolean[] zArr = new boolean[5];
        for (int i = 0; i < 5; i++) {
            zArr[i] = false;
        }
        this.b = zArr;
    }
}
