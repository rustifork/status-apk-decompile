package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyAppearance.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\bJ\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b$\u0010%J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00106J\u0010\u0010X\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00106J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00106J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010`\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00106J\u0010\u0010a\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0002\u0010CJ\u000b\u0010b\u001a\u0004\u0018\u00010 HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÜ\u0002\u0010f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010gJ\u0013\u0010h\u001a\u00020\u00122\b\u0010i\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010j\u001a\u00020kHÖ\u0001J\t\u0010l\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00107\u001a\u0004\b8\u00106R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00107\u001a\u0004\b9\u00106R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010)R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010)R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00107\u001a\u0004\bA\u00106R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\n\n\u0002\u0010D\u001a\u0004\bB\u0010CR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010)R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bH\u0010)R\u0013\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010)¨\u0006m"}, d2 = {"Lcom/posthog/surveys/SurveyAppearance;", "", ViewProps.POSITION, "Lcom/posthog/surveys/SurveyAppearancePosition;", "fontFamily", "", "backgroundColor", "submitButtonColor", "submitButtonText", "submitButtonTextColor", "textColor", "descriptionTextColor", "ratingButtonColor", "ratingButtonActiveColor", "ratingButtonHoverColor", "inputBackground", "inputTextColor", "whiteLabel", "", "autoDisappear", "displayThankYouMessage", "thankYouMessageHeader", "thankYouMessageDescription", "thankYouMessageDescriptionContentType", "Lcom/posthog/surveys/SurveyTextContentType;", "thankYouMessageCloseButtonText", ViewProps.BORDER_COLOR, ReactTextInputShadowNode.PROP_PLACEHOLDER, "shuffleQuestions", "surveyPopupDelaySeconds", "", "widgetType", "Lcom/posthog/surveys/SurveyAppearanceWidgetType;", "widgetSelector", "widgetLabel", "widgetColor", "<init>", "(Lcom/posthog/surveys/SurveyAppearancePosition;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/SurveyTextContentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Lcom/posthog/surveys/SurveyAppearanceWidgetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPosition", "()Lcom/posthog/surveys/SurveyAppearancePosition;", "getFontFamily", "()Ljava/lang/String;", "getBackgroundColor", "getSubmitButtonColor", "getSubmitButtonText", "getSubmitButtonTextColor", "getTextColor", "getDescriptionTextColor", "getRatingButtonColor", "getRatingButtonActiveColor", "getRatingButtonHoverColor", "getInputBackground", "getInputTextColor", "getWhiteLabel", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAutoDisappear", "getDisplayThankYouMessage", "getThankYouMessageHeader", "getThankYouMessageDescription", "getThankYouMessageDescriptionContentType", "()Lcom/posthog/surveys/SurveyTextContentType;", "getThankYouMessageCloseButtonText", "getBorderColor", "getPlaceholder", "getShuffleQuestions", "getSurveyPopupDelaySeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getWidgetType", "()Lcom/posthog/surveys/SurveyAppearanceWidgetType;", "getWidgetSelector", "getWidgetLabel", "getWidgetColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Lcom/posthog/surveys/SurveyAppearancePosition;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/SurveyTextContentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Lcom/posthog/surveys/SurveyAppearanceWidgetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/posthog/surveys/SurveyAppearance;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SurveyAppearance {
    private final Boolean autoDisappear;
    private final String backgroundColor;
    private final String borderColor;
    private final String descriptionTextColor;
    private final Boolean displayThankYouMessage;
    private final String fontFamily;
    private final String inputBackground;
    private final String inputTextColor;
    private final String placeholder;
    private final SurveyAppearancePosition position;
    private final String ratingButtonActiveColor;
    private final String ratingButtonColor;
    private final String ratingButtonHoverColor;
    private final Boolean shuffleQuestions;
    private final String submitButtonColor;
    private final String submitButtonText;
    private final String submitButtonTextColor;
    private final Double surveyPopupDelaySeconds;
    private final String textColor;
    private final String thankYouMessageCloseButtonText;
    private final String thankYouMessageDescription;
    private final SurveyTextContentType thankYouMessageDescriptionContentType;
    private final String thankYouMessageHeader;
    private final Boolean whiteLabel;
    private final String widgetColor;
    private final String widgetLabel;
    private final String widgetSelector;
    private final SurveyAppearanceWidgetType widgetType;

    public static /* synthetic */ SurveyAppearance copy$default(SurveyAppearance surveyAppearance, SurveyAppearancePosition surveyAppearancePosition, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool, Boolean bool2, Boolean bool3, String str13, String str14, SurveyTextContentType surveyTextContentType, String str15, String str16, String str17, Boolean bool4, Double d, SurveyAppearanceWidgetType surveyAppearanceWidgetType, String str18, String str19, String str20, int i, Object obj) {
        String str21;
        String str22;
        SurveyAppearancePosition surveyAppearancePosition2 = (i & 1) != 0 ? surveyAppearance.position : surveyAppearancePosition;
        String str23 = (i & 2) != 0 ? surveyAppearance.fontFamily : str;
        String str24 = (i & 4) != 0 ? surveyAppearance.backgroundColor : str2;
        String str25 = (i & 8) != 0 ? surveyAppearance.submitButtonColor : str3;
        String str26 = (i & 16) != 0 ? surveyAppearance.submitButtonText : str4;
        String str27 = (i & 32) != 0 ? surveyAppearance.submitButtonTextColor : str5;
        String str28 = (i & 64) != 0 ? surveyAppearance.textColor : str6;
        String str29 = (i & 128) != 0 ? surveyAppearance.descriptionTextColor : str7;
        String str30 = (i & 256) != 0 ? surveyAppearance.ratingButtonColor : str8;
        String str31 = (i & 512) != 0 ? surveyAppearance.ratingButtonActiveColor : str9;
        String str32 = (i & 1024) != 0 ? surveyAppearance.ratingButtonHoverColor : str10;
        String str33 = (i & 2048) != 0 ? surveyAppearance.inputBackground : str11;
        String str34 = (i & 4096) != 0 ? surveyAppearance.inputTextColor : str12;
        Boolean bool5 = (i & 8192) != 0 ? surveyAppearance.whiteLabel : bool;
        SurveyAppearancePosition surveyAppearancePosition3 = surveyAppearancePosition2;
        Boolean bool6 = (i & 16384) != 0 ? surveyAppearance.autoDisappear : bool2;
        Boolean bool7 = (i & 32768) != 0 ? surveyAppearance.displayThankYouMessage : bool3;
        String str35 = (i & 65536) != 0 ? surveyAppearance.thankYouMessageHeader : str13;
        String str36 = (i & 131072) != 0 ? surveyAppearance.thankYouMessageDescription : str14;
        SurveyTextContentType surveyTextContentType2 = (i & 262144) != 0 ? surveyAppearance.thankYouMessageDescriptionContentType : surveyTextContentType;
        String str37 = (i & 524288) != 0 ? surveyAppearance.thankYouMessageCloseButtonText : str15;
        String str38 = (i & 1048576) != 0 ? surveyAppearance.borderColor : str16;
        String str39 = (i & 2097152) != 0 ? surveyAppearance.placeholder : str17;
        Boolean bool8 = (i & 4194304) != 0 ? surveyAppearance.shuffleQuestions : bool4;
        Double d2 = (i & 8388608) != 0 ? surveyAppearance.surveyPopupDelaySeconds : d;
        SurveyAppearanceWidgetType surveyAppearanceWidgetType2 = (i & 16777216) != 0 ? surveyAppearance.widgetType : surveyAppearanceWidgetType;
        String str40 = (i & 33554432) != 0 ? surveyAppearance.widgetSelector : str18;
        String str41 = (i & 67108864) != 0 ? surveyAppearance.widgetLabel : str19;
        if ((i & 134217728) != 0) {
            str22 = str41;
            str21 = surveyAppearance.widgetColor;
        } else {
            str21 = str20;
            str22 = str41;
        }
        return surveyAppearance.copy(surveyAppearancePosition3, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, bool5, bool6, bool7, str35, str36, surveyTextContentType2, str37, str38, str39, bool8, d2, surveyAppearanceWidgetType2, str40, str22, str21);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SurveyAppearancePosition getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRatingButtonActiveColor() {
        return this.ratingButtonActiveColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRatingButtonHoverColor() {
        return this.ratingButtonHoverColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getInputBackground() {
        return this.inputBackground;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getInputTextColor() {
        return this.inputTextColor;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getWhiteLabel() {
        return this.whiteLabel;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getAutoDisappear() {
        return this.autoDisappear;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getDisplayThankYouMessage() {
        return this.displayThankYouMessage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getThankYouMessageHeader() {
        return this.thankYouMessageHeader;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getThankYouMessageDescription() {
        return this.thankYouMessageDescription;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final SurveyTextContentType getThankYouMessageDescriptionContentType() {
        return this.thankYouMessageDescriptionContentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getThankYouMessageCloseButtonText() {
        return this.thankYouMessageCloseButtonText;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Boolean getShuffleQuestions() {
        return this.shuffleQuestions;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Double getSurveyPopupDelaySeconds() {
        return this.surveyPopupDelaySeconds;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final SurveyAppearanceWidgetType getWidgetType() {
        return this.widgetType;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getWidgetSelector() {
        return this.widgetSelector;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getWidgetLabel() {
        return this.widgetLabel;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getWidgetColor() {
        return this.widgetColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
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

    public final SurveyAppearance copy(SurveyAppearancePosition position, String fontFamily, String backgroundColor, String submitButtonColor, String submitButtonText, String submitButtonTextColor, String textColor, String descriptionTextColor, String ratingButtonColor, String ratingButtonActiveColor, String ratingButtonHoverColor, String inputBackground, String inputTextColor, Boolean whiteLabel, Boolean autoDisappear, Boolean displayThankYouMessage, String thankYouMessageHeader, String thankYouMessageDescription, SurveyTextContentType thankYouMessageDescriptionContentType, String thankYouMessageCloseButtonText, String borderColor, String placeholder, Boolean shuffleQuestions, Double surveyPopupDelaySeconds, SurveyAppearanceWidgetType widgetType, String widgetSelector, String widgetLabel, String widgetColor) {
        Intrinsics.checkNotNullParameter(borderColor, "borderColor");
        return new SurveyAppearance(position, fontFamily, backgroundColor, submitButtonColor, submitButtonText, submitButtonTextColor, textColor, descriptionTextColor, ratingButtonColor, ratingButtonActiveColor, ratingButtonHoverColor, inputBackground, inputTextColor, whiteLabel, autoDisappear, displayThankYouMessage, thankYouMessageHeader, thankYouMessageDescription, thankYouMessageDescriptionContentType, thankYouMessageCloseButtonText, borderColor, placeholder, shuffleQuestions, surveyPopupDelaySeconds, widgetType, widgetSelector, widgetLabel, widgetColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyAppearance)) {
            return false;
        }
        SurveyAppearance surveyAppearance = (SurveyAppearance) other;
        return this.position == surveyAppearance.position && Intrinsics.areEqual(this.fontFamily, surveyAppearance.fontFamily) && Intrinsics.areEqual(this.backgroundColor, surveyAppearance.backgroundColor) && Intrinsics.areEqual(this.submitButtonColor, surveyAppearance.submitButtonColor) && Intrinsics.areEqual(this.submitButtonText, surveyAppearance.submitButtonText) && Intrinsics.areEqual(this.submitButtonTextColor, surveyAppearance.submitButtonTextColor) && Intrinsics.areEqual(this.textColor, surveyAppearance.textColor) && Intrinsics.areEqual(this.descriptionTextColor, surveyAppearance.descriptionTextColor) && Intrinsics.areEqual(this.ratingButtonColor, surveyAppearance.ratingButtonColor) && Intrinsics.areEqual(this.ratingButtonActiveColor, surveyAppearance.ratingButtonActiveColor) && Intrinsics.areEqual(this.ratingButtonHoverColor, surveyAppearance.ratingButtonHoverColor) && Intrinsics.areEqual(this.inputBackground, surveyAppearance.inputBackground) && Intrinsics.areEqual(this.inputTextColor, surveyAppearance.inputTextColor) && Intrinsics.areEqual(this.whiteLabel, surveyAppearance.whiteLabel) && Intrinsics.areEqual(this.autoDisappear, surveyAppearance.autoDisappear) && Intrinsics.areEqual(this.displayThankYouMessage, surveyAppearance.displayThankYouMessage) && Intrinsics.areEqual(this.thankYouMessageHeader, surveyAppearance.thankYouMessageHeader) && Intrinsics.areEqual(this.thankYouMessageDescription, surveyAppearance.thankYouMessageDescription) && this.thankYouMessageDescriptionContentType == surveyAppearance.thankYouMessageDescriptionContentType && Intrinsics.areEqual(this.thankYouMessageCloseButtonText, surveyAppearance.thankYouMessageCloseButtonText) && Intrinsics.areEqual(this.borderColor, surveyAppearance.borderColor) && Intrinsics.areEqual(this.placeholder, surveyAppearance.placeholder) && Intrinsics.areEqual(this.shuffleQuestions, surveyAppearance.shuffleQuestions) && Intrinsics.areEqual((Object) this.surveyPopupDelaySeconds, (Object) surveyAppearance.surveyPopupDelaySeconds) && this.widgetType == surveyAppearance.widgetType && Intrinsics.areEqual(this.widgetSelector, surveyAppearance.widgetSelector) && Intrinsics.areEqual(this.widgetLabel, surveyAppearance.widgetLabel) && Intrinsics.areEqual(this.widgetColor, surveyAppearance.widgetColor);
    }

    public int hashCode() {
        SurveyAppearancePosition surveyAppearancePosition = this.position;
        int iHashCode = (surveyAppearancePosition == null ? 0 : surveyAppearancePosition.hashCode()) * 31;
        String str = this.fontFamily;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.submitButtonColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.submitButtonText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.submitButtonTextColor;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.textColor;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.descriptionTextColor;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ratingButtonColor;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.ratingButtonActiveColor;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.ratingButtonHoverColor;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.inputBackground;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.inputTextColor;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Boolean bool = this.whiteLabel;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.autoDisappear;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.displayThankYouMessage;
        int iHashCode16 = (iHashCode15 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str13 = this.thankYouMessageHeader;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.thankYouMessageDescription;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        SurveyTextContentType surveyTextContentType = this.thankYouMessageDescriptionContentType;
        int iHashCode19 = (iHashCode18 + (surveyTextContentType == null ? 0 : surveyTextContentType.hashCode())) * 31;
        String str15 = this.thankYouMessageCloseButtonText;
        int iHashCode20 = (((iHashCode19 + (str15 == null ? 0 : str15.hashCode())) * 31) + this.borderColor.hashCode()) * 31;
        String str16 = this.placeholder;
        int iHashCode21 = (iHashCode20 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Boolean bool4 = this.shuffleQuestions;
        int iHashCode22 = (iHashCode21 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Double d = this.surveyPopupDelaySeconds;
        int iHashCode23 = (iHashCode22 + (d == null ? 0 : d.hashCode())) * 31;
        SurveyAppearanceWidgetType surveyAppearanceWidgetType = this.widgetType;
        int iHashCode24 = (iHashCode23 + (surveyAppearanceWidgetType == null ? 0 : surveyAppearanceWidgetType.hashCode())) * 31;
        String str17 = this.widgetSelector;
        int iHashCode25 = (iHashCode24 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.widgetLabel;
        int iHashCode26 = (iHashCode25 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.widgetColor;
        return iHashCode26 + (str19 != null ? str19.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SurveyAppearance(position=");
        sb.append(this.position).append(", fontFamily=").append(this.fontFamily).append(", backgroundColor=").append(this.backgroundColor).append(", submitButtonColor=").append(this.submitButtonColor).append(", submitButtonText=").append(this.submitButtonText).append(", submitButtonTextColor=").append(this.submitButtonTextColor).append(", textColor=").append(this.textColor).append(", descriptionTextColor=").append(this.descriptionTextColor).append(", ratingButtonColor=").append(this.ratingButtonColor).append(", ratingButtonActiveColor=").append(this.ratingButtonActiveColor).append(", ratingButtonHoverColor=").append(this.ratingButtonHoverColor).append(", inputBackground=");
        sb.append(this.inputBackground).append(", inputTextColor=").append(this.inputTextColor).append(", whiteLabel=").append(this.whiteLabel).append(", autoDisappear=").append(this.autoDisappear).append(", displayThankYouMessage=").append(this.displayThankYouMessage).append(", thankYouMessageHeader=").append(this.thankYouMessageHeader).append(", thankYouMessageDescription=").append(this.thankYouMessageDescription).append(", thankYouMessageDescriptionContentType=").append(this.thankYouMessageDescriptionContentType).append(", thankYouMessageCloseButtonText=").append(this.thankYouMessageCloseButtonText).append(", borderColor=").append(this.borderColor).append(", placeholder=").append(this.placeholder).append(", shuffleQuestions=").append(this.shuffleQuestions);
        sb.append(", surveyPopupDelaySeconds=").append(this.surveyPopupDelaySeconds).append(", widgetType=").append(this.widgetType).append(", widgetSelector=").append(this.widgetSelector).append(", widgetLabel=").append(this.widgetLabel).append(", widgetColor=").append(this.widgetColor).append(')');
        return sb.toString();
    }

    public SurveyAppearance(SurveyAppearancePosition surveyAppearancePosition, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool, Boolean bool2, Boolean bool3, String str13, String str14, SurveyTextContentType surveyTextContentType, String str15, String borderColor, String str16, Boolean bool4, Double d, SurveyAppearanceWidgetType surveyAppearanceWidgetType, String str17, String str18, String str19) {
        Intrinsics.checkNotNullParameter(borderColor, "borderColor");
        this.position = surveyAppearancePosition;
        this.fontFamily = str;
        this.backgroundColor = str2;
        this.submitButtonColor = str3;
        this.submitButtonText = str4;
        this.submitButtonTextColor = str5;
        this.textColor = str6;
        this.descriptionTextColor = str7;
        this.ratingButtonColor = str8;
        this.ratingButtonActiveColor = str9;
        this.ratingButtonHoverColor = str10;
        this.inputBackground = str11;
        this.inputTextColor = str12;
        this.whiteLabel = bool;
        this.autoDisappear = bool2;
        this.displayThankYouMessage = bool3;
        this.thankYouMessageHeader = str13;
        this.thankYouMessageDescription = str14;
        this.thankYouMessageDescriptionContentType = surveyTextContentType;
        this.thankYouMessageCloseButtonText = str15;
        this.borderColor = borderColor;
        this.placeholder = str16;
        this.shuffleQuestions = bool4;
        this.surveyPopupDelaySeconds = d;
        this.widgetType = surveyAppearanceWidgetType;
        this.widgetSelector = str17;
        this.widgetLabel = str18;
        this.widgetColor = str19;
    }

    public final SurveyAppearancePosition getPosition() {
        return this.position;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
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

    public final String getRatingButtonHoverColor() {
        return this.ratingButtonHoverColor;
    }

    public final String getInputBackground() {
        return this.inputBackground;
    }

    public final String getInputTextColor() {
        return this.inputTextColor;
    }

    public final Boolean getWhiteLabel() {
        return this.whiteLabel;
    }

    public final Boolean getAutoDisappear() {
        return this.autoDisappear;
    }

    public final Boolean getDisplayThankYouMessage() {
        return this.displayThankYouMessage;
    }

    public final String getThankYouMessageHeader() {
        return this.thankYouMessageHeader;
    }

    public final String getThankYouMessageDescription() {
        return this.thankYouMessageDescription;
    }

    public final SurveyTextContentType getThankYouMessageDescriptionContentType() {
        return this.thankYouMessageDescriptionContentType;
    }

    public final String getThankYouMessageCloseButtonText() {
        return this.thankYouMessageCloseButtonText;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final Boolean getShuffleQuestions() {
        return this.shuffleQuestions;
    }

    public final Double getSurveyPopupDelaySeconds() {
        return this.surveyPopupDelaySeconds;
    }

    public final SurveyAppearanceWidgetType getWidgetType() {
        return this.widgetType;
    }

    public final String getWidgetSelector() {
        return this.widgetSelector;
    }

    public final String getWidgetLabel() {
        return this.widgetLabel;
    }

    public final String getWidgetColor() {
        return this.widgetColor;
    }
}
