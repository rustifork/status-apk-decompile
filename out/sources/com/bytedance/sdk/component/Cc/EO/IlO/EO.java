package com.bytedance.sdk.component.Cc.EO.IlO;

import com.amazon.a.a.o.b.f;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class EO<K, V> {
    private int Bc;
    private int Cc;
    private int EO;
    private final LinkedHashMap<K, SoftReference<V>> IlO;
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

    public EO(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.EO = i;
        this.IlO = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V IlO(K k) {
        V v;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            SoftReference<V> softReference = this.IlO.get(k);
            if (softReference != null) {
                v = softReference.get();
                if (v != null) {
                    this.Bc++;
                    return v;
                }
                this.IlO.remove(k);
            } else {
                v = null;
            }
            this.lEW++;
            V vMY = MY(k);
            if (vMY == null) {
                return null;
            }
            synchronized (this) {
                this.Cc++;
                SoftReference<V> softReferencePut = this.IlO.put(k, new SoftReference<>(vMY));
                if (softReferencePut != null) {
                    v = softReferencePut.get();
                }
                if (v != null) {
                    this.IlO.put(k, softReferencePut);
                } else {
                    this.MY += EO(k, vMY);
                }
            }
            if (v != null) {
                return v;
            }
            IlO(this.EO);
            return vMY;
        }
    }

    public final V IlO(K k, V v) {
        V v2;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.tV++;
            this.MY += EO(k, v);
            SoftReference<V> softReferencePut = this.IlO.put(k, new SoftReference<>(v));
            if (softReferencePut != null) {
                v2 = softReferencePut.get();
                if (v2 != null) {
                    this.MY -= EO(k, v2);
                }
            } else {
                v2 = null;
            }
        }
        IlO(this.EO);
        return v2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        android.util.Log.e("LruCache", "oom maybe occured, clear cache. size= " + r3.MY + ", maxSize: " + r4);
        r3.MY = 0;
        r3.IlO.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(int i) {
        while (true) {
            synchronized (this) {
                if (this.MY < 0 || (this.IlO.isEmpty() && this.MY != 0)) {
                    break;
                }
                if (this.MY <= i) {
                    return;
                }
                Map.Entry<K, SoftReference<V>> next = this.IlO.entrySet().iterator().next();
                if (next == null) {
                    return;
                }
                K key = next.getKey();
                SoftReference<V> value = next.getValue();
                this.IlO.remove(key);
                if (value != null) {
                    this.MY -= EO(key, value.get());
                }
                this.vCE++;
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
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.EO), Integer.valueOf(this.Bc), Integer.valueOf(this.lEW), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
