package com.google.android.gms.internal.ads;

import java.util.AbstractList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzieo extends AbstractList {
    private final zziem zza;
    private final zzien zzb;

    public zzieo(zziem zziemVar, zzien zzienVar) {
        this.zza = zziemVar;
        this.zzb = zzienVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.zzb.zzb(this.zza.zzf(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
