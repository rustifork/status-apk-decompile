package com.bytedance.sdk.component.lEW.IlO;

import com.bytedance.sdk.component.lEW.IlO.EO;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes9.dex */
public class tV<T extends EO> {
    private int IlO;
    private BlockingQueue<T> MY = new LinkedBlockingQueue();

    public static tV IlO(int i) {
        return new tV(i);
    }

    private tV(int i) {
        this.IlO = i;
    }

    public T IlO() {
        return this.MY.poll();
    }

    public boolean IlO(T t) {
        if (t == null) {
            return false;
        }
        t.IlO();
        if (this.MY.size() >= this.IlO) {
            return false;
        }
        return this.MY.offer(t);
    }
}
