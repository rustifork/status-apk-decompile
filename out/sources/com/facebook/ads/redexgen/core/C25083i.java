package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C25083i extends C2746Dc {
    public static String[] A0F = {"r3hDWnB1R9y4pEiKAURNp99h2b", "kj3t6dP2tWSOfb61zMSBvgjhGLqlygll", "", "sX8uIgx32JWe8q5WuLHBMtkPG7d", "ZlH8xHdCAMZsgB23qoj", "6lejLSjHGD", "XsRzuVWfX96s5Dei3zwO9zjz9s6FXTfu", "pCK0u"};
    public int A00;
    public C3540dO A01;
    public boolean A02;
    public final AbstractC3160Tf<C25033d> A03;
    public final AbstractC3160Tf<C3Y> A04;
    public final AbstractC3160Tf<DQ> A05;
    public final AbstractC3160Tf<C3Q> A06;
    public final AbstractC3160Tf<DL> A07;
    public final AbstractC3160Tf<DJ> A08;
    public final AbstractC3160Tf<DI> A09;
    public final AbstractC3160Tf<DD> A0A;
    public final AbstractC3160Tf<DC> A0B;
    public final E1 A0C;
    public final DN A0D;
    public final DE A0E;

    public C25083i(C3537dL c3537dL, US us, E1 e1, String str) {
        this(c3537dL, us, e1, str, 0, 0, false, null, null);
    }

    public C25083i(C3537dL c3537dL, US us, E1 e1, String str, int i, int i2, boolean z, Bundle bundle, Map<String, String> map) {
        super(c3537dL, us, e1, str, !e1.A0p(), i, i2, z, bundle, map, new C2745Db(c3537dL, e1));
        this.A0E = new DE() { // from class: com.facebook.ads.redexgen.X.3j
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC3160Tf
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(DF df) {
                this.A00.A0f();
            }
        };
        this.A08 = new C2756Dm(this);
        this.A04 = new C2755Dl(this);
        this.A05 = new C2754Dk(this);
        this.A06 = new C2753Dj(this);
        this.A03 = new C2752Di(this);
        this.A07 = new C2751Dh(this);
        this.A0A = new C2750Dg(this);
        this.A0B = new C2749Df(this);
        this.A09 = new C2761Dr(this);
        this.A0D = new DN() { // from class: com.facebook.ads.redexgen.X.3k
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC3160Tf
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(DO r3) {
                this.A00.A00 = this.A00.A0C.getDuration();
            }
        };
        this.A02 = false;
        this.A0C = e1;
        this.A0C.getEventBus().A03(this.A0E, this.A06, this.A08, this.A05, this.A04, this.A03, this.A07, this.A0A, this.A0B, this.A0D, this.A09);
        if (U7.A2m(c3537dL)) {
            this.A01 = new C3540dO(e1, str, z, null);
        }
    }

    public C25083i(C3537dL c3537dL, US us, E1 e1, String str, Bundle bundle, Map<String, String> extraParams) {
        this(c3537dL, us, e1, str, 0, 0, false, bundle, extraParams);
    }

    @Override // com.facebook.ads.redexgen.core.C2746Dc
    public final void A0n(EnumC3544dS enumC3544dS, Map<String, String> map) {
        super.A0n(enumC3544dS, map);
        if (this.A01 != null && enumC3544dS == EnumC3544dS.A09) {
            Map<String, String> params = this.A01.A06();
            String[] strArr = A0F;
            if (strArr[0].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            A0F[2] = "tc9";
            map.putAll(params);
        }
    }

    public final void A0p() {
        C2758Do c2758Do = new C2758Do(this);
        if (this.A0C.A0t()) {
            XJ.A00(c2758Do);
            return;
        }
        E1 e1 = this.A0C;
        String[] strArr = A0F;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        A0F[1] = "nFCp2DExxe9bklz52WjNRol8ULAuMoj6";
        e1.getStateHandler().post(c2758Do);
    }
}
