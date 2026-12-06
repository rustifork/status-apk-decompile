package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcoa implements zzimu {
    private final zzind zza;

    private zzcoa(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
    }

    public static zzcoa zza(zzind zzindVar, zzind zzindVar2) {
        return new zzcoa(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbiq.zzco)).booleanValue() ? Collections.singleton(new zzdkq((zzeby) this.zza.zzb(), zzfoa.zzc())) : Collections.emptySet();
        zzinc.zzb(setSingleton);
        return setSingleton;
    }
}
