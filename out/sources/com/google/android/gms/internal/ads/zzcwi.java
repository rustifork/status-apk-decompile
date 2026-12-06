package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcwi implements zzimu {
    private final zzind zza;

    private zzcwi(zzcvs zzcvsVar, zzind zzindVar) {
        this.zza = zzindVar;
    }

    public static zzcwi zza(zzcvs zzcvsVar, zzind zzindVar) {
        return new zzcwi(zzcvsVar, zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        final zzdfs zzdfsVarZza = ((zzcxo) this.zza).zza();
        return new zzdkq(new zzdho() { // from class: com.google.android.gms.internal.ads.zzcvq
            @Override // com.google.android.gms.internal.ads.zzdho
            public final /* synthetic */ void zza() {
                zzdfsVarZza.zzc();
            }
        }, zzcfr.zzh);
    }
}
