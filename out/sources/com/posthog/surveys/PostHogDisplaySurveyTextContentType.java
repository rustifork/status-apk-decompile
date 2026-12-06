package com.posthog.surveys;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostHogDisplaySurvey.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "HTML", "TEXT", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogDisplaySurveyTextContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostHogDisplaySurveyTextContentType[] $VALUES;
    public static final PostHogDisplaySurveyTextContentType HTML = new PostHogDisplaySurveyTextContentType("HTML", 0, 0);
    public static final PostHogDisplaySurveyTextContentType TEXT = new PostHogDisplaySurveyTextContentType("TEXT", 1, 1);
    private final int value;

    private static final /* synthetic */ PostHogDisplaySurveyTextContentType[] $values() {
        return new PostHogDisplaySurveyTextContentType[]{HTML, TEXT};
    }

    public static EnumEntries<PostHogDisplaySurveyTextContentType> getEntries() {
        return $ENTRIES;
    }

    private PostHogDisplaySurveyTextContentType(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        PostHogDisplaySurveyTextContentType[] postHogDisplaySurveyTextContentTypeArr$values = $values();
        $VALUES = postHogDisplaySurveyTextContentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(postHogDisplaySurveyTextContentTypeArr$values);
    }

    public static PostHogDisplaySurveyTextContentType valueOf(String str) {
        return (PostHogDisplaySurveyTextContentType) Enum.valueOf(PostHogDisplaySurveyTextContentType.class, str);
    }

    public static PostHogDisplaySurveyTextContentType[] values() {
        return (PostHogDisplaySurveyTextContentType[]) $VALUES.clone();
    }
}
