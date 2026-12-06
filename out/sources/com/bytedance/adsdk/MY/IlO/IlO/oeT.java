package com.bytedance.adsdk.MY.IlO.IlO;

import com.bytedance.adsdk.MY.EO.MY.xF;
import com.bytedance.adsdk.MY.IlO.MY.IlO;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class oeT implements EO, IlO.InterfaceC0210IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> Bc;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> Cc;
    private final List<IlO.InterfaceC0210IlO> EO = new ArrayList();
    private final String IlO;
    private final boolean MY;
    private final xF.IlO tV;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> vCE;

    @Override // com.bytedance.adsdk.MY.IlO.IlO.EO
    public void IlO(List<EO> list, List<EO> list2) {
    }

    public oeT(com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.xF xFVar) {
        this.IlO = xFVar.IlO();
        this.MY = xFVar.vCE();
        this.tV = xFVar.MY();
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO = xFVar.tV().IlO();
        this.Cc = IlO;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO2 = xFVar.EO().IlO();
        this.vCE = IlO2;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO3 = xFVar.Cc().IlO();
        this.Bc = IlO3;
        ilO.IlO(IlO);
        ilO.IlO(IlO2);
        ilO.IlO(IlO3);
        IlO.IlO(this);
        IlO2.IlO(this);
        IlO3.IlO(this);
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0210IlO
    public void IlO() {
        for (int i = 0; i < this.EO.size(); i++) {
            this.EO.get(i).IlO();
        }
    }

    void IlO(IlO.InterfaceC0210IlO interfaceC0210IlO) {
        this.EO.add(interfaceC0210IlO);
    }

    xF.IlO MY() {
        return this.tV;
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> EO() {
        return this.Cc;
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> tV() {
        return this.vCE;
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> Cc() {
        return this.Bc;
    }

    public boolean vCE() {
        return this.MY;
    }
}
