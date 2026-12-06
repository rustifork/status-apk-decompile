package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ก, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0742 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0736 f2011;

    public C0742(C0736 c0736) {
        this.f2011 = c0736;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0530 c0530;
        boolean zMo10872;
        if (C0617.m10950(this.f2011.f1903).containsKey(this.f2011.f1910.f3327.f2352) || (c0530 = this.f2011.f1903.f1569) == null) {
            return;
        }
        AbstractC5073n.m10815(new C0593(c0530, this.f2011.f1910.f3327.f2352, EnumC0604.f1550));
        C0736 c0736 = this.f2011;
        JSONObject jSONObjectM10951 = C0617.m10951(c0736.f1903, c0736.f1910);
        try {
            jSONObjectM10951.put(StringFog.decrypt("9CvH\n", "lV20LLGJZso=\n"), false);
        } catch (JSONException unused) {
        }
        C0617.m10948(this.f2011.f1903).put(this.f2011.f1910.f3327.f2352, jSONObjectM10951);
        C0595 c0595M10925 = c0530.m10925(this.f2011.f1910.f3327.f2352);
        String strM10940 = c0595M10925 != null ? c0595M10925.m10940(c0595M10925.f1520) : null;
        C0617.m10950(this.f2011.f1903).put(this.f2011.f1910.f3327.f2352, strM10940);
        C1128 c1128 = this.f2011.f1910;
        synchronized (c1128) {
            zMo10872 = c1128.f3324.mo10872();
        }
        if (zMo10872) {
            ((C0544) this.f2011.f1903.m10959()).adQualitySdkInitFailed(ISAdQualityInitError.AD_NETWORK_SDK_REQUIRES_NEWER_AD_QUALITY_SDK, AbstractC1169.m11281("EdO/IuZzF9JD\n", "MbzNAogWYLc=\n", new StringBuilder().append(this.f2011.f1910.f3327.f2351).append(StringFog.decrypt("R98aNOjGpIkUxREx6A==\n", "Z6x+X8iwwfs=\n")).append(this.f2011.f1910.f3324.m10930()).append(StringFog.decrypt("m/DFRFJz3rnIovNaSHfAvZvxxF4HbMmuyOvPWwc=\n", "u4KgNScarNw=\n")).append(this.f2011.f1910.m11236())));
        }
        AbstractC1303.m11319(StringFog.decrypt("f8+pvSfiibxO7aa9I+aYoQ==\n", "PKDH00KB/dM=\n"), strM10940, null, true, true, false);
    }
}
