package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.component.utils.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class lEW implements EO {
    private int EO;
    private long IlO;
    private long MY;

    public void IlO(long j) {
        this.IlO = j;
    }

    public void MY(long j) {
        this.MY = j;
    }

    public void IlO(int i) {
        this.EO = i;
    }

    @Override // com.bytedance.sdk.openadsdk.tV.Cc.MY.EO
    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.IlO);
            jSONObject.put("video_cache_size", this.MY);
            jSONObject.put("is_auto_play", this.EO);
        } catch (Throwable th) {
            oeT.EO("FeedPlayModel", th.getMessage());
        }
    }
}
