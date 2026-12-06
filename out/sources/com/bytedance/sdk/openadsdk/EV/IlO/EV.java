package com.bytedance.sdk.openadsdk.EV.IlO;

import com.bytedance.sdk.component.IlO.cl;
import com.bytedance.sdk.component.IlO.tV;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EV extends com.bytedance.sdk.component.IlO.tV<JSONObject, JSONObject> {
    private long EO;
    private WeakReference<vSq> IlO;
    private oeT MY;
    private HashSet<Integer> tV = new HashSet<>();

    public static void IlO(cl clVar, final vSq vsq, final oeT oet) {
        clVar.IlO("requestDelayCallback", new tV.MY() { // from class: com.bytedance.sdk.openadsdk.EV.IlO.EV.1
            @Override // com.bytedance.sdk.component.IlO.tV.MY
            public com.bytedance.sdk.component.IlO.tV IlO() {
                return new EV(vsq, oet);
            }
        });
    }

    public EV(vSq vsq, oeT oet) {
        this.IlO = new WeakReference<>(vsq);
        this.MY = oet;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.IlO.tV
    public void IlO(JSONObject jSONObject, com.bytedance.sdk.component.IlO.vCE vce) throws Exception {
        vSq vsq = this.IlO.get();
        if (vsq == null || jSONObject == null) {
            EO();
            return;
        }
        vsq.IlO(new com.bytedance.sdk.openadsdk.rp.MY() { // from class: com.bytedance.sdk.openadsdk.EV.IlO.EV.2
            @Override // com.bytedance.sdk.openadsdk.rp.MY
            public void IlO(int i) {
                EV.this.tV.add(Integer.valueOf(i));
                if (EV.this.tV.size() >= EV.this.EO) {
                    try {
                        EV.this.IlO(new JSONObject());
                        EV.this.tV.clear();
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }
        });
        if (jSONObject.optInt("delay", -1) < 0) {
            return;
        }
        this.EO = r2 / 1000;
    }
}
