package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcyj {
    private final zzfkq zza;
    private final zzfkf zzb;
    private final String zzc;

    public zzcyj(zzfkq zzfkqVar, zzfkf zzfkfVar, String str) {
        this.zza = zzfkqVar;
        this.zzb = zzfkfVar;
        this.zzc = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public final zzfkq zza() {
        return this.zza;
    }

    public final zzfkf zzb() {
        return this.zzb;
    }

    public final zzfki zzc() {
        return this.zza.zzb.zzb;
    }

    public final String zzd() {
        return this.zzc;
    }
}
