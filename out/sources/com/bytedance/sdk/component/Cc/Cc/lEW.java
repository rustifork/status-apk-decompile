package com.bytedance.sdk.component.Cc.Cc;

import com.bytedance.sdk.component.Cc.zPa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class lEW extends IlO {
    private String EO;
    private Throwable IlO;
    private int MY;

    public lEW(int i, String str, Throwable th) {
        this.MY = i;
        this.EO = str;
        this.IlO = th;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        eo.IlO(new com.bytedance.sdk.component.Cc.EO.IlO(this.MY, this.EO, this.IlO));
        String strOeT = eo.oeT();
        Map<String, List<com.bytedance.sdk.component.Cc.EO.EO>> mapLEW = eo.cL().lEW();
        List<com.bytedance.sdk.component.Cc.EO.EO> list = mapLEW.get(strOeT);
        if (list == null) {
            MY(eo);
            return;
        }
        synchronized (list) {
            Iterator<com.bytedance.sdk.component.Cc.EO.EO> it = list.iterator();
            while (it.hasNext()) {
                MY(it.next());
            }
            list.clear();
            mapLEW.remove(strOeT);
        }
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "failed";
    }

    private void MY(com.bytedance.sdk.component.Cc.EO.EO eo) {
        zPa zpaLEW = eo.lEW();
        if (zpaLEW != null) {
            zpaLEW.IlO(this.MY, this.EO, this.IlO);
        }
    }
}
