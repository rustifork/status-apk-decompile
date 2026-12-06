package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Bc implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    private final Object IlO;

    public Bc(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.IlO = Boolean.TRUE;
        } else if (str.equalsIgnoreCase("false")) {
            this.IlO = Boolean.FALSE;
        } else {
            if (str.equalsIgnoreCase("null")) {
                this.IlO = null;
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        return this.IlO;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.CONSTANT;
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.IlO + "]";
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public String MY() {
        Object obj = this.IlO;
        if (obj != null) {
            return obj.toString();
        }
        return "NULL";
    }
}
