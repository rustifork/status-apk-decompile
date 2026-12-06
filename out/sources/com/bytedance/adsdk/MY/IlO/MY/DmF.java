package com.bytedance.adsdk.MY.IlO.MY;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes9.dex */
public class DmF extends com.bytedance.adsdk.MY.Bc.IlO<PointF> {
    private final com.bytedance.adsdk.MY.Bc.IlO<PointF> EV;
    private Path NV;

    public DmF(com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.Bc.IlO<PointF> ilO) {
        super(bc, ilO.IlO, ilO.MY, ilO.EO, ilO.tV, ilO.Cc, ilO.vCE, ilO.Bc);
        this.EV = ilO;
        IlO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void IlO() {
        boolean z = (this.MY == 0 || this.IlO == 0 || !((PointF) this.IlO).equals(((PointF) this.MY).x, ((PointF) this.MY).y)) ? false : true;
        if (this.IlO == 0 || this.MY == 0 || z) {
            return;
        }
        this.NV = com.bytedance.adsdk.MY.vCE.vCE.IlO((PointF) this.IlO, (PointF) this.MY, this.EV.lEW, this.EV.DmF);
    }

    Path MY() {
        return this.NV;
    }
}
