package com.posthog.internal;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/posthog/internal/VariantDefinition;", "", "key", "", "rolloutPercentage", "", "<init>", "(Ljava/lang/String;D)V", "getKey", "()Ljava/lang/String;", "getRolloutPercentage", "()D", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VariantDefinition {
    private final String key;

    @SerializedName("rollout_percentage")
    private final double rolloutPercentage;

    public VariantDefinition(String key, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.rolloutPercentage = d;
    }

    public final String getKey() {
        return this.key;
    }

    public final double getRolloutPercentage() {
        return this.rolloutPercentage;
    }
}
