package com.bytedance.adsdk.MY;

import com.amazon.a.a.o.b.f;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class bWL<K, V> {
    private int Bc;
    private int Cc;
    private int EO;
    private final LinkedHashMap<K, V> IlO;
    private int MY;
    private int lEW;
    private int tV;
    private int vCE;

    protected int MY(K k, V v) {
        return 1;
    }

    protected V MY(K k) {
        return null;
    }

    public bWL(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.EO = i;
        this.IlO = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V IlO(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v = this.IlO.get(k);
            if (v != null) {
                this.Bc++;
                return v;
            }
            this.lEW++;
            V vMY = MY(k);
            if (vMY == null) {
                return null;
            }
            synchronized (this) {
                this.Cc++;
                vPut = this.IlO.put(k, vMY);
                if (vPut != null) {
                    this.IlO.put(k, vPut);
                } else {
                    this.MY += EO(k, vMY);
                }
            }
            if (vPut != null) {
                return vPut;
            }
            IlO(this.EO);
            return vMY;
        }
    }

    public final V IlO(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.tV++;
            this.MY += EO(k, v);
            vPut = this.IlO.put(k, v);
            if (vPut != null) {
                this.MY -= EO(k, vPut);
            }
        }
        IlO(this.EO);
        return vPut;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(int i) {
        while (true) {
            synchronized (this) {
                if (this.MY >= 0 && (!this.IlO.isEmpty() || this.MY == 0)) {
                    if (this.MY <= i || this.IlO.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.IlO.entrySet().iterator().next();
                    K key = next.getKey();
                    V value = next.getValue();
                    this.IlO.remove(key);
                    this.MY -= EO(key, value);
                    this.vCE++;
                } else {
                    break;
                }
            }
        }
    }

    private int EO(K k, V v) {
        int iMY = MY(k, v);
        if (iMY >= 0) {
            return iMY;
        }
        throw new IllegalStateException("Negative size: " + k + f.b + v);
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.Bc;
        i2 = this.lEW + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.EO), Integer.valueOf(this.Bc), Integer.valueOf(this.lEW), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
