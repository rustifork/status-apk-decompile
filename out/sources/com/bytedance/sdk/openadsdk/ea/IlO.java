package com.bytedance.sdk.openadsdk.ea;

import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.openadsdk.core.vAh;
import com.bytedance.sdk.openadsdk.tV.IlO.vCE;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public static void IlO() {
        if (mmj.vCE()) {
            mmj.IlO(new lEW("DailyTaskHelper") { // from class: com.bytedance.sdk.openadsdk.ea.IlO.1
                @Override // java.lang.Runnable
                public void run() {
                    IlO.EO();
                }
            });
        } else {
            EO();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void EO() {
        com.bytedance.sdk.openadsdk.tV.IlO.IlO.MY();
        vCE.IlO();
        vAh.IlO();
    }
}
