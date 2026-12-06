package com.bytedance.sdk.openadsdk.tV;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends IlO {
    public static final SimpleDateFormat EO = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public vCE(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.tV.IlO
    public JSONObject EO() {
        return this.MY;
    }
}
