package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2703Bj implements InterfaceC3658fK {
    public final EnumC3650fC A00;
    public final AbstractC24751z A01;

    public AbstractC2703Bj(AbstractC24751z abstractC24751z, EnumC3650fC enumC3650fC) {
        this.A01 = abstractC24751z;
        this.A00 = enumC3650fC;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3658fK
    public void A45(Map<InterfaceC3641f2, EnumC3663fP> map, Map<SyncModifiableBundle, EnumC3650fC> map2) {
        map2.put(null, this.A00);
    }
}
