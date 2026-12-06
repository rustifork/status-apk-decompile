package com.bytedance.adsdk.MY.IlO.MY;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class rp extends Bc<com.bytedance.adsdk.MY.Bc.EO> {
    private final com.bytedance.adsdk.MY.Bc.EO tV;

    public rp(List<com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.Bc.EO>> list) {
        super(list);
        this.tV = new com.bytedance.adsdk.MY.Bc.EO();
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.MY.Bc.EO IlO(com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.Bc.EO> ilO, float f) {
        if (ilO.IlO == null || ilO.MY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.bytedance.adsdk.MY.Bc.EO eo = ilO.IlO;
        com.bytedance.adsdk.MY.Bc.EO eo2 = ilO.MY;
        if (this.EO != null) {
            ilO.Bc.floatValue();
            tV();
            lEW();
            throw null;
        }
        this.tV.IlO(com.bytedance.adsdk.MY.vCE.Cc.IlO(eo.IlO(), eo2.IlO(), f), com.bytedance.adsdk.MY.vCE.Cc.IlO(eo.MY(), eo2.MY(), f));
        return this.tV;
    }
}
