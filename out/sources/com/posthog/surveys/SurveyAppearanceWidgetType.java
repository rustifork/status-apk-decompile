package com.posthog.surveys;

import com.posthog.surveys.SurveyAppearanceWidgetType;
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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/posthog/surveys/SurveyAppearanceWidgetType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BUTTON", "TAB", "SELECTOR", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyAppearanceWidgetType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SurveyAppearanceWidgetType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final SurveyAppearanceWidgetType BUTTON = new SurveyAppearanceWidgetType("BUTTON", 0, "button");
    public static final SurveyAppearanceWidgetType TAB = new SurveyAppearanceWidgetType("TAB", 1, "tab");
    public static final SurveyAppearanceWidgetType SELECTOR = new SurveyAppearanceWidgetType("SELECTOR", 2, "selector");

    private static final /* synthetic */ SurveyAppearanceWidgetType[] $values() {
        return new SurveyAppearanceWidgetType[]{BUTTON, TAB, SELECTOR};
    }

    public static EnumEntries<SurveyAppearanceWidgetType> getEntries() {
        return $ENTRIES;
    }

    private SurveyAppearanceWidgetType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        SurveyAppearanceWidgetType[] surveyAppearanceWidgetTypeArr$values = $values();
        $VALUES = surveyAppearanceWidgetTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(surveyAppearanceWidgetTypeArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: SurveyEnums.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/surveys/SurveyAppearanceWidgetType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/posthog/surveys/SurveyAppearanceWidgetType;", "value", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromValue$lambda$0(SurveyAppearanceWidgetType it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getValue();
        }

        public final SurveyAppearanceWidgetType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (SurveyAppearanceWidgetType) SurveyEnumsKt.enumFromValue(value, SurveyAppearanceWidgetType.values(), new Function1() { // from class: com.posthog.surveys.SurveyAppearanceWidgetType$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SurveyAppearanceWidgetType.Companion.fromValue$lambda$0((SurveyAppearanceWidgetType) obj);
                }
            });
        }
    }

    public static SurveyAppearanceWidgetType valueOf(String str) {
        return (SurveyAppearanceWidgetType) Enum.valueOf(SurveyAppearanceWidgetType.class, str);
    }

    public static SurveyAppearanceWidgetType[] values() {
        return (SurveyAppearanceWidgetType[]) $VALUES.clone();
    }
}
