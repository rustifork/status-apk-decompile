package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcyb implements zzepe {
    public final List zza;

    public zzcyb(zzcxt zzcxtVar) {
        this.zza = Collections.singletonList(zzhbw.zza(zzcxtVar));
    }

    public zzcyb(List list) {
        this.zza = list;
    }

    public static zzels zza(zzeny zzenyVar) {
        return new zzelt(zzenyVar, zzcya.zza);
    }

    public static zzels zzb(zzels zzelsVar) {
        return new zzelt(zzelsVar, zzcxz.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzepe
    public final void zzm() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            zzhbw.zzr((ListenableFuture) it.next(), new zzcxy(this), zzhcn.zza());
        }
    }
}
