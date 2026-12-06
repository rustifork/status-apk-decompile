package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.inmobi.media.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class CallableC4377c6 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4546i6 f6367a;

    public CallableC4377c6(C4546i6 c4546i6) {
        this.f6367a = c4546i6;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.f6367a) {
            C4546i6 c4546i6 = this.f6367a;
            if (c4546i6.l == null) {
                return null;
            }
            while (c4546i6.k > c4546i6.j) {
                c4546i6.d((String) ((Map.Entry) c4546i6.i.entrySet().iterator().next()).getKey());
            }
            C4546i6 c4546i62 = this.f6367a;
            int i = c4546i62.m;
            if (i >= 2000 && i >= c4546i62.i.size()) {
                this.f6367a.c();
                this.f6367a.m = 0;
            }
            return null;
        }
    }
}
