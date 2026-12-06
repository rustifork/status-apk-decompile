package com.facebook.ads.redexgen.core;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3067Pp implements Runnable {
    public final /* synthetic */ C25876j A00;
    public final /* synthetic */ ArrayList A01;

    public RunnableC3067Pp(C25876j c25876j, ArrayList arrayList) {
        this.A00 = c25876j;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (AbstractC3084Qg holder : this.A01) {
            this.A00.A0d(holder);
        }
        this.A01.clear();
        this.A00.A01.remove(this.A01);
    }
}
