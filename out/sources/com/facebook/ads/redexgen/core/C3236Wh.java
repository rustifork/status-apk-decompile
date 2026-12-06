package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3236Wh {
    public static String[] A05 = {"hdh4k6eZclrlxxYg19ck", "OIQuDIQFpzBifrZrtJIvg4BasUaQd63c", "6y0NffGMqcG8EugdtirNjkqg6svCH2Zl", "13Ua2r6CYJwc6p6BI5coDxRAaPqMz7yS", "7WkbYpbXunBRly3lB1oHckvOip2eqLp6", "2PYz6J8qU0vRqLO17bgOak7iCaiihwk", "gvpJ77qQnx", "SLFhDDNvl2CxgKHJ1vqMDyCxDe74woQD"};
    public boolean A00 = false;
    public final Handler A01 = new Handler(Looper.getMainLooper());
    public final AbstractC3812hy A02;
    public final C3537dL A03;
    public final Wf A04;

    public C3236Wh(C3537dL c3537dL, AbstractC3812hy abstractC3812hy, Wf wf) {
        this.A03 = c3537dL;
        this.A04 = wf;
        this.A02 = abstractC3812hy;
    }

    public static C3236Wh A00(C3537dL c3537dL, AbstractC3812hy abstractC3812hy, Wf wf) {
        Object creativeAsCtaLoggingHelper = c3537dL.A0I();
        if (creativeAsCtaLoggingHelper == null) {
            creativeAsCtaLoggingHelper = new C3236Wh(c3537dL, abstractC3812hy, wf);
            c3537dL.A0P(creativeAsCtaLoggingHelper);
        }
        return (C3236Wh) creativeAsCtaLoggingHelper;
    }

    public static boolean A01(C3537dL c3537dL) {
        return U7.A1b(c3537dL) && WN.A0I(c3537dL);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3235Wg A02(AbstractC3812hy abstractC3812hy) {
        boolean z;
        if (U7.A1h(this.A03)) {
            z = abstractC3812hy.A1W() && A01(this.A03);
            return new C3235Wg(z, z);
        }
        boolean zA1W = abstractC3812hy.A1W();
        if (zA1W) {
            boolean zA01 = A01(this.A03);
            String[] strArr = A05;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[2] = "D5RQoHah0ZffyX7n6MMHscTeZuBHZQ8g";
            strArr2[4] = "oKN8Sif1fTCm3hFJqGEcKAR8lt3N8fjA";
            z = zA01;
        }
        return new C3235Wg(zA1W, z);
    }

    public final void A03() {
        this.A00 = false;
        this.A01.removeCallbacksAndMessages(null);
    }
}
