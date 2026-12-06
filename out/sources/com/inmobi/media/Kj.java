package com.inmobi.media;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import io.bidmachine.unified.UnifiedMediationParams;
import io.ktor.sse.ServerSentEventKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Kj extends WebViewRenderProcessClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y9 f5989a;
    public final Oj b;

    public Kj(Y9 y9, Oj oj) {
        this.f5989a = y9;
        this.b = oj;
    }

    @Override // android.webkit.WebViewRenderProcessClient
    public final void onRenderProcessResponsive(WebView view, WebViewRenderProcess webViewRenderProcess) {
        C4445ej c4445ej;
        Intrinsics.checkNotNullParameter(view, "view");
        Y9 y9 = this.f5989a;
        if (y9 != null) {
            ((Z9) y9).a("RenderViewRenderProcessClient", "onRenderProcessResponsive " + view + ServerSentEventKt.SPACE + webViewRenderProcess);
        }
        Oj oj = this.b;
        if (oj != null) {
            Map mapA = oj.a();
            mapA.put(UnifiedMediationParams.KEY_CREATIVE_ID, oj.f6079a.g);
            int i = oj.e + 1;
            oj.e = i;
            mapA.put("count", Integer.valueOf(i));
            String strA = oj.a("RenderProcessResponsive");
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b(strA, mapA, EnumC4704nm.f6602a);
        }
        Y9 y92 = this.f5989a;
        if (y92 == null || (c4445ej = ((Z9) y92).f6308a) == null) {
            return;
        }
        c4445ej.a();
    }

    @Override // android.webkit.WebViewRenderProcessClient
    public final void onRenderProcessUnresponsive(WebView view, WebViewRenderProcess webViewRenderProcess) {
        C4445ej c4445ej;
        Intrinsics.checkNotNullParameter(view, "view");
        Y9 y9 = this.f5989a;
        if (y9 != null) {
            ((Z9) y9).a("RenderViewRenderProcessClient", "onRenderProcessUnresponsive " + view + ServerSentEventKt.SPACE + webViewRenderProcess);
        }
        Oj oj = this.b;
        if (oj != null) {
            Map mapA = oj.a();
            mapA.put(UnifiedMediationParams.KEY_CREATIVE_ID, oj.f6079a.g);
            int i = oj.d + 1;
            oj.d = i;
            mapA.put("count", Integer.valueOf(i));
            String strA = oj.a("RenderProcessUnResponsive");
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b(strA, mapA, EnumC4704nm.f6602a);
        }
        Y9 y92 = this.f5989a;
        if (y92 == null || (c4445ej = ((Z9) y92).f6308a) == null) {
            return;
        }
        c4445ej.a();
    }
}
