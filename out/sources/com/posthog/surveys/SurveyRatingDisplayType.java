package com.posthog.surveys;

import com.posthog.surveys.SurveyRatingDisplayType;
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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/posthog/surveys/SurveyRatingDisplayType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NUMBER", "EMOJI", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyRatingDisplayType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SurveyRatingDisplayType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final SurveyRatingDisplayType NUMBER = new SurveyRatingDisplayType("NUMBER", 0, "number");
    public static final SurveyRatingDisplayType EMOJI = new SurveyRatingDisplayType("EMOJI", 1, "emoji");

    private static final /* synthetic */ SurveyRatingDisplayType[] $values() {
        return new SurveyRatingDisplayType[]{NUMBER, EMOJI};
    }

    public static EnumEntries<SurveyRatingDisplayType> getEntries() {
        return $ENTRIES;
    }

    private SurveyRatingDisplayType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        SurveyRatingDisplayType[] surveyRatingDisplayTypeArr$values = $values();
        $VALUES = surveyRatingDisplayTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(surveyRatingDisplayTypeArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: SurveyEnums.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/surveys/SurveyRatingDisplayType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/posthog/surveys/SurveyRatingDisplayType;", "value", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromValue$lambda$0(SurveyRatingDisplayType it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getValue();
        }

        public final SurveyRatingDisplayType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (SurveyRatingDisplayType) SurveyEnumsKt.enumFromValue(value, SurveyRatingDisplayType.values(), new Function1() { // from class: com.posthog.surveys.SurveyRatingDisplayType$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SurveyRatingDisplayType.Companion.fromValue$lambda$0((SurveyRatingDisplayType) obj);
                }
            });
        }
    }

    public static SurveyRatingDisplayType valueOf(String str) {
        return (SurveyRatingDisplayType) Enum.valueOf(SurveyRatingDisplayType.class, str);
    }

    public static SurveyRatingDisplayType[] values() {
        return (SurveyRatingDisplayType[]) $VALUES.clone();
    }
}
