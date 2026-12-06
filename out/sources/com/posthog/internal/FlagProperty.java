package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003JZ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/posthog/internal/FlagProperty;", "", "key", "", "propertyValue", "propertyOperator", "Lcom/posthog/internal/PropertyOperator;", "type", "Lcom/posthog/internal/PropertyType;", "negation", "", "dependencyChain", "", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Lcom/posthog/internal/PropertyOperator;Lcom/posthog/internal/PropertyType;Ljava/lang/Boolean;Ljava/util/List;)V", "getKey", "()Ljava/lang/String;", "getPropertyValue", "()Ljava/lang/Object;", "getPropertyOperator", "()Lcom/posthog/internal/PropertyOperator;", "getType", "()Lcom/posthog/internal/PropertyType;", "getNegation", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDependencyChain", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Object;Lcom/posthog/internal/PropertyOperator;Lcom/posthog/internal/PropertyType;Ljava/lang/Boolean;Ljava/util/List;)Lcom/posthog/internal/FlagProperty;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FlagProperty {

    @SerializedName("dependency_chain")
    private final List<String> dependencyChain;
    private final String key;
    private final Boolean negation;

    @SerializedName("operator")
    private final PropertyOperator propertyOperator;

    @SerializedName("value")
    private final Object propertyValue;
    private final PropertyType type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlagProperty copy$default(FlagProperty flagProperty, String str, Object obj, PropertyOperator propertyOperator, PropertyType propertyType, Boolean bool, List list, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = flagProperty.key;
        }
        if ((i & 2) != 0) {
            obj = flagProperty.propertyValue;
        }
        if ((i & 4) != 0) {
            propertyOperator = flagProperty.propertyOperator;
        }
        if ((i & 8) != 0) {
            propertyType = flagProperty.type;
        }
        if ((i & 16) != 0) {
            bool = flagProperty.negation;
        }
        if ((i & 32) != 0) {
            list = flagProperty.dependencyChain;
        }
        Boolean bool2 = bool;
        List list2 = list;
        return flagProperty.copy(str, obj, propertyOperator, propertyType, bool2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getPropertyValue() {
        return this.propertyValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PropertyOperator getPropertyOperator() {
        return this.propertyOperator;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PropertyType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getNegation() {
        return this.negation;
    }

    public final List<String> component6() {
        return this.dependencyChain;
    }

    public final FlagProperty copy(String key, Object propertyValue, PropertyOperator propertyOperator, PropertyType type, Boolean negation, List<String> dependencyChain) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new FlagProperty(key, propertyValue, propertyOperator, type, negation, dependencyChain);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlagProperty)) {
            return false;
        }
        FlagProperty flagProperty = (FlagProperty) other;
        return Intrinsics.areEqual(this.key, flagProperty.key) && Intrinsics.areEqual(this.propertyValue, flagProperty.propertyValue) && this.propertyOperator == flagProperty.propertyOperator && this.type == flagProperty.type && Intrinsics.areEqual(this.negation, flagProperty.negation) && Intrinsics.areEqual(this.dependencyChain, flagProperty.dependencyChain);
    }

    public int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        Object obj = this.propertyValue;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        PropertyOperator propertyOperator = this.propertyOperator;
        int iHashCode3 = (iHashCode2 + (propertyOperator == null ? 0 : propertyOperator.hashCode())) * 31;
        PropertyType propertyType = this.type;
        int iHashCode4 = (iHashCode3 + (propertyType == null ? 0 : propertyType.hashCode())) * 31;
        Boolean bool = this.negation;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list = this.dependencyChain;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "FlagProperty(key=" + this.key + ", propertyValue=" + this.propertyValue + ", propertyOperator=" + this.propertyOperator + ", type=" + this.type + ", negation=" + this.negation + ", dependencyChain=" + this.dependencyChain + ')';
    }

    public FlagProperty(String key, Object obj, PropertyOperator propertyOperator, PropertyType propertyType, Boolean bool, List<String> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.propertyValue = obj;
        this.propertyOperator = propertyOperator;
        this.type = propertyType;
        this.negation = bool;
        this.dependencyChain = list;
    }

    public final String getKey() {
        return this.key;
    }

    public final Object getPropertyValue() {
        return this.propertyValue;
    }

    public final PropertyOperator getPropertyOperator() {
        return this.propertyOperator;
    }

    public final PropertyType getType() {
        return this.type;
    }

    public final Boolean getNegation() {
        return this.negation;
    }

    public final List<String> getDependencyChain() {
        return this.dependencyChain;
    }
}
