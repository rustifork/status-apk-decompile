package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public enum EnumC5086u {
    f559,
    f558,
    f557;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC5086u m10855(String str) {
        byte b;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 3642) {
            if (iHashCode != 96921) {
                b = (iHashCode == 109261 && str.equals(StringFog.decrypt("YOqS\n", "DoX8ZPJPewE=\n"))) ? (byte) 0 : (byte) -1;
            } else if (str.equals(StringFog.decrypt("1+8F\n", "tptpZTc4kM8=\n"))) {
                b = 1;
            }
        } else if (str.equals(StringFog.decrypt("m30=\n", "6RFeweO9g4w=\n"))) {
            b = 2;
        }
        if (b == 0) {
            return f559;
        }
        if (b == 1) {
            return f558;
        }
        if (b != 2) {
            return null;
        }
        return f557;
    }
}
