package com.bytedance.sdk.component.adexpress.dynamic.tV;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    public String EO;
    public List<IlO> IlO;
    public String MY;
    public String tV;

    public static class IlO {
        public int IlO;
        public JSONObject MY;
    }

    public static tV IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        tV tVVar = new tV();
        String strOptString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    IlO ilO = new IlO();
                    ilO.IlO = jSONObjectOptJSONObject.optInt("id");
                    ilO.MY = new JSONObject(jSONObjectOptJSONObject.optString("componentLayout"));
                    arrayList.add(ilO);
                }
            }
        } catch (JSONException unused) {
        }
        tVVar.IlO = arrayList;
        tVVar.MY = jSONObject.optString("diff_data");
        tVVar.EO = jSONObject.optString("style_diff");
        tVVar.tV = jSONObject.optString("tag_diff");
        return tVVar;
    }
}
