package com.inmobi.media;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static byte f5983a;

    public static final void a(byte b, String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (str == null) {
            return;
        }
        if (b == 1) {
            byte b2 = f5983a;
            if (2 == b2 || 1 == b2 || 3 == b2) {
                Log.e("[InMobi]", str);
                return;
            }
            return;
        }
        if (b != 2) {
            if (b == 3) {
                a(tag, str);
            }
        } else {
            byte b3 = f5983a;
            if (2 == b3 || 3 == b3) {
                Log.d("[InMobi]", str);
            }
        }
    }

    public static void a(String str, String str2) {
        if (str2.length() > 4000) {
            String strSubstring = str2.substring(0, 4000);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Log.d(str, strSubstring);
            String strSubstring2 = str2.substring(4000);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            a(str, strSubstring2);
            return;
        }
        Log.d(str, str2);
    }
}
