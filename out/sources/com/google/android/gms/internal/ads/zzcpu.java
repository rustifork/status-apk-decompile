package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzcpu implements zzehj {
    final zzind zza;
    final zzind zzb;
    private final zzcox zzc;
    private final zzcpu zzd = this;

    zzcpu(zzcox zzcoxVar, Context context) {
        this.zzc = zzcoxVar;
        zzeir zzeirVarZzc = zzeir.zzc(zzcoxVar.zzaG);
        this.zza = zzeirVarZzc;
        this.zzb = zzeij.zza(zzcoxVar.zzf, zzfoa.zza(), zzcor.zza, zzcoxVar.zzaF, zzeirVarZzc, zzcoxVar.zzaH, zzcoo.zza, zzcoxVar.zzG);
    }

    @Override // com.google.android.gms.internal.ads.zzehj
    public final zzehn zza() {
        zzcox zzcoxVar = this.zzc;
        zzind zzindVar = zzcoxVar.zzp;
        zzcnl zzcnlVarZzI = zzcoxVar.zzI();
        return zzeho.zza(zzcns.zzd(zzcoxVar.zzI()), zzfog.zzc(), zzfoa.zzc(), zzimt.zzc(this.zzb), zzcoi.zzd(zzcnlVarZzI), this, (zzdzl) zzindVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzehj
    public final zzehp zzb() {
        return new zzcpv(this.zzc, this.zzd, null);
    }
}
