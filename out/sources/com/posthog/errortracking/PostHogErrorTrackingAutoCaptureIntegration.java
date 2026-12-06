package com.posthog.errortracking;

import com.posthog.PostHogConfig;
import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.internal.PostHogRemoteConfig;
import com.posthog.internal.errortracking.PostHogThrowable;
import com.posthog.internal.errortracking.UncaughtExceptionHandlerAdapter;
import java.lang.Thread;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogErrorTrackingAutoCaptureIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/posthog/errortracking/PostHogErrorTrackingAutoCaptureIntegration;", "Lcom/posthog/PostHogIntegration;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "adapterExceptionHandler", "Lcom/posthog/internal/errortracking/UncaughtExceptionHandlerAdapter;", "(Lcom/posthog/PostHogConfig;Lcom/posthog/internal/errortracking/UncaughtExceptionHandlerAdapter;)V", "defaultExceptionHandler", "postHog", "Lcom/posthog/PostHogInterface;", "install", "", "installHandler", "uninstall", "onRemoteConfig", "uncaughtException", "thread", "Ljava/lang/Thread;", "throwable", "", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogErrorTrackingAutoCaptureIntegration implements PostHogIntegration, Thread.UncaughtExceptionHandler {
    private static final Companion Companion = new Companion(null);
    private static volatile boolean integrationInstalled;
    private final UncaughtExceptionHandlerAdapter adapterExceptionHandler;
    private final PostHogConfig config;
    private Thread.UncaughtExceptionHandler defaultExceptionHandler;
    private PostHogInterface postHog;

    public PostHogErrorTrackingAutoCaptureIntegration(PostHogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.adapterExceptionHandler = UncaughtExceptionHandlerAdapter.Adapter.INSTANCE.getInstance();
    }

    public PostHogErrorTrackingAutoCaptureIntegration(PostHogConfig config, UncaughtExceptionHandlerAdapter adapterExceptionHandler) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(adapterExceptionHandler, "adapterExceptionHandler");
        this.config = config;
        this.adapterExceptionHandler = adapterExceptionHandler;
    }

    /* JADX INFO: compiled from: PostHogErrorTrackingAutoCaptureIntegration.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/posthog/errortracking/PostHogErrorTrackingAutoCaptureIntegration$Companion;", "", "<init>", "()V", "integrationInstalled", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void install(PostHogInterface postHog) {
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        this.postHog = postHog;
        if (integrationInstalled) {
            return;
        }
        PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
        if (remoteConfigHolder != null ? remoteConfigHolder.isAutocaptureExceptionsEnabled() : false) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = this.adapterExceptionHandler.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                if (defaultUncaughtExceptionHandler instanceof PostHogErrorTrackingAutoCaptureIntegration) {
                    return;
                }
                this.defaultExceptionHandler = defaultUncaughtExceptionHandler;
                installHandler();
                return;
            }
            this.defaultExceptionHandler = null;
            installHandler();
        }
    }

    private final void installHandler() {
        this.adapterExceptionHandler.setDefaultUncaughtExceptionHandler(this);
        integrationInstalled = true;
        this.config.getLogger().log("Exception autocapture is enabled.");
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        if (integrationInstalled) {
            this.adapterExceptionHandler.setDefaultUncaughtExceptionHandler(this.defaultExceptionHandler);
            integrationInstalled = false;
            this.config.getLogger().log("Exception autocapture is disabled.");
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
        if (remoteConfigHolder != null ? remoteConfigHolder.isAutocaptureExceptionsEnabled() : false) {
            PostHogInterface postHogInterface = this.postHog;
            if (postHogInterface != null) {
                install(postHogInterface);
                return;
            }
            return;
        }
        uninstall();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable throwable) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        PostHogInterface postHogInterface = this.postHog;
        if (postHogInterface != null) {
            PostHogInterface.DefaultImpls.captureException$default(postHogInterface, new PostHogThrowable(throwable, thread), null, 2, null);
            postHogInterface.flush();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.defaultExceptionHandler;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, throwable);
        }
    }
}
