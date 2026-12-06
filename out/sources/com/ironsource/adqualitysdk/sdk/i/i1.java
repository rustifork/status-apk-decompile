package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Build;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class i1 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f460 = StringFog.decrypt("L5QXz5pTqqQMmBnq\n", "ePF1mfM23fE=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean f459 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static boolean f458 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean f457 = true;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean f456 = false;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static boolean f455 = false;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static h1 f454 = new h1();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static h1 f453 = new h1();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static WebViewClient m10797(WebView webView) {
        JSONObject jSONObject;
        if (Build.VERSION.SDK_INT >= 26) {
            Z0 z0M10799 = m10799();
            synchronized (z0M10799) {
                jSONObject = z0M10799.f2635;
            }
            boolean z = true;
            if (jSONObject.optBoolean(StringFog.decrypt("4+VyLA==\n", "hJIET7XlM0s=\n"), true)) {
                Context context = webView.getContext();
                if (f458) {
                    try {
                        f458 = false;
                        WebView webView2 = new WebView(context);
                        P0 p0 = new P0(null, new C5050c1());
                        webView2.setWebViewClient(p0);
                        if (p0 != webView2.getWebViewClient()) {
                            z = false;
                        }
                        f456 = z;
                    } catch (Throwable th) {
                        AbstractC1303.m11318(f460, StringFog.decrypt("+ku8F4MXDn/aWqURn1BNftkZvRmcUk1A2luYEZRALnvWXKAM\n", "vznOePE3bRc=\n"), th, false);
                    }
                }
                if (f456) {
                    return webView.getWebViewClient();
                }
            }
        }
        m10803(webView.getContext());
        InterfaceC0880 interfaceC0880M10801 = m10801(webView, new f1(), f454);
        if (interfaceC0880M10801 != null) {
            return (WebViewClient) ((C0873) interfaceC0880M10801).m11046();
        }
        throw new RuntimeException(StringFog.decrypt("7V5Kgmc5DyuOV1aAZ3d/OsxnVot0FEQ2y19LzmU+TTPK\n", "rjE/7gNXKF8=\n"));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized Z0 m10799() {
        return ((C1095) AbstractC1094.m11178()).f3221;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static WebChromeClient m10798(WebView webView) {
        JSONObject jSONObject;
        if (Build.VERSION.SDK_INT >= 26) {
            Z0 z0M10799 = m10799();
            synchronized (z0M10799) {
                jSONObject = z0M10799.f2635;
            }
            if (jSONObject.optBoolean(StringFog.decrypt("PCfgUw==\n", "W1CDMOPbBhE=\n"), true)) {
                Context context = webView.getContext();
                if (f457) {
                    f457 = false;
                    WebView webView2 = new WebView(context);
                    H0 h0 = new H0(new C5053d1());
                    webView2.setWebChromeClient(h0);
                    f455 = h0 == webView2.getWebChromeClient();
                }
                if (f455) {
                    return webView.getWebChromeClient();
                }
            }
        }
        m10803(webView.getContext());
        InterfaceC0880 interfaceC0880M10801 = m10801(webView, new g1(), f453);
        if (interfaceC0880M10801 != null) {
            return (WebChromeClient) ((C0873) interfaceC0880M10801).m11046();
        }
        throw new RuntimeException(StringFog.decrypt("4+y5bzn4cQ2A5aVtObYBHMLApHEy+zM6zOqpbSm2MBDF76g=\n", "oIPMA12WVnk=\n"));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10803(Context context) {
        if (f459) {
            f459 = false;
            try {
                WebView webView = new WebView(context);
                P0 p0 = new P0(null, new C5044a1());
                webView.setWebViewClient(p0);
                H0 h0 = new H0(new C5047b1());
                webView.setWebChromeClient(h0);
                f454 = m10800(webView, p0, new f1());
                f453 = m10800(webView, h0, new g1());
            } catch (Throwable th) {
                AbstractC1303.m11318(f460, StringFog.decrypt("FiRgvCOSFEI2NXm6P9VXTDwkMro/3BJYczV+ujTcA1k=\n", "U1YS01Gydyo=\n"), th, false);
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static h1 m10800(WebView webView, InterfaceC0661 interfaceC0661, InterfaceC0877 interfaceC0877) {
        h1 h1Var = new h1();
        C1140 c1140 = m10799().f2634;
        JSONObject jSONObject = c1140.f3362;
        String str = c1140.f3368;
        List listM11244 = c1140.f3370;
        String str2 = AbstractC1138.f3356;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            listM11244 = AbstractC1138.m11244(jSONArrayOptJSONArray);
        }
        C1140 c11402 = m10799().f2634;
        InterfaceC0880 interfaceC0880M10802 = m10802(webView, interfaceC0877, listM11244, c11402.f3362.optInt(c11402.f3367, 7));
        if (interfaceC0880M10802 != null) {
            Object objM11046 = ((C0873) interfaceC0880M10802).m11046();
            if (objM11046 == interfaceC0661) {
                h1Var.f419 = true;
                return h1Var;
            }
            C1140 c11403 = m10799().f2634;
            JSONObject jSONObject2 = c11403.f3362;
            String str3 = c11403.f3366;
            List listM112442 = c11403.f3369;
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(str3);
            if (jSONArrayOptJSONArray2 != null) {
                listM112442 = AbstractC1138.m11244(jSONArrayOptJSONArray2);
            }
            C1140 c11404 = m10799().f2634;
            InterfaceC0880 interfaceC0880M108022 = m10802(objM11046, interfaceC0877, listM112442, c11404.f3362.optInt(c11404.f3365, 2));
            if (interfaceC0880M108022 != null && ((C0873) interfaceC0880M108022).m11046() == interfaceC0661) {
                h1Var.f418 = true;
            }
        }
        return h1Var;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static InterfaceC0880 m10802(Object obj, InterfaceC0877 interfaceC0877, List list, int i) {
        C0692 c0692 = C0904.m11061().f2481;
        C5056e1 c5056e1 = new C5056e1(list);
        c0692.getClass();
        C0771 c0771 = new C0771();
        c0771.f2097.f2153 = -1;
        c0771.f2096 = interfaceC0877;
        c0771.f2095 = c5056e1;
        C0796 c0796 = c0771.f2097;
        c0796.f2158 = list;
        c0796.f2157 = i;
        c0796.f2160 = interfaceC0877.getClass();
        c0771.f2097.f2159 = C5056e1.class;
        return c0692.m10988(obj, c0771);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static InterfaceC0880 m10801(WebView webView, InterfaceC0877 interfaceC0877, h1 h1Var) {
        Object objM11046;
        try {
            if (!h1Var.f419 && !h1Var.f418) {
                return null;
            }
            C1140 c1140 = m10799().f2634;
            JSONObject jSONObject = c1140.f3362;
            String str = c1140.f3368;
            List listM11244 = c1140.f3370;
            String str2 = AbstractC1138.f3356;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray != null) {
                listM11244 = AbstractC1138.m11244(jSONArrayOptJSONArray);
            }
            C1140 c11402 = m10799().f2634;
            InterfaceC0880 interfaceC0880M10802 = m10802(webView, interfaceC0877, listM11244, c11402.f3362.optInt(c11402.f3367, 7));
            if (h1Var.f418 && interfaceC0880M10802 != null && (objM11046 = ((C0873) interfaceC0880M10802).m11046()) != null && !objM11046.getClass().equals(((C0873) interfaceC0880M10802).f2376.getType())) {
                C1140 c11403 = m10799().f2634;
                JSONObject jSONObject2 = c11403.f3362;
                String str3 = c11403.f3366;
                List listM112442 = c11403.f3369;
                JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(str3);
                if (jSONArrayOptJSONArray2 != null) {
                    listM112442 = AbstractC1138.m11244(jSONArrayOptJSONArray2);
                }
                C1140 c11404 = m10799().f2634;
                return m10802(objM11046, interfaceC0877, listM112442, c11404.f3362.optInt(c11404.f3365, 2));
            }
            return interfaceC0880M10802;
        } catch (Throwable th) {
            AbstractC1303.m11318(f460, StringFog.decrypt("W5m3bWsL0I5qn6xsfgvUh3eOq3Y5Td6Oco8=\n", "HuvFAhkrt+s=\n"), th, false);
            return null;
        }
    }
}
