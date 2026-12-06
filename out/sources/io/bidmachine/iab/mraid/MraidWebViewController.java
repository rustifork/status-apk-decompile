package io.bidmachine.iab.mraid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.amazon.a.a.o.b.f;
import com.google.common.base.Ascii;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.w;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.bridge.JsBridgeHandler;
import io.bidmachine.iab.mraid.MraidWebViewController;
import io.bidmachine.iab.script.ScriptInjector;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.model.ScriptConfig;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public class MraidWebViewController {
    public static final String TAG = "MraidWebViewController";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Callback f10641a;
    private final long b;
    private final MraidWebView c;
    private final AtomicBoolean d;
    private final ScriptInjector e;
    private final MraidClick f;
    private boolean g;
    private boolean h;
    private MraidViewState i;
    private MraidOrientationProperties j;

    public interface Callback {
        void onCalendarEvent(String eventJson);

        void onClose();

        void onError(IabError iabError);

        void onExpand(String url);

        void onLoaded();

        void onOpen(String url);

        void onOpenPrivacySheet(String json);

        void onOrientation(MraidOrientationProperties orientationProperties);

        void onPageFinished(String url);

        void onPlayVideo(String url);

        void onResize(MraidResizeProperties resizeProperties);

        void onStorePicture(String url);

        void onUseCustomClose(boolean use);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b extends WebViewClient {
        private b() {
        }

        private void a(final String str, final String str2, final int i) {
            MraidLog.d(MraidWebViewController.TAG, new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$b$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidWebViewController.b.b(str, str2, i);
                }
            });
            if (str2 == null || !str2.contains("ERR_INTERNET_DISCONNECTED")) {
                return;
            }
            MraidWebViewController.this.h = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String b() {
            return "onPageFinished";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String c() {
            return "onPageStarted";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String d() {
            return "onRenderProcessGone";
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            MraidLog.d(MraidWebViewController.TAG, new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$b$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidWebViewController.b.b();
                }
            });
            if (MraidWebViewController.this.d.compareAndSet(false, true)) {
                MraidWebViewController.this.f10641a.onPageFinished(str);
                MraidWebViewController.this.c.onPageFinished();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            MraidLog.d(MraidWebViewController.TAG, new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$b$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidWebViewController.b.c();
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Uri url = webResourceRequest.getUrl();
            a(url != null ? url.toString() : null, webResourceError.getDescription().toString(), webResourceError.getErrorCode());
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            MraidLog.d(MraidWebViewController.TAG, new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$b$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidWebViewController.b.d();
                }
            });
            MraidWebViewController.this.destroy();
            MraidWebViewController.this.f10641a.onError(IabError.internal("WebViewClient - onRenderProcessGone"));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return a(webResourceRequest.getUrl()) ? a() : super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith(MraidUtils.COMMAND_URL_PREFIX)) {
                MraidWebViewController.this.a(str);
                return true;
            }
            if (JsBridgeHandler.isHandled(str)) {
                JsBridgeHandler.handleJsCommand(MraidWebViewController.this.c, str);
                return true;
            }
            MraidWebViewController.this.c(str);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String b(String str, String str2, int i) {
            return "onError: " + str + " / " + str2 + " / " + i;
        }

        boolean a(String str) {
            return a(Uri.parse(str.toLowerCase(Locale.US)));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (a(str)) {
                return a();
            }
            return super.shouldInterceptRequest(webView, str);
        }

        boolean a(Uri uri) {
            return w.k.equals(uri.getLastPathSegment());
        }

        private WebResourceResponse a() {
            String strB = MraidUtils.b();
            Charset charset = StandardCharsets.UTF_8;
            return new WebResourceResponse("text/javascript", charset.name(), new ByteArrayInputStream(strB.getBytes(charset)));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            a(str2, str, i);
            super.onReceivedError(webView, i, str, str2);
        }
    }

    private class c implements MraidWebViewListener {
        private c() {
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewListener
        public void onMraidScreenMetricsChanged(MraidScreenMetrics mraidScreenMetrics) {
            if (!MraidWebViewController.this.d.get() || MraidWebViewController.this.i == MraidViewState.HIDDEN) {
                return;
            }
            MraidWebViewController.this.applyScreenMetrics(mraidScreenMetrics);
        }
    }

    public MraidWebViewController(Context context, Callback callback, long expandTimeWindowMs) {
        this.f10641a = callback;
        this.b = expandTimeWindowMs;
        MraidWebView mraidWebView = new MraidWebView(context, this);
        this.c = mraidWebView;
        mraidWebView.setWebViewClient(new b());
        mraidWebView.setMraidWebViewListener(new c());
        this.g = false;
        this.h = false;
        this.i = MraidViewState.LOADING;
        this.d = new AtomicBoolean(false);
        this.e = new ScriptInjector(mraidWebView);
        this.f = new MraidClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String e() {
        return "data is null or empty";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String f() {
        return "data must be base64 encoded json";
    }

    private void g() {
        injectJs("mraid.nativeCallComplete();");
    }

    public void applyClick(Point point) {
        injectJs(this.f.getJs(point));
    }

    public void applyLogLevel(int level) {
        if (level == 3) {
            injectJs("mraid.logLevel = mraid.LogLevelEnum.DEBUG;");
            return;
        }
        if (level == 4) {
            injectJs("mraid.logLevel = mraid.LogLevelEnum.INFO;");
            return;
        }
        if (level == 5) {
            injectJs("mraid.logLevel = mraid.LogLevelEnum.WARNING;");
        } else if (level == 6) {
            injectJs("mraid.logLevel = mraid.LogLevelEnum.ERROR;");
        } else {
            injectJs("mraid.logLevel = mraid.LogLevelEnum.NONE;");
        }
    }

    public void applyPlacement(MraidPlacementType mraidPlacementType) {
        if (mraidPlacementType == null) {
            return;
        }
        injectJs("mraid.setPlacementType('" + mraidPlacementType.b() + "');");
    }

    public void applyScreenMetrics(MraidScreenMetrics mraidScreenMetrics) {
        Rect screenRectDp = mraidScreenMetrics.getScreenRectDp();
        Rect rootViewRectDp = mraidScreenMetrics.getRootViewRectDp();
        injectJs("mraid.setScreenSize(" + screenRectDp.width() + f.f4369a + screenRectDp.height() + ");mraid.setMaxSize(" + rootViewRectDp.width() + f.f4369a + rootViewRectDp.height() + ");mraid.setCurrentPosition(" + Utils.stringifyRect(mraidScreenMetrics.getCurrentAdRectDp()) + ");mraid.setDefaultPosition(" + Utils.stringifyRect(mraidScreenMetrics.getDefaultAdRectDp()) + ");mraid.fireSizeChangeEvent(" + Utils.stringifySize(mraidScreenMetrics.getCurrentAdRectDp()) + ");");
    }

    public void applyState(MraidViewState mraidViewState) {
        this.i = mraidViewState;
        injectJs("mraid.fireStateChangeEvent('" + mraidViewState.toJsString() + "');");
    }

    public void applySupportedServices(MraidNativeFeatureManager mraidNativeFeatureManager) {
        injectJs("mraid.setSupports(mraid.SUPPORTED_FEATURES.CALENDAR, " + mraidNativeFeatureManager.isCalendarFeatureAvailable() + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.INLINEVIDEO, " + mraidNativeFeatureManager.isInlineVideoFeatureAvailable() + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.SMS, " + mraidNativeFeatureManager.isSmsFeatureAvailable() + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.STOREPICTURE, " + mraidNativeFeatureManager.isStorePictureFeatureAvailable() + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.TEL, " + mraidNativeFeatureManager.isTelFeatureAvailable() + ");");
    }

    public void applyViewable(boolean viewable) {
        injectJs("mraid.fireViewableChangeEvent(" + viewable + ");");
    }

    public void destroy() {
        this.e.destroy();
        MraidWebView mraidWebView = this.c;
        Utils.removeFromParent(mraidWebView);
        mraidWebView.destroy();
    }

    public MraidOrientationProperties getLastOrientationProperties() {
        return this.j;
    }

    public MraidScreenMetrics getMraidScreenMetrics() {
        return this.c.getMraidScreenMetrics();
    }

    public MraidWebView getMraidWebView() {
        return this.c;
    }

    public void injectJs(String js) {
        this.e.injectAtRuntime(js);
    }

    public boolean isReceivedJsError() {
        return this.h;
    }

    public boolean isUseCustomClose() {
        return this.g;
    }

    public void load(String url) {
        this.d.set(false);
        this.c.loadUrl(url);
    }

    public void notifyReady() {
        injectJs("mraid.fireReadyEvent();");
    }

    public void onViewabilityChanged(boolean isViewable) {
        this.c.onViewabilityChanged(isViewable);
        if (this.d.get()) {
            applyViewable(isViewable);
        }
    }

    public void reset() {
        this.c.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        if (!this.c.wasClicked()) {
            MraidLog.d(TAG, new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidWebViewController.b();
                }
            });
        } else {
            this.f10641a.onOpen(str);
            this.c.resetClicked();
        }
    }

    private void d(String str) {
        if (this.b == 0 || System.currentTimeMillis() - this.c.getClickTimeMs() > this.b) {
            return;
        }
        this.f10641a.onExpand(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b() {
        return "Can't open url because webView wasn't clicked";
    }

    public void load(String baseUrl, String data, List<ScriptConfig> scripts) {
        this.d.set(false);
        if (scripts != null) {
            this.e.injectStart(baseUrl, scripts);
        }
        this.f.configure(scripts);
        this.c.loadDataWithBaseURL(baseUrl, this.e.modifyHtml(MraidUtils.processRawHtml(data), UByte$$ExternalSyntheticBackport0.m(new Object[]{ScriptConfig.createInline("mraid", 0, MraidUtils.b(), true), ScriptConfig.createInline(JsBridgeHandler.SCRIPT_ID, 1, JsBridgeHandler.obtainJs())})), "text/html", "UTF-8", null);
        applyLogLevel(MraidLog.logLevel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str) {
        Map<String, String> commandUrl;
        MraidLog.d(TAG, new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MraidWebViewController.b(str);
            }
        });
        try {
            commandUrl = MraidUtils.parseCommandUrl(str);
        } catch (Throwable th) {
            MraidLog.e(TAG, th);
        }
        if (commandUrl == null) {
            return;
        }
        String str2 = commandUrl.get("command");
        if (str2 == null) {
            MraidLog.w(TAG, (Function0<String>) new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidWebViewController.a();
                }
            });
        } else {
            a(str2, commandUrl);
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(String str) {
        return "handleJsCommand - " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String d() {
        return "mraid.resize is not supported";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String c() {
        return "url is null or empty";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a() {
        return "handleJsCommand not found";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(String str, Map map) {
        str.hashCode();
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1886160473:
                if (str.equals("playVideo")) {
                    b2 = 0;
                }
                break;
            case -1700226527:
                if (str.equals(MraidUtils.COMMAND_OPEN_PRIVACY_SHEET)) {
                    b2 = 1;
                }
                break;
            case -1289167206:
                if (str.equals(n.e)) {
                    b2 = 2;
                }
                break;
            case -1097519099:
                if (str.equals("loaded")) {
                    b2 = 3;
                }
                break;
            case -1041060124:
                if (str.equals("noFill")) {
                    b2 = 4;
                }
                break;
            case -934437708:
                if (str.equals(n.g)) {
                    b2 = 5;
                }
                break;
            case -733616544:
                if (str.equals("createCalendarEvent")) {
                    b2 = 6;
                }
                break;
            case 3417674:
                if (str.equals("open")) {
                    b2 = 7;
                }
                break;
            case 94756344:
                if (str.equals("close")) {
                    b2 = 8;
                }
                break;
            case 133423073:
                if (str.equals(n.h)) {
                    b2 = 9;
                }
                break;
            case 459238621:
                if (str.equals("storePicture")) {
                    b2 = 10;
                }
                break;
            case 1614272768:
                if (str.equals("useCustomClose")) {
                    b2 = Ascii.VT;
                }
                break;
        }
        switch (b2) {
            case 0:
                this.f10641a.onPlayVideo((String) map.get("url"));
                break;
            case 1:
                String str2 = (String) map.get("data");
                if (TextUtils.isEmpty(str2)) {
                    MraidLog.e(TAG, (Function0<String>) new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MraidWebViewController.e();
                        }
                    });
                } else {
                    try {
                        this.f10641a.onOpenPrivacySheet(new String(Base64.decode(str2, 2)));
                    } catch (Throwable unused) {
                        MraidLog.e(TAG, (Function0<String>) new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MraidWebViewController.f();
                            }
                        });
                        return;
                    }
                }
                break;
            case 2:
                d((String) map.get("url"));
                break;
            case 3:
                this.f10641a.onLoaded();
                break;
            case 4:
                this.f10641a.onError(IabError.noFIll("Fired noFill event from mraid.js"));
                break;
            case 5:
                MraidLog.d(TAG, new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MraidWebViewController.d();
                    }
                });
                break;
            case 6:
                this.f10641a.onCalendarEvent((String) map.get("eventJSON"));
                break;
            case 7:
                String str3 = (String) map.get("url");
                if (TextUtils.isEmpty(str3)) {
                    MraidLog.e(TAG, (Function0<String>) new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MraidWebViewController.c();
                        }
                    });
                } else {
                    c(str3);
                }
                break;
            case 8:
                this.f10641a.onClose();
                break;
            case 9:
                MraidOrientationProperties mraidOrientationProperties = new MraidOrientationProperties(Boolean.parseBoolean((String) map.get("allowOrientationChange")), MraidOrientationProperties.forceOrientationFromString((String) map.get("forceOrientation")));
                this.j = mraidOrientationProperties;
                this.f10641a.onOrientation(mraidOrientationProperties);
                break;
            case 10:
                this.f10641a.onStorePicture((String) map.get("url"));
                break;
            case 11:
                boolean z = Boolean.parseBoolean((String) map.get("useCustomClose"));
                if (this.g != z) {
                    this.g = z;
                    this.f10641a.onUseCustomClose(z);
                }
                break;
        }
    }
}
