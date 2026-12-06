package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Path;
import com.bytedance.adsdk.MY.EO.MY.xF;
import com.bytedance.adsdk.MY.IlO.MY.IlO;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class es implements hp, IlO.InterfaceC0210IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.hp Cc;
    private final boolean EO;
    private final String MY;
    private final com.bytedance.adsdk.MY.DmF tV;
    private boolean vCE;
    private final Path IlO = new Path();
    private final MY Bc = new MY();

    public es(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.cl clVar) {
        this.MY = clVar.IlO();
        this.EO = clVar.EO();
        this.tV = dmF;
        com.bytedance.adsdk.MY.IlO.MY.hp hpVarIlO = clVar.MY().IlO();
        this.Cc = hpVarIlO;
        ilO.IlO(hpVarIlO);
        hpVarIlO.IlO(this);
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0210IlO
    public void IlO() {
        MY();
    }

    private void MY() {
        this.vCE = false;
        this.tV.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.bytedance.adsdk.MY.IlO.IlO.EO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(List<EO> list, List<EO> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            EO eo = list.get(i);
            if (eo instanceof oeT) {
                oeT oet = (oeT) eo;
                if (oet.MY() == xF.IlO.SIMULTANEOUSLY) {
                    this.Bc.IlO(oet);
                    oet.IlO(this);
                } else if (eo instanceof xF) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((xF) eo);
                }
            }
        }
        this.Cc.IlO((List<xF>) arrayList);
    }

    @Override // com.bytedance.adsdk.MY.IlO.IlO.hp
    public Path tV() {
        if (this.vCE) {
            return this.IlO;
        }
        this.IlO.reset();
        if (this.EO) {
            this.vCE = true;
            return this.IlO;
        }
        Path pathBc = this.Cc.Bc();
        if (pathBc == null) {
            return this.IlO;
        }
        this.IlO.set(pathBc);
        this.IlO.setFillType(Path.FillType.EVEN_ODD);
        this.Bc.IlO(this.IlO);
        this.vCE = true;
        return this.IlO;
    }
}
