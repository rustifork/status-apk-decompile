package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbhv;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzat {
    private final String zza;

    public final Set zza() {
        HashSet hashSet = new HashSet();
        hashSet.add(this.zza.toLowerCase(Locale.ROOT));
        return hashSet;
    }

    public final String zzb() {
        return this.zza.toLowerCase(Locale.ROOT);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzbhv.zza.EnumC0320zza zzc() {
        byte b;
        String str = this.zza;
        switch (str.hashCode()) {
            case -1999289321:
                b = !str.equals("NATIVE") ? (byte) -1 : (byte) 2;
                break;
            case -1372958932:
                if (str.equals("INTERSTITIAL")) {
                    b = 1;
                    break;
                }
                break;
            case 543046670:
                if (str.equals("REWARDED")) {
                    b = 3;
                    break;
                }
                break;
            case 1951953708:
                if (str.equals("BANNER")) {
                    b = 0;
                    break;
                }
                break;
        }
        return b != 0 ? b != 1 ? b != 2 ? b != 3 ? zzbhv.zza.EnumC0320zza.AD_INITIATER_UNSPECIFIED : zzbhv.zza.EnumC0320zza.REWARD_BASED_VIDEO_AD : zzbhv.zza.EnumC0320zza.AD_LOADER : zzbhv.zza.EnumC0320zza.INTERSTITIAL : zzbhv.zza.EnumC0320zza.BANNER;
    }
}
