package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｖ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1327 extends AbstractC0958 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f4016 = StringFog.decrypt("s0I+\n", "1jZKPepBi2c=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f4015 = StringFog.decrypt("ZjrRmw==\n", "A06l6OdS8QM=\n");

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f4014 = StringFog.decrypt("mm6dWmfi\n", "7hz8MxORxJc=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m11323() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        return jSONObject.optString(f4016);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final JSONObject m11324() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        return jSONObject.optJSONObject(f4014);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final JSONArray m11325() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        return jSONObject.optJSONArray(f4015);
    }
}
