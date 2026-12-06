package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes13.dex */
public class g {
    private static g b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f5679a;

    private g() {
    }

    public static g b() {
        return b;
    }

    public Context a() {
        return this.f5679a;
    }

    public void a(Context context) {
        this.f5679a = context != null ? context.getApplicationContext() : null;
    }
}
