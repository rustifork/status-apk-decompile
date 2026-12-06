package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3647f9 implements Runnable {
    public final /* synthetic */ C2715Bw A00;

    public RunnableC3647f9(C2715Bw c2715Bw) {
        this.A00 = c2715Bw;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3216Vl.A02(this)) {
            return;
        }
        try {
            C2715Bw.A03(this.A00);
            throw null;
        } catch (Throwable th) {
            AbstractC3216Vl.A00(th, this);
        }
    }
}
