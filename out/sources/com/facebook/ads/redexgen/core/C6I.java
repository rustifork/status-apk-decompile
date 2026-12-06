package com.facebook.ads.redexgen.core;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6I implements QQ {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C6I(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3187Uh
    public final void ACD() {
        AbstractC3215Vk.A00(new QG(this));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3187Uh
    public final void ACH() {
        AbstractC3215Vk.A00(new QH(this));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3187Uh
    public final void ADB(V1 v1) {
        AbstractC3215Vk.A00(new QN(this, v1));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3187Uh
    public final void AE6() {
        AbstractC3215Vk.A00(new Q0(this));
    }

    @Override // com.facebook.ads.redexgen.core.QQ
    public final void AEB() {
        AbstractC3215Vk.A00(new QL(this));
    }
}
