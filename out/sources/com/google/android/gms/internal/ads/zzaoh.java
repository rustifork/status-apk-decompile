package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzaoh {
    private static final Pattern zzd = Pattern.compile("\\s+");
    private static final zzgww zze = zzgww.zzj("auto", "none");
    private static final zzgww zzf = zzgww.zzk("dot", "sesame", "circle");
    private static final zzgww zzg = zzgww.zzj("filled", "open");
    private static final zzgww zzh = zzgww.zzk("after", "before", "outside");
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzaoh(int i, int i2, int i3) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzaoh zza(String str) {
        byte b;
        if (str == null) {
            return null;
        }
        String strZza = zzgss.zza(str.trim());
        if (strZza.isEmpty()) {
            return null;
        }
        zzgww zzgwwVarZzq = zzgww.zzq(TextUtils.split(strZza, zzd));
        String str2 = (String) zzgxa.zzb(zzgyw.zza(zzh, zzgwwVarZzq), "outside");
        int iHashCode = str2.hashCode();
        int i = -1;
        int i2 = 0;
        if (iHashCode != -1106037339) {
            b = (iHashCode == 92734940 && str2.equals("after")) ? (byte) 0 : (byte) -1;
        } else if (str2.equals("outside")) {
            b = 1;
        }
        int i3 = b != 0 ? b != 1 ? 1 : -2 : 2;
        zzgyv zzgyvVarZza = zzgyw.zza(zze, zzgwwVarZzq);
        if (zzgyvVarZza.isEmpty()) {
            zzgyv zzgyvVarZza2 = zzgyw.zza(zzg, zzgwwVarZzq);
            zzgyv zzgyvVarZza3 = zzgyw.zza(zzf, zzgwwVarZzq);
            if (!zzgyvVarZza2.isEmpty() || !zzgyvVarZza3.isEmpty()) {
                String str3 = (String) zzgxa.zzb(zzgyvVarZza2, "filled");
                int i4 = (str3.hashCode() == 3417674 && str3.equals("open")) ? 2 : 1;
                String str4 = (String) zzgxa.zzb(zzgyvVarZza3, "circle");
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str4.equals("dot")) {
                        i = 0;
                    }
                } else if (str4.equals("sesame")) {
                    i = 1;
                }
                if (i == 0) {
                    i = 2;
                } else if (i != 1) {
                    i2 = i4;
                    i = 1;
                } else {
                    i = 3;
                }
                i2 = i4;
            }
        } else {
            String str5 = (String) zzgyvVarZza.iterator().next();
            if (str5.hashCode() == 3387192 && str5.equals("none")) {
                i = 0;
            }
        }
        return new zzaoh(i, i2, i3);
    }
}
