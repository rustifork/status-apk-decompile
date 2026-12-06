package com.bytedance.sdk.component.Cc.tV.MY;

import com.bytedance.sdk.component.Cc.xF;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class Cc implements vCE {
    @Override // com.bytedance.sdk.component.Cc.tV.MY.vCE
    public boolean IlO(com.bytedance.sdk.component.Cc.tV.EO.EO eo, xF xFVar, com.bytedance.sdk.component.Cc.tV.EO.IlO ilO) {
        List<com.bytedance.sdk.component.Cc.tV.EO.EO> copyOnWriteArrayList;
        String strXF = eo.xF();
        Map<String, List<com.bytedance.sdk.component.Cc.tV.EO.EO>> mapDmF = eo.cl().DmF();
        eo.rp();
        eo.IlO();
        synchronized (mapDmF) {
            copyOnWriteArrayList = mapDmF.get(strXF);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                mapDmF.put(strXF, copyOnWriteArrayList);
            }
        }
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(eo);
            if (copyOnWriteArrayList.size() <= 1) {
                return true;
            }
            eo.rp();
            eo.IlO();
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.Cc.tV.MY.vCE
    public String IlO() {
        return "check_duplicate";
    }
}
