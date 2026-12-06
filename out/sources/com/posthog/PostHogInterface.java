package com.posthog;

import com.amazon.device.iap.internal.c.b;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.posthog.logs.PostHogLogSeverity;
import com.posthog.logs.PostHogLogger;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: PostHogInterface.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J[\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010\u0013J\u0088\u0001\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J(\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&J(\u0010 \u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&J\u0014\u0010!\u001a\u00020\u00072\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#H&J+\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\t2\b\b\u0002\u0010'\u001a\u00020%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010%H&¢\u0006\u0002\u0010)J/\u0010*\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010%H&¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-H&J\u001e\u0010/\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000eH'J#\u00100\u001a\u0004\u0018\u00010.2\u0006\u0010&\u001a\u00020\t2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010%H&¢\u0006\u0002\u00101J\b\u00102\u001a\u00020\u0007H&J0\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0016\b\u0002\u00105\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&J(\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\t2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&J\u0010\u00108\u001a\u00020\u00072\u0006\u00108\u001a\u00020\tH&J\u0018\u00109\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u000eH&J\u0010\u0010;\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\tH&J\b\u0010\u0016\u001a\u00020\tH&J\b\u0010<\u001a\u00020\tH&J\b\u0010=\u001a\u00020\tH&J\b\u0010>\u001a\u00020\u0007H&J\b\u0010?\u001a\u00020\u0007H&J\b\u0010@\u001a\u00020%H&J\b\u0010A\u001a\u00020%H&J\u0012\u0010B\u001a\u00020\u00072\b\b\u0002\u0010C\u001a\u00020%H&J\b\u0010D\u001a\u00020\u0007H&J\n\u0010E\u001a\u0004\u0018\u00010FH&J8\u0010G\u001a\u00020\u00072\u0016\b\u0002\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH&J&\u0010J\u001a\u00020\u00072\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010!\u001a\u00020%H&J\u0012\u0010K\u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020%H&J.\u0010L\u001a\u00020\u00072\u0006\u00104\u001a\u00020\t2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010!\u001a\u00020%H&J\u001e\u0010M\u001a\u00020\u00072\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010!\u001a\u00020%H&J\u001c\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\t2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\tH&J\u001c\u0010Q\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\t2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\tH&J\u0019\u0010R\u001a\u0004\u0018\u0001HS\"\b\b\u0000\u0010S*\u00020TH'¢\u0006\u0002\u0010UR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006V"}, d2 = {"Lcom/posthog/PostHogInterface;", "Lcom/posthog/PostHogCoreInterface;", "logger", "Lcom/posthog/logs/PostHogLogger;", "getLogger", "()Lcom/posthog/logs/PostHogLogger;", "captureLog", "", "message", "", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "Lcom/posthog/logs/PostHogLogSeverity;", "attributes", "", "", "traceId", "spanId", "traceFlags", "", "(Ljava/lang/String;Lcom/posthog/logs/PostHogLogSeverity;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "capture", "event", "distinctId", DiagnosticsEntry.PROPERTIES_KEY, "userProperties", "userPropertiesSetOnce", "groups", "timestamp", "Ljava/util/Date;", "captureException", "throwable", "", "addExceptionStep", "reloadFeatureFlags", "onFeatureFlags", "Lcom/posthog/PostHogOnFeatureFlags;", "isFeatureEnabled", "", "key", "defaultValue", "sendFeatureFlagEvent", "(Ljava/lang/String;ZLjava/lang/Boolean;)Z", "getFeatureFlag", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;)Ljava/lang/Object;", "getAllFeatureFlags", "", "Lcom/posthog/FeatureFlagResult;", "getFeatureFlagPayload", "getFeatureFlagResult", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/posthog/FeatureFlagResult;", b.au, "group", "type", "groupProperties", "screen", "screenTitle", "alias", "register", "value", "unregister", "getAnonymousId", "getDeviceId", "startSession", "endSession", "isSessionActive", "isSessionReplayActive", "startSessionReplay", "resumeCurrent", "stopSessionReplay", "getSessionId", "Ljava/util/UUID;", "setPersonProperties", "userPropertiesToSet", "userPropertiesToSetOnce", "setPersonPropertiesForFlags", "resetPersonPropertiesForFlags", "setGroupPropertiesForFlags", "resetGroupPropertiesForFlags", "captureFeatureView", "flag", "flagVariant", "captureFeatureInteraction", "getConfig", "T", "Lcom/posthog/PostHogConfig;", "()Lcom/posthog/PostHogConfig;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogInterface extends PostHogCoreInterface {
    void addExceptionStep(String message, Map<String, ? extends Object> properties);

    void alias(String alias);

    void capture(String event, String distinctId, Map<String, ? extends Object> properties, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, Date timestamp);

    void captureException(Throwable throwable, Map<String, ? extends Object> properties);

    void captureFeatureInteraction(String flag, String flagVariant);

    void captureFeatureView(String flag, String flagVariant);

    void captureLog(String message, PostHogLogSeverity severity, Map<String, ? extends Object> attributes, String traceId, String spanId, Integer traceFlags);

    String distinctId();

    void endSession();

    List<FeatureFlagResult> getAllFeatureFlags();

    String getAnonymousId();

    <T extends PostHogConfig> T getConfig();

    String getDeviceId();

    Object getFeatureFlag(String key, Object defaultValue, Boolean sendFeatureFlagEvent);

    @Deprecated(message = "Use getFeatureFlagResult() instead; note it sends the $feature_flag_called event by default.", replaceWith = @ReplaceWith(expression = "getFeatureFlagResult(key)?.payload", imports = {}))
    Object getFeatureFlagPayload(String key, Object defaultValue);

    FeatureFlagResult getFeatureFlagResult(String key, Boolean sendFeatureFlagEvent);

    PostHogLogger getLogger();

    UUID getSessionId();

    void group(String type, String key, Map<String, ? extends Object> groupProperties);

    boolean isFeatureEnabled(String key, boolean defaultValue, Boolean sendFeatureFlagEvent);

    boolean isSessionActive();

    boolean isSessionReplayActive();

    void register(String key, Object value);

    void reloadFeatureFlags(PostHogOnFeatureFlags onFeatureFlags);

    void reset();

    void resetGroupPropertiesForFlags(String type, boolean reloadFeatureFlags);

    void resetPersonPropertiesForFlags(boolean reloadFeatureFlags);

    void screen(String screenTitle, Map<String, ? extends Object> properties);

    void setGroupPropertiesForFlags(String type, Map<String, ? extends Object> groupProperties, boolean reloadFeatureFlags);

    void setPersonProperties(Map<String, ? extends Object> userPropertiesToSet, Map<String, ? extends Object> userPropertiesToSetOnce);

    void setPersonPropertiesForFlags(Map<String, ? extends Object> userProperties, boolean reloadFeatureFlags);

    void startSession();

    void startSessionReplay(boolean resumeCurrent);

    void stopSessionReplay();

    void unregister(String key);

    /* JADX INFO: compiled from: PostHogInterface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void captureLog$default(PostHogInterface postHogInterface, String str, PostHogLogSeverity postHogLogSeverity, Map map, String str2, String str3, Integer num, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureLog");
            }
            if ((i & 2) != 0) {
                postHogLogSeverity = PostHogLogSeverity.INFO;
            }
            postHogInterface.captureLog(str, postHogLogSeverity, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : num);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void capture$default(PostHogInterface postHogInterface, String str, String str2, Map map, Map map2, Map map3, Map map4, Date date, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: capture");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                map = null;
            }
            if ((i & 8) != 0) {
                map2 = null;
            }
            if ((i & 16) != 0) {
                map3 = null;
            }
            if ((i & 32) != 0) {
                map4 = null;
            }
            if ((i & 64) != 0) {
                date = null;
            }
            postHogInterface.capture(str, str2, map, map2, map3, map4, date);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void captureException$default(PostHogInterface postHogInterface, Throwable th, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureException");
            }
            if ((i & 2) != 0) {
                map = null;
            }
            postHogInterface.captureException(th, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void addExceptionStep$default(PostHogInterface postHogInterface, String str, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addExceptionStep");
            }
            if ((i & 2) != 0) {
                map = null;
            }
            postHogInterface.addExceptionStep(str, map);
        }

        public static /* synthetic */ void reloadFeatureFlags$default(PostHogInterface postHogInterface, PostHogOnFeatureFlags postHogOnFeatureFlags, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reloadFeatureFlags");
            }
            if ((i & 1) != 0) {
                postHogOnFeatureFlags = null;
            }
            postHogInterface.reloadFeatureFlags(postHogOnFeatureFlags);
        }

        public static /* synthetic */ boolean isFeatureEnabled$default(PostHogInterface postHogInterface, String str, boolean z, Boolean bool, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isFeatureEnabled");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                bool = null;
            }
            return postHogInterface.isFeatureEnabled(str, z, bool);
        }

        public static /* synthetic */ Object getFeatureFlag$default(PostHogInterface postHogInterface, String str, Object obj, Boolean bool, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlag");
            }
            if ((i & 2) != 0) {
                obj = null;
            }
            if ((i & 4) != 0) {
                bool = null;
            }
            return postHogInterface.getFeatureFlag(str, obj, bool);
        }

        public static /* synthetic */ Object getFeatureFlagPayload$default(PostHogInterface postHogInterface, String str, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlagPayload");
            }
            if ((i & 2) != 0) {
                obj = null;
            }
            return postHogInterface.getFeatureFlagPayload(str, obj);
        }

        public static /* synthetic */ FeatureFlagResult getFeatureFlagResult$default(PostHogInterface postHogInterface, String str, Boolean bool, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlagResult");
            }
            if ((i & 2) != 0) {
                bool = null;
            }
            return postHogInterface.getFeatureFlagResult(str, bool);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void group$default(PostHogInterface postHogInterface, String str, String str2, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: group");
            }
            if ((i & 4) != 0) {
                map = null;
            }
            postHogInterface.group(str, str2, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void screen$default(PostHogInterface postHogInterface, String str, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: screen");
            }
            if ((i & 2) != 0) {
                map = null;
            }
            postHogInterface.screen(str, map);
        }

        public static /* synthetic */ void startSessionReplay$default(PostHogInterface postHogInterface, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startSessionReplay");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            postHogInterface.startSessionReplay(z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void setPersonProperties$default(PostHogInterface postHogInterface, Map map, Map map2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPersonProperties");
            }
            if ((i & 1) != 0) {
                map = null;
            }
            if ((i & 2) != 0) {
                map2 = null;
            }
            postHogInterface.setPersonProperties(map, map2);
        }

        public static /* synthetic */ void setPersonPropertiesForFlags$default(PostHogInterface postHogInterface, Map map, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPersonPropertiesForFlags");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            postHogInterface.setPersonPropertiesForFlags(map, z);
        }

        public static /* synthetic */ void resetPersonPropertiesForFlags$default(PostHogInterface postHogInterface, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetPersonPropertiesForFlags");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            postHogInterface.resetPersonPropertiesForFlags(z);
        }

        public static /* synthetic */ void setGroupPropertiesForFlags$default(PostHogInterface postHogInterface, String str, Map map, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setGroupPropertiesForFlags");
            }
            if ((i & 4) != 0) {
                z = true;
            }
            postHogInterface.setGroupPropertiesForFlags(str, map, z);
        }

        public static /* synthetic */ void resetGroupPropertiesForFlags$default(PostHogInterface postHogInterface, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetGroupPropertiesForFlags");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = true;
            }
            postHogInterface.resetGroupPropertiesForFlags(str, z);
        }

        public static /* synthetic */ void captureFeatureView$default(PostHogInterface postHogInterface, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureFeatureView");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            postHogInterface.captureFeatureView(str, str2);
        }

        public static /* synthetic */ void captureFeatureInteraction$default(PostHogInterface postHogInterface, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureFeatureInteraction");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            postHogInterface.captureFeatureInteraction(str, str2);
        }
    }
}
