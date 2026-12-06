package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.x;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: Dispatcher.java */
/* JADX INFO: loaded from: classes14.dex */
public final class m {
    static final /* synthetic */ boolean h = true;

    @Nullable
    private Runnable c;

    @Nullable
    private ExecutorService d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8106a = 64;
    private int b = 5;
    private final Deque<x.b> e = new ArrayDeque();
    private final Deque<x.b> f = new ArrayDeque();
    private final Deque<x> g = new ArrayDeque();

    public m(ExecutorService executorService) {
        this.d = executorService;
    }

    private int c(x.b bVar) {
        int i = 0;
        for (x.b bVar2 : this.f) {
            if (!bVar2.c().f && bVar2.d().equals(bVar.d())) {
                i++;
            }
        }
        return i;
    }

    public synchronized ExecutorService a() {
        if (this.d == null) {
            this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp Dispatcher", false));
        }
        return this.d;
    }

    public void b(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("max < 1: " + i);
        }
        synchronized (this) {
            this.b = i;
        }
        b();
    }

    public synchronized int c() {
        return this.f.size() + this.g.size();
    }

    public void a(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f8106a = i;
            }
            b();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    private boolean b() {
        int i;
        boolean z;
        if (!h && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<x.b> it = this.e.iterator();
            while (it.hasNext()) {
                x.b next = it.next();
                if (this.f.size() >= this.f8106a) {
                    break;
                }
                if (c(next) < this.b) {
                    it.remove();
                    arrayList.add(next);
                    this.f.add(next);
                }
            }
            z = c() > 0;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((x.b) arrayList.get(i)).a(a());
        }
        return z;
    }

    void a(x.b bVar) {
        synchronized (this) {
            this.e.add(bVar);
        }
        b();
    }

    synchronized void a(x xVar) {
        this.g.add(xVar);
    }

    private <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (b() || runnable == null) {
            return;
        }
        runnable.run();
    }

    public m() {
    }

    void b(x.b bVar) {
        a(this.f, bVar);
    }

    void b(x xVar) {
        a(this.g, xVar);
    }
}
