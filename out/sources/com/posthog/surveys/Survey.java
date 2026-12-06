package com.posthog.surveys;

import com.amazon.a.a.o.b;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Survey.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BÃ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0006HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010H\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u0017\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dHÆ\u0003Jê\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dHÆ\u0001¢\u0006\u0002\u0010NJ\u0013\u0010O\u001a\u00020P2\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020\u0015HÖ\u0001J\t\u0010S\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001f\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;¨\u0006T"}, d2 = {"Lcom/posthog/surveys/Survey;", "", "id", "", "name", "type", "Lcom/posthog/surveys/SurveyType;", "questions", "", "Lcom/posthog/surveys/SurveyQuestion;", "description", "featureFlagKeys", "Lcom/posthog/surveys/SurveyFeatureFlagKeyValue;", "linkedFlagKey", "targetingFlagKey", "internalTargetingFlagKey", "conditions", "Lcom/posthog/surveys/SurveyConditions;", "appearance", "Lcom/posthog/surveys/SurveyAppearance;", "currentIteration", "", "currentIterationStartDate", "Ljava/util/Date;", b.P, b.d, "schedule", "Lcom/posthog/surveys/SurveySchedule;", "translations", "", "Lcom/posthog/surveys/SurveyTranslation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/SurveyType;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/SurveyConditions;Lcom/posthog/surveys/SurveyAppearance;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Lcom/posthog/surveys/SurveySchedule;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getName", "getType", "()Lcom/posthog/surveys/SurveyType;", "getQuestions", "()Ljava/util/List;", "getDescription", "getFeatureFlagKeys", "getLinkedFlagKey", "getTargetingFlagKey", "getInternalTargetingFlagKey", "getConditions", "()Lcom/posthog/surveys/SurveyConditions;", "getAppearance", "()Lcom/posthog/surveys/SurveyAppearance;", "getCurrentIteration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurrentIterationStartDate", "()Ljava/util/Date;", "getStartDate", "getEndDate", "getSchedule", "()Lcom/posthog/surveys/SurveySchedule;", "getTranslations", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/SurveyType;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/SurveyConditions;Lcom/posthog/surveys/SurveyAppearance;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Lcom/posthog/surveys/SurveySchedule;Ljava/util/Map;)Lcom/posthog/surveys/Survey;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Survey {
    private final SurveyAppearance appearance;
    private final SurveyConditions conditions;

    @SerializedName("current_iteration")
    private final Integer currentIteration;

    @SerializedName("current_iteration_start_date")
    private final Date currentIterationStartDate;
    private final String description;

    @SerializedName("end_date")
    private final Date endDate;

    @SerializedName("feature_flag_keys")
    private final List<SurveyFeatureFlagKeyValue> featureFlagKeys;
    private final String id;

    @SerializedName("internal_targeting_flag_key")
    private final String internalTargetingFlagKey;

    @SerializedName("linked_flag_key")
    private final String linkedFlagKey;
    private final String name;
    private final List<SurveyQuestion> questions;
    private final SurveySchedule schedule;

    @SerializedName("start_date")
    private final Date startDate;

    @SerializedName("targeting_flag_key")
    private final String targetingFlagKey;
    private final Map<String, SurveyTranslation> translations;
    private final SurveyType type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Survey copy$default(Survey survey, String str, String str2, SurveyType surveyType, List list, String str3, List list2, String str4, String str5, String str6, SurveyConditions surveyConditions, SurveyAppearance surveyAppearance, Integer num, Date date, Date date2, Date date3, SurveySchedule surveySchedule, Map map, int i, Object obj) {
        Map map2;
        SurveySchedule surveySchedule2;
        String str7;
        Survey survey2;
        Date date4;
        String str8;
        SurveyType surveyType2;
        List list3;
        String str9;
        List list4;
        String str10;
        String str11;
        String str12;
        SurveyConditions surveyConditions2;
        SurveyAppearance surveyAppearance2;
        Integer num2;
        Date date5;
        Date date6;
        String str13 = (i & 1) != 0 ? survey.id : str;
        String str14 = (i & 2) != 0 ? survey.name : str2;
        SurveyType surveyType3 = (i & 4) != 0 ? survey.type : surveyType;
        List list5 = (i & 8) != 0 ? survey.questions : list;
        String str15 = (i & 16) != 0 ? survey.description : str3;
        List list6 = (i & 32) != 0 ? survey.featureFlagKeys : list2;
        String str16 = (i & 64) != 0 ? survey.linkedFlagKey : str4;
        String str17 = (i & 128) != 0 ? survey.targetingFlagKey : str5;
        String str18 = (i & 256) != 0 ? survey.internalTargetingFlagKey : str6;
        SurveyConditions surveyConditions3 = (i & 512) != 0 ? survey.conditions : surveyConditions;
        SurveyAppearance surveyAppearance3 = (i & 1024) != 0 ? survey.appearance : surveyAppearance;
        Integer num3 = (i & 2048) != 0 ? survey.currentIteration : num;
        Date date7 = (i & 4096) != 0 ? survey.currentIterationStartDate : date;
        Date date8 = (i & 8192) != 0 ? survey.startDate : date2;
        String str19 = str13;
        Date date9 = (i & 16384) != 0 ? survey.endDate : date3;
        SurveySchedule surveySchedule3 = (i & 32768) != 0 ? survey.schedule : surveySchedule;
        if ((i & 65536) != 0) {
            surveySchedule2 = surveySchedule3;
            map2 = survey.translations;
            date4 = date9;
            str8 = str14;
            surveyType2 = surveyType3;
            list3 = list5;
            str9 = str15;
            list4 = list6;
            str10 = str16;
            str11 = str17;
            str12 = str18;
            surveyConditions2 = surveyConditions3;
            surveyAppearance2 = surveyAppearance3;
            num2 = num3;
            date5 = date7;
            date6 = date8;
            str7 = str19;
            survey2 = survey;
        } else {
            map2 = map;
            surveySchedule2 = surveySchedule3;
            str7 = str19;
            survey2 = survey;
            date4 = date9;
            str8 = str14;
            surveyType2 = surveyType3;
            list3 = list5;
            str9 = str15;
            list4 = list6;
            str10 = str16;
            str11 = str17;
            str12 = str18;
            surveyConditions2 = surveyConditions3;
            surveyAppearance2 = surveyAppearance3;
            num2 = num3;
            date5 = date7;
            date6 = date8;
        }
        return survey2.copy(str7, str8, surveyType2, list3, str9, list4, str10, str11, str12, surveyConditions2, surveyAppearance2, num2, date5, date6, date4, surveySchedule2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SurveyConditions getConditions() {
        return this.conditions;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SurveyAppearance getAppearance() {
        return this.appearance;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getCurrentIteration() {
        return this.currentIteration;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Date getCurrentIterationStartDate() {
        return this.currentIterationStartDate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Date getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final SurveySchedule getSchedule() {
        return this.schedule;
    }

    public final Map<String, SurveyTranslation> component17() {
        return this.translations;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SurveyType getType() {
        return this.type;
    }

    public final List<SurveyQuestion> component4() {
        return this.questions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<SurveyFeatureFlagKeyValue> component6() {
        return this.featureFlagKeys;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLinkedFlagKey() {
        return this.linkedFlagKey;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTargetingFlagKey() {
        return this.targetingFlagKey;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getInternalTargetingFlagKey() {
        return this.internalTargetingFlagKey;
    }

    public final Survey copy(String id, String name, SurveyType type, List<? extends SurveyQuestion> questions, String description, List<SurveyFeatureFlagKeyValue> featureFlagKeys, String linkedFlagKey, String targetingFlagKey, String internalTargetingFlagKey, SurveyConditions conditions, SurveyAppearance appearance, Integer currentIteration, Date currentIterationStartDate, Date startDate, Date endDate, SurveySchedule schedule, Map<String, SurveyTranslation> translations) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(questions, "questions");
        return new Survey(id, name, type, questions, description, featureFlagKeys, linkedFlagKey, targetingFlagKey, internalTargetingFlagKey, conditions, appearance, currentIteration, currentIterationStartDate, startDate, endDate, schedule, translations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Survey)) {
            return false;
        }
        Survey survey = (Survey) other;
        return Intrinsics.areEqual(this.id, survey.id) && Intrinsics.areEqual(this.name, survey.name) && this.type == survey.type && Intrinsics.areEqual(this.questions, survey.questions) && Intrinsics.areEqual(this.description, survey.description) && Intrinsics.areEqual(this.featureFlagKeys, survey.featureFlagKeys) && Intrinsics.areEqual(this.linkedFlagKey, survey.linkedFlagKey) && Intrinsics.areEqual(this.targetingFlagKey, survey.targetingFlagKey) && Intrinsics.areEqual(this.internalTargetingFlagKey, survey.internalTargetingFlagKey) && Intrinsics.areEqual(this.conditions, survey.conditions) && Intrinsics.areEqual(this.appearance, survey.appearance) && Intrinsics.areEqual(this.currentIteration, survey.currentIteration) && Intrinsics.areEqual(this.currentIterationStartDate, survey.currentIterationStartDate) && Intrinsics.areEqual(this.startDate, survey.startDate) && Intrinsics.areEqual(this.endDate, survey.endDate) && this.schedule == survey.schedule && Intrinsics.areEqual(this.translations, survey.translations);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + this.questions.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<SurveyFeatureFlagKeyValue> list = this.featureFlagKeys;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.linkedFlagKey;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.targetingFlagKey;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.internalTargetingFlagKey;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        SurveyConditions surveyConditions = this.conditions;
        int iHashCode7 = (iHashCode6 + (surveyConditions == null ? 0 : surveyConditions.hashCode())) * 31;
        SurveyAppearance surveyAppearance = this.appearance;
        int iHashCode8 = (iHashCode7 + (surveyAppearance == null ? 0 : surveyAppearance.hashCode())) * 31;
        Integer num = this.currentIteration;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Date date = this.currentIterationStartDate;
        int iHashCode10 = (iHashCode9 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.startDate;
        int iHashCode11 = (iHashCode10 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.endDate;
        int iHashCode12 = (iHashCode11 + (date3 == null ? 0 : date3.hashCode())) * 31;
        SurveySchedule surveySchedule = this.schedule;
        int iHashCode13 = (iHashCode12 + (surveySchedule == null ? 0 : surveySchedule.hashCode())) * 31;
        Map<String, SurveyTranslation> map = this.translations;
        return iHashCode13 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Survey(id=");
        sb.append(this.id).append(", name=").append(this.name).append(", type=").append(this.type).append(", questions=").append(this.questions).append(", description=").append(this.description).append(", featureFlagKeys=").append(this.featureFlagKeys).append(", linkedFlagKey=").append(this.linkedFlagKey).append(", targetingFlagKey=").append(this.targetingFlagKey).append(", internalTargetingFlagKey=").append(this.internalTargetingFlagKey).append(", conditions=").append(this.conditions).append(", appearance=").append(this.appearance).append(", currentIteration=");
        sb.append(this.currentIteration).append(", currentIterationStartDate=").append(this.currentIterationStartDate).append(", startDate=").append(this.startDate).append(", endDate=").append(this.endDate).append(", schedule=").append(this.schedule).append(", translations=").append(this.translations).append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Survey(String id, String name, SurveyType type, List<? extends SurveyQuestion> questions, String str, List<SurveyFeatureFlagKeyValue> list, String str2, String str3, String str4, SurveyConditions surveyConditions, SurveyAppearance surveyAppearance, Integer num, Date date, Date date2, Date date3, SurveySchedule surveySchedule, Map<String, SurveyTranslation> map) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(questions, "questions");
        this.id = id;
        this.name = name;
        this.type = type;
        this.questions = questions;
        this.description = str;
        this.featureFlagKeys = list;
        this.linkedFlagKey = str2;
        this.targetingFlagKey = str3;
        this.internalTargetingFlagKey = str4;
        this.conditions = surveyConditions;
        this.appearance = surveyAppearance;
        this.currentIteration = num;
        this.currentIterationStartDate = date;
        this.startDate = date2;
        this.endDate = date3;
        this.schedule = surveySchedule;
        this.translations = map;
    }

    public /* synthetic */ Survey(String str, String str2, SurveyType surveyType, List list, String str3, List list2, String str4, String str5, String str6, SurveyConditions surveyConditions, SurveyAppearance surveyAppearance, Integer num, Date date, Date date2, Date date3, SurveySchedule surveySchedule, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, surveyType, list, str3, list2, str4, str5, str6, surveyConditions, surveyAppearance, num, date, date2, date3, surveySchedule, (i & 65536) != 0 ? null : map);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final SurveyType getType() {
        return this.type;
    }

    public final List<SurveyQuestion> getQuestions() {
        return this.questions;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<SurveyFeatureFlagKeyValue> getFeatureFlagKeys() {
        return this.featureFlagKeys;
    }

    public final String getLinkedFlagKey() {
        return this.linkedFlagKey;
    }

    public final String getTargetingFlagKey() {
        return this.targetingFlagKey;
    }

    public final String getInternalTargetingFlagKey() {
        return this.internalTargetingFlagKey;
    }

    public final SurveyConditions getConditions() {
        return this.conditions;
    }

    public final SurveyAppearance getAppearance() {
        return this.appearance;
    }

    public final Integer getCurrentIteration() {
        return this.currentIteration;
    }

    public final Date getCurrentIterationStartDate() {
        return this.currentIterationStartDate;
    }

    public final Date getStartDate() {
        return this.startDate;
    }

    public final Date getEndDate() {
        return this.endDate;
    }

    public final SurveySchedule getSchedule() {
        return this.schedule;
    }

    public final Map<String, SurveyTranslation> getTranslations() {
        return this.translations;
    }
}
