package com.posthog;

import com.posthog.PostHogStatelessInterface;
import com.posthog.errortracking.PostHogErrorTrackingConfig;
import com.posthog.internal.EvaluationReason;
import com.posthog.internal.FeatureFlag;
import com.posthog.internal.PostHogApi;
import com.posthog.internal.PostHogApiEndpoint;
import com.posthog.internal.PostHogContext;
import com.posthog.internal.PostHogDateProvider;
import com.posthog.internal.PostHogFeatureFlagCalledCache;
import com.posthog.internal.PostHogFeatureFlagsInterface;
import com.posthog.internal.PostHogLogger;
import com.posthog.internal.PostHogMemoryPreferences;
import com.posthog.internal.PostHogNoOpLogger;
import com.posthog.internal.PostHogPreferences;
import com.posthog.internal.PostHogPrintLogger;
import com.posthog.internal.PostHogQueueInterface;
import com.posthog.internal.PostHogThreadFactory;
import com.posthog.internal.errortracking.ThrowableCoercer;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogStateless.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0016\u0018\u0000 e2\u00020\u0001:\u0001eB\u001d\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010.\u001a\u00020/\"\b\b\u0000\u00100*\u00020\u00162\u0006\u0010\u0015\u001a\u0002H0H\u0016¢\u0006\u0002\u00101J\b\u00102\u001a\u00020%H\u0004J\b\u00103\u001a\u00020/H\u0016Jv\u00104\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e052\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u0001052\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u0001052\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u0001052\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u0001052\b\b\u0002\u0010;\u001a\u00020\bH\u0002J,\u0010<\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u0001052\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u000105H\u0004Jz\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u0002062\u0006\u0010@\u001a\u0002062\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u0001052\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u0001052\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u0001052\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u0001052\b\u0010A\u001a\u0004\u0018\u00010BH\u0016J:\u0010C\u001a\u0004\u0018\u00010\u001f2\u0006\u0010?\u001a\u0002062\u0006\u0010@\u001a\u0002062\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e0D2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010BH\u0004J\b\u0010E\u001a\u00020/H\u0016J\b\u0010F\u001a\u00020/H\u0016J\b\u0010G\u001a\u00020\bH\u0016J\u0018\u0010H\u001a\u00020/2\u0006\u0010@\u001a\u0002062\u0006\u0010I\u001a\u000206H\u0016J<\u0010J\u001a\u00020/2\u0006\u0010@\u001a\u0002062\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u0001052\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u000105H\u0016J6\u0010K\u001a\u00020/2\u0006\u0010@\u001a\u0002062\u0006\u0010L\u001a\u0002062\u0006\u0010M\u001a\u0002062\u0014\u0010N\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u000105H\u0016Jr\u0010O\u001a\u00020\b2\u0006\u0010@\u001a\u0002062\u0006\u0010M\u001a\u0002062\u0006\u0010P\u001a\u00020\b2\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u0001052\u0016\u0010Q\u001a\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001052\"\u0010N\u001a\u001e\u0012\u0004\u0012\u000206\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e05\u0018\u000105H\u0016J\u008b\u0001\u0010R\u001a\u00020/2\u0006\u0010@\u001a\u0002062\u0006\u0010M\u001a\u0002062\b\u0010S\u001a\u0004\u0018\u00010\u000e2\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u0001052\u0018\b\u0002\u0010Q\u001a\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001052$\b\u0002\u0010N\u001a\u001e\u0012\u0004\u0012\u000206\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e05\u0018\u0001052\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010UJN\u0010V\u001a\u00020/2\u0006\u0010@\u001a\u0002062\u0006\u0010M\u001a\u0002062\b\u0010S\u001a\u0004\u0018\u00010\u000e2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e052\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u000105H\u0005Jv\u0010W\u001a\u0004\u0018\u00010\u000e2\u0006\u0010@\u001a\u0002062\u0006\u0010M\u001a\u0002062\b\u0010P\u001a\u0004\u0018\u00010\u000e2\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u0001052\u0016\u0010Q\u001a\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001052\"\u0010N\u001a\u001e\u0012\u0004\u0012\u000206\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e05\u0018\u000105H\u0016Jv\u0010X\u001a\u0004\u0018\u00010\u000e2\u0006\u0010@\u001a\u0002062\u0006\u0010M\u001a\u0002062\b\u0010P\u001a\u0004\u0018\u00010\u000e2\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u0001052\u0016\u0010Q\u001a\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001052\"\u0010N\u001a\u001e\u0012\u0004\u0012\u000206\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e05\u0018\u000105H\u0016J{\u0010Y\u001a\u0004\u0018\u00010Z2\u0006\u0010@\u001a\u0002062\u0006\u0010M\u001a\u0002062\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u0001052\u0016\u0010Q\u001a\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001052\"\u0010N\u001a\u001e\u0012\u0004\u0012\u000206\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\u000e05\u0018\u0001052\b\u0010T\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010[J\b\u0010\\\u001a\u00020/H\u0016J\b\u0010]\u001a\u00020\bH\u0004J\u0010\u0010^\u001a\u00020/2\u0006\u0010_\u001a\u00020\bH\u0016J\u0019\u0010`\u001a\u0004\u0018\u0001H0\"\b\b\u0000\u00100*\u00020\u0016H\u0014¢\u0006\u0002\u0010aJ0\u0010b\u001a\u00020/2\u0006\u0010c\u001a\u00020d2\b\u0010@\u001a\u0004\u0018\u0001062\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000e\u0018\u000105H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020+X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006f"}, d2 = {"Lcom/posthog/PostHogStateless;", "Lcom/posthog/PostHogStatelessInterface;", "queueExecutor", "Ljava/util/concurrent/ExecutorService;", "featureFlagsExecutor", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "setupLock", "", "getSetupLock", "()Ljava/lang/Object;", "optOutLock", "getOptOutLock", "featureFlagsCalled", "Lcom/posthog/internal/PostHogFeatureFlagCalledCache;", "config", "Lcom/posthog/PostHogConfig;", "featureFlags", "Lcom/posthog/internal/PostHogFeatureFlagsInterface;", "getFeatureFlags", "()Lcom/posthog/internal/PostHogFeatureFlagsInterface;", "setFeatureFlags", "(Lcom/posthog/internal/PostHogFeatureFlagsInterface;)V", "queue", "Lcom/posthog/internal/PostHogQueueInterface;", "Lcom/posthog/PostHogEvent;", "getQueue", "()Lcom/posthog/internal/PostHogQueueInterface;", "setQueue", "(Lcom/posthog/internal/PostHogQueueInterface;)V", "memoryPreferences", "Lcom/posthog/internal/PostHogPreferences;", "getMemoryPreferences", "()Lcom/posthog/internal/PostHogPreferences;", "setMemoryPreferences", "(Lcom/posthog/internal/PostHogPreferences;)V", "throwableCoercer", "Lcom/posthog/internal/errortracking/ThrowableCoercer;", "getThrowableCoercer", "()Lcom/posthog/internal/errortracking/ThrowableCoercer;", "setup", "", "T", "(Lcom/posthog/PostHogConfig;)V", "getPreferences", "close", "buildProperties", "", "", DiagnosticsEntry.PROPERTIES_KEY, "userProperties", "userPropertiesSetOnce", "groups", "appendGroups", "mergeGroups", "givenGroups", "captureStateless", "event", "distinctId", "timestamp", "Ljava/util/Date;", "buildEvent", "", "optIn", "optOut", "isOptOut", "aliasStateless", "alias", "identify", "groupStateless", "type", "key", "groupProperties", "isFeatureEnabledStateless", "defaultValue", "personProperties", "sendFeatureFlagCalled", "value", "sendFeatureFlagEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;)V", "captureFeatureFlagCalledEvent", "getFeatureFlagStateless", "getFeatureFlagPayloadStateless", "getFeatureFlagResultStateless", "Lcom/posthog/FeatureFlagResult;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;)Lcom/posthog/FeatureFlagResult;", "flush", "isEnabled", "debug", "enable", "getConfig", "()Lcom/posthog/PostHogConfig;", "captureExceptionStateless", "throwable", "", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class PostHogStateless implements PostHogStatelessInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String GROUP_IDENTIFY = "$groupidentify";
    private static final Set<String> apiKeys;
    private static PostHogStatelessInterface defaultSharedInstance;
    private static PostHogStatelessInterface shared;
    protected PostHogConfig config;
    private volatile boolean enabled;
    private PostHogFeatureFlagsInterface featureFlags;
    private PostHogFeatureFlagCalledCache featureFlagsCalled;
    private final ExecutorService featureFlagsExecutor;
    private PostHogPreferences memoryPreferences;
    private final Object optOutLock;
    private PostHogQueueInterface<PostHogEvent> queue;
    private final ExecutorService queueExecutor;
    private final Object setupLock;
    private final ThrowableCoercer throwableCoercer;

    /* JADX WARN: Multi-variable type inference failed */
    protected PostHogStateless() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    protected final void captureFeatureFlagCalledEvent(String distinctId, String key, Object obj, Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(properties, "properties");
        captureFeatureFlagCalledEvent$default(this, distinctId, key, obj, properties, null, 16, null);
    }

    protected PostHogStateless(ExecutorService queueExecutor, ExecutorService featureFlagsExecutor) {
        Intrinsics.checkNotNullParameter(queueExecutor, "queueExecutor");
        Intrinsics.checkNotNullParameter(featureFlagsExecutor, "featureFlagsExecutor");
        this.queueExecutor = queueExecutor;
        this.featureFlagsExecutor = featureFlagsExecutor;
        this.setupLock = new Object();
        this.optOutLock = new Object();
        this.memoryPreferences = new PostHogMemoryPreferences();
        this.throwableCoercer = new ThrowableCoercer();
    }

    public /* synthetic */ PostHogStateless(ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Executors.newSingleThreadScheduledExecutor(new PostHogThreadFactory("PostHogQueueThread")) : scheduledExecutorService, (i & 2) != 0 ? Executors.newSingleThreadScheduledExecutor(new PostHogThreadFactory("PostHogFeatureFlagsThread")) : scheduledExecutorService2);
    }

    protected final boolean getEnabled() {
        return this.enabled;
    }

    protected final void setEnabled(boolean z) {
        this.enabled = z;
    }

    protected final Object getSetupLock() {
        return this.setupLock;
    }

    protected final Object getOptOutLock() {
        return this.optOutLock;
    }

    protected final PostHogFeatureFlagsInterface getFeatureFlags() {
        return this.featureFlags;
    }

    protected final void setFeatureFlags(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface) {
        this.featureFlags = postHogFeatureFlagsInterface;
    }

    protected final PostHogQueueInterface<PostHogEvent> getQueue() {
        return this.queue;
    }

    protected final void setQueue(PostHogQueueInterface<PostHogEvent> postHogQueueInterface) {
        this.queue = postHogQueueInterface;
    }

    protected final PostHogPreferences getMemoryPreferences() {
        return this.memoryPreferences;
    }

    protected final void setMemoryPreferences(PostHogPreferences postHogPreferences) {
        Intrinsics.checkNotNullParameter(postHogPreferences, "<set-?>");
        this.memoryPreferences = postHogPreferences;
    }

    protected final ThrowableCoercer getThrowableCoercer() {
        return this.throwableCoercer;
    }

    @Override // com.posthog.PostHogCoreInterface
    public <T extends PostHogConfig> void setup(T config) {
        T t;
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this.setupLock) {
            try {
            } catch (Throwable th) {
                th = th;
                t = config;
            }
            if (this.enabled) {
                config.getLogger().log("Setup called despite already being setup!");
                return;
            }
            config.setLogger(config.getLogger() instanceof PostHogNoOpLogger ? new PostHogPrintLogger(config) : config.getLogger());
            if (config.getApiKey().length() == 0) {
                config.getLogger().log("PostHog SDK is disabled because the API key is required and was empty after trimming whitespace.");
                return;
            }
            if (!apiKeys.add(config.getApiKey())) {
                config.getLogger().log("API Key: " + config.getApiKey() + " already has a PostHog instance.");
            }
            config.setCachePreferences(this.memoryPreferences);
            PostHogApi postHogApi = new PostHogApi(config);
            t = config;
            try {
                PostHogQueueInterface<PostHogEvent> postHogQueueInterfaceInvoke = config.getQueueProvider().invoke(t, postHogApi, PostHogApiEndpoint.BATCH, config.getStoragePrefix(), this.queueExecutor);
                PostHogFeatureFlagsInterface postHogFeatureFlagsInterfaceInvoke = t.getRemoteConfigProvider().invoke(t, postHogApi, this.featureFlagsExecutor, null, null, null);
                Object value = getPreferences().getValue("opt-out", Boolean.valueOf(t.getOptOut()));
                Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                if (bool != null) {
                    bool.booleanValue();
                    t.setOptOut(bool.booleanValue());
                }
                this.config = t;
                this.queue = postHogQueueInterfaceInvoke;
                this.featureFlags = postHogFeatureFlagsInterfaceInvoke;
                this.featureFlagsCalled = new PostHogFeatureFlagCalledCache(t.getFeatureFlagCalledCacheSize());
                this.enabled = true;
                postHogQueueInterfaceInvoke.start();
            } catch (Throwable th2) {
                th = th2;
                t.getLogger().log("Setup failed: " + th + '.');
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    protected final PostHogPreferences getPreferences() {
        PostHogPreferences cachePreferences;
        PostHogConfig postHogConfig = this.config;
        return (postHogConfig == null || (cachePreferences = postHogConfig.getCachePreferences()) == null) ? this.memoryPreferences : cachePreferences;
    }

    @Override // com.posthog.PostHogCoreInterface
    public void close() {
        PostHogLogger logger;
        synchronized (this.setupLock) {
            try {
            } catch (Throwable th) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null && (logger = postHogConfig.getLogger()) != null) {
                    logger.log("Close failed: " + th + '.');
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (isEnabled()) {
                this.enabled = false;
                PostHogConfig postHogConfig2 = this.config;
                if (postHogConfig2 != null) {
                    apiKeys.remove(postHogConfig2.getApiKey());
                    for (PostHogIntegration postHogIntegration : postHogConfig2.getIntegrations()) {
                        try {
                            postHogIntegration.uninstall();
                        } catch (Throwable th2) {
                            postHogConfig2.getLogger().log("Integration " + postHogIntegration.getClass().getName() + " failed to uninstall: " + th2 + '.');
                        }
                    }
                }
                PostHogQueueInterface<PostHogEvent> postHogQueueInterface = this.queue;
                if (postHogQueueInterface != null) {
                    postHogQueueInterface.stop();
                }
                PostHogFeatureFlagsInterface postHogFeatureFlagsInterface = this.featureFlags;
                if (postHogFeatureFlagsInterface != null) {
                    postHogFeatureFlagsInterface.shutDown();
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    static /* synthetic */ Map buildProperties$default(PostHogStateless postHogStateless, Map map, Map map2, Map map3, Map map4, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildProperties");
        }
        if ((i & 16) != 0) {
            z = true;
        }
        return postHogStateless.buildProperties(map, map2, map3, map4, z);
    }

    private final Map<String, Object> buildProperties(Map<String, ? extends Object> properties, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, boolean appendGroups) {
        PostHogContext context;
        Map<String, Object> sdkInfo;
        Map<String, String> mapMergeGroups;
        PostHogFeatureFlagsInterface postHogFeatureFlagsInterface;
        Map featureFlags$default;
        PostHogContext context2;
        Map<String, Object> dynamicContext;
        PostHogContext context3;
        Map<String, Object> staticContext;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> all = getPreferences().getAll();
        if (!all.isEmpty()) {
            linkedHashMap.putAll(all);
        }
        PostHogConfig postHogConfig = this.config;
        if (postHogConfig != null && (context3 = postHogConfig.getContext()) != null && (staticContext = context3.getStaticContext()) != null) {
            linkedHashMap.putAll(staticContext);
        }
        PostHogConfig postHogConfig2 = this.config;
        if (postHogConfig2 != null && (context2 = postHogConfig2.getContext()) != null && (dynamicContext = context2.getDynamicContext()) != null) {
            linkedHashMap.putAll(dynamicContext);
        }
        PostHogConfig postHogConfig3 = this.config;
        if (postHogConfig3 != null && postHogConfig3.getSendFeatureFlagEvent() && (postHogFeatureFlagsInterface = this.featureFlags) != null && (featureFlags$default = PostHogFeatureFlagsInterface.DefaultImpls.getFeatureFlags$default(postHogFeatureFlagsInterface, null, null, null, null, 15, null)) != null && !featureFlags$default.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : featureFlags$default.entrySet()) {
                linkedHashMap.put("$feature/" + ((String) entry.getKey()), entry.getValue());
                Object value = entry.getValue();
                Boolean bool = value instanceof Boolean ? (Boolean) value : null;
                if (bool != null ? bool.booleanValue() : true) {
                    arrayList.add(entry.getKey());
                }
            }
            linkedHashMap.put("$active_feature_flags", arrayList);
        }
        if (userProperties != null) {
            linkedHashMap.put("$set", userProperties);
        }
        if (userPropertiesSetOnce != null) {
            linkedHashMap.put("$set_once", userPropertiesSetOnce);
        }
        if (appendGroups && (mapMergeGroups = mergeGroups(groups)) != null) {
            linkedHashMap.put("$groups", mapMergeGroups);
        }
        PostHogConfig postHogConfig4 = this.config;
        if (postHogConfig4 != null && (context = postHogConfig4.getContext()) != null && (sdkInfo = context.getSdkInfo()) != null) {
            linkedHashMap.putAll(sdkInfo);
        }
        if (properties != null) {
            linkedHashMap.putAll(properties);
        }
        return linkedHashMap;
    }

    protected final Map<String, String> mergeGroups(Map<String, String> givenGroups) {
        Object value$default = PostHogPreferences.DefaultImpls.getValue$default(getPreferences(), "groups", null, 2, null);
        Map map = value$default instanceof Map ? (Map) value$default : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (givenGroups != null) {
            linkedHashMap.putAll(givenGroups);
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    @Override // com.posthog.PostHogStatelessInterface
    public void captureStateless(String event, String distinctId, Map<String, ? extends Object> properties, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, Date timestamp) {
        PostHogLogger logger;
        PostHogLogger logger2;
        PostHogLogger logger3;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        try {
            if (isEnabled()) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null && postHogConfig.getOptOut()) {
                    PostHogConfig postHogConfig2 = this.config;
                    if (postHogConfig2 == null || (logger3 = postHogConfig2.getLogger()) == null) {
                        return;
                    }
                    logger3.log("PostHog is in OptOut state.");
                    return;
                }
                PostHogEvent postHogEventBuildEvent = buildEvent(event, distinctId, MapsKt.toMutableMap(buildProperties(properties, userProperties, userPropertiesSetOnce, groups, !Intrinsics.areEqual(event, GROUP_IDENTIFY))), timestamp);
                if (postHogEventBuildEvent == null) {
                    String str = "PostHog event " + event + " was dropped";
                    if (PostHogEventName.INSTANCE.isUnsafeEditable(event)) {
                        str = str + ". This can cause unexpected behavior.";
                    }
                    PostHogConfig postHogConfig3 = this.config;
                    if (postHogConfig3 == null || (logger2 = postHogConfig3.getLogger()) == null) {
                        return;
                    }
                    logger2.log(str);
                    return;
                }
                PostHogQueueInterface<PostHogEvent> postHogQueueInterface = this.queue;
                if (postHogQueueInterface != null) {
                    postHogQueueInterface.add(postHogEventBuildEvent);
                }
            }
        } catch (Throwable th) {
            PostHogConfig postHogConfig4 = this.config;
            if (postHogConfig4 == null || (logger = postHogConfig4.getLogger()) == null) {
                return;
            }
            logger.log("Capture failed: " + th + '.');
        }
    }

    public static /* synthetic */ PostHogEvent buildEvent$default(PostHogStateless postHogStateless, String str, String str2, Map map, Date date, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildEvent");
        }
        if ((i & 8) != 0) {
            date = null;
        }
        return postHogStateless.buildEvent(str, str2, map, date);
    }

    protected final PostHogEvent buildEvent(String event, String distinctId, Map<String, Object> properties, Date timestamp) {
        Date date;
        List<PostHogBeforeSend> listEmptyList;
        PostHogLogger logger;
        PostHogLogger logger2;
        PostHogDateProvider dateProvider;
        PostHogPropertiesSanitizer propertiesSanitizer;
        Map<String, Object> mapSanitize;
        Map<String, Object> mutableMap;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(properties, "properties");
        PostHogConfig postHogConfig = this.config;
        Map<String, Object> map = (postHogConfig == null || (propertiesSanitizer = postHogConfig.getPropertiesSanitizer()) == null || (mapSanitize = propertiesSanitizer.sanitize(properties)) == null || (mutableMap = MapsKt.toMutableMap(mapSanitize)) == null) ? properties : mutableMap;
        if (timestamp == null) {
            PostHogConfig postHogConfig2 = this.config;
            Date dateCurrentDate = (postHogConfig2 == null || (dateProvider = postHogConfig2.getDateProvider()) == null) ? null : dateProvider.currentDate();
            if (dateCurrentDate == null) {
                dateCurrentDate = new Date();
            }
            date = dateCurrentDate;
        } else {
            date = timestamp;
        }
        PostHogEvent postHogEvent = new PostHogEvent(event, distinctId, map, date, null, null, null, null, null, 496, null);
        PostHogConfig postHogConfig3 = this.config;
        if (postHogConfig3 == null || (listEmptyList = postHogConfig3.getBeforeSendList()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator<PostHogBeforeSend> it = listEmptyList.iterator();
        PostHogEvent postHogEventRun = postHogEvent;
        while (it.hasNext()) {
            try {
                postHogEventRun = it.next().run(postHogEvent);
                if (postHogEventRun == null) {
                    PostHogConfig postHogConfig4 = this.config;
                    if (postHogConfig4 != null && (logger2 = postHogConfig4.getLogger()) != null) {
                        logger2.log("Event " + event + " was rejected in beforeSend function");
                    }
                    return null;
                }
            } catch (Throwable th) {
                PostHogConfig postHogConfig5 = this.config;
                if (postHogConfig5 != null && (logger = postHogConfig5.getLogger()) != null) {
                    logger.log("Error in beforeSend function: " + th);
                }
                return null;
            }
        }
        return postHogEventRun;
    }

    @Override // com.posthog.PostHogCoreInterface
    public void optIn() {
        if (isEnabled()) {
            synchronized (this.optOutLock) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null) {
                    postHogConfig.setOptOut(false);
                }
                getPreferences().setValue("opt-out", false);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.posthog.PostHogCoreInterface
    public void optOut() {
        if (isEnabled()) {
            synchronized (this.optOutLock) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig != null) {
                    postHogConfig.setOptOut(true);
                }
                getPreferences().setValue("opt-out", true);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.posthog.PostHogCoreInterface
    public boolean isOptOut() {
        PostHogConfig postHogConfig;
        if (isEnabled() && (postHogConfig = this.config) != null) {
            return postHogConfig.getOptOut();
        }
        return true;
    }

    @Override // com.posthog.PostHogStatelessInterface
    public void aliasStateless(String distinctId, String alias) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(alias, "alias");
        if (isEnabled()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("alias", alias);
            PostHogStatelessInterface.DefaultImpls.captureStateless$default(this, "$create_alias", distinctId, linkedHashMap, null, null, null, null, 120, null);
        }
    }

    @Override // com.posthog.PostHogCoreInterface
    public void identify(String distinctId, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce) {
        PostHogLogger logger;
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        if (isEnabled()) {
            if (StringsKt.isBlank(distinctId)) {
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig == null || (logger = postHogConfig.getLogger()) == null) {
                    return;
                }
                logger.log("identify call not allowed, distinctId is invalid: " + distinctId + '.');
                return;
            }
            PostHogStatelessInterface.DefaultImpls.captureStateless$default(this, "$identify", distinctId, new LinkedHashMap(), userProperties, userPropertiesSetOnce, null, null, 96, null);
        }
    }

    @Override // com.posthog.PostHogStatelessInterface
    public void groupStateless(String distinctId, String type, String key, Map<String, ? extends Object> groupProperties) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        if (isEnabled()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("$group_type", type);
            linkedHashMap.put("$group_key", key);
            if (groupProperties != null) {
                linkedHashMap.put("$group_set", groupProperties);
            }
            PostHogStatelessInterface.DefaultImpls.captureStateless$default(this, GROUP_IDENTIFY, distinctId, linkedHashMap, null, null, null, null, 120, null);
        }
    }

    @Override // com.posthog.PostHogStatelessInterface
    public boolean isFeatureEnabledStateless(String distinctId, String key, boolean defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(key, "key");
        Object featureFlagStateless = getFeatureFlagStateless(distinctId, key, Boolean.valueOf(defaultValue), groups, personProperties, groupProperties);
        if (featureFlagStateless instanceof Boolean) {
            return ((Boolean) featureFlagStateless).booleanValue();
        }
        return (featureFlagStateless instanceof String) && ((CharSequence) featureFlagStateless).length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void sendFeatureFlagCalled$default(PostHogStateless postHogStateless, String str, String str2, Object obj, Map map, Map map2, Map map3, Boolean bool, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendFeatureFlagCalled");
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            map3 = null;
        }
        if ((i & 64) != 0) {
            bool = null;
        }
        postHogStateless.sendFeatureFlagCalled(str, str2, obj, map, map2, map3, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:3:0x0002 A[PHI: r15
      0x0002: PHI (r15v10 'sendFeatureFlagEvent' java.lang.Boolean) = (r15v0 'sendFeatureFlagEvent' java.lang.Boolean), (r15v3 'sendFeatureFlagEvent' java.lang.Boolean) binds: [B:2:0x0000, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void sendFeatureFlagCalled(String distinctId, String key, Object value, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties, Boolean sendFeatureFlagEvent) {
        boolean zBooleanValue;
        String str;
        Map<String, ? extends Object> map;
        Map<String, ? extends Map<String, ? extends Object>> map2;
        String str2;
        Map<String, String> map3;
        FeatureFlag featureFlagDetails;
        String description;
        Long evaluatedAt;
        String requestId;
        if (sendFeatureFlagEvent == null) {
            PostHogConfig postHogConfig = this.config;
            sendFeatureFlagEvent = postHogConfig != null ? Boolean.valueOf(postHogConfig.getSendFeatureFlagEvent()) : null;
            zBooleanValue = sendFeatureFlagEvent != null ? sendFeatureFlagEvent.booleanValue() : true;
        }
        if (zBooleanValue) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            PostHogFeatureFlagsInterface postHogFeatureFlagsInterface = this.featureFlags;
            if (postHogFeatureFlagsInterface != null && (requestId = postHogFeatureFlagsInterface.getRequestId(distinctId, groups, personProperties, groupProperties)) != null) {
                linkedHashMap.put("$feature_flag_request_id", requestId);
            }
            PostHogFeatureFlagsInterface postHogFeatureFlagsInterface2 = this.featureFlags;
            if (postHogFeatureFlagsInterface2 != null && (evaluatedAt = postHogFeatureFlagsInterface2.getEvaluatedAt(distinctId, groups, personProperties, groupProperties)) != null) {
                linkedHashMap.put("$feature_flag_evaluated_at", Long.valueOf(evaluatedAt.longValue()));
            }
            PostHogFeatureFlagsInterface postHogFeatureFlagsInterface3 = this.featureFlags;
            if (postHogFeatureFlagsInterface3 != null) {
                String featureFlagError = postHogFeatureFlagsInterface3.getFeatureFlagError(key, distinctId, groups, personProperties, groupProperties);
                str = key;
                str2 = distinctId;
                map3 = groups;
                map = personProperties;
                map2 = groupProperties;
                if (featureFlagError != null) {
                    linkedHashMap.put("$feature_flag_error", featureFlagError);
                }
            } else {
                str = key;
                map = personProperties;
                map2 = groupProperties;
                str2 = distinctId;
                map3 = groups;
            }
            PostHogFeatureFlagsInterface postHogFeatureFlagsInterface4 = this.featureFlags;
            if (postHogFeatureFlagsInterface4 != null && (featureFlagDetails = postHogFeatureFlagsInterface4.getFeatureFlagDetails(str, str2, map3, map, map2)) != null) {
                linkedHashMap.put("$feature_flag_id", Integer.valueOf(featureFlagDetails.getMetadata().getId()));
                linkedHashMap.put("$feature_flag_version", Integer.valueOf(featureFlagDetails.getMetadata().getVersion()));
                EvaluationReason reason = featureFlagDetails.getReason();
                if (reason != null && (description = reason.getDescription()) != null) {
                    linkedHashMap.put("$feature_flag_reason", description);
                }
            }
            captureFeatureFlagCalledEvent(str2, str, value, linkedHashMap, map3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void captureFeatureFlagCalledEvent$default(PostHogStateless postHogStateless, String str, String str2, Object obj, Map map, Map map2, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureFeatureFlagCalledEvent");
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        postHogStateless.captureFeatureFlagCalledEvent(str, str2, obj, map, map2);
    }

    protected final void captureFeatureFlagCalledEvent(String distinctId, String key, Object value, Map<String, ? extends Object> properties, Map<String, String> groups) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(properties, "properties");
        PostHogFeatureFlagCalledCache postHogFeatureFlagCalledCache = this.featureFlagsCalled;
        if (postHogFeatureFlagCalledCache != null ? postHogFeatureFlagCalledCache.add(distinctId, key, value, groups) : false) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(properties);
            linkedHashMap.put("$feature_flag", key);
            linkedHashMap.put("$feature_flag_response", value == null ? "" : value);
            PostHogStatelessInterface.DefaultImpls.captureStateless$default(this, PostHogEventName.FEATURE_FLAG_CALLED.getEvent(), distinctId, linkedHashMap, null, null, groups, null, 88, null);
        }
    }

    @Override // com.posthog.PostHogStatelessInterface
    public Object getFeatureFlagStateless(String distinctId, String key, Object defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        Object value;
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!isEnabled()) {
            return defaultValue;
        }
        PostHogFeatureFlagsInterface postHogFeatureFlagsInterface = this.featureFlags;
        FeatureFlagResult featureFlagResult = postHogFeatureFlagsInterface != null ? postHogFeatureFlagsInterface.getFeatureFlagResult(key, distinctId, groups, personProperties, groupProperties) : null;
        Object obj = (featureFlagResult == null || (value = featureFlagResult.getValue()) == null) ? defaultValue : value;
        sendFeatureFlagCalled$default(this, distinctId, key, obj, groups, personProperties, groupProperties, null, 64, null);
        return obj;
    }

    @Override // com.posthog.PostHogStatelessInterface
    public Object getFeatureFlagPayloadStateless(String distinctId, String key, Object defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
        FeatureFlagResult featureFlagResultStateless;
        Object payload;
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(key, "key");
        return (!isEnabled() || (featureFlagResultStateless = getFeatureFlagResultStateless(distinctId, key, groups, personProperties, groupProperties, false)) == null || (payload = featureFlagResultStateless.getPayload()) == null) ? defaultValue : payload;
    }

    @Override // com.posthog.PostHogStatelessInterface
    public FeatureFlagResult getFeatureFlagResultStateless(String distinctId, String key, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties, Boolean sendFeatureFlagEvent) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!isEnabled()) {
            return null;
        }
        PostHogFeatureFlagsInterface postHogFeatureFlagsInterface = this.featureFlags;
        FeatureFlagResult featureFlagResult = postHogFeatureFlagsInterface != null ? postHogFeatureFlagsInterface.getFeatureFlagResult(key, distinctId, groups, personProperties, groupProperties) : null;
        sendFeatureFlagCalled(distinctId, key, featureFlagResult != null ? featureFlagResult.getValue() : null, groups, personProperties, groupProperties, sendFeatureFlagEvent);
        return featureFlagResult;
    }

    @Override // com.posthog.PostHogCoreInterface
    public void flush() {
        PostHogQueueInterface<PostHogEvent> postHogQueueInterface;
        if (isEnabled() && (postHogQueueInterface = this.queue) != null) {
            postHogQueueInterface.flush();
        }
    }

    protected final boolean isEnabled() {
        PostHogConfig postHogConfig;
        PostHogLogger logger;
        if (!this.enabled && (postHogConfig = this.config) != null && (logger = postHogConfig.getLogger()) != null) {
            logger.log("Setup isn't called.");
        }
        return this.enabled;
    }

    @Override // com.posthog.PostHogCoreInterface
    public void debug(boolean enable) {
        PostHogConfig postHogConfig;
        if (isEnabled() && (postHogConfig = this.config) != null) {
            postHogConfig.setDebug(enable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T extends PostHogConfig> T getConfig() {
        T t = (T) this.config;
        if (t instanceof PostHogConfig) {
            return t;
        }
        return null;
    }

    @Override // com.posthog.PostHogStatelessInterface
    public void captureExceptionStateless(Throwable throwable, String distinctId, Map<String, ? extends Object> properties) {
        PostHogLogger logger;
        List<String> listEmptyList;
        String string;
        PostHogErrorTrackingConfig errorTrackingConfig;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (isEnabled()) {
            try {
                ThrowableCoercer throwableCoercer = this.throwableCoercer;
                PostHogConfig postHogConfig = this.config;
                if (postHogConfig == null || (errorTrackingConfig = postHogConfig.getErrorTrackingConfig()) == null || (listEmptyList = errorTrackingConfig.getInAppIncludes()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                Map mapFromThrowableToPostHogProperties$default = ThrowableCoercer.fromThrowableToPostHogProperties$default(throwableCoercer, throwable, listEmptyList, null, 4, null);
                if (properties != null) {
                    mapFromThrowableToPostHogProperties$default.putAll(properties);
                }
                String str = distinctId;
                if (str == null || StringsKt.isBlank(str)) {
                    mapFromThrowableToPostHogProperties$default.put("$process_person_profile", false);
                    string = UUID.randomUUID().toString();
                } else {
                    string = distinctId;
                }
                PostHogStatelessInterface.DefaultImpls.captureStateless$default(this, PostHogEventName.EXCEPTION.getEvent(), string, mapFromThrowableToPostHogProperties$default, null, null, null, null, 120, null);
            } catch (Throwable th) {
                PostHogConfig postHogConfig2 = this.config;
                if (postHogConfig2 == null || (logger = postHogConfig2.getLogger()) == null) {
                    return;
                }
                logger.log("captureException has thrown an exception: " + th + '.');
            }
        }
    }

    /* JADX INFO: compiled from: PostHogStateless.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0007J\b\u0010\r\u001a\u00020\u000bH\u0007J\u001d\u0010\u000e\u001a\u00020\u0001\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u0002H\u000f¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u000b\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u0002H\u000fH\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u000bH\u0016Jz\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J<\u0010!\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00072\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016Jr\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020#2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001a2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a2\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u0018\u00010\u001aH\u0016Jv\u0010(\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u001b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001a2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a2\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u0018\u00010\u001aH\u0016Jv\u0010)\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u001b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001a2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a2\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u0018\u00010\u001aH\u0016J{\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001a2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a2\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u0018\u00010\u001a2\b\u0010,\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u000bH\u0016J\b\u0010/\u001a\u00020\u000bH\u0016J\b\u00100\u001a\u00020\u000bH\u0016J6\u00101\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016J\u0018\u00103\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007H\u0016J\b\u00105\u001a\u00020#H\u0016J\u0010\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020#H\u0016J0\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020:2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/posthog/PostHogStateless$Companion;", "Lcom/posthog/PostHogStatelessInterface;", "<init>", "()V", "shared", "defaultSharedInstance", "GROUP_IDENTIFY", "", "apiKeys", "", "overrideSharedInstance", "", "postHog", "resetSharedInstance", "with", "T", "Lcom/posthog/PostHogConfig;", "config", "(Lcom/posthog/PostHogConfig;)Lcom/posthog/PostHogStatelessInterface;", "setup", "(Lcom/posthog/PostHogConfig;)V", "close", "captureStateless", "event", "distinctId", DiagnosticsEntry.PROPERTIES_KEY, "", "", "userProperties", "userPropertiesSetOnce", "groups", "timestamp", "Ljava/util/Date;", "identify", "isFeatureEnabledStateless", "", "key", "defaultValue", "personProperties", "groupProperties", "getFeatureFlagStateless", "getFeatureFlagPayloadStateless", "getFeatureFlagResultStateless", "Lcom/posthog/FeatureFlagResult;", "sendFeatureFlagEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;)Lcom/posthog/FeatureFlagResult;", "flush", "optIn", "optOut", "groupStateless", "type", "aliasStateless", "alias", "isOptOut", "debug", "enable", "captureExceptionStateless", "throwable", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements PostHogStatelessInterface {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void overrideSharedInstance(PostHogStatelessInterface postHog) {
            Intrinsics.checkNotNullParameter(postHog, "postHog");
            PostHogStateless.shared = postHog;
        }

        public final void resetSharedInstance() {
            PostHogStateless.shared = PostHogStateless.defaultSharedInstance;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T extends PostHogConfig> PostHogStatelessInterface with(T config) {
            Intrinsics.checkNotNullParameter(config, "config");
            PostHogStateless postHogStateless = new PostHogStateless(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            postHogStateless.setup(config);
            return postHogStateless;
        }

        @Override // com.posthog.PostHogCoreInterface
        public <T extends PostHogConfig> void setup(T config) {
            Intrinsics.checkNotNullParameter(config, "config");
            PostHogStateless.shared.setup(config);
        }

        @Override // com.posthog.PostHogCoreInterface
        public void close() {
            PostHogStateless.shared.close();
        }

        @Override // com.posthog.PostHogStatelessInterface
        public void captureStateless(String event, String distinctId, Map<String, ? extends Object> properties, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, Date timestamp) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            PostHogStateless.shared.captureStateless(event, distinctId, properties, userProperties, userPropertiesSetOnce, groups, timestamp);
        }

        @Override // com.posthog.PostHogCoreInterface
        public void identify(String distinctId, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            PostHogStateless.shared.identify(distinctId, userProperties, userPropertiesSetOnce);
        }

        @Override // com.posthog.PostHogStatelessInterface
        public boolean isFeatureEnabledStateless(String distinctId, String key, boolean defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            Intrinsics.checkNotNullParameter(key, "key");
            return PostHogStateless.shared.isFeatureEnabledStateless(distinctId, key, defaultValue, groups, personProperties, groupProperties);
        }

        @Override // com.posthog.PostHogStatelessInterface
        public Object getFeatureFlagStateless(String distinctId, String key, Object defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            Intrinsics.checkNotNullParameter(key, "key");
            return PostHogStateless.shared.getFeatureFlagStateless(distinctId, key, defaultValue, groups, personProperties, groupProperties);
        }

        @Override // com.posthog.PostHogStatelessInterface
        public Object getFeatureFlagPayloadStateless(String distinctId, String key, Object defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            Intrinsics.checkNotNullParameter(key, "key");
            return PostHogStateless.shared.getFeatureFlagPayloadStateless(distinctId, key, defaultValue, groups, personProperties, groupProperties);
        }

        @Override // com.posthog.PostHogStatelessInterface
        public FeatureFlagResult getFeatureFlagResultStateless(String distinctId, String key, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties, Boolean sendFeatureFlagEvent) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            Intrinsics.checkNotNullParameter(key, "key");
            return PostHogStateless.shared.getFeatureFlagResultStateless(distinctId, key, groups, personProperties, groupProperties, sendFeatureFlagEvent);
        }

        @Override // com.posthog.PostHogCoreInterface
        public void flush() {
            PostHogStateless.shared.flush();
        }

        @Override // com.posthog.PostHogCoreInterface
        public void optIn() {
            PostHogStateless.shared.optIn();
        }

        @Override // com.posthog.PostHogCoreInterface
        public void optOut() {
            PostHogStateless.shared.optOut();
        }

        @Override // com.posthog.PostHogStatelessInterface
        public void groupStateless(String distinctId, String type, String key, Map<String, ? extends Object> groupProperties) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(key, "key");
            PostHogStateless.shared.groupStateless(distinctId, type, key, groupProperties);
        }

        @Override // com.posthog.PostHogStatelessInterface
        public void aliasStateless(String distinctId, String alias) {
            Intrinsics.checkNotNullParameter(distinctId, "distinctId");
            Intrinsics.checkNotNullParameter(alias, "alias");
            PostHogStateless.shared.aliasStateless(distinctId, alias);
        }

        @Override // com.posthog.PostHogCoreInterface
        public boolean isOptOut() {
            return PostHogStateless.shared.isOptOut();
        }

        @Override // com.posthog.PostHogCoreInterface
        public void debug(boolean enable) {
            PostHogStateless.shared.debug(enable);
        }

        @Override // com.posthog.PostHogStatelessInterface
        public void captureExceptionStateless(Throwable throwable, String distinctId, Map<String, ? extends Object> properties) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            PostHogStateless.shared.captureExceptionStateless(throwable, distinctId, properties);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        PostHogStateless postHogStateless = new PostHogStateless(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        shared = postHogStateless;
        defaultSharedInstance = postHogStateless;
        apiKeys = new LinkedHashSet();
    }
}
