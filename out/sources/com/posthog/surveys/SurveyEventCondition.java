package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyEventCondition.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/posthog/surveys/SurveyEventCondition;", "", "name", "", "propertyFilters", "", "Lcom/posthog/surveys/SurveyPropertyFilter;", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getPropertyFilters", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SurveyEventCondition {
    private final String name;
    private final Map<String, SurveyPropertyFilter> propertyFilters;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyEventCondition copy$default(SurveyEventCondition surveyEventCondition, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = surveyEventCondition.name;
        }
        if ((i & 2) != 0) {
            map = surveyEventCondition.propertyFilters;
        }
        return surveyEventCondition.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Map<String, SurveyPropertyFilter> component2() {
        return this.propertyFilters;
    }

    public final SurveyEventCondition copy(String name, Map<String, SurveyPropertyFilter> propertyFilters) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SurveyEventCondition(name, propertyFilters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyEventCondition)) {
            return false;
        }
        SurveyEventCondition surveyEventCondition = (SurveyEventCondition) other;
        return Intrinsics.areEqual(this.name, surveyEventCondition.name) && Intrinsics.areEqual(this.propertyFilters, surveyEventCondition.propertyFilters);
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        Map<String, SurveyPropertyFilter> map = this.propertyFilters;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "SurveyEventCondition(name=" + this.name + ", propertyFilters=" + this.propertyFilters + ')';
    }

    public SurveyEventCondition(String name, Map<String, SurveyPropertyFilter> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.propertyFilters = map;
    }

    public /* synthetic */ SurveyEventCondition(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : map);
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, SurveyPropertyFilter> getPropertyFilters() {
        return this.propertyFilters;
    }
}
