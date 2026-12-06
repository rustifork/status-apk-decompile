package com.posthog.internal.errortracking;

import com.google.gson.reflect.TypeToken;
import com.posthog.internal.PostHogLogger;
import com.posthog.internal.PostHogSerializer;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogExceptionStepsBuffer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016J\u001a\u0010\u0017\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0018J\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00160\u001aJ\u0006\u0010\u001b\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/posthog/internal/errortracking/PostHogExceptionStepsBuffer;", "", "maxBytes", "", "serializer", "Lcom/posthog/internal/PostHogSerializer;", "logger", "Lcom/posthog/internal/PostHogLogger;", "<init>", "(ILcom/posthog/internal/PostHogSerializer;Lcom/posthog/internal/PostHogLogger;)V", "lock", "steps", "Lkotlin/collections/ArrayDeque;", "Lcom/posthog/internal/errortracking/PostHogExceptionStepsBuffer$Entry;", "totalBytes", "add", "", "message", "", "timestamp", "Ljava/util/Date;", DiagnosticsEntry.PROPERTIES_KEY, "", "attachTo", "", "snapshot", "", "clear", "Entry", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogExceptionStepsBuffer {
    public static final String MESSAGE_KEY = "$message";
    public static final String STEPS_KEY = "$exception_steps";
    public static final String TIMESTAMP_KEY = "$timestamp";
    private final Object lock;
    private final PostHogLogger logger;
    private final int maxBytes;
    private final PostHogSerializer serializer;
    private final ArrayDeque<Entry> steps;
    private int totalBytes;
    private static final Type mapType = new TypeToken<Map<String, ? extends Object>>() { // from class: com.posthog.internal.errortracking.PostHogExceptionStepsBuffer$Companion$mapType$1
    }.getType();

    public PostHogExceptionStepsBuffer(int i, PostHogSerializer serializer, PostHogLogger logger) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.maxBytes = i;
        this.serializer = serializer;
        this.logger = logger;
        this.lock = new Object();
        this.steps = new ArrayDeque<>();
    }

    /* JADX INFO: compiled from: PostHogExceptionStepsBuffer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/posthog/internal/errortracking/PostHogExceptionStepsBuffer$Entry;", "", "step", "", "", "bytes", "", "<init>", "(Ljava/util/Map;I)V", "getStep", "()Ljava/util/Map;", "getBytes", "()I", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Entry {
        private final int bytes;
        private final Map<String, Object> step;

        public Entry(Map<String, ? extends Object> step, int i) {
            Intrinsics.checkNotNullParameter(step, "step");
            this.step = step;
            this.bytes = i;
        }

        public final int getBytes() {
            return this.bytes;
        }

        public final Map<String, Object> getStep() {
            return this.step;
        }
    }

    public final void add(String message, Date timestamp, Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        try {
            if (StringsKt.isBlank(message)) {
                this.logger.log("Exception step ignored: message is empty.");
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (properties != null) {
                for (Map.Entry<String, ? extends Object> entry : properties.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (Intrinsics.areEqual(key, MESSAGE_KEY) || Intrinsics.areEqual(key, TIMESTAMP_KEY)) {
                        this.logger.log("Exception step property '" + key + "' is reserved and was stripped.");
                    } else {
                        linkedHashMap.put(key, value);
                    }
                }
            }
            linkedHashMap.put(MESSAGE_KEY, message);
            linkedHashMap.put(TIMESTAMP_KEY, timestamp);
            String json = this.serializer.getGson().toJson(linkedHashMap, mapType);
            Intrinsics.checkNotNull(json);
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length = bytes.length;
            if (length > this.maxBytes) {
                this.logger.log("Exception step skipped: it is larger than maxBytes (" + this.maxBytes + ").");
                return;
            }
            Object objDeserializeString = this.serializer.deserializeString(json);
            Map map = objDeserializeString instanceof Map ? (Map) objDeserializeString : null;
            if (map == null) {
                this.logger.log("Exception step skipped: could not normalize it to JSON.");
                return;
            }
            synchronized (this.lock) {
                this.steps.addLast(new Entry(map, length));
                this.totalBytes += length;
                while (this.totalBytes > this.maxBytes && !this.steps.isEmpty()) {
                    this.totalBytes -= this.steps.removeFirst().getBytes();
                }
                Unit unit = Unit.INSTANCE;
            }
        } catch (Throwable th) {
            this.logger.log("Exception step skipped, failed to record it: " + th + '.');
        }
    }

    public final void attachTo(Map<String, Object> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        if (properties.containsKey(STEPS_KEY)) {
            return;
        }
        List<Map<String, Object>> listSnapshot = snapshot();
        if (listSnapshot.isEmpty()) {
            return;
        }
        properties.put(STEPS_KEY, listSnapshot);
    }

    public final List<Map<String, Object>> snapshot() {
        ArrayList arrayList;
        synchronized (this.lock) {
            ArrayDeque<Entry> arrayDeque = this.steps;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayDeque, 10));
            Iterator<Entry> it = arrayDeque.iterator();
            while (it.hasNext()) {
                arrayList2.add(new LinkedHashMap(it.next().getStep()));
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public final void clear() {
        synchronized (this.lock) {
            this.steps.clear();
            this.totalBytes = 0;
            Unit unit = Unit.INSTANCE;
        }
    }
}
