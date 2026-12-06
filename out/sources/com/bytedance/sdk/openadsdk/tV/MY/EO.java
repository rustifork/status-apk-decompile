package com.bytedance.sdk.openadsdk.tV.MY;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements MY {
    MY IlO;

    @Override // com.bytedance.sdk.openadsdk.tV.MY.MY
    public void IlO(JSONObject jSONObject, long j) throws JSONException {
        MY my = this.IlO;
        if (my != null) {
            my.IlO(jSONObject, j);
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j);
    }
}
