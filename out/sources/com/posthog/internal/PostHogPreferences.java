package com.posthog.internal;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: PostHogPreferences.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\bg\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJ\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0001H&J\u0018\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0014\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000eH&¨\u0006\u0010"}, d2 = {"Lcom/posthog/internal/PostHogPreferences;", "", "getValue", "key", "", "defaultValue", "setValue", "", "value", "clear", "except", "", "remove", "getAll", "", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogPreferences {
    public static final String ANONYMOUS_ID = "anonymousId";
    public static final String BUILD = "build";
    public static final String CAPTURE_PERFORMANCE = "capturePerformance";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String DEVICE_ID = "deviceId";
    public static final String DISTINCT_ID = "distinctId";
    public static final String ERROR_TRACKING = "errorTracking";
    public static final String FEATURE_FLAGS = "featureFlags";
    public static final String FEATURE_FLAGS_PAYLOAD = "featureFlagsPayload";
    public static final String FEATURE_FLAG_EVALUATED_AT = "feature_flag_evaluated_at";
    public static final String FEATURE_FLAG_REQUEST_ID = "feature_flag_request_id";
    public static final String FLAGS = "flags";
    public static final String GROUPS = "groups";
    public static final String GROUP_PROPERTIES_FOR_FLAGS = "groupPropertiesForFlags";
    public static final String IS_IDENTIFIED = "isIdentified";
    public static final String LAST_SEEN_SURVEY_DATE = "lastSeenSurveyDate";
    public static final String OPT_OUT = "opt-out";
    public static final String PERSON_PROCESSING = "personProcessingEnabled";
    public static final String PERSON_PROPERTIES_FOR_FLAGS = "personPropertiesForFlags";
    public static final String SESSION_REPLAY = "sessionReplay";
    public static final String STRINGIFIED_KEYS = "stringifiedKeys";
    public static final String SURVEYS = "surveys";
    public static final String SURVEY_SEEN = "surveySeen";
    public static final String VERSION = "version";

    void clear(List<String> except);

    Map<String, Object> getAll();

    Object getValue(String key, Object defaultValue);

    void remove(String key);

    void setValue(String key, Object value);

    /* JADX INFO: compiled from: PostHogPreferences.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getValue$default(PostHogPreferences postHogPreferences, String str, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getValue");
            }
            if ((i & 2) != 0) {
                obj = null;
            }
            return postHogPreferences.getValue(str, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void clear$default(PostHogPreferences postHogPreferences, List list, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clear");
            }
            if ((i & 1) != 0) {
                list = CollectionsKt.emptyList();
            }
            postHogPreferences.clear(list);
        }
    }

    /* JADX INFO: compiled from: PostHogPreferences.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/posthog/internal/PostHogPreferences$Companion;", "", "<init>", "()V", "GROUPS", "", "ANONYMOUS_ID", "DISTINCT_ID", "IS_IDENTIFIED", "PERSON_PROCESSING", "OPT_OUT", "FLAGS", "FEATURE_FLAGS", "FEATURE_FLAGS_PAYLOAD", "FEATURE_FLAG_REQUEST_ID", "FEATURE_FLAG_EVALUATED_AT", "SESSION_REPLAY", "SURVEYS", "ERROR_TRACKING", "CAPTURE_PERFORMANCE", "PERSON_PROPERTIES_FOR_FLAGS", "GROUP_PROPERTIES_FOR_FLAGS", "SURVEY_SEEN", "LAST_SEEN_SURVEY_DATE", "VERSION", "BUILD", "DEVICE_ID", "STRINGIFIED_KEYS", "ALL_INTERNAL_KEYS", "", "getALL_INTERNAL_KEYS", "()Ljava/util/Set;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Set<String> ALL_INTERNAL_KEYS = SetsKt.setOf((Object[]) new String[]{"groups", "anonymousId", "distinctId", "isIdentified", "personProcessingEnabled", "opt-out", "featureFlags", "featureFlagsPayload", "sessionReplay", "surveys", "surveySeen", "lastSeenSurveyDate", "version", "build", "deviceId", "stringifiedKeys", "feature_flag_request_id", "feature_flag_evaluated_at", "flags", "personPropertiesForFlags", "groupPropertiesForFlags", "errorTracking", "capturePerformance"});
        public static final String ANONYMOUS_ID = "anonymousId";
        public static final String BUILD = "build";
        public static final String CAPTURE_PERFORMANCE = "capturePerformance";
        public static final String DEVICE_ID = "deviceId";
        public static final String DISTINCT_ID = "distinctId";
        public static final String ERROR_TRACKING = "errorTracking";
        public static final String FEATURE_FLAGS = "featureFlags";
        public static final String FEATURE_FLAGS_PAYLOAD = "featureFlagsPayload";
        public static final String FEATURE_FLAG_EVALUATED_AT = "feature_flag_evaluated_at";
        public static final String FEATURE_FLAG_REQUEST_ID = "feature_flag_request_id";
        public static final String FLAGS = "flags";
        public static final String GROUPS = "groups";
        public static final String GROUP_PROPERTIES_FOR_FLAGS = "groupPropertiesForFlags";
        public static final String IS_IDENTIFIED = "isIdentified";
        public static final String LAST_SEEN_SURVEY_DATE = "lastSeenSurveyDate";
        public static final String OPT_OUT = "opt-out";
        public static final String PERSON_PROCESSING = "personProcessingEnabled";
        public static final String PERSON_PROPERTIES_FOR_FLAGS = "personPropertiesForFlags";
        public static final String SESSION_REPLAY = "sessionReplay";
        public static final String STRINGIFIED_KEYS = "stringifiedKeys";
        public static final String SURVEYS = "surveys";
        public static final String SURVEY_SEEN = "surveySeen";
        public static final String VERSION = "version";

        private Companion() {
        }

        public final Set<String> getALL_INTERNAL_KEYS() {
            return ALL_INTERNAL_KEYS;
        }
    }
}
