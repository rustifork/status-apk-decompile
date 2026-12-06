package com.bytedance.adsdk.MY;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes9.dex */
public class hp<T> {
    public static Executor IlO = Executors.newCachedThreadPool();
    private volatile rp<T> Cc;
    private final Set<EV<Throwable>> EO;
    private final Set<EV<T>> MY;
    private final Handler tV;

    public hp(Callable<rp<T>> callable) {
        this(callable, false);
    }

    hp(Callable<rp<T>> callable, boolean z) {
        this.MY = new LinkedHashSet(1);
        this.EO = new LinkedHashSet(1);
        this.tV = new Handler(Looper.getMainLooper());
        this.Cc = null;
        if (z) {
            try {
                IlO((rp) callable.call());
                return;
            } catch (Throwable th) {
                IlO((rp) new rp<>(th));
                return;
            }
        }
        IlO.execute(new IlO(callable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(rp<T> rpVar) {
        if (this.Cc != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.Cc = rpVar;
        IlO();
    }

    public synchronized hp<T> IlO(EV<T> ev) {
        rp<T> rpVar = this.Cc;
        if (rpVar != null && rpVar.IlO() != null) {
            ev.IlO(rpVar.IlO());
        }
        this.MY.add(ev);
        return this;
    }

    public synchronized hp<T> MY(EV<T> ev) {
        this.MY.remove(ev);
        return this;
    }

    public synchronized hp<T> EO(EV<Throwable> ev) {
        rp<T> rpVar = this.Cc;
        if (rpVar != null && rpVar.MY() != null) {
            ev.IlO(rpVar.MY());
        }
        this.EO.add(ev);
        return this;
    }

    public synchronized hp<T> tV(EV<Throwable> ev) {
        this.EO.remove(ev);
        return this;
    }

    private void IlO() {
        this.tV.post(new Runnable() { // from class: com.bytedance.adsdk.MY.hp.1
            @Override // java.lang.Runnable
            public void run() {
                rp rpVar = hp.this.Cc;
                if (rpVar == null) {
                    return;
                }
                if (rpVar.IlO() != null) {
                    hp.this.IlO(rpVar.IlO());
                } else {
                    hp.this.IlO(rpVar.MY());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void IlO(T t) {
        Iterator it = new ArrayList(this.MY).iterator();
        while (it.hasNext()) {
            ((EV) it.next()).IlO(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void IlO(Throwable th) {
        ArrayList arrayList = new ArrayList(this.EO);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((EV) it.next()).IlO(th);
        }
    }

    private class IlO extends FutureTask<rp<T>> {
        IlO(Callable<rp<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                hp.this.IlO((rp) get());
            } catch (InterruptedException | ExecutionException e) {
                hp.this.IlO(new rp(e));
            }
        }
    }
}
