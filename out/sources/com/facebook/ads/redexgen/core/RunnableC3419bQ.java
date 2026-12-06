package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3419bQ implements Runnable {
    public final /* synthetic */ C2891Is A00;

    public RunnableC3419bQ(C2891Is c2891Is) {
        this.A00 = c2891Is;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3216Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A0C = true;
            this.A00.A0c.A0E().AFE(true);
        } catch (Throwable th) {
            AbstractC3216Vl.A00(th, this);
        }
    }
}
