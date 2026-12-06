package com.bytedance.adsdk.MY.EO.MY;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements EO {
    private final boolean Cc;
    private final com.bytedance.adsdk.MY.EO.IlO.vCE EO;
    private final String IlO;
    private final com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> MY;
    private final boolean tV;

    public MY(String str, com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> hpVar, com.bytedance.adsdk.MY.EO.IlO.vCE vce, boolean z, boolean z2) {
        this.IlO = str;
        this.MY = hpVar;
        this.EO = vce;
        this.tV = z;
        this.Cc = z2;
    }

    @Override // com.bytedance.adsdk.MY.EO.MY.EO
    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.vCE(dmF, ilO, this);
    }

    public String IlO() {
        return this.IlO;
    }

    public com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> MY() {
        return this.MY;
    }

    public com.bytedance.adsdk.MY.EO.IlO.vCE EO() {
        return this.EO;
    }

    public boolean tV() {
        return this.tV;
    }

    public boolean Cc() {
        return this.Cc;
    }
}
