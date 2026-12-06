package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyQuestionTranslation.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003Jc\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/posthog/surveys/SurveyQuestionTranslation;", "", "question", "", "description", "buttonText", "link", "lowerBoundLabel", "upperBoundLabel", "choices", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getQuestion", "()Ljava/lang/String;", "getDescription", "getButtonText", "getLink", "getLowerBoundLabel", "getUpperBoundLabel", "getChoices", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SurveyQuestionTranslation {
    private final String buttonText;
    private final List<String> choices;
    private final String description;
    private final String link;
    private final String lowerBoundLabel;
    private final String question;
    private final String upperBoundLabel;

    public SurveyQuestionTranslation() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyQuestionTranslation copy$default(SurveyQuestionTranslation surveyQuestionTranslation, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = surveyQuestionTranslation.question;
        }
        if ((i & 2) != 0) {
            str2 = surveyQuestionTranslation.description;
        }
        if ((i & 4) != 0) {
            str3 = surveyQuestionTranslation.buttonText;
        }
        if ((i & 8) != 0) {
            str4 = surveyQuestionTranslation.link;
        }
        if ((i & 16) != 0) {
            str5 = surveyQuestionTranslation.lowerBoundLabel;
        }
        if ((i & 32) != 0) {
            str6 = surveyQuestionTranslation.upperBoundLabel;
        }
        if ((i & 64) != 0) {
            list = surveyQuestionTranslation.choices;
        }
        String str7 = str6;
        List list2 = list;
        String str8 = str5;
        String str9 = str3;
        return surveyQuestionTranslation.copy(str, str2, str9, str4, str8, str7, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLowerBoundLabel() {
        return this.lowerBoundLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUpperBoundLabel() {
        return this.upperBoundLabel;
    }

    public final List<String> component7() {
        return this.choices;
    }

    public final SurveyQuestionTranslation copy(String question, String description, String buttonText, String link2, String lowerBoundLabel, String upperBoundLabel, List<String> choices) {
        return new SurveyQuestionTranslation(question, description, buttonText, link2, lowerBoundLabel, upperBoundLabel, choices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyQuestionTranslation)) {
            return false;
        }
        SurveyQuestionTranslation surveyQuestionTranslation = (SurveyQuestionTranslation) other;
        return Intrinsics.areEqual(this.question, surveyQuestionTranslation.question) && Intrinsics.areEqual(this.description, surveyQuestionTranslation.description) && Intrinsics.areEqual(this.buttonText, surveyQuestionTranslation.buttonText) && Intrinsics.areEqual(this.link, surveyQuestionTranslation.link) && Intrinsics.areEqual(this.lowerBoundLabel, surveyQuestionTranslation.lowerBoundLabel) && Intrinsics.areEqual(this.upperBoundLabel, surveyQuestionTranslation.upperBoundLabel) && Intrinsics.areEqual(this.choices, surveyQuestionTranslation.choices);
    }

    public int hashCode() {
        String str = this.question;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.link;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lowerBoundLabel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.upperBoundLabel;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.choices;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SurveyQuestionTranslation(question=" + this.question + ", description=" + this.description + ", buttonText=" + this.buttonText + ", link=" + this.link + ", lowerBoundLabel=" + this.lowerBoundLabel + ", upperBoundLabel=" + this.upperBoundLabel + ", choices=" + this.choices + ')';
    }

    public SurveyQuestionTranslation(String str, String str2, String str3, String str4, String str5, String str6, List<String> list) {
        this.question = str;
        this.description = str2;
        this.buttonText = str3;
        this.link = str4;
        this.lowerBoundLabel = str5;
        this.upperBoundLabel = str6;
        this.choices = list;
    }

    public /* synthetic */ SurveyQuestionTranslation(String str, String str2, String str3, String str4, String str5, String str6, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : list);
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLowerBoundLabel() {
        return this.lowerBoundLabel;
    }

    public final String getUpperBoundLabel() {
        return this.upperBoundLabel;
    }

    public final List<String> getChoices() {
        return this.choices;
    }
}
