package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class b implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.a {
    public static final a c = new a(null);
    public static final int d = 8;
    public static final String e = "TemplateBridgeImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f9307a;
    public final MetricsRecorder b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public b(WebView webView, MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f9307a = webView;
        this.b = metricsRecorder;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.a
    public void a() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, e, "viewReady called, invoking notifyReadyEvent in WebView", null, false, 12, null);
        this.b.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.S.c()).withTag("attached", String.valueOf(this.f9307a.isAttachedToWindow())));
        this.f9307a.evaluateJavascript("notifyReadyEvent()", new ValueCallback() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.b$$ExternalSyntheticLambda1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                b.a(this.f$0, (String) obj);
            }
        });
    }

    public static final void a(b bVar, String str) {
        bVar.b.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.T.c()).withTag("attached", String.valueOf(bVar.f9307a.isAttachedToWindow())));
        MolocoLogger.info$default(MolocoLogger.INSTANCE, e, "notifyReadyEvent call completed, result: " + str, null, false, 12, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.a
    public void a(final boolean z) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, e, "viewVisible: " + z + " called, invoking setIsViewable in WebView", null, false, 12, null);
        this.b.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.U.c()).withTag("viewable", String.valueOf(z)).withTag("attached", String.valueOf(this.f9307a.isAttachedToWindow())));
        this.f9307a.evaluateJavascript("setIsViewable(" + z + ')', new ValueCallback() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.b$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                b.a(this.f$0, z, (String) obj);
            }
        });
    }

    public static final void a(b bVar, boolean z, String str) {
        bVar.b.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.V.c()).withTag("viewable", String.valueOf(z)).withTag("attached", String.valueOf(bVar.f9307a.isAttachedToWindow())));
        MolocoLogger.info$default(MolocoLogger.INSTANCE, e, "setIsViewable call completed, result: " + str, null, false, 12, null);
    }
}
