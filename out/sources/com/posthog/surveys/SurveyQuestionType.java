package com.posthog.surveys;

import com.facebook.share.internal.ShareConstants;
import com.posthog.surveys.SurveyQuestionType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SurveyEnums.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/posthog/surveys/SurveyQuestionType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "OPEN", ShareConstants.CONTENT_URL, "RATING", "MULTIPLE_CHOICE", "SINGLE_CHOICE", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyQuestionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SurveyQuestionType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final SurveyQuestionType OPEN = new SurveyQuestionType("OPEN", 0, "open");
    public static final SurveyQuestionType LINK = new SurveyQuestionType(ShareConstants.CONTENT_URL, 1, "link");
    public static final SurveyQuestionType RATING = new SurveyQuestionType("RATING", 2, "rating");
    public static final SurveyQuestionType MULTIPLE_CHOICE = new SurveyQuestionType("MULTIPLE_CHOICE", 3, "multiple_choice");
    public static final SurveyQuestionType SINGLE_CHOICE = new SurveyQuestionType("SINGLE_CHOICE", 4, "single_choice");

    private static final /* synthetic */ SurveyQuestionType[] $values() {
        return new SurveyQuestionType[]{OPEN, LINK, RATING, MULTIPLE_CHOICE, SINGLE_CHOICE};
    }

    public static EnumEntries<SurveyQuestionType> getEntries() {
        return $ENTRIES;
    }

    private SurveyQuestionType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        SurveyQuestionType[] surveyQuestionTypeArr$values = $values();
        $VALUES = surveyQuestionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(surveyQuestionTypeArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: SurveyEnums.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/surveys/SurveyQuestionType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/posthog/surveys/SurveyQuestionType;", "value", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromValue$lambda$0(SurveyQuestionType it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getValue();
        }

        public final SurveyQuestionType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (SurveyQuestionType) SurveyEnumsKt.enumFromValue(value, SurveyQuestionType.values(), new Function1() { // from class: com.posthog.surveys.SurveyQuestionType$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SurveyQuestionType.Companion.fromValue$lambda$0((SurveyQuestionType) obj);
                }
            });
        }
    }

    public static SurveyQuestionType valueOf(String str) {
        return (SurveyQuestionType) Enum.valueOf(SurveyQuestionType.class, str);
    }

    public static SurveyQuestionType[] values() {
        return (SurveyQuestionType[]) $VALUES.clone();
    }
}
