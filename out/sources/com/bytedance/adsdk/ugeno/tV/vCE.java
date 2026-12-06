package com.bytedance.adsdk.ugeno.tV;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    private IlO IlO;
    private List<IlO> MY;

    public IlO IlO() {
        return this.IlO;
    }

    public List<IlO> MY() {
        return this.MY;
    }

    public static class IlO {
        private Map<String, String> Cc;
        private String EO = "global";
        private String IlO;
        private String MY;
        private String tV;
        private Map<String, Object> vCE;

        public String IlO() {
            return this.EO;
        }

        public void IlO(String str) {
            this.EO = str;
        }

        public String MY() {
            return this.tV;
        }

        public void MY(String str) {
            this.tV = str;
        }

        public Map<String, String> EO() {
            return this.Cc;
        }

        public void IlO(Map<String, String> map) {
            this.Cc = map;
        }

        public void EO(String str) {
            this.IlO = str;
        }

        public String tV() {
            return this.IlO;
        }

        public void tV(String str) {
            this.MY = str;
        }

        public String Cc() {
            return this.MY;
        }

        public void MY(Map<String, Object> map) {
            this.vCE = map;
        }

        public String toString() {
            return "Action{scheme='" + this.EO + "', name='" + this.tV + "', params=" + this.Cc + ", host='" + this.MY + "', origin='" + this.IlO + "', extra=" + this.vCE + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static vCE IlO(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        vCE vce = new vCE();
        String strOptString = jSONObject.optString("on");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("handlers");
        vce.IlO = rp.IlO(strOptString, jSONObject2);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            IlO IlO2 = rp.IlO(jSONArrayOptJSONArray.optString(i), jSONObject2);
            if (IlO2 != null) {
                arrayList.add(IlO2);
            }
        }
        vce.MY = arrayList;
        return vce;
    }
}
