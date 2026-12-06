package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.view.View;
import android.webkit.WebView;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.סּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1204 implements InterfaceC0709 {
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ﻐ, reason: merged with bridge method [inline-methods] */
    public abstract void mo10794(JSONObject jSONObject, WebView webView, Activity activity);

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ﻛ, reason: merged with bridge method [inline-methods] */
    public abstract void mo10782(JSONObject jSONObject, WebView webView, Activity activity);

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ｋ, reason: merged with bridge method [inline-methods] */
    public abstract void mo10764(JSONObject jSONObject, WebView webView, Activity activity);

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ｋ, reason: merged with bridge method [inline-methods] */
    public abstract void mo10791(JSONObject jSONObject, WebView webView, Object obj, Activity activity);

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ﾇ, reason: merged with bridge method [inline-methods] */
    public abstract void mo10766(JSONObject jSONObject, WebView webView, Activity activity);

    /* JADX INFO: renamed from: ﾇ */
    public abstract void mo10881(JSONObject jSONObject, WebView webView, Object obj, Activity activity);

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ﾒ, reason: merged with bridge method [inline-methods] */
    public abstract void mo10788(JSONObject jSONObject, WebView webView, Activity activity);

    /* JADX INFO: renamed from: ﾒ */
    public abstract void mo10883(JSONObject jSONObject, WebView webView, Object obj, Activity activity);

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ﾇ */
    public /* bridge */ /* synthetic */ void mo10787(JSONObject jSONObject, View view, Q0 q0, Object obj) {
        mo10881(jSONObject, (WebView) view, (Object) q0, (Activity) obj);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ﾒ */
    public /* bridge */ /* synthetic */ void mo10793(JSONObject jSONObject, View view, Q0 q0, Object obj) {
        mo10883(jSONObject, (WebView) view, (Object) q0, (Activity) obj);
    }
}
