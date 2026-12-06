package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4243pb {
    public static C4243pb A03 = null;
    public final ViewpointQeConfig A00;
    public final ViewpointRegistry A01;
    public final C4254pm A02;

    public C4243pb(ViewpointQeConfig viewpointQeConfig, AbstractC4259ps abstractC4259ps, C4254pm c4254pm, ViewpointRegistry viewpointRegistry) {
        this.A00 = viewpointQeConfig;
        this.A01 = viewpointRegistry;
        this.A02 = c4254pm;
        abstractC4259ps.A03(new A4(c4254pm));
    }

    public static C4243pb A00(ViewpointQeConfig viewpointQeConfig, AbstractC4259ps abstractC4259ps, InterfaceC4264px interfaceC4264px, A6 a6) {
        C4243pb localsTestInstance = A03;
        if (localsTestInstance != null) {
            return localsTestInstance;
        }
        ViewpointRegistry viewpointRegistry = new ViewpointRegistry(viewpointQeConfig);
        return new C4243pb(viewpointQeConfig, abstractC4259ps, new C4254pm(viewpointQeConfig, interfaceC4264px, C2700Bg.A00, a6, viewpointRegistry, new Handler(Looper.getMainLooper())), viewpointRegistry);
    }

    public final void A01(InterfaceC4258pr interfaceC4258pr) {
        this.A02.A0E(interfaceC4258pr);
    }

    public final void A02(InterfaceC4256pp interfaceC4256pp) {
        this.A02.A0F(interfaceC4256pp);
    }

    public final void A03(DspViewableNode dspViewableNode) {
        A04(dspViewableNode, null);
    }

    public final void A04(DspViewableNode dspViewableNode, C4265q0 c4265q0) {
        if (this.A00.A00 && c4265q0 != null) {
            this.A01.A06(dspViewableNode, c4265q0);
        } else {
            this.A01.A05(dspViewableNode);
        }
    }

    public final void A05(DspViewableNode dspViewableNode, C4265q0 c4265q0, C4261pu c4261pu) {
        if (this.A00.A00 && c4265q0 != null) {
            this.A01.A07(dspViewableNode, c4265q0, c4261pu);
        } else {
            this.A01.A08(dspViewableNode, c4261pu);
        }
    }

    public final void A06(DspViewableNode dspViewableNode, C4261pu c4261pu) {
        A05(dspViewableNode, null, c4261pu);
    }
}
