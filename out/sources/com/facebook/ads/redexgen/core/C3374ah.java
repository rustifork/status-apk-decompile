package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3374ah {
    public boolean A00;
    public View A03;
    public MH A04;
    public C3180Ua A05;
    public C3080Qc A06;
    public InterfaceC3250Wv A07;
    public AbstractC3267Xm A08;
    public AbstractC3267Xm A09;
    public InterfaceC3484cT A0A;
    public C2740Cw A0B;
    public String A0C;
    public final View A0D;
    public final AbstractC3812hy A0E;
    public final C3537dL A0F;
    public final US A0G;
    public final XH A0H;
    public final InterfaceC3268Xn A0I;
    public final C3610eX A0J;
    public int A02 = 0;
    public int A01 = 1;

    public C3374ah(C3537dL c3537dL, US us, InterfaceC3268Xn interfaceC3268Xn, AbstractC3812hy abstractC3812hy, View view, C3610eX c3610eX, XH xh) {
        this.A0F = c3537dL;
        this.A0G = us;
        this.A0I = interfaceC3268Xn;
        this.A0E = abstractC3812hy;
        this.A0D = view;
        this.A0J = c3610eX;
        this.A0H = xh;
    }

    public final C3374ah A0J(int i) {
        this.A01 = i;
        return this;
    }

    public final C3374ah A0K(int i) {
        this.A02 = i;
        return this;
    }

    public final C3374ah A0L(View view) {
        this.A03 = view;
        return this;
    }

    public final C3374ah A0M(MH mh) {
        this.A04 = mh;
        return this;
    }

    public final C3374ah A0N(C3180Ua c3180Ua) {
        this.A05 = c3180Ua;
        return this;
    }

    public final C3374ah A0O(C3080Qc c3080Qc) {
        this.A06 = c3080Qc;
        return this;
    }

    public final C3374ah A0P(InterfaceC3250Wv interfaceC3250Wv) {
        this.A07 = interfaceC3250Wv;
        return this;
    }

    public final C3374ah A0Q(AbstractC3267Xm abstractC3267Xm) {
        this.A08 = abstractC3267Xm;
        return this;
    }

    public final C3374ah A0R(AbstractC3267Xm abstractC3267Xm) {
        this.A09 = abstractC3267Xm;
        return this;
    }

    public final C3374ah A0S(InterfaceC3484cT interfaceC3484cT) {
        this.A0A = interfaceC3484cT;
        return this;
    }

    public final C3374ah A0T(C2740Cw c2740Cw) {
        this.A0B = c2740Cw;
        return this;
    }

    public final C3374ah A0U(String str) {
        this.A0C = str;
        return this;
    }

    public final C3374ah A0V(boolean z) {
        this.A00 = z;
        return this;
    }

    public final C3375ai A0W() {
        return new C3375ai(this);
    }
}
