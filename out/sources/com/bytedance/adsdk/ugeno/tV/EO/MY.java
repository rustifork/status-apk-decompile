package com.bytedance.adsdk.ugeno.tV.EO;

import com.bytedance.adsdk.ugeno.tV.vCE;
import com.facebook.react.uimanager.ViewProps;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends com.bytedance.adsdk.ugeno.tV.MY.IlO {
    public MY(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
        super(eo, str, ilO);
    }

    @Override // com.bytedance.adsdk.ugeno.tV.MY.IlO
    public void IlO() {
        if (this.EO == null) {
            return;
        }
        int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.vCE.get(ViewProps.POSITION), 0);
        com.bytedance.adsdk.ugeno.MY.EO eoMY = this.EO.MY(this.EO);
        if (eoMY == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.MY.EO eoTV = eoMY.tV("SwiperView");
        if (eoTV instanceof com.bytedance.adsdk.ugeno.MY) {
            ((com.bytedance.adsdk.ugeno.MY) eoTV).IlO(iIlO);
        }
    }
}
