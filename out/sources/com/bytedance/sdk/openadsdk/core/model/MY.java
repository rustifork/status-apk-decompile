package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private boolean Cc;
    private String EO;
    private String IlO;
    private String MY;
    private String tV;

    public void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.IlO = jSONObject.optString(RewardPlus.ICON);
        this.MY = jSONObject.optString("text");
        this.EO = jSONObject.optString(CampaignEx.JSON_KEY_PRIVACY_URL);
        this.tV = jSONObject.optString("privacy_title");
    }

    public String IlO() {
        return this.IlO;
    }

    public String MY() {
        return this.MY;
    }

    public String EO() {
        return this.EO;
    }

    public String tV() {
        return this.tV;
    }

    public boolean Cc() {
        return this.Cc;
    }

    public void IlO(boolean z) {
        this.Cc = z;
    }

    public JSONObject vCE() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PRIVACY_URL, this.EO);
            jSONObject.put("privacy_title", this.tV);
            jSONObject.put("text", this.MY);
            jSONObject.put(RewardPlus.ICON, this.IlO);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
