package com.moloco.sdk.internal.publisher;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5121k {
    public static final int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8819a;
    public final Float b;

    public C5121k(String burl, Float f) {
        Intrinsics.checkNotNullParameter(burl, "burl");
        this.f8819a = burl;
        this.b = f;
    }

    public final String a() {
        return this.f8819a;
    }

    public final Float b() {
        return this.b;
    }
}
