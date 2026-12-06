package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3365aY implements Runnable {
    public final /* synthetic */ C2922Jx A00;

    public RunnableC3365aY(C2922Jx c2922Jx) {
        this.A00 = c2922Jx;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3216Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A02 = true;
            if (((AbstractC3371ae) this.A00).A06.A0E() != null) {
                ((AbstractC3371ae) this.A00).A06.A0E().AFE(true);
            }
        } catch (Throwable th) {
            AbstractC3216Vl.A00(th, this);
        }
    }
}
