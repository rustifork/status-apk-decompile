package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzfte implements zzimu {
    private final zzind zza;
    private final zzind zzb;

    private zzfte(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
        this.zzb = zzindVar2;
    }

    public static zzfte zzc(zzind zzindVar, zzind zzindVar2) {
        return new zzfte(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzftd zzb() {
        return new zzftd((zzdzl) this.zza.zzb(), ((zzcns) this.zzb).zza());
    }
}
