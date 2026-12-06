package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzen {
    final /* synthetic */ zzer zza;
    private final WeakReference zzb;
    private final Executor zzc;

    public zzen(zzer zzerVar, zzel zzelVar, Executor executor) {
        Objects.requireNonNull(zzerVar);
        this.zza = zzerVar;
        this.zzb = new WeakReference(zzelVar);
        this.zzc = executor;
    }

    public final boolean zza() {
        return this.zzb.get() == null;
    }

    public final void zzb() {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzem
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzc();
            }
        });
    }

    final /* synthetic */ void zzc() {
        zzel zzelVar = (zzel) this.zzb.get();
        if (zzelVar != null) {
            zzelVar.zza(this.zza.zzc());
        }
    }
}
