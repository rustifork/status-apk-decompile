package com.bytedance.adsdk.MY.IlO.MY;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends Bc<com.bytedance.adsdk.MY.EO.MY.tV> {
    private final com.bytedance.adsdk.MY.EO.MY.tV tV;

    public Cc(List<com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.EO.MY.tV>> list) {
        super(list);
        com.bytedance.adsdk.MY.EO.MY.tV tVVar = list.get(0).IlO;
        int iEO = tVVar != null ? tVVar.EO() : 0;
        this.tV = new com.bytedance.adsdk.MY.EO.MY.tV(new float[iEO], new int[iEO]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.MY.EO.MY.tV IlO(com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.EO.MY.tV> ilO, float f) {
        this.tV.IlO(ilO.IlO, ilO.MY, f);
        return this.tV;
    }
}
