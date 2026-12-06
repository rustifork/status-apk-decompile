package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public static void IlO(com.bytedance.sdk.openadsdk.core.model.IlO ilO, int i, boolean z) {
        if (ilO == null || ilO.tV() == null || ilO.tV().size() <= 0) {
            return;
        }
        if (i >= ilO.tV().size()) {
            i = 0;
        }
        oeT oet = ilO.tV().get(i);
        Context contextIlO = cl.IlO();
        IlO(oet, !TextUtils.isEmpty(z ? rp.IlO(contextIlO).IlO(oet) : tV.IlO(contextIlO).IlO(oet)), z);
    }

    public static void IlO(final oeT oet, final boolean z, final boolean z2) {
        com.bytedance.sdk.openadsdk.core.bWL.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                oeT oet2 = oet;
                if (oet2 == null || oet2.uAj()) {
                    return;
                }
                try {
                    Context contextIlO = cl.IlO();
                    AdSlot adSlotSsS = oet.ssS();
                    if (adSlotSsS != null) {
                        int iMY = Cc.MY();
                        if (iMY == 0 || iMY == 2) {
                            if (z2) {
                                hp.IlO(contextIlO).IlO(adSlotSsS.getCodeId(), oet);
                            } else {
                                Cc.IlO(contextIlO).IlO(adSlotSsS.getCodeId(), oet);
                            }
                        }
                        if (z) {
                            if (z2) {
                                hp.IlO(contextIlO).IlO(adSlotSsS);
                            } else {
                                Cc.IlO(contextIlO).IlO(adSlotSsS);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
