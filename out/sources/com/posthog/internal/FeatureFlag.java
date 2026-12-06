package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.hermes.intl.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlag.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018JP\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/posthog/internal/FeatureFlag;", "", "key", "", "enabled", "", Constants.SENSITIVITY_VARIANT, "metadata", "Lcom/posthog/internal/FeatureFlagMetadata;", "reason", "Lcom/posthog/internal/EvaluationReason;", "failed", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/posthog/internal/FeatureFlagMetadata;Lcom/posthog/internal/EvaluationReason;Ljava/lang/Boolean;)V", "getKey", "()Ljava/lang/String;", "getEnabled", "()Z", "getVariant", "getMetadata", "()Lcom/posthog/internal/FeatureFlagMetadata;", "getReason", "()Lcom/posthog/internal/EvaluationReason;", "getFailed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;ZLjava/lang/String;Lcom/posthog/internal/FeatureFlagMetadata;Lcom/posthog/internal/EvaluationReason;Ljava/lang/Boolean;)Lcom/posthog/internal/FeatureFlag;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeatureFlag {
    private final boolean enabled;
    private final Boolean failed;
    private final String key;
    private final FeatureFlagMetadata metadata;
    private final EvaluationReason reason;
    private final String variant;

    public static /* synthetic */ FeatureFlag copy$default(FeatureFlag featureFlag, String str, boolean z, String str2, FeatureFlagMetadata featureFlagMetadata, EvaluationReason evaluationReason, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = featureFlag.key;
        }
        if ((i & 2) != 0) {
            z = featureFlag.enabled;
        }
        if ((i & 4) != 0) {
            str2 = featureFlag.variant;
        }
        if ((i & 8) != 0) {
            featureFlagMetadata = featureFlag.metadata;
        }
        if ((i & 16) != 0) {
            evaluationReason = featureFlag.reason;
        }
        if ((i & 32) != 0) {
            bool = featureFlag.failed;
        }
        EvaluationReason evaluationReason2 = evaluationReason;
        Boolean bool2 = bool;
        return featureFlag.copy(str, z, str2, featureFlagMetadata, evaluationReason2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FeatureFlagMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final EvaluationReason getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getFailed() {
        return this.failed;
    }

    public final FeatureFlag copy(String key, boolean enabled, String variant, FeatureFlagMetadata metadata, EvaluationReason reason, Boolean failed) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new FeatureFlag(key, enabled, variant, metadata, reason, failed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlag)) {
            return false;
        }
        FeatureFlag featureFlag = (FeatureFlag) other;
        return Intrinsics.areEqual(this.key, featureFlag.key) && this.enabled == featureFlag.enabled && Intrinsics.areEqual(this.variant, featureFlag.variant) && Intrinsics.areEqual(this.metadata, featureFlag.metadata) && Intrinsics.areEqual(this.reason, featureFlag.reason) && Intrinsics.areEqual(this.failed, featureFlag.failed);
    }

    public int hashCode() {
        int iHashCode = ((this.key.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str = this.variant;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.metadata.hashCode()) * 31;
        EvaluationReason evaluationReason = this.reason;
        int iHashCode3 = (iHashCode2 + (evaluationReason == null ? 0 : evaluationReason.hashCode())) * 31;
        Boolean bool = this.failed;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "FeatureFlag(key=" + this.key + ", enabled=" + this.enabled + ", variant=" + this.variant + ", metadata=" + this.metadata + ", reason=" + this.reason + ", failed=" + this.failed + ')';
    }

    public FeatureFlag(String key, boolean z, String str, FeatureFlagMetadata metadata, EvaluationReason evaluationReason, Boolean bool) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.key = key;
        this.enabled = z;
        this.variant = str;
        this.metadata = metadata;
        this.reason = evaluationReason;
        this.failed = bool;
    }

    public /* synthetic */ FeatureFlag(String str, boolean z, String str2, FeatureFlagMetadata featureFlagMetadata, EvaluationReason evaluationReason, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, featureFlagMetadata, evaluationReason, (i & 32) != 0 ? null : bool);
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getVariant() {
        return this.variant;
    }

    public final FeatureFlagMetadata getMetadata() {
        return this.metadata;
    }

    public final EvaluationReason getReason() {
        return this.reason;
    }

    public final Boolean getFailed() {
        return this.failed;
    }
}
