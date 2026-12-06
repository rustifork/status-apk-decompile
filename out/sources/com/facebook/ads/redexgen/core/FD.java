package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FD extends AbstractC3084Qg implements InterfaceC3275Xu {
    public static String[] A08 = {"biNTtjxa0xULALtZEUOcP", "rMVpYr4hwZgX", "y0rebd1hOaNR", "snwXdVXwO66aPvNuuMD2", "jxkMgVVp1g5", "Dcah1JX", "lglxOXHbCZFpcLf1TWQPAMUDis4zLCZx", "n80A5ryznQOlcAJIvKv7FeLq2ck19EHB"};
    public N3 A00;
    public AbstractC3609eW A01;
    public C3610eX A02;
    public C3610eX A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C3537dL A06;
    public final C25595h A07;

    public FD(C25595h c25595h, SparseBooleanArray sparseBooleanArray, C3610eX c3610eX, int i, C3537dL c3537dL, N3 n3) {
        super(c25595h);
        this.A06 = c3537dL;
        this.A07 = c25595h;
        this.A05 = sparseBooleanArray;
        this.A02 = c3610eX;
        this.A04 = i;
        this.A00 = n3;
    }

    private void A05(US us, XH xh, String str, C3504cn c3504cn) {
        if (this.A05.get(c3504cn.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            String[] strArr = A08;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "sEemyGdXpNnP2WRBMWcD";
            strArr2[0] = "kawPFcVLuq3VyedHvbBIc";
            this.A03 = null;
        }
        this.A01 = new FF(this, str, c3504cn, us, c3504cn.A04(), xh);
        this.A03 = new C3610eX(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new FE(this, c3504cn));
    }

    public final void A0p(C3504cn c3504cn, US us, SF sf, XH xh, String str, int i, int i2, int i3) {
        int iA02 = c3504cn.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(iA02));
        this.A07.setupNativeCtaExtension(c3504cn);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, -2);
        int rightMargin = iA02 == 0 ? i3 : i2;
        if (iA02 < this.A04 - 1) {
            i3 = i2;
        }
        String[] strArr = A08;
        if (strArr[1].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[1] = "ng4t5bAKqCWK";
        strArr2[2] = "n9xBZs9SEWUc";
        marginLayoutParams.setMargins(rightMargin, 0, i3, 0);
        String strA08 = c3504cn.A03().A0H().A08();
        String strA09 = c3504cn.A03().A0H().A09();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A07.A1T()) {
            this.A07.setVideoPlaceholderUrl(strA08);
            this.A07.setVideoUrl(sf.A0T(strA09));
        } else {
            this.A07.setImageUrl(strA08);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(c3504cn.A03().A0J(), c3504cn.A04());
        this.A07.A1U(c3504cn.A04());
        A05(us, xh, str, c3504cn);
    }

    public final void A0q(C3610eX c3610eX) {
        this.A02 = c3610eX;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3275Xu
    public final void AIV() {
        this.A07.A1O();
    }
}
