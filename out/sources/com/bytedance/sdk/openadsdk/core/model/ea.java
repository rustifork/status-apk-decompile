package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class ea {
    private IlO IlO;

    public ea(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable")) == null) {
            return;
        }
        this.IlO = new IlO(jSONObjectOptJSONObject.optJSONObject("components"));
    }

    public static boolean IlO(oeT oet) {
        ea eaVarFv;
        IlO ilO;
        return (oet == null || (eaVarFv = oet.Fv()) == null || (ilO = eaVarFv.IlO) == null || !ilO.IlO()) ? false : true;
    }

    public static IlO MY(oeT oet) {
        ea eaVarFv;
        if (oet == null || (eaVarFv = oet.Fv()) == null) {
            return null;
        }
        return eaVarFv.IlO;
    }

    public static class IlO {
        C0288IlO IlO;
        C0288IlO MY;

        public IlO(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.has("vertical")) {
                this.IlO = new C0288IlO(jSONObject.optJSONObject("vertical"));
            }
            if (jSONObject.has("horizontal")) {
                this.MY = new C0288IlO(jSONObject.optJSONObject("horizontal"));
            }
        }

        public boolean IlO() {
            C0288IlO c0288IlO = this.MY;
            if (c0288IlO != null && c0288IlO.IlO()) {
                return true;
            }
            C0288IlO c0288IlO2 = this.IlO;
            return c0288IlO2 != null && c0288IlO2.IlO();
        }

        public String IlO(boolean z) {
            if (z) {
                C0288IlO c0288IlO = this.IlO;
                if (c0288IlO != null) {
                    return c0288IlO.IlO;
                }
                return "";
            }
            C0288IlO c0288IlO2 = this.MY;
            if (c0288IlO2 != null) {
                return c0288IlO2.IlO;
            }
            return "";
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.ea$IlO$IlO, reason: collision with other inner class name */
        public static class C0288IlO {
            String IlO;

            public C0288IlO(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.IlO = jSONObject.optString("entry");
            }

            public boolean IlO() {
                return !TextUtils.isEmpty(this.IlO);
            }
        }
    }
}
