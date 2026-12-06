package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.common.net.HttpHeaders;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class oeT {
    public static final String[] EO = {"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};
    public static int IlO = Integer.MIN_VALUE;
    public static int MY = Integer.MIN_VALUE;

    public static String IlO() {
        if (IlO == Integer.MIN_VALUE) {
            IlO = com.bytedance.sdk.openadsdk.core.DmF.Cc();
        }
        if (IlO < 0) {
            IlO = 0;
        }
        String[] strArr = EO;
        try {
            return strArr[IlO % strArr.length];
        } catch (Throwable unused) {
            return strArr[0];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0016, code lost:
    
        r2 = com.bytedance.sdk.openadsdk.utils.oeT.IlO + 1;
        com.bytedance.sdk.openadsdk.utils.oeT.IlO = r2;
        com.bytedance.sdk.openadsdk.core.DmF.IlO(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void IlO(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                String[] strArr = EO;
                if (i >= strArr.length) {
                    break;
                } else if (str.contains(strArr[i])) {
                    break;
                } else {
                    i++;
                }
            } finally {
            }
        }
        if (str.contains("/api/ad/union/sdk/settings/") || str.contains("/api/ad/union/sdk/strategies/adn")) {
            if (MY == Integer.MIN_VALUE) {
                MY = com.bytedance.sdk.openadsdk.core.DmF.vCE();
            }
            int i2 = MY + 1;
            MY = i2;
            if (i2 >= 3) {
                final String strVSq = com.bytedance.sdk.openadsdk.core.settings.hp.aP().vSq();
                final int i3 = MY;
                com.bytedance.sdk.openadsdk.core.settings.hp.aP().BES();
                MY = 0;
                com.bytedance.sdk.openadsdk.ea.EO.IlO();
                com.bytedance.sdk.openadsdk.ea.EO.IlO("clear_domain", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.utils.oeT.1
                    @Override // com.bytedance.sdk.openadsdk.ea.MY
                    public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("domain", strVSq);
                            jSONObject.put("times", i3);
                        } catch (Exception unused) {
                        }
                        return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("clear_domain").MY(jSONObject.toString());
                    }
                });
            }
            com.bytedance.sdk.openadsdk.core.DmF.MY(MY);
        }
    }

    public static synchronized void MY() {
        if (MY == 0) {
            return;
        }
        MY = 0;
        com.bytedance.sdk.openadsdk.core.DmF.MY(0);
    }

    public static void IlO(com.bytedance.sdk.component.DmF.vCE vce, String str) {
        HashMap map = new HashMap();
        map.put(HttpHeaders.REFERER, TTAdConstant.REQUEST_HEAD_REFERER);
        vce.IlO(str, map);
    }
}
