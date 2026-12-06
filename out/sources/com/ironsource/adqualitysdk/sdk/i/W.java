package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.bridge.Invocation;
import com.unity3d.services.core.webview.bridge.NativeCallback;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class W extends WebViewApp implements InterfaceC0685 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Y f309;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0765 f310;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final WebViewApp f311;

    public W(Y y, WebViewApp webViewApp, C0765 c0765) {
        this.f309 = y;
        this.f311 = webViewApp;
        this.f310 = c0765;
    }

    public final void addCallback(NativeCallback nativeCallback) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("Omhw/SWvk94dfTzKKK6n/gFhcMovoQ==\n", "bQ0Sq0zK5J8=\n"), nativeCallback);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.addCallback(nativeCallback);
        }
    }

    public final NativeCallback getCallback(String str) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("FtPvS2BtE38xxqN6bHwnXy3a73xqYw==\n", "QbaNHQkIZD4=\n"), str);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.getCallback(str);
        }
        return null;
    }

    public final Configuration getConfiguration() {
        this.f309.m10932(this, this.f310, StringFog.decrypt("49SDFOEsM+DEwc8l7T0HztrXiCX9OyXV3d6P\n", "tLHhQohJRKE=\n"), new Object[0]);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.getConfiguration();
        }
        return null;
    }

    public final ErrorState getErrorStateFromWebAppCode() {
        this.f309.m10932(this, this.f310, StringFog.decrypt("Rg2v1PiNXL1hGOPl9JxujmMHv9HliV+ZVxqi78aNSb1hGI7t9Y0=\n", "EWjNgpHoK/w=\n"), new Object[0]);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.getErrorStateFromWebAppCode();
        }
        return null;
    }

    public final int getWebAppFailureCode() {
        this.f309.m10932(this, this.f310, StringFog.decrypt("Mfkdddimi9sW7FFE1Ler/wTdD1P3opX2E+4aYN6nmQ==\n", "Zpx/I7HD/Jo=\n"), new Object[0]);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.getWebAppFailureCode();
        }
        return 0;
    }

    public final String getWebAppFailureMessage() {
        this.f309.m10932(this, this.f310, StringFog.decrypt("9hXfdS3MuuDRAJNEId2axMMxzVMCyKTN1ALYbiHavsDGFQ==\n", "oXC9I0SpzaE=\n"), new Object[0]);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.getWebAppFailureMessage();
        }
        return null;
    }

    public final WebView getWebView() {
        this.f309.m10932(this, this.f310, StringFog.decrypt("iggjssjgOEytHW+DxPEYaL87KIHW\n", "3W1B5KGFTw0=\n"), new Object[0]);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.getWebView();
        }
        return null;
    }

    public final boolean invokeCallback(Invocation invocation) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("osku+0e33YSF3GLEQKTFrpDvLcFCsMumng==\n", "9axMrS7SqsU=\n"), invocation);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.invokeCallback(invocation);
        }
        return false;
    }

    public final boolean invokeMethod(String str, String str2, Method method, Object... objArr) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("e/5xtmPJmflc6z2JZNqB00nWdpRiw4o=\n", "LJsT4Aqs7rg=\n"), str, str2, method, Arrays.asList(objArr));
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.invokeMethod(str, str2, method, objArr);
        }
        return false;
    }

    public final boolean isWebAppInitialized() {
        this.f309.m10932(this, this.f310, StringFog.decrypt("svk40fWn72uV7HTu75X9SKTsKs7yq+xDhPAz/fmm\n", "5Zxah5zCmCo=\n"), new Object[0]);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.isWebAppInitialized();
        }
        return false;
    }

    public final boolean isWebAppLoaded() {
        this.f309.m10932(this, this.f310, StringFog.decrypt("Po7xTaL61hcZm71yuMjENCib41ek/sUzDQ==\n", "aeuTG8ufoVY=\n"), new Object[0]);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.isWebAppLoaded();
        }
        return false;
    }

    public final void removeCallback(NativeCallback nativeCallback) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("G6GEJTeKh7M8tMgBO4KfhCmHhx8yjZGRJw==\n", "TMTmc17v8PI=\n"), nativeCallback);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.removeCallback(nativeCallback);
        }
    }

    public final void resetWebViewAppInitialization() {
        this.f309.m10932(this, this.f310, StringFog.decrypt("rxNq9GA+jY2IBibQbCifuK8TavRgPo2NiAZBzGAvk62UH3LDfTKVog==\n", "+HYIoglb+sw=\n"), new Object[0]);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.resetWebViewAppInitialization();
        }
    }

    public final boolean sendEvent(Enum r5, Enum r6, Object... objArr) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("Yt9KYPXOawtFygZF+cV4D0PfRkI=\n", "NbooNpyrHEo=\n"), r5, r6, Arrays.asList(objArr));
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            return webViewApp.sendEvent(r5, r6, objArr);
        }
        return false;
    }

    public final void setConfiguration(Configuration configuration) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("dWZiW8OFl+FScy5+z5Sjz0xlaWrfkoHUS2xu\n", "IgMADarg4KA=\n"), configuration);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.setConfiguration(configuration);
        }
    }

    public final void setWebAppFailureCode(int i) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("ELsG4HdzpOI3rkrFe2KExiWfFMZYd7rPMqwB9XFytg==\n", "R95kth4W06M=\n"), Integer.valueOf(i));
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.setWebAppFailureCode(i);
        }
    }

    public final void setWebAppFailureMessage(String str) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("nbqSJn1ZriC6r94DcUiOBKiegABSXbANv62VPXFPqgCtug==\n", "yt/wcBQ82WE=\n"), str);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.setWebAppFailureMessage(str);
        }
    }

    public final void setWebAppInitialized(boolean z) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("eeWAz3mVKfRe8MzqdYQJ0EzBkulZnjfBR+GO8GqVOg==\n", "LoDimRDwXrU=\n"), Boolean.valueOf(z));
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.setWebAppInitialized(z);
        }
    }

    public final void setWebAppLoaded(boolean z) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("Kj2Heo9QtPMNKMtfg0GU1x8ZlVyqWqLWGDw=\n", "fVjlLOY1w7I=\n"), Boolean.valueOf(z));
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.setWebAppLoaded(z);
        }
    }

    public final void setWebView(WebView webView) {
        this.f309.m10932(this, this.f310, StringFog.decrypt("MBBio2WNq1UXBS6GaZyLcQUjaZB7\n", "Z3UA9Qzo3BQ=\n"), webView);
        WebViewApp webViewApp = this.f311;
        if (webViewApp != null) {
            webViewApp.setWebView(webView);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object mo10773() {
        return this.f311;
    }
}
