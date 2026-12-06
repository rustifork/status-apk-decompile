package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｯ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1338 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static C1338 f4028;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public C0435 f4029;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public ChoreographerFrameCallbackC1353 f4030;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public boolean f4033;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final HashMap f4032 = new HashMap();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Handler f4031 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized C1338 m11356() {
        if (f4028 == null) {
            f4028 = new C1338();
        }
        return f4028;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11357(C1338 c1338) {
        if (c1338.f4033 || new HashMap(c1338.f4032).isEmpty()) {
            return;
        }
        c1338.f4033 = true;
        AbstractC5073n.m10816(new C1350(c1338));
    }
}
