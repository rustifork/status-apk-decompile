package com.inmobi.media;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import com.inmobi.media.core.config.models.RootConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Ki {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f5988a;

    static {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(RootConfig.class, "clazz");
        f5988a = ((RootConfig) AbstractC5020z4.f6856a.a(RootConfig.class)).getReducedUserAgentInfoEnabled();
    }

    public static String a() {
        try {
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            if (currentWebViewPackage != null) {
                return currentWebViewPackage.versionName;
            }
            return null;
        } catch (Exception e) {
            String str = "Unable to get current WebView package version: " + e.getMessage();
            return null;
        }
    }

    public static String b() {
        if (Build.VERSION.SDK_INT >= 26) {
            return a();
        }
        return null;
    }
}
