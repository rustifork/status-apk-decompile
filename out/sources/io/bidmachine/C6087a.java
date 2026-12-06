package io.bidmachine;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.bidmachine.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
class C6087a extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile C6087a f9987a;

    C6087a(int i) {
        super(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }

    public static C6087a a() {
        if (f9987a == null) {
            synchronized (C6087a.class) {
                if (f9987a == null) {
                    f9987a = new C6087a(Runtime.getRuntime().availableProcessors() * 2);
                }
            }
        }
        return f9987a;
    }
}
