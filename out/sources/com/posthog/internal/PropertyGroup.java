package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/posthog/internal/PropertyGroup;", "", "type", "Lcom/posthog/internal/LogicalOperator;", "values", "Lcom/posthog/internal/PropertyValue;", "<init>", "(Lcom/posthog/internal/LogicalOperator;Lcom/posthog/internal/PropertyValue;)V", "getType", "()Lcom/posthog/internal/LogicalOperator;", "getValues", "()Lcom/posthog/internal/PropertyValue;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PropertyGroup {
    private final LogicalOperator type;
    private final PropertyValue values;

    public static /* synthetic */ PropertyGroup copy$default(PropertyGroup propertyGroup, LogicalOperator logicalOperator, PropertyValue propertyValue, int i, Object obj) {
        if ((i & 1) != 0) {
            logicalOperator = propertyGroup.type;
        }
        if ((i & 2) != 0) {
            propertyValue = propertyGroup.values;
        }
        return propertyGroup.copy(logicalOperator, propertyValue);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LogicalOperator getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PropertyValue getValues() {
        return this.values;
    }

    public final PropertyGroup copy(LogicalOperator type, PropertyValue values) {
        return new PropertyGroup(type, values);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyGroup)) {
            return false;
        }
        PropertyGroup propertyGroup = (PropertyGroup) other;
        return this.type == propertyGroup.type && Intrinsics.areEqual(this.values, propertyGroup.values);
    }

    public int hashCode() {
        LogicalOperator logicalOperator = this.type;
        int iHashCode = (logicalOperator == null ? 0 : logicalOperator.hashCode()) * 31;
        PropertyValue propertyValue = this.values;
        return iHashCode + (propertyValue != null ? propertyValue.hashCode() : 0);
    }

    public String toString() {
        return "PropertyGroup(type=" + this.type + ", values=" + this.values + ')';
    }

    public PropertyGroup(LogicalOperator logicalOperator, PropertyValue propertyValue) {
        this.type = logicalOperator;
        this.values = propertyValue;
    }

    public final LogicalOperator getType() {
        return this.type;
    }

    public final PropertyValue getValues() {
        return this.values;
    }
}
