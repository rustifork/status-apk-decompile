package com.posthog.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogFeatureFlagCalledProvider.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H&¨\u0006\u0007"}, d2 = {"Lcom/posthog/internal/PostHogFeatureFlagCalledProvider;", "", "onFeatureFlagCalled", "", "flagKey", "", "flagValue", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogFeatureFlagCalledProvider {
    void onFeatureFlagCalled(String flagKey, Object flagValue);
}
