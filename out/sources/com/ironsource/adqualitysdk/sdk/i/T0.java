package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: loaded from: classes13.dex */
public final class T0 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ U0 f299;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f300;

    public T0(U0 u0, String str) {
        this.f299 = u0;
        this.f300 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        WebView webView = this.f299.f303;
        String str = this.f300;
        String str2 = i1.f460;
        if (webView != null) {
            if (webView.getHandler() == null && webView.getRootView() == null) {
                return;
            }
            webView.loadUrl(AbstractC0701.m10990("R4UbKMN7vc9dkFcsxnmjjkyQAiuYOg==\n", "LeRtSbAYz6Y=\n", new StringBuilder(), str).append(StringFog.decrypt("lvKi6A==\n", "tNuL00al5HU=\n")).toString());
        }
    }
}
