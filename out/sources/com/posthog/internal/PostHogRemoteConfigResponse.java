package com.posthog.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PostHogRemoteConfigResponse.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/posthog/internal/PostHogRemoteConfigResponse;", "", "sessionRecording", "surveys", "hasFeatureFlags", "", "errorTracking", "capturePerformance", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Object;)V", "getSessionRecording", "()Ljava/lang/Object;", "getSurveys", "getHasFeatureFlags", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getErrorTracking", "getCapturePerformance", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class PostHogRemoteConfigResponse {
    private final Object capturePerformance;
    private final Object errorTracking;
    private final Boolean hasFeatureFlags;
    private final Object sessionRecording;
    private final Object surveys;

    public PostHogRemoteConfigResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public PostHogRemoteConfigResponse(Object obj, Object obj2, Boolean bool, Object obj3, Object obj4) {
        this.sessionRecording = obj;
        this.surveys = obj2;
        this.hasFeatureFlags = bool;
        this.errorTracking = obj3;
        this.capturePerformance = obj4;
    }

    public /* synthetic */ PostHogRemoteConfigResponse(Object obj, Object obj2, Boolean bool, Object obj3, Object obj4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : obj, (i & 2) != 0 ? false : obj2, (i & 4) != 0 ? false : bool, (i & 8) != 0 ? false : obj3, (i & 16) != 0 ? false : obj4);
    }

    public final Object getSessionRecording() {
        return this.sessionRecording;
    }

    public final Object getSurveys() {
        return this.surveys;
    }

    public final Boolean getHasFeatureFlags() {
        return this.hasFeatureFlags;
    }

    public final Object getErrorTracking() {
        return this.errorTracking;
    }

    public final Object getCapturePerformance() {
        return this.capturePerformance;
    }
}
