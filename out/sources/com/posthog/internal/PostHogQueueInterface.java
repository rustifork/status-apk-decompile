package com.posthog.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogQueueInterface.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0004H&J\b\u0010\t\u001a\u00020\u0004H&J\b\u0010\n\u001a\u00020\u0004H&¨\u0006\u000b"}, d2 = {"Lcom/posthog/internal/PostHogQueueInterface;", "Record", "", "add", "", "record", "(Ljava/lang/Object;)V", "flush", "start", "stop", "clear", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogQueueInterface<Record> {
    void add(Record record);

    void clear();

    void flush();

    void start();

    void stop();
}
