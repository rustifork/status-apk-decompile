package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcwd implements zzimu {
    private final zzind zza;

    private zzcwd(zzcvs zzcvsVar, zzind zzindVar) {
        this.zza = zzindVar;
    }

    public static zzcwd zza(zzcvs zzcvsVar, zzind zzindVar) {
        return new zzcwd(zzcvsVar, zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkq((zzcxg) this.zza.zzb(), zzcfr.zzf);
    }
}
