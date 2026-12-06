package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdsf implements zzimu {
    private final zzind zza;
    private final zzind zzb;

    private zzdsf(zzdrx zzdrxVar, zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
        this.zzb = zzindVar2;
    }

    public static zzdsf zza(zzdrx zzdrxVar, zzind zzindVar, zzind zzindVar2) {
        return new zzdsf(zzdrxVar, zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkq(((zzdvi) this.zza).zzb(), (Executor) this.zzb.zzb());
    }
}
