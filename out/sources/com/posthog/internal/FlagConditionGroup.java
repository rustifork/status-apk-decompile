package com.posthog.internal;

import com.facebook.hermes.intl.Constants;
import com.google.gson.annotations.SerializedName;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/posthog/internal/FlagConditionGroup;", "", DiagnosticsEntry.PROPERTIES_KEY, "", "Lcom/posthog/internal/FlagProperty;", "rolloutPercentage", "", Constants.SENSITIVITY_VARIANT, "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "getProperties", "()Ljava/util/List;", "getRolloutPercentage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVariant", "()Ljava/lang/String;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlagConditionGroup {
    private final List<FlagProperty> properties;

    @SerializedName("rollout_percentage")
    private final Integer rolloutPercentage;
    private final String variant;

    public FlagConditionGroup(List<FlagProperty> list, Integer num, String str) {
        this.properties = list;
        this.rolloutPercentage = num;
        this.variant = str;
    }

    public final List<FlagProperty> getProperties() {
        return this.properties;
    }

    public final Integer getRolloutPercentage() {
        return this.rolloutPercentage;
    }

    public final String getVariant() {
        return this.variant;
    }
}
