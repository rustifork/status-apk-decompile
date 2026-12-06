package com.posthog.android;

import com.posthog.PostHogConfig;
import com.posthog.PostHogEvent;
import com.posthog.android.replay.PostHogReplayQueue;
import com.posthog.android.replay.PostHogSessionReplayConfig;
import com.posthog.internal.EndpointSpec;
import com.posthog.internal.PostHogApi;
import com.posthog.internal.PostHogApiEndpoint;
import com.posthog.internal.PostHogQueue;
import com.posthog.internal.PostHogQueueInterface;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogAndroidConfig.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/posthog/android/PostHogAndroidConfig;", "Lcom/posthog/PostHogConfig;", "apiKey", "", DiagnosticsTracker.HOST_KEY, "captureApplicationLifecycleEvents", "", "captureDeepLinks", "captureScreenViews", "sessionReplayConfig", "Lcom/posthog/android/replay/PostHogSessionReplayConfig;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZLcom/posthog/android/replay/PostHogSessionReplayConfig;)V", "getCaptureApplicationLifecycleEvents", "()Z", "setCaptureApplicationLifecycleEvents", "(Z)V", "getCaptureDeepLinks", "setCaptureDeepLinks", "getCaptureScreenViews", "setCaptureScreenViews", "getSessionReplayConfig", "()Lcom/posthog/android/replay/PostHogSessionReplayConfig;", "setSessionReplayConfig", "(Lcom/posthog/android/replay/PostHogSessionReplayConfig;)V", "replayQueueHolder", "Lcom/posthog/android/replay/PostHogReplayQueue;", "getReplayQueueHolder$posthog_android_release", "()Lcom/posthog/android/replay/PostHogReplayQueue;", "setReplayQueueHolder$posthog_android_release", "(Lcom/posthog/android/replay/PostHogReplayQueue;)V", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class PostHogAndroidConfig extends PostHogConfig {
    private boolean captureApplicationLifecycleEvents;
    private boolean captureDeepLinks;
    private boolean captureScreenViews;
    private PostHogReplayQueue replayQueueHolder;
    private PostHogSessionReplayConfig sessionReplayConfig;

    /* JADX INFO: compiled from: PostHogAndroidConfig.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PostHogApiEndpoint.values().length];
            try {
                iArr[PostHogApiEndpoint.BATCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PostHogApiEndpoint.SNAPSHOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostHogAndroidConfig(String apiKey) {
        this(apiKey, null, false, false, false, null, 62, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostHogAndroidConfig(String apiKey, String host) {
        this(apiKey, host, false, false, false, null, 60, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(host, "host");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostHogAndroidConfig(String apiKey, String host, boolean z) {
        this(apiKey, host, z, false, false, null, 56, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(host, "host");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostHogAndroidConfig(String apiKey, String host, boolean z, boolean z2) {
        this(apiKey, host, z, z2, false, null, 48, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(host, "host");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostHogAndroidConfig(String apiKey, String host, boolean z, boolean z2, boolean z3) {
        this(apiKey, host, z, z2, z3, null, 32, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(host, "host");
    }

    public /* synthetic */ PostHogAndroidConfig(String str, String str2, boolean z, boolean z2, boolean z3, PostHogSessionReplayConfig postHogSessionReplayConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "https://us.i.posthog.com" : str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? true : z2, (i & 16) == 0 ? z3 : true, (i & 32) != 0 ? new PostHogSessionReplayConfig(false, false, false, null, false, 0L, 0L, null, 255, null) : postHogSessionReplayConfig);
    }

    public final boolean getCaptureApplicationLifecycleEvents() {
        return this.captureApplicationLifecycleEvents;
    }

    public final void setCaptureApplicationLifecycleEvents(boolean z) {
        this.captureApplicationLifecycleEvents = z;
    }

    public final boolean getCaptureDeepLinks() {
        return this.captureDeepLinks;
    }

    public final void setCaptureDeepLinks(boolean z) {
        this.captureDeepLinks = z;
    }

    public final boolean getCaptureScreenViews() {
        return this.captureScreenViews;
    }

    public final void setCaptureScreenViews(boolean z) {
        this.captureScreenViews = z;
    }

    public final PostHogSessionReplayConfig getSessionReplayConfig() {
        return this.sessionReplayConfig;
    }

    public final void setSessionReplayConfig(PostHogSessionReplayConfig postHogSessionReplayConfig) {
        Intrinsics.checkNotNullParameter(postHogSessionReplayConfig, "<set-?>");
        this.sessionReplayConfig = postHogSessionReplayConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostHogAndroidConfig(String apiKey, String host, boolean z, boolean z2, boolean z3, PostHogSessionReplayConfig sessionReplayConfig) {
        super(apiKey, host, false, false, false, 0, false, null, false, false, 0, 0, 0, 0, 0, null, null, false, null, null, false, null, false, null, null, null, null, new Function5() { // from class: com.posthog.android.PostHogAndroidConfig$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return PostHogAndroidConfig._init_$lambda$0((PostHogConfig) obj, (PostHogApi) obj2, (PostHogApiEndpoint) obj3, (String) obj4, (ExecutorService) obj5);
            }
        }, null, null, 939524092, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(sessionReplayConfig, "sessionReplayConfig");
        this.captureApplicationLifecycleEvents = z;
        this.captureDeepLinks = z2;
        this.captureScreenViews = z3;
        this.sessionReplayConfig = sessionReplayConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostHogQueueInterface _init_$lambda$0(PostHogConfig config, PostHogApi api, PostHogApiEndpoint endpoint, String str, ExecutorService executor) {
        EndpointSpec<PostHogEvent> endpointSpecBatch;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(executor, "executor");
        int i = WhenMappings.$EnumSwitchMapping$0[endpoint.ordinal()];
        if (i == 1) {
            endpointSpecBatch = EndpointSpec.INSTANCE.batch(config, api, str);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            endpointSpecBatch = EndpointSpec.INSTANCE.snapshot(config, api, str);
        }
        PostHogQueue postHogQueue = new PostHogQueue(config, endpointSpecBatch, executor);
        if (endpoint == PostHogApiEndpoint.SNAPSHOT) {
            PostHogReplayQueue postHogReplayQueue = new PostHogReplayQueue(config, postHogQueue, str, executor);
            PostHogAndroidConfig postHogAndroidConfig = config instanceof PostHogAndroidConfig ? (PostHogAndroidConfig) config : null;
            if (postHogAndroidConfig != null) {
                postHogAndroidConfig.replayQueueHolder = postHogReplayQueue;
            }
            return postHogReplayQueue;
        }
        return postHogQueue;
    }

    /* JADX INFO: renamed from: getReplayQueueHolder$posthog_android_release, reason: from getter */
    public final PostHogReplayQueue getReplayQueueHolder() {
        return this.replayQueueHolder;
    }

    public final void setReplayQueueHolder$posthog_android_release(PostHogReplayQueue postHogReplayQueue) {
        this.replayQueueHolder = postHogReplayQueue;
    }
}
