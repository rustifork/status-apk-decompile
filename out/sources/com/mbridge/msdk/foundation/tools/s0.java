package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: SameOptimizedController.java */
/* JADX INFO: loaded from: classes13.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7566a;
    private final Object b;
    private final Object c;
    private final Object d;
    public volatile JSONObject e;
    private String f;
    private volatile ConcurrentHashMap<String, Boolean> g;
    private volatile ConcurrentHashMap<String, Integer> h;
    private volatile ConcurrentHashMap<String, String> i;
    private volatile com.mbridge.msdk.setting.g j;

    /* JADX INFO: compiled from: SameOptimizedController.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final s0 f7567a = new s0();
    }

    public static s0 a() {
        return b.f7567a;
    }

    private static Integer b(String str, ConcurrentHashMap<String, Integer> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String c(String str, ConcurrentHashMap<String, String> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private ConcurrentHashMap<String, String> d() {
        synchronized (this.b) {
            if (this.i == null) {
                this.i = new ConcurrentHashMap<>();
            }
        }
        return this.i;
    }

    private boolean e() {
        return this.j.F() == 1;
    }

    private s0() {
        this.f7566a = new Object();
        this.b = new Object();
        this.c = new Object();
        this.d = new Object();
    }

    private int a(String str, String str2, int i) {
        if (!a(true)) {
            try {
                String strOptString = this.e.optString(str, "");
                if (!TextUtils.isEmpty(strOptString)) {
                    String strA = k0.a(strOptString);
                    if (!TextUtils.isEmpty(strA)) {
                        return new JSONObject(strA).optInt(str2, i);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return i;
    }

    private ConcurrentHashMap<String, Integer> c() {
        synchronized (this.f7566a) {
            if (this.h == null) {
                this.h = new ConcurrentHashMap<>();
            }
        }
        return this.h;
    }

    public int b(String str, int i) {
        Integer numValueOf;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMapC = c();
        Integer numB = b(str, concurrentHashMapC);
        if (numB != null) {
            return numB.intValue();
        }
        try {
            numValueOf = Integer.valueOf(a(str, i));
        } catch (Exception unused) {
            numValueOf = Integer.valueOf(i);
        }
        concurrentHashMapC.put(str, numValueOf);
        return numValueOf.intValue();
    }

    private int a(String str, int i) {
        if (!a(true)) {
            try {
                return this.e.optInt(str, i);
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public String b(String str, String str2, boolean z) {
        String strA;
        String strC;
        try {
            if (!TextUtils.isEmpty(str)) {
                ConcurrentHashMap<String, String> concurrentHashMapD = d();
                if (z && (strC = c(str, concurrentHashMapD)) != null) {
                    return strC;
                }
                try {
                    strA = a(str, str2, z);
                } catch (Exception unused) {
                    strA = str2;
                }
                concurrentHashMapD.put(str, strA);
                return strA;
            }
        } catch (Exception unused2) {
        }
        return str2;
    }

    private String a(String str, String str2, boolean z) {
        if (!a(z)) {
            try {
                return this.e.optString(str, str2);
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    public boolean a(String str, boolean z) {
        try {
            return b(str, z, true);
        } catch (Exception unused) {
            return z;
        }
    }

    private static Boolean a(String str, ConcurrentHashMap<String, Boolean> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean a(String str, boolean z, boolean z2) {
        if (!a(z2)) {
            try {
                return this.e.optInt(str, z ? 1 : 0) != 0;
            } catch (Exception unused) {
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047 A[Catch: all -> 0x005d, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:18:0x0043, B:20:0x0047, B:21:0x004f, B:9:0x000f, B:11:0x0017, B:13:0x0027, B:14:0x0033, B:17:0x0041), top: B:35:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(boolean z) {
        synchronized (this.d) {
            if (this.j == null || e() || !z) {
                try {
                    if (TextUtils.isEmpty(this.f)) {
                        String strB = com.mbridge.msdk.foundation.controller.c.n().b();
                        this.f = strB;
                        if (TextUtils.isEmpty(strB)) {
                            this.f = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("app_id");
                        }
                    }
                    this.j = com.mbridge.msdk.setting.i.b().d(this.f);
                } catch (Exception unused) {
                    this.j = null;
                }
                if (this.j != null) {
                    this.e = this.j.p0();
                }
            } else if (this.j != null) {
            }
        }
        return this.j == null || this.e == null;
    }

    public int b(String str, String str2, int i) {
        Integer numValueOf;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String str3 = str + "_" + str2;
                ConcurrentHashMap<String, Integer> concurrentHashMapC = c();
                Integer numB = b(str3, concurrentHashMapC);
                if (numB != null) {
                    return numB.intValue();
                }
                try {
                    numValueOf = Integer.valueOf(a(str, str2, i));
                } catch (Exception unused) {
                    numValueOf = Integer.valueOf(i);
                }
                concurrentHashMapC.put(str3, numValueOf);
                return numValueOf.intValue();
            }
            return b(str2, i);
        } catch (Exception unused2) {
            return i;
        }
    }

    public boolean b(String str, boolean z, boolean z2) {
        Boolean boolValueOf;
        Boolean boolA;
        try {
            if (!TextUtils.isEmpty(str)) {
                ConcurrentHashMap<String, Boolean> concurrentHashMapB = b();
                if (z2 && (boolA = a(str, concurrentHashMapB)) != null) {
                    return boolA.booleanValue();
                }
                try {
                    boolValueOf = Boolean.valueOf(a(str, z, z2));
                } catch (Exception unused) {
                    boolValueOf = Boolean.valueOf(z);
                }
                concurrentHashMapB.put(str, boolValueOf);
                return boolValueOf.booleanValue();
            }
        } catch (Exception unused2) {
        }
        return z;
    }

    private ConcurrentHashMap<String, Boolean> b() {
        synchronized (this.c) {
            if (this.g == null) {
                this.g = new ConcurrentHashMap<>();
            }
        }
        return this.g;
    }
}
