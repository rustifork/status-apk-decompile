package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class tV implements EO {
    public int EO;
    public long IlO;
    public long MY;
    public int tV = 0;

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
            jSONObject.put("total_duration", this.IlO);
            jSONObject.put("buffers_time", this.MY);
            jSONObject.put("break_reason", this.EO);
            jSONObject.put("video_backup", this.tV);
        } catch (Throwable th) {
            oeT.EO("FeedBreakModel", th.getMessage());
        }
    }
}
