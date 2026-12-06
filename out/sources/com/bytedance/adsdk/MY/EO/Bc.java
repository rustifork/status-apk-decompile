package com.bytedance.adsdk.MY.EO;

import android.util.Pair;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: loaded from: classes9.dex */
public class Bc<T> {
    T IlO;
    T MY;

    public void IlO(T t, T t2) {
        this.IlO = t;
        this.MY = t2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return MY(pair.first, this.IlO) && MY(pair.second, this.MY);
    }

    private static boolean MY(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public int hashCode() {
        T t = this.IlO;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.MY;
        return iHashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.IlO + ServerSentEventKt.SPACE + this.MY + "}";
    }
}
