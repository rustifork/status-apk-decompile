package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.গ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0721 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f1876;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1128 f1877;

    public C0721(C0617 c0617, C1128 c1128) {
        this.f1876 = c0617;
        this.f1877 = c1128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() throws JSONException {
        JSONObject jSONObject = (JSONObject) C0617.m10948(this.f1876).get(this.f1877.f3327.f2352);
        jSONObject.put(StringFog.decrypt("t0KbvA==\n", "3izyyLyzw9M=\n"), false);
        jSONObject.put(StringFog.decrypt("bno=\n", "CwLGwkXRALA=\n"), true);
    }
}
