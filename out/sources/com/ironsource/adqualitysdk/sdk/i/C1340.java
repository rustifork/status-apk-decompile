package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1340 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f4035;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject f4036;

    public C1340(JSONObject jSONObject) {
        String string = UUID.randomUUID().toString();
        this.f4036 = jSONObject;
        this.f4035 = string;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m11358() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(StringFog.decrypt("okzdN3/e4DA=\n", "0iOuQzu/lFE=\n"), this.f4036);
        jSONObject.put(StringFog.decrypt("dSjoRA==\n", "AF2BIC4SWeE=\n"), this.f4035);
        return jSONObject;
    }

    public C1340(String str, JSONObject jSONObject) {
        this.f4036 = jSONObject;
        this.f4035 = str;
    }
}
