package com.bytedance.adsdk.MY.EO.MY;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes9.dex */
public class NV implements EO {
    private final com.bytedance.adsdk.MY.EO.IlO.MY Bc;
    private final com.bytedance.adsdk.MY.EO.IlO.MY Cc;
    private final com.bytedance.adsdk.MY.EO.IlO.MY DmF;
    private final com.bytedance.adsdk.MY.EO.IlO.MY EO;
    private final boolean EV;
    private final String IlO;
    private final IlO MY;
    private final boolean NV;
    private final com.bytedance.adsdk.MY.EO.IlO.MY lEW;
    private final com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> tV;
    private final com.bytedance.adsdk.MY.EO.IlO.MY vCE;

    public enum IlO {
        STAR(1),
        POLYGON(2);

        private final int EO;

        IlO(int i) {
            this.EO = i;
        }

        public static IlO IlO(int i) {
            for (IlO ilO : values()) {
                if (ilO.EO == i) {
                    return ilO;
                }
            }
            return null;
        }
    }

    public NV(String str, IlO ilO, com.bytedance.adsdk.MY.EO.IlO.MY my, com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> hpVar, com.bytedance.adsdk.MY.EO.IlO.MY my2, com.bytedance.adsdk.MY.EO.IlO.MY my3, com.bytedance.adsdk.MY.EO.IlO.MY my4, com.bytedance.adsdk.MY.EO.IlO.MY my5, com.bytedance.adsdk.MY.EO.IlO.MY my6, boolean z, boolean z2) {
        this.IlO = str;
        this.MY = ilO;
        this.EO = my;
        this.tV = hpVar;
        this.Cc = my2;
        this.vCE = my3;
        this.Bc = my4;
        this.lEW = my5;
        this.DmF = my6;
        this.NV = z;
        this.EV = z2;
    }

    public String IlO() {
        return this.IlO;
    }

    public IlO MY() {
        return this.MY;
    }

    public com.bytedance.adsdk.MY.EO.IlO.MY EO() {
        return this.EO;
    }

    public com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> tV() {
        return this.tV;
    }

    public com.bytedance.adsdk.MY.EO.IlO.MY Cc() {
        return this.Cc;
    }

    public com.bytedance.adsdk.MY.EO.IlO.MY vCE() {
        return this.vCE;
    }

    public com.bytedance.adsdk.MY.EO.IlO.MY Bc() {
        return this.Bc;
    }

    public com.bytedance.adsdk.MY.EO.IlO.MY lEW() {
        return this.lEW;
    }

    public com.bytedance.adsdk.MY.EO.IlO.MY DmF() {
        return this.DmF;
    }

    public boolean NV() {
        return this.NV;
    }

    public boolean EV() {
        return this.EV;
    }

    @Override // com.bytedance.adsdk.MY.EO.MY.EO
    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.bWL(dmF, ilO, this);
    }
}
