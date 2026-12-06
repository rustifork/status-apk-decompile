package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import com.facebook.internal.NativeProtocol;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;
import expo.modules.devlauncher.launcher.manifest.DevLauncherOrientation;
import io.bidmachine.iab.vast.tags.VastAttributes;
import io.ktor.sse.ServerSentEventKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4890ub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ej f6748a;
    public final int b;
    public Y9 c;

    public C4890ub(int i, Ej mRenderView) {
        Intrinsics.checkNotNullParameter(mRenderView, "mRenderView");
        this.f6748a = mRenderView;
        this.b = i;
    }

    public static final void b(C4890ub c4890ub, String str, String str2) {
        Ub.a(c4890ub.f6748a.getLandingPageHandler(), "open", str, str2, (Yb) null, 24);
    }

    public static final void c(C4890ub c4890ub, String str, String str2) {
        Yb yb;
        try {
            Zb zb = c4890ub.f6748a.getLandingPageHandler().f;
            if (zb != null) {
                String strA = Pb.a(str2);
                Ub landingPageHandler = c4890ub.f6748a.getLandingPageHandler();
                int i = landingPageHandler.i + 1;
                landingPageHandler.i = i;
                yb = new Yb(zb, strA, i, SystemClock.elapsedRealtime());
            } else {
                yb = null;
            }
            if (yb != null) {
                yb.f = "IN_NATIVE";
            }
            c4890ub.f6748a.getLandingPageHandler().d("openEmbedded", str, str2, yb);
        } catch (Exception e) {
            c4890ub.f6748a.a(str, "Unexpected error", "openEmbedded");
            Kc.a((byte) 1, "InMobi", "Failed to open URL; SDK encountered unexpected error");
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y9).b(str3, "SDK encountered unexpected error in handling openEmbedded() request from creative; " + e.getMessage());
            }
        }
    }

    public static final void d(C4890ub c4890ub, String str, String str2) {
        Ub.a(c4890ub.f6748a.getLandingPageHandler(), "openWithoutTracker", str, str2, (Yb) null, 8);
    }

    public static final void e(C4890ub c4890ub, String str, String str2) {
        try {
            Ej ej = c4890ub.f6748a;
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            ej.b(str, str2.subSequence(i, length + 1).toString());
        } catch (Exception e) {
            c4890ub.f6748a.a(str, "Unexpected error", "playVideo");
            Kc.a((byte) 1, "InMobi", "Error playing video; SDK encountered an unexpected error");
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y9).b(str3, "SDK encountered unexpected error in handling playVideo() request from creative; " + e.getMessage());
            }
        }
    }

    public static final void f(C4890ub c4890ub, String str, String str2) {
        try {
            c4890ub.f6748a.getSiblingWebviewManager().b(c4890ub.f6748a.getRoute().b, str, str2);
        } catch (Exception e) {
            c4890ub.f6748a.b("sendMessage", Vj.a(str, 310));
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y9).b(str3, "SDK encountered unexpected error in handling sendMessage() request from creative; " + e.getMessage());
            }
        }
    }

    public final EnumC4423dp a(String str) {
        try {
            for (Object obj : EnumC4423dp.c) {
                if (Intrinsics.areEqual(((EnumC4423dp) obj).f6402a, str)) {
                    return (EnumC4423dp) obj;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        } catch (Exception unused) {
            Y9 y9 = this.c;
            if (y9 == null) {
                return null;
            }
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "No matching action found for - " + str);
            return null;
        }
    }

    @JavascriptInterface
    public final void asyncPing(String str, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "asyncPing called: " + url);
        }
        if (!URLUtil.isValidUrl(url)) {
            this.f6748a.a(str, "Invalid url", "asyncPing");
            return;
        }
        try {
            Deferred deferredA = ((C4493ga) If.c.getValue()).a(new Kf(url, null, null, null, null, false, 62));
            Function1 onCompleted = new Function1() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4890ub.a(this.f$0, (Of) obj);
                }
            };
            Intrinsics.checkNotNullParameter(deferredA, "<this>");
            Intrinsics.checkNotNullParameter(onCompleted, "onCompleted");
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4346b4(deferredA, onCompleted, null), 3, null);
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "asyncPing");
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "SDK encountered internal error in handling asyncPing() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void cancelSaveContent(String str, String mediaId) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "cancelSaveContent called. mediaId:" + mediaId);
        }
    }

    @JavascriptInterface
    public final void close(final String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "close called");
        }
        final Ej ejA = a();
        if (ejA == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).a(str3, "webview not present cannot be closed");
                return;
            }
            return;
        }
        if (ejA.Q0) {
            Y9 y93 = this.c;
            if (y93 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y93).b(str4, "close called on unloaded ad");
                return;
            }
            return;
        }
        Lazy lazy = P6.f6090a;
        Wc wc = (Wc) P6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C4890ub.a(ejA, this, str);
            }
        };
        wc.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        wc.f6248a.post(runnable);
    }

    @JavascriptInterface
    public final void closeAll(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "closeAll is called");
        }
        Ej ejA = a();
        if (ejA != null) {
            ejA.i();
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void closeCustomExpand(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "closeCustomExpand called.");
        }
        if (this.b != 1) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "closeCustomExpand called in incorrect Ad type: " + this.b);
                return;
            }
            return;
        }
        if (this.f6748a != null) {
            new Handler(this.f6748a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.a(this.f$0);
                }
            });
            return;
        }
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).b(str4, "Found a null instance of render view!");
        }
    }

    @JavascriptInterface
    public final void createVideoPlayer(String str, String str2) throws JSONException {
        Object objLaunch$default;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "createVideoPlayer is called with config - " + str2);
        }
        G8[] g8Arr = G8.f5889a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMsg", "Invalid config");
        jSONObject.put("command", "createVideoPlayer");
        jSONObject.put(NativeProtocol.WEB_DIALOG_PARAMS, "null");
        if (str2 != null) {
            Object obj = null;
            try {
                JSONObject jsonObject = new JSONObject(str2);
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                Intrinsics.checkNotNullParameter(HtmlVideoPlayerRequest.class, "type");
                HtmlVideoPlayerRequest htmlVideoPlayerRequest = (HtmlVideoPlayerRequest) HtmlVideoPlayerRequest.class.cast(AbstractC4635lb.a(jsonObject, HtmlVideoPlayerRequest.class, null, null));
                if (htmlVideoPlayerRequest == null || (objLaunch$default = BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.g, null, null, new C4722ob(this, htmlVideoPlayerRequest, null), 3, null)) == null) {
                    Ej ej = this.f6748a;
                    V8 v8 = V8.b;
                    ej.a("VideoCommandError", jSONObject);
                    obj = Unit.INSTANCE;
                } else {
                    obj = objLaunch$default;
                }
            } catch (JSONException e) {
                Ej ej2 = this.f6748a;
                V8 v82 = V8.b;
                ej2.a("VideoCommandError", jSONObject);
                Y9 y92 = this.c;
                if (y92 != null) {
                    String str4 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                    ((Z9) y92).a(str4, "Error while creating config Json.", e);
                    obj = Unit.INSTANCE;
                }
            }
            if (obj != null) {
                return;
            }
        }
        Ej ej3 = this.f6748a;
        V8 v83 = V8.b;
        ej3.a("VideoCommandError", jSONObject);
        Unit unit = Unit.INSTANCE;
    }

    @JavascriptInterface
    public final void customExpand(String str, String str2, int i, float f, boolean z, boolean z2) {
        Yb yb;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "customExpand called");
        }
        if (this.f6748a.Q0) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y92).b(str4, "customExpand called on unloaded ad");
                return;
            }
            return;
        }
        if (this.b != 1) {
            Y9 y93 = this.c;
            if (y93 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y93).b(str5, "customExpand called in incorrect Ad type: " + this.b);
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length) {
                boolean z4 = Intrinsics.compare((int) str2.charAt(!z3 ? i2 : length), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            if (str2.subSequence(i2, length + 1).toString().length() != 0) {
                if (i < 0 || i >= EnumC4829s6.values().length) {
                    this.f6748a.a(str, "Invalid inputType", "customExpand");
                    return;
                }
                if (f < 0.0f || f > 1.0f) {
                    this.f6748a.a(str, "Invalid screenPercentage", "customExpand");
                    return;
                }
                Zb zb = this.f6748a.getLandingPageHandler().f;
                if (zb != null) {
                    String strA = Pb.a(str2);
                    Ub landingPageHandler = this.f6748a.getLandingPageHandler();
                    int i3 = landingPageHandler.i + 1;
                    landingPageHandler.i = i3;
                    yb = new Yb(zb, strA, i3, SystemClock.elapsedRealtime());
                } else {
                    yb = null;
                }
                Yb yb2 = yb;
                if (yb2 != null) {
                    yb2.f = "IN_CUSTOM";
                }
                this.f6748a.getLandingPageHandler().a(Mb.d, yb2, (Integer) 8008);
                a(str, str2, i, f, z2, yb2);
                return;
            }
        }
        this.f6748a.a(str, "Invalid " + i, "customExpand");
    }

    @JavascriptInterface
    public final void customExpandInNative(final String str, final String url, final float f, final boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "customExpandInNative called");
        }
        Ej ej = this.f6748a;
        if (ej.Q0) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "customExpandInNative called on unloaded ad");
                return;
            }
            return;
        }
        if (this.b == 1) {
            if (f < 0.0f || f > 1.0f) {
                ej.a(str, "Invalid screenPercentage", "customExpandInNative");
                return;
            } else {
                AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890ub.a(this.f$0, str, url, f, z);
                    }
                });
                return;
            }
        }
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).b(str4, "customExpandInNative called in incorrect Ad type: " + this.b);
        }
    }

    @JavascriptInterface
    public final void destroyVideoPlayer(String str) {
        BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.g, null, null, new C4750pb(this, null), 3, null);
    }

    @JavascriptInterface
    public final void destroyWebView(String str, final String str2) throws JSONException {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "destroyWebView called");
        }
        Ej ejA = a();
        if (ejA != null && ejA.Q0) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y92).b(str4, "destroyWebView called on unloaded ad");
            }
            Ej ej = this.f6748a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy = Vj.f6232a;
            JSONObject jSONObjectA = Ek.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            ej.b("destroyWebView", jSONObjectA);
            return;
        }
        if (str2 != null && str2.length() != 0) {
            Lazy lazy2 = P6.f6090a;
            Wc wc = (Wc) P6.e.getValue();
            Runnable runnable = new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.a(this.f$0, str2);
                }
            };
            wc.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            wc.f6248a.post(runnable);
            return;
        }
        Ej ej2 = this.f6748a;
        if (str2 == null) {
            str2 = "";
        }
        Lazy lazy3 = Vj.f6232a;
        JSONObject jSONObjectA2 = Ek.a(str2, "targetViewId", "id", str2);
        jSONObjectA2.put("errorCode", 302);
        ej2.b("destroyWebView", jSONObjectA2);
    }

    @JavascriptInterface
    public final void disableBackButton(String str, final boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "disableBackButton called");
        }
        this.f6748a.getWebViewFactory().a(new Function1() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4890ub.a(z, (Ej) obj);
            }
        });
    }

    @JavascriptInterface
    public final void disableCloseRegion(final String str, final boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "disableCloseRegion called");
        }
        Lazy lazy = P6.f6090a;
        Wc wc = (Wc) P6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                C4890ub.a(this.f$0, z, str);
            }
        };
        wc.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        wc.f6248a.post(runnable);
    }

    @JavascriptInterface
    public final void enableNativeGestures(String str, boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "enableNativeGestures called with enabled: " + z);
        }
        this.f6748a.setEnableNativeGestures(z);
    }

    @JavascriptInterface
    public final void enableTouchBeginCallback(String str, boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "enableTouchBeginCallback called with enabled: " + z);
        }
        this.f6748a.setEnableTouchBeginCallback(z);
    }

    @JavascriptInterface
    public final void enableTouchEndCallback(String str, boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "enableTouchEndCallback called with enabled: " + z);
        }
        this.f6748a.setEnableTouchEndCallback(z);
    }

    @JavascriptInterface
    public final void executeVideoPlayerActions(String str, String action, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "executeVideoPlayerActions is called with action - " + action + ", " + str2);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoCommand", action);
        jSONObject.put("config", str2);
        G8[] g8Arr = G8.f5889a;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errorMsg", "Invalid action");
        jSONObject2.put("command", "executeVideoPlayerActions");
        jSONObject2.put(NativeProtocol.WEB_DIALOG_PARAMS, String.valueOf(jSONObject));
        try {
            EnumC4423dp enumC4423dpA = a(action);
            if (enumC4423dpA == null || BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.g, null, null, new C4778qb(this, enumC4423dpA, jSONObject, null), 3, null) == null) {
                Ej ej = this.f6748a;
                V8 v8 = V8.b;
                ej.a("VideoCommandError", jSONObject2);
                Unit unit = Unit.INSTANCE;
            }
        } catch (JSONException e) {
            Ej ej2 = this.f6748a;
            V8 v82 = V8.b;
            ej2.a("VideoCommandError", jSONObject2);
            Y9 y92 = this.c;
            if (y92 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y92).a(str4, "Error while creating action Json.", e);
            }
        }
    }

    @JavascriptInterface
    public final void fireAdFailed(String str) {
        fireAdFailed(str, "");
    }

    @JavascriptInterface
    public final void fireAdReady(String str) {
        try {
            Y9 y9 = this.c;
            if (y9 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y9).a(str2, "fireAdReady called.");
            }
            this.f6748a.r();
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "fireAdReady");
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "SDK encountered unexpected error in handling fireAdReady() signal from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void fireComplete(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "fireComplete is called");
        }
        Ej ej = this.f6748a;
        if (ej != null) {
            ej.j();
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of render view!");
        }
    }

    @JavascriptInterface
    public final void fireSkip(String str) {
        Y9 y9;
        Y9 y92 = this.c;
        if (y92 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y92).a(str2, "fireSkip is called");
        }
        if (this.f6748a == null && (y9 = this.c) != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).b(str3, "Found a null instance of render view!");
        }
        this.f6748a.R();
    }

    @JavascriptInterface
    public final String getAdContext(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getAdContext is called");
        }
        Ej ejA = a();
        if (ejA != null) {
            InterfaceC4988y0 adPodHandler = ejA.getAdPodHandler();
            if (adPodHandler != null) {
                return ((AbstractC4683n1) adPodHandler).v();
            }
            return null;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of ad render view!");
        }
        return null;
    }

    @JavascriptInterface
    public final void getBlob(String str, String str2) {
        InterfaceC4345b3 interfaceC4345b3;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "getBlob is called");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y92).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        Y9 y93 = ej.i;
        if (y93 != null) {
            String TAG = Ej.j1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((Z9) y93).a(TAG, "getBlob");
        }
        if (str == null || str2 == null || (interfaceC4345b3 = ej.l0) == null) {
            return;
        }
        ((AbstractC4683n1) interfaceC4345b3).a(str, str2, ej, ej.getImpressionId());
    }

    @JavascriptInterface
    public final String getCurrentPosition(String str) {
        Ej ej;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getCurrentPosition called");
        }
        Ej ej2 = this.f6748a;
        if (ej2 == null) {
            Y9 y92 = this.c;
            if (y92 == null) {
                return "";
            }
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of render view!");
            return "";
        }
        synchronized (ej2.getCurrentPositionMonitor()) {
            this.f6748a.H = true;
            new Handler(this.f6748a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.b(this.f$0);
                }
            });
            while (true) {
                ej = this.f6748a;
                if (ej.H) {
                    try {
                        ej.getCurrentPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return ej.getCurrentPosition();
    }

    @JavascriptInterface
    public final int getCurrentRenderingIndex(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getCurrentRenderingIndex is called");
        }
        Ej ejA = a();
        if (ejA != null) {
            return ejA.getCurrentRenderingPodAdIndex();
        }
        Y9 y92 = this.c;
        if (y92 == null) {
            return 0;
        }
        String str3 = AbstractC4918vb.f6770a;
        Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
        ((Z9) y92).b(str3, "Found a null instance of ad render view!");
        return 0;
    }

    @JavascriptInterface
    public final String getDefaultPosition(String str) {
        Ej ej;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getDefaultPosition called");
        }
        synchronized (this.f6748a.getDefaultPositionMonitor()) {
            this.f6748a.G = true;
            new Handler(this.f6748a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.c(this.f$0);
                }
            });
            while (true) {
                ej = this.f6748a;
                if (ej.G) {
                    try {
                        ej.getDefaultPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return ej.getDefaultPosition();
    }

    @JavascriptInterface
    public final int getDeviceVolume(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getDeviceVolume called");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "Found a null instance of render view!");
            }
            return -1;
        }
        try {
            C4947wd mediaProcessor = ej.getMediaProcessor();
            if (mediaProcessor != null) {
                return mediaProcessor.a();
            }
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "getDeviceVolume");
            Y9 y93 = this.c;
            if (y93 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y93).b(str4, "SDK encountered unexpected error in handling getDeviceVolume() request from creative; " + e.getMessage());
            }
        }
        return -1;
    }

    @JavascriptInterface
    public final int getMaxDeviceVolume(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getMaxDeviceVolume called");
        }
        try {
            Y5 y5 = Y5.f6284a;
            y5.getClass();
            return ((Number) Y5.f.getValue(y5, Y5.b[0])).intValue();
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "getMaxDeviceVolume");
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "SDK encountered unexpected error in handling getMaxDeviceVolume() request from creative; " + e.getMessage());
            }
            return 0;
        }
    }

    @JavascriptInterface
    public final String getMaxSize(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getMaxSize called");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Activity fullScreenActivity = this.f6748a.getFullScreenActivity();
            if (fullScreenActivity == null) {
                Context containerContext = this.f6748a.getContainerContext();
                if ((containerContext instanceof Activity ? (Activity) containerContext : null) == null) {
                    return getScreenSize(str);
                }
                Context containerContext2 = this.f6748a.getContainerContext();
                Intrinsics.checkNotNull(containerContext2, "null cannot be cast to non-null type android.app.Activity");
                fullScreenActivity = (Activity) containerContext2;
            }
            FrameLayout frameLayout = (FrameLayout) fullScreenActivity.findViewById(R.id.content);
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = AbstractC4487g4.b(frameLayout.getWidth() / AbstractC4601k6.b());
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = AbstractC4487g4.b(frameLayout.getHeight() / AbstractC4601k6.b());
            if (this.f6748a.getFullScreenActivity() != null && (intRef.element == 0 || intRef2.element == 0)) {
                Intrinsics.checkNotNull(frameLayout);
                ViewTreeObserverOnGlobalLayoutListenerC4693nb viewTreeObserverOnGlobalLayoutListenerC4693nb = new ViewTreeObserverOnGlobalLayoutListenerC4693nb(frameLayout, this.c);
                frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC4693nb);
                BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4806rb(viewTreeObserverOnGlobalLayoutListenerC4693nb, intRef, intRef2, null), 3, null);
            }
            try {
                jSONObject.put("width", intRef.element);
                jSONObject.put("height", intRef2.element);
            } catch (JSONException e) {
                Y9 y92 = this.c;
                if (y92 != null) {
                    String str3 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                    ((Z9) y92).a(str3, "Error while creating max size Json.", e);
                }
            }
            Y9 y93 = this.c;
            if (y93 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y93).a(str4, "getMaxSize called:" + jSONObject);
            }
        } catch (Exception e2) {
            this.f6748a.a(str, "Unexpected error", "getMaxSize");
            Y9 y94 = this.c;
            if (y94 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y94).b(str5, "SDK encountered unexpected error in handling getMaxSize() request from creative; " + e2.getMessage());
            }
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    public final String getOrientation(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getOrientation called");
        }
        byte bG = AbstractC4601k6.g();
        return bG == 1 ? "0" : bG == 3 ? "90" : bG == 2 ? "180" : bG == 4 ? "270" : "-1";
    }

    @JavascriptInterface
    public final String getOrientationProperties(String str) {
        Ej ejA = a();
        if (ejA == null) {
            ejA = this.f6748a;
        }
        String str2 = ejA.getOrientationProperties().d;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "getOrientationProperties called: " + str2);
        }
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @JavascriptInterface
    public final String getPlacementType(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getPlacementType called");
        }
        return 1 == this.b ? "interstitial" : "inline";
    }

    @JavascriptInterface
    public final String getPlatform(String str) {
        Y9 y9 = this.c;
        if (y9 == null) {
            return "android";
        }
        String str2 = AbstractC4918vb.f6770a;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        ((Z9) y9).a(str2, "getPlatform. Platform:android");
        return "android";
    }

    @JavascriptInterface
    public final String getPlatformVersion(String str) {
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getPlatformVersion. Version:" + strValueOf);
        }
        return strValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public final String getPlaybackState(String str) {
        Y9 y9;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.g, null, null, new C4834sb(this, objectRef, countDownLatch, null), 3, null);
        if (!countDownLatch.await(1L, TimeUnit.SECONDS) && (y9 = this.c) != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).b(str2, "getPlaybackState timed out waiting on main thread");
        }
        JSONObject jSONObject = (JSONObject) objectRef.element;
        if (jSONObject != null) {
            return jSONObject.toString();
        }
        return null;
    }

    @JavascriptInterface
    public final String getRenderableAdIndexes(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getRenderableAdIndexes is called");
        }
        Ej ejA = a();
        if (ejA == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "Found a null instance of ad render view!");
            }
            String string = new JSONArray().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        JSONArray renderableAdIndexes = ejA.getRenderableAdIndexes();
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "renderableAdIndexes called:" + renderableAdIndexes);
        }
        String string2 = renderableAdIndexes.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @JavascriptInterface
    public final String getSafeArea(String str) {
        JSONObject safeArea = this.f6748a.getSafeArea();
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getSafeArea called:" + safeArea);
        }
        if (safeArea != null) {
            return safeArea.toString();
        }
        return null;
    }

    @JavascriptInterface
    public final String getScreenSize(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", AbstractC4601k6.h().f6569a);
            jSONObject.put("height", AbstractC4601k6.h().b);
            Y9 y9 = this.c;
            if (y9 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                Z9 z9 = (Z9) y9;
                z9.c(str2, "Message:Width x Height : " + AbstractC4601k6.h().f6569a + VastAttributes.HORIZONTAL_POSITION + AbstractC4601k6.h().b);
            }
        } catch (JSONException unused) {
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "getScreenSize");
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "SDK encountered unexpected error while getting screen dimensions; " + e.getMessage());
            }
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "getScreenSize called:" + string);
        }
        return string;
    }

    @JavascriptInterface
    public final String getSdkVersion(String str) {
        Y9 y9 = this.c;
        if (y9 == null) {
            return "11.4.0";
        }
        String str2 = AbstractC4918vb.f6770a;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        ((Z9) y9).a(str2, "getSdkVersion called. Version:11.4.0");
        return "11.4.0";
    }

    @JavascriptInterface
    public final long getShowTimeStamp(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "getShowTimeStamp is called");
        }
        Ej ejA = a();
        if (ejA == null) {
            Y9 y92 = this.c;
            if (y92 == null) {
                return 0L;
            }
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of ad render view!");
            return 0L;
        }
        long showTimeStamp = ejA.getShowTimeStamp();
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "getShowTimeStamp is " + showTimeStamp);
        }
        return showTimeStamp;
    }

    @JavascriptInterface
    public final String getState(String str) {
        String viewState = this.f6748a.getViewState();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = viewState.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).c(str2, "getState called:" + lowerCase);
        }
        return lowerCase;
    }

    @JavascriptInterface
    public final String getVersion(String str) {
        Y9 y9 = this.c;
        if (y9 == null) {
            return "2.0";
        }
        String str2 = AbstractC4918vb.f6770a;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        ((Z9) y9).a(str2, "getVersion called. Version:2.0");
        return "2.0";
    }

    @JavascriptInterface
    public final void impressionFired(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "impressionFired is called");
        }
        this.f6748a.E();
    }

    @JavascriptInterface
    public final void incentCompleted(String str, String str2) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "incentCompleted called. IncentData:" + str2);
        }
        this.f6748a.w();
        Oj renderViewTelemetry = this.f6748a.getRenderViewTelemetry();
        if (renderViewTelemetry != null) {
            Map mapA = renderViewTelemetry.a();
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("RewardReceived", mapA, EnumC4704nm.f6602a);
        }
        if (str2 == null) {
            try {
                this.f6748a.getListener().a(new HashMap(), renderViewTelemetry);
                return;
            } catch (Exception e) {
                this.f6748a.a(str, "Unexpected error", "incentCompleted");
                if (renderViewTelemetry != null) {
                    renderViewTelemetry.a((short) 2427);
                }
                Y9 y92 = this.c;
                if (y92 != null) {
                    String str4 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                    ((Z9) y92).b(str4, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e.getMessage());
                    return;
                }
                return;
            }
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                    String str5 = next;
                    map.put(str5, jSONObject.get(str5));
                }
                try {
                    this.f6748a.getListener().a(map, renderViewTelemetry);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e2) {
                    this.f6748a.a(str, "Unexpected error", "incentCompleted");
                    if (renderViewTelemetry != null) {
                        renderViewTelemetry.a((short) 2427);
                    }
                    Y9 y93 = this.c;
                    if (y93 != null) {
                        String str6 = AbstractC4918vb.f6770a;
                        Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p(...)");
                        ((Z9) y93).b(str6, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e2.getMessage());
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            } catch (JSONException unused) {
                this.f6748a.getListener().a(new HashMap(), renderViewTelemetry);
                Unit unit3 = Unit.INSTANCE;
            }
        } catch (Exception e3) {
            this.f6748a.a(str, "Unexpected error", "incentCompleted");
            if (renderViewTelemetry != null) {
                renderViewTelemetry.a((short) 2427);
            }
            Y9 y94 = this.c;
            if (y94 != null) {
                String str7 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p(...)");
                ((Z9) y94).b(str7, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e3.getMessage());
                Unit unit4 = Unit.INSTANCE;
            }
        }
    }

    @JavascriptInterface
    public final boolean isBackButtonDisabled(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "isBackButtonDisabled called");
        }
        Ej ejA = a();
        if (ejA == null) {
            ejA = this.f6748a;
        }
        return ejA.M;
    }

    @JavascriptInterface
    public final String isDeviceMuted(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "isDeviceMuted called");
        }
        if (this.f6748a == null) {
            Y9 y92 = this.c;
            if (y92 == null) {
                return "false";
            }
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of render view!");
            return "false";
        }
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "JavaScript called: isDeviceMuted()");
        }
        boolean z = false;
        try {
            C4947wd mediaProcessor = this.f6748a.getMediaProcessor();
            Intrinsics.checkNotNull(mediaProcessor);
            Y9 y94 = mediaProcessor.b;
            if (y94 != null) {
                ((Z9) y94).c("MraidMediaProcessor", "isVolumeMuted");
            }
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                AudioManager audioManager = null;
                try {
                    Object systemService = context.getSystemService("audio");
                    if (!(systemService instanceof AudioManager)) {
                        systemService = null;
                    }
                    audioManager = (AudioManager) systemService;
                } catch (Throwable unused) {
                }
                if (audioManager != null) {
                    if (2 != audioManager.getRingerMode()) {
                        z = true;
                    }
                }
            }
        } catch (Exception e) {
            Y9 y95 = this.c;
            if (y95 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y95).b(str5, "SDK encountered unexpected error in checking if device is muted; " + e.getMessage());
            }
        }
        return String.valueOf(z);
    }

    @JavascriptInterface
    public final String isHeadphonePlugged(String str) {
        boolean zB;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "isHeadphonePlugged called");
        }
        if (this.f6748a == null) {
            Y9 y92 = this.c;
            if (y92 == null) {
                return "false";
            }
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of render view!");
            return "false";
        }
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "JavaScript called: isHeadphonePlugged()");
        }
        try {
            C4947wd mediaProcessor = this.f6748a.getMediaProcessor();
            Intrinsics.checkNotNull(mediaProcessor);
            mediaProcessor.getClass();
            zB = C4947wd.b();
        } catch (Exception e) {
            Y9 y94 = this.c;
            if (y94 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y94).b(str5, "SDK encountered unexpected error in checking if headphones are plugged-in; " + e.getMessage());
            }
            zB = false;
        }
        return String.valueOf(zB);
    }

    @JavascriptInterface
    public final boolean isViewable(String str) {
        Ej ej = this.f6748a;
        if (ej != null) {
            return ej.K == Vp.c;
        }
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).b(str2, "Found a null instance of render view!");
        }
        return false;
    }

    @JavascriptInterface
    public final void loadAd(String str, int i) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "loadAd is called with index - " + i);
        }
        Ej ejA = a();
        if (ejA != null) {
            ejA.b(i);
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void loadWebView(String str, final String str2, final String str3) throws JSONException {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y9).a(str4, "loadWebView called with html: " + str3);
        }
        Ej ejA = a();
        if (ejA != null && ejA.Q0) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y92).b(str5, "loadWebView called on unloaded ad");
            }
            Ej ej = this.f6748a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy = Vj.f6232a;
            JSONObject jSONObjectA = Ek.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            ej.b("loadWebView", jSONObjectA);
            return;
        }
        Ej ejA2 = a();
        if (ejA2 == null || ejA2.getPlacementType() != 1) {
            Y9 y93 = this.c;
            if (y93 != null) {
                String str6 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p(...)");
                ((Z9) y93).b(str6, "sibling creation not allowed for inline placement type");
            }
            Ej ej2 = this.f6748a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy2 = Vj.f6232a;
            JSONObject jSONObjectA2 = Ek.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", 312);
            ej2.b("loadWebView", jSONObjectA2);
            return;
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            Ej ej3 = this.f6748a;
            Lazy lazy3 = Vj.f6232a;
            JSONObject jSONObjectA3 = Ek.a("", "targetViewId", "id", "");
            jSONObjectA3.put("errorCode", 302);
            ej3.b("loadWebView", jSONObjectA3);
            return;
        }
        if (str3 == null || str3.length() == 0) {
            this.f6748a.b("loadWebView", Vj.a(str2, 301));
            return;
        }
        Lazy lazy4 = P6.f6090a;
        Wc wc = (Wc) P6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C4890ub.a(this.f$0, str2, str3);
            }
        };
        wc.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        wc.f6248a.post(runnable);
    }

    @JavascriptInterface
    public final void log(String str, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).c(str2, "Log called. Message:" + message);
        }
        Ej ej = this.f6748a;
        ej.getClass();
        C4615kj c4615kj = Ej.h1;
        c4615kj.getClass();
        if (!((Boolean) Ej.k1.getValue(c4615kj, C4615kj.f6534a[0])).booleanValue() || message == null) {
            return;
        }
        ej.getListener().a(message);
    }

    @JavascriptInterface
    public final void logTelemetryEvent(String str, String eventType, String str2) {
        if (eventType == null) {
            Y9 y9 = this.c;
            if (y9 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y9).b(str3, "eventType is null");
                return;
            }
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y92).a(str4, "logTelemetryEvent is called: " + eventType);
        }
        Ej ej = this.f6748a;
        ej.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Oj oj = ej.f0;
        if (oj != null) {
            oj.a(eventType, str2);
        }
    }

    @JavascriptInterface
    public final void onAudioStateChanged(String str, int i) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "onAudioStateChanged is called: " + i);
        }
        EnumC4712o2.b.getClass();
        EnumC4712o2 enumC4712o2 = (EnumC4712o2) EnumC4712o2.c.get(i);
        if (enumC4712o2 == null) {
            enumC4712o2 = EnumC4712o2.d;
        }
        if (enumC4712o2 != EnumC4712o2.d) {
            this.f6748a.getListener().a(enumC4712o2);
        }
    }

    @JavascriptInterface
    public final void onOrientationChange(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, ">>> onOrientationChange() >>> This API is deprecated!");
        }
    }

    @JavascriptInterface
    public final void onUserAudioMuteInteraction(String str, boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "onAudioMuteInteraction is called: " + z);
        }
        this.f6748a.getListener().a(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onUserInteraction(String str, String str2) {
        Y9 y9;
        Y9 y92 = this.c;
        if (y92 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).a(str3, "onUserInteraction called");
        }
        Ej ej = this.f6748a;
        if (ej != null && !ej.a()) {
            this.f6748a.a("onUserInteraction");
            return;
        }
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "onUserInteraction called. Params:" + str2);
        }
        if (str2 == null) {
            try {
                this.f6748a.a(new HashMap());
                return;
            } catch (Exception e) {
                this.f6748a.a(str, "Unexpected error", "onUserInteraction");
                Y9 y94 = this.c;
                if (y94 != null) {
                    String str5 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                    ((Z9) y94).b(str5, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e.getMessage());
                    return;
                }
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                String str6 = next;
                map.put(str6, jSONObject.get(str6));
            }
            try {
                try {
                    this.f6748a.a(map);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e2) {
                    this.f6748a.a(str, "Unexpected error", "onUserInteraction");
                    Y9 y95 = this.c;
                    if (y95 != null) {
                        String str7 = AbstractC4918vb.f6770a;
                        Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$p(...)");
                        ((Z9) y95).b(str7, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e2.getMessage());
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    return;
                    this.f6748a.a(str, "Unexpected error", "onUserInteraction");
                    y9 = this.c;
                    if (y9 == null) {
                        String str8 = AbstractC4918vb.f6770a;
                        Intrinsics.checkNotNullExpressionValue(str8, "access$getTAG$p(...)");
                        ((Z9) y9).b(str8, "SDK encountered unexpected error in handling onUserInteraction() signal from creative; " + e.getMessage());
                        Unit unit3 = Unit.INSTANCE;
                    }
                }
            } catch (Exception e3) {
                this.f6748a.a(str, "Unexpected error", "onUserInteraction");
                y9 = this.c;
                if (y9 == null) {
                }
            }
        } catch (JSONException unused) {
            this.f6748a.a(new HashMap());
            Unit unit4 = Unit.INSTANCE;
        }
    }

    @JavascriptInterface
    public final void open(final String str, final String str2) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "open called");
        }
        if (!this.f6748a.a()) {
            this.f6748a.a("open");
            return;
        }
        Ej ej = this.f6748a;
        if (!ej.Q0) {
            ej.t();
            AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.b(this.f$0, str, str2);
                }
            });
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y92).b(str4, "open called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void openEmbedded(final String str, final String str2) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "openEmbedded called");
        }
        if (!this.f6748a.a()) {
            this.f6748a.a("openEmbedded");
            return;
        }
        Ej ej = this.f6748a;
        if (!ej.Q0) {
            ej.t();
            AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.c(this.f$0, str, str2);
                }
            });
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y92).b(str4, "openEmbedded called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void openExternal(String str, String url, String str2) {
        Yb yb;
        Intrinsics.checkNotNullParameter(url, "url");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "open External");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y92).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (ej.Q0) {
            Y9 y93 = this.c;
            if (y93 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y93).b(str5, "open called on unloaded ad");
                return;
            }
            return;
        }
        if (!ej.a()) {
            this.f6748a.a("openExternal");
            return;
        }
        this.f6748a.t();
        Y9 y94 = this.c;
        if (y94 != null) {
            String str6 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p(...)");
            ((Z9) y94).a(str6, "openExternal called with url: " + url + " , schema: " + Pb.a(url) + ", fallback - " + str2);
        }
        Zb zb = this.f6748a.getLandingPageHandler().f;
        if (zb != null) {
            String strA = Pb.a(url);
            Ub landingPageHandler = this.f6748a.getLandingPageHandler();
            int i = landingPageHandler.i + 1;
            landingPageHandler.i = i;
            yb = new Yb(zb, strA, i, SystemClock.elapsedRealtime());
        } else {
            yb = null;
        }
        if (yb != null) {
            yb.f = "EX_NATIVE";
        }
        this.f6748a.getLandingPageHandler().a(Mb.d, yb, (Integer) null);
        Ub landingPageHandler2 = this.f6748a.getLandingPageHandler();
        landingPageHandler2.getClass();
        Intrinsics.checkNotNullParameter("openExternal", "api");
        if (url != null) {
            landingPageHandler2.f(str, url, str2, yb);
            return;
        }
        if (str2 != null) {
            landingPageHandler2.f(str, str2, null, yb);
            return;
        }
        landingPageHandler2.a(Mb.e, yb, (Integer) 2);
        Lb lb = landingPageHandler2.d;
        if (lb != null) {
            lb.a(str, "Empty url and fallback url", "openExternal");
        }
        Y9 y95 = landingPageHandler2.g;
        if (y95 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y95).b("Ub", "Empty deeplink and fallback urls");
        }
    }

    @JavascriptInterface
    public final void openInlineInstaller(final String str, final String str2, boolean z, final String str3) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y9).a(str4, "openInlineInstaller called");
        }
        Ej ej = this.f6748a;
        if (ej.Q0) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y92).b(str5, "openInlineInstaller called on unloaded ad");
                return;
            }
            return;
        }
        if (!z && !ej.a()) {
            this.f6748a.a("openInlineInstaller");
        } else {
            this.f6748a.t();
            AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.a(this.f$0, str, str3, str2);
                }
            });
        }
    }

    @JavascriptInterface
    public final void openWithoutTracker(final String str, final String str2) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "openWithoutTracker called");
        }
        if (!this.f6748a.a()) {
            this.f6748a.a("openWithoutTracker");
            return;
        }
        if (!this.f6748a.Q0) {
            AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.d(this.f$0, str, str2);
                }
            });
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y92).b(str4, "openWithoutTracker called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void ping(String str, String url, boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "ping called");
        }
        if (this.f6748a == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (url != null) {
            int length = url.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = Intrinsics.compare((int) url.charAt(!z2 ? i : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            if (url.subSequence(i, length + 1).toString().length() != 0 && URLUtil.isValidUrl(url)) {
                Y9 y93 = this.c;
                if (y93 != null) {
                    String str4 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                    ((Z9) y93).a(str4, "JavaScript called ping() URL: >>> " + url + " <<<");
                }
                try {
                    X3 x3 = X3.f6258a;
                    Y9 y94 = this.c;
                    Intrinsics.checkNotNullParameter(url, "url");
                    X3.a(url, z, y94);
                    return;
                } catch (Exception e) {
                    this.f6748a.a(str, "Unexpected error", "ping");
                    Kc.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    Y9 y95 = this.c;
                    if (y95 != null) {
                        String str5 = AbstractC4918vb.f6770a;
                        Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                        ((Z9) y95).b(str5, "SDK encountered unexpected error in handling ping() request from creative; " + e.getMessage());
                        return;
                    }
                    return;
                }
            }
        }
        this.f6748a.a(str, "Invalid URL:" + url, "ping");
    }

    @JavascriptInterface
    public final void pingInWebView(String str, String url, boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "openInWebView called");
        }
        if (url != null) {
            int length = url.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = Intrinsics.compare((int) url.charAt(!z2 ? i : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            if (url.subSequence(i, length + 1).toString().length() != 0 && URLUtil.isValidUrl(url)) {
                Y9 y92 = this.c;
                if (y92 != null) {
                    String str3 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                    ((Z9) y92).a(str3, "JavaScript called pingInWebView() URL: >>> " + url + " <<<");
                }
                try {
                    X3 x3 = X3.f6258a;
                    Y9 y93 = this.c;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Vh.a(Sh.b, new Q3(url, z, y93, null));
                    return;
                } catch (Exception e) {
                    this.f6748a.a(str, "Unexpected error", "pingInWebView");
                    Kc.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    Y9 y94 = this.c;
                    if (y94 != null) {
                        String str4 = AbstractC4918vb.f6770a;
                        Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                        ((Z9) y94).b(str4, "SDK encountered unexpected error in handling pingInWebView() request from creative; " + e.getMessage());
                        return;
                    }
                    return;
                }
            }
        }
        this.f6748a.a(str, "Invalid URL:" + url, "pingInWebView");
    }

    @JavascriptInterface
    public final void pingV2(String str, String pingJson) {
        Intrinsics.checkNotNullParameter(pingJson, "pingJson");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "pingV2 called with JSON: >>> " + pingJson + " <<<");
        }
        try {
            this.f6748a.g(pingJson);
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "ping");
            this.f6748a.a(e);
            Kc.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "SDK encountered unexpected error in handling ping() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void playVideo(final String str, final String str2) {
        if (this.f6748a == null) {
            Y9 y9 = this.c;
            if (y9 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y9).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && StringsKt.startsWith$default(str2, "http", false, 2, (Object) null) && (StringsKt.endsWith$default(str2, "mp4", false, 2, (Object) null) || StringsKt.endsWith$default(str2, "avi", false, 2, (Object) null) || StringsKt.endsWith$default(str2, "m4v", false, 2, (Object) null))) {
                Y9 y92 = this.c;
                if (y92 != null) {
                    String str4 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                    ((Z9) y92).a(str4, "JavaScript called: playVideo (" + str2 + ")");
                }
                new Handler(this.f6748a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890ub.e(this.f$0, str, str2);
                    }
                });
                return;
            }
        }
        this.f6748a.a(str, "Null or empty or invalid media playback URL supplied", "playVideo");
    }

    @JavascriptInterface
    public final void registerBackButtonPressedEventListener(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "registerBackButtonPressedEventListener called");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            ej.l(str);
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "registerBackButtonPressedEventListener");
            Y9 y93 = this.c;
            if (y93 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y93).b(str4, "SDK encountered unexpected error in handling registerBackButtonPressedEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceMuteEventListener(String jsCallbackNamespace) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((Z9) y9).a(str, "registerDeviceMuteEventListener called");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y92).b(str2, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (jsCallbackNamespace != null) {
            try {
                C4947wd mediaProcessor = ej.getMediaProcessor();
                if (mediaProcessor != null) {
                    Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
                    if (mediaProcessor.d == null) {
                        C4327ad c4327ad = new C4327ad(new C4836sd(mediaProcessor, jsCallbackNamespace));
                        mediaProcessor.d = c4327ad;
                        c4327ad.b();
                    }
                }
            } catch (Exception e) {
                this.f6748a.a(jsCallbackNamespace, "Unexpected error", "registerDeviceMuteEventListener");
                Y9 y93 = this.c;
                if (y93 != null) {
                    String str3 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                    ((Z9) y93).b(str3, "SDK encountered unexpected error in handling registerDeviceMuteEventListener() request from creative; " + e.getMessage());
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceVolumeChangeEventListener(String jsCallbackNamespace) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((Z9) y9).a(str, "registerDeviceVolumeChangeEventListener called");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y92).b(str2, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (jsCallbackNamespace != null) {
            try {
                C4947wd mediaProcessor = ej.getMediaProcessor();
                if (mediaProcessor != null) {
                    Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
                    Context context = AbstractC4674mk.f6581a;
                    if (context != null && mediaProcessor.e == null) {
                        C4327ad c4327ad = new C4327ad(new C4893ud(mediaProcessor, jsCallbackNamespace, context, new Handler(Looper.getMainLooper())));
                        mediaProcessor.e = c4327ad;
                        c4327ad.b();
                    }
                }
            } catch (Exception e) {
                this.f6748a.a(jsCallbackNamespace, "Unexpected error", "registerDeviceVolumeChangeEventListener");
                Y9 y93 = this.c;
                if (y93 != null) {
                    String str3 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                    ((Z9) y93).b(str3, "SDK encountered unexpected error in handling registerDeviceVolumeChangeEventListener() request from creative; " + e.getMessage());
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerHeadphonePluggedEventListener(String jsCallbackNamespace) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((Z9) y9).a(str, "registerHeadphonePluggedEventListener called");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y92).b(str2, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (jsCallbackNamespace != null) {
            try {
                C4947wd mediaProcessor = ej.getMediaProcessor();
                if (mediaProcessor != null) {
                    Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
                    if (mediaProcessor.f == null) {
                        C4327ad c4327ad = new C4327ad(new C4808rd(mediaProcessor, jsCallbackNamespace));
                        mediaProcessor.f = c4327ad;
                        c4327ad.b();
                    }
                }
            } catch (Exception e) {
                this.f6748a.a(jsCallbackNamespace, "Unexpected error", "registerHeadphonePluggedEventListener");
                Y9 y93 = this.c;
                if (y93 != null) {
                    String str3 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                    ((Z9) y93).b(str3, "SDK encountered unexpected error in handling registerHeadphonePluggedEventListener() request from creative; " + e.getMessage());
                }
            }
        }
    }

    @JavascriptInterface
    public final void saveBlob(String str, String str2) {
        InterfaceC4345b3 interfaceC4345b3;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "saveBlob is called");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y92).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        Y9 y93 = ej.i;
        if (y93 != null) {
            String TAG = Ej.j1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((Z9) y93).a(TAG, "saveBlob");
        }
        if (str2 == null || (interfaceC4345b3 = ej.l0) == null) {
            return;
        }
        ((AbstractC4683n1) interfaceC4345b3).a(str2, ej.getImpressionId());
    }

    @JavascriptInterface
    public final void sendMessage(String str, final String str2, final String str3) throws JSONException {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y9).a(str4, "sendMessage called with message: " + str3);
        }
        Ej ejA = a();
        if (ejA != null && ejA.Q0) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y92).b(str5, "sendMessage called on unloaded ad");
            }
            Ej ej = this.f6748a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy = Vj.f6232a;
            JSONObject jSONObjectA = Ek.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            ej.b("sendMessage", jSONObjectA);
            return;
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            Ej ej2 = this.f6748a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy2 = Vj.f6232a;
            JSONObject jSONObjectA2 = Ek.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", 302);
            ej2.b("sendMessage", jSONObjectA2);
            return;
        }
        if (str3 == null || StringsKt.isBlank(str3)) {
            this.f6748a.b("sendMessage", Vj.a(str2, 301));
            return;
        }
        Lazy lazy3 = P6.f6090a;
        Wc wc = (Wc) P6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                C4890ub.f(this.f$0, str2, str3);
            }
        };
        wc.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        wc.f6248a.post(runnable);
    }

    @JavascriptInterface
    public final void setAdContext(String str, String podAdContext) {
        Intrinsics.checkNotNullParameter(podAdContext, "podAdContext");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "setAdContext is called " + podAdContext);
        }
        Ej ejA = a();
        if (ejA != null) {
            InterfaceC4988y0 adPodHandler = ejA.getAdPodHandler();
            if (adPodHandler != null) {
                ((AbstractC4683n1) adPodHandler).c(podAdContext);
                return;
            }
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void setOrientationProperties(String str, final String orientationPropertiesString) {
        Intrinsics.checkNotNullParameter(orientationPropertiesString, "orientationPropertiesString");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "setOrientationProperties called: " + orientationPropertiesString);
        }
        Lazy lazy = P6.f6090a;
        Wc wc = (Wc) P6.e.getValue();
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                C4890ub.b(this.f$0, orientationPropertiesString);
            }
        };
        wc.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        wc.f6248a.post(runnable);
    }

    @JavascriptInterface
    public final void showAd(String str, int i) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "showAd is called with index " + i);
        }
        Ej ejA = a();
        if (ejA != null) {
            ejA.c(i);
            return;
        }
        Y9 y92 = this.c;
        if (y92 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).b(str3, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void showAlert(String str, String alert) {
        Intrinsics.checkNotNullParameter(alert, "alert");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "showAlert: " + alert);
        }
    }

    @JavascriptInterface
    public final void showWebView(String str, final String str2) throws JSONException {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "showEndCard called");
        }
        Ej ejA = a();
        if (ejA != null && ejA.Q0) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y92).b(str4, "showWebView called on unloaded ad");
            }
            Ej ej = this.f6748a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy = Vj.f6232a;
            JSONObject jSONObjectA = Ek.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            ej.b("showWebView", jSONObjectA);
            return;
        }
        if (str2 != null && str2.length() != 0) {
            Lazy lazy2 = P6.f6090a;
            Wc wc = (Wc) P6.e.getValue();
            Runnable runnable = new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    C4890ub.c(this.f$0, str2);
                }
            };
            wc.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            wc.f6248a.post(runnable);
            return;
        }
        Ej ej2 = this.f6748a;
        if (str2 == null) {
            str2 = "";
        }
        Lazy lazy3 = Vj.f6232a;
        JSONObject jSONObjectA2 = Ek.a(str2, "targetViewId", "id", str2);
        jSONObjectA2.put("errorCode", 302);
        ej2.b("showWebView", jSONObjectA2);
    }

    @JavascriptInterface
    public final void storePicture(String str, String str2) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "storePicture is deprecated and no-op. ");
        }
    }

    @JavascriptInterface
    public final void submitAdReport(String str, String adQualityUrl, String enableUserAdReportScreenshot, String templateInfo) {
        Intrinsics.checkNotNullParameter(adQualityUrl, "adQualityUrl");
        Intrinsics.checkNotNullParameter(enableUserAdReportScreenshot, "enableUserAdReportScreenshot");
        Intrinsics.checkNotNullParameter(templateInfo, "templateInfo");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "submitAdReport called");
        }
        this.f6748a.a(adQualityUrl, templateInfo, Intrinsics.areEqual(enableUserAdReportScreenshot, "1"));
    }

    @JavascriptInterface
    public final String supports(String str, String feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "Checking support for: " + feature);
        }
        String strValueOf = String.valueOf(this.f6748a.n(feature));
        Y9 y92 = this.c;
        if (y92 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y92).c(str3, "Message:" + feature + " support: " + strValueOf);
        }
        return strValueOf;
    }

    @JavascriptInterface
    public final long timeSinceShow(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "timeSinceShow is called");
        }
        Ej ejA = a();
        if (ejA != null) {
            return ejA.X();
        }
        Y9 y92 = this.c;
        if (y92 == null) {
            return 0L;
        }
        String str3 = AbstractC4918vb.f6770a;
        Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
        ((Z9) y92).b(str3, "Found a null instance of ad render view!");
        return 0L;
    }

    @JavascriptInterface
    public final void unload(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "unload called");
        }
        Ej ejA = a();
        if (ejA == null) {
            ejA = this.f6748a;
        }
        try {
            ejA.G();
        } catch (Exception e) {
            ejA.a(str, "Unexpected error", "unload");
            Kc.a((byte) 1, "InMobi", "Failed to unload ad; SDK encountered an unexpected error");
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "SDK encountered an expected error in handling the unload() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void unregisterBackButtonPressedEventListener(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "unregisterBackButtonPressedEventListener called");
        }
        Ej ej = this.f6748a;
        if (ej == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            ej.Z();
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "unregisterBackButtonPressedEventListener");
            Y9 y93 = this.c;
            if (y93 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y93).b(str4, "SDK encountered unexpected error in handling unregisterBackButtonPressedEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceMuteEventListener(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "unregisterDeviceMuteEventListener called");
        }
        if (this.f6748a == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "Unregister device mute event listener ...");
        }
        try {
            C4947wd mediaProcessor = this.f6748a.getMediaProcessor();
            if (mediaProcessor != null) {
                C4327ad c4327ad = mediaProcessor.d;
                if (c4327ad != null) {
                    c4327ad.a();
                }
                mediaProcessor.d = null;
            }
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "unRegisterDeviceMuteEventListener");
            Y9 y94 = this.c;
            if (y94 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y94).b(str5, "SDK encountered unexpected error in handling unregisterDeviceMuteEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceVolumeChangeEventListener(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "unregisterDeviceVolumeChangeEventListener called");
        }
        if (this.f6748a == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "Unregister device volume change listener ...");
        }
        try {
            C4947wd mediaProcessor = this.f6748a.getMediaProcessor();
            if (mediaProcessor != null) {
                C4327ad c4327ad = mediaProcessor.e;
                if (c4327ad != null) {
                    c4327ad.a();
                }
                mediaProcessor.e = null;
            }
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "unregisterDeviceVolumeChangeEventListener");
            Y9 y94 = this.c;
            if (y94 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y94).b(str5, "SDK encountered unexpected error in handling unregisterDeviceVolumeChangeEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void unregisterHeadphonePluggedEventListener(String str) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "unregisterHeadphonePluggedEventListener called");
        }
        if (this.f6748a == null) {
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        Y9 y93 = this.c;
        if (y93 != null) {
            String str4 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((Z9) y93).a(str4, "Unregister headphone plugged event listener ...");
        }
        try {
            C4947wd mediaProcessor = this.f6748a.getMediaProcessor();
            if (mediaProcessor != null) {
                C4327ad c4327ad = mediaProcessor.f;
                if (c4327ad != null) {
                    c4327ad.a();
                }
                mediaProcessor.f = null;
            }
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "unregisterHeadphonePluggedEventListener");
            Y9 y94 = this.c;
            if (y94 != null) {
                String str5 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((Z9) y94).b(str5, "SDK encountered unexpected error in handling unregisterHeadphonePluggedEventListener() request from creative; " + e.getMessage());
            }
        }
    }

    @JavascriptInterface
    public final void updateVideoPosition(String str, String str2) throws JSONException {
        Object objLaunch$default;
        Y9 y9 = this.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "updateVideoPosition is called with position - " + str2);
        }
        G8[] g8Arr = G8.f5889a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMsg", "Invalid position");
        jSONObject.put("command", "updateVideoPlayerPosition");
        jSONObject.put(NativeProtocol.WEB_DIALOG_PARAMS, "null");
        if (str2 != null) {
            Object obj = null;
            try {
                JSONObject jsonObject = new JSONObject(str2);
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                Intrinsics.checkNotNullParameter(VideoViewPosition.class, "type");
                VideoViewPosition videoViewPosition = (VideoViewPosition) VideoViewPosition.class.cast(AbstractC4635lb.a(jsonObject, VideoViewPosition.class, null, null));
                if (videoViewPosition == null || (objLaunch$default = BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.g, null, null, new C4862tb(this, videoViewPosition, str2, null), 3, null)) == null) {
                    Ej ej = this.f6748a;
                    V8 v8 = V8.b;
                    ej.a("VideoCommandError", jSONObject);
                    obj = Unit.INSTANCE;
                } else {
                    obj = objLaunch$default;
                }
            } catch (JSONException e) {
                Ej ej2 = this.f6748a;
                V8 v82 = V8.b;
                ej2.a("VideoCommandError", jSONObject);
                Y9 y92 = this.c;
                if (y92 != null) {
                    String str4 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                    ((Z9) y92).a(str4, "Error while creating position Json.", e);
                    obj = Unit.INSTANCE;
                }
            }
            if (obj != null) {
                return;
            }
        }
        Ej ej3 = this.f6748a;
        V8 v83 = V8.b;
        ej3.a("VideoCommandError", jSONObject);
        Unit unit = Unit.INSTANCE;
    }

    @JavascriptInterface
    public final void useCustomClose(final String str, final boolean z) {
        Y9 y9 = this.c;
        if (y9 != null) {
            String str2 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((Z9) y9).a(str2, "useCustomClose called:" + z);
        }
        new Handler(this.f6748a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                C4890ub.b(this.f$0, z, str);
            }
        });
    }

    @JavascriptInterface
    public final void zoom(String jsCallbackNamespace, final int i) {
        Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
        Y9 y9 = this.c;
        if (y9 != null) {
            String str = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((Z9) y9).a(str, "zoom is called " + jsCallbackNamespace + ServerSentEventKt.SPACE + i);
        }
        AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                C4890ub.a(this.f$0, i);
            }
        });
    }

    public static String b(String str) {
        return "TEMPLATE_" + str;
    }

    @JavascriptInterface
    public final void fireAdFailed(String str, String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        try {
            Y9 y9 = this.c;
            if (y9 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y9).a(str2, "fireAdFailed called with ec " + errorCode + ".");
            }
            if (StringsKt.isBlank(errorCode)) {
                errorCode = "3100";
            }
            this.f6748a.d(b(errorCode));
        } catch (Exception e) {
            this.f6748a.a(str, "Unexpected error", "fireAdFailed");
            Y9 y92 = this.c;
            if (y92 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y92).b(str3, "SDK encountered unexpected error in handling fireAdFailed() signal from creative; " + e.getMessage());
            }
        }
    }

    public static final void b(C4890ub c4890ub) {
        try {
            c4890ub.f6748a.J();
        } catch (Exception e) {
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((Z9) y9).b(str, "SDK encountered unexpected error in getting/setting current position; " + e.getMessage());
            }
        }
    }

    public static final void b(final C4890ub c4890ub, String json) {
        Jg op = c4890ub.f6748a.getOrientationProperties();
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(op, "op");
        final Jg jg = new Jg();
        jg.d = json;
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("forceOrientation", op.b);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Intrinsics.checkNotNullParameter(strOptString, "<set-?>");
            jg.b = strOptString;
            jg.f5965a = jSONObject.optBoolean("allowOrientationChange", op.f5965a);
            String strOptString2 = jSONObject.optString("direction", op.c);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            Intrinsics.checkNotNullParameter(strOptString2, "<set-?>");
            jg.c = strOptString2;
            if (!Intrinsics.areEqual(jg.b, DevLauncherOrientation.PORTRAIT) && !Intrinsics.areEqual(jg.b, DevLauncherOrientation.LANDSCAPE)) {
                Intrinsics.checkNotNullParameter("none", "<set-?>");
                jg.b = "none";
            }
            if (!Intrinsics.areEqual(jg.c, "left") && !Intrinsics.areEqual(jg.c, "right")) {
                Intrinsics.checkNotNullParameter("right", "<set-?>");
                jg.c = "right";
            }
        } catch (JSONException unused) {
            jg = null;
        }
        if (jg != null) {
            c4890ub.f6748a.getWebViewFactory().a(new Function1() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4890ub.a(this.f$0, jg, (Ej) obj);
                }
            });
        }
    }

    public static final void c(C4890ub c4890ub) {
        try {
            c4890ub.f6748a.K();
        } catch (Exception e) {
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((Z9) y9).b(str, "SDK encountered unexpected error in getting/setting default position; " + e.getMessage());
            }
        }
    }

    public static final void c(C4890ub c4890ub, String str) {
        try {
            c4890ub.f6748a.getSiblingWebviewManager().b(c4890ub.f6748a.getRoute().b, str);
        } catch (Exception e) {
            c4890ub.f6748a.b("showWebView", Vj.a(str, 309));
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y9).b(str2, "SDK encountered unexpected error in handling showEndCard() request from creative; " + e.getMessage());
            }
        }
    }

    public final Ej a() {
        if (!Intrinsics.areEqual(this.f6748a.getRoute().b, "default")) {
            yq webViewFactory = this.f6748a.getWebViewFactory();
            webViewFactory.getClass();
            Intrinsics.checkNotNullParameter("default", "id");
            return (Ej) webViewFactory.b.get("default");
        }
        return this.f6748a;
    }

    public static final void b(C4890ub c4890ub, boolean z, String str) {
        try {
            c4890ub.f6748a.f(z);
        } catch (Exception e) {
            c4890ub.f6748a.a(str, "Unexpected error", "useCustomClose");
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y9).b(str2, "SDK encountered internal error in handling useCustomClose() request from creative; " + e.getMessage());
            }
        }
    }

    public static final void a(C4890ub c4890ub, String str, String str2, String str3) {
        Yb yb;
        Zb zb = c4890ub.f6748a.getLandingPageHandler().f;
        if (zb != null) {
            String strA = Pb.a(str2);
            Ub landingPageHandler = c4890ub.f6748a.getLandingPageHandler();
            int i = landingPageHandler.i + 1;
            landingPageHandler.i = i;
            yb = new Yb(zb, strA, i, SystemClock.elapsedRealtime());
        } else {
            yb = null;
        }
        c4890ub.f6748a.getLandingPageHandler().a(Mb.d, yb, (Integer) null);
        c4890ub.f6748a.getLandingPageHandler().a("openInlineInstaller", str, str2, str3, yb);
    }

    public static final void a(C4890ub c4890ub, String str, String str2, float f, boolean z) {
        Yb yb;
        Zb zb = c4890ub.f6748a.getLandingPageHandler().f;
        if (zb != null) {
            String strA = Pb.a(str2);
            Ub landingPageHandler = c4890ub.f6748a.getLandingPageHandler();
            int i = landingPageHandler.i + 1;
            landingPageHandler.i = i;
            yb = new Yb(zb, strA, i, SystemClock.elapsedRealtime());
        } else {
            yb = null;
        }
        Yb yb2 = yb;
        if (yb2 != null) {
            yb2.f = "IN_NATIVE";
        }
        c4890ub.f6748a.getLandingPageHandler().a(Mb.d, yb2, (Integer) 8010);
        int iA = c4890ub.f6748a.getLandingPageHandler().a("customExpandInNative", str, str2, yb2, new C4685n3(f, z));
        Y9 y9 = c4890ub.c;
        if (y9 != null) {
            String str3 = AbstractC4918vb.f6770a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((Z9) y9).a(str3, "customExpandInNativeRequest: " + iA);
        }
        if (iA == 3) {
            EnumC4829s6 enumC4829s6 = EnumC4829s6.f6701a;
            c4890ub.a(str, str2, 0, f, !z, yb2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(final String str, String str2, final int i, final float f, final boolean z, final Yb yb) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str2;
        if (yb != null) {
            yb.f = "IN_CUSTOM";
        }
        new Handler(this.f6748a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.ub$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                C4890ub.a(this.f$0, yb, objectRef, i, str, f, z);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(C4890ub c4890ub, Yb yb, Ref.ObjectRef objectRef, int i, String str, float f, boolean z) {
        String str2;
        try {
            if (c4890ub.f6748a.getEmbeddedBrowserJsCallbacks() == null) {
                Y9 y9 = c4890ub.c;
                if (y9 != null) {
                    String str3 = AbstractC4918vb.f6770a;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                    ((Z9) y9).b(str3, "Found a null instance of EmbeddedBrowserJSCallback instance to customExpand");
                }
                c4890ub.f6748a.getLandingPageHandler().a(Mb.e, yb, (Integer) 8002);
                return;
            }
            Y9 y92 = c4890ub.c;
            if (y92 != null) {
                String str4 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((Z9) y92).a(str4, "Custom expand called. Url: " + objectRef.element);
            }
            EnumC4829s6 enumC4829s6 = EnumC4829s6.values()[i];
            try {
                if (enumC4829s6 == EnumC4829s6.f6701a) {
                    try {
                        int iA = c4890ub.f6748a.getLandingPageHandler().a("customExpand", str, (String) objectRef.element, yb, (C4685n3) null);
                        Y9 y93 = c4890ub.c;
                        if (y93 != null) {
                            String str5 = AbstractC4918vb.f6770a;
                            Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                            ((Z9) y93).a(str5, "processCustomExpandRequest: " + iA);
                        }
                        if (iA == 3) {
                            InterfaceC4857t6 embeddedBrowserJsCallbacks = c4890ub.f6748a.getEmbeddedBrowserJsCallbacks();
                            if (embeddedBrowserJsCallbacks != null) {
                                ((C4860t9) embeddedBrowserJsCallbacks).a((String) objectRef.element, enumC4829s6, f, z, c4890ub.f6748a.getViewTouchTimestamp(), yb);
                            }
                            c4890ub.f6748a.getLandingPageHandler().a(Mb.f, yb, (Integer) null);
                            Lb lb = c4890ub.f6748a.getLandingPageHandler().d;
                            if (lb != null) {
                                lb.b("customExpand", str, (String) objectRef.element);
                                return;
                            }
                            return;
                        }
                        InterfaceC4857t6 embeddedBrowserJsCallbacks2 = c4890ub.f6748a.getEmbeddedBrowserJsCallbacks();
                        if (embeddedBrowserJsCallbacks2 != null) {
                            C4916v9.a(((C4860t9) embeddedBrowserJsCallbacks2).f6725a);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        str2 = str;
                        c4890ub.f6748a.a(str2, "Unexpected error", "customExpand");
                        c4890ub.f6748a.getLandingPageHandler().a(Mb.e, yb, (Integer) 9);
                        Kc.a((byte) 1, "InMobi", "Failed to custom expand ad; SDK encountered an unexpected error");
                        Y9 y94 = c4890ub.c;
                        if (y94 != null) {
                            String str6 = AbstractC4918vb.f6770a;
                            Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p(...)");
                            ((Z9) y94).b(str6, "SDK encountered unexpected error in handling customExpand() request; " + e.getMessage());
                            return;
                        }
                        return;
                    }
                }
                InterfaceC4857t6 embeddedBrowserJsCallbacks3 = c4890ub.f6748a.getEmbeddedBrowserJsCallbacks();
                if (embeddedBrowserJsCallbacks3 != null) {
                    ((C4860t9) embeddedBrowserJsCallbacks3).a((String) objectRef.element, enumC4829s6, f, z, c4890ub.f6748a.getViewTouchTimestamp(), yb);
                }
                c4890ub.f6748a.getLandingPageHandler().a(Mb.f, yb, (Integer) null);
                Lb lb2 = c4890ub.f6748a.getLandingPageHandler().d;
                if (lb2 != null) {
                    lb2.b("customExpand", str, (String) objectRef.element);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            str2 = str;
        }
    }

    public static final void a(C4890ub c4890ub) {
        if (c4890ub.f6748a.getEmbeddedBrowserJsCallbacks() == null) {
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((Z9) y9).b(str, "Found a null instance of EmbeddedBrowserJSCallback instance to closeCustomExpand");
                return;
            }
            return;
        }
        InterfaceC4857t6 embeddedBrowserJsCallbacks = c4890ub.f6748a.getEmbeddedBrowserJsCallbacks();
        if (embeddedBrowserJsCallbacks != null) {
            C4916v9.a(((C4860t9) embeddedBrowserJsCallbacks).f6725a);
        }
    }

    public static final Unit a(C4890ub c4890ub, Jg jg, Ej it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.Q0) {
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((Z9) y9).b(str, "setOrientationProperties called on unloaded ad");
            }
            return Unit.INSTANCE;
        }
        it.a(jg);
        return Unit.INSTANCE;
    }

    public static final void a(Ej ej, C4890ub c4890ub, String str) {
        try {
            ej.o();
        } catch (Exception e) {
            c4890ub.f6748a.a(str, "Unexpected error", "close");
            Kc.a((byte) 1, "InMobi", "Failed to close ad; SDK encountered an unexpected error");
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y9).b(str2, "SDK encountered an expected error in handling the close() request from creative; " + e.getMessage());
            }
        }
    }

    public static final Unit a(C4890ub c4890ub, Of response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (AbstractC4846sn.a(response)) {
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((Z9) y9).a(str, "asyncPing Successful");
            }
        } else {
            Y9 y92 = c4890ub.c;
            if (y92 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y92).b(str2, "asyncPing Failed");
            }
        }
        return Unit.INSTANCE;
    }

    public static final void a(C4890ub c4890ub, boolean z, String str) {
        try {
            c4890ub.f6748a.e(z);
        } catch (Exception e) {
            c4890ub.f6748a.a(str, "Unexpected error", "disableCloseRegion");
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y9).b(str2, "SDK encountered unexpected error in handling disableCloseRegion() request from creative; " + e.getMessage());
            }
        }
    }

    public static final Unit a(boolean z, Ej it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setDisableBackButton(z);
        return Unit.INSTANCE;
    }

    public static final void a(C4890ub c4890ub, int i) {
        c4890ub.f6748a.setInitialScale(i);
    }

    public static final void a(C4890ub c4890ub, String str, String str2) {
        try {
            c4890ub.f6748a.getSiblingWebviewManager().a(c4890ub.f6748a.getRoute().b, str, str2);
        } catch (Exception e) {
            c4890ub.f6748a.b("loadWebView", Vj.a(str, 308));
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str3 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((Z9) y9).b(str3, "SDK encountered unexpected error in handling loadWebView() request from creative; " + e.getMessage());
            }
        }
    }

    public static final void a(C4890ub c4890ub, String str) {
        try {
            c4890ub.f6748a.getSiblingWebviewManager().a(c4890ub.f6748a.getRoute().b, str);
        } catch (Exception e) {
            c4890ub.f6748a.b("destroyWebView", Vj.a(str, 311));
            Y9 y9 = c4890ub.c;
            if (y9 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y9).b(str2, "SDK encountered unexpected error in handling destroyWebView() request from creative; " + e.getMessage());
            }
        }
    }
}
