package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5196a {
    public static final int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9536a;
    public final Integer b;
    public final AbstractC5197b c;

    public C5196a(String str, Integer num, AbstractC5197b child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.f9536a = str;
        this.b = num;
        this.c = child;
    }

    public final AbstractC5197b a() {
        return this.c;
    }

    public final String b() {
        return this.f9536a;
    }

    public final Integer c() {
        return this.b;
    }
}
