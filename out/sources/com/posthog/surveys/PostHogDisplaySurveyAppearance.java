package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogDisplaySurveyAppearance.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 M2\u00020\u0001:\u0001MBé\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010*J\t\u0010A\u001a\u00020\u0013HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jð\u0001\u0010F\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010GJ\u0013\u0010H\u001a\u00020\u00132\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001c¨\u0006N"}, d2 = {"Lcom/posthog/surveys/PostHogDisplaySurveyAppearance;", "", "fontFamily", "", "backgroundColor", ViewProps.BORDER_COLOR, "submitButtonColor", "submitButtonText", "submitButtonTextColor", "textColor", "descriptionTextColor", "ratingButtonColor", "ratingButtonActiveColor", "inputBackground", "inputTextColor", ReactTextInputShadowNode.PROP_PLACEHOLDER, "surveyPopupDelaySeconds", "", "displayThankYouMessage", "", "thankYouMessageHeader", "thankYouMessageDescription", "thankYouMessageDescriptionContentType", "Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;", "thankYouMessageCloseButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;ZLjava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;Ljava/lang/String;)V", "getFontFamily", "()Ljava/lang/String;", "getBackgroundColor", "getBorderColor", "getSubmitButtonColor", "getSubmitButtonText", "getSubmitButtonTextColor", "getTextColor", "getDescriptionTextColor", "getRatingButtonColor", "getRatingButtonActiveColor", "getInputBackground", "getInputTextColor", "getPlaceholder", "getSurveyPopupDelaySeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDisplayThankYouMessage", "()Z", "getThankYouMessageHeader", "getThankYouMessageDescription", "getThankYouMessageDescriptionContentType", "()Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;", "getThankYouMessageCloseButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;ZLjava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;Ljava/lang/String;)Lcom/posthog/surveys/PostHogDisplaySurveyAppearance;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PostHogDisplaySurveyAppearance {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String backgroundColor;
    private final String borderColor;
    private final String descriptionTextColor;
    private final boolean displayThankYouMessage;
    private final String fontFamily;
    private final String inputBackground;
    private final String inputTextColor;
    private final String placeholder;
    private final String ratingButtonActiveColor;
    private final String ratingButtonColor;
    private final String submitButtonColor;
    private final String submitButtonText;
    private final String submitButtonTextColor;
    private final Double surveyPopupDelaySeconds;
    private final String textColor;
    private final String thankYouMessageCloseButtonText;
    private final String thankYouMessageDescription;
    private final PostHogDisplaySurveyTextContentType thankYouMessageDescriptionContentType;
    private final String thankYouMessageHeader;

    public PostHogDisplaySurveyAppearance() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 524287, null);
    }

    public static /* synthetic */ PostHogDisplaySurveyAppearance copy$default(PostHogDisplaySurveyAppearance postHogDisplaySurveyAppearance, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Double d, boolean z, String str14, String str15, PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType, String str16, int i, Object obj) {
        String str17;
        PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType2;
        String str18 = (i & 1) != 0 ? postHogDisplaySurveyAppearance.fontFamily : str;
        String str19 = (i & 2) != 0 ? postHogDisplaySurveyAppearance.backgroundColor : str2;
        String str20 = (i & 4) != 0 ? postHogDisplaySurveyAppearance.borderColor : str3;
        String str21 = (i & 8) != 0 ? postHogDisplaySurveyAppearance.submitButtonColor : str4;
        String str22 = (i & 16) != 0 ? postHogDisplaySurveyAppearance.submitButtonText : str5;
        String str23 = (i & 32) != 0 ? postHogDisplaySurveyAppearance.submitButtonTextColor : str6;
        String str24 = (i & 64) != 0 ? postHogDisplaySurveyAppearance.textColor : str7;
        String str25 = (i & 128) != 0 ? postHogDisplaySurveyAppearance.descriptionTextColor : str8;
        String str26 = (i & 256) != 0 ? postHogDisplaySurveyAppearance.ratingButtonColor : str9;
        String str27 = (i & 512) != 0 ? postHogDisplaySurveyAppearance.ratingButtonActiveColor : str10;
        String str28 = (i & 1024) != 0 ? postHogDisplaySurveyAppearance.inputBackground : str11;
        String str29 = (i & 2048) != 0 ? postHogDisplaySurveyAppearance.inputTextColor : str12;
        String str30 = (i & 4096) != 0 ? postHogDisplaySurveyAppearance.placeholder : str13;
        Double d2 = (i & 8192) != 0 ? postHogDisplaySurveyAppearance.surveyPopupDelaySeconds : d;
        String str31 = str18;
        boolean z2 = (i & 16384) != 0 ? postHogDisplaySurveyAppearance.displayThankYouMessage : z;
        String str32 = (i & 32768) != 0 ? postHogDisplaySurveyAppearance.thankYouMessageHeader : str14;
        String str33 = (i & 65536) != 0 ? postHogDisplaySurveyAppearance.thankYouMessageDescription : str15;
        PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType3 = (i & 131072) != 0 ? postHogDisplaySurveyAppearance.thankYouMessageDescriptionContentType : postHogDisplaySurveyTextContentType;
        if ((i & 262144) != 0) {
            postHogDisplaySurveyTextContentType2 = postHogDisplaySurveyTextContentType3;
            str17 = postHogDisplaySurveyAppearance.thankYouMessageCloseButtonText;
        } else {
            str17 = str16;
            postHogDisplaySurveyTextContentType2 = postHogDisplaySurveyTextContentType3;
        }
        return postHogDisplaySurveyAppearance.copy(str31, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, d2, z2, str32, str33, postHogDisplaySurveyTextContentType2, str17);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRatingButtonActiveColor() {
        return this.ratingButtonActiveColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getInputBackground() {
        return this.inputBackground;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getInputTextColor() {
        return this.inputTextColor;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Double getSurveyPopupDelaySeconds() {
        return this.surveyPopupDelaySeconds;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getDisplayThankYouMessage() {
        return this.displayThankYouMessage;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getThankYouMessageHeader() {
        return this.thankYouMessageHeader;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getThankYouMessageDescription() {
        return this.thankYouMessageDescription;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final PostHogDisplaySurveyTextContentType getThankYouMessageDescriptionContentType() {
        return this.thankYouMessageDescriptionContentType;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getThankYouMessageCloseButtonText() {
        return this.thankYouMessageCloseButtonText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubmitButtonColor() {
        return this.submitButtonColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubmitButtonText() {
        return this.submitButtonText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubmitButtonTextColor() {
        return this.submitButtonTextColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescriptionTextColor() {
        return this.descriptionTextColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRatingButtonColor() {
        return this.ratingButtonColor;
    }

    public final PostHogDisplaySurveyAppearance copy(String fontFamily, String backgroundColor, String borderColor, String submitButtonColor, String submitButtonText, String submitButtonTextColor, String textColor, String descriptionTextColor, String ratingButtonColor, String ratingButtonActiveColor, String inputBackground, String inputTextColor, String placeholder, Double surveyPopupDelaySeconds, boolean displayThankYouMessage, String thankYouMessageHeader, String thankYouMessageDescription, PostHogDisplaySurveyTextContentType thankYouMessageDescriptionContentType, String thankYouMessageCloseButtonText) {
        return new PostHogDisplaySurveyAppearance(fontFamily, backgroundColor, borderColor, submitButtonColor, submitButtonText, submitButtonTextColor, textColor, descriptionTextColor, ratingButtonColor, ratingButtonActiveColor, inputBackground, inputTextColor, placeholder, surveyPopupDelaySeconds, displayThankYouMessage, thankYouMessageHeader, thankYouMessageDescription, thankYouMessageDescriptionContentType, thankYouMessageCloseButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostHogDisplaySurveyAppearance)) {
            return false;
        }
        PostHogDisplaySurveyAppearance postHogDisplaySurveyAppearance = (PostHogDisplaySurveyAppearance) other;
        return Intrinsics.areEqual(this.fontFamily, postHogDisplaySurveyAppearance.fontFamily) && Intrinsics.areEqual(this.backgroundColor, postHogDisplaySurveyAppearance.backgroundColor) && Intrinsics.areEqual(this.borderColor, postHogDisplaySurveyAppearance.borderColor) && Intrinsics.areEqual(this.submitButtonColor, postHogDisplaySurveyAppearance.submitButtonColor) && Intrinsics.areEqual(this.submitButtonText, postHogDisplaySurveyAppearance.submitButtonText) && Intrinsics.areEqual(this.submitButtonTextColor, postHogDisplaySurveyAppearance.submitButtonTextColor) && Intrinsics.areEqual(this.textColor, postHogDisplaySurveyAppearance.textColor) && Intrinsics.areEqual(this.descriptionTextColor, postHogDisplaySurveyAppearance.descriptionTextColor) && Intrinsics.areEqual(this.ratingButtonColor, postHogDisplaySurveyAppearance.ratingButtonColor) && Intrinsics.areEqual(this.ratingButtonActiveColor, postHogDisplaySurveyAppearance.ratingButtonActiveColor) && Intrinsics.areEqual(this.inputBackground, postHogDisplaySurveyAppearance.inputBackground) && Intrinsics.areEqual(this.inputTextColor, postHogDisplaySurveyAppearance.inputTextColor) && Intrinsics.areEqual(this.placeholder, postHogDisplaySurveyAppearance.placeholder) && Intrinsics.areEqual((Object) this.surveyPopupDelaySeconds, (Object) postHogDisplaySurveyAppearance.surveyPopupDelaySeconds) && this.displayThankYouMessage == postHogDisplaySurveyAppearance.displayThankYouMessage && Intrinsics.areEqual(this.thankYouMessageHeader, postHogDisplaySurveyAppearance.thankYouMessageHeader) && Intrinsics.areEqual(this.thankYouMessageDescription, postHogDisplaySurveyAppearance.thankYouMessageDescription) && this.thankYouMessageDescriptionContentType == postHogDisplaySurveyAppearance.thankYouMessageDescriptionContentType && Intrinsics.areEqual(this.thankYouMessageCloseButtonText, postHogDisplaySurveyAppearance.thankYouMessageCloseButtonText);
    }

    public int hashCode() {
        String str = this.fontFamily;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.borderColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.submitButtonColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.submitButtonText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.submitButtonTextColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.textColor;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.descriptionTextColor;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.ratingButtonColor;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.ratingButtonActiveColor;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.inputBackground;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.inputTextColor;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.placeholder;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Double d = this.surveyPopupDelaySeconds;
        int iHashCode14 = (((iHashCode13 + (d == null ? 0 : d.hashCode())) * 31) + Boolean.hashCode(this.displayThankYouMessage)) * 31;
        String str14 = this.thankYouMessageHeader;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.thankYouMessageDescription;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType = this.thankYouMessageDescriptionContentType;
        int iHashCode17 = (iHashCode16 + (postHogDisplaySurveyTextContentType == null ? 0 : postHogDisplaySurveyTextContentType.hashCode())) * 31;
        String str16 = this.thankYouMessageCloseButtonText;
        return iHashCode17 + (str16 != null ? str16.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PostHogDisplaySurveyAppearance(fontFamily=");
        sb.append(this.fontFamily).append(", backgroundColor=").append(this.backgroundColor).append(", borderColor=").append(this.borderColor).append(", submitButtonColor=").append(this.submitButtonColor).append(", submitButtonText=").append(this.submitButtonText).append(", submitButtonTextColor=").append(this.submitButtonTextColor).append(", textColor=").append(this.textColor).append(", descriptionTextColor=").append(this.descriptionTextColor).append(", ratingButtonColor=").append(this.ratingButtonColor).append(", ratingButtonActiveColor=").append(this.ratingButtonActiveColor).append(", inputBackground=").append(this.inputBackground).append(", inputTextColor=");
        sb.append(this.inputTextColor).append(", placeholder=").append(this.placeholder).append(", surveyPopupDelaySeconds=").append(this.surveyPopupDelaySeconds).append(", displayThankYouMessage=").append(this.displayThankYouMessage).append(", thankYouMessageHeader=").append(this.thankYouMessageHeader).append(", thankYouMessageDescription=").append(this.thankYouMessageDescription).append(", thankYouMessageDescriptionContentType=").append(this.thankYouMessageDescriptionContentType).append(", thankYouMessageCloseButtonText=").append(this.thankYouMessageCloseButtonText).append(')');
        return sb.toString();
    }

    public PostHogDisplaySurveyAppearance(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Double d, boolean z, String str14, String str15, PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType, String str16) {
        this.fontFamily = str;
        this.backgroundColor = str2;
        this.borderColor = str3;
        this.submitButtonColor = str4;
        this.submitButtonText = str5;
        this.submitButtonTextColor = str6;
        this.textColor = str7;
        this.descriptionTextColor = str8;
        this.ratingButtonColor = str9;
        this.ratingButtonActiveColor = str10;
        this.inputBackground = str11;
        this.inputTextColor = str12;
        this.placeholder = str13;
        this.surveyPopupDelaySeconds = d;
        this.displayThankYouMessage = z;
        this.thankYouMessageHeader = str14;
        this.thankYouMessageDescription = str15;
        this.thankYouMessageDescriptionContentType = postHogDisplaySurveyTextContentType;
        this.thankYouMessageCloseButtonText = str16;
    }

    public /* synthetic */ PostHogDisplaySurveyAppearance(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Double d, boolean z, String str14, String str15, PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType, String str16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & 8192) != 0 ? null : d, (i & 16384) != 0 ? false : z, (i & 32768) != 0 ? null : str14, (i & 65536) != 0 ? null : str15, (i & 131072) != 0 ? null : postHogDisplaySurveyTextContentType, (i & 262144) != 0 ? null : str16);
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getSubmitButtonColor() {
        return this.submitButtonColor;
    }

    public final String getSubmitButtonText() {
        return this.submitButtonText;
    }

    public final String getSubmitButtonTextColor() {
        return this.submitButtonTextColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getDescriptionTextColor() {
        return this.descriptionTextColor;
    }

    public final String getRatingButtonColor() {
        return this.ratingButtonColor;
    }

    public final String getRatingButtonActiveColor() {
        return this.ratingButtonActiveColor;
    }

    public final String getInputBackground() {
        return this.inputBackground;
    }

    public final String getInputTextColor() {
        return this.inputTextColor;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final Double getSurveyPopupDelaySeconds() {
        return this.surveyPopupDelaySeconds;
    }

    public final boolean getDisplayThankYouMessage() {
        return this.displayThankYouMessage;
    }

    public final String getThankYouMessageHeader() {
        return this.thankYouMessageHeader;
    }

    public final String getThankYouMessageDescription() {
        return this.thankYouMessageDescription;
    }

    public final PostHogDisplaySurveyTextContentType getThankYouMessageDescriptionContentType() {
        return this.thankYouMessageDescriptionContentType;
    }

    public final String getThankYouMessageCloseButtonText() {
        return this.thankYouMessageCloseButtonText;
    }

    /* JADX INFO: compiled from: PostHogDisplaySurveyAppearance.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/posthog/surveys/PostHogDisplaySurveyAppearance$Companion;", "", "<init>", "()V", "fromSurveyAppearance", "Lcom/posthog/surveys/PostHogDisplaySurveyAppearance;", "appearance", "Lcom/posthog/surveys/SurveyAppearance;", "translation", "Lcom/posthog/surveys/SurveyTranslation;", "fromSurveyAppearance$posthog", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ PostHogDisplaySurveyAppearance fromSurveyAppearance$posthog$default(Companion companion, SurveyAppearance surveyAppearance, SurveyTranslation surveyTranslation, int i, Object obj) {
            if ((i & 2) != 0) {
                surveyTranslation = null;
            }
            return companion.fromSurveyAppearance$posthog(surveyAppearance, surveyTranslation);
        }

        public final PostHogDisplaySurveyAppearance fromSurveyAppearance$posthog(SurveyAppearance appearance, SurveyTranslation translation) {
            PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType;
            String thankYouMessageHeader;
            String thankYouMessageDescription;
            String thankYouMessageCloseButtonText;
            Intrinsics.checkNotNullParameter(appearance, "appearance");
            SurveyTextContentType thankYouMessageDescriptionContentType = appearance.getThankYouMessageDescriptionContentType();
            if (Intrinsics.areEqual(thankYouMessageDescriptionContentType != null ? thankYouMessageDescriptionContentType.getValue() : null, "html")) {
                postHogDisplaySurveyTextContentType = PostHogDisplaySurveyTextContentType.HTML;
            } else {
                postHogDisplaySurveyTextContentType = PostHogDisplaySurveyTextContentType.TEXT;
            }
            PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType2 = postHogDisplaySurveyTextContentType;
            String fontFamily = appearance.getFontFamily();
            String backgroundColor = appearance.getBackgroundColor();
            String borderColor = appearance.getBorderColor();
            String submitButtonColor = appearance.getSubmitButtonColor();
            String submitButtonText = appearance.getSubmitButtonText();
            String submitButtonTextColor = appearance.getSubmitButtonTextColor();
            String textColor = appearance.getTextColor();
            String descriptionTextColor = appearance.getDescriptionTextColor();
            String ratingButtonColor = appearance.getRatingButtonColor();
            String ratingButtonActiveColor = appearance.getRatingButtonActiveColor();
            String inputBackground = appearance.getInputBackground();
            String inputTextColor = appearance.getInputTextColor();
            String placeholder = appearance.getPlaceholder();
            Double surveyPopupDelaySeconds = appearance.getSurveyPopupDelaySeconds();
            Boolean displayThankYouMessage = appearance.getDisplayThankYouMessage();
            boolean zBooleanValue = displayThankYouMessage != null ? displayThankYouMessage.booleanValue() : false;
            if (translation == null || (thankYouMessageHeader = translation.getThankYouMessageHeader()) == null) {
                thankYouMessageHeader = appearance.getThankYouMessageHeader();
            }
            String str = thankYouMessageHeader;
            if (translation == null || (thankYouMessageDescription = translation.getThankYouMessageDescription()) == null) {
                thankYouMessageDescription = appearance.getThankYouMessageDescription();
            }
            String str2 = thankYouMessageDescription;
            if (translation == null || (thankYouMessageCloseButtonText = translation.getThankYouMessageCloseButtonText()) == null) {
                thankYouMessageCloseButtonText = appearance.getThankYouMessageCloseButtonText();
            }
            return new PostHogDisplaySurveyAppearance(fontFamily, backgroundColor, borderColor, submitButtonColor, submitButtonText, submitButtonTextColor, textColor, descriptionTextColor, ratingButtonColor, ratingButtonActiveColor, inputBackground, inputTextColor, placeholder, surveyPopupDelaySeconds, zBooleanValue, str, str2, postHogDisplaySurveyTextContentType2, thankYouMessageCloseButtonText);
        }
    }
}
