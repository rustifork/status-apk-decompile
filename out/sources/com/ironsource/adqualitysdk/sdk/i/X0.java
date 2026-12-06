package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes13.dex */
public final class X0 extends WebChromeClient {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Y0 f320;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public boolean f321 = false;

    public X0(Y0 y0) {
        this.f320 = y0;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        this.f320.mo10760(webView, str2);
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        if (i != 100 || this.f321) {
            return;
        }
        this.f321 = true;
        this.f320.mo10759(webView);
    }
}
