package com.bytedance.sdk.openadsdk.EV.IlO;

import com.bytedance.sdk.component.IlO.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends com.bytedance.sdk.component.IlO.Cc<JSONObject, JSONObject> {
    private final WeakReference<vSq> IlO;

    public static void IlO(cl clVar, vSq vsq) {
        clVar.IlO("interactiveFinish", new vCE(vsq));
    }

    @Override // com.bytedance.sdk.component.IlO.Cc
    public JSONObject IlO(JSONObject jSONObject, com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<vSq> weakReference = this.IlO;
        if (weakReference != null && weakReference.get() != null) {
            vSq vsq = this.IlO.get();
            oeT oetTV = vsq.tV();
            try {
                boolean z = true;
                int i = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z = false;
                }
                int iOptInt = jSONObject.optInt("reduce_duration", -1);
                int iCQo = oetTV != null ? oetTV.CQo() : 0;
                if (iOptInt >= 0 && iCQo >= 0) {
                    iOptInt = Math.min(iOptInt, iCQo);
                } else if (iOptInt < 0) {
                    iOptInt = iCQo >= 0 ? iCQo : 0;
                }
                if (z) {
                    vsq.EO(iOptInt);
                } else {
                    i = -1;
                }
                jSONObject2.put("code", i);
                jSONObject2.put("reduce_duration", iOptInt);
                return jSONObject2;
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.EO("InteractiveFinishMethod", e.getMessage());
            }
        }
        return jSONObject2;
    }

    public vCE(vSq vsq) {
        this.IlO = new WeakReference<>(vsq);
    }
}
