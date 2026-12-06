package com.posthog.android.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.android.PostHogAndroidConfig;
import com.posthog.internal.PostHogPreferences;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogAppInstallIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/posthog/android/internal/PostHogAppInstallIntegration;", "Lcom/posthog/PostHogIntegration;", "context", "Landroid/content/Context;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "<init>", "(Landroid/content/Context;Lcom/posthog/android/PostHogAndroidConfig;)V", "install", "", "postHog", "Lcom/posthog/PostHogInterface;", "uninstall", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogAppInstallIntegration implements PostHogIntegration {
    private static final Companion Companion = new Companion(null);
    private static volatile boolean integrationInstalled;
    private final PostHogAndroidConfig config;
    private final Context context;

    public PostHogAppInstallIntegration(Context context, PostHogAndroidConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.context = context;
        this.config = config;
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        PostHogIntegration.DefaultImpls.onRemoteConfig(this);
    }

    /* JADX INFO: compiled from: PostHogAppInstallIntegration.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/posthog/android/internal/PostHogAppInstallIntegration$Companion;", "", "<init>", "()V", "integrationInstalled", "", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void install(PostHogInterface postHog) {
        PostHogPreferences cachePreferences;
        String str;
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        if (integrationInstalled) {
            return;
        }
        integrationInstalled = true;
        PackageInfo packageInfo = PostHogAndroidUtilsKt.getPackageInfo(this.context, this.config);
        if (packageInfo == null || (cachePreferences = this.config.getCachePreferences()) == null) {
            return;
        }
        String str2 = packageInfo.versionName;
        long jVersionCodeCompat = PostHogAndroidUtilsKt.versionCodeCompat(packageInfo);
        Object value$default = PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "version", null, 2, null);
        String str3 = value$default instanceof String ? (String) value$default : null;
        Object value$default2 = PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "build", null, 2, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value$default2 == null) {
            str = "Application Installed";
        } else {
            if (value$default2 instanceof Integer) {
                value$default2 = Long.valueOf(((Number) value$default2).intValue());
            }
            if (Intrinsics.areEqual(value$default2, Long.valueOf(jVersionCodeCompat))) {
                return;
            }
            if (str3 != null) {
                linkedHashMap.put("previous_version", str3);
            }
            linkedHashMap.put("previous_build", value$default2);
            str = "Application Updated";
        }
        if (str2 != null) {
            linkedHashMap.put("version", str2);
        }
        linkedHashMap.put("build", Long.valueOf(jVersionCodeCompat));
        if (str2 != null) {
            cachePreferences.setValue("version", str2);
        }
        cachePreferences.setValue("build", Long.valueOf(jVersionCodeCompat));
        PostHogInterface.DefaultImpls.capture$default(postHog, str, null, linkedHashMap, null, null, null, null, 122, null);
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        integrationInstalled = false;
    }
}
