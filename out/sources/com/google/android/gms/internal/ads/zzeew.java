package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzeew implements zzimu {
    private final zzind zza;

    private zzeew(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
    }

    public static zzeew zza(zzind zzindVar, zzind zzindVar2) {
        return new zzeew(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkq(((zzegl) this.zza).zzb(), zzfoa.zzc());
    }
}
