package com.posthog.errortracking;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogErrorTrackingConfig.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/posthog/errortracking/PostHogErrorTrackingConfig;", "", "autoCapture", "", "inAppIncludes", "", "", "exceptionSteps", "Lcom/posthog/errortracking/PostHogExceptionStepsConfig;", "<init>", "(ZLjava/util/List;Lcom/posthog/errortracking/PostHogExceptionStepsConfig;)V", "getAutoCapture", "()Z", "setAutoCapture", "(Z)V", "getInAppIncludes", "()Ljava/util/List;", "getExceptionSteps", "()Lcom/posthog/errortracking/PostHogExceptionStepsConfig;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogErrorTrackingConfig {
    private boolean autoCapture;
    private final PostHogExceptionStepsConfig exceptionSteps;
    private final List<String> inAppIncludes;

    public PostHogErrorTrackingConfig() {
        this(false, null, null, 7, null);
    }

    public PostHogErrorTrackingConfig(boolean z) {
        this(z, null, null, 6, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostHogErrorTrackingConfig(boolean z, List<String> inAppIncludes) {
        this(z, inAppIncludes, null, 4, null);
        Intrinsics.checkNotNullParameter(inAppIncludes, "inAppIncludes");
    }

    public PostHogErrorTrackingConfig(boolean z, List<String> inAppIncludes, PostHogExceptionStepsConfig exceptionSteps) {
        Intrinsics.checkNotNullParameter(inAppIncludes, "inAppIncludes");
        Intrinsics.checkNotNullParameter(exceptionSteps, "exceptionSteps");
        this.autoCapture = z;
        this.inAppIncludes = inAppIncludes;
        this.exceptionSteps = exceptionSteps;
    }

    public final boolean getAutoCapture() {
        return this.autoCapture;
    }

    public final void setAutoCapture(boolean z) {
        this.autoCapture = z;
    }

    public /* synthetic */ PostHogErrorTrackingConfig(boolean z, ArrayList arrayList, PostHogExceptionStepsConfig postHogExceptionStepsConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? new ArrayList() : arrayList, (i & 4) != 0 ? new PostHogExceptionStepsConfig(false, 0, 3, null) : postHogExceptionStepsConfig);
    }

    public final List<String> getInAppIncludes() {
        return this.inAppIncludes;
    }

    public final PostHogExceptionStepsConfig getExceptionSteps() {
        return this.exceptionSteps;
    }
}
