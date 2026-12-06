package com.bytedance.sdk.component.IlO;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class ea {
    private final Map<String, Object> IlO = new ConcurrentHashMap();

    public static ea IlO() {
        return new ea();
    }

    private ea() {
    }

    public ea IlO(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.IlO.put(str, obj);
        }
        return this;
    }

    public String MY() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.IlO.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
