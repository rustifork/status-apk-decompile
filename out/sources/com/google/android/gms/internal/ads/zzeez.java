package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzeez implements zzimu {
    private final zzind zza;

    private zzeez(zzind zzindVar, zzind zzindVar2) {
        this.zza = zzindVar;
    }

    public static zzeez zzc(zzind zzindVar, zzind zzindVar2) {
        return new zzeez(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzefv zzb() {
        return new zzefv((Context) this.zza.zzb(), zzfoa.zzc());
    }
}
