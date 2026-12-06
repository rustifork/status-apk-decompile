package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class C5 {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, CustomTabsIntent customTabsIntent, Uri uri, C4758pj c4758pj, Yb yb, Ji redirectionValidator, String api) {
        int iA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customTabsIntent, "customTabsIntent");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(redirectionValidator, "redirectionValidator");
        Intrinsics.checkNotNullParameter(api, "api");
        String strA = H5.a(context);
        try {
            try {
                if (strA == null) {
                    Intrinsics.checkNotNullExpressionValue("F5", "access$getLOG_TAG$cp(...)");
                    if (c4758pj != null) {
                        String url = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(api, "api");
                        c4758pj.f6640a.getLandingPageHandler().a(url, api, yb);
                        return;
                    }
                    return;
                }
                if (!(context instanceof Activity)) {
                    customTabsIntent.intent.setFlags(268435456);
                }
                customTabsIntent.intent.setPackage(strA);
                customTabsIntent.launchUrl(context, uri);
                if (yb != null) {
                    yb.f = "IN_NATIVE";
                }
                if (c4758pj != null) {
                    AbstractC4514h3.a(c4758pj, Mb.f, yb);
                }
            } catch (Exception unused) {
                iA = 9;
                if (yb != null) {
                    yb.f = "EX_NATIVE";
                }
                if (iA != 0 || iA == 1) {
                    if (c4758pj == null) {
                        AbstractC4514h3.a(c4758pj, Mb.f, yb);
                    }
                } else if (c4758pj != null) {
                    Mb landingPageFunnelState = Mb.g;
                    Integer numValueOf = Integer.valueOf(iA);
                    Intrinsics.checkNotNullParameter(landingPageFunnelState, "landingPageFunnelState");
                    c4758pj.f6640a.getLandingPageHandler().a(landingPageFunnelState, yb, numValueOf);
                }
            }
        } catch (Exception unused2) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iA = Y3.a(context, string, redirectionValidator, api);
            if (yb != null) {
            }
            if (iA != 0) {
            }
            if (c4758pj == null) {
            }
        }
    }
}
