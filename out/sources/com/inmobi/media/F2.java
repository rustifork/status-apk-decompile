package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class F2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5858a;
    public String b;
    public long c;
    public int d;

    public F2(String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.f5858a = eventType;
        this.b = str;
        this.c = System.currentTimeMillis();
    }
}
