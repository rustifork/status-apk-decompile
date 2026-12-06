package com.posthog.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogLogger.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/posthog/internal/PostHogLogger;", "", "log", "", "message", "", "isEnabled", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogLogger {
    boolean isEnabled();

    void log(String message);
}
