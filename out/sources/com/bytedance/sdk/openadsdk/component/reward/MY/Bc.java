package com.bytedance.sdk.openadsdk.component.reward.MY;

import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vAh;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    public static MY IlO(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        oeT oet = ilO.MY;
        if ((oet instanceof vAh) && ((vAh) oet).dvD()) {
            return new vCE(ilO);
        }
        if (OOq.cL(oet)) {
            return new NV(ilO);
        }
        if (lEW.IlO(oet) && !EO.IlO(oet)) {
            return new lEW(ilO);
        }
        if (DmF.IlO(oet)) {
            return new DmF(ilO);
        }
        if (NV.IlO(oet)) {
            return new NV(ilO);
        }
        if (tV.IlO(oet)) {
            return new tV(ilO);
        }
        if (EO.IlO(oet)) {
            return new EO(ilO);
        }
        return new Cc(ilO);
    }
}
