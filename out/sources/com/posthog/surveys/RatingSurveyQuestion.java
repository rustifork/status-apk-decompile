package com.posthog.surveys;

import kotlin.Metadata;

/* JADX INFO: compiled from: SurveyQuestion.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/posthog/surveys/RatingSurveyQuestion;", "Lcom/posthog/surveys/SurveyQuestion;", "display", "Lcom/posthog/surveys/SurveyRatingDisplayType;", "scale", "", "lowerBoundLabel", "", "upperBoundLabel", "<init>", "(Lcom/posthog/surveys/SurveyRatingDisplayType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getDisplay", "()Lcom/posthog/surveys/SurveyRatingDisplayType;", "getScale", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLowerBoundLabel", "()Ljava/lang/String;", "getUpperBoundLabel", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RatingSurveyQuestion extends SurveyQuestion {
    private final SurveyRatingDisplayType display;
    private final String lowerBoundLabel;
    private final Integer scale;
    private final String upperBoundLabel;

    public final SurveyRatingDisplayType getDisplay() {
        return this.display;
    }

    public final Integer getScale() {
        return this.scale;
    }

    public final String getLowerBoundLabel() {
        return this.lowerBoundLabel;
    }

    public final String getUpperBoundLabel() {
        return this.upperBoundLabel;
    }

    public RatingSurveyQuestion(SurveyRatingDisplayType surveyRatingDisplayType, Integer num, String str, String str2) {
        this.display = surveyRatingDisplayType;
        this.scale = num;
        this.lowerBoundLabel = str;
        this.upperBoundLabel = str2;
    }
}
