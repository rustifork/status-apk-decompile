package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3312Zf implements Runnable {
    public final /* synthetic */ C3313Zg A00;
    public final /* synthetic */ InterfaceC3314Zh A01;

    public RunnableC3312Zf(C3313Zg c3313Zg, InterfaceC3314Zh interfaceC3314Zh) {
        this.A00 = c3313Zg;
        this.A01 = interfaceC3314Zh;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3216Vl.A02(this)) {
            return;
        }
        try {
            this.A01.ACO();
        } catch (Throwable th) {
            AbstractC3216Vl.A00(th, this);
        }
    }
}
