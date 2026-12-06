package com.posthog.surveys;

import com.amazon.a.a.o.b;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogDisplaySurvey.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006'"}, d2 = {"Lcom/posthog/surveys/PostHogDisplaySurvey;", "", "id", "", "name", "questions", "", "Lcom/posthog/surveys/PostHogDisplaySurveyQuestion;", "appearance", "Lcom/posthog/surveys/PostHogDisplaySurveyAppearance;", b.P, "Ljava/util/Date;", b.d, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/posthog/surveys/PostHogDisplaySurveyAppearance;Ljava/util/Date;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getName", "getQuestions", "()Ljava/util/List;", "getAppearance", "()Lcom/posthog/surveys/PostHogDisplaySurveyAppearance;", "getStartDate", "()Ljava/util/Date;", "getEndDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PostHogDisplaySurvey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PostHogDisplaySurveyAppearance appearance;
    private final Date endDate;
    private final String id;
    private final String name;
    private final List<PostHogDisplaySurveyQuestion> questions;
    private final Date startDate;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostHogDisplaySurvey copy$default(PostHogDisplaySurvey postHogDisplaySurvey, String str, String str2, List list, PostHogDisplaySurveyAppearance postHogDisplaySurveyAppearance, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postHogDisplaySurvey.id;
        }
        if ((i & 2) != 0) {
            str2 = postHogDisplaySurvey.name;
        }
        if ((i & 4) != 0) {
            list = postHogDisplaySurvey.questions;
        }
        if ((i & 8) != 0) {
            postHogDisplaySurveyAppearance = postHogDisplaySurvey.appearance;
        }
        if ((i & 16) != 0) {
            date = postHogDisplaySurvey.startDate;
        }
        if ((i & 32) != 0) {
            date2 = postHogDisplaySurvey.endDate;
        }
        Date date3 = date;
        Date date4 = date2;
        return postHogDisplaySurvey.copy(str, str2, list, postHogDisplaySurveyAppearance, date3, date4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<PostHogDisplaySurveyQuestion> component3() {
        return this.questions;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PostHogDisplaySurveyAppearance getAppearance() {
        return this.appearance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getEndDate() {
        return this.endDate;
    }

    public final PostHogDisplaySurvey copy(String id, String name, List<? extends PostHogDisplaySurveyQuestion> questions, PostHogDisplaySurveyAppearance appearance, Date startDate, Date endDate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(questions, "questions");
        return new PostHogDisplaySurvey(id, name, questions, appearance, startDate, endDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostHogDisplaySurvey)) {
            return false;
        }
        PostHogDisplaySurvey postHogDisplaySurvey = (PostHogDisplaySurvey) other;
        return Intrinsics.areEqual(this.id, postHogDisplaySurvey.id) && Intrinsics.areEqual(this.name, postHogDisplaySurvey.name) && Intrinsics.areEqual(this.questions, postHogDisplaySurvey.questions) && Intrinsics.areEqual(this.appearance, postHogDisplaySurvey.appearance) && Intrinsics.areEqual(this.startDate, postHogDisplaySurvey.startDate) && Intrinsics.areEqual(this.endDate, postHogDisplaySurvey.endDate);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.questions.hashCode()) * 31;
        PostHogDisplaySurveyAppearance postHogDisplaySurveyAppearance = this.appearance;
        int iHashCode2 = (iHashCode + (postHogDisplaySurveyAppearance == null ? 0 : postHogDisplaySurveyAppearance.hashCode())) * 31;
        Date date = this.startDate;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.endDate;
        return iHashCode3 + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        return "PostHogDisplaySurvey(id=" + this.id + ", name=" + this.name + ", questions=" + this.questions + ", appearance=" + this.appearance + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PostHogDisplaySurvey(String id, String name, List<? extends PostHogDisplaySurveyQuestion> questions, PostHogDisplaySurveyAppearance postHogDisplaySurveyAppearance, Date date, Date date2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(questions, "questions");
        this.id = id;
        this.name = name;
        this.questions = questions;
        this.appearance = postHogDisplaySurveyAppearance;
        this.startDate = date;
        this.endDate = date2;
    }

    public /* synthetic */ PostHogDisplaySurvey(String str, String str2, List list, PostHogDisplaySurveyAppearance postHogDisplaySurveyAppearance, Date date, Date date2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i & 8) != 0 ? null : postHogDisplaySurveyAppearance, (i & 16) != 0 ? null : date, (i & 32) != 0 ? null : date2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<PostHogDisplaySurveyQuestion> getQuestions() {
        return this.questions;
    }

    public final PostHogDisplaySurveyAppearance getAppearance() {
        return this.appearance;
    }

    public final Date getStartDate() {
        return this.startDate;
    }

    public final Date getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: compiled from: PostHogDisplaySurvey.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¨\u0006\r"}, d2 = {"Lcom/posthog/surveys/PostHogDisplaySurvey$Companion;", "", "<init>", "()V", "toDisplaySurvey", "Lcom/posthog/surveys/PostHogDisplaySurvey;", "survey", "Lcom/posthog/surveys/Survey;", "surveyTranslation", "Lcom/posthog/surveys/SurveyTranslation;", "questionTranslations", "", "Lcom/posthog/surveys/SurveyQuestionTranslation;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PostHogDisplaySurvey toDisplaySurvey$default(Companion companion, Survey survey, SurveyTranslation surveyTranslation, List list, int i, Object obj) {
            if ((i & 2) != 0) {
                surveyTranslation = null;
            }
            if ((i & 4) != 0) {
                list = null;
            }
            return companion.toDisplaySurvey(survey, surveyTranslation, list);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final PostHogDisplaySurvey toDisplaySurvey(Survey survey, SurveyTranslation surveyTranslation, List<SurveyQuestionTranslation> questionTranslations) {
            String name;
            Intrinsics.checkNotNullParameter(survey, "survey");
            List<SurveyQuestion> questions = survey.getQuestions();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = questions.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PostHogDisplaySurveyQuestion postHogDisplaySurveyQuestionFromSurveyQuestion$posthog = PostHogDisplaySurveyQuestion.INSTANCE.fromSurveyQuestion$posthog((SurveyQuestion) next, questionTranslations != null ? (SurveyQuestionTranslation) CollectionsKt.getOrNull(questionTranslations, i) : null);
                if (postHogDisplaySurveyQuestionFromSurveyQuestion$posthog != null) {
                    arrayList.add(postHogDisplaySurveyQuestionFromSurveyQuestion$posthog);
                }
                i = i2;
            }
            ArrayList arrayList2 = arrayList;
            String id = survey.getId();
            if (surveyTranslation == null || (name = surveyTranslation.getName()) == null) {
                name = survey.getName();
            }
            String str = name;
            SurveyAppearance appearance = survey.getAppearance();
            return new PostHogDisplaySurvey(id, str, arrayList2, appearance != null ? PostHogDisplaySurveyAppearance.INSTANCE.fromSurveyAppearance$posthog(appearance, surveyTranslation) : null, survey.getStartDate(), survey.getEndDate());
        }
    }
}
