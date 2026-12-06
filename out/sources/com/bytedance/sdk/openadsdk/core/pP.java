package com.bytedance.sdk.openadsdk.core;

/* JADX INFO: loaded from: classes9.dex */
public class pP {
    private static pP IlO;
    private com.bytedance.sdk.openadsdk.IlO.EO.MY Cc;
    private com.bytedance.sdk.openadsdk.core.model.oeT EO;
    private com.bytedance.sdk.openadsdk.core.model.IlO MY;
    private com.bytedance.sdk.openadsdk.IlO.Cc.IlO tV;
    private com.bytedance.sdk.openadsdk.IlO.tV.MY vCE;

    private pP() {
    }

    public static pP IlO() {
        if (IlO == null) {
            IlO = new pP();
        }
        return IlO;
    }

    public com.bytedance.sdk.openadsdk.core.model.oeT MY() {
        return this.EO;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        this.EO = oet;
    }

    public com.bytedance.sdk.openadsdk.IlO.Cc.IlO EO() {
        return this.tV;
    }

    public com.bytedance.sdk.openadsdk.IlO.EO.MY tV() {
        return this.Cc;
    }

    public com.bytedance.sdk.openadsdk.IlO.tV.MY Cc() {
        return this.vCE;
    }

    public void IlO(com.bytedance.sdk.openadsdk.IlO.EO.MY my) {
        this.Cc = my;
    }

    public void IlO(com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO) {
        this.tV = ilO;
    }

    public void IlO(com.bytedance.sdk.openadsdk.IlO.tV.MY my) {
        this.vCE = my;
    }

    public void vCE() {
        this.EO = null;
        this.MY = null;
        this.tV = null;
        this.Cc = null;
        this.vCE = null;
    }

    public com.bytedance.sdk.openadsdk.core.model.IlO Bc() {
        return this.MY;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        this.MY = ilO;
    }
}
