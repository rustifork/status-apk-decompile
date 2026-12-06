package com.superwall.sdk.paywall.view.survey;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SurveyPresentationResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/superwall/sdk/paywall/view/survey/SurveyPresentationResult;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "SHOW", "HOLDOUT", "NOSHOW", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyPresentationResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SurveyPresentationResult[] $VALUES;
    private final String rawValue;
    public static final SurveyPresentationResult SHOW = new SurveyPresentationResult("SHOW", 0, "show");
    public static final SurveyPresentationResult HOLDOUT = new SurveyPresentationResult("HOLDOUT", 1, "holdout");
    public static final SurveyPresentationResult NOSHOW = new SurveyPresentationResult("NOSHOW", 2, "noShow");

    private static final /* synthetic */ SurveyPresentationResult[] $values() {
        return new SurveyPresentationResult[]{SHOW, HOLDOUT, NOSHOW};
    }

    public static EnumEntries<SurveyPresentationResult> getEntries() {
        return $ENTRIES;
    }

    private SurveyPresentationResult(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    static {
        SurveyPresentationResult[] surveyPresentationResultArr$values = $values();
        $VALUES = surveyPresentationResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(surveyPresentationResultArr$values);
    }

    public static SurveyPresentationResult valueOf(String str) {
        return (SurveyPresentationResult) Enum.valueOf(SurveyPresentationResult.class, str);
    }

    public static SurveyPresentationResult[] values() {
        return (SurveyPresentationResult[]) $VALUES.clone();
    }
}
