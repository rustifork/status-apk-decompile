package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzdkq;
import com.google.android.gms.internal.ads.zzfoa;
import com.google.android.gms.internal.ads.zzimu;
import com.google.android.gms.internal.ads.zzind;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzax implements zzimu {
    private final zzind zza;

    private zzax(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
    }

    public static zzax zza(zzind zzindVar, zzind zzindVar2) {
        return new zzax(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkq((zzr) this.zza.zzb(), zzfoa.zzc());
    }
}
