package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class vSq {
    public static void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, Double d) {
        if (oet == null || oet.tN() == null) {
            return;
        }
        Map<String, Object> mapTN = oet.tN();
        try {
            Object obj = oet.tN().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapTN.get("nurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d));
                }
                com.bytedance.sdk.openadsdk.core.cl.EO().IlO(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.oeT.EO("report Win error", new Object[0]);
        }
    }

    public static void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, Double d, String str, String str2) {
        if (oet == null || oet.tN() == null) {
            return;
        }
        Map<String, Object> mapTN = oet.tN();
        try {
            Object obj = oet.tN().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapTN.get("lurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_PRICE}", String.valueOf(d));
                }
                if (str != null) {
                    strReplace = strReplace.replace("${AUCTION_LOSS}", str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.cl.EO().IlO(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.oeT.EO("report Loss error", new Object[0]);
        }
    }
}
