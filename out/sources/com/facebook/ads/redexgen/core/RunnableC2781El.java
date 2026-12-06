package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.El, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RunnableC2781El implements Runnable {
    public final InterfaceC2780Ek A00;

    public RunnableC2781El(InterfaceC2780Ek interfaceC2780Ek) {
        this.A00 = interfaceC2780Ek;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3216Vl.A02(this)) {
            return;
        }
        try {
            this.A00.AE4();
        } catch (Throwable th) {
            AbstractC3216Vl.A00(th, this);
        }
    }
}
