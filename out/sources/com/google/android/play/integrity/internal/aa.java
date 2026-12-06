package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes12.dex */
final class aa extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IBinder f5480a;
    final /* synthetic */ ad b;

    aa(ad adVar, IBinder iBinder) {
        this.f5480a = iBinder;
        this.b = adVar;
    }

    @Override // com.google.android.play.integrity.internal.t
    public final void b() {
        this.b.f5482a.o = (IInterface) this.b.f5482a.j.a(this.f5480a);
        ae.r(this.b.f5482a);
        this.b.f5482a.h = false;
        Iterator it = this.b.f5482a.e.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.b.f5482a.e.clear();
    }
}
