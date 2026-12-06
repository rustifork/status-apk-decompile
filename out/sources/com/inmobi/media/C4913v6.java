package com.inmobi.media;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.inmobi.ads.rendering.InMobiAdActivity;
import io.bidmachine.util.network.NetworkUtils;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.v6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4913v6 extends W2 {
    public final String f;
    public final Function0 g;
    public final Function1 h;
    public final Function2 i;
    public final InterfaceC4832s9 j;
    public Yb k;
    public Wb l;
    public final Ck m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4913v6(String api, Function0 onUserLandingCompleted, Function1 onLpLifecycleEvent, Function2 fireLandingPageTracker, Y9 y9, InterfaceC4832s9 interfaceC4832s9, long j) {
        super(y9);
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(onUserLandingCompleted, "onUserLandingCompleted");
        Intrinsics.checkNotNullParameter(onLpLifecycleEvent, "onLpLifecycleEvent");
        Intrinsics.checkNotNullParameter(fireLandingPageTracker, "fireLandingPageTracker");
        this.f = api;
        this.g = onUserLandingCompleted;
        this.h = onLpLifecycleEvent;
        this.i = fireLandingPageTracker;
        this.j = interfaceC4832s9;
        this.m = new Ck(j, y9, new Function1() { // from class: com.inmobi.media.v6$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4913v6.a(this.f$0, (String) obj);
            }
        });
        String str = "init constructor " + this;
    }

    public final boolean a(WebView webView, String str) {
        String url;
        Integer num;
        int i;
        InterfaceC4885u6 interfaceC4885u6;
        InterfaceC4677mn userLeftApplicationListener;
        if (this.e.get()) {
            return true;
        }
        Y9 y9 = this.f6238a;
        if (y9 != null) {
            ((Z9) y9).a("EmbeddedBrowserViewClient", "onShouldOverrideUrlLoading: " + str);
        }
        Ck ck = this.m;
        if (!ck.f) {
            ck.g = Ak.c;
        }
        ck.h = true;
        ck.a();
        if (webView instanceof V2) {
            url = str;
            Tb tbA = Ub.a(((V2) webView).getLandingPageHandler(), this.f, (String) null, url, this.k, 16);
            num = tbA.b;
            i = tbA.f6184a;
        } else {
            url = str;
            num = null;
            i = 0;
        }
        if (i == 0) {
            Ck ck2 = this.m;
            ck2.getClass();
            ck2.g = Ak.d;
            return false;
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                return false;
            }
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 10);
            Wb wb = this.l;
            if (wb != null) {
                wb.a(3, false, url, numValueOf);
            }
            return true;
        }
        Ck ck3 = this.m;
        ck3.getClass();
        ck3.g = Ak.e;
        boolean z = webView instanceof C4940w6;
        if (z) {
            ViewParent parent = ((C4940w6) webView).getParent();
            if ((parent instanceof C4801r6) && (userLeftApplicationListener = ((C4801r6) parent).getUserLeftApplicationListener()) != null) {
                userLeftApplicationListener.a();
            }
        }
        Function1 function1 = this.h;
        C4615kj c4615kj = Ej.h1;
        String str2 = this.f;
        c4615kj.getClass();
        function1.invoke(C4615kj.a(str2, "onNavigatingAway"));
        a(webView);
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(this)");
        if (!Y3.a(uri) || Intrinsics.areEqual("play.google.com", uri.getHost()) || Intrinsics.areEqual("market.android.com", uri.getHost()) || Intrinsics.areEqual(NetworkUtils.PROTOCOL_MARKET, uri.getScheme())) {
            if (webView.canGoBack()) {
                webView.goBack();
            } else if (z) {
                ViewParent parent2 = ((C4940w6) webView).getParent();
                if ((parent2 instanceof C4801r6) && (interfaceC4885u6 = ((C4801r6) parent2).d) != null) {
                    C4916v9.a(((C4888u9) interfaceC4885u6).f6746a);
                }
            }
            InterfaceC4832s9 interfaceC4832s9 = this.j;
            if (interfaceC4832s9 != null) {
                ((C4842sj) interfaceC4832s9).f6713a.z();
            }
        }
        a(this, 2, false, url, 8);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        String str2;
        Y9 y9 = this.f6238a;
        if (y9 != null) {
            ((Z9) y9).a("EmbeddedBrowserViewClient", "onPageCommitVisible: " + str);
        }
        Ck ck = this.m;
        if (ck.f || ck.f5808a <= 0) {
            str2 = str;
        } else {
            long j = ck.e;
            ck.a();
            CoroutineScope coroutineScope = ck.d;
            Bk bk = new Bk(ck, j, str, webView, null);
            str2 = str;
            ck.i = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, bk, 3, null);
        }
        a(this, 4, true, str2, 8);
    }

    @Override // com.inmobi.media.W2, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        Y9 y9 = this.f6238a;
        if (y9 != null) {
            ((Z9) y9).a("EmbeddedBrowserViewClient", "onPageFinished: " + str);
        }
        a(this, 2, true, str, 8);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        Ck ck = this.m;
        if (!ck.f && ck.f5808a > 0) {
            ck.e++;
            ck.f = false;
            ck.g = Ak.b;
            ck.h = false;
            ck.a();
        }
        Y9 y9 = this.f6238a;
        if (y9 != null) {
            ((Z9) y9).a("EmbeddedBrowserViewClient", "onPageStarted: " + str);
        }
        Function1 function1 = this.h;
        C4615kj c4615kj = Ej.h1;
        String str2 = this.f;
        c4615kj.getClass();
        function1.invoke(C4615kj.a(str2, "onPageStart"));
        a(this, 1, true, str, 8);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, int i, String description, String failingUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        Integer numValueOf = Integer.valueOf(i);
        Wb wb = this.l;
        if (wb != null) {
            wb.a(3, false, failingUrl, numValueOf);
        }
        Ck ck = this.m;
        ck.getClass();
        Intrinsics.checkNotNullParameter("RECEIVED_ERROR", "reason");
        ck.a("RECEIVED_ERROR", failingUrl);
        Y9 y9 = this.f6238a;
        if (y9 != null) {
            ((Z9) y9).a("EmbeddedBrowserViewClient", "onReceivedError: " + failingUrl);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        Ck ck = this.m;
        String string = webResourceRequest.getUrl().toString();
        ck.getClass();
        Intrinsics.checkNotNullParameter("RECEIVED_HTTP_ERROR", "reason");
        ck.a("RECEIVED_HTTP_ERROR", string);
    }

    @Override // com.inmobi.media.W2, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detail, "detail");
        boolean zOnRenderProcessGone = super.onRenderProcessGone(view, detail);
        if (Build.VERSION.SDK_INT >= 26) {
            Wb wb = this.l;
            if (wb != null) {
                wb.a(3, true, null, 8007);
            }
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("source", "embedded_browser"), TuplesKt.to("isCrashed", Boolean.valueOf(detail.didCrash())));
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("WebViewRenderProcessGoneEvent", mapMutableMapOf, EnumC4704nm.f6602a);
        }
        Ck ck = this.m;
        String url = view.getUrl();
        ck.getClass();
        Intrinsics.checkNotNullParameter("RENDER_PROCESS_GONE", "reason");
        ck.a("RENDER_PROCESS_GONE", url);
        return zOnRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        Uri url;
        Y9 y9 = this.f6238a;
        if (y9 != null) {
            ((Z9) y9).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        Y5.f6284a.getClass();
        if (!Y5.x()) {
            return false;
        }
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (string = url.toString()) == null) {
            string = "";
        }
        if (webView == null || string.length() <= 0) {
            return false;
        }
        return a(webView, string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Y9 y9 = this.f6238a;
        if (y9 != null) {
            ((Z9) y9).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (webView == null || str == null) {
            return false;
        }
        return a(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        Y9 y9 = this.f6238a;
        if (y9 != null) {
            ((Z9) y9).a("EmbeddedBrowserViewClient", "onReceivedError: " + request.getUrl());
        }
        if (request.isForMainFrame()) {
            Integer numValueOf = Integer.valueOf(error.getErrorCode());
            String string = request.getUrl().toString();
            Wb wb = this.l;
            if (wb != null) {
                wb.a(3, true, string, numValueOf);
            }
            Ck ck = this.m;
            String string2 = request.getUrl().toString();
            ck.getClass();
            Intrinsics.checkNotNullParameter("RECEIVED_ERROR", "reason");
            ck.a("RECEIVED_ERROR", string2);
        }
    }

    public static final Unit a(C4913v6 c4913v6, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC4832s9 interfaceC4832s9 = c4913v6.j;
        if (interfaceC4832s9 != null) {
            C4842sj c4842sj = (C4842sj) interfaceC4832s9;
            Intrinsics.checkNotNullParameter(reason, "reason");
            if (c4842sj.f6713a.getFullScreenActivity() instanceof InMobiAdActivity) {
                Activity fullScreenActivity = c4842sj.f6713a.getFullScreenActivity();
                Intrinsics.checkNotNull(fullScreenActivity, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                ((InMobiAdActivity) fullScreenActivity).a(reason);
            }
        }
        return Unit.INSTANCE;
    }

    public static void a(C4913v6 c4913v6, int i, boolean z, String str, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        Wb wb = c4913v6.l;
        if (wb != null) {
            wb.a(i, z, str, null);
        }
    }
}
