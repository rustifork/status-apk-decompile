package com.facebook.ads.redexgen.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F4 extends QC<C2791Ev> {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AbstractC3267Xm A04;
    public InterfaceC3268Xn A05;
    public String A06;
    public List<C3504cn> A07;
    public boolean A08;
    public final SparseBooleanArray A09 = new SparseBooleanArray();
    public final AbstractC3812hy A0A;
    public final SF A0B;
    public final C3537dL A0C;
    public final US A0D;
    public final XH A0E;
    public final FH A0F;
    public final C3610eX A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public F4(C3537dL c3537dL, List<C3504cn> list, AbstractC3812hy abstractC3812hy, US us, SF sf, C3610eX c3610eX, XH xh, InterfaceC3268Xn interfaceC3268Xn, String str, int i, int i2, int i3, int i4, FH fh, AbstractC3267Xm abstractC3267Xm) {
        this.A0C = c3537dL;
        this.A0D = us;
        this.A0B = sf;
        this.A0G = c3610eX;
        this.A0E = xh;
        this.A05 = interfaceC3268Xn;
        this.A0A = abstractC3812hy;
        this.A07 = list;
        this.A00 = i;
        this.A03 = i4;
        this.A06 = str;
        this.A01 = i3;
        this.A02 = i2;
        this.A0F = fh;
        this.A04 = abstractC3267Xm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C2791Ev A0F(ViewGroup viewGroup, int i) {
        return new C2791Ev(AbstractC3434bf.A00(new C3374ah(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0R(this.A04).A0W(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C, this.A0A.A21());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void A0K(C2791Ev c2791Ev, int i) {
        c2791Ev.A0q(this.A07.get(i), this.A0D, this.A0B, this.A0E, this.A06);
        if (!this.A08 && i == 0) {
            c2791Ev.AIV();
            this.A08 = true;
        }
    }

    @Override // com.facebook.ads.redexgen.core.QC
    public final int A0B() {
        return this.A07.size();
    }
}
