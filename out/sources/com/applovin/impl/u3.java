package com.applovin.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class u3 {
    private static final Set c = new HashSet();
    private static final Map d = new HashMap();
    public static final u3 e;
    public static final u3 f;
    public static final u3 g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5090a;
    private Set b;

    public enum a {
        SESSION("session"),
        INSTALL("install");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5091a;

        a(String str) {
            this.f5091a = str;
        }

        public String b() {
            return this.f5091a;
        }
    }

    public interface b {
        Object a(Object obj);
    }

    static {
        a aVar = a.SESSION;
        e = a("ars", aVar, a.INSTALL);
        f = a("ar", aVar);
        g = a("ttdasi_ms", aVar);
    }

    private u3(String str, Set set) {
        this.f5090a = str;
        this.b = set;
    }

    protected boolean a(Object obj) {
        return obj instanceof u3;
    }

    public Set b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        if (!u3Var.a(this)) {
            return false;
        }
        String strA = a();
        String strA2 = u3Var.a();
        if (strA != null ? !strA.equals(strA2) : strA2 != null) {
            return false;
        }
        Set setB = b();
        Set setB2 = u3Var.b();
        return setB != null ? setB.equals(setB2) : setB2 == null;
    }

    public int hashCode() {
        String strA = a();
        int iHashCode = strA == null ? 43 : strA.hashCode();
        Set setB = b();
        return ((iHashCode + 59) * 59) + (setB != null ? setB.hashCode() : 43);
    }

    public String toString() {
        return this.f5090a;
    }

    public String a() {
        return this.f5090a;
    }

    private static u3 a(String str, a... aVarArr) {
        Set set = c;
        if (!set.contains(str)) {
            u3 u3Var = new u3(str, new HashSet(Arrays.asList(aVarArr)));
            set.add(str);
            d.put(str, u3Var);
            return u3Var;
        }
        throw new IllegalArgumentException("Key has already been used: " + str);
    }

    public boolean a(a aVar) {
        return this.b.contains(aVar);
    }

    public static u3 a(String str) {
        return (u3) d.get(str);
    }
}
