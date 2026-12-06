package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class DmF implements EO {
    private final String IlO;
    private final long MY;

    public DmF(String str, long j) {
        this.IlO = str;
        this.MY = j;
    }

    @Override // com.bytedance.sdk.openadsdk.tV.Cc.MY.EO
    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.IlO);
            jSONObject.put("preload_size", this.MY);
        } catch (Throwable th) {
            oeT.EO("LoadVideoCancelModel", th.getMessage());
        }
    }
}
