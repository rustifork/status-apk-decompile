package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.亅, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1177 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1163 f3461;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3462;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f3463;

    public C1177(C1163 c1163, String str, JSONObject jSONObject) {
        this.f3461 = c1163;
        this.f3463 = str;
        this.f3462 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1163 c1163 = this.f3461;
        String str = this.f3463;
        JSONObject jSONObject = this.f3462;
        if (c1163.f3425) {
            return;
        }
        C0962 c0962 = c1163.f3429.f1839.f4045;
        if (c0962 == null) {
            AbstractC0522.m10901(C1341.f4039, str + StringFog.decrypt("VG2muaiEjbcAI+Tt6ZmJtQ13oK7715+4ByOnovzXi6sRYr2o7A==\n", "dAPJzYj36Nk=\n"));
        } else {
            c0962.m11141(str, jSONObject);
        }
    }
}
