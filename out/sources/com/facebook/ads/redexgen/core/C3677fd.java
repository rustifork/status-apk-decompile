package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3677fd extends AbstractRunnableC3211Vg {
    public final /* synthetic */ C3674fa A00;
    public final /* synthetic */ V1 A01;

    public C3677fd(C3674fa c3674fa, V1 v1) {
        this.A00 = c3674fa;
        this.A01 = v1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3211Vg
    public final void A01() {
        if (this.A00.A00.A00() != null) {
            this.A00.A00.A00().onAdError(WT.A00(this.A01));
        }
    }
}
