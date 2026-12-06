package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0004\u0005J\b\u0010\u0002\u001a\u00020\u0003H&\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/internal/PropertyValue;", "", "isEmpty", "", "PropertyGroups", "FlagProperties", "Lcom/posthog/internal/PropertyValue$FlagProperties;", "Lcom/posthog/internal/PropertyValue$PropertyGroups;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PropertyValue {
    boolean isEmpty();

    /* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/posthog/internal/PropertyValue$PropertyGroups;", "Lcom/posthog/internal/PropertyValue;", "values", "", "Lcom/posthog/internal/PropertyGroup;", "<init>", "(Ljava/util/List;)V", "getValues", "()Ljava/util/List;", "isEmpty", "", "component1", "copy", "equals", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PropertyGroups implements PropertyValue {
        private final List<PropertyGroup> values;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PropertyGroups copy$default(PropertyGroups propertyGroups, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = propertyGroups.values;
            }
            return propertyGroups.copy(list);
        }

        public final List<PropertyGroup> component1() {
            return this.values;
        }

        public final PropertyGroups copy(List<PropertyGroup> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            return new PropertyGroups(values);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyGroups) && Intrinsics.areEqual(this.values, ((PropertyGroups) other).values);
        }

        public int hashCode() {
            return this.values.hashCode();
        }

        public String toString() {
            return "PropertyGroups(values=" + this.values + ')';
        }

        public PropertyGroups(List<PropertyGroup> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            this.values = values;
        }

        public final List<PropertyGroup> getValues() {
            return this.values;
        }

        @Override // com.posthog.internal.PropertyValue
        public boolean isEmpty() {
            return this.values.isEmpty();
        }
    }

    /* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/posthog/internal/PropertyValue$FlagProperties;", "Lcom/posthog/internal/PropertyValue;", "values", "", "Lcom/posthog/internal/FlagProperty;", "<init>", "(Ljava/util/List;)V", "getValues", "()Ljava/util/List;", "isEmpty", "", "component1", "copy", "equals", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FlagProperties implements PropertyValue {
        private final List<FlagProperty> values;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FlagProperties copy$default(FlagProperties flagProperties, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = flagProperties.values;
            }
            return flagProperties.copy(list);
        }

        public final List<FlagProperty> component1() {
            return this.values;
        }

        public final FlagProperties copy(List<FlagProperty> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            return new FlagProperties(values);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlagProperties) && Intrinsics.areEqual(this.values, ((FlagProperties) other).values);
        }

        public int hashCode() {
            return this.values.hashCode();
        }

        public String toString() {
            return "FlagProperties(values=" + this.values + ')';
        }

        public FlagProperties(List<FlagProperty> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            this.values = values;
        }

        public final List<FlagProperty> getValues() {
            return this.values;
        }

        @Override // com.posthog.internal.PropertyValue
        public boolean isEmpty() {
            return this.values.isEmpty();
        }
    }
}
