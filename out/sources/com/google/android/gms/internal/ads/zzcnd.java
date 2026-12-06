package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcnd implements zzimu {
    private final zzind zza;
    private final zzind zzb;

    private zzcnd(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
        this.zzb = zzindVar2;
    }

    public static zzcnd zza(zzind zzindVar, zzind zzindVar2) {
        return new zzcnd(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcnc((zzcmt) this.zza.zzb(), (zzdzl) this.zzb.zzb());
    }
}
