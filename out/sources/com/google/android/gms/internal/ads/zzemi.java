package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzemi implements zzimu {
    private final zzind zza;
    private final zzind zzb;

    private zzemi(zzind zzindVar, zzind zzindVar2, zzind zzindVar3) {
        this.zza = zzindVar;
        this.zzb = zzindVar2;
    }

    public static zzemi zza(zzind zzindVar, zzind zzindVar2, zzind zzindVar3) {
        return new zzemi(zzindVar, zzindVar2, zzindVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzemh((Context) this.zza.zzb(), (zzcuz) this.zzb.zzb(), zzfoa.zzc());
    }
}
