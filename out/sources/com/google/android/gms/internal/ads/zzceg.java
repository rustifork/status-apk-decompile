package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzceg implements zzimu {
    private final zzind zza;
    private final zzind zzb;

    private zzceg(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
        this.zzb = zzindVar2;
    }

    public static zzceg zza(zzind zzindVar, zzind zzindVar2) {
        return new zzceg(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcef((Context) this.zza.zzb(), ((zzcdt) this.zzb).zzb());
    }
}
