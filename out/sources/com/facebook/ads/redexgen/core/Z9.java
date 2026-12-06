package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class Z9 {
    public static ImageView A00(final C3537dL c3537dL, final C3180Ua c3180Ua, final AbstractC3812hy abstractC3812hy, final InterfaceC3268Xn interfaceC3268Xn, final Z5 z5, Handler handler, Z6 z6) {
        c3537dL.A0F().AAv(z5.name().toLowerCase(Locale.US));
        return abstractC3812hy.A2F() ? new Z4(c3537dL, handler, z6, abstractC3812hy.A1y(), new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Z7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3537dL c3537dL2 = c3537dL;
                C3180Ua c3180Ua2 = c3180Ua;
                InterfaceC3268Xn interfaceC3268Xn2 = interfaceC3268Xn;
                Z5 z52 = z5;
                AbstractC3812hy abstractC3812hy2 = abstractC3812hy;
                Z9.A04(c3537dL2, c3180Ua2, interfaceC3268Xn2, z52, abstractC3812hy2.A25(), abstractC3812hy2.A23());
            }
        }) : new ZA(c3537dL, new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Z8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3537dL c3537dL2 = c3537dL;
                C3180Ua c3180Ua2 = c3180Ua;
                InterfaceC3268Xn interfaceC3268Xn2 = interfaceC3268Xn;
                Z5 z52 = z5;
                AbstractC3812hy abstractC3812hy2 = abstractC3812hy;
                Z9.A04(c3537dL2, c3180Ua2, interfaceC3268Xn2, z52, abstractC3812hy2.A25(), abstractC3812hy2.A23());
            }
        });
    }

    public static ImageView A01(C3537dL c3537dL, C3180Ua c3180Ua, AbstractC3812hy abstractC3812hy, Z5 z5, InterfaceC3268Xn interfaceC3268Xn, Handler handler) {
        return A00(c3537dL, c3180Ua, abstractC3812hy, interfaceC3268Xn, z5, handler, Z6.A03);
    }

    public static void A04(C3537dL c3537dL, C3180Ua c3180Ua, InterfaceC3268Xn interfaceC3268Xn, Z5 z5, String str, N9 n9) {
        if (c3180Ua != null) {
            c3180Ua.A04(UZ.A0A, null);
        }
        c3537dL.A0F().AAu(z5.name().toLowerCase(Locale.US));
        if (O3.A00(c3537dL.A02()).A0O(c3537dL.A02(), true)) {
            interfaceC3268Xn.AAf(str, n9);
        } else {
            if (TextUtils.isEmpty(n9.A00())) {
                return;
            }
            WN.A0O(new WN(), c3537dL, WQ.A00(n9.A00()), str);
        }
    }
}
