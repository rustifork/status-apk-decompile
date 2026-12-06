package com.bytedance.sdk.openadsdk.core.NV.Cc;

import com.bytedance.adsdk.ugeno.core.zPa;
import com.bytedance.sdk.component.adexpress.MY.hp;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends hp {
    private float EO;
    private JSONObject IlO;
    private zPa MY;
    private float tV;

    public IlO(C0273IlO c0273IlO) {
        super(c0273IlO);
        this.IlO = c0273IlO.IlO;
        this.MY = c0273IlO.MY;
        this.EO = c0273IlO.EO;
        this.tV = c0273IlO.tV;
    }

    public float wPn() {
        return this.EO;
    }

    public float oc() {
        return this.tV;
    }

    public JSONObject vSq() {
        return this.IlO;
    }

    public zPa dY() {
        return this.MY;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NV.Cc.IlO$IlO, reason: collision with other inner class name */
    public static class C0273IlO extends hp.IlO {
        private float EO;
        private JSONObject IlO;
        private zPa MY;
        private float tV;

        public C0273IlO IlO(JSONObject jSONObject) {
            this.IlO = jSONObject;
            return this;
        }

        public C0273IlO IlO(zPa zpa) {
            this.MY = zpa;
            return this;
        }

        public C0273IlO IlO(float f) {
            this.EO = f;
            return this;
        }

        public C0273IlO MY(float f) {
            this.tV = f;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.MY.hp.IlO
        /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
        public IlO IlO() {
            return new IlO(this);
        }
    }
}
