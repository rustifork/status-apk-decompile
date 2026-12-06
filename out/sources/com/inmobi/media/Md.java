package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Md {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4399d0 f6029a;
    public final String b;
    public final String c;
    public String d;
    public int e;

    public Md(C4399d0 adLifecycleData, String str, String str2, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(adLifecycleData, "adLifecycleData");
        this.f6029a = adLifecycleData;
        this.b = str;
        this.c = str2;
        this.d = null;
        this.e = 0;
    }
}
