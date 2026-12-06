package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzhmz implements Iterable {
    final /* synthetic */ List zza;
    final /* synthetic */ List zzb;

    zzhmz(zzhnc zzhncVar, List list, List list2) {
        this.zza = list;
        this.zzb = list2;
        Objects.requireNonNull(zzhncVar);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzhnb(this.zza.iterator(), this.zzb.iterator(), null);
    }
}
