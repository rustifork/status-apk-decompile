package com.posthog.internal;

import com.posthog.PostHogConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogPrintLogger.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/posthog/internal/PostHogPrintLogger;", "Lcom/posthog/internal/PostHogLogger;", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "log", "", "message", "", "isEnabled", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogPrintLogger implements PostHogLogger {
    private final PostHogConfig config;

    public PostHogPrintLogger(PostHogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @Override // com.posthog.internal.PostHogLogger
    public void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (isEnabled()) {
            System.out.println((Object) message);
        }
    }

    @Override // com.posthog.internal.PostHogLogger
    public boolean isEnabled() {
        return this.config.getDebug();
    }
}
