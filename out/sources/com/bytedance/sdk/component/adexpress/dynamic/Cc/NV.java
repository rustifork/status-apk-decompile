package com.bytedance.sdk.component.adexpress.dynamic.Cc;

import com.bytedance.sdk.component.adexpress.dynamic.Cc.MY;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class NV {
    public static float IlO(float f) {
        return (float) Math.ceil((f * 16.0f) / 16.0f);
    }

    public static List<MY.IlO> IlO(float f, List<MY.IlO> list) {
        ArrayList<MY.IlO> arrayList = new ArrayList();
        Iterator<MY.IlO> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((MY.IlO) it.next().clone());
        }
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (MY.IlO ilO : arrayList) {
            if (ilO.MY) {
                i = (int) (i + ilO.IlO);
            } else {
                i2 = (int) (i2 + ilO.IlO);
                z = false;
            }
        }
        if (!z || f <= i) {
            float f2 = i;
            float f3 = f < f2 ? f / f2 : 1.0f;
            float f4 = f > f2 ? (f - f2) / i2 : 0.0f;
            if (f4 > 1.0f) {
                ArrayList arrayList2 = new ArrayList();
                boolean z2 = false;
                for (MY.IlO ilO2 : arrayList) {
                    if (!ilO2.MY && ilO2.EO != 0.0f && ilO2.IlO * f4 > ilO2.EO) {
                        ilO2.IlO = ilO2.EO;
                        ilO2.MY = true;
                        z2 = true;
                    }
                    arrayList2.add(ilO2);
                }
                if (z2) {
                    return IlO(f, arrayList2);
                }
            }
            int i3 = 0;
            for (MY.IlO ilO3 : arrayList) {
                if (ilO3.MY) {
                    ilO3.IlO = IlO(ilO3.IlO * f3);
                } else {
                    ilO3.IlO = IlO(ilO3.IlO * f4);
                }
                i3 = (int) (i3 + ilO3.IlO);
            }
            float f5 = i3;
            if (f5 < f) {
                float f6 = f - f5;
                for (int size = 0; size < arrayList.size() && f6 > 0.0f; size = (size + 1) % arrayList.size()) {
                    MY.IlO ilO4 = (MY.IlO) arrayList.get(size);
                    if ((f < f2 && ilO4.MY) || (f > f2 && !ilO4.MY)) {
                        ilO4.IlO += 0.0625f;
                        f6 -= 0.0625f;
                    }
                }
            }
        }
        return arrayList;
    }
}
