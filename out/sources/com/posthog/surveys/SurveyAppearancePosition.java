package com.posthog.surveys;

import com.posthog.surveys.SurveyAppearancePosition;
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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/posthog/surveys/SurveyAppearancePosition;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LEFT", "RIGHT", "CENTER", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyAppearancePosition {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SurveyAppearancePosition[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final SurveyAppearancePosition LEFT = new SurveyAppearancePosition("LEFT", 0, "left");
    public static final SurveyAppearancePosition RIGHT = new SurveyAppearancePosition("RIGHT", 1, "right");
    public static final SurveyAppearancePosition CENTER = new SurveyAppearancePosition("CENTER", 2, "center");

    private static final /* synthetic */ SurveyAppearancePosition[] $values() {
        return new SurveyAppearancePosition[]{LEFT, RIGHT, CENTER};
    }

    public static EnumEntries<SurveyAppearancePosition> getEntries() {
        return $ENTRIES;
    }

    private SurveyAppearancePosition(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        SurveyAppearancePosition[] surveyAppearancePositionArr$values = $values();
        $VALUES = surveyAppearancePositionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(surveyAppearancePositionArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: SurveyEnums.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/surveys/SurveyAppearancePosition$Companion;", "", "<init>", "()V", "fromValue", "Lcom/posthog/surveys/SurveyAppearancePosition;", "value", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromValue$lambda$0(SurveyAppearancePosition it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getValue();
        }

        public final SurveyAppearancePosition fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return (SurveyAppearancePosition) SurveyEnumsKt.enumFromValue(value, SurveyAppearancePosition.values(), new Function1() { // from class: com.posthog.surveys.SurveyAppearancePosition$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SurveyAppearancePosition.Companion.fromValue$lambda$0((SurveyAppearancePosition) obj);
                }
            });
        }
    }

    public static SurveyAppearancePosition valueOf(String str) {
        return (SurveyAppearancePosition) Enum.valueOf(SurveyAppearancePosition.class, str);
    }

    public static SurveyAppearancePosition[] values() {
        return (SurveyAppearancePosition[]) $VALUES.clone();
    }
}
