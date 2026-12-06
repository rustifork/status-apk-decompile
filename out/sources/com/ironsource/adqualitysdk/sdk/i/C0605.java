package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ԅ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0605 extends AbstractC0958 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f1553 = StringFog.decrypt("XkB3jbeao/FPXA==\n", "PS8Z49L5154=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String f1552 = StringFog.decrypt("Zw==\n", "FMjSA+qMjTI=\n") + UUID.randomUUID().toString().replace(StringFog.decrypt("Xg==\n", "c8TJMrc2ybo=\n"), "");

    public C0605(C1140 c1140) {
        this.f2634 = c1140;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m10942() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        return jSONObject.has(this.f1553);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m10943(String str) {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(this.f1553);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject2 != null) {
            return jSONObjectOptJSONObject2.optString(StringFog.decrypt("TB+1ywfmwDldJr7XEezbOA==\n", "L3DbpWKFtFY=\n"));
        }
        return null;
    }
}
