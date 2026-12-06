package com.facebook.ads.redexgen.core;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3065Pn implements Runnable {
    public final /* synthetic */ C25876j A00;
    public final /* synthetic */ ArrayList A01;

    public RunnableC3065Pn(C25876j c25876j, ArrayList arrayList) {
        this.A00 = c25876j;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (C3074Pw c3074Pw : this.A01) {
            this.A00.A0e(c3074Pw.A04, c3074Pw.A00, c3074Pw.A01, c3074Pw.A02, c3074Pw.A03);
        }
        this.A01.clear();
        this.A00.A05.remove(this.A01);
    }
}
