package com.bytedance.sdk.openadsdk.kBB.MY;

import com.bytedance.sdk.openadsdk.core.EV.MY.EO;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.kBB.MY.Cc;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    public static void IlO(final oeT oet, final IlO ilO, final Cc.IlO ilO2) {
        oet.NI();
        mmj.EO(new com.bytedance.sdk.component.lEW.lEW("mrc_report") { // from class: com.bytedance.sdk.openadsdk.kBB.MY.tV.1
            @Override // java.lang.Runnable
            public void run() {
                if (oet.ct()) {
                    if (oet.pS()) {
                        com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(oet.qvT(), new EO.MY("show_urls", oet));
                    } else {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(oet);
                    }
                }
                String strIlO = zLG.IlO(oet);
                JSONObject jSONObject = new JSONObject();
                IlO ilO3 = ilO;
                if (ilO3 != null) {
                    try {
                        jSONObject.put("root_view", IlO.IlO(ilO3));
                        Cc.IlO ilO4 = ilO2;
                        if (ilO4 != null) {
                            if (ilO4.IlO != -1) {
                                jSONObject.put("dynamic_show_type", ilO2.IlO);
                            }
                            if (ilO2.MY != -1) {
                                com.bytedance.sdk.openadsdk.tV.EO.IlO(ilO2.MY + 1, jSONObject);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.tV.EO.MY(oet, strIlO, "mrc_show", jSONObject);
            }
        });
    }
}
