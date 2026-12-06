package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﹱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1254 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final /* synthetic */ int f3849 = 0;

    static {
        StringFog.decrypt("SZbw6+cuBphknfDr+Bg5lmuY9O/5LxiWdorS7uocAJJ3\n", "BfmTiotsdPc=\n");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m11304(Context context) {
        Class<?> cls;
        try {
            String strDecrypt = StringFog.decrypt("5AwzNQdV7LSrDjgkCVDqvuoDMyQJT/yh5Aw2IA1Opq/qDCMiBkimgOoBNisqTuet4QE2NBxx6aLk\nBTI1\n", "hWJXR2g8iMw=\n");
            String str = AbstractC0964.f2663;
            try {
                cls = Class.forName(strDecrypt);
            } catch (Throwable unused) {
                cls = null;
            }
            return AbstractC0964.m11147(cls, StringFog.decrypt("6SCKlvLmqDHgJps=\n", "jkX+35yV3FA=\n"), Arrays.asList(context)).invoke(null, context);
        } catch (IllegalAccessException | InvocationTargetException unused2) {
            return null;
        }
    }
}
