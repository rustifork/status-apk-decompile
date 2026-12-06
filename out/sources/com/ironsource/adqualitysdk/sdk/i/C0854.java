package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒹ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0854 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final InterfaceC0688 f2319;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public boolean f2320 = false;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Handler f2318 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public C0910 f2317 = new C0910(this);

    public C0854(InterfaceC0688 interfaceC0688) {
        this.f2319 = interfaceC0688;
        AbstractC1240 abstractC1240M11298 = AbstractC1240.m11298();
        C0910 c0910 = this.f2317;
        synchronized (abstractC1240M11298) {
            abstractC1240M11298.f3821.add(c0910);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11040() {
        this.f2318.removeCallbacksAndMessages(null);
        if (this.f2317 != null) {
            AbstractC1240 abstractC1240M11298 = AbstractC1240.m11298();
            C0910 c0910 = this.f2317;
            synchronized (abstractC1240M11298) {
                abstractC1240M11298.f3821.remove(c0910);
            }
            this.f2317 = null;
        }
    }
}
