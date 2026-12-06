package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4741a;
    private final Map b;
    private final Map c;
    private final String d;

    public f0(String str, Map map, Map map2, String str2) {
        this.f4741a = str;
        this.b = map;
        this.c = map2;
        this.d = str2;
    }

    protected boolean a(Object obj) {
        return obj instanceof f0;
    }

    public String b() {
        return this.f4741a;
    }

    public Map c() {
        return this.c;
    }

    public Map d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (!f0Var.a(this)) {
            return false;
        }
        String strB = b();
        String strB2 = f0Var.b();
        if (strB != null ? !strB.equals(strB2) : strB2 != null) {
            return false;
        }
        Map mapD = d();
        Map mapD2 = f0Var.d();
        if (mapD != null ? !mapD.equals(mapD2) : mapD2 != null) {
            return false;
        }
        Map mapC = c();
        Map mapC2 = f0Var.c();
        if (mapC != null ? !mapC.equals(mapC2) : mapC2 != null) {
            return false;
        }
        String strA = a();
        String strA2 = f0Var.a();
        return strA != null ? strA.equals(strA2) : strA2 == null;
    }

    public int hashCode() {
        String strB = b();
        int iHashCode = strB == null ? 43 : strB.hashCode();
        Map mapD = d();
        int iHashCode2 = ((iHashCode + 59) * 59) + (mapD == null ? 43 : mapD.hashCode());
        Map mapC = c();
        int iHashCode3 = (iHashCode2 * 59) + (mapC == null ? 43 : mapC.hashCode());
        String strA = a();
        return (iHashCode3 * 59) + (strA != null ? strA.hashCode() : 43);
    }

    public String toString() {
        return "AxonEventModel(eventName=" + b() + ", parameters=" + d() + ", options=" + c() + ", errorMessage=" + a() + ")";
    }

    public String a() {
        return this.d;
    }
}
