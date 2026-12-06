package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyConditions.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003Jh\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/posthog/surveys/SurveyConditions;", "", "url", "", "urlMatchType", "Lcom/posthog/surveys/SurveyMatchType;", "selector", "deviceTypes", "", "deviceTypesMatchType", "seenSurveyWaitPeriodInDays", "", "events", "Lcom/posthog/surveys/SurveyEventConditions;", "<init>", "(Ljava/lang/String;Lcom/posthog/surveys/SurveyMatchType;Ljava/lang/String;Ljava/util/List;Lcom/posthog/surveys/SurveyMatchType;Ljava/lang/Integer;Lcom/posthog/surveys/SurveyEventConditions;)V", "getUrl", "()Ljava/lang/String;", "getUrlMatchType", "()Lcom/posthog/surveys/SurveyMatchType;", "getSelector", "getDeviceTypes", "()Ljava/util/List;", "getDeviceTypesMatchType", "getSeenSurveyWaitPeriodInDays", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEvents", "()Lcom/posthog/surveys/SurveyEventConditions;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/posthog/surveys/SurveyMatchType;Ljava/lang/String;Ljava/util/List;Lcom/posthog/surveys/SurveyMatchType;Ljava/lang/Integer;Lcom/posthog/surveys/SurveyEventConditions;)Lcom/posthog/surveys/SurveyConditions;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SurveyConditions {
    private final List<String> deviceTypes;
    private final SurveyMatchType deviceTypesMatchType;
    private final SurveyEventConditions events;
    private final Integer seenSurveyWaitPeriodInDays;
    private final String selector;
    private final String url;
    private final SurveyMatchType urlMatchType;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyConditions copy$default(SurveyConditions surveyConditions, String str, SurveyMatchType surveyMatchType, String str2, List list, SurveyMatchType surveyMatchType2, Integer num, SurveyEventConditions surveyEventConditions, int i, Object obj) {
        if ((i & 1) != 0) {
            str = surveyConditions.url;
        }
        if ((i & 2) != 0) {
            surveyMatchType = surveyConditions.urlMatchType;
        }
        if ((i & 4) != 0) {
            str2 = surveyConditions.selector;
        }
        if ((i & 8) != 0) {
            list = surveyConditions.deviceTypes;
        }
        if ((i & 16) != 0) {
            surveyMatchType2 = surveyConditions.deviceTypesMatchType;
        }
        if ((i & 32) != 0) {
            num = surveyConditions.seenSurveyWaitPeriodInDays;
        }
        if ((i & 64) != 0) {
            surveyEventConditions = surveyConditions.events;
        }
        Integer num2 = num;
        SurveyEventConditions surveyEventConditions2 = surveyEventConditions;
        SurveyMatchType surveyMatchType3 = surveyMatchType2;
        String str3 = str2;
        return surveyConditions.copy(str, surveyMatchType, str3, list, surveyMatchType3, num2, surveyEventConditions2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SurveyMatchType getUrlMatchType() {
        return this.urlMatchType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSelector() {
        return this.selector;
    }

    public final List<String> component4() {
        return this.deviceTypes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SurveyMatchType getDeviceTypesMatchType() {
        return this.deviceTypesMatchType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getSeenSurveyWaitPeriodInDays() {
        return this.seenSurveyWaitPeriodInDays;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SurveyEventConditions getEvents() {
        return this.events;
    }

    public final SurveyConditions copy(String url, SurveyMatchType urlMatchType, String selector, List<String> deviceTypes, SurveyMatchType deviceTypesMatchType, Integer seenSurveyWaitPeriodInDays, SurveyEventConditions events) {
        return new SurveyConditions(url, urlMatchType, selector, deviceTypes, deviceTypesMatchType, seenSurveyWaitPeriodInDays, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyConditions)) {
            return false;
        }
        SurveyConditions surveyConditions = (SurveyConditions) other;
        return Intrinsics.areEqual(this.url, surveyConditions.url) && this.urlMatchType == surveyConditions.urlMatchType && Intrinsics.areEqual(this.selector, surveyConditions.selector) && Intrinsics.areEqual(this.deviceTypes, surveyConditions.deviceTypes) && this.deviceTypesMatchType == surveyConditions.deviceTypesMatchType && Intrinsics.areEqual(this.seenSurveyWaitPeriodInDays, surveyConditions.seenSurveyWaitPeriodInDays) && Intrinsics.areEqual(this.events, surveyConditions.events);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SurveyMatchType surveyMatchType = this.urlMatchType;
        int iHashCode2 = (iHashCode + (surveyMatchType == null ? 0 : surveyMatchType.hashCode())) * 31;
        String str2 = this.selector;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.deviceTypes;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        SurveyMatchType surveyMatchType2 = this.deviceTypesMatchType;
        int iHashCode5 = (iHashCode4 + (surveyMatchType2 == null ? 0 : surveyMatchType2.hashCode())) * 31;
        Integer num = this.seenSurveyWaitPeriodInDays;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        SurveyEventConditions surveyEventConditions = this.events;
        return iHashCode6 + (surveyEventConditions != null ? surveyEventConditions.hashCode() : 0);
    }

    public String toString() {
        return "SurveyConditions(url=" + this.url + ", urlMatchType=" + this.urlMatchType + ", selector=" + this.selector + ", deviceTypes=" + this.deviceTypes + ", deviceTypesMatchType=" + this.deviceTypesMatchType + ", seenSurveyWaitPeriodInDays=" + this.seenSurveyWaitPeriodInDays + ", events=" + this.events + ')';
    }

    public SurveyConditions(String str, SurveyMatchType surveyMatchType, String str2, List<String> list, SurveyMatchType surveyMatchType2, Integer num, SurveyEventConditions surveyEventConditions) {
        this.url = str;
        this.urlMatchType = surveyMatchType;
        this.selector = str2;
        this.deviceTypes = list;
        this.deviceTypesMatchType = surveyMatchType2;
        this.seenSurveyWaitPeriodInDays = num;
        this.events = surveyEventConditions;
    }

    public final String getUrl() {
        return this.url;
    }

    public final SurveyMatchType getUrlMatchType() {
        return this.urlMatchType;
    }

    public final String getSelector() {
        return this.selector;
    }

    public final List<String> getDeviceTypes() {
        return this.deviceTypes;
    }

    public final SurveyMatchType getDeviceTypesMatchType() {
        return this.deviceTypesMatchType;
    }

    public final Integer getSeenSurveyWaitPeriodInDays() {
        return this.seenSurveyWaitPeriodInDays;
    }

    public final SurveyEventConditions getEvents() {
        return this.events;
    }
}
