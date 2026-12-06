package com.bytedance.sdk.component.vCE.IlO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends IlO {
    private final Queue<String> EO;
    private final tV IlO;
    private final EO MY;

    public MY() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.EO = concurrentLinkedQueue;
        this.IlO = new vCE(concurrentLinkedQueue);
        this.MY = new EO();
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.tV
    public synchronized void IlO(com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO, int i) {
        tV tVVar;
        EO eo;
        if (i != 5) {
            if (lEW.Bc().zPa().IlO(lEW.Bc().vCE()) && (tVVar = this.IlO) != null && ilO != null) {
                tVVar.IlO(ilO, i);
            }
            eo = this.MY;
            if (eo != null && ilO != null) {
                eo.IlO(ilO, i);
            }
        } else {
            eo = this.MY;
            if (eo != null) {
                eo.IlO(ilO, i);
            }
        }
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.tV
    public synchronized void IlO(int i, List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list) {
        Iterator<com.bytedance.sdk.component.vCE.IlO.tV.IlO> it = list.iterator();
        while (it.hasNext()) {
            this.EO.remove(it.next().EO());
        }
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.IlO(i, list);
        }
        EO eo = this.MY;
        if (eo != null) {
            eo.IlO(i, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[Catch: all -> 0x0172, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:64:0x0148, B:67:0x014f, B:68:0x0153, B:70:0x0159, B:74:0x016b, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:19:0x0051, B:20:0x005c, B:22:0x0062, B:23:0x006c, B:25:0x0072, B:27:0x0082, B:28:0x008a, B:29:0x008e, B:31:0x0094, B:32:0x00a2, B:33:0x00ad, B:35:0x00b3, B:36:0x00c1, B:37:0x00c6, B:39:0x00cf, B:41:0x00d5, B:42:0x00d8, B:44:0x00e0, B:46:0x00e6, B:47:0x00ef, B:49:0x00f5, B:50:0x0103, B:52:0x010c, B:53:0x0110, B:55:0x0116, B:57:0x0122, B:58:0x0126, B:59:0x0131, B:61:0x0137), top: B:80:0x0001 }] */
    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.tV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> IlO(int i, int i2, List<String> list) {
        List list2;
        List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> listIlO = this.IlO.IlO(i, i2, list);
        if (listIlO != null && listIlO.size() != 0) {
            listIlO.size();
            if (i != 1) {
                list2 = listIlO;
                if (i == 2) {
                    List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> listMY = this.MY.MY((com.bytedance.sdk.component.vCE.IlO.tV.IlO) listIlO.get(0), listIlO.size());
                    list2 = listIlO;
                    if (listMY != null) {
                        list2 = listIlO;
                        if (listMY.size() != 0) {
                            listMY.size();
                            HashMap map = new HashMap();
                            for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO : listMY) {
                                map.put(ilO.EO(), ilO);
                            }
                            ArrayList arrayList = new ArrayList(this.EO);
                            for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO2 : listMY) {
                                Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (TextUtils.equals(ilO2.EO(), (String) it.next())) {
                                            map.remove(ilO2.EO());
                                            break;
                                        }
                                    }
                                }
                            }
                            for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO3 : listIlO) {
                                map.put(ilO3.EO(), ilO3);
                            }
                            listIlO.clear();
                            Iterator it2 = map.keySet().iterator();
                            while (it2.hasNext()) {
                                listIlO.add(map.get((String) it2.next()));
                            }
                            listMY.clear();
                            list2 = listIlO;
                        }
                    }
                }
            }
        } else {
            ArrayList<String> arrayList2 = new ArrayList(this.EO);
            if (list != null && !list.isEmpty()) {
                arrayList2.addAll(list);
            }
            List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> listIlO2 = this.MY.IlO(i, i2, arrayList2);
            if (listIlO2 != null && listIlO2.size() != 0) {
                HashMap map2 = new HashMap();
                for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO4 : listIlO2) {
                    map2.put(ilO4.EO(), ilO4);
                }
                arrayList2.size();
                if (arrayList2.size() != 0) {
                    for (String str : arrayList2) {
                        if (map2.get(str) != null) {
                            map2.remove(str);
                        }
                    }
                }
                listIlO2.clear();
                Iterator it3 = map2.keySet().iterator();
                while (it3.hasNext()) {
                    listIlO2.add(map2.get((String) it3.next()));
                }
            }
            list2 = listIlO2;
        }
        if (list2 != null && !list2.isEmpty()) {
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                this.EO.offer(((com.bytedance.sdk.component.vCE.IlO.tV.IlO) it4.next()).EO());
            }
            return list2;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.tV
    public synchronized boolean IlO(int i, boolean z) {
        if (this.IlO.IlO(i, z)) {
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.dY(), 1);
            return true;
        }
        if ((i != 1 && i != 2) || !this.MY.IlO(i, z)) {
            return false;
        }
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.lMM(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.tV
    public void IlO(int i, long j) {
        this.MY.IlO(i, j);
        this.IlO.IlO(i, j);
    }
}
