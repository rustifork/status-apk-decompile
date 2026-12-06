package com.posthog.android.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.android.PostHogAndroidConfig;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogActivityLifecycleCallbackIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/posthog/android/internal/PostHogActivityLifecycleCallbackIntegration;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lcom/posthog/PostHogIntegration;", "application", "Landroid/app/Application;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "<init>", "(Landroid/app/Application;Lcom/posthog/android/PostHogAndroidConfig;)V", "postHog", "Lcom/posthog/PostHogInterface;", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "install", "uninstall", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogActivityLifecycleCallbackIntegration implements Application.ActivityLifecycleCallbacks, PostHogIntegration {
    private static final Companion Companion = new Companion(null);
    private static volatile boolean integrationInstalled;
    private final Application application;
    private final PostHogAndroidConfig config;
    private PostHogInterface postHog;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public PostHogActivityLifecycleCallbackIntegration(Application application, PostHogAndroidConfig config) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(config, "config");
        this.application = application;
        this.config = config;
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        PostHogIntegration.DefaultImpls.onRemoteConfig(this);
    }

    /* JADX INFO: compiled from: PostHogActivityLifecycleCallbackIntegration.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/posthog/android/internal/PostHogActivityLifecycleCallbackIntegration$Companion;", "", "<init>", "()V", "integrationInstalled", "", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intent intent;
        PostHogInterface postHogInterface;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!this.config.getCaptureDeepLinks() || (intent = activity.getIntent()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri data = intent.getData();
        if (data != null) {
            try {
                try {
                    for (String str : data.getQueryParameterNames()) {
                        String queryParameter = data.getQueryParameter(str);
                        String str2 = queryParameter;
                        if (str2 != null && str2.length() != 0) {
                            linkedHashMap.put(str, queryParameter);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    if (data != null) {
                        linkedHashMap.put("url", data.toString());
                    }
                    linkedHashMap.putAll(PostHogAndroidUtilsKt.getReferrerInfo(intent, this.config));
                    if (linkedHashMap.isEmpty() || (postHogInterface = this.postHog) == null) {
                        return;
                    }
                } catch (UnsupportedOperationException unused) {
                    this.config.getLogger().log("Deep link " + data + " has invalid query param names.");
                    Unit unit2 = Unit.INSTANCE;
                    if (data != null) {
                        linkedHashMap.put("url", data.toString());
                    }
                    linkedHashMap.putAll(PostHogAndroidUtilsKt.getReferrerInfo(intent, this.config));
                    if (linkedHashMap.isEmpty() || (postHogInterface = this.postHog) == null) {
                        return;
                    }
                }
            } finally {
            }
        } else {
            if (data != null) {
            }
            linkedHashMap.putAll(PostHogAndroidUtilsKt.getReferrerInfo(intent, this.config));
            if (linkedHashMap.isEmpty()) {
                return;
            } else {
                return;
            }
        }
        PostHogInterface.DefaultImpls.capture$default(postHogInterface, "Deep Link Opened", null, linkedHashMap, null, null, null, null, 122, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        PostHogInterface postHogInterface;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.config.getCaptureScreenViews()) {
            String strActivityLabelOrName = PostHogAndroidUtilsKt.activityLabelOrName(activity, this.config);
            String str = strActivityLabelOrName;
            if (str == null || str.length() == 0 || (postHogInterface = this.postHog) == null) {
                return;
            }
            PostHogInterface.DefaultImpls.screen$default(postHogInterface, strActivityLabelOrName, null, 2, null);
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void install(PostHogInterface postHog) {
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        if (integrationInstalled) {
            return;
        }
        integrationInstalled = true;
        this.postHog = postHog;
        this.application.registerActivityLifecycleCallbacks(this);
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        this.postHog = null;
        integrationInstalled = false;
        this.application.unregisterActivityLifecycleCallbacks(this);
    }
}
