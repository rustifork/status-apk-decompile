package com.posthog.surveys;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogDisplaySurveyQuestion.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0016\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/posthog/surveys/PostHogDisplaySurveyQuestion;", "", "id", "", "question", "questionDescription", "questionDescriptionContentType", "Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;", "isOptional", "", "buttonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getQuestion", "getQuestionDescription", "getQuestionDescriptionContentType", "()Lcom/posthog/surveys/PostHogDisplaySurveyTextContentType;", "()Z", "getButtonText", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class PostHogDisplaySurveyQuestion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String buttonText;
    private final String id;
    private final boolean isOptional;
    private final String question;
    private final String questionDescription;
    private final PostHogDisplaySurveyTextContentType questionDescriptionContentType;

    public PostHogDisplaySurveyQuestion(String id, String question, String str, PostHogDisplaySurveyTextContentType questionDescriptionContentType, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(questionDescriptionContentType, "questionDescriptionContentType");
        this.id = id;
        this.question = question;
        this.questionDescription = str;
        this.questionDescriptionContentType = questionDescriptionContentType;
        this.isOptional = z;
        this.buttonText = str2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getQuestionDescription() {
        return this.questionDescription;
    }

    public final PostHogDisplaySurveyTextContentType getQuestionDescriptionContentType() {
        return this.questionDescriptionContentType;
    }

    /* JADX INFO: renamed from: isOptional, reason: from getter */
    public final boolean getIsOptional() {
        return this.isOptional;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: compiled from: PostHogDisplaySurveyQuestion.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/posthog/surveys/PostHogDisplaySurveyQuestion$Companion;", "", "<init>", "()V", "fromSurveyQuestion", "Lcom/posthog/surveys/PostHogDisplaySurveyQuestion;", "question", "Lcom/posthog/surveys/SurveyQuestion;", "translation", "Lcom/posthog/surveys/SurveyQuestionTranslation;", "fromSurveyQuestion$posthog", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: PostHogDisplaySurveyQuestion.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;

            static {
                int[] iArr = new int[SurveyTextContentType.values().length];
                try {
                    iArr[SurveyTextContentType.HTML.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SurveyTextContentType.TEXT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[SurveyRatingDisplayType.values().length];
                try {
                    iArr2[SurveyRatingDisplayType.EMOJI.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[SurveyRatingDisplayType.NUMBER.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[SurveyQuestionType.values().length];
                try {
                    iArr3[SurveyQuestionType.OPEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr3[SurveyQuestionType.LINK.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr3[SurveyQuestionType.RATING.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr3[SurveyQuestionType.SINGLE_CHOICE.ordinal()] = 4;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr3[SurveyQuestionType.MULTIPLE_CHOICE.ordinal()] = 5;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$2 = iArr3;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ PostHogDisplaySurveyQuestion fromSurveyQuestion$posthog$default(Companion companion, SurveyQuestion surveyQuestion, SurveyQuestionTranslation surveyQuestionTranslation, int i, Object obj) {
            if ((i & 2) != 0) {
                surveyQuestionTranslation = null;
            }
            return companion.fromSurveyQuestion$posthog(surveyQuestion, surveyQuestionTranslation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0144  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x0163  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x01ab  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x01b1  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v10, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final PostHogDisplaySurveyQuestion fromSurveyQuestion$posthog(SurveyQuestion question, SurveyQuestionTranslation translation) {
            String question2;
            String description;
            String buttonText;
            PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType;
            String link2;
            PostHogDisplayRatingQuestion postHogDisplayRatingQuestion;
            String upperBoundLabel;
            String lowerBoundLabel;
            PostHogDisplaySurveyRatingType postHogDisplaySurveyRatingType;
            Integer scale;
            Pair pair;
            String lowerBoundLabel2;
            String str;
            String upperBoundLabel2;
            Object choices;
            ?? r10;
            Boolean shuffleOptions;
            Boolean hasOpenChoice;
            ?? r102;
            Boolean shuffleOptions2;
            Boolean hasOpenChoice2;
            Intrinsics.checkNotNullParameter(question, "question");
            String id = question.getId();
            String str2 = id == null ? "" : id;
            if ((translation == null || (question2 = translation.getQuestion()) == null) && (question2 = question.getQuestion()) == null) {
                return null;
            }
            String str3 = question2;
            if (translation == null || (description = translation.getDescription()) == null) {
                description = question.getDescription();
            }
            String str4 = description;
            if (translation == null || (buttonText = translation.getButtonText()) == null) {
                buttonText = question.getButtonText();
            }
            String str5 = buttonText;
            Boolean optional = question.getOptional();
            boolean zBooleanValue = optional != null ? optional.booleanValue() : false;
            SurveyTextContentType descriptionContentType = question.getDescriptionContentType();
            if (descriptionContentType != null) {
                int i = WhenMappings.$EnumSwitchMapping$0[descriptionContentType.ordinal()];
                if (i == 1) {
                    postHogDisplaySurveyTextContentType = PostHogDisplaySurveyTextContentType.HTML;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    postHogDisplaySurveyTextContentType = PostHogDisplaySurveyTextContentType.TEXT;
                }
                if (postHogDisplaySurveyTextContentType == null) {
                }
            } else {
                postHogDisplaySurveyTextContentType = PostHogDisplaySurveyTextContentType.TEXT;
            }
            SurveyQuestionType type = question.getType();
            int i2 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$2[type.ordinal()];
            if (i2 == 1) {
                return new PostHogDisplayOpenQuestion(str2, str3, str4, postHogDisplaySurveyTextContentType, zBooleanValue, str5);
            }
            if (i2 == 2) {
                PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType2 = postHogDisplaySurveyTextContentType;
                LinkSurveyQuestion linkSurveyQuestion = question instanceof LinkSurveyQuestion ? (LinkSurveyQuestion) question : null;
                return new PostHogDisplayLinkQuestion(str2, str3, str4, postHogDisplaySurveyTextContentType2, zBooleanValue, str5, (translation == null || (link2 = translation.getLink()) == null) ? linkSurveyQuestion != null ? linkSurveyQuestion.getLink() : null : link2);
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    boolean zBooleanValue2 = false;
                    PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType3 = postHogDisplaySurveyTextContentType;
                    SingleSurveyQuestion singleSurveyQuestion = question instanceof SingleSurveyQuestion ? (SingleSurveyQuestion) question : null;
                    if (translation == null || (listEmptyList = translation.getChoices()) == null) {
                        choices = singleSurveyQuestion != null ? singleSurveyQuestion.getChoices() : null;
                        if (choices == null) {
                            List<String> listEmptyList = CollectionsKt.emptyList();
                            r10 = listEmptyList;
                        } else {
                            r10 = choices;
                        }
                    } else {
                        r10 = listEmptyList;
                    }
                    boolean zBooleanValue3 = (singleSurveyQuestion == null || (hasOpenChoice = singleSurveyQuestion.getHasOpenChoice()) == null) ? false : hasOpenChoice.booleanValue();
                    if (singleSurveyQuestion != null && (shuffleOptions = singleSurveyQuestion.getShuffleOptions()) != null) {
                        zBooleanValue2 = shuffleOptions.booleanValue();
                    }
                    return new PostHogDisplayChoiceQuestion(str2, str3, str4, postHogDisplaySurveyTextContentType3, zBooleanValue, str5, r10, zBooleanValue3, zBooleanValue2, false);
                }
                if (i2 != 5) {
                    return null;
                }
                MultipleSurveyQuestion multipleSurveyQuestion = question instanceof MultipleSurveyQuestion ? (MultipleSurveyQuestion) question : null;
                if (translation == null || (listEmptyList = translation.getChoices()) == null) {
                    choices = multipleSurveyQuestion != null ? multipleSurveyQuestion.getChoices() : null;
                    if (choices == null) {
                        List<String> listEmptyList2 = CollectionsKt.emptyList();
                        r102 = listEmptyList2;
                    } else {
                        r102 = choices;
                    }
                } else {
                    r102 = listEmptyList2;
                }
                boolean zBooleanValue4 = false;
                PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType4 = postHogDisplaySurveyTextContentType;
                boolean zBooleanValue5 = (multipleSurveyQuestion == null || (hasOpenChoice2 = multipleSurveyQuestion.getHasOpenChoice()) == null) ? false : hasOpenChoice2.booleanValue();
                if (multipleSurveyQuestion != null && (shuffleOptions2 = multipleSurveyQuestion.getShuffleOptions()) != null) {
                    zBooleanValue4 = shuffleOptions2.booleanValue();
                }
                return new PostHogDisplayChoiceQuestion(str2, str3, str4, postHogDisplaySurveyTextContentType4, zBooleanValue, str5, r102, zBooleanValue5, zBooleanValue4, true);
            }
            PostHogDisplaySurveyTextContentType postHogDisplaySurveyTextContentType5 = postHogDisplaySurveyTextContentType;
            if (question instanceof RatingSurveyQuestion) {
                RatingSurveyQuestion ratingSurveyQuestion = (RatingSurveyQuestion) question;
                SurveyRatingDisplayType display = ratingSurveyQuestion.getDisplay();
                if (display != null) {
                    int i3 = WhenMappings.$EnumSwitchMapping$1[display.ordinal()];
                    if (i3 == 1) {
                        postHogDisplaySurveyRatingType = PostHogDisplaySurveyRatingType.EMOJI;
                    } else {
                        if (i3 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        postHogDisplaySurveyRatingType = PostHogDisplaySurveyRatingType.NUMBER;
                    }
                    if (postHogDisplaySurveyRatingType == null) {
                    }
                    PostHogDisplaySurveyRatingType postHogDisplaySurveyRatingType2 = postHogDisplaySurveyRatingType;
                    scale = ratingSurveyQuestion.getScale();
                    if (scale != null) {
                        pair = TuplesKt.to(0, 10);
                        int iIntValue = ((Number) pair.component1()).intValue();
                        int iIntValue2 = ((Number) pair.component2()).intValue();
                        if (translation != null) {
                            if (translation == null) {
                                String upperBoundLabel3 = ratingSurveyQuestion.getUpperBoundLabel();
                                if (upperBoundLabel3 != null) {
                                }
                                postHogDisplayRatingQuestion = new PostHogDisplayRatingQuestion(str2, str3, str4, postHogDisplaySurveyTextContentType5, zBooleanValue, str5, postHogDisplaySurveyRatingType2, iIntValue, iIntValue2, str, str);
                            }
                        } else {
                            if (translation == null) {
                            }
                        }
                    }
                } else {
                    postHogDisplaySurveyRatingType = PostHogDisplaySurveyRatingType.NUMBER;
                    PostHogDisplaySurveyRatingType postHogDisplaySurveyRatingType22 = postHogDisplaySurveyRatingType;
                    scale = ratingSurveyQuestion.getScale();
                    if (scale != null && scale.intValue() == 10) {
                        pair = TuplesKt.to(0, 10);
                    } else {
                        Integer scale2 = ratingSurveyQuestion.getScale();
                        pair = TuplesKt.to(1, Integer.valueOf(scale2 != null ? scale2.intValue() : 5));
                    }
                    int iIntValue3 = ((Number) pair.component1()).intValue();
                    int iIntValue22 = ((Number) pair.component2()).intValue();
                    String str6 = ((translation != null || (lowerBoundLabel2 = translation.getLowerBoundLabel()) == null) && (lowerBoundLabel2 = ratingSurveyQuestion.getLowerBoundLabel()) == null) ? "" : lowerBoundLabel2;
                    if (translation == null || (upperBoundLabel2 = translation.getUpperBoundLabel()) == null) {
                        String upperBoundLabel32 = ratingSurveyQuestion.getUpperBoundLabel();
                        str = upperBoundLabel32 != null ? "" : upperBoundLabel32;
                    } else {
                        str = upperBoundLabel2;
                    }
                    postHogDisplayRatingQuestion = new PostHogDisplayRatingQuestion(str2, str3, str4, postHogDisplaySurveyTextContentType5, zBooleanValue, str5, postHogDisplaySurveyRatingType22, iIntValue3, iIntValue22, str6, str);
                }
            } else {
                postHogDisplayRatingQuestion = new PostHogDisplayRatingQuestion(str2, str3, str4, postHogDisplaySurveyTextContentType5, zBooleanValue, str5, PostHogDisplaySurveyRatingType.NUMBER, 1, 5, (translation == null || (lowerBoundLabel = translation.getLowerBoundLabel()) == null) ? "" : lowerBoundLabel, (translation == null || (upperBoundLabel = translation.getUpperBoundLabel()) == null) ? "" : upperBoundLabel);
            }
            return postHogDisplayRatingQuestion;
        }
    }
}
