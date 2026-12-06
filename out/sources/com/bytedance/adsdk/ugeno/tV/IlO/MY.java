package com.bytedance.adsdk.ugeno.tV.IlO;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements EO {
    private List<tV> IlO = new CopyOnWriteArrayList();

    @Override // com.bytedance.adsdk.ugeno.tV.IlO.EO
    public void IlO(tV tVVar) {
        this.IlO.add(tVVar);
    }

    @Override // com.bytedance.adsdk.ugeno.tV.IlO.EO
    public void IlO(String str) {
        if (this.IlO.isEmpty()) {
            return;
        }
        Iterator<tV> it = this.IlO.iterator();
        while (it.hasNext()) {
            it.next().IlO(str);
        }
    }
}
