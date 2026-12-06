package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzcbj {
    public final long zza;
    public final zzcbh zzb;

    public zzcbj(zzcbk zzcbkVar, zzcbh zzcbhVar) {
        Objects.requireNonNull(zzcbkVar);
        this.zza = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
        this.zzb = zzcbhVar;
    }
}
