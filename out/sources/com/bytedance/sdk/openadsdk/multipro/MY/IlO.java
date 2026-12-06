package com.bytedance.sdk.openadsdk.multipro.MY;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public long Bc;
    public long Cc;
    public boolean EO;
    public boolean IlO;
    public boolean MY;
    public boolean tV;
    public long vCE;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.MY.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0299IlO {
        IlO vCE();
    }

    public IlO IlO(boolean z) {
        this.tV = z;
        return this;
    }

    public IlO MY(boolean z) {
        this.IlO = z;
        return this;
    }

    public IlO EO(boolean z) {
        this.MY = z;
        return this;
    }

    public IlO tV(boolean z) {
        this.EO = z;
        return this;
    }

    public IlO IlO(long j) {
        this.Cc = j;
        return this;
    }

    public IlO MY(long j) {
        this.vCE = j;
        return this;
    }

    public IlO EO(long j) {
        this.Bc = j;
        return this;
    }

    public JSONObject IlO() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.IlO);
            jSONObject.put("isFromVideoDetailPage", this.MY);
            jSONObject.put("isFromDetailPage", this.EO);
            jSONObject.put(TypedValues.TransitionType.S_DURATION, this.Cc);
            jSONObject.put("totalPlayDuration", this.vCE);
            jSONObject.put("currentPlayPosition", this.Bc);
            jSONObject.put("isAutoPlay", this.tV);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static IlO IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        IlO ilO = new IlO();
        ilO.MY(jSONObject.optBoolean("isCompleted"));
        ilO.EO(jSONObject.optBoolean("isFromVideoDetailPage"));
        ilO.tV(jSONObject.optBoolean("isFromDetailPage"));
        ilO.IlO(jSONObject.optLong(TypedValues.TransitionType.S_DURATION));
        ilO.MY(jSONObject.optLong("totalPlayDuration"));
        ilO.EO(jSONObject.optLong("currentPlayPosition"));
        ilO.IlO(jSONObject.optBoolean("isAutoPlay"));
        return ilO;
    }
}
