package com.posthog.android.surveys;

import android.content.Context;
import com.facebook.react.modules.dialog.DialogModule;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.posthog.PostHogConfig;
import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.android.internal.DeviceUtilsKt;
import com.posthog.android.internal.RegexUtilsKt;
import com.posthog.internal.PostHogDateUtilsKt;
import com.posthog.internal.PostHogPreferences;
import com.posthog.internal.PostHogRemoteConfig;
import com.posthog.internal.surveys.PostHogSurveysHandler;
import com.posthog.internal.surveys.ResolvedSurveyTranslations;
import com.posthog.internal.surveys.SurveyLanguageDetectionKt;
import com.posthog.internal.surveys.SurveyTranslationApplierKt;
import com.posthog.internal.surveys.SurveyUtilsKt;
import com.posthog.surveys.PostHogDisplaySurvey;
import com.posthog.surveys.PostHogNextSurveyQuestion;
import com.posthog.surveys.PostHogSurveyResponse;
import com.posthog.surveys.PostHogSurveysDefaultDelegate;
import com.posthog.surveys.PostHogSurveysDelegate;
import com.posthog.surveys.RatingSurveyQuestion;
import com.posthog.surveys.SingleSurveyQuestion;
import com.posthog.surveys.Survey;
import com.posthog.surveys.SurveyConditions;
import com.posthog.surveys.SurveyEventCondition;
import com.posthog.surveys.SurveyEventConditions;
import com.posthog.surveys.SurveyFeatureFlagKeyValue;
import com.posthog.surveys.SurveyMatchType;
import com.posthog.surveys.SurveyPropertyFilter;
import com.posthog.surveys.SurveyQuestion;
import com.posthog.surveys.SurveyQuestionBranching;
import com.posthog.surveys.SurveyQuestionTranslation;
import com.posthog.surveys.SurveyType;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogSurveysIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 |2\u00020\u00012\u00020\u0002:\u0001|B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010&\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010(\u001a\u00020'H\u0016J\u0016\u0010)\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0016J\b\u0010+\u001a\u00020,H\u0002J\u0012\u00102\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001bH\u0002J\u0013\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0000¢\u0006\u0002\b7J\u0016\u00108\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0002J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0002J\u0015\u00109\u001a\u00020'2\u0006\u00105\u001a\u00020\u001bH\u0000¢\u0006\u0002\b:J\r\u0010;\u001a\u00020'H\u0000¢\u0006\u0002\b<J \u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020$H\u0002J8\u0010C\u001a\u0004\u0018\u00010>2\u0006\u00105\u001a\u00020\u001b2\b\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010B\u001a\u00020$2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\nH\u0002J6\u0010G\u001a\u0004\u0018\u00010>2\u0006\u0010D\u001a\u00020E2\u0006\u0010B\u001a\u00020H2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010I\u001a\u00020AH\u0002J6\u0010J\u001a\u0004\u0018\u00010>2\u0006\u0010D\u001a\u00020E2\u0006\u0010B\u001a\u00020K2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010I\u001a\u00020AH\u0002J\u001a\u0010L\u001a\u0004\u0018\u00010>2\u0006\u0010M\u001a\u00020\u00132\u0006\u0010I\u001a\u00020AH\u0002J\u001a\u0010N\u001a\u0004\u0018\u00010\u000e2\u0006\u0010O\u001a\u00020A2\u0006\u0010P\u001a\u00020AH\u0002J\n\u0010S\u001a\u0004\u0018\u00010\u000eH\u0002J\r\u0010T\u001a\u00020\u000fH\u0000¢\u0006\u0002\bUJ\r\u0010V\u001a\u00020'H\u0000¢\u0006\u0002\bWJ\u0010\u0010X\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001bH\u0002J\b\u0010Y\u001a\u00020'H\u0002J\u001a\u0010Z\u001a\u00020'2\u0006\u00105\u001a\u00020\u001b2\b\u0010[\u001a\u0004\u0018\u00010\u000eH\u0002J@\u0010\\\u001a\u00020'2\u0006\u00105\u001a\u00020\u001b2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020$0\n2\b\u0010[\u001a\u0004\u0018\u00010\u000e2\u0010\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010_\u0018\u00010\rH\u0002J@\u0010`\u001a\u00020'2\u0006\u00105\u001a\u00020\u001b2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020$0\n2\b\u0010[\u001a\u0004\u0018\u00010\u000e2\u0010\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010_\u0018\u00010\rH\u0002JB\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\n2\u0006\u00105\u001a\u00020\u001b2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020$0\n2\u0010\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010_\u0018\u00010\rH\u0002J\u001c\u0010b\u001a\u00020\u000f2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020$0\nH\u0002J:\u0010c\u001a\u00020'2\u0006\u0010d\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u001b2\u0014\b\u0002\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\n2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u000eH\u0002J\u001c\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\n2\u0006\u00105\u001a\u00020\u001bH\u0002J\u0018\u0010g\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u001b2\u0006\u0010h\u001a\u00020\u000eH\u0002J\u0010\u0010i\u001a\u00020\u000e2\u0006\u0010j\u001a\u00020AH\u0002J\u0010\u0010k\u001a\u00020\u000e2\u0006\u0010l\u001a\u00020\u000eH\u0002J\u0010\u0010m\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u001bH\u0002J\u0014\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\nH\u0002J\u0010\u0010o\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001bH\u0002J\u0010\u0010p\u001a\u00020'2\u0006\u00105\u001a\u00020\u001bH\u0002J\n\u0010q\u001a\u0004\u0018\u00010rH\u0002J\u0010\u0010s\u001a\u00020'2\u0006\u0010t\u001a\u00020rH\u0002J\u0010\u0010u\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001bH\u0002J&\u0010v\u001a\u00020'2\u0006\u0010d\u001a\u00020\u000e2\u0014\u0010w\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0016J4\u0010x\u001a\u00020\u000f2\u0014\u0010y\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020z\u0018\u00010\n2\u0014\u0010{\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\t\u001a&\u0012\u0004\u0012\u00020\u000b\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0 X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\r0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020$0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010-\u001a\u0004\u0018\u00010,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0010\u0010Q\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006}"}, d2 = {"Lcom/posthog/android/surveys/PostHogSurveysIntegration;", "Lcom/posthog/PostHogIntegration;", "Lcom/posthog/internal/surveys/PostHogSurveysHandler;", "context", "Landroid/content/Context;", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Landroid/content/Context;Lcom/posthog/PostHogConfig;)V", "surveyValidationMap", "", "Lcom/posthog/surveys/SurveyMatchType;", "Lkotlin/Function2;", "", "", "", "deviceType", "appContext", "surveysLock", "", "seenSurveysLock", "eventActivationLock", "activeSurveyLock", "lifecycleLock", "postHog", "Lcom/posthog/PostHogInterface;", "cachedSurveys", "Lcom/posthog/surveys/Survey;", "surveySeenKeyPrefix", "seenSurveyKeys", "", "eventActivatedSurveys", "", "eventsToSurveys", "Lcom/posthog/android/surveys/SurveyEventMapping;", "currentSurveyResponses", "Lcom/posthog/surveys/PostHogSurveyResponse;", "activeSurveyCompleted", "install", "", "uninstall", "onSurveysLoaded", "surveys", "getSurveysDelegate", "Lcom/posthog/surveys/PostHogSurveysDelegate;", "autoDiscoveredComposeDelegate", "getAutoDiscoveredComposeDelegate", "()Lcom/posthog/surveys/PostHogSurveysDelegate;", "autoDiscoveredComposeDelegate$delegate", "Lkotlin/Lazy;", "defaultMatchType", "matchType", "doesSurveyDeviceTypesMatch", "survey", "getActiveMatchingSurveys", "getActiveMatchingSurveys$posthog_android_release", "rebuildEventsToSurveysMap", "showSurvey", "showSurvey$posthog_android_release", "cleanupSurveys", "cleanupSurveys$posthog_android_release", "getNextQuestion", "Lcom/posthog/surveys/PostHogNextSurveyQuestion;", "originalSurvey", "currentIndex", "", "response", "getResponseBasedNextQuestion", "question", "Lcom/posthog/surveys/SurveyQuestion;", "responseValues", "handleSingleChoiceResponseBranching", "Lcom/posthog/surveys/PostHogSurveyResponse$SingleChoice;", "totalQuestions", "handleRatingResponseBranching", "Lcom/posthog/surveys/PostHogSurveyResponse$Rating;", "processBranchingStep", "nextIndex", "getRatingBucketForResponseValue", "scale", "value", "activeSurvey", "isStarted", "resolveDisplayLanguage", "canShowNextSurvey", "canShowNextSurvey$posthog_android_release", "showNextSurvey", "showNextSurvey$posthog_android_release", "canAutoDisplaySurvey", "clearActiveSurvey", "sendSurveyShownEvent", "language", "sendSurveySentEvent", "responses", "questionTranslations", "Lcom/posthog/surveys/SurveyQuestionTranslation;", "sendSurveyDismissedEvent", "buildSurveyResponseProperties", "surveyHasResponses", "sendSurveyEvent", "event", "additionalProperties", "getBaseSurveyEventProperties", "getSurveyInteractionProperty", "property", "getLegacyResponseKey", FirebaseAnalytics.Param.INDEX, "getQuestionIdResponseKey", "questionId", "getSurveySeenKey", "getSeenSurveyKeys", "getSurveySeen", "setSurveySeen", "getLastSeenSurveyDate", "Ljava/util/Date;", "setLastSeenSurveyDate", "date", "isSurveyEventActivated", "onEvent", DiagnosticsEntry.PROPERTIES_KEY, "matchPropertyFilters", "propertyFilters", "Lcom/posthog/surveys/SurveyPropertyFilter;", "eventProperties", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogSurveysIntegration implements PostHogIntegration, PostHogSurveysHandler {
    private static final String COMPOSE_DELEGATE_CLASS_NAME = "com.posthog.android.surveys.compose.PostHogSurveysComposeDelegate";
    private static final Companion Companion = new Companion(null);
    private static final long NEXT_SURVEY_TRANSITION_DELAY_MS = 750;
    private Survey activeSurvey;
    private boolean activeSurveyCompleted;
    private final Object activeSurveyLock;
    private final Context appContext;

    /* JADX INFO: renamed from: autoDiscoveredComposeDelegate$delegate, reason: from kotlin metadata */
    private final Lazy autoDiscoveredComposeDelegate;
    private List<Survey> cachedSurveys;
    private final PostHogConfig config;
    private final Map<String, PostHogSurveyResponse> currentSurveyResponses;
    private final String deviceType;
    private final Set<String> eventActivatedSurveys;
    private final Object eventActivationLock;
    private final Map<String, List<SurveyEventMapping>> eventsToSurveys;
    private boolean isStarted;
    private final Object lifecycleLock;
    private PostHogInterface postHog;
    private Map<String, Boolean> seenSurveyKeys;
    private final Object seenSurveysLock;
    private final String surveySeenKeyPrefix;
    private final Map<SurveyMatchType, Function2<List<String>, String, Boolean>> surveyValidationMap;
    private final Object surveysLock;

    public PostHogSurveysIntegration(Context context, PostHogConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.surveyValidationMap = MapsKt.mapOf(TuplesKt.to(SurveyMatchType.I_CONTAINS, new Function2() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PostHogSurveysIntegration.surveyValidationMap$lambda$1((List) obj, (String) obj2));
            }
        }), TuplesKt.to(SurveyMatchType.NOT_I_CONTAINS, new Function2() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PostHogSurveysIntegration.surveyValidationMap$lambda$3((List) obj, (String) obj2));
            }
        }), TuplesKt.to(SurveyMatchType.REGEX, new Function2() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PostHogSurveysIntegration.surveyValidationMap$lambda$5((List) obj, (String) obj2));
            }
        }), TuplesKt.to(SurveyMatchType.NOT_REGEX, new Function2() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PostHogSurveysIntegration.surveyValidationMap$lambda$7((List) obj, (String) obj2));
            }
        }), TuplesKt.to(SurveyMatchType.EXACT, new Function2() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PostHogSurveysIntegration.surveyValidationMap$lambda$9((List) obj, (String) obj2));
            }
        }), TuplesKt.to(SurveyMatchType.IS_NOT, new Function2() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PostHogSurveysIntegration.surveyValidationMap$lambda$11((List) obj, (String) obj2));
            }
        }), TuplesKt.to(SurveyMatchType.GT, new Function2() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PostHogSurveysIntegration.surveyValidationMap$lambda$14((List) obj, (String) obj2));
            }
        }), TuplesKt.to(SurveyMatchType.LT, new Function2() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PostHogSurveysIntegration.surveyValidationMap$lambda$17((List) obj, (String) obj2));
            }
        }));
        String deviceType = DeviceUtilsKt.getDeviceType(context);
        this.deviceType = deviceType == null ? "Mobile" : deviceType;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext != null ? applicationContext : context;
        this.surveysLock = new Object();
        this.seenSurveysLock = new Object();
        this.eventActivationLock = new Object();
        this.activeSurveyLock = new Object();
        this.lifecycleLock = new Object();
        this.cachedSurveys = CollectionsKt.emptyList();
        this.surveySeenKeyPrefix = "seenSurvey_";
        this.eventActivatedSurveys = new LinkedHashSet();
        this.eventsToSurveys = new LinkedHashMap();
        this.currentSurveyResponses = new LinkedHashMap();
        this.autoDiscoveredComposeDelegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostHogSurveysIntegration.autoDiscoveredComposeDelegate_delegate$lambda$24(this.f$0);
            }
        });
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        PostHogIntegration.DefaultImpls.onRemoteConfig(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean surveyValidationMap$lambda$1(List targets, String value) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(value, "value");
        List list = targets;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains((CharSequence) value, (CharSequence) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean surveyValidationMap$lambda$3(List targets, String value) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(value, "value");
        List list = targets;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains((CharSequence) value, (CharSequence) it.next(), true)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean surveyValidationMap$lambda$5(List targets, String value) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(value, "value");
        List list = targets;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (RegexUtilsKt.isMatchingRegex(value, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean surveyValidationMap$lambda$7(List targets, String value) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(value, "value");
        List list = targets;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (RegexUtilsKt.isMatchingRegex(value, (String) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean surveyValidationMap$lambda$9(List targets, String value) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(value, "value");
        List list = targets;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(value, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean surveyValidationMap$lambda$11(List targets, String value) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(value, "value");
        List list = targets;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(value, (String) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean surveyValidationMap$lambda$14(List targets, String value) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(value, "value");
        Double doubleOrNull = StringsKt.toDoubleOrNull(value);
        if (doubleOrNull == null) {
            return false;
        }
        List list = targets;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Double doubleOrNull2 = StringsKt.toDoubleOrNull((String) it.next());
            if (doubleOrNull2 != null) {
                if (doubleOrNull.doubleValue() > doubleOrNull2.doubleValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean surveyValidationMap$lambda$17(List targets, String value) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(value, "value");
        Double doubleOrNull = StringsKt.toDoubleOrNull(value);
        if (doubleOrNull == null) {
            return false;
        }
        List list = targets;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Double doubleOrNull2 = StringsKt.toDoubleOrNull((String) it.next());
            if (doubleOrNull2 != null) {
                if (doubleOrNull.doubleValue() < doubleOrNull2.doubleValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.posthog.PostHogIntegration
    public void install(PostHogInterface postHog) {
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        this.postHog = postHog;
        synchronized (this.lifecycleLock) {
            this.isStarted = true;
            Unit unit = Unit.INSTANCE;
        }
        getSurveysDelegate();
        showNextSurvey$posthog_android_release();
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        synchronized (this.lifecycleLock) {
            this.isStarted = false;
            Unit unit = Unit.INSTANCE;
        }
        cleanupSurveys$posthog_android_release();
        clearActiveSurvey();
        this.postHog = null;
    }

    @Override // com.posthog.internal.surveys.PostHogSurveysHandler
    public void onSurveysLoaded(List<Survey> surveys) {
        boolean z;
        Intrinsics.checkNotNullParameter(surveys, "surveys");
        synchronized (this.surveysLock) {
            this.cachedSurveys = surveys;
            Unit unit = Unit.INSTANCE;
        }
        synchronized (this.eventActivationLock) {
            rebuildEventsToSurveysMap(surveys);
            Unit unit2 = Unit.INSTANCE;
        }
        synchronized (this.lifecycleLock) {
            z = this.isStarted;
        }
        if (z) {
            showNextSurvey$posthog_android_release();
        }
    }

    private final PostHogSurveysDelegate getSurveysDelegate() {
        PostHogSurveysDelegate autoDiscoveredComposeDelegate;
        PostHogSurveysDelegate surveysDelegate = this.config.getSurveysConfig().getSurveysDelegate();
        return ((surveysDelegate instanceof PostHogSurveysDefaultDelegate) && (autoDiscoveredComposeDelegate = getAutoDiscoveredComposeDelegate()) != null) ? autoDiscoveredComposeDelegate : surveysDelegate;
    }

    private final PostHogSurveysDelegate getAutoDiscoveredComposeDelegate() {
        return (PostHogSurveysDelegate) this.autoDiscoveredComposeDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostHogSurveysDelegate autoDiscoveredComposeDelegate_delegate$lambda$24(PostHogSurveysIntegration postHogSurveysIntegration) {
        try {
            Object objNewInstance = Class.forName(COMPOSE_DELEGATE_CLASS_NAME).getConstructor(Context.class).newInstance(postHogSurveysIntegration.appContext);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.posthog.surveys.PostHogSurveysDelegate");
            PostHogSurveysDelegate postHogSurveysDelegate = (PostHogSurveysDelegate) objNewInstance;
            postHogSurveysIntegration.config.getLogger().log("Surveys: auto-discovered Compose UI delegate.");
            return postHogSurveysDelegate;
        } catch (Throwable th) {
            postHogSurveysIntegration.config.getLogger().log("Surveys: Compose UI module not found, using default delegate: " + th);
            return null;
        }
    }

    private final SurveyMatchType defaultMatchType(SurveyMatchType matchType) {
        return matchType == null ? SurveyMatchType.I_CONTAINS : matchType;
    }

    private final boolean doesSurveyDeviceTypesMatch(Survey survey) {
        List<String> deviceTypes;
        SurveyConditions conditions = survey.getConditions();
        if (conditions == null || (deviceTypes = conditions.getDeviceTypes()) == null || deviceTypes.isEmpty()) {
            return true;
        }
        SurveyConditions conditions2 = survey.getConditions();
        Function2<List<String>, String, Boolean> function2 = this.surveyValidationMap.get(defaultMatchType(conditions2 != null ? conditions2.getDeviceTypesMatchType() : null));
        if (function2 != null) {
            return function2.invoke(deviceTypes, this.deviceType).booleanValue();
        }
        return true;
    }

    public final List<Survey> getActiveMatchingSurveys$posthog_android_release() {
        List<Survey> list;
        if (!this.config.getSurveys()) {
            return CollectionsKt.emptyList();
        }
        synchronized (this.surveysLock) {
            list = this.cachedSurveys;
        }
        return getActiveMatchingSurveys(list);
    }

    private final void rebuildEventsToSurveysMap(List<Survey> surveys) {
        SurveyEventConditions events;
        List<SurveyEventCondition> values;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Survey survey : surveys) {
            SurveyConditions conditions = survey.getConditions();
            if (conditions != null && (events = conditions.getEvents()) != null && (values = events.getValues()) != null) {
                for (SurveyEventCondition surveyEventCondition : values) {
                    String name = surveyEventCondition.getName();
                    if (name.length() > 0) {
                        Object obj = linkedHashMap.get(name);
                        if (obj == null) {
                            obj = (List) new ArrayList();
                            linkedHashMap.put(name, obj);
                        }
                        ((List) obj).add(new SurveyEventMapping(survey.getId(), surveyEventCondition));
                    }
                }
            }
        }
        synchronized (this.eventsToSurveys) {
            this.eventsToSurveys.clear();
            this.eventsToSurveys.putAll(linkedHashMap);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<Survey> getActiveMatchingSurveys(List<Survey> surveys) {
        boolean z;
        String str;
        String internalTargetingFlagKey;
        PostHogInterface postHogInterface = this.postHog;
        if (postHogInterface == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : surveys) {
            Survey survey = (Survey) obj;
            if (survey.getStartDate() != null && survey.getEndDate() == null && doesSurveyDeviceTypesMatch(survey) && !getSurveySeen(survey) && SurveyUtilsKt.hasWaitPeriodPassed(survey, getLastSeenSurveyDate(), this.config.getDateProvider().currentDate())) {
                ArrayList arrayList2 = new ArrayList();
                String linkedFlagKey = survey.getLinkedFlagKey();
                if (linkedFlagKey != null) {
                    if (linkedFlagKey.length() <= 0) {
                        linkedFlagKey = null;
                    }
                    if (linkedFlagKey != null) {
                        arrayList2.add(linkedFlagKey);
                    }
                }
                String targetingFlagKey = survey.getTargetingFlagKey();
                if (targetingFlagKey != null) {
                    if (targetingFlagKey.length() <= 0) {
                        targetingFlagKey = null;
                    }
                    if (targetingFlagKey != null) {
                        arrayList2.add(targetingFlagKey);
                    }
                }
                if (!SurveyUtilsKt.canActivateRepeatedly(survey) && (internalTargetingFlagKey = survey.getInternalTargetingFlagKey()) != null) {
                    String str2 = internalTargetingFlagKey.length() > 0 ? internalTargetingFlagKey : null;
                    if (str2 != null) {
                        arrayList2.add(str2);
                    }
                }
                List<SurveyFeatureFlagKeyValue> featureFlagKeys = survey.getFeatureFlagKeys();
                if (featureFlagKeys != null) {
                    for (SurveyFeatureFlagKeyValue surveyFeatureFlagKeyValue : featureFlagKeys) {
                        String value = surveyFeatureFlagKeyValue.getValue();
                        if (surveyFeatureFlagKeyValue.getKey().length() > 0 && (str = value) != null && str.length() != 0) {
                            arrayList2.add(value);
                        }
                    }
                }
                ArrayList arrayList3 = arrayList2;
                if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                    z = true;
                    if (SurveyUtilsKt.hasEvents(survey)) {
                    }
                    if (!z) {
                    }
                } else {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        if (!PostHogInterface.DefaultImpls.isFeatureEnabled$default(postHogInterface, (String) it.next(), false, null, 6, null)) {
                            z = false;
                            break;
                        }
                    }
                    z = true;
                    boolean zIsSurveyEventActivated = SurveyUtilsKt.hasEvents(survey) ? isSurveyEventActivated(survey) : true;
                    if (!z && zIsSurveyEventActivated) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void showSurvey$posthog_android_release(final Survey survey) {
        Intrinsics.checkNotNullParameter(survey, "survey");
        if (!canShowNextSurvey$posthog_android_release()) {
            this.config.getLogger().log("Cannot show survey - another survey is already active");
            return;
        }
        ResolvedSurveyTranslations resolvedSurveyTranslationsResolveSurveyTranslations = SurveyTranslationApplierKt.resolveSurveyTranslations(survey, resolveDisplayLanguage());
        final String matchedKey = resolvedSurveyTranslationsResolveSurveyTranslations.getMatchedKey();
        final List<SurveyQuestionTranslation> questions = resolvedSurveyTranslationsResolveSurveyTranslations.getQuestions();
        getSurveysDelegate().renderSurvey(PostHogDisplaySurvey.INSTANCE.toDisplaySurvey(survey, resolvedSurveyTranslationsResolveSurveyTranslations.getSurvey(), questions), new Function1() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogSurveysIntegration.showSurvey$lambda$41(survey, this, matchedKey, (PostHogDisplaySurvey) obj);
            }
        }, new Function3() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PostHogSurveysIntegration.showSurvey$lambda$46(this.f$0, survey, matchedKey, questions, (PostHogDisplaySurvey) obj, ((Integer) obj2).intValue(), (PostHogSurveyResponse) obj3);
            }
        }, new Function1() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogSurveysIntegration.showSurvey$lambda$49(this.f$0, survey, matchedKey, questions, (PostHogDisplaySurvey) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSurvey$lambda$41(Survey survey, PostHogSurveysIntegration postHogSurveysIntegration, String str, PostHogDisplaySurvey shownSurvey) {
        Intrinsics.checkNotNullParameter(shownSurvey, "shownSurvey");
        if (Intrinsics.areEqual(shownSurvey.getId(), survey.getId())) {
            synchronized (postHogSurveysIntegration.activeSurveyLock) {
                if (postHogSurveysIntegration.activeSurvey == null) {
                    postHogSurveysIntegration.activeSurvey = survey;
                    postHogSurveysIntegration.activeSurveyCompleted = false;
                    postHogSurveysIntegration.currentSurveyResponses.clear();
                }
                Unit unit = Unit.INSTANCE;
            }
            postHogSurveysIntegration.sendSurveyShownEvent(survey, str);
            if (SurveyUtilsKt.hasEvents(survey)) {
                synchronized (postHogSurveysIntegration.eventActivationLock) {
                    postHogSurveysIntegration.eventActivatedSurveys.remove(survey.getId());
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        } else {
            postHogSurveysIntegration.config.getLogger().log("Received a show event for a non-matching survey: " + shownSurvey.getId() + " vs " + survey.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostHogNextSurveyQuestion showSurvey$lambda$46(PostHogSurveysIntegration postHogSurveysIntegration, Survey survey, String str, List list, PostHogDisplaySurvey responseSurvey, int i, PostHogSurveyResponse response) {
        String id;
        Intrinsics.checkNotNullParameter(responseSurvey, "responseSurvey");
        Intrinsics.checkNotNullParameter(response, "response");
        PostHogNextSurveyQuestion nextQuestion = postHogSurveysIntegration.getNextQuestion(survey, i, response);
        synchronized (postHogSurveysIntegration.activeSurveyLock) {
            Survey survey2 = postHogSurveysIntegration.activeSurvey;
            if (survey2 != null && Intrinsics.areEqual(responseSurvey.getId(), survey2.getId())) {
                postHogSurveysIntegration.currentSurveyResponses.put(postHogSurveysIntegration.getLegacyResponseKey(i), response);
                SurveyQuestion surveyQuestion = (SurveyQuestion) CollectionsKt.getOrNull(survey.getQuestions(), i);
                if (surveyQuestion != null && (id = surveyQuestion.getId()) != null) {
                    if (id.length() <= 0) {
                        id = null;
                    }
                    if (id != null) {
                        postHogSurveysIntegration.currentSurveyResponses.put(postHogSurveysIntegration.getQuestionIdResponseKey(id), response);
                    }
                }
                boolean isSurveyCompleted = nextQuestion.getIsSurveyCompleted();
                postHogSurveysIntegration.activeSurveyCompleted = isSurveyCompleted;
                Map<String, ? extends PostHogSurveyResponse> map = isSurveyCompleted ? MapsKt.toMap(postHogSurveysIntegration.currentSurveyResponses) : null;
                Unit unit = Unit.INSTANCE;
                if (map != null) {
                    postHogSurveysIntegration.sendSurveySentEvent(survey, map, str, list);
                }
                return nextQuestion;
            }
            postHogSurveysIntegration.config.getLogger().log("Received a response event for a non-active survey");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSurvey$lambda$49(final PostHogSurveysIntegration postHogSurveysIntegration, Survey survey, String str, List list, PostHogDisplaySurvey postHogDisplaySurvey) {
        Intrinsics.checkNotNullParameter(postHogDisplaySurvey, "<unused var>");
        MapsKt.emptyMap();
        synchronized (postHogSurveysIntegration.activeSurveyLock) {
            Survey survey2 = postHogSurveysIntegration.activeSurvey;
            if (survey2 != null && Intrinsics.areEqual(survey.getId(), survey2.getId())) {
                Map<String, ? extends PostHogSurveyResponse> map = MapsKt.toMap(postHogSurveysIntegration.currentSurveyResponses);
                boolean z = postHogSurveysIntegration.activeSurveyCompleted;
                postHogSurveysIntegration.activeSurvey = null;
                postHogSurveysIntegration.activeSurveyCompleted = false;
                postHogSurveysIntegration.currentSurveyResponses.clear();
                Unit unit = Unit.INSTANCE;
                if (!z) {
                    postHogSurveysIntegration.sendSurveyDismissedEvent(survey, map, str, list);
                }
                postHogSurveysIntegration.setSurveySeen(survey);
                new Thread(new Runnable() { // from class: com.posthog.android.surveys.PostHogSurveysIntegration$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        PostHogSurveysIntegration.showSurvey$lambda$49$lambda$48(this.f$0);
                    }
                }).start();
                return Unit.INSTANCE;
            }
            postHogSurveysIntegration.config.getLogger().log("[Surveys] Received a close event for a non-active survey");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSurvey$lambda$49$lambda$48(PostHogSurveysIntegration postHogSurveysIntegration) throws InterruptedException {
        Thread.sleep(NEXT_SURVEY_TRANSITION_DELAY_MS);
        postHogSurveysIntegration.showNextSurvey$posthog_android_release();
    }

    public final void cleanupSurveys$posthog_android_release() {
        getSurveysDelegate().cleanupSurveys();
    }

    private final PostHogNextSurveyQuestion getNextQuestion(Survey originalSurvey, int currentIndex, PostHogSurveyResponse response) {
        SurveyQuestion surveyQuestion = (SurveyQuestion) CollectionsKt.getOrNull(originalSurvey.getQuestions(), currentIndex);
        int iMin = Math.min(currentIndex + 1, originalSurvey.getQuestions().size() - 1);
        SurveyQuestionBranching branching = surveyQuestion != null ? surveyQuestion.getBranching() : null;
        if (branching == null) {
            return new PostHogNextSurveyQuestion(iMin, currentIndex == originalSurvey.getQuestions().size() - 1);
        }
        if (branching instanceof SurveyQuestionBranching.End) {
            return new PostHogNextSurveyQuestion(currentIndex, true);
        }
        if (branching instanceof SurveyQuestionBranching.Next) {
            return new PostHogNextSurveyQuestion(iMin, currentIndex == originalSurvey.getQuestions().size() - 1);
        }
        if (branching instanceof SurveyQuestionBranching.SpecificQuestion) {
            int iMin2 = Math.min(((SurveyQuestionBranching.SpecificQuestion) branching).getIndex(), originalSurvey.getQuestions().size() - 1);
            return new PostHogNextSurveyQuestion(iMin2, iMin2 == originalSurvey.getQuestions().size() - 1);
        }
        if (!(branching instanceof SurveyQuestionBranching.ResponseBased)) {
            throw new NoWhenBranchMatchedException();
        }
        PostHogNextSurveyQuestion responseBasedNextQuestion = getResponseBasedNextQuestion(originalSurvey, surveyQuestion, response, ((SurveyQuestionBranching.ResponseBased) branching).getResponseValues());
        if (responseBasedNextQuestion == null) {
            responseBasedNextQuestion = new PostHogNextSurveyQuestion(iMin, iMin == originalSurvey.getQuestions().size() - 1);
        }
        return responseBasedNextQuestion;
    }

    private final PostHogNextSurveyQuestion getResponseBasedNextQuestion(Survey survey, SurveyQuestion question, PostHogSurveyResponse response, Map<String, ? extends Object> responseValues) {
        if (question == null) {
            this.config.getLogger().log("[Surveys] Got response based branching, but missing the actual question.");
            return null;
        }
        if (response instanceof PostHogSurveyResponse.SingleChoice) {
            return handleSingleChoiceResponseBranching(question, (PostHogSurveyResponse.SingleChoice) response, responseValues, survey.getQuestions().size());
        }
        if (response instanceof PostHogSurveyResponse.Rating) {
            return handleRatingResponseBranching(question, (PostHogSurveyResponse.Rating) response, responseValues, survey.getQuestions().size());
        }
        this.config.getLogger().log("[Surveys] Got response based branching for an unsupported question type.");
        return null;
    }

    private final PostHogNextSurveyQuestion handleSingleChoiceResponseBranching(SurveyQuestion question, PostHogSurveyResponse.SingleChoice response, Map<String, ? extends Object> responseValues, int totalQuestions) {
        int size;
        Object obj;
        if (!(question instanceof SingleSurveyQuestion)) {
            return null;
        }
        String selectedChoice = response.getSelectedChoice();
        SingleSurveyQuestion singleSurveyQuestion = (SingleSurveyQuestion) question;
        List<String> choices = singleSurveyQuestion.getChoices();
        if (choices != null) {
            if (selectedChoice == null) {
                selectedChoice = "";
            }
            size = choices.indexOf(selectedChoice);
        } else {
            size = -1;
        }
        if (size == -1 && Intrinsics.areEqual((Object) singleSurveyQuestion.getHasOpenChoice(), (Object) true)) {
            List<String> choices2 = singleSurveyQuestion.getChoices();
            size = (choices2 != null ? choices2.size() : 0) - 1;
        }
        if (size >= 0 && (obj = responseValues.get(String.valueOf(size))) != null) {
            return processBranchingStep(obj, totalQuestions);
        }
        this.config.getLogger().log("[Surveys] Could not find response index for specific question.");
        return null;
    }

    private final PostHogNextSurveyQuestion handleRatingResponseBranching(SurveyQuestion question, PostHogSurveyResponse.Rating response, Map<String, ? extends Object> responseValues, int totalQuestions) {
        String ratingBucketForResponseValue;
        Object obj;
        if (!(question instanceof RatingSurveyQuestion)) {
            return null;
        }
        Integer scale = ((RatingSurveyQuestion) question).getScale();
        Integer rating = response.getRating();
        if (scale != null && rating != null && (ratingBucketForResponseValue = getRatingBucketForResponseValue(scale.intValue(), rating.intValue())) != null && (obj = responseValues.get(ratingBucketForResponseValue)) != null) {
            return processBranchingStep(obj, totalQuestions);
        }
        this.config.getLogger().log("[Surveys] Could not get response bucket for rating question.");
        return null;
    }

    private final PostHogNextSurveyQuestion processBranchingStep(Object nextIndex, int totalQuestions) {
        if (nextIndex instanceof Integer) {
            int iMin = Math.min(((Number) nextIndex).intValue(), totalQuestions - 1);
            return new PostHogNextSurveyQuestion(iMin, iMin >= totalQuestions);
        }
        if (!(nextIndex instanceof String)) {
            return null;
        }
        String lowerCase = ((String) nextIndex).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "end")) {
            return new PostHogNextSurveyQuestion(totalQuestions - 1, true);
        }
        return null;
    }

    private final String getRatingBucketForResponseValue(int scale, int value) {
        if (scale == 3) {
            if (value == 1) {
                return "negative";
            }
            if (value == 2) {
                return "neutral";
            }
            if (value != 3) {
                return null;
            }
            return "positive";
        }
        if (scale == 5) {
            if (1 <= value && value < 3) {
                return "negative";
            }
            if (value == 3) {
                return "neutral";
            }
            if (4 > value || value >= 6) {
                return null;
            }
            return "positive";
        }
        if (scale == 7) {
            if (1 <= value && value < 4) {
                return "negative";
            }
            if (value == 4) {
                return "neutral";
            }
            if (5 > value || value >= 8) {
                return null;
            }
            return "positive";
        }
        if (scale != 10) {
            return null;
        }
        if (value >= 0 && value < 7) {
            return "detractors";
        }
        if (7 <= value && value < 9) {
            return "passives";
        }
        if (9 > value || value >= 11) {
            return null;
        }
        return "promoters";
    }

    private final String resolveDisplayLanguage() {
        String overrideDisplayLanguage = this.config.getSurveysConfig().getOverrideDisplayLanguage();
        PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
        return SurveyLanguageDetectionKt.detectSurveyLanguage(overrideDisplayLanguage, remoteConfigHolder != null ? remoteConfigHolder.getPersonPropertiesForFlags() : null, Locale.getDefault().toLanguageTag());
    }

    public final boolean canShowNextSurvey$posthog_android_release() {
        boolean z;
        synchronized (this.activeSurveyLock) {
            z = this.activeSurvey == null;
        }
        return z;
    }

    public final void showNextSurvey$posthog_android_release() {
        Object next;
        if (canShowNextSurvey$posthog_android_release()) {
            Iterator<T> it = getActiveMatchingSurveys$posthog_android_release().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (canAutoDisplaySurvey((Survey) next)) {
                        break;
                    }
                }
            }
            Survey survey = (Survey) next;
            if (survey != null) {
                showSurvey$posthog_android_release(survey);
            }
        }
    }

    private final boolean canAutoDisplaySurvey(Survey survey) {
        return survey.getType() == SurveyType.POPOVER || survey.getType() == SurveyType.WIDGET;
    }

    private final void clearActiveSurvey() {
        synchronized (this.activeSurveyLock) {
            this.activeSurvey = null;
            this.activeSurveyCompleted = false;
            this.currentSurveyResponses.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void sendSurveyShownEvent(Survey survey, String language) {
        sendSurveyEvent$default(this, "survey shown", survey, null, language, 4, null);
    }

    private final void sendSurveySentEvent(Survey survey, Map<String, ? extends PostHogSurveyResponse> responses, String language, List<SurveyQuestionTranslation> questionTranslations) {
        sendSurveyEvent("survey sent", survey, MapsKt.plus(buildSurveyResponseProperties(survey, responses, questionTranslations), MapsKt.mapOf(TuplesKt.to("$set", MapsKt.mapOf(TuplesKt.to(getSurveyInteractionProperty(survey, "responded"), true))))), language);
    }

    private final void sendSurveyDismissedEvent(Survey survey, Map<String, ? extends PostHogSurveyResponse> responses, String language, List<SurveyQuestionTranslation> questionTranslations) {
        sendSurveyEvent("survey dismissed", survey, MapsKt.plus(buildSurveyResponseProperties(survey, responses, questionTranslations), MapsKt.mapOf(TuplesKt.to("$survey_partially_completed", Boolean.valueOf(surveyHasResponses(responses))), TuplesKt.to("$set", MapsKt.mapOf(TuplesKt.to(getSurveyInteractionProperty(survey, DialogModule.ACTION_DISMISSED), true))))), language);
    }

    private final boolean surveyHasResponses(Map<String, ? extends PostHogSurveyResponse> responses) {
        Collection<? extends PostHogSurveyResponse> collectionValues = responses.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((PostHogSurveyResponse) it.next()).toResponseValue() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void sendSurveyEvent$default(PostHogSurveysIntegration postHogSurveysIntegration, String str, Survey survey, Map map, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        postHogSurveysIntegration.sendSurveyEvent(str, survey, map, str2);
    }

    private final void sendSurveyEvent(String event, Survey survey, Map<String, ? extends Object> additionalProperties, String language) {
        PostHogInterface postHogInterface = this.postHog;
        if (postHogInterface == null) {
            return;
        }
        Map mutableMap = MapsKt.toMutableMap(getBaseSurveyEventProperties(survey));
        mutableMap.putAll(additionalProperties);
        String str = language;
        if (str != null && str.length() != 0) {
            mutableMap.put("$survey_language", language);
        }
        PostHogInterface.DefaultImpls.capture$default(postHogInterface, event, null, mutableMap, null, null, null, null, 122, null);
    }

    private final Map<String, Object> getBaseSurveyEventProperties(Survey survey) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("$survey_name", survey.getName());
        linkedHashMap.put("$survey_id", survey.getId());
        Integer currentIteration = survey.getCurrentIteration();
        if (currentIteration != null) {
            linkedHashMap.put("$survey_iteration", Integer.valueOf(currentIteration.intValue()));
        }
        Date currentIterationStartDate = survey.getCurrentIterationStartDate();
        if (currentIterationStartDate != null) {
            linkedHashMap.put("$survey_iteration_start_date", currentIterationStartDate);
        }
        return linkedHashMap;
    }

    private final String getSurveyInteractionProperty(Survey survey, String property) {
        Integer currentIteration = survey.getCurrentIteration();
        if (currentIteration != null && currentIteration.intValue() > 0) {
            return "$survey_" + property + '/' + survey.getId() + '/' + currentIteration;
        }
        return "$survey_" + property + '/' + survey.getId();
    }

    private final String getLegacyResponseKey(int index) {
        if (index == 0) {
            return "$survey_response";
        }
        return "$survey_response_" + index;
    }

    private final String getQuestionIdResponseKey(String questionId) {
        return "$survey_response_" + questionId;
    }

    private final String getSurveySeenKey(Survey survey) {
        String str = this.surveySeenKeyPrefix + survey.getId();
        Integer currentIteration = survey.getCurrentIteration();
        return (currentIteration == null || currentIteration.intValue() <= 0) ? str : str + '_' + currentIteration;
    }

    private final Map<String, Boolean> getSeenSurveyKeys() {
        LinkedHashMap linkedHashMap;
        if (this.seenSurveyKeys == null) {
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            Object value$default = cachePreferences != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "surveySeen", null, 2, null) : null;
            Map map = value$default instanceof Map ? (Map) value$default : null;
            if (map == null || (linkedHashMap = MapsKt.toMutableMap(map)) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            this.seenSurveyKeys = linkedHashMap;
        }
        Map<String, Boolean> map2 = this.seenSurveyKeys;
        return map2 == null ? MapsKt.emptyMap() : map2;
    }

    private final boolean getSurveySeen(Survey survey) {
        Map<String, Boolean> seenSurveyKeys;
        if (SurveyUtilsKt.canActivateRepeatedly(survey)) {
            return false;
        }
        String surveySeenKey = getSurveySeenKey(survey);
        synchronized (this.seenSurveysLock) {
            seenSurveyKeys = getSeenSurveyKeys();
        }
        Boolean bool = seenSurveyKeys.get(surveySeenKey);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final void setSurveySeen(Survey survey) {
        String surveySeenKey = getSurveySeenKey(survey);
        synchronized (this.seenSurveysLock) {
            Map<String, Boolean> mutableMap = MapsKt.toMutableMap(getSeenSurveyKeys());
            mutableMap.put(surveySeenKey, true);
            this.seenSurveyKeys = mutableMap;
            PostHogPreferences cachePreferences = this.config.getCachePreferences();
            if (cachePreferences != null) {
                cachePreferences.setValue("surveySeen", mutableMap);
                Unit unit = Unit.INSTANCE;
            }
        }
        setLastSeenSurveyDate(this.config.getDateProvider().currentDate());
    }

    /* JADX INFO: compiled from: PostHogSurveysIntegration.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/posthog/android/surveys/PostHogSurveysIntegration$Companion;", "", "<init>", "()V", "NEXT_SURVEY_TRANSITION_DELAY_MS", "", "COMPOSE_DELEGATE_CLASS_NAME", "", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final Date getLastSeenSurveyDate() {
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        Object value$default = cachePreferences != null ? PostHogPreferences.DefaultImpls.getValue$default(cachePreferences, "lastSeenSurveyDate", null, 2, null) : null;
        String str = value$default instanceof String ? (String) value$default : null;
        if (str == null) {
            return null;
        }
        try {
            return PostHogDateUtilsKt.parseISO8601Date(str);
        } catch (Exception unused) {
            this.config.getLogger().log("Failed to parse last seen survey date: " + str);
            return null;
        }
    }

    private final void setLastSeenSurveyDate(Date date) {
        PostHogPreferences cachePreferences = this.config.getCachePreferences();
        if (cachePreferences != null) {
            cachePreferences.setValue("lastSeenSurveyDate", PostHogDateUtilsKt.formatISO8601Date(date));
        }
    }

    private final boolean isSurveyEventActivated(Survey survey) {
        boolean zContains;
        synchronized (this.eventActivationLock) {
            zContains = this.eventActivatedSurveys.contains(survey.getId());
        }
        return zContains;
    }

    @Override // com.posthog.internal.surveys.PostHogSurveysHandler
    public void onEvent(String event, Map<String, ? extends Object> properties) {
        List list;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this.eventActivationLock) {
            List<SurveyEventMapping> list2 = this.eventsToSurveys.get(event);
            list = list2 != null ? CollectionsKt.toList(list2) : null;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (matchPropertyFilters(((SurveyEventMapping) obj).getCondition().getPropertyFilters(), properties)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((SurveyEventMapping) it.next()).getSurveyId());
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            return;
        }
        synchronized (this.eventActivationLock) {
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                this.eventActivatedSurveys.add((String) it2.next());
            }
            Unit unit = Unit.INSTANCE;
        }
        synchronized (this.lifecycleLock) {
            z = this.isStarted;
        }
        if (z) {
            showNextSurvey$posthog_android_release();
        }
    }

    private final boolean matchPropertyFilters(Map<String, SurveyPropertyFilter> propertyFilters, Map<String, ? extends Object> eventProperties) {
        Object obj;
        Function2<List<String>, String, Boolean> function2;
        if (propertyFilters == null || propertyFilters.isEmpty() || propertyFilters.isEmpty()) {
            return true;
        }
        for (Map.Entry<String, SurveyPropertyFilter> entry : propertyFilters.entrySet()) {
            String key = entry.getKey();
            SurveyPropertyFilter value = entry.getValue();
            if (!((eventProperties == null || (obj = eventProperties.get(key)) == null || (function2 = this.surveyValidationMap.get(value.getOperator())) == null) ? false : function2.invoke(value.getValues(), obj.toString()).booleanValue())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Map<String, Object> buildSurveyResponseProperties(Survey survey, Map<String, ? extends PostHogSurveyResponse> responses, List<SurveyQuestionTranslation> questionTranslations) {
        String legacyResponseKey;
        SurveyQuestionTranslation surveyQuestionTranslation;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ? extends PostHogSurveyResponse>> it = responses.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ? extends PostHogSurveyResponse> next = it.next();
            String key = next.getKey();
            Object responseValue = next.getValue().toResponseValue();
            Pair pair = responseValue != null ? TuplesKt.to(key, responseValue) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map map = MapsKt.toMap(arrayList);
        List<SurveyQuestion> questions = survey.getQuestions();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(questions, 10));
        int i = 0;
        for (Object obj : questions) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SurveyQuestion surveyQuestion = (SurveyQuestion) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String id = surveyQuestion.getId();
            if (id != null) {
                linkedHashMap.put("id", id);
            }
            String question = (questionTranslations == null || (surveyQuestionTranslation = (SurveyQuestionTranslation) CollectionsKt.getOrNull(questionTranslations, i)) == null) ? null : surveyQuestionTranslation.getQuestion();
            if (question == null) {
                question = surveyQuestion.getQuestion();
            }
            if (question != null) {
                linkedHashMap.put("question", question);
            }
            String id2 = surveyQuestion.getId();
            if (id2 == null) {
                legacyResponseKey = getLegacyResponseKey(i);
            } else {
                if (id2.length() <= 0) {
                    id2 = null;
                }
                if (id2 == null || (legacyResponseKey = getQuestionIdResponseKey(id2)) == null) {
                }
            }
            Object obj2 = map.get(legacyResponseKey);
            if (obj2 != null) {
                linkedHashMap.put("response", obj2);
            }
            arrayList2.add(linkedHashMap);
            i = i2;
        }
        return MapsKt.plus(MapsKt.mapOf(TuplesKt.to("$survey_questions", arrayList2)), map);
    }
}
