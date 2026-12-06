package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class w2 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5112a;
    private final String b;
    private final boolean c;
    private final g3 d;

    w2(String str, String str2, boolean z, g3 g3Var) {
        this.f5112a = str;
        this.b = str2;
        this.c = z;
        this.d = g3Var;
    }

    public String a() {
        return this.b;
    }

    public List b() {
        List listL = this.d.l();
        return (listL == null || listL.isEmpty()) ? Collections.singletonList(this.f5112a) : listL;
    }

    public String c() {
        return this.f5112a;
    }

    public g3 d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            w2 w2Var = (w2) obj;
            String str = this.f5112a;
            if (str == null ? w2Var.f5112a != null : !str.equals(w2Var.f5112a)) {
                return false;
            }
            String str2 = this.b;
            if (str2 == null ? w2Var.b != null : !str2.equals(w2Var.b)) {
                return false;
            }
            if (this.c == w2Var.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f5112a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.c ? 1 : 0);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(w2 w2Var) {
        return this.b.compareToIgnoreCase(w2Var.b);
    }
}
