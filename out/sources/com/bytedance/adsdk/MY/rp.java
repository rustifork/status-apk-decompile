package com.bytedance.adsdk.MY;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class rp<V> {
    private final V IlO;
    private final Throwable MY;

    public rp(V v) {
        this.IlO = v;
        this.MY = null;
    }

    public rp(Throwable th) {
        this.MY = th;
        this.IlO = null;
    }

    public V IlO() {
        return this.IlO;
    }

    public Throwable MY() {
        return this.MY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp)) {
            return false;
        }
        rp rpVar = (rp) obj;
        if (IlO() != null && IlO().equals(rpVar.IlO())) {
            return true;
        }
        if (MY() == null || rpVar.MY() == null) {
            return false;
        }
        return MY().toString().equals(MY().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{IlO(), MY()});
    }
}
