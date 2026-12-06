package com.bytedance.adsdk.IlO;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Cc implements vCE {
    @Override // com.bytedance.adsdk.IlO.vCE
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public Boolean IlO(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return Boolean.FALSE;
        }
        try {
            Double.parseDouble(String.valueOf(objArr[0]));
            return Boolean.TRUE;
        } catch (NumberFormatException unused) {
            return Boolean.FALSE;
        }
    }
}
