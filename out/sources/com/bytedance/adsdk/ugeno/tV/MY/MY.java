package com.bytedance.adsdk.ugeno.tV.MY;

import com.bytedance.adsdk.ugeno.tV.vCE;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends IlO {
    private List<com.bytedance.adsdk.ugeno.tV.IlO.tV> lEW;

    public MY(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
        super(eo, str, ilO);
        this.lEW = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.tV.MY.IlO
    public void IlO() {
        com.bytedance.adsdk.ugeno.tV.IlO.EO eoIlO;
        if (this.vCE == null || this.vCE.size() <= 0) {
            return;
        }
        String str = this.vCE.get("name");
        com.bytedance.adsdk.ugeno.tV.IlO.IlO ilOZLG = this.EO.zLG();
        if (ilOZLG == null || (eoIlO = ilOZLG.IlO(str)) == null) {
            return;
        }
        eoIlO.IlO(str);
    }
}
