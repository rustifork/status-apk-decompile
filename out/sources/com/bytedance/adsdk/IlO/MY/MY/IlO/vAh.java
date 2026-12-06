package com.bytedance.adsdk.IlO.MY.MY.IlO;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vAh implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    private final String IlO;

    public vAh(String str) {
        this.IlO = str;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        Object objIlO;
        if (map == null || map.size() <= 0 || (objIlO = IlO(this.IlO, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return objIlO;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.VARIABLE;
    }

    public String toString() {
        return "VariableNode [literals=" + this.IlO + "]";
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public String MY() {
        return this.IlO;
    }

    public Object IlO(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return IlO(str.split("\\."), 0, jSONObject);
    }

    private Object IlO(String[] strArr, int i, JSONObject jSONObject) {
        Object objOpt;
        if (strArr != null && strArr.length > 0 && i < strArr.length && jSONObject != null) {
            String str = strArr[i];
            int iIndexOf = str.indexOf("[");
            int iIndexOf2 = str.indexOf("]");
            if (iIndexOf < 0 || iIndexOf2 < 0 || iIndexOf > iIndexOf2) {
                objOpt = jSONObject.opt(str);
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                try {
                    int i2 = Integer.parseInt(str.substring(iIndexOf + 1, iIndexOf2));
                    Object objOpt2 = jSONObject.opt(strSubstring);
                    objOpt = objOpt2 instanceof JSONArray ? ((JSONArray) objOpt2).opt(i2) : null;
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
            if (i != strArr.length - 1) {
                if (objOpt instanceof String) {
                    try {
                        return IlO(strArr, i + 1, new JSONObject((String) objOpt));
                    } catch (JSONException unused2) {
                    }
                } else if (objOpt instanceof JSONObject) {
                    return IlO(strArr, i + 1, (JSONObject) objOpt);
                }
            }
            return objOpt;
        }
        return null;
    }
}
