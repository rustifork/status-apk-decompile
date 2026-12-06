package com.posthog.surveys;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SurveyQuestion.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/posthog/surveys/SurveyQuestion;", "", "<init>", "()V", "question", "", "getQuestion", "()Ljava/lang/String;", "id", "getId", "type", "Lcom/posthog/surveys/SurveyQuestionType;", "getType", "()Lcom/posthog/surveys/SurveyQuestionType;", "description", "getDescription", "descriptionContentType", "Lcom/posthog/surveys/SurveyTextContentType;", "getDescriptionContentType", "()Lcom/posthog/surveys/SurveyTextContentType;", "optional", "", "getOptional", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "buttonText", "getButtonText", "branching", "Lcom/posthog/surveys/SurveyQuestionBranching;", "getBranching", "()Lcom/posthog/surveys/SurveyQuestionBranching;", "translations", "", "Lcom/posthog/surveys/SurveyQuestionTranslation;", "getTranslations", "()Ljava/util/Map;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SurveyQuestion {
    private final SurveyQuestionBranching branching;
    private final String buttonText;
    private final String description;
    private final SurveyTextContentType descriptionContentType;
    private final String id;
    private final Boolean optional;
    private final String question;
    private final Map<String, SurveyQuestionTranslation> translations;
    private final SurveyQuestionType type;

    public final String getQuestion() {
        return this.question;
    }

    public final String getId() {
        return this.id;
    }

    public final SurveyQuestionType getType() {
        return this.type;
    }

    public final String getDescription() {
        return this.description;
    }

    public final SurveyTextContentType getDescriptionContentType() {
        return this.descriptionContentType;
    }

    public final Boolean getOptional() {
        return this.optional;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final SurveyQuestionBranching getBranching() {
        return this.branching;
    }

    public final Map<String, SurveyQuestionTranslation> getTranslations() {
        return this.translations;
    }
}
