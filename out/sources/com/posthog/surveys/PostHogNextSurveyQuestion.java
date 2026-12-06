package com.posthog.surveys;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PostHogNextSurveyQuestion.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/posthog/surveys/PostHogNextSurveyQuestion;", "", "questionIndex", "", "isSurveyCompleted", "", "<init>", "(IZ)V", "getQuestionIndex", "()I", "()Z", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogNextSurveyQuestion {
    private final boolean isSurveyCompleted;
    private final int questionIndex;

    public PostHogNextSurveyQuestion(int i, boolean z) {
        this.questionIndex = i;
        this.isSurveyCompleted = z;
    }

    public /* synthetic */ PostHogNextSurveyQuestion(int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? false : z);
    }

    public final int getQuestionIndex() {
        return this.questionIndex;
    }

    /* JADX INFO: renamed from: isSurveyCompleted, reason: from getter */
    public final boolean getIsSurveyCompleted() {
        return this.isSurveyCompleted;
    }
}
