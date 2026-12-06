package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class bWL extends cl {
    public bWL() {
        super(com.bytedance.adsdk.IlO.MY.tV.EO.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO = this.IlO.IlO(map);
        Object objIlO2 = this.MY.IlO(map);
        if (objIlO == null && objIlO2 == null) {
            return Boolean.FALSE;
        }
        if (objIlO == null && objIlO2 != null) {
            return Boolean.TRUE;
        }
        if (objIlO != null && objIlO2 == null) {
            return Boolean.TRUE;
        }
        if ((objIlO instanceof Number) && (objIlO2 instanceof Number)) {
            return Boolean.valueOf(!com.bytedance.adsdk.IlO.MY.Cc.IlO.MY.IlO((Number) objIlO, (Number) objIlO2));
        }
        return Boolean.valueOf(!objIlO.equals(objIlO2));
    }
}
