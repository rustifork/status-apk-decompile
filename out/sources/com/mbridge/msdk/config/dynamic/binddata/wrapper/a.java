package com.mbridge.msdk.config.dynamic.binddata.wrapper;

import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

/* JADX INFO: compiled from: ObservableMap.java */
/* JADX INFO: loaded from: classes13.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<b<String>>> f7206a = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Object> b = new ConcurrentHashMap<>();

    public void b(String str, b<String> bVar) {
        try {
            a(str, bVar);
        } catch (Exception e) {
            q0.b("ObservableMap", "Failed to pre-register map observer: " + e.getMessage(), e);
        }
    }

    public Map<String, CopyOnWriteArrayList<b<String>>> c() {
        return this.f7206a;
    }

    public boolean d() {
        return this.b.isEmpty();
    }

    public Set<String> e() {
        return this.b.keySet();
    }

    public int f() {
        return this.b.size();
    }

    public Collection<Object> g() {
        return this.b.values();
    }

    public String toString() {
        return this.b.toString();
    }

    public void a(String str, b<String> bVar) {
        try {
            this.f7206a.computeIfAbsent(str, new Function() { // from class: com.mbridge.msdk.config.dynamic.binddata.wrapper.a$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return a.a((String) obj);
                }
            }).addIfAbsent(bVar);
        } catch (Exception e) {
            q0.b("ObservableMap", "Failed to add map observer: " + e.getMessage(), e);
        }
    }

    public Object c(Object obj) {
        return this.b.remove(obj);
    }

    public Map<String, Object> b() {
        return this.b;
    }

    public void b(Map<String, CopyOnWriteArrayList<b<String>>> map) {
        this.f7206a.clear();
        this.f7206a.putAll(map);
    }

    public Object b(Object obj) {
        return this.b.get(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CopyOnWriteArrayList a(String str) {
        return new CopyOnWriteArrayList();
    }

    public boolean a(Object obj) {
        return this.b.containsKey(obj);
    }

    public Set<Map.Entry<String, Object>> a() {
        return this.b.entrySet();
    }

    public void a(Map<? extends String, ?> map) {
        for (Map.Entry<? extends String, ?> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }

    public Integer a(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            this.b.put(str, obj);
            a(str, obj, str);
            return 1;
        } catch (Exception e) {
            q0.b("ObservableMap", e.getMessage(), e);
            return 0;
        }
    }

    public Integer a(String str, String str2, Object obj) {
        if (TextUtils.isEmpty(str2)) {
            return 0;
        }
        try {
            this.b.put(str2, obj);
            a(str, obj, str2);
            return 1;
        } catch (Exception e) {
            q0.b("ObservableMap", "Failed to notify map observers: " + e.getMessage(), e);
            return 0;
        }
    }

    private void a(final String str, final Object obj, String str2) {
        CopyOnWriteArrayList<b<String>> copyOnWriteArrayList;
        if (this.f7206a.containsKey(str) && (copyOnWriteArrayList = this.f7206a.get(str)) != null) {
            for (final b<String> bVar : copyOnWriteArrayList) {
                if (bVar instanceof d) {
                    View viewA = ((d) bVar).a();
                    if (viewA != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            bVar.a(str, obj);
                        } else {
                            viewA.post(new Runnable() { // from class: com.mbridge.msdk.config.dynamic.binddata.wrapper.a$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bVar.a(str, obj);
                                }
                            });
                        }
                    } else {
                        bVar.a(str, obj);
                    }
                } else {
                    bVar.a(str, obj);
                }
            }
        }
    }
}
