package com.iab.omid.library.inmobi.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes13.dex */
public class g {
    private static g b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f5642a;

    private g() {
    }

    public static g b() {
        return b;
    }

    public Context a() {
        return this.f5642a;
    }

    public void a(Context context) {
        this.f5642a = context != null ? context.getApplicationContext() : null;
    }
}
