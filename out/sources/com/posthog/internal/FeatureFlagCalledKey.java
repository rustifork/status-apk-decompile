package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogFeatureFlagCalledCache.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/posthog/internal/FeatureFlagCalledKey;", "", "distinctId", "", "flagKey", "value", "groupsRepr", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getDistinctId", "()Ljava/lang/String;", "getFlagKey", "getValue", "()Ljava/lang/Object;", "getGroupsRepr", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeatureFlagCalledKey {
    private final String distinctId;
    private final String flagKey;
    private final String groupsRepr;
    private final Object value;

    public static /* synthetic */ FeatureFlagCalledKey copy$default(FeatureFlagCalledKey featureFlagCalledKey, String str, String str2, Object obj, String str3, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = featureFlagCalledKey.distinctId;
        }
        if ((i & 2) != 0) {
            str2 = featureFlagCalledKey.flagKey;
        }
        if ((i & 4) != 0) {
            obj = featureFlagCalledKey.value;
        }
        if ((i & 8) != 0) {
            str3 = featureFlagCalledKey.groupsRepr;
        }
        return featureFlagCalledKey.copy(str, str2, obj, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDistinctId() {
        return this.distinctId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFlagKey() {
        return this.flagKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroupsRepr() {
        return this.groupsRepr;
    }

    public final FeatureFlagCalledKey copy(String distinctId, String flagKey, Object value, String groupsRepr) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(flagKey, "flagKey");
        Intrinsics.checkNotNullParameter(groupsRepr, "groupsRepr");
        return new FeatureFlagCalledKey(distinctId, flagKey, value, groupsRepr);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlagCalledKey)) {
            return false;
        }
        FeatureFlagCalledKey featureFlagCalledKey = (FeatureFlagCalledKey) other;
        return Intrinsics.areEqual(this.distinctId, featureFlagCalledKey.distinctId) && Intrinsics.areEqual(this.flagKey, featureFlagCalledKey.flagKey) && Intrinsics.areEqual(this.value, featureFlagCalledKey.value) && Intrinsics.areEqual(this.groupsRepr, featureFlagCalledKey.groupsRepr);
    }

    public int hashCode() {
        int iHashCode = ((this.distinctId.hashCode() * 31) + this.flagKey.hashCode()) * 31;
        Object obj = this.value;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.groupsRepr.hashCode();
    }

    public String toString() {
        return "FeatureFlagCalledKey(distinctId=" + this.distinctId + ", flagKey=" + this.flagKey + ", value=" + this.value + ", groupsRepr=" + this.groupsRepr + ')';
    }

    public FeatureFlagCalledKey(String distinctId, String flagKey, Object obj, String groupsRepr) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(flagKey, "flagKey");
        Intrinsics.checkNotNullParameter(groupsRepr, "groupsRepr");
        this.distinctId = distinctId;
        this.flagKey = flagKey;
        this.value = obj;
        this.groupsRepr = groupsRepr;
    }

    public final String getDistinctId() {
        return this.distinctId;
    }

    public final String getFlagKey() {
        return this.flagKey;
    }

    public final Object getValue() {
        return this.value;
    }

    public final String getGroupsRepr() {
        return this.groupsRepr;
    }
}
