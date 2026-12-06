package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyQuestion.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ8\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/posthog/surveys/MultipleSurveyQuestion;", "Lcom/posthog/surveys/SurveyQuestion;", "choices", "", "", "hasOpenChoice", "", "shuffleOptions", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getChoices", "()Ljava/util/List;", "getHasOpenChoice", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShuffleOptions", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/posthog/surveys/MultipleSurveyQuestion;", "equals", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MultipleSurveyQuestion extends SurveyQuestion {
    private final List<String> choices;
    private final Boolean hasOpenChoice;
    private final Boolean shuffleOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultipleSurveyQuestion copy$default(MultipleSurveyQuestion multipleSurveyQuestion, List list, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = multipleSurveyQuestion.choices;
        }
        if ((i & 2) != 0) {
            bool = multipleSurveyQuestion.hasOpenChoice;
        }
        if ((i & 4) != 0) {
            bool2 = multipleSurveyQuestion.shuffleOptions;
        }
        return multipleSurveyQuestion.copy(list, bool, bool2);
    }

    public final List<String> component1() {
        return this.choices;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasOpenChoice() {
        return this.hasOpenChoice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getShuffleOptions() {
        return this.shuffleOptions;
    }

    public final MultipleSurveyQuestion copy(List<String> choices, Boolean hasOpenChoice, Boolean shuffleOptions) {
        return new MultipleSurveyQuestion(choices, hasOpenChoice, shuffleOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultipleSurveyQuestion)) {
            return false;
        }
        MultipleSurveyQuestion multipleSurveyQuestion = (MultipleSurveyQuestion) other;
        return Intrinsics.areEqual(this.choices, multipleSurveyQuestion.choices) && Intrinsics.areEqual(this.hasOpenChoice, multipleSurveyQuestion.hasOpenChoice) && Intrinsics.areEqual(this.shuffleOptions, multipleSurveyQuestion.shuffleOptions);
    }

    public int hashCode() {
        List<String> list = this.choices;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.hasOpenChoice;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.shuffleOptions;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "MultipleSurveyQuestion(choices=" + this.choices + ", hasOpenChoice=" + this.hasOpenChoice + ", shuffleOptions=" + this.shuffleOptions + ')';
    }

    public final List<String> getChoices() {
        return this.choices;
    }

    public final Boolean getHasOpenChoice() {
        return this.hasOpenChoice;
    }

    public final Boolean getShuffleOptions() {
        return this.shuffleOptions;
    }

    public MultipleSurveyQuestion(List<String> list, Boolean bool, Boolean bool2) {
        this.choices = list;
        this.hasOpenChoice = bool;
        this.shuffleOptions = bool2;
    }
}
