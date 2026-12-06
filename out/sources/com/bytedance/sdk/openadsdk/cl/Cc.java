package com.bytedance.sdk.openadsdk.cl;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.bWL;

/* JADX INFO: loaded from: classes9.dex */
class Cc implements tV {
    private int Cc;
    private int EO;
    long IlO = System.currentTimeMillis();
    private tV MY;
    private int tV;

    public Cc(tV tVVar, int i, int i2, int i3) {
        this.MY = tVVar;
        this.EO = i;
        this.tV = i2;
        this.Cc = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.cl.tV
    public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
        com.bytedance.sdk.openadsdk.cl.MY.IlO ilOGeneratorModel = this.MY.generatorModel();
        ilOGeneratorModel.IlO(BuildConfig.VERSION_NAME);
        ilOGeneratorModel.IlO(this.EO);
        ilOGeneratorModel.MY(this.tV);
        ilOGeneratorModel.EO(this.Cc);
        ilOGeneratorModel.MY(this.IlO);
        ilOGeneratorModel.vCE(DmF.MY().Bc());
        ilOGeneratorModel.tV(bWL.tV());
        return ilOGeneratorModel;
    }
}
