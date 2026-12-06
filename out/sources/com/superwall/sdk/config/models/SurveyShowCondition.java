package com.superwall.sdk.config.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SurveyShowCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/superwall/sdk/config/models/SurveyShowCondition;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ON_MANUAL_CLOSE", "ON_PURCHASE", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable(with = SurveyShowConditionSerializer.class)
public final class SurveyShowCondition {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SurveyShowCondition[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerialName("ON_MANUAL_CLOSE")
    public static final SurveyShowCondition ON_MANUAL_CLOSE = new SurveyShowCondition("ON_MANUAL_CLOSE", 0, "ON_MANUAL_CLOSE");

    @SerialName("ON_PURCHASE")
    public static final SurveyShowCondition ON_PURCHASE = new SurveyShowCondition("ON_PURCHASE", 1, "ON_PURCHASE");
    private final String rawValue;

    private static final /* synthetic */ SurveyShowCondition[] $values() {
        return new SurveyShowCondition[]{ON_MANUAL_CLOSE, ON_PURCHASE};
    }

    public static EnumEntries<SurveyShowCondition> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: SurveyShowCondition.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/config/models/SurveyShowCondition$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/superwall/sdk/config/models/SurveyShowCondition;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SurveyShowCondition> serializer() {
            return SurveyShowConditionSerializer.INSTANCE;
        }
    }

    private SurveyShowCondition(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    static {
        SurveyShowCondition[] surveyShowConditionArr$values = $values();
        $VALUES = surveyShowConditionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(surveyShowConditionArr$values);
        INSTANCE = new Companion(null);
    }

    public static SurveyShowCondition valueOf(String str) {
        return (SurveyShowCondition) Enum.valueOf(SurveyShowCondition.class, str);
    }

    public static SurveyShowCondition[] values() {
        return (SurveyShowCondition[]) $VALUES.clone();
    }
}
