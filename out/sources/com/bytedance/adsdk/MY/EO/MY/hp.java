package com.bytedance.adsdk.MY.EO.MY;

/* JADX INFO: loaded from: classes9.dex */
public class hp implements EO {
    private final String IlO;
    private final com.bytedance.adsdk.MY.EO.IlO.hp<Float, Float> MY;

    public hp(String str, com.bytedance.adsdk.MY.EO.IlO.hp<Float, Float> hpVar) {
        this.IlO = str;
        this.MY = hpVar;
    }

    public String IlO() {
        return this.IlO;
    }

    public com.bytedance.adsdk.MY.EO.IlO.hp<Float, Float> MY() {
        return this.MY;
    }

    @Override // com.bytedance.adsdk.MY.EO.MY.EO
    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.cl(dmF, ilO, this);
    }
}
