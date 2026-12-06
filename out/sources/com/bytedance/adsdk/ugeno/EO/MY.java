package com.bytedance.adsdk.ugeno.EO;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Cc;
import com.bytedance.adsdk.ugeno.EO.IlO;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static String IlO(String str, JSONObject jSONObject) {
        IlO ilOEO;
        IlO.InterfaceC0214IlO interfaceC0214IlOIlO;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (str.startsWith("${") && str.endsWith("}") && (ilOEO = Cc.IlO().EO()) != null && (interfaceC0214IlOIlO = ilOEO.IlO(str.substring(2, str.length() - 1))) != null) {
                    return (String) interfaceC0214IlOIlO.IlO(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
