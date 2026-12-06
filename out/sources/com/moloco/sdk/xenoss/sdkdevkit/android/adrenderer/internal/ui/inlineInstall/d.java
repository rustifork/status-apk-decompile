package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall;

import android.net.Uri;
import com.moloco.sdk.internal.MolocoLogger;
import io.bidmachine.util.network.NetworkUtils;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
public final class d implements c {
    public static final a b = new a(null);
    public static final int c = 8;
    public static final String d = "BundleExtractor";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Regex f9385a = new Regex("^[a-z][a-z0-9]*(\\.[a-z][a-z0-9]*)+$");

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c
    public boolean a(String bundleId) {
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        return this.f9385a.matches(bundleId);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c
    public String b(String url) {
        String lowerCase;
        String lowerCase2;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String host = uri.getHost();
            if (host != null) {
                lowerCase2 = host.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            } else {
                lowerCase2 = null;
            }
            if (Intrinsics.areEqual(lowerCase, NetworkUtils.PROTOCOL_MARKET)) {
                return uri.getQueryParameter("id");
            }
            if (lowerCase2 == null || !StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "play.google.com", false, 2, (Object) null)) {
                return null;
            }
            return uri.getQueryParameter("id");
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, d, "Failed to parse URL for bundle ID", e, false, 8, null);
            return null;
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c
    public boolean c(String str) {
        String lowerCase;
        String lowerCase2;
        if (str == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String host = uri.getHost();
            if (host != null) {
                lowerCase2 = host.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            } else {
                lowerCase2 = null;
            }
            if (!Intrinsics.areEqual(lowerCase, NetworkUtils.PROTOCOL_MARKET)) {
                if (lowerCase2 != null) {
                    if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "play.google.com", false, 2, (Object) null)) {
                    }
                }
                return false;
            }
            return true;
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "Xenoss", "Failed to parse URL for store validation", e, false, 8, null);
            return false;
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c
    public String d(String url) {
        String lowerCase;
        String lowerCase2;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String host = uri.getHost();
            if (host != null) {
                lowerCase2 = host.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            } else {
                lowerCase2 = null;
            }
            if (Intrinsics.areEqual(lowerCase, NetworkUtils.PROTOCOL_MARKET)) {
                return uri.getQueryParameter("referrer");
            }
            if (lowerCase2 == null || !StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "play.google.com", false, 2, (Object) null)) {
                return null;
            }
            return uri.getQueryParameter("referrer");
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, d, "Failed to parse URL for referrer", e, false, 8, null);
            return null;
        }
    }
}
