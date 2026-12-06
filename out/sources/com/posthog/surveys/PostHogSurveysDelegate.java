package com.posthog.surveys;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: PostHogSurveysDelegate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J±\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052%\u0010\u0006\u001a!\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00030\u0007j\u0002`\n2Q\u0010\u000b\u001aM\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fj\u0002`\u00122%\u0010\u0013\u001a!\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00030\u0007j\u0002`\u0014H&J\b\u0010\u0015\u001a\u00020\u0003H&¨\u0006\u0016"}, d2 = {"Lcom/posthog/surveys/PostHogSurveysDelegate;", "", "renderSurvey", "", "survey", "Lcom/posthog/surveys/PostHogDisplaySurvey;", "onSurveyShown", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lcom/posthog/surveys/OnPostHogSurveyShown;", "onSurveyResponse", "Lkotlin/Function3;", "", FirebaseAnalytics.Param.INDEX, "Lcom/posthog/surveys/PostHogSurveyResponse;", "response", "Lcom/posthog/surveys/PostHogNextSurveyQuestion;", "Lcom/posthog/surveys/OnPostHogSurveyResponse;", "onSurveyClosed", "Lcom/posthog/surveys/OnPostHogSurveyClosed;", "cleanupSurveys", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogSurveysDelegate {
    void cleanupSurveys();

    void renderSurvey(PostHogDisplaySurvey survey, Function1<? super PostHogDisplaySurvey, Unit> onSurveyShown, Function3<? super PostHogDisplaySurvey, ? super Integer, ? super PostHogSurveyResponse, PostHogNextSurveyQuestion> onSurveyResponse, Function1<? super PostHogDisplaySurvey, Unit> onSurveyClosed);
}
