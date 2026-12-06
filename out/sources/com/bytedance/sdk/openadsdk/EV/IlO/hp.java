package com.bytedance.sdk.openadsdk.EV.IlO;

import com.bytedance.sdk.component.IlO.cl;
import com.bytedance.sdk.openadsdk.core.vSq;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class hp extends com.bytedance.sdk.component.IlO.Cc<JSONObject, JSONObject> {
    private vSq IlO;

    public hp(vSq vsq) {
        this.IlO = vsq;
    }

    public static void IlO(cl clVar, vSq vsq) {
        clVar.IlO("sendLogV3", new hp(vsq));
    }

    @Override // com.bytedance.sdk.component.IlO.Cc
    public JSONObject IlO(JSONObject jSONObject, com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        new Object[]{"SendLogV3Method, params is:", jSONObject};
        this.IlO.NV(jSONObject);
        return null;
    }
}
