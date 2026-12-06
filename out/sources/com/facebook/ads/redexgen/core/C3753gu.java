package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3753gu implements InterfaceC3015Nn {
    public final /* synthetic */ C3754gv A00;
    public final /* synthetic */ C3752gt A01;

    public C3753gu(C3752gt c3752gt, C3754gv c3754gv) {
        this.A01 = c3752gt;
        this.A00 = c3754gv;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3015Nn
    public final InterfaceC3014Nm A5K(InterfaceC3002Na interfaceC3002Na, AbstractC3771hD abstractC3771hD, HandlerC3009Nh handlerC3009Nh) {
        return new C3751gs(this.A00.A05(), this.A00, interfaceC3002Na, abstractC3771hD, handlerC3009Nh);
    }
}
