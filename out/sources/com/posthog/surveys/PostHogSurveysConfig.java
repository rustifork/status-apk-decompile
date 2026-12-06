package com.posthog.surveys;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogSurveysConfig.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/posthog/surveys/PostHogSurveysConfig;", "", "<init>", "()V", "surveysDelegate", "Lcom/posthog/surveys/PostHogSurveysDelegate;", "getSurveysDelegate", "()Lcom/posthog/surveys/PostHogSurveysDelegate;", "setSurveysDelegate", "(Lcom/posthog/surveys/PostHogSurveysDelegate;)V", "overrideDisplayLanguage", "", "getOverrideDisplayLanguage", "()Ljava/lang/String;", "setOverrideDisplayLanguage", "(Ljava/lang/String;)V", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogSurveysConfig {
    private String overrideDisplayLanguage;
    private PostHogSurveysDelegate surveysDelegate = new PostHogSurveysDefaultDelegate(null, 1, 0 == true ? 1 : 0);

    public final PostHogSurveysDelegate getSurveysDelegate() {
        return this.surveysDelegate;
    }

    public final void setSurveysDelegate(PostHogSurveysDelegate postHogSurveysDelegate) {
        Intrinsics.checkNotNullParameter(postHogSurveysDelegate, "<set-?>");
        this.surveysDelegate = postHogSurveysDelegate;
    }

    public final String getOverrideDisplayLanguage() {
        return this.overrideDisplayLanguage;
    }

    public final void setOverrideDisplayLanguage(String str) {
        this.overrideDisplayLanguage = str;
    }
}
