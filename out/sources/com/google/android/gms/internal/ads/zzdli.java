package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdli implements zzimu {
    private final zzind zza;

    private zzdli(zzind zzindVar) {
        this.zza = zzindVar;
    }

    public static zzdli zza(zzind zzindVar) {
        return new zzdli(zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdlh(((zzing) this.zza).zzb());
    }
}
