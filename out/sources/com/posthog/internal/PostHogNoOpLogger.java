package com.posthog.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogNoOpLogger.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/posthog/internal/PostHogNoOpLogger;", "Lcom/posthog/internal/PostHogLogger;", "<init>", "()V", "log", "", "message", "", "isEnabled", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogNoOpLogger implements PostHogLogger {
    @Override // com.posthog.internal.PostHogLogger
    public boolean isEnabled() {
        return false;
    }

    @Override // com.posthog.internal.PostHogLogger
    public void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
