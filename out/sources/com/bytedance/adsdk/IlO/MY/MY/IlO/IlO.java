package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends cl {
    public IlO() {
        super(com.bytedance.adsdk.IlO.MY.tV.EO.DIVISION);
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO;
        Object objIlO2 = this.IlO.IlO(map);
        if (objIlO2 == null || (objIlO = this.MY.IlO(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.IlO.MY.Cc.IlO.IlO.IlO((Number) objIlO2, (Number) objIlO);
    }
}
