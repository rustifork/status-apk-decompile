package com.posthog.surveys;

import com.posthog.surveys.SurveyMatchType;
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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/posthog/surveys/SurveyMatchType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "REGEX", "NOT_REGEX", "EXACT", "IS_NOT", "I_CONTAINS", "NOT_I_CONTAINS", "GT", "LT", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyMatchType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SurveyMatchType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final SurveyMatchType REGEX = new SurveyMatchType("REGEX", 0, "regex");
    public static final SurveyMatchType NOT_REGEX = new SurveyMatchType("NOT_REGEX", 1, "not_regex");
    public static final SurveyMatchType EXACT = new SurveyMatchType("EXACT", 2, "exact");
    public static final SurveyMatchType IS_NOT = new SurveyMatchType("IS_NOT", 3, "is_not");
    public static final SurveyMatchType I_CONTAINS = new SurveyMatchType("I_CONTAINS", 4, "icontains");
    public static final SurveyMatchType NOT_I_CONTAINS = new SurveyMatchType("NOT_I_CONTAINS", 5, "not_icontains");
    public static final SurveyMatchType GT = new SurveyMatchType("GT", 6, "gt");
    public static final SurveyMatchType LT = new SurveyMatchType("LT", 7, "lt");

    private static final /* synthetic */ SurveyMatchType[] $values() {
        return new SurveyMatchType[]{REGEX, NOT_REGEX, EXACT, IS_NOT, I_CONTAINS, NOT_I_CONTAINS, GT, LT};
    }

    public static EnumEntries<SurveyMatchType> getEntries() {
        return $ENTRIES;
    }

    private SurveyMatchType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        SurveyMatchType[] surveyMatchTypeArr$values = $values();
        $VALUES = surveyMatchTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(surveyMatchTypeArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: SurveyEnums.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/surveys/SurveyMatchType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/posthog/surveys/SurveyMatchType;", "value", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromValue$lambda$0(SurveyMatchType it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getValue();
        }

        public final SurveyMatchType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (SurveyMatchType) SurveyEnumsKt.enumFromValue(value, SurveyMatchType.values(), new Function1() { // from class: com.posthog.surveys.SurveyMatchType$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SurveyMatchType.Companion.fromValue$lambda$0((SurveyMatchType) obj);
                }
            });
        }
    }

    public static SurveyMatchType valueOf(String str) {
        return (SurveyMatchType) Enum.valueOf(SurveyMatchType.class, str);
    }

    public static SurveyMatchType[] values() {
        return (SurveyMatchType[]) $VALUES.clone();
    }
}
