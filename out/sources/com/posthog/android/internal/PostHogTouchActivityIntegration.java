package com.posthog.android.internal;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.android.PostHogAndroidConfig;
import com.posthog.internal.PostHogSessionManager;
import curtains.Curtains;
import curtains.DispatchState;
import curtains.OnRootViewsChangedListener;
import curtains.TouchEventInterceptor;
import curtains.WindowsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogTouchActivityIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/posthog/android/internal/PostHogTouchActivityIntegration;", "Lcom/posthog/PostHogIntegration;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "<init>", "(Lcom/posthog/android/PostHogAndroidConfig;)V", "touchInterceptor", "Lcurtains/TouchEventInterceptor;", "onRootViewsChangedListener", "Lcurtains/OnRootViewsChangedListener;", "install", "", "postHog", "Lcom/posthog/PostHogInterface;", "uninstall", "isSupported", "", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogTouchActivityIntegration implements PostHogIntegration {
    private static final Companion Companion = new Companion(null);
    private static volatile boolean integrationInstalled;
    private final PostHogAndroidConfig config;
    private final OnRootViewsChangedListener onRootViewsChangedListener;
    private final TouchEventInterceptor touchInterceptor;

    public PostHogTouchActivityIntegration(PostHogAndroidConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.touchInterceptor = new TouchEventInterceptor() { // from class: com.posthog.android.internal.PostHogTouchActivityIntegration$$ExternalSyntheticLambda0
            @Override // curtains.TouchEventInterceptor
            public final DispatchState intercept(MotionEvent motionEvent, Function1 function1) {
                return PostHogTouchActivityIntegration.touchInterceptor$lambda$0(this.f$0, motionEvent, function1);
            }
        };
        this.onRootViewsChangedListener = new OnRootViewsChangedListener() { // from class: com.posthog.android.internal.PostHogTouchActivityIntegration$$ExternalSyntheticLambda1
            @Override // curtains.OnRootViewsChangedListener
            public final void onRootViewsChanged(View view, boolean z) {
                PostHogTouchActivityIntegration.onRootViewsChangedListener$lambda$1(this.f$0, view, z);
            }
        };
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        PostHogIntegration.DefaultImpls.onRemoteConfig(this);
    }

    /* JADX INFO: compiled from: PostHogTouchActivityIntegration.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/posthog/android/internal/PostHogTouchActivityIntegration$Companion;", "", "<init>", "()V", "integrationInstalled", "", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DispatchState touchInterceptor$lambda$0(PostHogTouchActivityIntegration postHogTouchActivityIntegration, MotionEvent motionEvent, Function1 dispatch) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        Intrinsics.checkNotNullParameter(dispatch, "dispatch");
        try {
            PostHogSessionManager.INSTANCE.touchSession();
        } catch (Throwable th) {
            postHogTouchActivityIntegration.config.getLogger().log("PostHogTouchActivityIntegration touchSession failed: " + th + '.');
        }
        return (DispatchState) dispatch.invoke(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRootViewsChangedListener$lambda$1(PostHogTouchActivityIntegration postHogTouchActivityIntegration, View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Window phoneWindow = WindowsKt.getPhoneWindow(view);
            if (phoneWindow == null) {
                return;
            }
            if (z) {
                if (WindowsKt.getTouchEventInterceptors(phoneWindow).contains(postHogTouchActivityIntegration.touchInterceptor)) {
                    return;
                }
                WindowsKt.getTouchEventInterceptors(phoneWindow).add(postHogTouchActivityIntegration.touchInterceptor);
                return;
            }
            WindowsKt.getTouchEventInterceptors(phoneWindow).remove(postHogTouchActivityIntegration.touchInterceptor);
        } catch (Throwable th) {
            postHogTouchActivityIntegration.config.getLogger().log("PostHogTouchActivityIntegration root view changed failed: " + th + '.');
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void install(PostHogInterface postHog) {
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        if (integrationInstalled || !isSupported()) {
            return;
        }
        integrationInstalled = true;
        try {
            Iterator<T> it = Curtains.getRootViews().iterator();
            while (it.hasNext()) {
                Window phoneWindow = WindowsKt.getPhoneWindow((View) it.next());
                if (phoneWindow != null && !WindowsKt.getTouchEventInterceptors(phoneWindow).contains(this.touchInterceptor)) {
                    WindowsKt.getTouchEventInterceptors(phoneWindow).add(this.touchInterceptor);
                }
            }
            Curtains.getOnRootViewsChangedListeners().add(this.onRootViewsChangedListener);
        } catch (Throwable th) {
            this.config.getLogger().log("PostHogTouchActivityIntegration install failed: " + th + '.');
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        try {
            Curtains.getOnRootViewsChangedListeners().remove(this.onRootViewsChangedListener);
            Iterator<T> it = Curtains.getRootViews().iterator();
            while (it.hasNext()) {
                Window phoneWindow = WindowsKt.getPhoneWindow((View) it.next());
                if (phoneWindow != null) {
                    WindowsKt.getTouchEventInterceptors(phoneWindow).remove(this.touchInterceptor);
                }
            }
        } catch (Throwable th) {
            try {
                this.config.getLogger().log("PostHogTouchActivityIntegration uninstall failed: " + th + '.');
            } finally {
                integrationInstalled = false;
            }
        }
    }

    private final boolean isSupported() {
        return Build.VERSION.SDK_INT >= 26;
    }
}
