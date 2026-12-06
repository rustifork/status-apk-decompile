package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends cl {
    public Cc() {
        super(com.bytedance.adsdk.IlO.MY.tV.EO.GT_EQ);
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO;
        if (this.IlO.IlO(map) == null || (objIlO = this.MY.IlO(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.IlO.MY.Cc.IlO.tV.IlO(r0, (Number) objIlO)).booleanValue());
    }
}
