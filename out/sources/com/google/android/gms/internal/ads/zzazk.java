package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzazk implements PackageManager.OnChecksumsReadyListener {
    final zzhcp zza = zzhcp.zze();

    @Override // android.content.pm.PackageManager.OnChecksumsReadyListener
    public final void onChecksumsReady(List list) {
        int size;
        int i;
        if (list == null) {
            this.zza.zza("");
            return;
        }
        try {
            size = list.size();
        } catch (Throwable unused) {
        }
        for (i = 0; i < size; i++) {
            ApkChecksum apkChecksum = (ApkChecksum) list.get(i);
            if (apkChecksum.getType() == 8) {
                zzhcp zzhcpVar = this.zza;
                zzgzh zzgzhVarZzi = zzgzh.zzn().zzi();
                byte[] value = apkChecksum.getValue();
                zzhcpVar.zza(zzgzhVarZzi.zzj(value, 0, value.length));
                return;
            }
            this.zza.zza("");
        }
        this.zza.zza("");
    }
}
