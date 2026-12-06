package com.google.android.play.integrity.internal;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes12.dex */
final class x extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f5502a;

    x(ae aeVar) {
        this.f5502a = aeVar;
    }

    @Override // com.google.android.play.integrity.internal.t
    public final void b() {
        synchronized (this.f5502a.g) {
            if (this.f5502a.m.get() > 0 && this.f5502a.m.decrementAndGet() > 0) {
                this.f5502a.c.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                return;
            }
            ae aeVar = this.f5502a;
            if (aeVar.o != null) {
                aeVar.c.d("Unbind from service.", new Object[0]);
                ae aeVar2 = this.f5502a;
                aeVar2.b.unbindService(aeVar2.f5484n);
                this.f5502a.h = false;
                this.f5502a.o = null;
                this.f5502a.f5484n = null;
            }
            this.f5502a.x();
        }
    }
}
