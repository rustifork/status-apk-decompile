package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcrz implements zzcrt {
    private final zzecr zza;

    zzcrz(zzecr zzecrVar) {
        this.zza = zzecrVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // com.google.android.gms.internal.ads.zzcrt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(Map map) {
        byte b;
        String str = (String) map.get("gesture");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97520651) {
            b = (iHashCode == 109399814 && str.equals("shake")) ? (byte) 0 : (byte) -1;
        } else if (str.equals("flick")) {
            b = 1;
        }
        if (b == 0) {
            this.zza.zze(zzecn.SHAKE);
        } else if (b != 1) {
            this.zza.zze(zzecn.NONE);
        } else {
            this.zza.zze(zzecn.FLICK);
        }
    }
}
