package com.bytedance.adsdk.MY.IlO.MY;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends Bc<Float> {
    public tV(List<com.bytedance.adsdk.MY.Bc.IlO<Float>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public Float IlO(com.bytedance.adsdk.MY.Bc.IlO<Float> ilO, float f) {
        return Float.valueOf(EO(ilO, f));
    }

    float EO(com.bytedance.adsdk.MY.Bc.IlO<Float> ilO, float f) {
        if (ilO.IlO == null || ilO.MY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.EO != null) {
            ilO.Bc.floatValue();
            tV();
            lEW();
            throw null;
        }
        return com.bytedance.adsdk.MY.vCE.Cc.IlO(ilO.vCE(), ilO.Bc(), f);
    }

    public float DmF() {
        return EO(EO(), Cc());
    }
}
