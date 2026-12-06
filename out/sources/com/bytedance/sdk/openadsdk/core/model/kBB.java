package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class kBB {
    private int EO;
    private String IlO;
    private int MY;

    public String IlO() {
        return this.IlO;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public int MY() {
        return this.MY;
    }

    public void IlO(int i) {
        this.MY = i;
    }

    public int EO() {
        return this.EO;
    }

    public void MY(int i) {
        this.EO = i;
    }

    public static kBB IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        kBB kbb = new kBB();
        try {
            kbb.IlO(jSONObject.optString("agg_endcard_url", ""));
            kbb.IlO(Math.max(jSONObject.optInt("endcard_show_time", 0), 0));
            kbb.MY(jSONObject.optInt("multi_rv_skip_time", -1));
        } catch (Throwable unused) {
        }
        return kbb;
    }

    public JSONObject tV() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.IlO)) {
                jSONObject.put("agg_endcard_url", this.IlO);
            }
            int i = this.MY;
            if (i != -1) {
                jSONObject.put("endcard_show_time", i);
            }
            int i2 = this.EO;
            if (i2 != -1) {
                jSONObject.put("multi_rv_skip_time", i2);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
