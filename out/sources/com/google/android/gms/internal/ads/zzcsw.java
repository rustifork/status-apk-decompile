package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcsw implements zzimu {
    private final zzind zza;

    private zzcsw(zzind zzindVar) {
        this.zza = zzindVar;
    }

    public static zzcsw zza(zzind zzindVar) {
        return new zzcsw(zzindVar);
    }

    @Override // com.google.android.gms.internal.ads.zzinj, com.google.android.gms.internal.ads.zzini
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcsv((Context) this.zza.zzb());
    }
}
