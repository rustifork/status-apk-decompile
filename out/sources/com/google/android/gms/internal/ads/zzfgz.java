package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzfgz implements zzfng {
    private final zzfhw zza;

    public zzfgz(zzfhw zzfhwVar) {
        this.zza = zzfhwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfng
    public final ListenableFuture zza(zzfnh zzfnhVar) {
        zzfhc zzfhcVar = (zzfhc) zzfnhVar;
        return ((zzfgy) this.zza).zzb(zzfhcVar.zzb, zzfhcVar.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfng
    public final void zzb(zzfmw zzfmwVar) {
        zzfmwVar.zza = ((zzfgy) this.zza).zza();
    }
}
