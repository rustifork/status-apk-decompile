package com.mbridge.msdk.advanced.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MBNativeAdvancedWebViewCache.java */
/* JADX INFO: loaded from: classes12.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f6886a = new HashMap();

    public static void a(String str, boolean z) {
        f6886a.put(str, Boolean.valueOf(z));
    }

    public static void b(String str) {
        f6886a.remove(str);
    }

    public static boolean a(String str) {
        if (f6886a.containsKey(str)) {
            return f6886a.get(str).booleanValue();
        }
        return false;
    }
}
