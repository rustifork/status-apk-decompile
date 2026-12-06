package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzcpl implements zzeaw {
    private final Long zza;
    private final String zzb;
    private final zzcox zzc;
    private final zzcpn zzd;

    zzcpl(zzcox zzcoxVar, zzcpn zzcpnVar, Long l, String str) {
        this.zzc = zzcoxVar;
        this.zzd = zzcpnVar;
        this.zza = l;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzeaw
    public final zzebf zza() {
        long jLongValue = this.zza.longValue();
        zzcpn zzcpnVar = this.zzd;
        return zzebg.zza(jLongValue, zzcpnVar.zzd(), zzcpnVar.zza(), this.zzc, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzeaw
    public final zzebj zzb() {
        long jLongValue = this.zza.longValue();
        zzcpn zzcpnVar = this.zzd;
        return zzebk.zza(jLongValue, zzcpnVar.zzd(), zzcpnVar.zza(), this.zzc, this.zzb);
    }
}
