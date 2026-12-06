package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyTranslation.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/posthog/surveys/SurveyTranslation;", "", "name", "", "thankYouMessageHeader", "thankYouMessageDescription", "thankYouMessageCloseButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getThankYouMessageHeader", "getThankYouMessageDescription", "getThankYouMessageCloseButtonText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SurveyTranslation {
    private final String name;
    private final String thankYouMessageCloseButtonText;
    private final String thankYouMessageDescription;
    private final String thankYouMessageHeader;

    public SurveyTranslation() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ SurveyTranslation copy$default(SurveyTranslation surveyTranslation, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = surveyTranslation.name;
        }
        if ((i & 2) != 0) {
            str2 = surveyTranslation.thankYouMessageHeader;
        }
        if ((i & 4) != 0) {
            str3 = surveyTranslation.thankYouMessageDescription;
        }
        if ((i & 8) != 0) {
            str4 = surveyTranslation.thankYouMessageCloseButtonText;
        }
        return surveyTranslation.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThankYouMessageHeader() {
        return this.thankYouMessageHeader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThankYouMessageDescription() {
        return this.thankYouMessageDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThankYouMessageCloseButtonText() {
        return this.thankYouMessageCloseButtonText;
    }

    public final SurveyTranslation copy(String name, String thankYouMessageHeader, String thankYouMessageDescription, String thankYouMessageCloseButtonText) {
        return new SurveyTranslation(name, thankYouMessageHeader, thankYouMessageDescription, thankYouMessageCloseButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyTranslation)) {
            return false;
        }
        SurveyTranslation surveyTranslation = (SurveyTranslation) other;
        return Intrinsics.areEqual(this.name, surveyTranslation.name) && Intrinsics.areEqual(this.thankYouMessageHeader, surveyTranslation.thankYouMessageHeader) && Intrinsics.areEqual(this.thankYouMessageDescription, surveyTranslation.thankYouMessageDescription) && Intrinsics.areEqual(this.thankYouMessageCloseButtonText, surveyTranslation.thankYouMessageCloseButtonText);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thankYouMessageHeader;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thankYouMessageDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thankYouMessageCloseButtonText;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "SurveyTranslation(name=" + this.name + ", thankYouMessageHeader=" + this.thankYouMessageHeader + ", thankYouMessageDescription=" + this.thankYouMessageDescription + ", thankYouMessageCloseButtonText=" + this.thankYouMessageCloseButtonText + ')';
    }

    public SurveyTranslation(String str, String str2, String str3, String str4) {
        this.name = str;
        this.thankYouMessageHeader = str2;
        this.thankYouMessageDescription = str3;
        this.thankYouMessageCloseButtonText = str4;
    }

    public /* synthetic */ SurveyTranslation(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getName() {
        return this.name;
    }

    public final String getThankYouMessageHeader() {
        return this.thankYouMessageHeader;
    }

    public final String getThankYouMessageDescription() {
        return this.thankYouMessageDescription;
    }

    public final String getThankYouMessageCloseButtonText() {
        return this.thankYouMessageCloseButtonText;
    }
}
