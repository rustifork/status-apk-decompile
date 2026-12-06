package com.facebook.ads.redexgen.core;

import java.io.File;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3893jP implements InterfaceC2943Ks<String> {
    @Override // com.facebook.ads.redexgen.core.InterfaceC2943Ks
    public final C2942Kr<String> A3p(File file, LA la) {
        String strA05 = LB.A05(file);
        return new C2942Kr<>(strA05 != null, strA05);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2943Ks
    public final void A55(File file, LA la) {
    }
}
