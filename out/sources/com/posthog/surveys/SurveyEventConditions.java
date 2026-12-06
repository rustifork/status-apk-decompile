package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyEventConditions.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J*\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/posthog/surveys/SurveyEventConditions;", "", "repeatedActivation", "", "values", "", "Lcom/posthog/surveys/SurveyEventCondition;", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;)V", "getRepeatedActivation", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getValues", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/List;)Lcom/posthog/surveys/SurveyEventConditions;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SurveyEventConditions {
    private final Boolean repeatedActivation;
    private final List<SurveyEventCondition> values;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyEventConditions copy$default(SurveyEventConditions surveyEventConditions, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = surveyEventConditions.repeatedActivation;
        }
        if ((i & 2) != 0) {
            list = surveyEventConditions.values;
        }
        return surveyEventConditions.copy(bool, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getRepeatedActivation() {
        return this.repeatedActivation;
    }

    public final List<SurveyEventCondition> component2() {
        return this.values;
    }

    public final SurveyEventConditions copy(Boolean repeatedActivation, List<SurveyEventCondition> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        return new SurveyEventConditions(repeatedActivation, values);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyEventConditions)) {
            return false;
        }
        SurveyEventConditions surveyEventConditions = (SurveyEventConditions) other;
        return Intrinsics.areEqual(this.repeatedActivation, surveyEventConditions.repeatedActivation) && Intrinsics.areEqual(this.values, surveyEventConditions.values);
    }

    public int hashCode() {
        Boolean bool = this.repeatedActivation;
        return ((bool == null ? 0 : bool.hashCode()) * 31) + this.values.hashCode();
    }

    public String toString() {
        return "SurveyEventConditions(repeatedActivation=" + this.repeatedActivation + ", values=" + this.values + ')';
    }

    public SurveyEventConditions(Boolean bool, List<SurveyEventCondition> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.repeatedActivation = bool;
        this.values = values;
    }

    public final Boolean getRepeatedActivation() {
        return this.repeatedActivation;
    }

    public final List<SurveyEventCondition> getValues() {
        return this.values;
    }
}
