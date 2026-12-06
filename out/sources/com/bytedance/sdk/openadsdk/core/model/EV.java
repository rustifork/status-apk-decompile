package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EV {
    private int EO;
    private String IlO;
    private String MY;

    public String IlO() {
        return this.IlO;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public String MY() {
        return this.MY;
    }

    public void MY(String str) {
        this.MY = str;
    }

    public int EO() {
        return this.EO;
    }

    public void IlO(int i) {
        this.EO = i;
    }

    public JSONObject tV() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.IlO);
            jSONObject.put("ft", this.EO);
            jSONObject.put("fu", this.MY);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
