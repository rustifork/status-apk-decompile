package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3869iz implements InterfaceC25454t {
    public InterfaceC2964Ln A02;
    public long A01 = 5242880;
    public int A00 = 20480;

    public final C3869iz A00(InterfaceC2964Ln interfaceC2964Ln) {
        this.A02 = interfaceC2964Ln;
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC25454t
    public final C3868iy A59() {
        return new C3868iy((InterfaceC2964Ln) C3M.A01(this.A02), this.A01, this.A00);
    }
}
