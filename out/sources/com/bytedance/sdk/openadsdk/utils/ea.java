package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.NV;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ea implements com.bytedance.sdk.openadsdk.oem.IlO {
    private static boolean EO;
    private static final ea IlO = new ea();
    private static com.bytedance.sdk.openadsdk.component.reward.IlO.IlO MY;

    public static void IlO(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        com.bytedance.sdk.openadsdk.core.model.tl tlVarIWr = ilO.MY.IWr();
        if (tlVarIWr == null || !tlVarIWr.Bc()) {
            return;
        }
        MY = ilO;
        IPMiBroadcastReceiver iPMiBroadcastReceiverIlO = IPMiBroadcastReceiver.IlO(ilO.gQ);
        if (iPMiBroadcastReceiverIlO != null) {
            iPMiBroadcastReceiverIlO.IlO(IlO);
        }
    }

    public static void IlO() {
        if (MY == null) {
            return;
        }
        MY = null;
        IPMiBroadcastReceiver iPMiBroadcastReceiverIlO = IPMiBroadcastReceiver.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO());
        if (iPMiBroadcastReceiverIlO != null) {
            iPMiBroadcastReceiverIlO.IlO();
        }
        EO = false;
    }

    public static void MY() {
        EO = true;
    }

    @Override // com.bytedance.sdk.openadsdk.oem.IlO
    public void IlO(String str, final int i) {
        com.bytedance.sdk.openadsdk.core.model.tV tVVarVH;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = MY;
        if (ilO == null || (tVVarVH = ilO.MY.VH()) == null) {
            return;
        }
        String strEO = tVVarVH.EO();
        if (TextUtils.isEmpty(strEO) || !strEO.equals(str)) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ea.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                if (ea.MY == null || (i2 = i) <= 0 || i2 > 5) {
                    return;
                }
                boolean z = true;
                boolean z2 = i2 == 1;
                if (ea.EO) {
                    ea.MY.ssS.tV();
                    HashMap map = new HashMap();
                    map.put("click_scence", 4);
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(CampaignEx.JSON_NATIVE_VIDEO_CLICK, ea.MY.MY, new NV.IlO().IlO(), ea.MY.Cc, true, (Map<String, Object>) map, 1);
                } else {
                    z = z2;
                }
                if (z) {
                    ea.IlO();
                }
            }
        });
    }
}
