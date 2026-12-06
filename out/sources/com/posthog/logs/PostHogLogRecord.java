package com.posthog.logs;

import app.notifee.core.event.LogEvent;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.posthog.internal.PostHogDateProvider;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLogRecord.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001?B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0000¢\u0006\u0002\b*J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u0015\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J°\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u000bHÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017¨\u0006@"}, d2 = {"Lcom/posthog/logs/PostHogLogRecord;", "", "body", "", "level", "Lcom/posthog/logs/PostHogLogSeverity;", "attributes", "", "traceId", "spanId", "traceFlags", "", "distinctId", "sessionId", "screenName", "featureFlagKeys", "", "appState", "timeUnixNano", "observedTimeUnixNano", "<init>", "(Ljava/lang/String;Lcom/posthog/logs/PostHogLogSeverity;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getLevel", "()Lcom/posthog/logs/PostHogLogSeverity;", "getAttributes", "()Ljava/util/Map;", "getTraceId", "getSpanId", "getTraceFlags", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDistinctId", "getSessionId", "getScreenName", "getFeatureFlagKeys", "()Ljava/util/List;", "getAppState", "getTimeUnixNano", "getObservedTimeUnixNano", "toStorageMap", "toStorageMap$posthog", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Lcom/posthog/logs/PostHogLogSeverity;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/posthog/logs/PostHogLogRecord;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PostHogLogRecord {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicLong lastNanos = new AtomicLong(0);
    private final String appState;
    private final Map<String, Object> attributes;
    private final String body;
    private final String distinctId;
    private final List<String> featureFlagKeys;
    private final PostHogLogSeverity level;
    private final String observedTimeUnixNano;
    private final String screenName;
    private final String sessionId;
    private final String spanId;
    private final String timeUnixNano;
    private final Integer traceFlags;
    private final String traceId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostHogLogRecord copy$default(PostHogLogRecord postHogLogRecord, String str, PostHogLogSeverity postHogLogSeverity, Map map, String str2, String str3, Integer num, String str4, String str5, String str6, List list, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postHogLogRecord.body;
        }
        return postHogLogRecord.copy(str, (i & 2) != 0 ? postHogLogRecord.level : postHogLogSeverity, (i & 4) != 0 ? postHogLogRecord.attributes : map, (i & 8) != 0 ? postHogLogRecord.traceId : str2, (i & 16) != 0 ? postHogLogRecord.spanId : str3, (i & 32) != 0 ? postHogLogRecord.traceFlags : num, (i & 64) != 0 ? postHogLogRecord.distinctId : str4, (i & 128) != 0 ? postHogLogRecord.sessionId : str5, (i & 256) != 0 ? postHogLogRecord.screenName : str6, (i & 512) != 0 ? postHogLogRecord.featureFlagKeys : list, (i & 1024) != 0 ? postHogLogRecord.appState : str7, (i & 2048) != 0 ? postHogLogRecord.timeUnixNano : str8, (i & 4096) != 0 ? postHogLogRecord.observedTimeUnixNano : str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final List<String> component10() {
        return this.featureFlagKeys;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAppState() {
        return this.appState;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTimeUnixNano() {
        return this.timeUnixNano;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getObservedTimeUnixNano() {
        return this.observedTimeUnixNano;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PostHogLogSeverity getLevel() {
        return this.level;
    }

    public final Map<String, Object> component3() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSpanId() {
        return this.spanId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getTraceFlags() {
        return this.traceFlags;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDistinctId() {
        return this.distinctId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    public final PostHogLogRecord copy(String body, PostHogLogSeverity level, Map<String, ? extends Object> attributes, String traceId, String spanId, Integer traceFlags, String distinctId, String sessionId, String screenName, List<String> featureFlagKeys, String appState, String timeUnixNano, String observedTimeUnixNano) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(featureFlagKeys, "featureFlagKeys");
        Intrinsics.checkNotNullParameter(timeUnixNano, "timeUnixNano");
        Intrinsics.checkNotNullParameter(observedTimeUnixNano, "observedTimeUnixNano");
        return new PostHogLogRecord(body, level, attributes, traceId, spanId, traceFlags, distinctId, sessionId, screenName, featureFlagKeys, appState, timeUnixNano, observedTimeUnixNano);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostHogLogRecord)) {
            return false;
        }
        PostHogLogRecord postHogLogRecord = (PostHogLogRecord) other;
        return Intrinsics.areEqual(this.body, postHogLogRecord.body) && this.level == postHogLogRecord.level && Intrinsics.areEqual(this.attributes, postHogLogRecord.attributes) && Intrinsics.areEqual(this.traceId, postHogLogRecord.traceId) && Intrinsics.areEqual(this.spanId, postHogLogRecord.spanId) && Intrinsics.areEqual(this.traceFlags, postHogLogRecord.traceFlags) && Intrinsics.areEqual(this.distinctId, postHogLogRecord.distinctId) && Intrinsics.areEqual(this.sessionId, postHogLogRecord.sessionId) && Intrinsics.areEqual(this.screenName, postHogLogRecord.screenName) && Intrinsics.areEqual(this.featureFlagKeys, postHogLogRecord.featureFlagKeys) && Intrinsics.areEqual(this.appState, postHogLogRecord.appState) && Intrinsics.areEqual(this.timeUnixNano, postHogLogRecord.timeUnixNano) && Intrinsics.areEqual(this.observedTimeUnixNano, postHogLogRecord.observedTimeUnixNano);
    }

    public int hashCode() {
        int iHashCode = ((((this.body.hashCode() * 31) + this.level.hashCode()) * 31) + this.attributes.hashCode()) * 31;
        String str = this.traceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.spanId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.traceFlags;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.distinctId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sessionId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.screenName;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.featureFlagKeys.hashCode()) * 31;
        String str6 = this.appState;
        return ((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.timeUnixNano.hashCode()) * 31) + this.observedTimeUnixNano.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PostHogLogRecord(body=");
        sb.append(this.body).append(", level=").append(this.level).append(", attributes=").append(this.attributes).append(", traceId=").append(this.traceId).append(", spanId=").append(this.spanId).append(", traceFlags=").append(this.traceFlags).append(", distinctId=").append(this.distinctId).append(", sessionId=").append(this.sessionId).append(", screenName=").append(this.screenName).append(", featureFlagKeys=").append(this.featureFlagKeys).append(", appState=").append(this.appState).append(", timeUnixNano=");
        sb.append(this.timeUnixNano).append(", observedTimeUnixNano=").append(this.observedTimeUnixNano).append(')');
        return sb.toString();
    }

    public PostHogLogRecord(String body, PostHogLogSeverity level, Map<String, ? extends Object> attributes, String str, String str2, Integer num, String str3, String str4, String str5, List<String> featureFlagKeys, String str6, String timeUnixNano, String observedTimeUnixNano) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(featureFlagKeys, "featureFlagKeys");
        Intrinsics.checkNotNullParameter(timeUnixNano, "timeUnixNano");
        Intrinsics.checkNotNullParameter(observedTimeUnixNano, "observedTimeUnixNano");
        this.body = body;
        this.level = level;
        this.attributes = attributes;
        this.traceId = str;
        this.spanId = str2;
        this.traceFlags = num;
        this.distinctId = str3;
        this.sessionId = str4;
        this.screenName = str5;
        this.featureFlagKeys = featureFlagKeys;
        this.appState = str6;
        this.timeUnixNano = timeUnixNano;
        this.observedTimeUnixNano = observedTimeUnixNano;
    }

    public final String getBody() {
        return this.body;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PostHogLogRecord(String str, PostHogLogSeverity postHogLogSeverity, Map map, String str2, String str3, Integer num, String str4, String str5, String str6, List list, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str10;
        String str11;
        PostHogLogSeverity postHogLogSeverity2 = (i & 2) != 0 ? PostHogLogSeverity.INFO : postHogLogSeverity;
        Map mapEmptyMap = (i & 4) != 0 ? MapsKt.emptyMap() : map;
        String str12 = (i & 8) != 0 ? null : str2;
        String str13 = (i & 16) != 0 ? null : str3;
        Integer num2 = (i & 32) != 0 ? null : num;
        String str14 = (i & 64) != 0 ? null : str4;
        String str15 = (i & 128) != 0 ? null : str5;
        String str16 = (i & 256) != 0 ? null : str6;
        List listEmptyList = (i & 512) != 0 ? CollectionsKt.emptyList() : list;
        String str17 = (i & 1024) != 0 ? null : str7;
        String strNanosNow$posthog$default = (i & 2048) != 0 ? Companion.nanosNow$posthog$default(INSTANCE, null, 1, null) : str8;
        if ((i & 4096) != 0) {
            str11 = strNanosNow$posthog$default;
            str10 = str11;
        } else {
            str10 = str9;
            str11 = strNanosNow$posthog$default;
        }
        this(str, postHogLogSeverity2, mapEmptyMap, str12, str13, num2, str14, str15, str16, listEmptyList, str17, str11, str10);
    }

    public final PostHogLogSeverity getLevel() {
        return this.level;
    }

    public final Map<String, Object> getAttributes() {
        return this.attributes;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final String getSpanId() {
        return this.spanId;
    }

    public final Integer getTraceFlags() {
        return this.traceFlags;
    }

    public final String getDistinctId() {
        return this.distinctId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final List<String> getFeatureFlagKeys() {
        return this.featureFlagKeys;
    }

    public final String getAppState() {
        return this.appState;
    }

    public final String getTimeUnixNano() {
        return this.timeUnixNano;
    }

    public final String getObservedTimeUnixNano() {
        return this.observedTimeUnixNano;
    }

    public final Map<String, Object> toStorageMap$posthog() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("body", this.body);
        linkedHashMap.put("level", this.level.getSeverityText());
        linkedHashMap.put("timeUnixNano", this.timeUnixNano);
        linkedHashMap.put("observedTimeUnixNano", this.observedTimeUnixNano);
        linkedHashMap.put("featureFlagKeys", this.featureFlagKeys);
        if (!this.attributes.isEmpty()) {
            linkedHashMap.put("attributes", this.attributes);
        }
        String str = this.traceId;
        if (str != null) {
            linkedHashMap.put("traceId", str);
        }
        String str2 = this.spanId;
        if (str2 != null) {
            linkedHashMap.put("spanId", str2);
        }
        Integer num = this.traceFlags;
        if (num != null) {
            linkedHashMap.put("traceFlags", Integer.valueOf(num.intValue()));
        }
        String str3 = this.distinctId;
        if (str3 != null) {
            linkedHashMap.put("distinctId", str3);
        }
        String str4 = this.sessionId;
        if (str4 != null) {
            linkedHashMap.put("sessionId", str4);
        }
        String str5 = this.screenName;
        if (str5 != null) {
            linkedHashMap.put("screenName", str5);
        }
        String str6 = this.appState;
        if (str6 != null) {
            linkedHashMap.put("appState", str6);
        }
        return linkedHashMap;
    }

    /* JADX INFO: compiled from: PostHogLogRecord.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0000¢\u0006\u0002\b\tJ\u0019\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/posthog/logs/PostHogLogRecord$Companion;", "", "<init>", "()V", "fromStorageMap", "Lcom/posthog/logs/PostHogLogRecord;", "map", "", "", "fromStorageMap$posthog", "lastNanos", "Ljava/util/concurrent/atomic/AtomicLong;", "nanosNow", "dateProvider", "Lcom/posthog/internal/PostHogDateProvider;", "nanosNow$posthog", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PostHogLogRecord fromStorageMap$posthog(Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Object obj = map.get("body");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return null;
            }
            Object obj2 = map.get("level");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null) {
                str2 = LogEvent.LEVEL_INFO;
            }
            PostHogLogSeverity postHogLogSeverityFrom = PostHogLogSeverity.INSTANCE.from(str2);
            if (postHogLogSeverityFrom == null) {
                postHogLogSeverityFrom = PostHogLogSeverity.INFO;
            }
            PostHogLogSeverity postHogLogSeverity = postHogLogSeverityFrom;
            Object obj3 = map.get("attributes");
            Map mapEmptyMap = obj3 instanceof Map ? (Map) obj3 : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Map map2 = mapEmptyMap;
            Object obj4 = map.get("timeUnixNano");
            String strNanosNow$posthog$default = obj4 instanceof String ? (String) obj4 : null;
            if (strNanosNow$posthog$default == null) {
                strNanosNow$posthog$default = nanosNow$posthog$default(this, null, 1, null);
            }
            String str3 = strNanosNow$posthog$default;
            Object obj5 = map.get("observedTimeUnixNano");
            String str4 = obj5 instanceof String ? (String) obj5 : null;
            String str5 = str4 == null ? str3 : str4;
            Object obj6 = map.get("featureFlagKeys");
            List listEmptyList = obj6 instanceof List ? (List) obj6 : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            Object obj7 = map.get("traceFlags");
            Integer numValueOf = obj7 instanceof Number ? Integer.valueOf(((Number) obj7).intValue()) : null;
            Object obj8 = map.get("traceId");
            String str6 = obj8 instanceof String ? (String) obj8 : null;
            Object obj9 = map.get("spanId");
            String str7 = obj9 instanceof String ? (String) obj9 : null;
            Object obj10 = map.get("distinctId");
            String str8 = obj10 instanceof String ? (String) obj10 : null;
            Object obj11 = map.get("sessionId");
            String str9 = obj11 instanceof String ? (String) obj11 : null;
            Object obj12 = map.get("screenName");
            String str10 = obj12 instanceof String ? (String) obj12 : null;
            Object obj13 = map.get("appState");
            return new PostHogLogRecord(str, postHogLogSeverity, map2, str6, str7, numValueOf, str8, str9, str10, list, obj13 instanceof String ? (String) obj13 : null, str3, str5);
        }

        public static /* synthetic */ String nanosNow$posthog$default(Companion companion, PostHogDateProvider postHogDateProvider, int i, Object obj) {
            if ((i & 1) != 0) {
                postHogDateProvider = null;
            }
            return companion.nanosNow$posthog(postHogDateProvider);
        }

        public final String nanosNow$posthog(PostHogDateProvider dateProvider) {
            long j;
            long j2;
            long jCurrentTimeMillis = (dateProvider != null ? dateProvider.currentTimeMillis() : System.currentTimeMillis()) * 1000000;
            do {
                j = PostHogLogRecord.lastNanos.get();
                j2 = jCurrentTimeMillis > j ? jCurrentTimeMillis : 1 + j;
            } while (!PostHogLogRecord.lastNanos.compareAndSet(j, j2));
            return String.valueOf(j2);
        }
    }
}
