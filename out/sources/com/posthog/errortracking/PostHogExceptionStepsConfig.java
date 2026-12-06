package com.posthog.errortracking;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PostHogExceptionStepsConfig.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/posthog/errortracking/PostHogExceptionStepsConfig;", "", "enabled", "", "maxBytes", "", "<init>", "(ZI)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getMaxBytes", "()I", "setMaxBytes", "(I)V", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogExceptionStepsConfig {
    private boolean enabled;
    private int maxBytes;

    /* JADX WARN: Multi-variable type inference failed */
    public PostHogExceptionStepsConfig() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    public PostHogExceptionStepsConfig(boolean z) {
        this(z, 0, 2, null);
    }

    public PostHogExceptionStepsConfig(boolean z, int i) {
        this.enabled = z;
        this.maxBytes = i;
    }

    public /* synthetic */ PostHogExceptionStepsConfig(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? 32768 : i);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final int getMaxBytes() {
        return this.maxBytes;
    }

    public final void setMaxBytes(int i) {
        this.maxBytes = i;
    }
}
