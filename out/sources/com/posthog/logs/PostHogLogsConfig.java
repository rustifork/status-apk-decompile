package com.posthog.logs;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogLogsConfig.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020-J\u000e\u00105\u001a\u0002032\u0006\u00104\u001a\u00020-J/\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u0002072\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u000203\u0018\u00010:H\u0000¢\u0006\u0002\b<R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\"\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\u001a\u0010%\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\u001a\u0010(\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020-0/8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006="}, d2 = {"Lcom/posthog/logs/PostHogLogsConfig;", "", "<init>", "()V", "serviceName", "", "getServiceName", "()Ljava/lang/String;", "setServiceName", "(Ljava/lang/String;)V", "serviceVersion", "getServiceVersion", "setServiceVersion", "environment", "getEnvironment", "setEnvironment", "resourceAttributes", "", "getResourceAttributes", "()Ljava/util/Map;", "setResourceAttributes", "(Ljava/util/Map;)V", "flushIntervalSeconds", "", "getFlushIntervalSeconds", "()I", "setFlushIntervalSeconds", "(I)V", "flushAt", "getFlushAt", "setFlushAt", "maxBatchSize", "getMaxBatchSize", "setMaxBatchSize", "maxBufferSize", "getMaxBufferSize", "setMaxBufferSize", "rateCapMaxLogs", "getRateCapMaxLogs", "setRateCapMaxLogs", "rateCapWindowSeconds", "getRateCapWindowSeconds", "setRateCapWindowSeconds", "beforeSend", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/posthog/logs/PostHogBeforeSendLog;", "beforeSendList", "", "getBeforeSendList", "()Ljava/util/List;", "addBeforeSend", "", "hook", "removeBeforeSend", "runBeforeSend", "Lcom/posthog/logs/PostHogLogRecord;", "record", "onHookError", "Lkotlin/Function1;", "", "runBeforeSend$posthog", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogLogsConfig {
    private String environment;
    private String serviceName;
    private String serviceVersion;
    private Map<String, ? extends Object> resourceAttributes = MapsKt.emptyMap();
    private int flushIntervalSeconds = 30;
    private int flushAt = 20;
    private int maxBatchSize = 50;
    private int maxBufferSize = 1000;
    private int rateCapMaxLogs = 500;
    private int rateCapWindowSeconds = 10;
    private final CopyOnWriteArrayList<PostHogBeforeSendLog> beforeSend = new CopyOnWriteArrayList<>();

    public final String getServiceName() {
        return this.serviceName;
    }

    public final void setServiceName(String str) {
        this.serviceName = str;
    }

    public final String getServiceVersion() {
        return this.serviceVersion;
    }

    public final void setServiceVersion(String str) {
        this.serviceVersion = str;
    }

    public final String getEnvironment() {
        return this.environment;
    }

    public final void setEnvironment(String str) {
        this.environment = str;
    }

    public final Map<String, Object> getResourceAttributes() {
        return this.resourceAttributes;
    }

    public final void setResourceAttributes(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.resourceAttributes = map;
    }

    public final int getFlushIntervalSeconds() {
        return this.flushIntervalSeconds;
    }

    public final void setFlushIntervalSeconds(int i) {
        this.flushIntervalSeconds = i;
    }

    public final int getFlushAt() {
        return this.flushAt;
    }

    public final void setFlushAt(int i) {
        this.flushAt = i;
    }

    public final int getMaxBatchSize() {
        return this.maxBatchSize;
    }

    public final void setMaxBatchSize(int i) {
        this.maxBatchSize = i;
    }

    public final int getMaxBufferSize() {
        return this.maxBufferSize;
    }

    public final void setMaxBufferSize(int i) {
        this.maxBufferSize = i;
    }

    public final int getRateCapMaxLogs() {
        return this.rateCapMaxLogs;
    }

    public final void setRateCapMaxLogs(int i) {
        this.rateCapMaxLogs = i;
    }

    public final int getRateCapWindowSeconds() {
        return this.rateCapWindowSeconds;
    }

    public final void setRateCapWindowSeconds(int i) {
        this.rateCapWindowSeconds = i;
    }

    public final List<PostHogBeforeSendLog> getBeforeSendList() {
        return CollectionsKt.toList(this.beforeSend);
    }

    public final void addBeforeSend(PostHogBeforeSendLog hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        this.beforeSend.add(hook);
    }

    public final void removeBeforeSend(PostHogBeforeSendLog hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        this.beforeSend.remove(hook);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostHogLogRecord runBeforeSend$posthog$default(PostHogLogsConfig postHogLogsConfig, PostHogLogRecord postHogLogRecord, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return postHogLogsConfig.runBeforeSend$posthog(postHogLogRecord, function1);
    }

    public final PostHogLogRecord runBeforeSend$posthog(PostHogLogRecord record, Function1<? super Throwable, Unit> onHookError) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (this.beforeSend.isEmpty()) {
            if (StringsKt.isBlank(record.getBody())) {
                return null;
            }
            return record;
        }
        Iterator<PostHogBeforeSendLog> it = this.beforeSend.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                record = it.next().run(record);
                if (record == null) {
                    return null;
                }
            } catch (Throwable th) {
                if (onHookError != null) {
                    onHookError.invoke(th);
                }
                return null;
            }
        }
        if (StringsKt.isBlank(record.getBody())) {
            return null;
        }
        return record;
    }
}
