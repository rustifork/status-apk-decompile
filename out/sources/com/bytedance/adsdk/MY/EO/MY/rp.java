package com.bytedance.adsdk.MY.EO.MY;

/* JADX INFO: loaded from: classes9.dex */
public class rp implements EO {
    private final boolean Cc;
    private final com.bytedance.adsdk.MY.EO.IlO.MY EO;
    private final String IlO;
    private final com.bytedance.adsdk.MY.EO.IlO.MY MY;
    private final com.bytedance.adsdk.MY.EO.IlO.rp tV;

    public rp(String str, com.bytedance.adsdk.MY.EO.IlO.MY my, com.bytedance.adsdk.MY.EO.IlO.MY my2, com.bytedance.adsdk.MY.EO.IlO.rp rpVar, boolean z) {
        this.IlO = str;
        this.MY = my;
        this.EO = my2;
        this.tV = rpVar;
        this.Cc = z;
    }

    public String IlO() {
        return this.IlO;
    }

    public com.bytedance.adsdk.MY.EO.IlO.MY MY() {
        return this.MY;
    }

    public com.bytedance.adsdk.MY.EO.IlO.MY EO() {
        return this.EO;
    }

    public com.bytedance.adsdk.MY.EO.IlO.rp tV() {
        return this.tV;
    }

    public boolean Cc() {
        return this.Cc;
    }

    @Override // com.bytedance.adsdk.MY.EO.MY.EO
    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.zPa(dmF, ilO, this);
    }
}
