package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdmi implements zzimu {
    private final zzdmd zza;

    private zzdmi(zzdmd zzdmdVar) {
        this.zza = zzdmdVar;
    }

    public static zzdmi zzc(zzdmd zzdmdVar) {
        return new zzdmi(zzdmdVar);
    }

    public final View zza() {
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* synthetic */ Object zzb() {
        return this.zza.zzd();
    }
}
