package com.bytedance.sdk.component.lEW;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes9.dex */
public class Bc<V> extends FutureTask<V> implements Comparable<Bc<V>> {
    private int IlO;
    private int MY;

    public Bc(Callable<V> callable, int i, int i2) {
        super(callable);
        this.IlO = i == -1 ? 5 : i;
        this.MY = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(Bc bc) {
        if (IlO() < bc.IlO()) {
            return 1;
        }
        return IlO() > bc.IlO() ? -1 : 0;
    }

    public int IlO() {
        return this.IlO;
    }
}
