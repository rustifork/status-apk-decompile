package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzdun implements zzhbt {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbpq zzb;

    zzdun(zzdux zzduxVar, String str, zzbpq zzbpqVar) {
        this.zza = str;
        this.zzb = zzbpqVar;
        Objects.requireNonNull(zzduxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        ((zzcku) obj).zzab(this.zza, this.zzb);
    }
}
