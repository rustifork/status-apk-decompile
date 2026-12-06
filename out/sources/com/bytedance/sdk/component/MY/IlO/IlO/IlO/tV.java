package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.rp;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends EV {
    public IlO DmF;
    public vCE lEW;

    public tV(EV.IlO ilO) {
        super(ilO);
        this.lEW = new vCE();
        this.DmF = new IlO(this.lEW.MY());
    }

    @Override // com.bytedance.sdk.component.MY.IlO.EV
    public com.bytedance.sdk.component.MY.IlO.tV IlO() {
        return this.lEW;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.EV
    public com.bytedance.sdk.component.MY.IlO.MY IlO(rp rpVar) {
        rpVar.IlO(this);
        if (rpVar == null || rpVar.MY() == null || rpVar.MY().IlO() == null || TextUtils.isEmpty(rpVar.MY().IlO().toString())) {
            return null;
        }
        if (IlO.IlO != null && IlO.IlO.MY() && this.DmF.Cc() && !"setting".equals(rpVar.vCE())) {
            MY my = new MY(rpVar, this.DmF);
            this.DmF.EO().add(my);
            return my;
        }
        MY my2 = new MY(rpVar, this.lEW);
        this.lEW.EO().add(my2);
        return my2;
    }
}
