package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzfop implements zzimu {
    private final zzind zza;

    private zzfop(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
    }

    public static zzfop zza(zzind zzindVar, zzind zzindVar2) {
        return new zzfop(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfoo((ScheduledExecutorService) this.zza.zzb(), zzfoa.zzc());
    }
}
