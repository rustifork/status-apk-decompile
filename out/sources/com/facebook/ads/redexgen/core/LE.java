package com.facebook.ads.redexgen.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LE extends QC<FD> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC3268Xn A03;
    public C3610eX A04;
    public String A05;
    public List<C3504cn> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC3812hy A08;
    public final SF A09;
    public final C3537dL A0A;
    public final US A0B;
    public final C3080Qc A0C;
    public final XH A0D;
    public final C25705s A0E;
    public final C2740Cw A0F;

    public LE(C3537dL c3537dL, List<C3504cn> list, AbstractC3812hy abstractC3812hy, US us, C3080Qc c3080Qc, InterfaceC3268Xn interfaceC3268Xn, String str, C25705s c25705s, C2740Cw c2740Cw) {
        this.A0A = c3537dL;
        this.A0B = us;
        this.A0C = c3080Qc;
        this.A09 = c3080Qc.A11();
        this.A04 = c3080Qc.A1B();
        this.A0D = c3080Qc.A1A();
        this.A03 = interfaceC3268Xn;
        this.A08 = abstractC3812hy;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c25705s;
        this.A0F = c2740Cw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final FD A0F(ViewGroup viewGroup, int i) {
        return new FD(AbstractC3338a6.A00(new C3374ah(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0T(this.A0F).A0O(this.A0C).A0W(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A21());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void A0K(FD fd, int i) {
        C3504cn c3504cn = this.A06.get(i);
        fd.A0q(this.A04);
        fd.A0p(c3504cn, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.core.QC
    public final int A0B() {
        return this.A06.size();
    }

    public final void A0O(int i, int i2, int i3) {
        boolean needsUpdate = i != this.A00;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        if (needsUpdate) {
            A0G();
        }
    }

    public final void A0P(C3610eX c3610eX) {
        this.A04 = c3610eX;
    }
}
