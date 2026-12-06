package com.bytedance.adsdk.MY;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class es {
    private boolean IlO = false;
    private final Set<Object> MY = new IlO();
    private final Map<String, com.bytedance.adsdk.MY.vCE.tV> EO = new HashMap();
    private final Comparator<Pair<String, Float>> tV = new Comparator<Pair<String, Float>>() { // from class: com.bytedance.adsdk.MY.es.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = ((Float) pair.second).floatValue();
            float fFloatValue2 = ((Float) pair2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    void IlO(boolean z) {
        this.IlO = z;
    }

    public void IlO(String str, float f) {
        if (this.IlO) {
            com.bytedance.adsdk.MY.vCE.tV tVVar = this.EO.get(str);
            if (tVVar == null) {
                tVVar = new com.bytedance.adsdk.MY.vCE.tV();
                this.EO.put(str, tVVar);
            }
            tVVar.IlO(f);
            if (str.equals("__container")) {
                Iterator<Object> it = this.MY.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }
}
