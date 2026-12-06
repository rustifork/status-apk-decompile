package com.posthog.surveys;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogDisplaySurveyQuestion.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/posthog/surveys/PostHogDisplayRatingQuestion;", "Lcom/posthog/surveys/PostHogDisplaySurveyQuestion;", "id", "", "question", "questionDescription", "questionDescriptionContentType", "Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;", "isOptional", "", "buttonText", "ratingType", "Lcom/posthog/surveys/PostHogDisplaySurveyRatingType;", "scaleLowerBound", "", "scaleUpperBound", "lowerBoundLabel", "upperBoundLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;ZLjava/lang/String;Lcom/posthog/surveys/PostHogDisplaySurveyRatingType;IILjava/lang/String;Ljava/lang/String;)V", "getRatingType", "()Lcom/posthog/surveys/PostHogDisplaySurveyRatingType;", "getScaleLowerBound", "()I", "getScaleUpperBound", "getLowerBoundLabel", "()Ljava/lang/String;", "getUpperBoundLabel", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogDisplayRatingQuestion extends PostHogDisplaySurveyQuestion {
    private final String lowerBoundLabel;
    private final PostHogDisplaySurveyRatingType ratingType;
    private final int scaleLowerBound;
    private final int scaleUpperBound;
    private final String upperBoundLabel;

    public final PostHogDisplaySurveyRatingType getRatingType() {
        return this.ratingType;
    }

    public final int getScaleLowerBound() {
        return this.scaleLowerBound;
    }

    public final int getScaleUpperBound() {
        return this.scaleUpperBound;
    }

    public final String getLowerBoundLabel() {
        return this.lowerBoundLabel;
    }

    public final String getUpperBoundLabel() {
        return this.upperBoundLabel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostHogDisplayRatingQuestion(String id, String question, String str, PostHogDisplaySurveyTextContentType questionDescriptionContentType, boolean z, String str2, PostHogDisplaySurveyRatingType ratingType, int i, int i2, String lowerBoundLabel, String upperBoundLabel) {
        super(id, question, str, questionDescriptionContentType, z, str2);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(questionDescriptionContentType, "questionDescriptionContentType");
        Intrinsics.checkNotNullParameter(ratingType, "ratingType");
        Intrinsics.checkNotNullParameter(lowerBoundLabel, "lowerBoundLabel");
        Intrinsics.checkNotNullParameter(upperBoundLabel, "upperBoundLabel");
        this.ratingType = ratingType;
        this.scaleLowerBound = i;
        this.scaleUpperBound = i2;
        this.lowerBoundLabel = lowerBoundLabel;
        this.upperBoundLabel = upperBoundLabel;
    }
}
