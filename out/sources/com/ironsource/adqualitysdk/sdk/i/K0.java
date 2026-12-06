package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes13.dex */
public final class K0 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ L0 f263;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ boolean f264;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ String f265;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ WebView f266;

    public K0(L0 l0, WebView webView, String str, boolean z) {
        this.f263 = l0;
        this.f266 = webView;
        this.f265 = str;
        this.f264 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        AbstractC5073n.m10819(new J0(this, this.f266.getOriginalUrl(), this.f263.f268.mo10767(this.f266)));
    }
}
