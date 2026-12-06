package com.posthog.surveys;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.posthog.PostHogConfig;
import com.posthog.internal.PostHogLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogSurveysDefaultDelegate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J±\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2%\u0010\n\u001a!\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00070\u000bj\u0002`\u000e2Q\u0010\u000f\u001aM\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0010j\u0002`\u00162%\u0010\u0017\u001a!\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00070\u000bj\u0002`\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/posthog/surveys/PostHogSurveysDefaultDelegate;", "Lcom/posthog/surveys/PostHogSurveysDelegate;", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "renderSurvey", "", "survey", "Lcom/posthog/surveys/PostHogDisplaySurvey;", "onSurveyShown", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lcom/posthog/surveys/OnPostHogSurveyShown;", "onSurveyResponse", "Lkotlin/Function3;", "", FirebaseAnalytics.Param.INDEX, "Lcom/posthog/surveys/PostHogSurveyResponse;", "response", "Lcom/posthog/surveys/PostHogNextSurveyQuestion;", "Lcom/posthog/surveys/OnPostHogSurveyResponse;", "onSurveyClosed", "Lcom/posthog/surveys/OnPostHogSurveyClosed;", "cleanupSurveys", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogSurveysDefaultDelegate implements PostHogSurveysDelegate {
    private PostHogConfig config;

    /* JADX WARN: Multi-variable type inference failed */
    public PostHogSurveysDefaultDelegate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PostHogSurveysDefaultDelegate(PostHogConfig postHogConfig) {
        this.config = postHogConfig;
    }

    public /* synthetic */ PostHogSurveysDefaultDelegate(PostHogConfig postHogConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : postHogConfig);
    }

    @Override // com.posthog.surveys.PostHogSurveysDelegate
    public void renderSurvey(PostHogDisplaySurvey survey, Function1<? super PostHogDisplaySurvey, Unit> onSurveyShown, Function3<? super PostHogDisplaySurvey, ? super Integer, ? super PostHogSurveyResponse, PostHogNextSurveyQuestion> onSurveyResponse, Function1<? super PostHogDisplaySurvey, Unit> onSurveyClosed) {
        PostHogLogger logger;
        PostHogLogger logger2;
        Intrinsics.checkNotNullParameter(survey, "survey");
        Intrinsics.checkNotNullParameter(onSurveyShown, "onSurveyShown");
        Intrinsics.checkNotNullParameter(onSurveyResponse, "onSurveyResponse");
        Intrinsics.checkNotNullParameter(onSurveyClosed, "onSurveyClosed");
        PostHogConfig postHogConfig = this.config;
        if (postHogConfig != null && (logger2 = postHogConfig.getLogger()) != null) {
            logger2.log("Survey requested to be shown: " + survey.getId() + " - " + survey.getName());
        }
        PostHogConfig postHogConfig2 = this.config;
        if (postHogConfig2 == null || (logger = postHogConfig2.getLogger()) == null) {
            return;
        }
        logger.log("Implement your own PostHogSurveysDelegate to render surveys");
    }

    @Override // com.posthog.surveys.PostHogSurveysDelegate
    public void cleanupSurveys() {
        PostHogLogger logger;
        PostHogConfig postHogConfig = this.config;
        if (postHogConfig == null || (logger = postHogConfig.getLogger()) == null) {
            return;
        }
        logger.log("Survey cleanup requested");
    }
}
