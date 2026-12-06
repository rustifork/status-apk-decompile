package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3708g9 implements InterfaceC3063Pl {
    public static byte[] A01;
    public final /* synthetic */ C25846g A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-26, 4, Ascii.SI, Ascii.SI, 8, 7, -61, 4, Ascii.ETB, Ascii.ETB, 4, 6, Ascii.VT, -61, Ascii.DC2, 17, -61, 4, -61, 6, Ascii.VT, Ascii.FF, Ascii.SI, 7, -61, Ascii.SUB, Ascii.VT, Ascii.FF, 6, Ascii.VT, -61, Ascii.FF, Ascii.SYN, -61, 17, Ascii.DC2, Ascii.ETB, -61, 7, 8, Ascii.ETB, 4, 6, Ascii.VT, 8, 7, -35, -61, -53, -55, -44, -44, -51, -52, -120, -52, -51, -36, -55, -53, -48, -120, -41, -42, -120, -55, -42, -120, -55, -44, -38, -51, -55, -52, -31, -120, -52, -51, -36, -55, -53, -48, -51, -52, -120, -53, -48, -47, -44, -52, -120};
    }

    public C3708g9(C25846g c25846g) {
        this.A00 = c25846g;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final void A4C(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC3084Qg abstractC3084QgA0F = C25846g.A0F(view);
        if (abstractC3084QgA0F != null) {
            if (abstractC3084QgA0F.A0i() || abstractC3084QgA0F.A0l()) {
                abstractC3084QgA0F.A0V();
            } else {
                throw new IllegalArgumentException(A00(0, 48, 91) + abstractC3084QgA0F + this.A00.A1J());
            }
        }
        this.A00.attachViewToParent(view, i, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final void A5o(int i) {
        AbstractC3084Qg abstractC3084QgA0F;
        View view = A79(i);
        if (view != null && (abstractC3084QgA0F = C25846g.A0F(view)) != null) {
            if (!abstractC3084QgA0F.A0i() || abstractC3084QgA0F.A0l()) {
                abstractC3084QgA0F.A0Z(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 32) + abstractC3084QgA0F + this.A00.A1J());
            }
        }
        this.A00.detachViewFromParent(i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final View A79(int i) {
        return this.A00.getChildAt(i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final int A7A() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final AbstractC3084Qg A7D(View view) {
        return C25846g.A0F(view);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final int A9z(View view) {
        return this.A00.indexOfChild(view);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final void ADA(View view) {
        AbstractC3084Qg abstractC3084QgA0F = C25846g.A0F(view);
        if (abstractC3084QgA0F != null) {
            abstractC3084QgA0F.A0D(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final void ADv(View view) {
        AbstractC3084Qg abstractC3084QgA0F = C25846g.A0F(view);
        if (abstractC3084QgA0F != null) {
            abstractC3084QgA0F.A0E(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final void AHg() {
        int iA7A = A7A();
        for (int i = 0; i < iA7A; i++) {
            View viewA79 = A79(i);
            this.A00.A1g(viewA79);
            viewA79.clearAnimation();
        }
        this.A00.removeAllViews();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final void AHm(int i) {
        View childAt = this.A00.getChildAt(i);
        if (childAt != null) {
            this.A00.A1g(childAt);
            childAt.clearAnimation();
        }
        this.A00.removeViewAt(i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3063Pl
    public final void addView(View view, int i) {
        this.A00.addView(view, i);
        this.A00.A1f(view);
    }
}
