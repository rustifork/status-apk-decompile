package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class hp {
    private final int EO;
    private final int IlO;
    private final int MY;
    private final int tV;

    public hp(JSONObject jSONObject) {
        this.IlO = jSONObject.optInt("auto_click", 0);
        this.MY = jSONObject.optInt("close_jump_probability", 0);
        this.EO = jSONObject.optInt("skip_jump_probability", 0);
        this.tV = jSONObject.optInt("hidden_bar", 0);
    }

    public int IlO() {
        return this.IlO;
    }

    public int MY() {
        int i = this.MY;
        if (i < 0 || i > 100) {
            return 0;
        }
        return i;
    }

    public int EO() {
        int i = this.EO;
        if (i < 0 || i > 100) {
            return 0;
        }
        return i;
    }

    public boolean tV() {
        return this.tV == 1;
    }

    public JSONObject Cc() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i = this.IlO;
            if (i == 1) {
                jSONObject.put("auto_click", i);
            }
            int i2 = this.MY;
            if (i2 > 0 && i2 <= 100) {
                jSONObject.put("close_jump_probability", i2);
            }
            int i3 = this.EO;
            if (i3 > 0 && i3 <= 100) {
                jSONObject.put("skip_jump_probability", i3);
            }
            if (this.tV == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static boolean IlO(oeT oet) {
        if (oet == null || !oet.xJ() || oet.XfO() == null) {
            return false;
        }
        return oet.XfO().tV();
    }
}
