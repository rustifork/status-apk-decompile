package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes13.dex */
public final class Y0 implements InterfaceC0451 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final WeakHashMap f387;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final HashSet f388 = new HashSet();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final R0 f389;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f390;

    static {
        StringFog.decrypt("kyktbMR1/3StPztfw3X6\n", "xExPOq0QiDg=\n");
        f387 = new WeakHashMap();
    }

    public Y0(WebView webView, String str) {
        this.f390 = str;
        R0 r0 = new R0(webView);
        this.f389 = r0;
        m10774();
        new X0(this);
        WebView webView2 = (WebView) r0.f291.get();
        if (webView2 != null) {
            try {
                i1.m10798(webView2);
            } catch (Exception e) {
                AbstractC1303.m11318(R0.f288, StringFog.decrypt("9PN4lGsJiBHF9WOVfgm4EdPCYol2RIo33ehvlW0=\n", "sYEK+xkp73Q=\n"), (Throwable) e, false);
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10774() {
        R0 r0 = this.f389;
        W0 w0 = new W0(this);
        WebView webView = (WebView) r0.f291.get();
        if (webView != null) {
            try {
                P0 p0 = new P0(i1.m10797(webView), w0);
                r0.f290 = new WeakReference(p0);
                webView.setWebViewClient(p0);
                r0.f289 = true;
                return;
            } catch (Exception e) {
                AbstractC1303.m11318(R0.f288, StringFog.decrypt("SlYb34ONCJt7UADelo04m21yANWG7gOXakod\n", "DyRpsPGtb/4=\n"), (Throwable) e, false);
            }
        }
        r0.f289 = false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0451
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10759(WebView webView) {
        for (InterfaceC0451 interfaceC0451 : new HashSet(this.f388)) {
            if (interfaceC0451 != null) {
                interfaceC0451.mo10759(webView);
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0451
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10761(WebView webView, String str, String str2) {
        for (InterfaceC0451 interfaceC0451 : new HashSet(this.f388)) {
            if (interfaceC0451 != null) {
                interfaceC0451.mo10761(webView, str, str2);
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0451
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10762(WebView webView, String str, boolean z) {
        for (InterfaceC0451 interfaceC0451 : new HashSet(this.f388)) {
            if (interfaceC0451 != null) {
                interfaceC0451.mo10762(webView, str, z);
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0451
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10760(WebView webView, String str) {
        for (InterfaceC0451 interfaceC0451 : new HashSet(this.f388)) {
            if (interfaceC0451 != null) {
                interfaceC0451.mo10760(webView, str);
            }
        }
    }
}
