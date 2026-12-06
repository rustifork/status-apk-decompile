package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzbyn extends zzbnh {
    final /* synthetic */ zzbyo zza;

    /* synthetic */ zzbyn(zzbyo zzbyoVar, byte[] bArr) {
        Objects.requireNonNull(zzbyoVar);
        this.zza = zzbyoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zze(zzbmv zzbmvVar) {
        zzbyo zzbyoVar = this.zza;
        zzbyoVar.zzd().onCustomFormatAdLoaded(zzbyoVar.zzc(zzbmvVar));
    }
}
