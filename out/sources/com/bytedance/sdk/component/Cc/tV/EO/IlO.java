package com.bytedance.sdk.component.Cc.tV.EO;

import com.bytedance.sdk.component.Cc.EV;
import com.bytedance.sdk.component.Cc.xF;
import com.bytedance.sdk.component.Cc.zPa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class IlO<T> {
    private EO IlO;
    private xF MY;

    public IlO(EO eo, xF xFVar) {
        this.IlO = eo;
        this.MY = xFVar;
    }

    public void IlO(EV<T> ev) {
        try {
            xF xFVar = this.MY;
            if (xFVar != null) {
                xFVar.IlO("success", this.IlO);
            }
            String strXF = this.IlO.xF();
            Map<String, List<EO>> mapDmF = this.IlO.cl().DmF();
            List<EO> list = mapDmF.get(strXF);
            if (list == null) {
                zPa zpaLEW = this.IlO.lEW();
                if (zpaLEW != null) {
                    new StringBuilder("not repeat request listener is ").append(zpaLEW);
                    this.IlO.NV();
                    zpaLEW.IlO(ev);
                }
            } else {
                synchronized (list) {
                    list.size();
                    for (EO eo : list) {
                        zPa zpaLEW2 = eo.lEW();
                        if (zpaLEW2 != null) {
                            new StringBuilder("repeat request listener is ").append(zpaLEW2).append(" key is ");
                            eo.NV();
                            zpaLEW2.IlO(ev);
                        }
                    }
                    list.clear();
                    mapDmF.remove(strXF);
                }
            }
            xF xFVar2 = this.MY;
            if (xFVar2 != null) {
                xFVar2.MY("success", this.IlO);
            }
        } catch (Throwable unused) {
        }
    }

    public void IlO(int i, String str, Throwable th) {
        try {
            xF xFVar = this.MY;
            if (xFVar != null) {
                xFVar.IlO("failed", this.IlO);
            }
            String strXF = this.IlO.xF();
            Map<String, List<EO>> mapDmF = this.IlO.cl().DmF();
            List<EO> list = mapDmF.get(strXF);
            if (list == null) {
                zPa zpaLEW = this.IlO.lEW();
                if (zpaLEW != null) {
                    zpaLEW.IlO(i, str, th);
                }
            } else {
                synchronized (list) {
                    Iterator<EO> it = list.iterator();
                    while (it.hasNext()) {
                        zPa zpaLEW2 = it.next().lEW();
                        if (zpaLEW2 != null) {
                            new StringBuilder("repeat request listener is ").append(zpaLEW2);
                            zpaLEW2.IlO(i, str, th);
                        }
                    }
                    list.clear();
                    mapDmF.remove(strXF);
                }
            }
            xF xFVar2 = this.MY;
            if (xFVar2 != null) {
                xFVar2.MY("failed", this.IlO);
            }
        } catch (Throwable unused) {
        }
    }
}
