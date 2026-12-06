package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzhnn implements zzhns {
    private final zziaz zza;
    private final zzhst zzb;

    private zzhnn(zzhst zzhstVar, zziaz zziazVar) {
        this.zzb = zzhstVar;
        this.zza = zziazVar;
    }

    public static zzhnn zza(zzhst zzhstVar) {
        return new zzhnn(zzhstVar, zzhnz.zza(zzhstVar.zza()));
    }

    public static zzhnn zzb(zzhst zzhstVar) throws GeneralSecurityException {
        return new zzhnn(zzhstVar, zzhnz.zzb(zzhstVar.zza()));
    }

    public final zzhst zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhns
    public final zziaz zzf() {
        return this.zza;
    }
}
