package com.bytedance.sdk.component.Cc.Cc;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class Bc extends IlO {
    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        List<com.bytedance.sdk.component.Cc.EO.EO> linkedList;
        String strOeT = eo.oeT();
        Map<String, List<com.bytedance.sdk.component.Cc.EO.EO>> mapLEW = eo.cL().lEW();
        synchronized (mapLEW) {
            linkedList = mapLEW.get(strOeT);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
            }
        }
        synchronized (linkedList) {
            linkedList.add(eo);
            mapLEW.put(strOeT, linkedList);
            if (linkedList.size() <= 1) {
                eo.IlO(new tV());
            }
        }
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "check_duplicate";
    }
}
