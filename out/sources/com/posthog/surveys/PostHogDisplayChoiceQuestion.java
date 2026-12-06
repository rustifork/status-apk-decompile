package com.posthog.surveys;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogDisplaySurveyQuestion.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/posthog/surveys/PostHogDisplayChoiceQuestion;", "Lcom/posthog/surveys/PostHogDisplaySurveyQuestion;", "id", "", "question", "questionDescription", "questionDescriptionContentType", "Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;", "isOptional", "", "buttonText", "choices", "", "hasOpenChoice", "shuffleOptions", "isMultipleChoice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;ZLjava/lang/String;Ljava/util/List;ZZZ)V", "getChoices", "()Ljava/util/List;", "getHasOpenChoice", "()Z", "getShuffleOptions", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogDisplayChoiceQuestion extends PostHogDisplaySurveyQuestion {
    private final List<String> choices;
    private final boolean hasOpenChoice;
    private final boolean isMultipleChoice;
    private final boolean shuffleOptions;

    public final List<String> getChoices() {
        return this.choices;
    }

    public final boolean getHasOpenChoice() {
        return this.hasOpenChoice;
    }

    public final boolean getShuffleOptions() {
        return this.shuffleOptions;
    }

    /* JADX INFO: renamed from: isMultipleChoice, reason: from getter */
    public final boolean getIsMultipleChoice() {
        return this.isMultipleChoice;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostHogDisplayChoiceQuestion(String id, String question, String str, PostHogDisplaySurveyTextContentType questionDescriptionContentType, boolean z, String str2, List<String> choices, boolean z2, boolean z3, boolean z4) {
        super(id, question, str, questionDescriptionContentType, z, str2);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(questionDescriptionContentType, "questionDescriptionContentType");
        Intrinsics.checkNotNullParameter(choices, "choices");
        this.choices = choices;
        this.hasOpenChoice = z2;
        this.shuffleOptions = z3;
        this.isMultipleChoice = z4;
    }
}
