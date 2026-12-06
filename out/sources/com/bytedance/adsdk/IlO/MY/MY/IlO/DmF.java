package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class DmF extends cl {
    public DmF() {
        super(com.bytedance.adsdk.IlO.MY.tV.EO.LT);
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO;
        Object objIlO2 = this.IlO.IlO(map);
        if (objIlO2 == null || (objIlO = this.MY.IlO(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.IlO.MY.Cc.IlO.tV.IlO(objIlO2, (Number) objIlO);
    }
}
