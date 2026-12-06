package com.inmobi.media;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.webkit.URLUtil;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import com.inmobi.ads.rendering.InMobiInAppBrowserActivity;
import com.inmobi.media.ads.network.common.model.InlineParams;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
public final class Ub {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6203a;
    public final Vb b;
    public final C4758pj c;
    public final Lb d;
    public final Ji e;
    public final Zb f;
    public final Y9 g;
    public final WeakReference h;
    public int i;

    public /* synthetic */ Ub(Context context, Vb vb, C4526he c4526he, Ji ji, Zb zb, Y9 y9, int i) {
        this(context, vb, null, (i & 8) != 0 ? null : c4526he, ji, zb, y9, null);
    }

    public static /* synthetic */ Tb a(Ub ub, String str, String str2, String str3, Yb yb, int i) {
        if ((i & 8) != 0) {
            yb = null;
        }
        return ub.a(str, str2, str3, yb, (i & 16) == 0);
    }

    public final Tb b(String str, String str2, String str3, Yb yb) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).c("Ub", "In processInMobiNativeBrowserScheme");
        }
        String queryParameter = Uri.parse(str3).getQueryParameter("url");
        if (queryParameter == null || queryParameter.length() == 0) {
            Lb lb = this.d;
            if (lb != null) {
                lb.a(str2, "Invalid URL", str);
            }
            Y9 y92 = this.g;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y92).c("Ub", "InMobiNativeBrowserScheme url is Empty or null");
            }
            a(Mb.e, yb, (Integer) 8001);
            return new Tb(3, 8001);
        }
        if (yb != null) {
            yb.f = "EX_NATIVE";
        }
        boolean zA = M5.a(str3, this.f6203a, this.e, this.g);
        Y9 y93 = this.g;
        if (y93 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y93).c("Ub", "openDefaultApplication result = " + zA + " for url = " + str3);
        }
        if (zA) {
            a(Mb.f, yb, (Integer) null);
            c(str, str2, str3);
            Y9 y94 = this.g;
            if (y94 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y94).c("Ub", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new Tb(1);
        }
        Y9 y95 = this.g;
        if (y95 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y95).c("Ub", "Trying appLinkOrDeepLinkHandled with urlEndpoint = " + queryParameter);
        }
        int iA = M5.a(this.f6203a, queryParameter, this.e, str, this.g);
        if (iA == 0 || iA == 1) {
            a(Mb.f, yb, (Integer) null);
            c(str, str2, str3);
            Y9 y96 = this.g;
            if (y96 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y96).c("Ub", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new Tb(1);
        }
        Lb lb2 = this.d;
        if (lb2 != null) {
            lb2.a(str2, "Invalid URL", str);
        }
        Y9 y97 = this.g;
        if (y97 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y97).c("Ub", "processedResult = " + iA);
        }
        Y9 y98 = this.g;
        if (y98 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y98).c("Ub", "InmobiNativeBrowser scheme url handling failed");
        }
        a(Mb.g, yb, Integer.valueOf(iA));
        return new Tb(2, Integer.valueOf(iA));
    }

    public final int c(String str, String str2, String str3, Yb yb) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).a("Ub", "In processInternalNativeRequest");
        }
        try {
            return d(str, str2, str3, yb);
        } catch (Exception e) {
            Lb lb = this.d;
            if (lb != null) {
                lb.a(str2, "Unexpected error", "open");
            }
            Kc.a((byte) 1, "InMobi", "Failed to open URL SDK encountered unexpected error");
            Y9 y92 = this.g;
            if (y92 == null) {
                return 9;
            }
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y92).b("Ub", "SDK encountered unexpected error in handling open() request from creative " + e.getMessage());
            return 9;
        }
    }

    public final int d(String api, String str, String str2, Yb yb) {
        Activity fullScreenActivity;
        String strA;
        Ej ej;
        Intrinsics.checkNotNullParameter(api, "api");
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).c("Ub", "processOpenCCTRequest - url - " + str2);
        }
        if (yb != null) {
            yb.f = "IN_NATIVE";
        }
        if (str2 == null || (StringsKt.startsWith$default(str2, "http", false, 2, (Object) null) && !URLUtil.isValidUrl(str2))) {
            Y9 y92 = this.g;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y92).c("Ub", api + " called with invalid url (" + str2 + ")");
            }
            Lb lb = this.d;
            if (lb != null) {
                lb.a(str, "Invalid URL", api);
            }
            a(Mb.e, yb, (Integer) 3);
            return 3;
        }
        WeakReference weakReference = this.h;
        if (weakReference == null || (ej = (Ej) weakReference.get()) == null) {
            fullScreenActivity = null;
        } else {
            fullScreenActivity = ej.getFullScreenActivity();
            if (fullScreenActivity == null) {
                fullScreenActivity = ej.getBannerHolderActivity().get();
            }
        }
        if (fullScreenActivity == null) {
            fullScreenActivity = this.f6203a;
        }
        Context context = fullScreenActivity;
        String strA2 = H5.a(context);
        try {
            try {
                boolean z = this.b.c;
                if (strA2 != null && z) {
                    C4798r3 c4798r3 = new C4798r3(str2, null, context, this.c, this.e, yb, api);
                    F5 f5 = c4798r3.e;
                    Context context2 = c4798r3.f;
                    if (f5.f5861a == null && context2 != null && (strA = H5.a(context2)) != null) {
                        D5 d5 = new D5(f5);
                        f5.b = d5;
                        CustomTabsClient.bindCustomTabsService(context2, strA, d5);
                    }
                    Y9 y93 = this.g;
                    if (y93 != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y93).c("Ub", "Default and Internal Native handled successfully");
                    }
                    return 0;
                }
                Y9 y94 = this.g;
                if (y94 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y94).a("Ub", "ChromeCustomTab fallback to Embedded");
                }
                if (yb != null) {
                    yb.f = "IN_CUSTOM";
                }
                return a(str2, api, yb);
            } catch (Exception e) {
                Y9 y95 = this.g;
                if (y95 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y95).a("Ub", "Exception occurred while opening External ", e);
                }
                return 9;
            }
        } catch (Exception unused) {
            int iA = Y3.a(context, str2, this.e, api);
            if (iA != 0 && iA != 1) {
                return iA;
            }
            c(api, str, str2);
            if (yb != null) {
                yb.f = "EX_NATIVE";
            }
            a(Mb.f, yb, (Integer) null);
            return iA;
        }
    }

    public final int e(String str, String str2, String str3, Yb yb) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).a("Ub", "In processOpenExternalNativeRequest");
        }
        int iA = M5.a(this.f6203a, str3, this.e, str, this.g);
        if (iA != 0 && iA != 1) {
            return d(str, str2, str3, yb);
        }
        if (yb != null) {
            yb.f = "EX_NATIVE";
        }
        a(Mb.f, yb, (Integer) null);
        c(str, str2, str3);
        Y9 y92 = this.g;
        if (y92 == null) {
            return 0;
        }
        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
        ((Z9) y92).c("Ub", "External Native handled successfully");
        return 0;
    }

    public final void f(String str, String str2, String str3, Yb yb) {
        String str4;
        String str5;
        String str6;
        Yb yb2;
        Ub ub;
        String str7;
        String str8;
        String str9;
        Yb yb3;
        Ub ub2;
        String strEncode;
        try {
            try {
            } catch (NullPointerException e) {
                a(this, str, str2, str3, yb, e);
                return;
            } catch (Exception e2) {
                a(Mb.g, yb, (Integer) 9);
                Lb lb = this.d;
                if (lb != null) {
                    lb.a(str, "Unexpected error", "openExternal");
                }
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                Kc.a((byte) 1, "Ub", "Could not open URL SDK encountered an unexpected error");
                Y9 y9 = this.g;
                if (y9 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y9).b("Ub", "SDK encountered unexpected error in handling openExternal() request from creative " + e2.getMessage());
                    return;
                }
                return;
            }
        } catch (ActivityNotFoundException e3) {
            e = e3;
            str7 = str;
            str8 = str2;
            str9 = str3;
            yb3 = yb;
            ub2 = this;
        } catch (URISyntaxException e4) {
            e = e4;
            str4 = str;
            str5 = str2;
            str6 = str3;
            yb2 = yb;
            ub = this;
        }
        try {
            int iA = Y3.a(this.f6203a, str2, this.e, "openExternal");
            if (iA != 0 && iA != 1) {
                a(Mb.g, yb, Integer.valueOf(iA));
                Lb lb2 = this.d;
                if (lb2 != null) {
                    try {
                        strEncode = URLEncoder.encode(str2, "UTF-8");
                        Intrinsics.checkNotNull(strEncode);
                    } catch (UnsupportedEncodingException unused) {
                        strEncode = str2;
                    }
                    lb2.a(str, "Cannot resolve URI (" + strEncode + ")", "openExternal");
                    return;
                }
                return;
            }
            a(Mb.f, yb, (Integer) null);
            c("openExternal", str, str2);
        } catch (ActivityNotFoundException e5) {
            e = e5;
            ub2 = this;
            str7 = str;
            str8 = str2;
            str9 = str3;
            yb3 = yb;
            a(ub2, str7, str8, str9, yb3, e);
        } catch (URISyntaxException e6) {
            e = e6;
            ub = this;
            str4 = str;
            str5 = str2;
            str6 = str3;
            yb2 = yb;
            a(ub, str4, str5, str6, yb2, e);
        }
    }

    public Ub(Context context, Vb landingPageState, C4758pj c4758pj, Lb lb, Ji redirectionValidator, Zb zb, Y9 y9, WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(landingPageState, "landingPageState");
        Intrinsics.checkNotNullParameter(redirectionValidator, "redirectionValidator");
        this.f6203a = context;
        this.b = landingPageState;
        this.c = c4758pj;
        this.d = lb;
        this.e = redirectionValidator;
        this.f = zb;
        this.g = y9;
        this.h = weakReference;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Tb a(String api, String str, String str2, Yb yb, boolean z) {
        Yb yb2;
        int iC;
        Y9 y9;
        Zb zb;
        Intrinsics.checkNotNullParameter(api, "api");
        Y9 y92 = this.g;
        if (y92 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y92).c("Ub", "processing URL - " + str2);
        }
        if (!z) {
            if (yb != null) {
                yb2 = yb;
            } else if (this.b.f6228a || (zb = this.f) == null) {
                yb2 = null;
            } else {
                String strA = Pb.a(str2);
                int i = this.i + 1;
                this.i = i;
                yb2 = new Yb(zb, strA, i, SystemClock.elapsedRealtime());
            }
        }
        a(Mb.d, yb2, (Integer) null);
        if (str2 == null || str2.length() == 0) {
            Yb yb3 = yb2;
            Y9 y93 = this.g;
            if (y93 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y93).c("Ub", "url is empty");
            }
            a(Mb.e, yb3, (Integer) 2);
            b(api, str, str2);
            return new Tb(3, 2);
        }
        Uri uri = Uri.parse(str2);
        String scheme = uri.getScheme();
        if (scheme == null || scheme.length() == 0) {
            Yb yb4 = yb2;
            Y9 y94 = this.g;
            if (y94 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y94).c("Ub", "url scheme is empty");
            }
            a(Mb.e, yb4, (Integer) 4);
            b(api, str, str2);
            return new Tb(3, 4);
        }
        if (Intrinsics.areEqual(this.b.b, "SKSTORE") && !z) {
            Y9 y95 = this.g;
            if (y95 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y95).c("Ub", "inline installer");
            }
            return a(api, str, str2, (String) null, yb2);
        }
        Yb yb5 = yb2;
        if (Intrinsics.areEqual(uri.getScheme(), "inmobinativebrowser")) {
            Y9 y96 = this.g;
            if (y96 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y96).c("Ub", "inmobi native browser scheme");
            }
            return b(api, str, str2, yb5);
        }
        if (Intrinsics.areEqual(uri.getScheme(), "inmobideeplink")) {
            Y9 y97 = this.g;
            if (y97 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y97).c("Ub", "inmobi deeplink scheme");
            }
            return a(api, str, str2, yb5);
        }
        if (Z1.a(this.f6203a, str2, this.e, api, this.g) || M5.a(str2, this.f6203a, this.e, this.g)) {
            Y9 y98 = this.g;
            if (y98 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y98).c("Ub", "appstore link");
            }
            c(api, str, str2);
            if (yb5 != null) {
                yb5.f = "EX_NATIVE";
            }
            a(Mb.f, yb5, (Integer) null);
            return new Tb(1);
        }
        Intrinsics.checkNotNull(uri);
        if (!Y3.a(uri)) {
            int iA = M5.a(this.f6203a, str2, this.e, api, this.g);
            if (yb5 != null) {
                yb5.f = "EX_NATIVE";
            }
            if (iA == 0 || iA == 1) {
                a(Mb.f, yb5, (Integer) null);
                c(api, str, str2);
                Y9 y99 = this.g;
                if (y99 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y99).c("Ub", "Deeplink url handled successfully");
                }
                return new Tb(1);
            }
            Y9 y910 = this.g;
            if (y910 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y910).c("Ub", "In processOpenRequest else");
            }
            b(api, str, str2);
            a(Mb.g, yb5, Integer.valueOf(iA));
            return new Tb(2, Integer.valueOf(iA));
        }
        Y9 y911 = this.g;
        if (y911 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y911).c("Ub", "http link");
        }
        Vb vb = this.b;
        if (vb.f6228a) {
            return new Tb(0);
        }
        String str3 = vb.b;
        switch (str3.hashCode()) {
            case -2032180703:
                if (!str3.equals("DEFAULT")) {
                    Y9 y912 = this.g;
                    if (y912 != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y912).c("Ub", "invalid scheme - open internal native");
                    }
                    iC = c(api, str, str2, yb5);
                } else {
                    Y9 y913 = this.g;
                    if (y913 != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y913).c("Ub", "default - internal native");
                    }
                    iC = c(api, str, str2, yb5);
                }
                break;
            case -1420186263:
                if (str3.equals("SKSTORE")) {
                    Y9 y914 = this.g;
                    if (y914 != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y914).c("Ub", "open external native");
                    }
                    iC = e(api, str, str2, yb5);
                    break;
                }
                break;
            case -702637789:
                if (!str3.equals("EX_NATIVE")) {
                }
                break;
            case 112775115:
                if (str3.equals("IN_CUSTOM")) {
                    Y9 y915 = this.g;
                    if (y915 != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y915).c("Ub", "open internal custom");
                    }
                    Y9 y916 = this.g;
                    if (y916 != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y916).a("Ub", "In processOpenInternalCustomRequest");
                    }
                    iC = a(str2, api, yb5);
                    if ((iC == 0 || iC == 1) && (y9 = this.g) != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y9).c("Ub", "Internal Custom handled successfully");
                    }
                    break;
                }
                break;
            case 409244785:
                if (!str3.equals("IN_NATIVE")) {
                }
                break;
        }
        if (iC == 0 || iC == 1) {
            return new Tb(1);
        }
        if (yb5 != null) {
            yb5.f = this.b.b;
        }
        a(Mb.g, yb5, Integer.valueOf(iC));
        return new Tb(2, Integer.valueOf(iC));
    }

    public final void c(String str, String str2, String str3) {
        Lb lb = this.d;
        if (lb != null) {
            lb.a();
        }
        Lb lb2 = this.d;
        if (lb2 != null) {
            lb2.b(str, str2, str3);
        }
    }

    public final void b(String str, String str2, String str3) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).c("Ub", str + " called with invalid url (" + str3 + ")");
        }
        Lb lb = this.d;
        if (lb != null) {
            lb.a(str2, "Invalid URL", str);
        }
    }

    public final boolean a(String str, String str2, Yb yb, C4685n3 c4685n3) {
        Activity fullScreenActivity;
        String strA;
        Ej ej;
        try {
            if (this.b.d && c4685n3 != null) {
                WeakReference weakReference = this.h;
                if (weakReference == null || (ej = (Ej) weakReference.get()) == null) {
                    fullScreenActivity = null;
                } else {
                    fullScreenActivity = ej.getFullScreenActivity();
                    if (fullScreenActivity == null) {
                        fullScreenActivity = ej.getBannerHolderActivity().get();
                    }
                }
                if (fullScreenActivity == null) {
                    fullScreenActivity = this.f6203a;
                }
                Context context = fullScreenActivity;
                String strA2 = H5.a(context);
                if (strA2 != null) {
                    try {
                        if (Ig.b(Ig.a(AbstractC4601k6.g()))) {
                            CustomTabsIntent.Builder.class.getDeclaredMethod("setInitialActivityWidthPx", Integer.TYPE);
                        } else {
                            CustomTabsIntent.Builder.class.getDeclaredMethod("setInitialActivityHeightPx", Integer.TYPE);
                        }
                        C4798r3 c4798r3 = new C4798r3(str2, c4685n3, context, this.c, this.e, yb, str);
                        F5 f5 = c4798r3.e;
                        Context context2 = c4798r3.f;
                        if (f5.f5861a == null && context2 != null && (strA = H5.a(context2)) != null) {
                            D5 d5 = new D5(f5);
                            f5.b = d5;
                            CustomTabsClient.bindCustomTabsService(context2, strA, d5);
                        }
                        return true;
                    } catch (Error | Exception unused) {
                    }
                }
                Y9 y9 = this.g;
                if (y9 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y9).c("Ub", "Partial tabs not supported: packageName - " + strA2);
                }
            }
        } catch (Exception e) {
            Y9 y92 = this.g;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y92).c("Ub", "Error while opening partial tab: " + e.getMessage());
            }
        }
        return false;
    }

    public final int a(String api, String str, String str2, Yb yb, C4685n3 c4685n3) {
        Intrinsics.checkNotNullParameter(api, "api");
        if (str2 != null && str2.length() != 0) {
            Uri uri = Uri.parse(str2);
            String scheme = uri.getScheme();
            if (scheme != null && scheme.length() != 0) {
                if (Intrinsics.areEqual(uri.getScheme(), "inmobinativebrowser")) {
                    b(api, str, str2, yb);
                    return 2;
                }
                if (Intrinsics.areEqual(uri.getScheme(), "inmobideeplink")) {
                    return a(api, str, str2, yb).f6184a == 1 ? 2 : 4;
                }
                if (Z1.a(this.f6203a, str2, this.e, api, this.g) | M5.a(str2, this.f6203a, this.e, this.g)) {
                    c(api, str, str2);
                    if (yb != null) {
                        yb.f = "EX_NATIVE";
                    }
                    a(Mb.f, yb, (Integer) null);
                    return 2;
                }
                Intrinsics.checkNotNull(uri);
                if (Y3.a(uri) && a(api, str2, yb, c4685n3)) {
                    return 5;
                }
                if (Y3.a(uri)) {
                    return 3;
                }
                int iA = M5.a(this.f6203a, str2, this.e, api, this.g);
                if (yb != null) {
                    yb.f = "EX_NATIVE";
                }
                if (iA != 0 && iA != 1) {
                    Y9 y9 = this.g;
                    if (y9 != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y9).b("Ub", "CustomExpand handling failed");
                    }
                    a(Mb.j, yb, (Integer) null);
                    return 4;
                }
                c(api, str, str2);
                a(Mb.f, yb, (Integer) null);
                Y9 y92 = this.g;
                if (y92 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y92).c("Ub", "Deeplink url handled successfully");
                }
                return 2;
            }
            b(api, str, str2);
            a(Mb.e, yb, (Integer) 4);
            return 1;
        }
        b(api, str, str2);
        a(Mb.e, yb, (Integer) 2);
        return 1;
    }

    public final Tb a(String str, String str2, String str3, Yb yb) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).a("Ub", "In processInMobiDeepLinkScheme");
        }
        Uri uri = Uri.parse(str3);
        int iA = a(str, uri.getQueryParameter("primaryUrl"), uri.getQueryParameter("primaryTrackingUrl"));
        if (iA != 0 && iA != 1) {
            int iA2 = a(str, uri.getQueryParameter("fallbackUrl"), uri.getQueryParameter("fallbackTrackingUrl"));
            if (yb != null) {
                yb.f = "EX_NATIVE";
            }
            if (iA2 != 0 && iA2 != 1) {
                Lb lb = this.d;
                if (lb != null) {
                    lb.a(str2, "Invalid URL", str);
                }
                Y9 y92 = this.g;
                if (y92 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y92).c("Ub", "InMobiDeepLinkScheme Fallback Url handling failed");
                }
                a(Mb.g, yb, Integer.valueOf(iA2));
                return new Tb(2, Integer.valueOf(iA2));
            }
            Y9 y93 = this.g;
            if (y93 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y93).c("Ub", "InMobiDeepLinkScheme Fallback Url handled successfully");
            }
            a(Mb.f, yb, (Integer) null);
            c(str, str2, str3);
            return new Tb(1);
        }
        Y9 y94 = this.g;
        if (y94 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y94).c("Ub", "InMobiDeepLinkScheme Primary Url handled successfully");
        }
        if (yb != null) {
            yb.f = "EX_NATIVE";
        }
        a(Mb.f, yb, (Integer) null);
        c(str, str2, str3);
        return new Tb(1);
    }

    public final int a(String str, String str2, String url) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).c("Ub", "inMobiDeepLinkSchemeUrlHandled - url - " + str2 + " trackingUrl " + url);
        }
        if (str2 != null && str2.length() != 0) {
            if (M5.a(str2, this.f6203a, this.e, this.g)) {
                if (AbstractC4487g4.a(url)) {
                    X3 x3 = X3.f6258a;
                    Intrinsics.checkNotNull(url);
                    Y9 y92 = this.g;
                    Intrinsics.checkNotNullParameter(url, "url");
                    X3.a(url, true, y92);
                } else {
                    Y9 y93 = this.g;
                    if (y93 != null) {
                        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                        ((Z9) y93).b("Ub", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                    }
                }
                Y9 y94 = this.g;
                if (y94 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y94).c("Ub", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
                }
                return 0;
            }
            int iA = M5.a(this.f6203a, str2, this.e, str, this.g);
            if (iA != 0 && iA != 1) {
                Y9 y95 = this.g;
                if (y95 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y95).c("Ub", "InMobiDeepLinkScheme scheme applink/http url handling failed");
                }
                return iA;
            }
            if (AbstractC4487g4.a(url)) {
                X3 x32 = X3.f6258a;
                Intrinsics.checkNotNull(url);
                Y9 y96 = this.g;
                Intrinsics.checkNotNullParameter(url, "url");
                X3.a(url, true, y96);
            } else {
                Y9 y97 = this.g;
                if (y97 != null) {
                    Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                    ((Z9) y97).b("Ub", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                }
            }
            Y9 y98 = this.g;
            if (y98 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y98).c("Ub", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
            }
            return 0;
        }
        Y9 y99 = this.g;
        if (y99 == null) {
            return 2;
        }
        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
        ((Z9) y99).b("Ub", "InMobiDeepLinkScheme url is Empty or null");
        return 2;
    }

    public final int a(String url, String api, Yb yb) {
        Yb ybA;
        Yb ybA2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(api, "api");
        if (yb != null) {
            yb.f = "IN_CUSTOM";
        }
        if (url.length() == 0) {
            Y9 y9 = this.g;
            if (y9 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y9).b("Ub", "processOpenEmbeddedRequest failed due to empty URL");
            }
            a(Mb.e, yb, (Integer) null);
            return 2;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(this)");
        if (Y3.a(uri)) {
            Intent intent = new Intent(this.f6203a, (Class<?>) InMobiInAppBrowserActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", url);
            intent.putExtra("viewTouchTimestamp", this.e.getViewTouchTimestamp());
            if (yb != null) {
                ybA = Yb.a(yb);
                Mb mb = Mb.d;
                ybA.e = 2;
                Unit unit = Unit.INSTANCE;
            } else {
                ybA = null;
            }
            intent.putExtra("lpTelemetryControlInfo", ybA);
            if (yb != null) {
                ybA2 = Yb.a(yb);
                Mb mb2 = Mb.d;
                ybA2.e = 2;
                Unit unit2 = Unit.INSTANCE;
            } else {
                ybA2 = null;
            }
            intent.putExtra("lpTelemetryControlInfo", ybA2);
            Y9 obj = this.g;
            if (obj != null) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                HashMap map = AbstractC4997y9.f6835a;
                String key = string.toString();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(obj, "obj");
                AbstractC4997y9.f6835a.put(key, new WeakReference(obj));
                intent.putExtra("loggerCacheKey", string.toString());
            }
            Lb lb = this.d;
            if (lb != null) {
                lb.a(intent);
            }
            a(Mb.f, yb, (Integer) null);
            Lb lb2 = this.d;
            if (lb2 == null) {
                return 1;
            }
            lb2.b(null, null, url);
            return 1;
        }
        Y9 y92 = this.g;
        if (y92 == null) {
            return 10;
        }
        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
        ((Z9) y92).b("Ub", "Embedded request unable to handle " + url);
        return 10;
    }

    public final Tb a(String api, String str, String str2, String str3, Yb yb) {
        Activity fullScreenActivity;
        Object qb;
        Ej ej;
        Intrinsics.checkNotNullParameter(api, "api");
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).a("Ub", "inline installer called with clickThroughUrl: " + str2 + ", inlineInstallUrl: " + str3);
        }
        if (yb != null) {
            yb.f = "SKSTORE";
        }
        InlineParams inlineParams = this.b.e;
        if (inlineParams == null) {
            qb = new Qb(8700);
        } else {
            WeakReference weakReference = this.h;
            if (weakReference == null || (ej = (Ej) weakReference.get()) == null) {
                fullScreenActivity = null;
            } else {
                fullScreenActivity = ej.getFullScreenActivity();
                if (fullScreenActivity == null) {
                    fullScreenActivity = ej.getBannerHolderActivity().get();
                }
            }
            String targetBundleId = inlineParams.getTargetBundleId();
            if (!AbstractC4487g4.a(str3)) {
                str3 = inlineParams.getUrl();
            }
            if (targetBundleId == null || targetBundleId.length() == 0) {
                qb = new Qb(8702);
            } else if (fullScreenActivity == null) {
                qb = new Qb(8704);
            } else if (str3 != null && str3.length() != 0) {
                String string = Uri.parse(str3).buildUpon().appendQueryParameter("id", targetBundleId).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                qb = new Rb(fullScreenActivity, string);
            } else {
                qb = new Qb(2);
            }
        }
        if (qb instanceof Rb) {
            return a(api, str, yb, str2, (Rb) qb, inlineParams != null ? inlineParams.getPingMode() : 2);
        }
        if (qb instanceof Qb) {
            return a(str2, api, str, yb, ((Qb) qb).f6113a);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Tb a(String str, String str2, String str3, Yb yb, int i) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).a("Ub", "Executing inline installer fallback flow for URL: " + str);
        }
        a(i, yb);
        if (yb != null) {
            yb.f = "EX_NATIVE";
        }
        if (str != null && str.length() != 0) {
            if (Z1.a(this.f6203a, str, this.e, str2, this.g)) {
                a(Mb.f, yb, (Integer) null);
                c(str2, str3, str);
                return new Tb(1);
            }
            if (M5.a(str, this.f6203a, this.e, this.g)) {
                a(Mb.f, yb, (Integer) null);
                c(str2, str3, str);
                return new Tb(1);
            }
            int iE = e(str2, str3, str, yb);
            if (iE != 0 && iE != 1) {
                a(Mb.g, yb, Integer.valueOf(iE));
                Lb lb = this.d;
                if (lb != null) {
                    lb.a(str3, "Launch failed", str2);
                }
                return new Tb(2, Integer.valueOf(iE));
            }
            return new Tb(1);
        }
        a(Mb.g, yb, (Integer) 2);
        Lb lb2 = this.d;
        if (lb2 != null) {
            lb2.a(str3, "Launch failed", str2);
        }
        return new Tb(2, 2);
    }

    public final Tb a(String str, String str2, Yb yb, String url, Rb rb, int i) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).a("Ub", "Executing inline installer flow for URL: " + url);
        }
        int iA = Y3.a(rb);
        if (iA != 0 && iA != 1) {
            Y9 y92 = this.g;
            if (y92 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y92).a("Ub", "Inline installer launch failed; executing fallback for URL: " + url + ", errorCode: " + iA);
            }
            return a(url, str, str2, yb, iA);
        }
        if (url != null) {
            Y9 y93 = this.g;
            if (y93 != null) {
                Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
                ((Z9) y93).a("Ub", "Inline installer launch succeeded for URL: " + url);
            }
            if (i != 0) {
                if (i != 1) {
                    X3 x3 = X3.f6258a;
                    Y9 y94 = this.g;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Vh.a(Sh.b, new Q3(url, true, y94, null));
                } else {
                    X3 x32 = X3.f6258a;
                    Y9 y95 = this.g;
                    Intrinsics.checkNotNullParameter(url, "url");
                    X3.a(url, true, y95);
                }
            }
        }
        a(Mb.f, yb, (Integer) null);
        Lb lb = this.d;
        if (lb != null) {
            lb.b(str, str2, url);
        }
        return new Tb(1);
    }

    public final void a(int i, Yb yb) {
        Object objM15024constructorimpl;
        Y9 y9;
        Zb zb;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (yb == null || (zb = yb.f6290a) == null) {
                zb = this.f;
            }
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("errorCode", Integer.valueOf(i)));
            if (zb != null) {
                mapMutableMapOf.put("plType", zb.c);
                mapMutableMapOf.put("impressionId", zb.b);
                mapMutableMapOf.put("plId", Long.valueOf(zb.f6310a));
                mapMutableMapOf.put("adType", zb.d);
                mapMutableMapOf.put("markupType", zb.e);
                mapMutableMapOf.put("creativeType", zb.f);
                mapMutableMapOf.put("metadataBlob", zb.g);
                mapMutableMapOf.put("isRewarded", Boolean.valueOf(zb.h));
            }
            if (yb != null) {
                String str = yb.f;
                if (str == null) {
                    str = yb.f6290a.i;
                }
                mapMutableMapOf.put("trigger", str);
                mapMutableMapOf.put("urlType", yb.b);
                long j2 = yb.d;
                if (j2 != 0) {
                    CoroutineScope coroutineScope = AbstractC4903un.f6756a;
                    mapMutableMapOf.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
                }
            }
            mapMutableMapOf.put("networkType", Y5.g());
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("InlineInstallFailed", mapMutableMapOf, EnumC4704nm.f6602a);
            objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
        if (thM15027exceptionOrNullimpl == null || (y9 = this.g) == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
        ((Z9) y9).b("Ub", "Failed to submit inline install failed telemetry: " + thM15027exceptionOrNullimpl.getMessage());
    }

    public static final void a(Ub ub, String str, String str2, String str3, Yb yb, Exception exc) {
        Y9 y9 = ub.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ub", "TAG");
            ((Z9) y9).b("Ub", "Error message in processing openExternal: " + exc.getMessage());
        }
        Lb lb = ub.d;
        if (lb != null) {
            try {
                String strEncode = URLEncoder.encode(str2, "UTF-8");
                Intrinsics.checkNotNull(strEncode);
                str2 = strEncode;
            } catch (UnsupportedEncodingException unused) {
            }
            lb.a(str, "Cannot resolve URI (" + str2 + ")", "openExternal");
        }
        if (str3 != null) {
            ub.f(str, str3, null, yb);
        }
    }

    public final void a(Mb funnelState, Yb yb, Integer num) {
        Intrinsics.checkNotNullParameter(funnelState, "funnelState");
        Pb.a(funnelState, yb, num, new Function2() { // from class: com.inmobi.media.Ub$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Ub.a(this.f$0, (String) obj, (Map) obj2);
            }
        });
    }

    public static final Unit a(Ub ub, String trackerName, Map macros) {
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
        Lb lb = ub.d;
        if (lb != null) {
            lb.a(trackerName, macros);
        }
        return Unit.INSTANCE;
    }
}
