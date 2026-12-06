package com.bytedance.sdk.openadsdk.tV.IlO;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.a.a.h.a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public int tV;
    public AtomicInteger IlO = new AtomicInteger(0);
    public AtomicInteger MY = new AtomicInteger(0);
    public AtomicLong EO = new AtomicLong(0);
    public AtomicInteger Cc = new AtomicInteger(0);
    public Map<Integer, Integer> vCE = new HashMap();
    public AtomicBoolean Bc = new AtomicBoolean(false);

    public MY(int i) {
        this.tV = i;
    }

    JSONObject IlO() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.IlO.get());
            jSONObject.put("fail", this.MY.get());
            jSONObject.put("type", this.tV);
            jSONObject.put(TypedValues.TransitionType.S_DURATION, this.EO.get() / ((long) this.IlO.get()));
            JSONObject jSONObject2 = new JSONObject();
            if (this.vCE.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.vCE.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    JSONObject MY() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.IlO.get());
            jSONObject.put("fail", this.MY.get());
            jSONObject.put("type", this.tV);
            jSONObject.put(a.b, this.Cc.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
