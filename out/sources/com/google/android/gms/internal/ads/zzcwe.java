package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcwe implements zzimu {
    private final zzcvs zza;
    private final zzind zzb;

    private zzcwe(zzcvs zzcvsVar, zzind zzindVar) {
        this.zza = zzcvsVar;
        this.zzb = zzindVar;
    }

    public static zzcwe zza(zzcvs zzcvsVar, zzind zzindVar) {
        return new zzcwe(zzcvsVar, zzindVar);
    }

    public static zzdkq zzc(zzcvs zzcvsVar, zzcxg zzcxgVar) {
        return new zzdkq(zzcxgVar, zzcfr.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (zzcxg) this.zzb.zzb());
    }
}
