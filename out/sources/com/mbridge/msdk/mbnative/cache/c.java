package com.mbridge.msdk.mbnative.cache;

import com.mbridge.msdk.out.Campaign;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NativeCacheFactory.java */
/* JADX INFO: loaded from: classes13.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<Integer, b<String, List<Campaign>>> f7688a = new HashMap();

    public static b<String, List<Campaign>> a(int i) {
        if (f7688a.containsKey(Integer.valueOf(i))) {
            return f7688a.get(Integer.valueOf(i));
        }
        a aVar = new a(i);
        f7688a.put(Integer.valueOf(i), aVar);
        return aVar;
    }
}
