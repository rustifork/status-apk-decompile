package com.bytedance.adsdk.IlO.MY.MY.IlO;

/* JADX INFO: loaded from: classes9.dex */
public abstract class cl implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    protected com.bytedance.adsdk.IlO.MY.tV.EO EO;
    protected com.bytedance.adsdk.IlO.MY.MY.IlO IlO;
    protected com.bytedance.adsdk.IlO.MY.MY.IlO MY;

    protected cl(com.bytedance.adsdk.IlO.MY.tV.EO eo) {
        this.EO = eo;
    }

    public void IlO(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.IlO = ilO;
    }

    public void MY(com.bytedance.adsdk.IlO.MY.MY.IlO ilO) {
        this.MY = ilO;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.vCE.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public String MY() {
        return this.IlO.MY() + this.EO.IlO() + this.MY.MY();
    }

    public String toString() {
        return MY();
    }
}
