package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdos implements zzimu {
    private final zzind zza;

    private zzdos(zzdop zzdopVar, zzind zzindVar) {
        this.zza = zzindVar;
    }

    public static zzdos zzc(zzdop zzdopVar, zzind zzindVar) {
        return new zzdos(zzdopVar, zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdpy zzb() {
        zzdpx zzdpxVar = (zzdpx) this.zza.zzb();
        zzinc.zzb(zzdpxVar);
        return zzdpxVar;
    }
}
