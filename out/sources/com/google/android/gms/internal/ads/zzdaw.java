package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdaw implements zzimu {
    private final zzind zza;

    private zzdaw(zzdag zzdagVar, zzind zzindVar) {
        this.zza = zzindVar;
    }

    public static zzdaw zza(zzdag zzdagVar, zzind zzindVar) {
        return new zzdaw(zzdagVar, zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkq((zzdbp) this.zza.zzb(), zzcfr.zzh);
    }
}
