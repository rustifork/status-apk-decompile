package io.bidmachine.iab.mraid;

import android.content.Context;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.IabSettings;
import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.MraidWebViewController;
import io.bidmachine.iab.utils.ClickAreaFactory;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.model.ScriptConfig;
import io.bidmachine.rendering.utils.PrivacySheetParamsParser;
import io.bidmachine.util.Executable;
import io.bidmachine.util.Utils;
import io.bidmachine.util.ViewUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public class MraidAdView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MraidPlacementType f10601a;
    private final String b;
    private final String c;
    private final long d;
    private final String e;
    private final AtomicBoolean f;
    private final AtomicBoolean g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;
    private final AtomicBoolean j;
    private final GestureDetector k;
    private final MraidNativeFeatureManager l;
    private final MraidNativeFeatureSchemeValidator m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b f10602n;
    private final MraidWebViewController o;
    private final Listener p;
    private final List q;
    MraidWebViewController r;
    private MraidViewState s;
    private final MraidAdRedirectHandler t;
    private boolean u;

    private static class GestureDetectorListener extends GestureDetector.SimpleOnGestureListener {
        private GestureDetectorListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float dx, float dy) {
            return true;
        }
    }

    public interface Listener {
        boolean ignoreExpandUrl(MraidAdView mraidAdView);

        void onCalendarEventIntention(MraidAdView mraidAdView, String url);

        void onChangeOrientationIntention(MraidAdView mraidAdView, MraidOrientationProperties mraidOrientationProperties);

        void onCloseIntention(MraidAdView mraidAdView);

        boolean onExpandIntention(MraidAdView mraidAdView, WebView webView, MraidOrientationProperties mraidOrientationProperties, boolean isUseCustomClose);

        void onExpanded(MraidAdView mraidAdView);

        void onMraidAdViewExpired(MraidAdView mraidAdView, IabError iabError);

        void onMraidAdViewLoadFailed(MraidAdView mraidAdView, IabError iabError);

        void onMraidAdViewPageLoaded(MraidAdView mraidAdView, String url, WebView webView, boolean isUseCustomClose);

        void onMraidAdViewShowFailed(MraidAdView mraidAdView, IabError iabError);

        void onMraidAdViewShown(MraidAdView mraidAdView);

        void onMraidLoadedIntention(MraidAdView mraidAdView);

        void onOpenPrivacySheet(MraidAdView mraidAdView, PrivacySheetParams privacySheetParams);

        void onOpenUrlIntention(MraidAdView mraidAdView, String url);

        void onPlayVideoIntention(MraidAdView mraidAdView, String url);

        boolean onResizeIntention(MraidAdView mraidAdView, WebView webView, MraidResizeProperties mraidResizeProperties, MraidScreenMetrics mraidScreenMetrics);

        void onStorePictureIntention(MraidAdView mraidAdView, String url);

        void onSyncCustomCloseIntention(MraidAdView mraidAdView, boolean isUseCustomClose);
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class MraidWebViewControllerCallback implements MraidWebViewController.Callback {
        private MraidWebViewControllerCallback() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String a(IabError iabError) {
            return "Callback - onError: " + iabError;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String b() {
            return "Callback - onLoaded";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String c(String str) {
            return "Callback - onExpand: " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String d(String str) {
            return "Callback - onOpen: " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String e(String str) {
            return "Callback - onOpenPrivacySheet: " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String f(String str) {
            return "Callback - onPlayVideo: " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String g(String str) {
            return "Callback - onStorePicture: " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(String str) {
            MraidAdView.this.p.onStorePictureIntention(MraidAdView.this, str);
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onCalendarEvent(final String eventJson) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.b(eventJson);
                }
            });
            String strA = MraidAdView.this.f10602n.a(eventJson);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            MraidAdView.this.a(strA, new Executable() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda12
                @Override // io.bidmachine.util.Executable
                public final void execute(Object obj) {
                    this.f$0.a((String) obj);
                }
            });
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onClose() {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.a();
                }
            });
            MraidAdView.this.a();
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onError(final IabError iabError) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.a(iabError);
                }
            });
            MraidAdView.this.a(iabError);
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onExpand(final String url) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.c(url);
                }
            });
            MraidAdView.this.a(url);
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onLoaded() {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.b();
                }
            });
            MraidAdView.this.b();
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onOpen(final String url) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.d(url);
                }
            });
            MraidAdView.this.c(url);
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onOpenPrivacySheet(final String json) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.e(json);
                }
            });
            MraidAdView.this.b(json);
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onOrientation(final MraidOrientationProperties mraidOrientationProperties) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.a(mraidOrientationProperties);
                }
            });
            if (MraidAdView.this.isInterstitial() || MraidAdView.this.s == MraidViewState.EXPANDED) {
                MraidAdView.this.p.onChangeOrientationIntention(MraidAdView.this, mraidOrientationProperties);
            }
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onPlayVideo(final String url) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.f(url);
                }
            });
            if (TextUtils.isEmpty(url)) {
                return;
            }
            try {
                MraidAdView.this.p.onPlayVideoIntention(MraidAdView.this, URLDecoder.decode(url, "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                MraidLog.e("MraidAdView", e);
            }
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onResize(final MraidResizeProperties resizeProperties) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.a(resizeProperties);
                }
            });
            MraidAdView.this.a(resizeProperties);
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onStorePicture(final String url) {
            MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.MraidWebViewControllerCallback.g(url);
                }
            });
            String strB = MraidAdView.this.f10602n.b(url);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            MraidAdView.this.a(strB, new Executable() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$$ExternalSyntheticLambda8
                @Override // io.bidmachine.util.Executable
                public final void execute(Object obj) {
                    this.f$0.h((String) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String a() {
            return "Callback - onClose";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String b(String str) {
            return "Callback - onCalendarEvent: " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String a(MraidResizeProperties mraidResizeProperties) {
            return "Callback - onResize: " + mraidResizeProperties;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String a(MraidOrientationProperties mraidOrientationProperties) {
            return "Callback - onOrientation: " + mraidOrientationProperties;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str) {
            MraidAdView.this.p.onCalendarEventIntention(MraidAdView.this, str);
        }
    }

    private class PrimaryControllerCallback extends MraidWebViewControllerCallback {
        private PrimaryControllerCallback() {
            super();
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onPageFinished(String url) {
            MraidAdView.this.d(url);
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onUseCustomClose(boolean use) {
            Listener listener = MraidAdView.this.p;
            MraidAdView mraidAdView = MraidAdView.this;
            listener.onSyncCustomCloseIntention(mraidAdView, mraidAdView.o.isUseCustomClose());
        }
    }

    private class SecondaryControllerCallback extends MraidWebViewControllerCallback {
        private SecondaryControllerCallback() {
            super();
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onPageFinished(String url) {
            MraidAdView.this.c();
        }

        @Override // io.bidmachine.iab.mraid.MraidWebViewController.Callback
        public void onUseCustomClose(boolean use) {
            MraidAdView mraidAdView = MraidAdView.this;
            if (mraidAdView.r != null) {
                Listener listener = mraidAdView.p;
                MraidAdView mraidAdView2 = MraidAdView.this;
                listener.onSyncCustomCloseIntention(mraidAdView2, mraidAdView2.r.isUseCustomClose());
            }
        }
    }

    public MraidAdView(Context context, MraidPlacementType mraidPlacementType, String baseUrl, String productLink, List<String> nativeFeatures, String pageFinishedScript, Long expandTimeWindowMs, List<ScriptConfig> scriptConfigs, Listener listener) {
        this(context, mraidPlacementType, baseUrl, productLink, nativeFeatures, pageFinishedScript, expandTimeWindowMs, scriptConfigs, listener, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List a(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MraidWebViewController getCurrentMraidWebViewController() {
        MraidWebViewController mraidWebViewController = this.r;
        return mraidWebViewController != null ? mraidWebViewController : this.o;
    }

    private void h() {
        if (this.i.compareAndSet(false, true)) {
            this.p.onMraidAdViewShown(this);
        }
    }

    private void i() {
        this.o.onViewabilityChanged(this.u);
        if (isLoaded() && this.u) {
            g();
            h();
        }
    }

    public void close() {
        setViewState(MraidViewState.HIDDEN);
    }

    public void closeExpanded() {
        MraidWebViewController mraidWebViewController = this.r;
        if (mraidWebViewController != null) {
            mraidWebViewController.destroy();
            this.r = null;
        } else {
            MraidWebView mraidWebView = this.o.getMraidWebView();
            if (mraidWebView.getParent() != this) {
                ViewUtils.addSingleViewSafely(this, mraidWebView);
            }
        }
        setViewState(MraidViewState.DEFAULT);
        i();
    }

    public void closeResized() {
        ViewUtils.addSingleViewSafely(this, this.o.getMraidWebView());
        setViewState(MraidViewState.DEFAULT);
    }

    public void destroy() {
        this.t.complete();
        this.o.destroy();
        MraidWebViewController mraidWebViewController = this.r;
        if (mraidWebViewController != null) {
            mraidWebViewController.destroy();
        }
    }

    public String getBaseUrl() {
        return this.b;
    }

    public MraidOrientationProperties getLastOrientationProperties() {
        return this.o.getLastOrientationProperties();
    }

    public MraidViewState getMraidViewState() {
        return this.s;
    }

    public WebView getWebView() {
        return this.o.getMraidWebView();
    }

    public void handleRedirect(ClickAreaFactory clickAreaFactory) {
        this.t.handle(clickAreaFactory);
    }

    public boolean isInterstitial() {
        return this.f10601a == MraidPlacementType.INTERSTITIAL;
    }

    public boolean isLoaded() {
        return this.f.get();
    }

    public boolean isOpenNotified() {
        return this.j.get();
    }

    public boolean isReceivedJsError() {
        return this.o.isReceivedJsError();
    }

    public boolean isUseCustomClose() {
        return this.o.isUseCustomClose();
    }

    public void load(String htmlData) {
        if (htmlData == null) {
            a(IabError.noRequiredArguments("Html data are null"));
        } else {
            this.o.load(this.b, htmlData, this.q);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.k.onTouchEvent(event)) {
            event.setAction(3);
        }
        return super.onTouchEvent(event);
    }

    public void onViewabilityChanged(boolean isViewable) {
        this.u = isViewable;
        MraidWebViewController mraidWebViewController = this.r;
        if (mraidWebViewController != null) {
            mraidWebViewController.onViewabilityChanged(isViewable);
        } else {
            i();
        }
    }

    void setViewState(MraidViewState mraidViewState) {
        this.s = mraidViewState;
        this.o.applyState(mraidViewState);
        MraidWebViewController mraidWebViewController = this.r;
        if (mraidWebViewController != null) {
            mraidWebViewController.applyState(mraidViewState);
        }
    }

    public void show() {
        if (this.h.compareAndSet(false, true) && isLoaded()) {
            g();
        }
    }

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10603a;
        private final MraidPlacementType b;
        private final Listener c;
        private String d = IabSettings.DEF_BASE_URL;
        private List e;
        private String f;
        private String g;
        private Long h;
        private List i;

        public Builder(Context context, MraidPlacementType mraidPlacementType, Listener listener) {
            this.f10603a = context;
            this.b = mraidPlacementType;
            this.c = listener;
        }

        public MraidAdView build() {
            return new MraidAdView(this.f10603a, this.b, this.d, this.g, this.e, this.f, this.h, this.i, this.c);
        }

        public Builder setAllowedNativeFeatures(String[] allowedNativeFeatures) {
            this.e = allowedNativeFeatures != null ? Arrays.asList(allowedNativeFeatures) : null;
            return this;
        }

        public Builder setBaseUrl(String baseUrl) {
            this.d = baseUrl;
            return this;
        }

        public Builder setExpandTimeWindowMs(Long expandTimeWindowMs) {
            this.h = expandTimeWindowMs;
            return this;
        }

        public Builder setPageFinishedScript(String pageFinishedScript) {
            this.f = pageFinishedScript;
            return this;
        }

        public Builder setProductLink(String productLink) {
            this.g = productLink;
            return this;
        }

        public Builder setScriptConfigs(List<ScriptConfig> scriptConfigs) {
            this.i = scriptConfigs;
            return this;
        }

        public Builder setAllowedNativeFeatures(List<String> allowedNativeFeatures) {
            this.e = allowedNativeFeatures;
            return this;
        }
    }

    MraidAdView(Context context, MraidPlacementType mraidPlacementType, String str, final String str2, List list, String str3, Long l, final List list2, Listener listener, MraidWebViewController mraidWebViewController) {
        super(context);
        this.f10602n = new b();
        this.u = false;
        this.f10601a = mraidPlacementType;
        this.b = str;
        this.e = str2;
        this.c = str3;
        long jLongValue = l != null ? l.longValue() : 0L;
        this.d = jLongValue;
        this.q = list2;
        this.p = listener;
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new GestureDetector(context, new GestureDetectorListener());
        MraidNativeFeatureManager mraidNativeFeatureManager = new MraidNativeFeatureManager(context, (List<String>) list);
        this.l = mraidNativeFeatureManager;
        this.m = new MraidNativeFeatureSchemeValidator(mraidNativeFeatureManager);
        mraidWebViewController = mraidWebViewController == null ? new MraidWebViewController(context, new PrimaryControllerCallback(), jLongValue) : mraidWebViewController;
        this.o = mraidWebViewController;
        addView(mraidWebViewController.getMraidWebView(), new FrameLayout.LayoutParams(-1, -1, 17));
        this.t = new MraidAdRedirectHandler(new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getCurrentMraidWebViewController();
            }
        }, new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MraidAdView.a(list2);
            }
        }, new Runnable() { // from class: io.bidmachine.iab.mraid.MraidAdView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f(str2);
            }
        });
        this.s = MraidViewState.LOADING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(String str) {
        this.p.onOpenUrlIntention(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str) {
        if (str == null || !str.isEmpty()) {
            return;
        }
        c(str);
    }

    private void g() {
        if (this.g.compareAndSet(false, true)) {
            this.o.notifyReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.p.onMraidLoadedIntention(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        a(str, new Executable() { // from class: io.bidmachine.iab.mraid.MraidAdView$$ExternalSyntheticLambda0
            @Override // io.bidmachine.util.Executable
            public final void execute(Object obj) {
                this.f$0.e((String) obj);
            }
        });
    }

    private boolean d() {
        return this.h.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String e() {
        return "Callback - can't parse privacy sheet";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        PrivacySheetParams json = PrivacySheetParamsParser.parseJson(str);
        if (json == null) {
            MraidLog.e("MraidAdView", (Function0<String>) new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MraidAdView.e();
                }
            });
        } else {
            this.p.onOpenPrivacySheet(this, json);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        MraidWebViewController mraidWebViewController = this.r;
        if (mraidWebViewController == null) {
            return;
        }
        mraidWebViewController.applySupportedServices(this.l);
        this.r.applyPlacement(this.f10601a);
        this.r.applyViewable(this.u);
        this.r.applyState(this.s);
        this.r.injectJs(this.c);
        this.r.notifyReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        if (this.s == MraidViewState.LOADING && this.f.compareAndSet(false, true)) {
            this.o.applySupportedServices(this.l);
            this.o.applyPlacement(this.f10601a);
            this.o.applyViewable(this.u);
            this.o.injectJs(this.c);
            setViewState(MraidViewState.DEFAULT);
            i();
            g();
            this.p.onMraidAdViewPageLoaded(this, str, this.o.getMraidWebView(), this.o.isUseCustomClose());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String f() {
        return "Callback: onResize (invalidate state: " + this.s + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IabError iabError) {
        if (isLoaded()) {
            if (d()) {
                this.p.onMraidAdViewShowFailed(this, iabError);
                return;
            } else {
                this.p.onMraidAdViewExpired(this, iabError);
                return;
            }
        }
        this.p.onMraidAdViewLoadFailed(this, iabError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Executable executable) {
        this.j.set(true);
        this.t.complete();
        if (this.m.a(str)) {
            executable.execute(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MraidResizeProperties mraidResizeProperties) {
        MraidViewState mraidViewState = this.s;
        if (mraidViewState != MraidViewState.LOADING && mraidViewState != MraidViewState.HIDDEN && mraidViewState != MraidViewState.EXPANDED && !isInterstitial()) {
            if (this.p.onResizeIntention(this, this.o.getMraidWebView(), mraidResizeProperties, this.o.getMraidScreenMetrics())) {
                setViewState(MraidViewState.RESIZED);
                return;
            }
            return;
        }
        MraidLog.d("MraidAdView", new Function0() { // from class: io.bidmachine.iab.mraid.MraidAdView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        MraidWebViewController mraidWebViewController;
        if (isInterstitial()) {
            return;
        }
        MraidViewState mraidViewState = this.s;
        if (mraidViewState == MraidViewState.DEFAULT || mraidViewState == MraidViewState.RESIZED) {
            if (str != null && !this.p.ignoreExpandUrl(this)) {
                try {
                    String strDecode = URLDecoder.decode(str, "UTF-8");
                    if (!Utils.isHttpUrl(strDecode)) {
                        strDecode = this.b + strDecode;
                    }
                    mraidWebViewController = new MraidWebViewController(getContext(), new SecondaryControllerCallback(), this.d);
                    this.r = mraidWebViewController;
                    mraidWebViewController.load(strDecode);
                } catch (UnsupportedEncodingException unused) {
                    return;
                }
            } else {
                mraidWebViewController = this.o;
            }
            if (this.p.onExpandIntention(this, mraidWebViewController.getMraidWebView(), mraidWebViewController.getLastOrientationProperties(), mraidWebViewController.isUseCustomClose())) {
                setViewState(MraidViewState.EXPANDED);
                this.p.onExpanded(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.p.onCloseIntention(this);
    }
}
