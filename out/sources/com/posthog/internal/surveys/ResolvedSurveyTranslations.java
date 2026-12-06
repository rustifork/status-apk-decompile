package com.posthog.internal.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.posthog.surveys.SurveyQuestionTranslation;
import com.posthog.surveys.SurveyTranslation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResolvedSurveyTranslations.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/posthog/internal/surveys/ResolvedSurveyTranslations;", "", "matchedKey", "", "survey", "Lcom/posthog/surveys/SurveyTranslation;", "questions", "", "Lcom/posthog/surveys/SurveyQuestionTranslation;", "<init>", "(Ljava/lang/String;Lcom/posthog/surveys/SurveyTranslation;Ljava/util/List;)V", "getMatchedKey", "()Ljava/lang/String;", "getSurvey", "()Lcom/posthog/surveys/SurveyTranslation;", "getQuestions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ResolvedSurveyTranslations {
    private final String matchedKey;
    private final List<SurveyQuestionTranslation> questions;
    private final SurveyTranslation survey;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResolvedSurveyTranslations copy$default(ResolvedSurveyTranslations resolvedSurveyTranslations, String str, SurveyTranslation surveyTranslation, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resolvedSurveyTranslations.matchedKey;
        }
        if ((i & 2) != 0) {
            surveyTranslation = resolvedSurveyTranslations.survey;
        }
        if ((i & 4) != 0) {
            list = resolvedSurveyTranslations.questions;
        }
        return resolvedSurveyTranslations.copy(str, surveyTranslation, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMatchedKey() {
        return this.matchedKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SurveyTranslation getSurvey() {
        return this.survey;
    }

    public final List<SurveyQuestionTranslation> component3() {
        return this.questions;
    }

    public final ResolvedSurveyTranslations copy(String matchedKey, SurveyTranslation survey, List<SurveyQuestionTranslation> questions) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        return new ResolvedSurveyTranslations(matchedKey, survey, questions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedSurveyTranslations)) {
            return false;
        }
        ResolvedSurveyTranslations resolvedSurveyTranslations = (ResolvedSurveyTranslations) other;
        return Intrinsics.areEqual(this.matchedKey, resolvedSurveyTranslations.matchedKey) && Intrinsics.areEqual(this.survey, resolvedSurveyTranslations.survey) && Intrinsics.areEqual(this.questions, resolvedSurveyTranslations.questions);
    }

    public int hashCode() {
        String str = this.matchedKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SurveyTranslation surveyTranslation = this.survey;
        return ((iHashCode + (surveyTranslation != null ? surveyTranslation.hashCode() : 0)) * 31) + this.questions.hashCode();
    }

    public String toString() {
        return "ResolvedSurveyTranslations(matchedKey=" + this.matchedKey + ", survey=" + this.survey + ", questions=" + this.questions + ')';
    }

    public ResolvedSurveyTranslations(String str, SurveyTranslation surveyTranslation, List<SurveyQuestionTranslation> questions) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        this.matchedKey = str;
        this.survey = surveyTranslation;
        this.questions = questions;
    }

    public final String getMatchedKey() {
        return this.matchedKey;
    }

    public final SurveyTranslation getSurvey() {
        return this.survey;
    }

    public final List<SurveyQuestionTranslation> getQuestions() {
        return this.questions;
    }
}
