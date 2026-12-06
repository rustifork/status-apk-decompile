package com.facebook.ads.redexgen.core;

import java.io.File;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3894jQ implements InterfaceC2943Ks<File> {
    @Override // com.facebook.ads.redexgen.core.InterfaceC2943Ks
    public final C2942Kr<File> A3p(File file, LA la) {
        if (file.exists()) {
            return new C2942Kr<>(true, file);
        }
        return new C2942Kr<>(false, null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2943Ks
    public final void A55(File file, LA la) {
    }
}
