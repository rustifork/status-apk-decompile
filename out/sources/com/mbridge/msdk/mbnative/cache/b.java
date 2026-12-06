package com.mbridge.msdk.mbnative.cache;

import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.i;

/* JADX INFO: compiled from: AbsNativeCache.java */
/* JADX INFO: loaded from: classes13.dex */
public abstract class b<K, V> {
    public long a() {
        g gVarF = i.b().f(com.mbridge.msdk.foundation.controller.c.n().b());
        if (gVarF == null) {
            gVarF = i.b().a();
        }
        return gVarF.c0() * 1000;
    }

    public abstract V a(K k, int i);

    public abstract void a(K k, V v);

    public abstract void a(K k, V v, String str);

    public abstract void a(String str, Campaign campaign, String str2);

    public long b() {
        g gVarF = i.b().f(com.mbridge.msdk.foundation.controller.c.n().b());
        if (gVarF == null) {
            gVarF = i.b().a();
        }
        return gVarF.d0() * 1000;
    }

    public V b(K k, int i) {
        return null;
    }
}
