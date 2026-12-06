package com.posthog.internal.surveys;

import com.posthog.surveys.LinkSurveyQuestion;
import com.posthog.surveys.MultipleSurveyQuestion;
import com.posthog.surveys.RatingSurveyQuestion;
import com.posthog.surveys.SingleSurveyQuestion;
import com.posthog.surveys.Survey;
import com.posthog.surveys.SurveyAppearance;
import com.posthog.surveys.SurveyQuestion;
import com.posthog.surveys.SurveyQuestionTranslation;
import com.posthog.surveys.SurveyTranslation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SurveyTranslationApplier.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0002\u001a\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\rH\u0002¨\u0006\u000e"}, d2 = {"resolveSurveyTranslations", "Lcom/posthog/internal/surveys/ResolvedSurveyTranslations;", "survey", "Lcom/posthog/surveys/Survey;", "targetLanguage", "", "surveyTranslationChangesAnything", "", "translation", "Lcom/posthog/surveys/SurveyTranslation;", "questionTranslationChangesAnything", "question", "Lcom/posthog/surveys/SurveyQuestion;", "Lcom/posthog/surveys/SurveyQuestionTranslation;", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SurveyTranslationApplierKt {
    public static final ResolvedSurveyTranslations resolveSurveyTranslations(Survey survey, String str) {
        Map<String, SurveyQuestionTranslation> translations;
        Map<String, SurveyTranslation> translations2;
        Intrinsics.checkNotNullParameter(survey, "survey");
        List<SurveyQuestion> questions = survey.getQuestions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(questions, 10));
        Iterator<T> it = questions.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(null);
        }
        ResolvedSurveyTranslations resolvedSurveyTranslations = new ResolvedSurveyTranslations(null, null, arrayList);
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return resolvedSurveyTranslations;
        }
        String strFindBestTranslationMatch = SurveyLanguageDetectionKt.findBestTranslationMatch(survey.getTranslations(), str);
        SurveyTranslation surveyTranslation = (strFindBestTranslationMatch == null || (translations2 = survey.getTranslations()) == null) ? null : translations2.get(strFindBestTranslationMatch);
        boolean z = surveyTranslation != null && surveyTranslationChangesAnything(survey, surveyTranslation);
        List<SurveyQuestion> questions2 = survey.getQuestions();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(questions2, 10));
        String str3 = null;
        for (SurveyQuestion surveyQuestion : questions2) {
            String strFindBestTranslationMatch2 = SurveyLanguageDetectionKt.findBestTranslationMatch(surveyQuestion.getTranslations(), str);
            SurveyQuestionTranslation surveyQuestionTranslation = (strFindBestTranslationMatch2 == null || (translations = surveyQuestion.getTranslations()) == null) ? null : translations.get(strFindBestTranslationMatch2);
            if (surveyQuestionTranslation == null || !questionTranslationChangesAnything(surveyQuestion, surveyQuestionTranslation)) {
                surveyQuestionTranslation = null;
            } else if (str3 == null) {
                str3 = strFindBestTranslationMatch2;
            }
            arrayList2.add(surveyQuestionTranslation);
        }
        ArrayList arrayList3 = arrayList2;
        if (!z && str3 == null) {
            return resolvedSurveyTranslations;
        }
        if (!z) {
            strFindBestTranslationMatch = str3;
        }
        return new ResolvedSurveyTranslations(strFindBestTranslationMatch, z ? surveyTranslation : null, arrayList3);
    }

    private static final boolean surveyTranslationChangesAnything(Survey survey, SurveyTranslation surveyTranslation) {
        if (surveyTranslation.getName() != null && !Intrinsics.areEqual(surveyTranslation.getName(), survey.getName())) {
            return true;
        }
        SurveyAppearance appearance = survey.getAppearance();
        if (surveyTranslation.getThankYouMessageHeader() != null) {
            if (!Intrinsics.areEqual(surveyTranslation.getThankYouMessageHeader(), appearance != null ? appearance.getThankYouMessageHeader() : null)) {
                return true;
            }
        }
        if (surveyTranslation.getThankYouMessageDescription() != null) {
            if (!Intrinsics.areEqual(surveyTranslation.getThankYouMessageDescription(), appearance != null ? appearance.getThankYouMessageDescription() : null)) {
                return true;
            }
        }
        if (surveyTranslation.getThankYouMessageCloseButtonText() != null) {
            return !Intrinsics.areEqual(surveyTranslation.getThankYouMessageCloseButtonText(), appearance != null ? appearance.getThankYouMessageCloseButtonText() : null);
        }
        return false;
    }

    private static final boolean questionTranslationChangesAnything(SurveyQuestion surveyQuestion, SurveyQuestionTranslation surveyQuestionTranslation) {
        if (surveyQuestionTranslation.getQuestion() != null && !Intrinsics.areEqual(surveyQuestionTranslation.getQuestion(), surveyQuestion.getQuestion())) {
            return true;
        }
        if (surveyQuestionTranslation.getDescription() != null && !Intrinsics.areEqual(surveyQuestionTranslation.getDescription(), surveyQuestion.getDescription())) {
            return true;
        }
        if (surveyQuestionTranslation.getButtonText() != null && !Intrinsics.areEqual(surveyQuestionTranslation.getButtonText(), surveyQuestion.getButtonText())) {
            return true;
        }
        if (surveyQuestion instanceof LinkSurveyQuestion) {
            return (surveyQuestionTranslation.getLink() == null || Intrinsics.areEqual(surveyQuestionTranslation.getLink(), ((LinkSurveyQuestion) surveyQuestion).getLink())) ? false : true;
        }
        if (!(surveyQuestion instanceof RatingSurveyQuestion)) {
            return surveyQuestion instanceof SingleSurveyQuestion ? (surveyQuestionTranslation.getChoices() == null || Intrinsics.areEqual(surveyQuestionTranslation.getChoices(), ((SingleSurveyQuestion) surveyQuestion).getChoices())) ? false : true : (!(surveyQuestion instanceof MultipleSurveyQuestion) || surveyQuestionTranslation.getChoices() == null || Intrinsics.areEqual(surveyQuestionTranslation.getChoices(), ((MultipleSurveyQuestion) surveyQuestion).getChoices())) ? false : true;
        }
        if (surveyQuestionTranslation.getLowerBoundLabel() == null || Intrinsics.areEqual(surveyQuestionTranslation.getLowerBoundLabel(), ((RatingSurveyQuestion) surveyQuestion).getLowerBoundLabel())) {
            return (surveyQuestionTranslation.getUpperBoundLabel() == null || Intrinsics.areEqual(surveyQuestionTranslation.getUpperBoundLabel(), ((RatingSurveyQuestion) surveyQuestion).getUpperBoundLabel())) ? false : true;
        }
        return true;
    }
}
