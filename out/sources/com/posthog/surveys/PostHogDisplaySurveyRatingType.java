package com.posthog.surveys;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostHogDisplaySurvey.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/posthog/surveys/PostHogDisplaySurveyRatingType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NUMBER", "EMOJI", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogDisplaySurveyRatingType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostHogDisplaySurveyRatingType[] $VALUES;
    private final int value;
    public static final PostHogDisplaySurveyRatingType NUMBER = new PostHogDisplaySurveyRatingType("NUMBER", 0, 0);
    public static final PostHogDisplaySurveyRatingType EMOJI = new PostHogDisplaySurveyRatingType("EMOJI", 1, 1);

    private static final /* synthetic */ PostHogDisplaySurveyRatingType[] $values() {
        return new PostHogDisplaySurveyRatingType[]{NUMBER, EMOJI};
    }

    public static EnumEntries<PostHogDisplaySurveyRatingType> getEntries() {
        return $ENTRIES;
    }

    private PostHogDisplaySurveyRatingType(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        PostHogDisplaySurveyRatingType[] postHogDisplaySurveyRatingTypeArr$values = $values();
        $VALUES = postHogDisplaySurveyRatingTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(postHogDisplaySurveyRatingTypeArr$values);
    }

    public static PostHogDisplaySurveyRatingType valueOf(String str) {
        return (PostHogDisplaySurveyRatingType) Enum.valueOf(PostHogDisplaySurveyRatingType.class, str);
    }

    public static PostHogDisplaySurveyRatingType[] values() {
        return (PostHogDisplaySurveyRatingType[]) $VALUES.clone();
    }
}
