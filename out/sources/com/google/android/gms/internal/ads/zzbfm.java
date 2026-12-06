package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzbfm implements Runnable {
    final /* synthetic */ View zza;
    final /* synthetic */ zzbfq zzb;

    zzbfm(zzbfq zzbfqVar, View view) {
        this.zza = view;
        Objects.requireNonNull(zzbfqVar);
        this.zzb = zzbfqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb(this.zza);
    }
}
