package com.bytedance.sdk.openadsdk.EV.IlO;

import com.bytedance.sdk.component.IlO.cl;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class NV extends com.bytedance.sdk.component.IlO.Cc<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.component.DmF.vCE> IlO;

    public static void IlO(cl clVar, com.bytedance.sdk.component.DmF.vCE vce) {
        clVar.IlO("preventTouchEvent", new NV(vce));
    }

    public NV(com.bytedance.sdk.component.DmF.vCE vce) {
        this.IlO = new WeakReference<>(vce);
    }

    @Override // com.bytedance.sdk.component.IlO.Cc
    public JSONObject IlO(JSONObject jSONObject, com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isPrevent", false);
            com.bytedance.sdk.component.DmF.vCE vce2 = this.IlO.get();
            if (vce2 != null) {
                vce2.setIsPreventTouchEvent(zOptBoolean);
                jSONObject2.put("success", true);
                return jSONObject2;
            }
            jSONObject2.put("success", false);
            return jSONObject2;
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
            return jSONObject2;
        }
    }
}
