package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzgeu implements zzimu {
    private final zzind zza;

    private zzgeu(zzind zzindVar) {
        this.zza = zzindVar;
    }

    public static zzgeu zza(zzind zzindVar) {
        return new zzgeu(zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzgfc((ExecutorService) this.zza.zzb());
    }
}
