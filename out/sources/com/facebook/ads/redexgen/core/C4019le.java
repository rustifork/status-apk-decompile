package com.facebook.ads.redexgen.core;

import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4019le implements InterfaceC2773Ed {
    public final int A00;

    public C4019le() {
        this(-1);
    }

    public C4019le(int i) {
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2773Ed
    public final int A8R(int i) {
        if (this.A00 == -1) {
            if (i == 7) {
                return 6;
            }
            return 3;
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2773Ed
    public final long A8m(C2772Ec c2772Ec) {
        IOException iOException = c2772Ec.A03;
        if ((iOException instanceof C24822i) || (iOException instanceof FileNotFoundException) || (iOException instanceof C26509h) || (iOException instanceof C2783En) || C25514z.A00(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((c2772Ec.A00 - 1) * 1000, 5000);
    }
}
