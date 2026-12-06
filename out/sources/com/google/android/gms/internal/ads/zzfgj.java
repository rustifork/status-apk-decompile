package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzfgj implements zzetr {
    final /* synthetic */ zzfgm zza;

    zzfgj(zzfgm zzfgmVar) {
        Objects.requireNonNull(zzfgmVar);
        this.zza = zzfgmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzetr
    public final void zza() {
        zzfgm zzfgmVar = this.zza;
        synchronized (zzfgmVar) {
            zzfgmVar.zza = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzetr
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcvf zzcvfVar = (zzcvf) obj;
        zzfgm zzfgmVar = this.zza;
        synchronized (zzfgmVar) {
            zzcvf zzcvfVar2 = zzfgmVar.zza;
            if (zzcvfVar2 != null) {
                zzcvfVar2.zzd();
            }
            zzfgmVar.zza = zzcvfVar;
            zzcvfVar.zza(zzfgmVar);
            zzfgmVar.zzO().zzt(new zzcvg(zzcvfVar, zzfgmVar, zzfgmVar.zzO(), zzfgmVar.zzV()));
            zzcvfVar.zzj();
        }
    }
}
