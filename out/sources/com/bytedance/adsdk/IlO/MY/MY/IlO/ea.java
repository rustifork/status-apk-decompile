package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class ea implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    private Number IlO;

    public ea(String str) {
        if (str.indexOf(46) >= 0) {
            Float fValueOf = Float.valueOf(str);
            this.IlO = fValueOf;
            if (Float.isInfinite(fValueOf.floatValue())) {
                this.IlO = Double.valueOf(str);
                return;
            }
            return;
        }
        try {
            this.IlO = Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            this.IlO = Long.valueOf(str);
        }
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        return this.IlO;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.NUMBER;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public String MY() {
        return this.IlO.toString();
    }

    public String toString() {
        return MY();
    }
}
