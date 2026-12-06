package com.posthog.surveys;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogDisplaySurveyQuestion.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/posthog/surveys/PostHogDisplayLinkQuestion;", "Lcom/posthog/surveys/PostHogDisplaySurveyQuestion;", "id", "", "question", "questionDescription", "questionDescriptionContentType", "Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;", "isOptional", "", "buttonText", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;ZLjava/lang/String;Ljava/lang/String;)V", "getLink", "()Ljava/lang/String;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogDisplayLinkQuestion extends PostHogDisplaySurveyQuestion {
    private final String link;

    public final String getLink() {
        return this.link;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostHogDisplayLinkQuestion(String id, String question, String str, PostHogDisplaySurveyTextContentType questionDescriptionContentType, boolean z, String str2, String str3) {
        super(id, question, str, questionDescriptionContentType, z, str2);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(questionDescriptionContentType, "questionDescriptionContentType");
        this.link = str3;
    }
}
