package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2702Bi implements InterfaceC3658fK {
    public final By A00;
    public final EnumC3663fP A01;

    public AbstractC2702Bi(By by, EnumC3663fP enumC3663fP) {
        this.A00 = by;
        this.A01 = enumC3663fP;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3658fK
    public void A45(Map<InterfaceC3641f2, EnumC3663fP> map, Map<SyncModifiableBundle, EnumC3650fC> map2) {
        map.put(this.A00, this.A01);
    }
}
