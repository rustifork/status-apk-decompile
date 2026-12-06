package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ev, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2791Ev extends AbstractC3084Qg implements InterfaceC3275Xu {
    public N3 A00;
    public AbstractC3609eW A01;
    public C3610eX A02;
    public C3610eX A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final SparseBooleanArray A08;
    public final C3537dL A09;
    public final C5Q A0A;

    public C2791Ev(C5Q c5q, SparseBooleanArray sparseBooleanArray, C3610eX c3610eX, int i, int i2, int i3, int i4, C3537dL c3537dL, N3 n3) {
        super(c5q);
        this.A09 = c3537dL;
        this.A0A = c5q;
        this.A08 = sparseBooleanArray;
        this.A02 = c3610eX;
        this.A04 = i;
        this.A05 = i2;
        this.A06 = i3;
        this.A07 = i4;
        this.A00 = n3;
    }

    private void A05(US us, XH xh, String str, C3504cn c3504cn) {
        if (this.A08.get(c3504cn.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            this.A03 = null;
        }
        this.A01 = new C2793Ex(this, str, c3504cn, us, c3504cn.A04(), xh);
        this.A03 = new C3610eX(this.A0A, 10, new WeakReference(this.A01), this.A09);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A0A.setOnAssetsLoadedListener(new C2792Ew(this, c3504cn));
    }

    public final KE A0p() {
        return this.A0A.getCtaButton();
    }

    public final void A0q(C3504cn c3504cn, US us, SF sf, XH xh, String str) {
        int iA02 = c3504cn.A02();
        this.A0A.setTag(-1593835536, Integer.valueOf(iA02));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.A04, -2);
        int rightMargin = iA02 == 0 ? this.A05 : this.A06;
        int position = this.A07;
        marginLayoutParams.setMargins(rightMargin, 0, iA02 >= position + (-1) ? this.A05 : this.A06, 0);
        String imageUrl = c3504cn.A03().A0H().A08();
        String strA09 = c3504cn.A03().A0H().A09();
        this.A0A.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A0A.A1T()) {
            this.A0A.setVideoPlaceholderUrl(imageUrl);
            this.A0A.setVideoUrl(sf.A0T(strA09));
        } else {
            this.A0A.setImageUrl(imageUrl);
        }
        this.A0A.setLayoutParams(marginLayoutParams);
        this.A0A.setAdTitleAndDescription(c3504cn.A03().A0I().A0F(), c3504cn.A03().A0I().A04());
        this.A0A.setCTAInfo(c3504cn.A03().A0J(), c3504cn.A04());
        this.A0A.A1W(c3504cn.A04());
        A05(us, xh, str, c3504cn);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3275Xu
    public final void AIV() {
        this.A0A.A1O();
    }
}
