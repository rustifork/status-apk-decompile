package com.pgl.ssdk;

import com.pgl.ssdk.b1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes14.dex */
public class c1<T extends b1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9856a;
    private BlockingQueue<T> b = new LinkedBlockingQueue();

    private c1(int i) {
        this.f9856a = i;
    }

    public static c1 a(int i) {
        return new c1(i);
    }

    public T a() {
        return this.b.poll();
    }
}
