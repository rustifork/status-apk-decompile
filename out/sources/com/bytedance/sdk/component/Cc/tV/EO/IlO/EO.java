package com.bytedance.sdk.component.Cc.tV.EO.IlO;

import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class EO<K, V> {
    private final LinkedHashMap<K, SoftReference<V>> IlO = new LinkedHashMap<>(0, 0.75f, true);
    private int MY;

    public EO(int i) {
        this.MY = i;
    }

    public synchronized V IlO(K k) {
        V v = null;
        if (k == null) {
            return null;
        }
        if (this.MY <= 0) {
            return null;
        }
        SoftReference<V> softReference = this.IlO.get(k);
        if (softReference != null) {
            v = softReference.get();
            if (v != null) {
                return v;
            }
            this.IlO.remove(k);
        }
        return v;
    }

    public synchronized void IlO(K k, V v) {
        if (this.MY <= 0) {
            return;
        }
        if (k == null || v == null) {
            return;
        }
        this.IlO.put(k, new SoftReference<>(v));
        int size = this.IlO.size();
        int i = this.MY;
        if (size > i) {
            IlO((int) (((double) i) * 0.7d));
        }
    }

    public synchronized void IlO(int i) {
        int size = this.IlO.size() - i;
        if (size > 0) {
            Iterator<Map.Entry<K, SoftReference<V>>> it = this.IlO.entrySet().iterator();
            for (int i2 = 0; i2 < size; i2++) {
                it.next();
                it.remove();
            }
        }
        if (i == 0) {
            return;
        }
        Iterator<Map.Entry<K, SoftReference<V>>> it2 = this.IlO.entrySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getValue().get() == null) {
                it2.remove();
            }
        }
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxCount=%d,size=%d]", Integer.valueOf(this.MY), Integer.valueOf(this.IlO.size()));
    }
}
