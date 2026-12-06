package com.bytedance.adsdk.IlO;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements vCE {
    @Override // com.bytedance.adsdk.IlO.vCE
    public Object IlO(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                String strValueOf = String.valueOf(obj);
                if (!TextUtils.isEmpty(strValueOf) && !TextUtils.equals(strValueOf, "null")) {
                    return strValueOf;
                }
            }
        }
        return null;
    }
}
