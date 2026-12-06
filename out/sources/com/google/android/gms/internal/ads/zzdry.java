package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdry implements zzimu {
    private final zzind zza;

    private zzdry(zzdrx zzdrxVar, zzind zzindVar) {
        this.zza = zzindVar;
    }

    public static zzdry zza(zzdrx zzdrxVar, zzind zzindVar) {
        return new zzdry(zzdrxVar, zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdrv zzdrvVar = (zzdrv) this.zza.zzb();
        zzinc.zzb(zzdrvVar);
        return zzdrvVar;
    }
}
