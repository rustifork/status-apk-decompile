package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzerg implements zzels {
    private final zzbjl zza;
    private final zzhcg zzb;
    private final zzfpk zzc;
    private final zzerp zzd;

    public zzerg(zzfpk zzfpkVar, zzhcg zzhcgVar, zzbjl zzbjlVar, zzerp zzerpVar) {
        this.zzc = zzfpkVar;
        this.zzb = zzhcgVar;
        this.zza = zzbjlVar;
        this.zzd = zzerpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzels
    public final boolean zza(zzfkq zzfkqVar, zzfkf zzfkfVar) {
        zzfkk zzfkkVar;
        return (this.zza == null || (zzfkkVar = zzfkfVar.zzs) == null || zzfkkVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzels
    public final ListenableFuture zzb(zzfkq zzfkqVar, zzfkf zzfkfVar) {
        zzcfw zzcfwVar = new zzcfw();
        zzerl zzerlVar = new zzerl();
        zzerlVar.zzd(new zzere(this, zzcfwVar, zzfkqVar, zzfkfVar, zzerlVar));
        zzfkk zzfkkVar = zzfkfVar.zzs;
        final zzbjg zzbjgVar = new zzbjg(zzerlVar, zzfkkVar.zzb, zzfkkVar.zza);
        zzfpe zzfpeVar = zzfpe.CUSTOM_RENDER_SYN;
        zzfpk zzfpkVar = this.zzc;
        Objects.requireNonNull(zzfpkVar);
        return zzfov.zzd(new zzfoq() { // from class: com.google.android.gms.internal.ads.zzerf
            @Override // com.google.android.gms.internal.ads.zzfoq
            public final /* synthetic */ void zza() throws RemoteException {
                this.zza.zzc(zzbjgVar);
            }
        }, this.zzb, zzfpeVar, zzfpkVar).zzj(zzfpe.CUSTOM_RENDER_ACK).zze(zzcfwVar).zzi();
    }

    final /* synthetic */ void zzc(zzbjg zzbjgVar) throws RemoteException {
        this.zza.zze(zzbjgVar);
    }

    final /* synthetic */ zzerp zzd() {
        return this.zzd;
    }
}
