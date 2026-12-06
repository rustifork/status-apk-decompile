package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzeus implements zzimu {
    private final zzind zza;
    private final zzind zzb;

    private zzeus(zzind zzindVar, zzind zzindVar2, zzind zzindVar3) {
        this.zza = zzindVar;
        this.zzb = zzindVar3;
    }

    public static zzeus zza(zzind zzindVar, zzind zzindVar2, zzind zzindVar3) {
        return new zzeus(zzindVar, zzindVar2, zzindVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeuq((ListenableFuture) this.zza.zzb(), zzfoa.zzc(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
