package com.mbridge.msdk.tracker;

import android.util.Log;

/* JADX INFO: compiled from: ProcessorWrapper.java */
/* JADX INFO: loaded from: classes14.dex */
class q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f8202a;

    public q(g gVar) {
        this.f8202a = gVar;
    }

    @Override // com.mbridge.msdk.tracker.l
    public void a(e eVar) {
        if (y.b(this.f8202a)) {
            return;
        }
        this.f8202a.a(eVar);
    }

    @Override // com.mbridge.msdk.tracker.l
    public void b(e eVar) {
        if (y.b(this.f8202a)) {
            return;
        }
        try {
            h hVarJ = eVar.j();
            if (y.a(hVarJ)) {
                eVar.a(hVarJ.a(eVar));
            }
            this.f8202a.b(eVar);
        } catch (Exception e) {
            if (a.f8151a) {
                Log.e("TrackManager", "process event error", e);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.l
    public long[] a() {
        if (y.b(this.f8202a)) {
            return new long[]{0, 0};
        }
        return this.f8202a.a();
    }
}
