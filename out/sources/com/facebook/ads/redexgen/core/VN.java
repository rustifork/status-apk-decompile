package com.facebook.ads.redexgen.core;

import android.graphics.Rect;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VN {
    public static String[] A02 = {"P6MYZTOvDAaFen8GvswQ7TN6uAA4LWVv", "hYZBnkN7eg3Goj1fCi2fLRcc1xaBLP0T", "hgTfm2gsKyXruwHhjUk", "Xl5p6SNgJSz0NngEgDitAc249tQNQ8ta", "gXDmJbn0MXLGD1TV1woO3x4WUye", "irvXIfdrm7YhWQVUx8qen3XIyPBMomv3", "r42H5ZZ7hG", "IBnhtff"};
    public final Rect A00 = new Rect();
    public final Rect A01 = new Rect();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public static boolean A00(C4261pu<UE, UJ> c4261pu) {
        if (c4261pu.A06.A05()) {
            return c4261pu.A07.A07();
        }
        if (!c4261pu.A06.A06()) {
            return true;
        }
        return c4261pu.A07.A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01(C4261pu<UE, UJ> c4261pu, InterfaceC4252pk interfaceC4252pk) {
        boolean z;
        float fA9P = -1.0f;
        try {
            fA9P = interfaceC4252pk.A9P(c4261pu);
        } catch (IllegalStateException unused) {
        }
        if (A02[6].length() == 7) {
            throw new RuntimeException();
        }
        A02[5] = "l0GJDJ6h98NWCV6pJLy8cxtVoo076bMe";
        if (fA9P > 0.0f && A00(c4261pu)) {
            return true;
        }
        if (c4261pu.A06.A00().getGlobalVisibleRect(this.A01) && this.A01.bottom - this.A01.top > 0 && A00(c4261pu)) {
            return true;
        }
        interfaceC4252pk.A9O(this.A00);
        if (A02[2].length() != 2) {
            A02[2] = "WH3ZGQ";
            interfaceC4252pk.A85(c4261pu, this.A01);
            if (this.A00.bottom - this.A00.top > 0) {
                int i = this.A01.bottom;
                int i2 = this.A00.top;
                if (A02[7].length() != 7) {
                    throw new RuntimeException();
                }
                A02[1] = "8dStYXDidh9UFB7oEkGa7ohf6JNszk5F";
                z = i - i2 > 0;
            }
        } else {
            interfaceC4252pk.A85(c4261pu, this.A01);
            if (this.A00.bottom - this.A00.top > 0) {
            }
        }
        return z && A00(c4261pu);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public final void A02(C4261pu<UE, UJ> c4261pu, InterfaceC4252pk interfaceC4252pk) {
        if (c4261pu.A07.A04() && A01(c4261pu, interfaceC4252pk)) {
            c4261pu.A07.A01();
            c4261pu.A06.A02().ABP(c4261pu.A06.A03(), c4261pu.A06.A04());
        }
        if (c4261pu.A07.A05() && U7.A1g(c4261pu.A06.A01())) {
            c4261pu.A07.A02();
            c4261pu.A06.A02().AB7(c4261pu.A06.A03(), c4261pu.A06.A04());
        }
    }
}
