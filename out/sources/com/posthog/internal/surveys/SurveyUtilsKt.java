package com.posthog.internal.surveys;

import com.posthog.surveys.Survey;
import com.posthog.surveys.SurveyConditions;
import com.posthog.surveys.SurveyEventCondition;
import com.posthog.surveys.SurveyEventConditions;
import com.posthog.surveys.SurveySchedule;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\"\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"SECONDS_PER_DAY", "", "canActivateRepeatedly", "", "survey", "Lcom/posthog/surveys/Survey;", "hasEvents", "hasWaitPeriodPassed", "lastSeenSurveyDate", "Ljava/util/Date;", "now", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SurveyUtilsKt {
    private static final double SECONDS_PER_DAY = 86400.0d;

    public static final boolean canActivateRepeatedly(Survey survey) {
        SurveyEventConditions events;
        Intrinsics.checkNotNullParameter(survey, "survey");
        SurveyConditions conditions = survey.getConditions();
        return (((conditions == null || (events = conditions.getEvents()) == null) ? false : Intrinsics.areEqual((Object) events.getRepeatedActivation(), (Object) true)) && hasEvents(survey)) || survey.getSchedule() == SurveySchedule.ALWAYS;
    }

    public static final boolean hasEvents(Survey survey) {
        SurveyEventConditions events;
        List<SurveyEventCondition> values;
        Intrinsics.checkNotNullParameter(survey, "survey");
        SurveyConditions conditions = survey.getConditions();
        return (conditions == null || (events = conditions.getEvents()) == null || (values = events.getValues()) == null || !(values.isEmpty() ^ true)) ? false : true;
    }

    public static final boolean hasWaitPeriodPassed(Survey survey, Date date, Date now) {
        Integer seenSurveyWaitPeriodInDays;
        Intrinsics.checkNotNullParameter(survey, "survey");
        Intrinsics.checkNotNullParameter(now, "now");
        SurveyConditions conditions = survey.getConditions();
        if (conditions == null || (seenSurveyWaitPeriodInDays = conditions.getSeenSurveyWaitPeriodInDays()) == null) {
            return true;
        }
        return date == null || ((int) Math.ceil((((double) Math.abs(now.getTime() - date.getTime())) / 1000.0d) / SECONDS_PER_DAY)) > seenSurveyWaitPeriodInDays.intValue();
    }
}
