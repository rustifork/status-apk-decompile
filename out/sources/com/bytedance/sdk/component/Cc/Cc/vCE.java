package com.bytedance.sdk.component.Cc.Cc;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends IlO {
    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        byte[] bArrIlO;
        String strDmF = eo.DmF();
        if (eo.xF() || eo.es().DmF()) {
            bArrIlO = IlO(eo, strDmF);
        } else {
            bArrIlO = MY(eo, strDmF);
        }
        if (bArrIlO == null) {
            eo.IlO(new EV());
        } else {
            eo.IlO(new MY(bArrIlO, null));
            eo.cL().MY(eo.es()).IlO(strDmF, bArrIlO);
        }
    }

    private byte[] IlO(com.bytedance.sdk.component.Cc.EO.EO eo, String str) {
        eo.cL().EO(eo.es());
        Collection<com.bytedance.sdk.component.Cc.EO> collectionEO = eo.cL().EO();
        if (collectionEO == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.Cc.EO> it = collectionEO.iterator();
        while (it.hasNext()) {
            byte[] bArrIlO = it.next().IlO(str);
            if (bArrIlO != null) {
                return bArrIlO;
            }
        }
        return null;
    }

    private byte[] MY(com.bytedance.sdk.component.Cc.EO.EO eo, String str) {
        com.bytedance.sdk.component.Cc.EO EO = eo.cL().EO(eo.es());
        if (EO == null) {
            return null;
        }
        return EO.IlO(str);
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "disk_cache";
    }
}
