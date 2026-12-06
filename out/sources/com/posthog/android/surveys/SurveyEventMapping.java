package com.posthog.android.surveys;

import com.posthog.surveys.SurveyEventCondition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyEventMapping.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/posthog/android/surveys/SurveyEventMapping;", "", "surveyId", "", "condition", "Lcom/posthog/surveys/SurveyEventCondition;", "<init>", "(Ljava/lang/String;Lcom/posthog/surveys/SurveyEventCondition;)V", "getSurveyId", "()Ljava/lang/String;", "getCondition", "()Lcom/posthog/surveys/SurveyEventCondition;", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyEventMapping {
    private final SurveyEventCondition condition;
    private final String surveyId;

    public SurveyEventMapping(String surveyId, SurveyEventCondition condition) {
        Intrinsics.checkNotNullParameter(surveyId, "surveyId");
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.surveyId = surveyId;
        this.condition = condition;
    }

    public final String getSurveyId() {
        return this.surveyId;
    }

    public final SurveyEventCondition getCondition() {
        return this.condition;
    }
}
