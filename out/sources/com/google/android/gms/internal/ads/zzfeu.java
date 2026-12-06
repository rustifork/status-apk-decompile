package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzfeu implements zzimu {
    private final zzfep zza;

    private zzfeu(zzfep zzfepVar) {
        this.zza = zzfepVar;
    }

    public static zzfeu zzc(zzfep zzfepVar) {
        return new zzfeu(zzfepVar);
    }

    public static String zzd(zzfep zzfepVar) {
        String strZze = zzfepVar.zze();
        zzinc.zzb(strZze);
        return strZze;
    }

    public final String zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
