package com.mbridge.msdk.config.component.load.downloader.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DownloadRequestQueue.java */
/* JADX INFO: loaded from: classes13.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, d> f7085a;
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<d>> b;
    private final AtomicInteger c;

    /* JADX INFO: compiled from: DownloadRequestQueue.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f7086a = new f();
    }

    public static f a() {
        return b.f7086a;
    }

    private int b() {
        return this.c.incrementAndGet();
    }

    public void c() {
    }

    private f() {
        this.f7085a = new ConcurrentHashMap<>();
        this.c = new AtomicInteger();
        this.b = new ConcurrentHashMap<>();
    }

    public synchronized void a(d dVar) {
        String strE = dVar.e();
        dVar.a(b());
        if (this.f7085a.containsKey(strE)) {
            dVar.b(dVar.i() != 7 ? 8 : 7);
            if (this.b.containsKey(strE)) {
                CopyOnWriteArrayList<d> copyOnWriteArrayList = this.b.get(strE);
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.add(dVar);
                    this.b.remove(strE);
                    this.b.put(strE, copyOnWriteArrayList);
                }
            } else {
                CopyOnWriteArrayList<d> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList2.add(dVar);
                this.b.put(strE, copyOnWriteArrayList2);
            }
        } else {
            dVar.b(dVar.i() != 7 ? 2 : 7);
            this.f7085a.put(strE, dVar);
            dVar.a(i.b().a().getDownloadTasks().submit(new h(dVar)));
        }
    }

    public synchronized void b(d dVar) {
        CopyOnWriteArrayList<d> copyOnWriteArrayListRemove;
        String strE = dVar.e();
        this.f7085a.remove(strE);
        if (this.b.containsKey(strE) && (copyOnWriteArrayListRemove = this.b.remove(strE)) != null && !copyOnWriteArrayListRemove.isEmpty()) {
            d dVarRemove = copyOnWriteArrayListRemove.remove(0);
            dVarRemove.b(2);
            this.f7085a.put(strE, dVarRemove);
            dVarRemove.a(i.b().a().getDownloadTasks().submit(new h(dVarRemove)));
            if (!copyOnWriteArrayListRemove.isEmpty()) {
                this.b.put(strE, copyOnWriteArrayListRemove);
            }
        }
    }

    public synchronized void a(String str) {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if (!TextUtils.isEmpty(str) && this.b.containsKey(str) && (copyOnWriteArrayList = this.b.get(str)) != null && !copyOnWriteArrayList.isEmpty()) {
            for (d dVar : copyOnWriteArrayList) {
                copyOnWriteArrayList.remove(dVar);
                dVar.b(dVar.c());
            }
            if (!copyOnWriteArrayList.isEmpty()) {
                this.b.remove(str);
                this.b.put(str, copyOnWriteArrayList);
            } else {
                this.b.remove(str);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            a(this.f7085a.get(str), str);
        }
    }

    private void a(d dVar, String str) {
        if (dVar != null) {
            dVar.a(dVar.c());
            this.f7085a.remove(str);
        }
    }
}
