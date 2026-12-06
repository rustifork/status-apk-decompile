package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public interface zzacj extends Executor {
    static zzacj zzb(Executor executor, zzdt zzdtVar) {
        return new zzaci(executor, zzdtVar);
    }

    void zza();
}
