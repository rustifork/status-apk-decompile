package com.bytedance.sdk.openadsdk.core.widget.IlO;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.oeT;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private final WeakReference<Context> IlO;
    private boolean MY = true;
    private final boolean EO = true;
    private final boolean tV = true;
    private final boolean Cc = false;
    private final boolean vCE = true;
    private boolean Bc = true;

    public static EO IlO(Context context) {
        return new EO(context);
    }

    private EO(Context context) {
        this.IlO = new WeakReference<>(context);
    }

    public EO IlO(boolean z) {
        this.Bc = z;
        return this;
    }

    public EO MY(boolean z) {
        this.MY = z;
        return this;
    }

    public void IlO(WebView webView) {
        if (webView == null || this.IlO.get() == null) {
            return;
        }
        MY(webView);
        WebSettings settings = webView.getSettings();
        IlO(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            oeT.EO("SSWebSettings", e.getMessage());
        }
        try {
            if (this.MY) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            oeT.EO("SSWebSettings", th.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.Bc) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th2) {
            oeT.EO("SSWebSettings", th2.getMessage());
        }
    }

    public static void MY(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            oeT.EO(th.toString(), new Object[0]);
        }
    }

    private void IlO(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            oeT.EO(th.toString(), new Object[0]);
        }
    }

    public static void IlO(com.bytedance.sdk.component.DmF.vCE vce) {
        if (vce == null) {
            return;
        }
        int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("clear_web_cache_new", 0);
        if (iIlO == 0) {
            vce.IlO(true);
        } else if (iIlO == 1) {
            vce.IlO(false);
        }
    }
}
