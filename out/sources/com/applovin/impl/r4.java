package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4983a;
    private final String b;
    private final boolean c;

    r4(String str, String str2, Context context) {
        this.f4983a = str.replace("android.permission.", "");
        this.b = str2;
        this.c = p0.a(str, context);
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.f4983a;
    }

    public boolean c() {
        return this.c;
    }
}
