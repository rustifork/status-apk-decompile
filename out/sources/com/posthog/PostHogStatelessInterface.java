package com.posthog;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogStatelessInterface.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0084\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH&Jz\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2$\b\u0002\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0018\u00010\bH&J~\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2$\b\u0002\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0018\u00010\bH&J~\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2$\b\u0002\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0018\u00010\bH&J\u0083\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2$\b\u0002\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u001aJ8\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H&J4\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&¨\u0006\""}, d2 = {"Lcom/posthog/PostHogStatelessInterface;", "Lcom/posthog/PostHogCoreInterface;", "captureStateless", "", "event", "", "distinctId", DiagnosticsEntry.PROPERTIES_KEY, "", "", "userProperties", "userPropertiesSetOnce", "groups", "timestamp", "Ljava/util/Date;", "isFeatureEnabledStateless", "", "key", "defaultValue", "personProperties", "groupProperties", "getFeatureFlagStateless", "getFeatureFlagPayloadStateless", "getFeatureFlagResultStateless", "Lcom/posthog/FeatureFlagResult;", "sendFeatureFlagEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;)Lcom/posthog/FeatureFlagResult;", "groupStateless", "type", "aliasStateless", "alias", "captureExceptionStateless", "throwable", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogStatelessInterface extends PostHogCoreInterface {
    void aliasStateless(String distinctId, String alias);

    void captureExceptionStateless(Throwable throwable, String distinctId, Map<String, ? extends Object> properties);

    void captureStateless(String event, String distinctId, Map<String, ? extends Object> properties, Map<String, ? extends Object> userProperties, Map<String, ? extends Object> userPropertiesSetOnce, Map<String, String> groups, Date timestamp);

    Object getFeatureFlagPayloadStateless(String distinctId, String key, Object defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    FeatureFlagResult getFeatureFlagResultStateless(String distinctId, String key, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties, Boolean sendFeatureFlagEvent);

    Object getFeatureFlagStateless(String distinctId, String key, Object defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    void groupStateless(String distinctId, String type, String key, Map<String, ? extends Object> groupProperties);

    boolean isFeatureEnabledStateless(String distinctId, String key, boolean defaultValue, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    /* JADX INFO: compiled from: PostHogStatelessInterface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void captureStateless$default(PostHogStatelessInterface postHogStatelessInterface, String str, String str2, Map map, Map map2, Map map3, Map map4, Date date, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureStateless");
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
            postHogStatelessInterface.captureStateless(str, str2, map, map2, map3, map4, date);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean isFeatureEnabledStateless$default(PostHogStatelessInterface postHogStatelessInterface, String str, String str2, boolean z, Map map, Map map2, Map map3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isFeatureEnabledStateless");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return postHogStatelessInterface.isFeatureEnabledStateless(str, str2, z, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : map2, (i & 32) != 0 ? null : map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getFeatureFlagStateless$default(PostHogStatelessInterface postHogStatelessInterface, String str, String str2, Object obj, Map map, Map map2, Map map3, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlagStateless");
            }
            if ((i & 4) != 0) {
                obj = null;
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
            return postHogStatelessInterface.getFeatureFlagStateless(str, str2, obj, map, map2, map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getFeatureFlagPayloadStateless$default(PostHogStatelessInterface postHogStatelessInterface, String str, String str2, Object obj, Map map, Map map2, Map map3, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlagPayloadStateless");
            }
            if ((i & 4) != 0) {
                obj = null;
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
            return postHogStatelessInterface.getFeatureFlagPayloadStateless(str, str2, obj, map, map2, map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FeatureFlagResult getFeatureFlagResultStateless$default(PostHogStatelessInterface postHogStatelessInterface, String str, String str2, Map map, Map map2, Map map3, Boolean bool, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlagResultStateless");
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
                bool = null;
            }
            return postHogStatelessInterface.getFeatureFlagResultStateless(str, str2, map, map2, map3, bool);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void groupStateless$default(PostHogStatelessInterface postHogStatelessInterface, String str, String str2, String str3, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: groupStateless");
            }
            if ((i & 8) != 0) {
                map = null;
            }
            postHogStatelessInterface.groupStateless(str, str2, str3, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void captureExceptionStateless$default(PostHogStatelessInterface postHogStatelessInterface, Throwable th, String str, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureExceptionStateless");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                map = null;
            }
            postHogStatelessInterface.captureExceptionStateless(th, str, map);
        }
    }
}
