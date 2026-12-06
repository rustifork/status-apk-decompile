package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.base.b;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.i;

/* JADX INFO: compiled from: MBWebViewChecker.java */
/* JADX INFO: loaded from: classes13.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Boolean f7763a;
    private static volatile Handler b;
    private static Boolean c;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MBWebViewChecker.java */
    class RunnableC1434a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7764a;

        RunnableC1434a(Context context) {
            this.f7764a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.f7763a == null) {
                try {
                    Boolean unused = a.f7763a = Boolean.valueOf(a.a(this.f7764a));
                } catch (Exception unused2) {
                    Boolean unused3 = a.f7763a = Boolean.FALSE;
                }
            }
        }
    }

    public static boolean b(Context context) {
        g gVarD;
        try {
            gVarD = i.b().d(c.n().b());
        } catch (Exception unused) {
            gVarD = null;
        }
        if (gVarD != null) {
            c = Boolean.valueOf(gVarD.I0());
        } else {
            c = Boolean.FALSE;
        }
        Boolean bool = c;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f7763a == null) {
                try {
                    f7763a = Boolean.valueOf(a(context));
                } catch (Exception unused2) {
                    f7763a = Boolean.FALSE;
                }
            }
            if (f7763a == null) {
                f7763a = new Boolean(false);
            }
            return f7763a.booleanValue();
        }
        if (f7763a == null && b == null) {
            b = new Handler(Looper.getMainLooper());
            b.post(new RunnableC1434a(context));
        }
        if (f7763a == null) {
            return true;
        }
        return f7763a.booleanValue();
    }

    public static boolean a(Context context) {
        WebView webView;
        try {
            webView = new WebView(context);
            webView.setWebViewClient(new b());
        } catch (Exception unused) {
            webView = null;
        }
        if (webView == null) {
            return false;
        }
        a(webView);
        return true;
    }

    private static void a(WebView webView) {
        try {
            webView.destroy();
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("MBWebViewChecker", "destroy webview error", e);
            }
        }
    }
}
