package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class J0 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ K0 f259;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Object f260;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f261;

    public J0(K0 k0, String str, Object obj) {
        this.f259 = k0;
        this.f261 = str;
        this.f260 = obj;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        WeakReference weakReference;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbstractC1232.f3789, this.f259.f265);
            jSONObject.put(AbstractC1232.f3788, StringFog.decrypt("Lwnu\n", "WH+NSRQL0Y4=\n"));
            jSONObject.put(AbstractC1232.f3800, this.f261);
            if (this.f259.f264) {
                jSONObject.put(AbstractC1232.f3799, true);
            }
        } catch (JSONException e) {
            AbstractC0522.m10901(StringFog.decrypt("tF7xg9FyOPOHc/K73HsqwA==\n", "4zuT1bgXT7I=\n"), StringFog.decrypt("5Ik6E3Fbo0rEmjwVbRzgW82SKxcjEbNXz8Fo\n", "oftIfAN7wDg=\n") + e.getLocalizedMessage());
        }
        K0 k0 = this.f259;
        M0 m0 = k0.f263.f268;
        WebView webView = k0.f266;
        Y0 y0 = m0.f274;
        m0.mo10793(jSONObject, webView, (y0 == null || (weakReference = y0.f389.f290) == null) ? null : (Q0) weakReference.get(), this.f260);
    }
}
