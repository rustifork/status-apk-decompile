package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class P0 extends WebViewClient implements Q0, InterfaceC0661 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final WebViewClient f285;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final WebViewClient f286;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f284 = StringFog.decrypt("KSrfF5E8hoISJtgvjB2UohE93DWXKw==\n", "fk+9QfhZ8cE=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f283 = StringFog.decrypt("KRyo7g8vR9UrHYvcHxhewDk6sNAYIEM=\n", "TnncuX1ON6U=\n");

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f282 = StringFog.decrypt("6rYcm/PnKdPbug240twl1OOn\n", "jdNoz5GwTLE=\n");

    public P0(WebViewClient webViewClient, WebViewClient webViewClient2) {
        this.f286 = webViewClient;
        this.f285 = webViewClient2;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        try {
            this.f285.doUpdateVisitedHistory(webView, str, z);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("E2rZ+026xYF2df/2c/PfmzN2zuYf/sO6JnzK4FrMxZw/bM7wd/Pfmzlq0g==\n", "VhirlD+arO8=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.doUpdateVisitedHistory(webView, str, z);
        } else {
            super.doUpdateVisitedHistory(webView, str, z);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        try {
            this.f285.onFormResubmission(webView, message, message2);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("YqhFh8Xe7/IHt2OK+5f16EK0UpqXkejaSKhautKN8/5Ks0Sb3pHo\n", "J9o36Lf+hpw=\n"), th, false);
        }
        try {
            WebViewClient webViewClient = this.f286;
            if (webViewClient != null) {
                webViewClient.onFormResubmission(webView, message, message2);
            } else {
                super.onFormResubmission(webView, message, message2);
            }
        } catch (Error e) {
            AbstractC1303.m11318(f284, StringFog.decrypt("L96rSTJKuLhKw7dgLxi8hA/frEQtA6KlA8O3\n", "aqzZJkBq0dY=\n"), (Throwable) e, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        try {
            this.f285.onLoadResource(webView, str);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("oQDWXjYh/YDEH/BTCGjnmoEcwUNkbvqiixPAYyFy+5uWEcE=\n", "5HKkMUQBlO4=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onLoadResource(webView, str);
        } else {
            super.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        try {
            this.f285.onPageCommitVisible(webView, str);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("GLbGUX15t+p9qeBcQzCt8Diq0UwvNrDUPKPRbXs4rPA4oA==\n", "XcS0Pg9Z3oQ=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onPageCommitVisible(webView, str);
        } else {
            super.onPageCommitVisible(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        try {
            this.f285.onPageFinished(webView, str);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("lnGFBAPEK4TzbqMJPY0xnrZtkhlRiyy6smSSLRiKK5m7ZpM=\n", "0wP3a3HkQuo=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        } else {
            super.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        try {
            this.f285.onPageStarted(webView, str, bitmap);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("DUwr2Jl3lLFoUw3Vpz6Oqy1QPMXLOJOPKVk85J82j6stWg==\n", "SD5Zt+tX/d8=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
        } else {
            super.onPageStarted(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        try {
            this.f285.onReceivedClientCertRequest(webView, clientCertRequest);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("tXvydjH1KpzQZNR7D7wwhpVn5Wtjui2glWrlcDWwJ7GcYOV3N5YmgIRb5Wg2sDCG\n", "8AmAGUPVQ/I=\n"), th, false);
        }
        try {
            WebViewClient webViewClient = this.f286;
            if (webViewClient != null) {
                webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
            } else {
                super.onReceivedClientCertRequest(webView, clientCertRequest);
            }
        } catch (Throwable th2) {
            AbstractC1303.m11318(f284, StringFog.decrypt("3k2RwGy8/Hy7XILDcvX7dbtQkcZ59fsy9FGxyn35/GT+W6DDd/n7ZthakdtM+eRn/kyX\n", "mz/jrx6clRI=\n"), th2, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        try {
            this.f285.onReceivedError(webView, i, str, str2);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("RDzziA7pVFkhI9WFMKBOQ2Qg5JVcplNlZC3kjgqsWXJzPO6V\n", "AU6B53zJPTc=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, i, str, str2);
        } else {
            super.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        try {
            this.f285.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("Lr23TreSj3VLopFDiduVbw6hoFPl3YhJDqygSLPXglMfu7VgsMaOSQ6+sES2xg==\n", "a8/FIcWy5hs=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            this.f285.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("me/bwWFywsP88P3MXzvY2bnzzNwzPcX/uf7Mx2U3z+Wo6dnrYSDE3w==\n", "3J2prhNSq60=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        } else {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        try {
            this.f285.onReceivedLoginRequest(webView, str, str2, str3);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("7mm81VknBNiLdprYZ24ews51q8gLaAPkznir011iCfrEfKfUeWIcw85oug==\n", "qxvOuisHbbY=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
        } else {
            super.onReceivedLoginRequest(webView, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            this.f285.onReceivedSslError(webView, sslErrorHandler, sslError);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("4aDF5PNebRCEv+PpzRd3CsG80vmhEWoswbHS4vcbYC3XvvL58xF2\n", "pNK3i4F+BH4=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            this.f285.onRenderProcessGone(webView, renderProcessGoneDetail);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("D6LmxrdFiYpqvcDLiQyTkC++8dvlCo62L77wzLc1kosptefaggqOgQ==\n", "StCUqcVl4OQ=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            return webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(WebView webView, float f, float f2) {
        try {
            this.f285.onScaleChanged(webView, f, f2);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("6PiR3XK9RS6N57fQTPRfNMjkhsAg8kITzuuP10P1TS7K74c=\n", "rYrjsgCdLEA=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onScaleChanged(webView, f, f2);
        } else {
            super.onScaleChanged(webView, f, f2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
        try {
            this.f285.onTooManyRedirects(webView, message, message2);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("BWX697Pqeqtgetz6jaNgsSV57erhpX2RL3jF+a+zQaAkfvr9or5g\n", "QBeImMHKE8U=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onTooManyRedirects(webView, message, message2);
        } else {
            super.onTooManyRedirects(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        try {
            this.f285.onUnhandledKeyEvent(webView, keyEvent);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("SFMOMHJQ5DYtTCg9TBn+LGhPGS0gH+MNY0kdMWQc6DxGRAUadhXjLA==\n", "DSF8XwBwjVg=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onUnhandledKeyEvent(webView, keyEvent);
        } else {
            super.onUnhandledKeyEvent(webView, keyEvent);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            this.f285.shouldInterceptRequest(webView, str);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("8gBQhKmhcUKXH3aJl+hrWNIcR5n78nBDwh5GorX1fV7UF1KfieRpWdIBVg==\n", "t3Ii69uBGCw=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, str) : super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        try {
            this.f285.shouldOverrideKeyEvent(webView, keyEvent);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("yuqNN8EqxIiv9as6/2Pekur2miqTecWJ+vSbF8Vv35Tm/JoT1nPokOr2iw==\n", "j5j/WLMKreY=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        return webViewClient != null ? webViewClient.shouldOverrideKeyEvent(webView, keyEvent) : super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return m10772(webView, str, false);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m10772(WebView webView, String str, boolean z) {
        try {
            if (this.f285.shouldOverrideUrlLoading(webView, str) || z) {
                WebViewClient webViewClient = this.f286;
                if (webViewClient instanceof P0) {
                    ((P0) webViewClient).m10772(webView, str, true);
                }
                return true;
            }
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("9wrpBL+vpPKSFc8Jgea+6NcW/hnt/KXzxxT/JLvqv+7bHP4+v+OB89Mc8gWqp7ju3lE=\n", "sniba82PzZw=\n"), th, false);
        }
        WebViewClient webViewClient2 = this.f286;
        if (webViewClient2 != null && !webViewClient2.getClass().equals(WebViewClient.class)) {
            try {
                return this.f286.shouldOverrideUrlLoading(webView, str);
            } catch (Throwable th2) {
                AbstractC1303.m11318(f284, StringFog.decrypt("GyaEPX+4dKx+ObkgZP90rB04nzdj7D2xNjuDPmnXa6csJp82aM1vrhI7lzZk9nrqKyaaew==\n", "XlT2Ug2YHcI=\n"), th2, false);
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return m10771(webView, webResourceRequest, false);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            this.f285.onReceivedError(webView, webResourceRequest, webResourceError);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("ZftVkCXm00UA5HOdG6/JX0XnQo13qdR5RepCliGj3m5S+0iN\n", "IIkn/1fGuis=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
        } else {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            this.f285.shouldInterceptRequest(webView, webResourceRequest);
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("IgFvLHTdgbtHHkkhSpSboQIdeDEmjoC6Eh95CmiJjacEFm03VJiZoAIAaQ==\n", "Z3MdQwb96NU=\n"), th, false);
        }
        WebViewClient webViewClient = this.f286;
        if (webViewClient != null) {
            return webViewClient.shouldInterceptRequest(webView, webResourceRequest);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m10771(WebView webView, WebResourceRequest webResourceRequest, boolean z) {
        try {
            if (this.f285.shouldOverrideUrlLoading(webView, webResourceRequest) || z) {
                WebViewClient webViewClient = this.f286;
                if (webViewClient instanceof P0) {
                    ((P0) webViewClient).m10771(webView, webResourceRequest, true);
                }
                return true;
            }
        } catch (Throwable th) {
            AbstractC1303.m11318(f284, StringFog.decrypt("/4GxTwF42A2anpdCPzHCF9+dplJTK9kMz5+nbwU9wxHTl6Z1ATT9DNuXqk4UcMMGy4amUwdx\n", "uvPDIHNYsWM=\n"), th, false);
        }
        WebViewClient webViewClient2 = this.f286;
        if (webViewClient2 != null) {
            try {
                return webViewClient2.shouldOverrideUrlLoading(webView, webResourceRequest);
            } catch (Throwable th2) {
                AbstractC1303.m11318(f284, StringFog.decrypt("ihRnJiQGMeTvC1o7P0Ex5IwKfCw4Unj5pwlgJTJpLu+9FHwtM3Mq5oMJdC0/SD+ivQNkPDNVLKM=\n", "z2YVSVYmWIo=\n"), th2, false);
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[Catch: Exception -> 0x003f, TRY_LEAVE, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x0001, B:17:0x002a, B:18:0x0039, B:20:0x003c, B:8:0x0011, B:11:0x001b), top: B:25:0x0001 }] */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0661
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10757(C1212 c1212, String str, ArrayList arrayList, C0765 c0765, C0903 c0903) {
        byte b;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != 368095040) {
                b = (iHashCode == 381550901 && str.equals(f283)) ? (byte) 0 : (byte) -1;
                if (b != 0) {
                    return this.f286;
                }
                if (b != 1) {
                    new C5049c0(c1212, c0903, f284, str).m11027(c1212.m11290());
                } else {
                    return this.f285;
                }
            } else {
                if (str.equals(f282)) {
                    b = 1;
                }
                if (b != 0) {
                }
            }
        } catch (Exception e) {
            AbstractC0927.m11093(c1212.m11290(), AbstractC1169.m11281("aQ==\n", "TnKX/IK3skE=\n", AbstractC0701.m10990("y0h2UHmBnZ7nVmEfbtmPlftObVFsgb2T7GxtWnzihp/rVHB7bsKFhO9Oa00rz4uC50xhH2bEnp7h\nXiQY\n", "jjoEPwuh6vY=\n", new StringBuilder(), str)), e, null);
        }
        return null;
    }
}
