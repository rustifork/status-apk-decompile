package com.posthog.android.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.android.PostHogAndroidConfig;
import com.posthog.internal.PostHogSessionManager;
import java.util.LinkedHashMap;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLifecycleObserverIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010 \u001a\u00020\u0018H\u0002J\b\u0010!\u001a\u00020\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/posthog/android/internal/PostHogLifecycleObserverIntegration;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/posthog/PostHogIntegration;", "context", "Landroid/content/Context;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "mainHandler", "Lcom/posthog/android/internal/MainHandler;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "<init>", "(Landroid/content/Context;Lcom/posthog/android/PostHogAndroidConfig;Lcom/posthog/android/internal/MainHandler;Landroidx/lifecycle/Lifecycle;)V", "timerLock", "", "timer", "Ljava/util/Timer;", "timerTask", "Ljava/util/TimerTask;", "bgEndSessionDelayMs", "", "postHog", "Lcom/posthog/PostHogInterface;", "onStart", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "cancelTask", "scheduleEndSession", "onStop", "add", "install", "remove", "uninstall", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogLifecycleObserverIntegration implements DefaultLifecycleObserver, PostHogIntegration {
    private static final Companion Companion = new Companion(null);
    private static volatile boolean fromBackground;
    private static volatile boolean integrationInstalled;
    private final long bgEndSessionDelayMs;
    private final PostHogAndroidConfig config;
    private final Context context;
    private final Lifecycle lifecycle;
    private final MainHandler mainHandler;
    private PostHogInterface postHog;
    private Timer timer;
    private final Object timerLock;
    private TimerTask timerTask;

    public PostHogLifecycleObserverIntegration(Context context, PostHogAndroidConfig config, MainHandler mainHandler, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.context = context;
        this.config = config;
        this.mainHandler = mainHandler;
        this.lifecycle = lifecycle;
        this.timerLock = new Object();
        this.timer = new Timer(true);
        this.bgEndSessionDelayMs = 1800000L;
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        PostHogIntegration.DefaultImpls.onRemoteConfig(this);
    }

    public /* synthetic */ PostHogLifecycleObserverIntegration(Context context, PostHogAndroidConfig postHogAndroidConfig, MainHandler mainHandler, Lifecycle lifecycle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, postHogAndroidConfig, mainHandler, (i & 8) != 0 ? ProcessLifecycleOwner.INSTANCE.get().getLifecycle() : lifecycle);
    }

    /* JADX INFO: compiled from: PostHogLifecycleObserverIntegration.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/posthog/android/internal/PostHogLifecycleObserverIntegration$Companion;", "", "<init>", "()V", "fromBackground", "", "getFromBackground$annotations", "integrationInstalled", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void getFromBackground$annotations() {
        }

        private Companion() {
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        cancelTask();
        PostHogSessionManager.INSTANCE.setAppInBackground(false);
        PostHogSessionManager.INSTANCE.touchSession();
        PostHogInterface postHogInterface = this.postHog;
        if (postHogInterface != null) {
            postHogInterface.startSession();
        }
        if (this.config.getCaptureApplicationLifecycleEvents()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("from_background", Boolean.valueOf(fromBackground));
            if (!fromBackground) {
                PackageInfo packageInfo = PostHogAndroidUtilsKt.getPackageInfo(this.context, this.config);
                if (packageInfo != null) {
                    String str = packageInfo.versionName;
                    if (str != null) {
                        linkedHashMap.put("version", str);
                    }
                    linkedHashMap.put("build", Long.valueOf(PostHogAndroidUtilsKt.versionCodeCompat(packageInfo)));
                }
                fromBackground = true;
            }
            PostHogInterface postHogInterface2 = this.postHog;
            if (postHogInterface2 != null) {
                PostHogInterface.DefaultImpls.capture$default(postHogInterface2, "Application Opened", null, linkedHashMap, null, null, null, null, 122, null);
            }
        }
    }

    private final void cancelTask() {
        synchronized (this.timerLock) {
            TimerTask timerTask = this.timerTask;
            if (timerTask != null) {
                timerTask.cancel();
            }
            this.timerTask = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void scheduleEndSession() {
        synchronized (this.timerLock) {
            cancelTask();
            TimerTask timerTask = new TimerTask() { // from class: com.posthog.android.internal.PostHogLifecycleObserverIntegration$scheduleEndSession$1$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    PostHogInterface postHogInterface = this.this$0.postHog;
                    if (postHogInterface != null) {
                        postHogInterface.endSession();
                    }
                }
            };
            this.timerTask = timerTask;
            this.timer.schedule(timerTask, this.bgEndSessionDelayMs);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        PostHogInterface postHogInterface;
        Intrinsics.checkNotNullParameter(owner, "owner");
        boolean zIsSessionExceedingMaxDuration = PostHogSessionManager.INSTANCE.isSessionExceedingMaxDuration(this.config.getDateProvider().currentTimeMillis());
        PostHogSessionManager.INSTANCE.touchSession();
        PostHogSessionManager.INSTANCE.setAppInBackground(true);
        if (this.config.getCaptureApplicationLifecycleEvents() && (postHogInterface = this.postHog) != null) {
            PostHogInterface.DefaultImpls.capture$default(postHogInterface, "Application Backgrounded", null, null, null, null, null, null, 126, null);
        }
        PostHogInterface postHogInterface2 = this.postHog;
        if (postHogInterface2 != null) {
            postHogInterface2.flush();
        }
        if (zIsSessionExceedingMaxDuration) {
            cancelTask();
            PostHogInterface postHogInterface3 = this.postHog;
            if (postHogInterface3 != null) {
                postHogInterface3.endSession();
            }
            PostHogInterface postHogInterface4 = this.postHog;
            if (postHogInterface4 != null) {
                postHogInterface4.stopSessionReplay();
                return;
            }
            return;
        }
        scheduleEndSession();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void add() {
        this.lifecycle.addObserver(this);
    }

    @Override // com.posthog.PostHogIntegration
    public void install(PostHogInterface postHog) {
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        if (integrationInstalled) {
            return;
        }
        integrationInstalled = true;
        try {
            this.postHog = postHog;
            if (PostHogAndroidUtilsKt.isMainThread(this.mainHandler)) {
                add();
            } else {
                this.mainHandler.getHandler().post(new Runnable() { // from class: com.posthog.android.internal.PostHogLifecycleObserverIntegration$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.add();
                    }
                });
            }
        } catch (Throwable th) {
            this.config.getLogger().log("Failed to install PostHogLifecycleObserverIntegration: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void remove() {
        this.lifecycle.removeObserver(this);
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        try {
            integrationInstalled = false;
            this.postHog = null;
            if (PostHogAndroidUtilsKt.isMainThread(this.mainHandler)) {
                remove();
            } else {
                this.mainHandler.getHandler().post(new Runnable() { // from class: com.posthog.android.internal.PostHogLifecycleObserverIntegration$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.remove();
                    }
                });
            }
        } catch (Throwable th) {
            this.config.getLogger().log("Failed to uninstall PostHogLifecycleObserverIntegration: " + th);
        }
    }
}
