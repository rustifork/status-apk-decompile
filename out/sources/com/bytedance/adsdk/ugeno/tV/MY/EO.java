package com.bytedance.adsdk.ugeno.tV.MY;

import com.bytedance.adsdk.ugeno.core.hp;
import com.bytedance.adsdk.ugeno.tV.vCE;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends IlO {
    private hp lEW;

    public EO(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
        super(eo, str, ilO);
    }

    @Override // com.bytedance.adsdk.ugeno.tV.MY.IlO
    public void IlO() {
        hp hpVarVAh = this.EO.vAh();
        this.lEW = hpVarVAh;
        if (hpVarVAh != null) {
            hpVarVAh.IlO(this.EO, this.Bc, this.MY);
        }
    }
}
