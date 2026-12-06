package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.WebView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class I0 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ L0 f254;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ boolean f255;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ String f256;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ WebView f257;

    public I0(L0 l0, WebView webView, String str, boolean z) {
        this.f254 = l0;
        this.f257 = webView;
        this.f256 = str;
        this.f255 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10758() {
        M0 m0 = this.f254.f268;
        if (m0.f275) {
            List list = m0.f278;
            if (list == null || list.isEmpty()) {
                L0 l0 = this.f254;
                WebView webView = this.f257;
                String str = this.f256;
                boolean z = this.f255;
                l0.getClass();
                AbstractC5073n.m10817(new K0(l0, webView, str, z));
                return;
            }
            Iterator it = this.f254.f268.f278.iterator();
            while (it.hasNext()) {
                if (this.f256.startsWith((String) it.next())) {
                    L0 l02 = this.f254;
                    WebView webView2 = this.f257;
                    String str2 = this.f256;
                    boolean z2 = this.f255;
                    l02.getClass();
                    AbstractC5073n.m10817(new K0(l02, webView2, str2, z2));
                    return;
                }
            }
        }
    }
}
