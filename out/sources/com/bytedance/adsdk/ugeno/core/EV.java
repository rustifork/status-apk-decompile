package com.bytedance.adsdk.ugeno.core;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EV {
    private EV Cc;
    private JSONObject EO;
    private com.bytedance.adsdk.ugeno.MY.EO IlO;
    private int MY;
    private EV tV;

    public com.bytedance.adsdk.ugeno.MY.EO IlO() {
        return this.IlO;
    }

    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        this.IlO = eo;
    }

    public int MY() {
        return this.MY;
    }

    public void IlO(int i) {
        this.MY = i;
    }

    public JSONObject EO() {
        return this.EO;
    }

    public void IlO(JSONObject jSONObject) {
        this.EO = jSONObject;
    }

    public EV tV() {
        return this.tV;
    }

    public void IlO(EV ev) {
        this.tV = ev;
    }

    public void MY(EV ev) {
        this.Cc = ev;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.IlO + ", mEventType=" + this.MY + ", mEvent=" + this.EO + AbstractJsonLexerKt.END_OBJ;
    }
}
