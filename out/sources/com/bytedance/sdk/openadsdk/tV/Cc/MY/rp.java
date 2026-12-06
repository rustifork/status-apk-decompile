package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class rp implements EO {
    private long EO;
    private String IlO;
    private long MY;
    private long tV;

    public void IlO(String str) {
        this.IlO = str;
    }

    public void IlO(long j) {
        this.MY = j;
    }

    public void MY(long j) {
        this.EO = j;
    }

    public void EO(long j) {
        this.tV = j;
    }

    @Override // com.bytedance.sdk.openadsdk.tV.Cc.MY.EO
    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.IlO);
            jSONObject.put("preload_size", this.MY);
            jSONObject.put("load_time", this.EO);
            jSONObject.put("local_cache", this.tV);
        } catch (Throwable th) {
            oeT.EO("LoadVideoSuccessModel", th.getMessage());
        }
    }
}
