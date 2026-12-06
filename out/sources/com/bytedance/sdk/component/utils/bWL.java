package com.bytedance.sdk.component.utils;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes9.dex */
public class bWL {
    private static final IlO IlO = new MY();

    private static class IlO {
        private IlO() {
        }

        public void IlO(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    private static class MY extends IlO {
        private MY() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.bWL.IlO
        public void IlO(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (Throwable th) {
                    boolean z = th instanceof IllegalStateException;
                }
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static void IlO(WebView webView, String str) {
        IlO.IlO(webView, str);
    }
}
