package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.amazon.a.a.o.b.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzbja extends zzbjb {
    zzbja() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (r0 != r6.length()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final String zzb(String str) {
        if (!TextUtils.isEmpty(str)) {
            int length = str.length();
            int i = 0;
            int i2 = 0;
            while (i2 < str.length() && str.charAt(i2) == ',') {
                i2++;
            }
            while (length > 0) {
                int i3 = length - 1;
                if (str.charAt(i3) != ',') {
                    break;
                }
                length = i3;
            }
            if (length < i2) {
                return null;
            }
            if (i2 != 0) {
                i = i2;
            }
            return str.substring(i, length);
        }
        return str;
    }

    @Override // com.google.android.gms.internal.ads.zzbjb
    public final String zza(String str, String str2) {
        String strZzb = zzb(str);
        String strZzb2 = zzb(str2);
        if (TextUtils.isEmpty(strZzb)) {
            return strZzb2;
        }
        if (TextUtils.isEmpty(strZzb2)) {
            return strZzb;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 1 + String.valueOf(strZzb2).length());
        sb.append(strZzb);
        sb.append(f.f4369a);
        sb.append(strZzb2);
        return sb.toString();
    }
}
