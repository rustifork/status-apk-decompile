package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class xF implements com.bytedance.adsdk.IlO.MY.MY.MY {
    private com.bytedance.adsdk.IlO.MY.MY.IlO EO;
    private com.bytedance.adsdk.IlO.MY.MY.IlO IlO;
    private com.bytedance.adsdk.IlO.MY.MY.IlO MY;

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO = this.IlO.IlO(map);
        if (objIlO == null) {
            return null;
        }
        if (((Boolean) objIlO).booleanValue()) {
            return this.MY.IlO(map);
        }
        return this.EO.IlO(map);
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.MY
    public void IlO(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.IlO = ilO;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.MY
    public void MY(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.MY = ilO;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.MY
    public void EO(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.EO = ilO;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public String MY() {
        return this.IlO.MY() + "?" + this.MY.MY() + ":" + this.EO.MY();
    }

    public String toString() {
        return MY();
    }
}
