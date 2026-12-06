package com.posthog.internal;

import com.posthog.FeatureFlagResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogFeatureFlagsInterface.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001Jv\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0018\u00010\bH&Jz\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0018\u00010\bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH\u0016Jn\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0018\u00010\bH&Js\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0018\u00010\bH&¢\u0006\u0002\u0010\u0012Jv\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0018\u00010\bH\u0016Jv\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0018\u00010\bH\u0016¨\u0006\u0016"}, d2 = {"Lcom/posthog/internal/PostHogFeatureFlagsInterface;", "", "getFeatureFlagResult", "Lcom/posthog/FeatureFlagResult;", "key", "", "distinctId", "groups", "", "personProperties", "groupProperties", "getFeatureFlags", "clear", "", "shutDown", "getRequestId", "getEvaluatedAt", "", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/lang/Long;", "getFeatureFlagError", "getFeatureFlagDetails", "Lcom/posthog/internal/FeatureFlag;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogFeatureFlagsInterface {
    void clear();

    Long getEvaluatedAt(String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    FeatureFlag getFeatureFlagDetails(String key, String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    String getFeatureFlagError(String key, String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    FeatureFlagResult getFeatureFlagResult(String key, String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    Map<String, Object> getFeatureFlags(String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    String getRequestId(String distinctId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties);

    void shutDown();

    /* JADX INFO: compiled from: PostHogFeatureFlagsInterface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static FeatureFlag getFeatureFlagDetails(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface, String key, String str, Map<String, String> map, Map<String, ? extends Object> map2, Map<String, ? extends Map<String, ? extends Object>> map3) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        public static String getFeatureFlagError(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface, String key, String str, Map<String, String> map, Map<String, ? extends Object> map2, Map<String, ? extends Map<String, ? extends Object>> map3) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        public static void shutDown(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FeatureFlagResult getFeatureFlagResult$default(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface, String str, String str2, Map map, Map map2, Map map3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlagResult");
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
            return postHogFeatureFlagsInterface.getFeatureFlagResult(str, str2, map, map2, map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Map getFeatureFlags$default(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface, String str, Map map, Map map2, Map map3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlags");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                map = null;
            }
            if ((i & 4) != 0) {
                map2 = null;
            }
            if ((i & 8) != 0) {
                map3 = null;
            }
            return postHogFeatureFlagsInterface.getFeatureFlags(str, map, map2, map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String getRequestId$default(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface, String str, Map map, Map map2, Map map3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRequestId");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                map = null;
            }
            if ((i & 4) != 0) {
                map2 = null;
            }
            if ((i & 8) != 0) {
                map3 = null;
            }
            return postHogFeatureFlagsInterface.getRequestId(str, map, map2, map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Long getEvaluatedAt$default(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface, String str, Map map, Map map2, Map map3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEvaluatedAt");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                map = null;
            }
            if ((i & 4) != 0) {
                map2 = null;
            }
            if ((i & 8) != 0) {
                map3 = null;
            }
            return postHogFeatureFlagsInterface.getEvaluatedAt(str, map, map2, map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String getFeatureFlagError$default(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface, String str, String str2, Map map, Map map2, Map map3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlagError");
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
            return postHogFeatureFlagsInterface.getFeatureFlagError(str, str2, map, map2, map3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FeatureFlag getFeatureFlagDetails$default(PostHogFeatureFlagsInterface postHogFeatureFlagsInterface, String str, String str2, Map map, Map map2, Map map3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFeatureFlagDetails");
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
            return postHogFeatureFlagsInterface.getFeatureFlagDetails(str, str2, map, map2, map3);
        }
    }
}
