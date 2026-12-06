package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzfhm implements zzfhw {
    private zzdbz zza;

    @Override // com.google.android.gms.internal.ads.zzfhw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzdbz zzd() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfhw
    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzfhx zzfhxVar, zzfhv zzfhvVar, Object obj) {
        return zzb(zzfhxVar, zzfhvVar, null);
    }

    public final synchronized ListenableFuture zzb(zzfhx zzfhxVar, zzfhv zzfhvVar, zzdbz zzdbzVar) {
        zzcyx zzcyxVarZza;
        if (zzdbzVar != null) {
            this.zza = zzdbzVar;
        } else {
            this.zza = (zzdbz) zzfhvVar.zza(zzfhxVar.zzb).zzh();
        }
        zzcyxVarZza = this.zza.zza();
        return zzcyxVarZza.zzc(zzcyxVarZza.zzb());
    }
}
