package com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY;

import android.content.Context;
import com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    public static final ConcurrentHashMap<String, MY> IlO = new ConcurrentHashMap<>();

    public static synchronized void IlO(Context context, com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, IlO.InterfaceC0202IlO interfaceC0202IlO) {
        if (eo == null) {
            return;
        }
        ConcurrentHashMap<String, MY> concurrentHashMap = IlO;
        MY my = concurrentHashMap.get(eo.cl());
        if (my == null) {
            my = new MY(context, eo);
            concurrentHashMap.put(eo.cl(), my);
            new Object[]{"preloadVideo:  cache size = ", Integer.valueOf(eo.vCE()), eo.cl()};
        }
        my.IlO(interfaceC0202IlO);
        new Object[]{"preloadVideo:  cache size = ", Integer.valueOf(eo.vCE()), eo.cl()};
    }

    public static synchronized void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        MY myRemove = IlO.remove(eo.cl());
        if (myRemove != null) {
            myRemove.IlO(true);
        }
        new Object[]{"removePreload:  cache size = ", Integer.valueOf(eo.vCE()), eo.cl()};
    }
}
