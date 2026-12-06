package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class DmF {
    private JSONObject EO;
    private Context IlO;
    private JSONObject MY;
    private Map<String, Object> tV;

    public void IlO(Context context) {
        this.IlO = context;
    }

    public void IlO(JSONObject jSONObject) {
        this.MY = jSONObject;
    }

    public JSONObject IlO() {
        return this.EO;
    }

    public void MY(JSONObject jSONObject) {
        this.EO = jSONObject;
    }

    public Map<String, Object> MY() {
        return this.tV;
    }

    public void IlO(Map<String, Object> map) {
        this.tV = map;
    }
}
