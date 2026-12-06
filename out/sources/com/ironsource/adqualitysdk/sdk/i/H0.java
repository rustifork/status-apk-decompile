package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class H0 extends WebChromeClient implements InterfaceC0661 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final WebChromeClient f252;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String f251 = StringFog.decrypt("1TSniQM0BK7nEqmjDigfh+cyqrgKMgSx\n", "glHFymtGa8M=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f250 = StringFog.decrypt("OJKVn98PlAI6k7atzy2MADCahIvBB4EcKw==\n", "X/fhyK1u5HI=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f249 = StringFog.decrypt("0NzZZGAnGLz00d9fbxU+st7cw0Q=\n", "t7mtMAJwfd4=\n");

    public H0(WebChromeClient webChromeClient) {
        this.f252 = webChromeClient;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        try {
            this.f252.getDefaultVideoPoster();
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("3IK6OLZfK0+5nZw1iBYxVfyerSXkGCdV3ZWuNrETNnfwlK04lBAxVfyC\n", "mfDIV8R/QiE=\n"), th, false);
        }
        return super.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        try {
            this.f252.getVideoLoadingProgressView();
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("dROGZw7RtYAQDKBqMJivmlUPkXpclrmaZgiQbRO9s49UCJpvLIOziUIEh3sqmLmZ\n", "MGH0CHzx3O4=\n"), th, false);
        }
        return super.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void getVisitedHistory(ValueCallback valueCallback) {
        try {
            this.f252.getVisitedHistory(valueCallback);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("uXDWmKLNR8Xcb/CVnIRd35lswYXwikvfqmvXnqSISuOVcdCYopQ=\n", "/AKk99DtLqs=\n"), th, false);
        }
        super.getVisitedHistory(valueCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        try {
            this.f252.onCloseWindow(webView);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("OktMmEHLT/FfVGqVf4JV6xpXW4UThEjcE1ZNkmSCSPsQTg==\n", "fzk+9zPrJp8=\n"), th, false);
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        try {
            this.f252.onConsoleMessage(str, i, str2);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("LNEu5Be54GhJzgjpKfD6cgzNOflF9udFBs0v5An8xGMa0D3sAA==\n", "aaNci2WZiQY=\n"), th, false);
        }
        super.onConsoleMessage(str, i, str2);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        try {
            this.f252.onCreateWindow(webView, z, z2, message);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("1H/POPOzlJ2xYOk1zfqOh/Rj2CWh/JOw42jcI+TElJ31Yso=\n", "kQ29V4GT/fM=\n"), th, false);
        }
        return super.onCreateWindow(webView, z, z2, message);
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        try {
            this.f252.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("LdCrvKxVPRBIz42xkhwnCg3MvKH+Gjo7EMG8troQMDoJ1rixvwYxLx3NrbI=\n", "aKLZ0951VH4=\n"), th, false);
        }
        super.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        try {
            this.f252.onGeolocationPermissionsHidePrompt();
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("OMCJjifb1h9d36+DGZLMBRjcnpN1lNE2GN2XjjaayxgS3KuEJ5bWAg7blI8ms9YVGOKJjjiLyw==\n", "fbL74VX7v3E=\n"), th, false);
        }
        super.onGeolocationPermissionsHidePrompt();
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        try {
            this.f252.onGeolocationPermissionsShowPrompt(str, callback);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("QvEfJ8WEmcwn7jkq+82D1mLtCDqXy57lYuwBJ9TFhMto7T0txcmZ0XTqAibE95jNcNMfJ9rUhA==\n", "B4NtSLek8KI=\n"), th, false);
        }
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        try {
            this.f252.onHideCustomView();
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("RrTWupPGP7Ijq/C3rY8lqGaowafBiTiUaqLBlpSVIrNukM2wlg==\n", "A8ak1eHmVtw=\n"), th, false);
        }
        super.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f252.onJsAlert(webView, str, str2, jsResult);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("Wot+pLFQo8I/lFipjxm52HqXabnjH6TmbLhgrrEE\n", "H/kMy8Nwyqw=\n"), th, false);
        }
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f252.onJsBeforeUnload(webView, str, str2, jsResult);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("XiMRDeY72Uw7PDcA2HLDVn4/BhC0dN5oaBMGBPtp1Xd1PQwD8A==\n", "G1FjYpQbsCI=\n"), th, false);
        }
        return super.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        try {
            this.f252.onJsConfirm(webView, str, str2, jsResult);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("LYIqczUJZVpInQx+C0B/QA2ePW5nRmJ+G7M3ciFAflk=\n", "aPBYHEcpDDQ=\n"), th, false);
        }
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        try {
            try {
                this.f252.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                webView = webView;
                str = str;
                str2 = str2;
                str3 = str3;
                jsPromptResult = jsPromptResult;
            } catch (Throwable th) {
                th = th;
                webView = webView;
                str = str;
                str2 = str2;
                str3 = str3;
                jsPromptResult = jsPromptResult;
                AbstractC1303.m11318(f251, StringFog.decrypt("8qXqs14slymXusy+YGWNM9K5/a4MY5ANxIfqs0F8ig==\n", "t9eY3CwM/kc=\n"), th, false);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsTimeout() {
        try {
            this.f252.onJsTimeout();
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("dLLp4SJo1MMRrc/sHCHO2VSu/vxwJ9PnQpTy4zUnyNk=\n", "McCbjlBIva0=\n"), th, false);
        }
        return super.onJsTimeout();
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        try {
            this.f252.onProgressChanged(webView, i);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("RFZLiZejdrIhSW2EqepsqGRKXJTF7HGMc0telIDwbJ9pRVeBgOc=\n", "ASQ55uWDH9w=\n"), th, false);
        }
        super.onProgressChanged(webView, i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        try {
            this.f252.onReceivedIcon(webView, bitmap);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("4qzf0w23C1qHs/neM/4RQMKwyM5f+Axmwr3I1QnyBn3EscM=\n", "p96tvH+XYjQ=\n"), th, false);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        try {
            this.f252.onReceivedTitle(webView, str);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("PCYCR+mhSaRZOSRK1+hTvhw6FVq77k6YHDcVQe3kRJ4QIBxN\n", "eVRwKJuBIMo=\n"), th, false);
        }
        super.onReceivedTitle(webView, str);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        try {
            this.f252.onReceivedTouchIconUrl(webView, str, z);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("kYzA/r6+bJH0k+bzgPd2i7GQ1+Ps8WutsZ3X+Lr7Yau7i9H5hf1qkYGM3g==\n", "1P6ykcyeBf8=\n"), th, false);
        }
        super.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override // android.webkit.WebChromeClient
    public final void onRequestFocus(WebView webView) {
        try {
            this.f252.onRequestFocus(webView);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("UOKPmjMvuvQ1/amXDWag7nD+mIdhYL3IcOGIkDJ7lfV25Y4=\n", "FZD99UEP05o=\n"), th, false);
        }
        super.onRequestFocus(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        try {
            this.f252.onShowCustomView(view, customViewCallback);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("9tq2KKsUWvOTxZAllV1A6dbGoTX5W13O28ezBKxHR/Le/q0irg==\n", "s6jER9k0M50=\n"), th, false);
        }
        super.onShowCustomView(view, customViewCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[RETURN] */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0661
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10757(C1212 c1212, String str, ArrayList arrayList, C0765 c0765, C0903 c0903) {
        byte b;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != 1395849045) {
                b = (iHashCode == 1442029578 && str.equals(f250)) ? (byte) 0 : (byte) -1;
                if (b != 0) {
                    return null;
                }
                if (b == 1) {
                    return this.f252;
                }
                new C5049c0(c1212, c0903, f251, str).m11027(c1212.m11290());
            } else {
                if (str.equals(f249)) {
                    b = 1;
                }
                if (b != 0) {
                }
            }
        } catch (Exception e) {
            AbstractC0927.m11093(c1212.m11290(), AbstractC1169.m11281("Mw==\n", "FJd+s6BqPHo=\n", AbstractC0701.m10990("w2CD4XQpjP/vfpSuY3Ge9PNmmOBhKazy5FGZ/GlkntTqe5Tgck2e9OlgkPppe9v552aY+GMplvLy\nep7qJi4=\n", "hhLxjgYJ+5c=\n", new StringBuilder(), str)), e, null);
        }
        return null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        try {
            this.f252.onPermissionRequest(permissionRequest);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("doLqzeX5h0kTnczA27CdU1ae/dC3toB3VoL1y+Sqh0hdov3T4rydUw==\n", "M/CYopfZ7ic=\n"), th, false);
        }
        try {
            super.onPermissionRequest(permissionRequest);
        } catch (Throwable th2) {
            AbstractC1303.m11318(f251, StringFog.decrypt("1pbiPy8qHPazh/E8MWMb/7OL4jk6Yxu4/IrANS9nHOvgjf8+D28E7faX5A==\n", "k+SQUF0KdZg=\n"), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        try {
            this.f252.onPermissionRequestCanceled(permissionRequest);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("pZbKUrED8bDAiexfj0rrqoWK3U/jTPaOhZbVVLBQ8bGOtt1MtkbrqqOF1l6mT/26\n", "4OS4PcMjmN4=\n"), th, false);
        }
        try {
            super.onPermissionRequestCanceled(permissionRequest);
        } catch (Throwable th2) {
            AbstractC1303.m11318(f251, StringFog.decrypt("h3NRf2jvcE3iYkJ8dqZ3ROJuUXl9pncDrW9zdWiicFCxaEx+SKpoVqdyV1N7oXpGrmRH\n", "wgEjEBrPGSM=\n"), th2, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        try {
            this.f252.onShowFileChooser(webView, valueCallback, fileChooserParams);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("NOJF2EVlfD9R/WPVeyxmJRT+UsUXKnsCGf9A8V4pcBIZ/1jEUjc=\n", "cZA3tzdFFVE=\n"), th, false);
        }
        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        try {
            this.f252.onConsoleMessage(consoleMessage);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("oMs9GZRymWTF1BsUqjuDfoDXKgTGPZ5Jitc8GYo3vW+Wyi4Rgw==\n", "5blPduZS8Ao=\n"), th, false);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        try {
            this.f252.onShowCustomView(view, i, customViewCallback);
        } catch (Throwable th) {
            AbstractC1303.m11318(f251, StringFog.decrypt("XTNWXDV8jCY4LHBRCzWWPH0vQUFnM4sbcC5TcDIvkSd1F01WMA==\n", "GEEkM0dc5Ug=\n"), th, false);
        }
        super.onShowCustomView(view, i, customViewCallback);
    }
}
