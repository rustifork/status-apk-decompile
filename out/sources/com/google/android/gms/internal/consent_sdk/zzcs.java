package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: compiled from: com.google.android.ump:user-messaging-platform@@4.0.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzcs implements zzth {
    private final zztk zza;
    private final zztk zzb;
    private final zztk zzc;

    private zzcs(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5) {
        this.zza = zztkVar;
        this.zzb = zztkVar2;
        this.zzc = zztkVar4;
    }

    public static zzcs zza(zztk zztkVar, zztk zztkVar2, zztk zztkVar3, zztk zztkVar4, zztk zztkVar5) {
        return new zzcs(zztkVar, zztkVar2, zztkVar3, zztkVar4, zztkVar5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final /* bridge */ /* synthetic */ Object zzb() {
        Boolean bool = false;
        return new zzcr((zzad) this.zza.zzb(), (Application) this.zzb.zzb(), zzax.zza(), (zzco) this.zzc.zzb(), bool.booleanValue());
    }
}
