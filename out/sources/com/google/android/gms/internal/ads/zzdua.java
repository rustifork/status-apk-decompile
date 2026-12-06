package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdua implements zzimu {
    private final zzind zza;
    private final zzind zzb;

    private zzdua(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
        this.zzb = zzindVar2;
    }

    public static zzdua zza(zzind zzindVar, zzind zzindVar2) {
        return new zzdua(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdtz((zzdpo) this.zza.zzb(), ((zzdql) this.zzb).zza());
    }
}
