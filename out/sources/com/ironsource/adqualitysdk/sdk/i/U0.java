package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class U0 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ V0 f302;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ WebView f303;

    public U0(V0 v0, WebView webView) {
        this.f302 = v0;
        this.f303 = webView;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        String strReplace;
        JSONObject jSONObject;
        V0 v0 = this.f302;
        v0.getClass();
        String str = V0.f305.f297;
        try {
            String strDecrypt = StringFog.decrypt("UH4ZCqwMQRtUcxEWuQdDAk54DQ==\n", "CyVQROZJAk8=\n");
            C0605 c0605 = ((C1095) AbstractC1094.m11178()).f3219;
            synchronized (c0605) {
                jSONObject = c0605.f2635;
            }
            String strReplace2 = str.replace(strDecrypt, jSONObject.optString(StringFog.decrypt("+S3L\n", "k0SlTzbsZuw=\n"), c0605.f1552)).replace(StringFog.decrypt("w5o+C6hApA7Hiy4ZuA==\n", "mMF9ROUN60A=\n"), V0.f305.f296);
            strReplace = (v0.f307 ? strReplace2.replace(StringFog.decrypt("elYRcLMwFmlrXgl1\n", "IQ1UKOdiVzY=\n"), V0.f305.f295) : strReplace2.replace(StringFog.decrypt("TUjjhKcgGORcQPuB\n", "FhOm3PNyWbs=\n"), "")).replace(StringFog.decrypt("/Y61rKVEu6rymqS8oVmjtA==\n", "ptX24+sK/uk=\n"), v0.f308);
        } catch (Throwable th) {
            AbstractC0522.m10901(V0.f306, StringFog.decrypt("xHTNrNHdwrChYdq36Y7/scho1abAiZH+\n", "gQa/w6P9q94=\n") + th.getLocalizedMessage());
            strReplace = str;
        }
        AbstractC5073n.m10815(new T0(this, AbstractC0588.m10935(strReplace.getBytes())));
    }
}
