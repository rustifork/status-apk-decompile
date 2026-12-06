package com.posthog.internal.logs;

import com.amazon.a.a.o.b;
import com.posthog.internal.PostHogDateUtilsKt;
import com.posthog.logs.PostHogLogRecord;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLogsOTLP.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\tH\u0002J,\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005J\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ6\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006JD\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¨\u0006\u0017"}, d2 = {"Lcom/posthog/internal/logs/PostHogLogsOTLP;", "", "<init>", "()V", "toAnyValue", "", "", "value", "doubleAnyValue", "", "toKeyValueList", "", "dict", "buildLogRecord", "record", "Lcom/posthog/logs/PostHogLogRecord;", "buildResourceAttributes", "userResourceAttributes", "sdkName", b.I, "buildPayload", "records", "resourceAttributes", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogLogsOTLP {
    public static final PostHogLogsOTLP INSTANCE = new PostHogLogsOTLP();

    private PostHogLogsOTLP() {
    }

    public final Map<String, Object> toAnyValue(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof String) {
            return MapsKt.mapOf(TuplesKt.to("stringValue", value));
        }
        if (value instanceof Boolean) {
            return MapsKt.mapOf(TuplesKt.to("boolValue", value));
        }
        if (value instanceof Double) {
            return doubleAnyValue(((Number) value).doubleValue());
        }
        if (value instanceof Float) {
            return doubleAnyValue(((Number) value).floatValue());
        }
        if (value instanceof Number) {
            return MapsKt.mapOf(TuplesKt.to("intValue", String.valueOf(((Number) value).longValue())));
        }
        if (!(value instanceof List)) {
            if (!(value instanceof Map)) {
                return value instanceof Date ? MapsKt.mapOf(TuplesKt.to("stringValue", PostHogDateUtilsKt.formatISO8601Date((Date) value))) : MapsKt.mapOf(TuplesKt.to("stringValue", value.toString()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) value).entrySet()) {
                Object key = entry.getKey();
                Object value2 = entry.getValue();
                if ((key instanceof String) && value2 != null) {
                    linkedHashMap.put(key, value2);
                }
            }
            return MapsKt.mapOf(TuplesKt.to("kvlistValue", MapsKt.mapOf(TuplesKt.to("values", toKeyValueList(linkedHashMap)))));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) value).iterator();
        while (it.hasNext()) {
            Map<String, Object> anyValue = INSTANCE.toAnyValue(it.next());
            if (anyValue != null) {
                arrayList.add(anyValue);
            }
        }
        return MapsKt.mapOf(TuplesKt.to("arrayValue", MapsKt.mapOf(TuplesKt.to("values", arrayList))));
    }

    private final Map<String, Object> doubleAnyValue(double value) {
        if (Double.isNaN(value)) {
            return MapsKt.mapOf(TuplesKt.to("stringValue", "NaN"));
        }
        if (Double.isInfinite(value)) {
            return MapsKt.mapOf(TuplesKt.to("stringValue", value > 0.0d ? "Infinity" : "-Infinity"));
        }
        return MapsKt.mapOf(TuplesKt.to("doubleValue", Double.valueOf(value)));
    }

    public final List<Map<String, Object>> toKeyValueList(Map<String, ? extends Object> dict) {
        Map<String, Object> anyValue;
        Intrinsics.checkNotNullParameter(dict, "dict");
        ArrayList arrayList = new ArrayList(dict.size());
        for (String str : CollectionsKt.sorted(dict.keySet())) {
            Object obj = dict.get(str);
            if (obj != null && (anyValue = toAnyValue(obj)) != null) {
                arrayList.add(MapsKt.mapOf(TuplesKt.to("key", str), TuplesKt.to("value", anyValue)));
            }
        }
        return arrayList;
    }

    public final Map<String, Object> buildLogRecord(PostHogLogRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String distinctId = record.getDistinctId();
        if (distinctId != null) {
            linkedHashMap.put("posthogDistinctId", distinctId);
        }
        String sessionId = record.getSessionId();
        if (sessionId != null) {
            linkedHashMap.put("sessionId", sessionId);
        }
        String screenName = record.getScreenName();
        if (screenName != null) {
            linkedHashMap.put("screen.name", screenName);
        }
        String appState = record.getAppState();
        if (appState != null) {
            linkedHashMap.put("app.state", appState);
        }
        if (!record.getFeatureFlagKeys().isEmpty()) {
            linkedHashMap.put("feature_flags", record.getFeatureFlagKeys());
        }
        linkedHashMap.putAll(record.getAttributes());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("timeUnixNano", record.getTimeUnixNano());
        linkedHashMap2.put("observedTimeUnixNano", record.getObservedTimeUnixNano());
        linkedHashMap2.put("severityNumber", Integer.valueOf(record.getLevel().getSeverityNumber()));
        linkedHashMap2.put("severityText", record.getLevel().getSeverityText());
        linkedHashMap2.put("body", MapsKt.mapOf(TuplesKt.to("stringValue", record.getBody())));
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        if (!linkedHashMap3.isEmpty()) {
            linkedHashMap2.put("attributes", toKeyValueList(linkedHashMap3));
        }
        String traceId = record.getTraceId();
        if (traceId != null) {
            linkedHashMap2.put("traceId", traceId);
        }
        String spanId = record.getSpanId();
        if (spanId != null) {
            linkedHashMap2.put("spanId", spanId);
        }
        Integer traceFlags = record.getTraceFlags();
        if (traceFlags != null) {
            linkedHashMap2.put("flags", Integer.valueOf(traceFlags.intValue()));
        }
        return linkedHashMap2;
    }

    public final Map<String, Object> buildResourceAttributes(Map<String, ? extends Object> userResourceAttributes, String sdkName, String sdkVersion) {
        Intrinsics.checkNotNullParameter(userResourceAttributes, "userResourceAttributes");
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(userResourceAttributes);
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        linkedHashMap2.put("telemetry.sdk.name", sdkName);
        linkedHashMap2.put("telemetry.sdk.version", sdkVersion);
        return linkedHashMap2;
    }

    public final Map<String, Object> buildPayload(List<PostHogLogRecord> records, Map<String, ? extends Object> resourceAttributes, String sdkName, String sdkVersion) {
        Intrinsics.checkNotNullParameter(records, "records");
        Intrinsics.checkNotNullParameter(resourceAttributes, "resourceAttributes");
        Intrinsics.checkNotNullParameter(sdkName, "sdkName");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Map<String, Object> mapBuildResourceAttributes = buildResourceAttributes(resourceAttributes, sdkName, sdkVersion);
        List<PostHogLogRecord> list = records;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.buildLogRecord((PostHogLogRecord) it.next()));
        }
        return MapsKt.mapOf(TuplesKt.to("resourceLogs", CollectionsKt.listOf(MapsKt.mapOf(TuplesKt.to("resource", MapsKt.mapOf(TuplesKt.to("attributes", toKeyValueList(mapBuildResourceAttributes)))), TuplesKt.to("scopeLogs", CollectionsKt.listOf(MapsKt.mapOf(TuplesKt.to("scope", MapsKt.mapOf(TuplesKt.to("name", sdkName), TuplesKt.to("version", sdkVersion))), TuplesKt.to("logRecords", arrayList))))))));
    }
}
