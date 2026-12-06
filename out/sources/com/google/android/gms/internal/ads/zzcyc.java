package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzcyc implements zzhbt {
    final /* synthetic */ zzhbt zza;
    final /* synthetic */ zzcyi zzb;

    zzcyc(zzcyi zzcyiVar, zzhbt zzhbtVar) {
        this.zza = zzhbtVar;
        Objects.requireNonNull(zzcyiVar);
        this.zzb = zzcyiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final void zza(Throwable th) {
        this.zza.zza(th);
        this.zzb.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzb.zze(((zzcyb) obj).zza, this.zza);
    }
}
