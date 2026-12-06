package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdat implements zzimu {
    private final zzind zza;

    private zzdat(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
    }

    public static zzdat zza(zzind zzindVar, zzind zzindVar2) {
        return new zzdat(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkq((zzdyq) this.zza.zzb(), zzfoa.zzc());
    }
}
