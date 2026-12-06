package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3210Vf implements ViewpointAction<UE, UJ> {
    public VN A00;

    public C3210Vf(VN vn) {
        this.A00 = vn;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.core.ViewpointAction
    public final void A6J(C4261pu<UE, UJ> c4261pu, InterfaceC4252pk interfaceC4252pk) {
        switch (interfaceC4252pk.A9M(c4261pu)) {
            case A02:
            case A04:
                this.A00.A02(c4261pu, interfaceC4252pk);
                break;
        }
    }
}
