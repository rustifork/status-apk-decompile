package com.mbridge.msdk.thrid.okio;

/* JADX INFO: compiled from: SegmentPool.java */
/* JADX INFO: loaded from: classes14.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static o f8143a;
    static long b;

    private p() {
    }

    static o a() {
        synchronized (p.class) {
            o oVar = f8143a;
            if (oVar == null) {
                return new o();
            }
            f8143a = oVar.f;
            oVar.f = null;
            b -= 8192;
            return oVar;
        }
    }

    static void a(o oVar) {
        if (oVar.f == null && oVar.g == null) {
            if (oVar.d) {
                return;
            }
            synchronized (p.class) {
                long j = b + 8192;
                if (j > 65536) {
                    return;
                }
                b = j;
                oVar.f = f8143a;
                oVar.c = 0;
                oVar.b = 0;
                f8143a = oVar;
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}
