package com.bytedance.adsdk.MY.IlO.MY;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends Bc<Integer> {
    public MY(List<com.bytedance.adsdk.MY.Bc.IlO<Integer>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public Integer IlO(com.bytedance.adsdk.MY.Bc.IlO<Integer> ilO, float f) {
        return Integer.valueOf(EO(ilO, f));
    }

    public int EO(com.bytedance.adsdk.MY.Bc.IlO<Integer> ilO, float f) {
        if (ilO.IlO == null || ilO.MY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.EO != null) {
            ilO.Bc.floatValue();
            tV();
            lEW();
            throw null;
        }
        return com.bytedance.adsdk.MY.vCE.MY.IlO(com.bytedance.adsdk.MY.vCE.Cc.MY(f, 0.0f, 1.0f), ilO.IlO.intValue(), ilO.MY.intValue());
    }

    public int DmF() {
        return EO(EO(), Cc());
    }
}
