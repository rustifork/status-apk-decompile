package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.26, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass26 extends AbstractC3043Or<C3610eX> implements SM {
    public C3537dL A00;
    public boolean A01;

    public AnonymousClass26(C3610eX c3610eX, C3537dL c3537dL) {
        super(c3610eX);
        this.A00 = c3537dL;
        this.A01 = false;
    }

    private void A00(int i) {
        if (!this.A01) {
            this.A00.A0F().A3n(i);
        }
        this.A01 = true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    public final void A07() {
        C3610eX c3610eXA08 = A08();
        int iIntValue = 0;
        if (c3610eXA08 == null) {
            A00(0);
            return;
        }
        View view = c3610eXA08.A0C;
        AbstractC3609eW abstractC3609eW = (AbstractC3609eW) c3610eXA08.A0E.get();
        int i = 1;
        boolean z = view == null;
        if (!z && abstractC3609eW != null) {
            C3611eY c3611eYA0E = C3610eX.A0E(view, c3610eXA08.A0A, this.A00);
            if (c3611eYA0E.A04()) {
                C3610eX.A05(c3610eXA08);
            } else {
                c3610eXA08.A00 = 0;
            }
            boolean z2 = c3610eXA08.A00 > c3610eXA08.A09;
            boolean wasViewable = c3610eXA08.A05 != null && c3610eXA08.A05.A04();
            if (z2 || !c3611eYA0E.A04()) {
                c3610eXA08.A05 = c3611eYA0E;
            }
            String strValueOf = String.valueOf(c3611eYA0E.A01());
            synchronized (c3610eXA08) {
                if (c3610eXA08.A06.containsKey(strValueOf)) {
                    iIntValue = ((Integer) c3610eXA08.A06.get(strValueOf)).intValue();
                }
                c3610eXA08.A06.put(strValueOf, Integer.valueOf(iIntValue + 1));
            }
            if (z2 && !wasViewable) {
                this.A01 = true;
                c3610eXA08.A03 = System.currentTimeMillis();
                if (c3610eXA08.A07) {
                    this.A00.A0F().A3o();
                }
                abstractC3609eW.A03();
                if (BuildConfigApi.isDebug() && AdInternalSettings.isVisibleAnimation()) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    view.startAnimation(alphaAnimation);
                }
                if (!c3610eXA08.A0F) {
                    return;
                }
            } else if (!z2 && wasViewable) {
                this.A01 = true;
                if (c3610eXA08.A07) {
                    this.A00.A0F().A3K(c3611eYA0E.A02());
                }
                abstractC3609eW.A00();
            } else {
                abstractC3609eW.A02();
                if (!this.A01 && c3610eXA08.A07) {
                    this.A00.A0F().A3m(c3611eYA0E.A02());
                }
                this.A01 = true;
            }
            if (!c3610eXA08.A08 && c3610eXA08.A04 != null) {
                c3610eXA08.A0B.postDelayed(c3610eXA08.A04, c3610eXA08.A02);
                return;
            }
            return;
        }
        if (c3610eXA08.A07) {
            if (!z) {
                i = 2;
            }
            A00(i);
        }
    }

    @Override // com.facebook.ads.redexgen.core.SM
    public final C3537dL A6e() {
        return this.A00;
    }
}
