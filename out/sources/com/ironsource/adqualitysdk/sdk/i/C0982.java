package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴠ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0982 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Handler f2682;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0584 f2683;

    public C0982(Context context, String str, String str2) {
        this.f2683 = new C0584(context, str, str2);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Handler m11152() {
        Handler handler;
        synchronized (C0982.class) {
            if (f2682 == null) {
                HandlerThread handlerThread = new HandlerThread(StringFog.decrypt("NkvBvfKjb4wuWteZ8qh/\n", "fS6465PPGuk=\n"));
                handlerThread.start();
                f2682 = new Handler(handlerThread.getLooper());
            }
            handler = f2682;
        }
        return handler;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m11153(String str) {
        C0584 c0584 = this.f2683;
        c0584.getClass();
        try {
            C0525 c0525 = c0584.f1492;
            synchronized (c0525) {
                c0525.f1247.delete(C0525.f1246, StringFog.decrypt("pp78EHQ=\n", "zfuFLUujPyQ=\n"), new String[]{str});
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11154(String str) {
        C0584 c0584 = this.f2683;
        c0584.getClass();
        try {
            String strM10919 = c0584.f1492.m10919(str);
            if (strM10919 == null || TextUtils.isEmpty(strM10919)) {
                return strM10919;
            }
            try {
                return c0584.f1493.m10937(strM10919);
            } catch (C0592 unused) {
                return "";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11155(String str, String str2) {
        C0584 c0584 = this.f2683;
        c0584.getClass();
        try {
            c0584.f1492.m10921(str, c0584.f1493.m10938(str2));
        } catch (Throwable unused) {
        }
    }
}
