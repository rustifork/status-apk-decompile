package com.bytedance.sdk.openadsdk.EV.IlO;

import com.bytedance.sdk.component.IlO.cl;
import com.bytedance.sdk.openadsdk.core.vSq;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class rp extends com.bytedance.sdk.component.IlO.Cc<JSONObject, JSONObject> {
    private final vSq IlO;

    public rp(vSq vsq) {
        this.IlO = vsq;
    }

    public static void IlO(cl clVar, vSq vsq) {
        clVar.IlO("commonConvert", new rp(vsq));
    }

    @Override // com.bytedance.sdk.component.IlO.Cc
    public JSONObject IlO(JSONObject jSONObject, com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        this.IlO.vCE(jSONObject);
        return null;
    }
}
