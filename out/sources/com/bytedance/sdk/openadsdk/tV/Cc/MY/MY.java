package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements EO {
    private int EO;
    private long IlO;
    private long MY;
    private int tV;

    public void IlO(long j) {
        this.IlO = j;
    }

    public void MY(long j) {
        this.MY = j;
    }

    public void IlO(int i) {
        this.EO = i;
    }

    public void MY(int i) {
        this.tV = i;
    }

    @Override // com.bytedance.sdk.openadsdk.tV.Cc.MY.EO
    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.IlO);
            jSONObject.put("total_duration", this.MY);
            jSONObject.put("vbtt_skip_type", this.EO);
            jSONObject.put("skip_reason", this.tV);
        } catch (Throwable th) {
            oeT.EO("EndcardSkipModel", th.getMessage());
        }
    }
}
