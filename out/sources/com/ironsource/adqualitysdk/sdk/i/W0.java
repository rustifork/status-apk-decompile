package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes13.dex */
public final class W0 extends WebViewClient {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ Y0 f312;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public boolean f315 = false;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public boolean f314 = false;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public String f313 = null;

    public W0(Y0 y0) {
        this.f312 = y0;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.f312.mo10759(webView);
        this.f315 = false;
        this.f314 = true;
        if (this.f313 == null) {
            this.f313 = webView.getOriginalUrl();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f312.mo10759(webView);
        this.f315 = true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.startsWith(this.f312.f390)) {
            this.f313 = webView.getOriginalUrl();
            String strSubstring = str.substring(this.f312.f390.length());
            Y0 y0 = this.f312;
            y0.mo10761(webView, y0.f390, strSubstring);
            return true;
        }
        if (this.f313 == null) {
            this.f313 = webView.getOriginalUrl();
        }
        this.f312.mo10762(webView, str, (this.f315 && this.f314) || !(webView.getOriginalUrl() == null || this.f313 == null || webView.getOriginalUrl().equals(this.f313)));
        this.f314 = true;
        this.f315 = false;
        return false;
    }
}
