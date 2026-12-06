package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class bWL implements EO {
    private final String Cc;
    private final int EO;
    private long IlO;
    private long MY;
    private final int tV;

    public bWL(com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO) {
        this.EO = ilO.IlO();
        this.tV = ilO.MY();
        this.Cc = ilO.EO();
    }

    public void IlO(long j) {
        this.IlO = j;
    }

    public void MY(long j) {
        this.MY = j;
    }

    @Override // com.bytedance.sdk.openadsdk.tV.Cc.MY.EO
    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.IlO);
            jSONObject.put("total_duration", this.MY);
            jSONObject.put("error_code", this.EO);
            jSONObject.put("extra_error_code", this.tV);
            jSONObject.put("error_message", this.Cc);
        } catch (Throwable th) {
            oeT.EO("PlayErrorModel", th.getMessage());
        }
    }
}
