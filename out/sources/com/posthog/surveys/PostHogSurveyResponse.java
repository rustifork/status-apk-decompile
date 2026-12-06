package com.posthog.surveys;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.common.net.HttpHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogSurveyResponse.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/posthog/surveys/PostHogSurveyResponse;", "", "<init>", "()V", "toResponseValue", "Text", "SingleChoice", "MultipleChoice", "Rating", HttpHeaders.LINK, "Lcom/posthog/surveys/PostHogSurveyResponse$Link;", "Lcom/posthog/surveys/PostHogSurveyResponse$MultipleChoice;", "Lcom/posthog/surveys/PostHogSurveyResponse$Rating;", "Lcom/posthog/surveys/PostHogSurveyResponse$SingleChoice;", "Lcom/posthog/surveys/PostHogSurveyResponse$Text;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PostHogSurveyResponse {
    public /* synthetic */ PostHogSurveyResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PostHogSurveyResponse() {
    }

    /* JADX INFO: compiled from: PostHogSurveyResponse.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/posthog/surveys/PostHogSurveyResponse$Text;", "Lcom/posthog/surveys/PostHogSurveyResponse;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Text extends PostHogSurveyResponse {
        private final String text;

        public static /* synthetic */ Text copy$default(Text text, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = text.text;
            }
            return text.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Text copy(String text) {
            return new Text(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && Intrinsics.areEqual(this.text, ((Text) other).text);
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Text(text=" + this.text + ')';
        }

        public Text(String str) {
            super(null);
            this.text = str;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: PostHogSurveyResponse.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/posthog/surveys/PostHogSurveyResponse$SingleChoice;", "Lcom/posthog/surveys/PostHogSurveyResponse;", "selectedChoice", "", "<init>", "(Ljava/lang/String;)V", "getSelectedChoice", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SingleChoice extends PostHogSurveyResponse {
        private final String selectedChoice;

        public static /* synthetic */ SingleChoice copy$default(SingleChoice singleChoice, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = singleChoice.selectedChoice;
            }
            return singleChoice.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSelectedChoice() {
            return this.selectedChoice;
        }

        public final SingleChoice copy(String selectedChoice) {
            return new SingleChoice(selectedChoice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SingleChoice) && Intrinsics.areEqual(this.selectedChoice, ((SingleChoice) other).selectedChoice);
        }

        public int hashCode() {
            String str = this.selectedChoice;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "SingleChoice(selectedChoice=" + this.selectedChoice + ')';
        }

        public SingleChoice(String str) {
            super(null);
            this.selectedChoice = str;
        }

        public final String getSelectedChoice() {
            return this.selectedChoice;
        }
    }

    /* JADX INFO: compiled from: PostHogSurveyResponse.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/posthog/surveys/PostHogSurveyResponse$MultipleChoice;", "Lcom/posthog/surveys/PostHogSurveyResponse;", "selectedChoices", "", "", "<init>", "(Ljava/util/List;)V", "getSelectedChoices", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MultipleChoice extends PostHogSurveyResponse {
        private final List<String> selectedChoices;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MultipleChoice copy$default(MultipleChoice multipleChoice, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = multipleChoice.selectedChoices;
            }
            return multipleChoice.copy(list);
        }

        public final List<String> component1() {
            return this.selectedChoices;
        }

        public final MultipleChoice copy(List<String> selectedChoices) {
            return new MultipleChoice(selectedChoices);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultipleChoice) && Intrinsics.areEqual(this.selectedChoices, ((MultipleChoice) other).selectedChoices);
        }

        public int hashCode() {
            List<String> list = this.selectedChoices;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            return "MultipleChoice(selectedChoices=" + this.selectedChoices + ')';
        }

        public MultipleChoice(List<String> list) {
            super(null);
            this.selectedChoices = list;
        }

        public final List<String> getSelectedChoices() {
            return this.selectedChoices;
        }
    }

    /* JADX INFO: compiled from: PostHogSurveyResponse.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/posthog/surveys/PostHogSurveyResponse$Rating;", "Lcom/posthog/surveys/PostHogSurveyResponse;", "rating", "", "<init>", "(Ljava/lang/Integer;)V", "getRating", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/posthog/surveys/PostHogSurveyResponse$Rating;", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Rating extends PostHogSurveyResponse {
        private final Integer rating;

        public static /* synthetic */ Rating copy$default(Rating rating, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = rating.rating;
            }
            return rating.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getRating() {
            return this.rating;
        }

        public final Rating copy(Integer rating) {
            return new Rating(rating);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Rating) && Intrinsics.areEqual(this.rating, ((Rating) other).rating);
        }

        public int hashCode() {
            Integer num = this.rating;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "Rating(rating=" + this.rating + ')';
        }

        public Rating(Integer num) {
            super(null);
            this.rating = num;
        }

        public final Integer getRating() {
            return this.rating;
        }
    }

    /* JADX INFO: compiled from: PostHogSurveyResponse.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/posthog/surveys/PostHogSurveyResponse$Link;", "Lcom/posthog/surveys/PostHogSurveyResponse;", "clicked", "", "<init>", "(Z)V", "getClicked", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Link extends PostHogSurveyResponse {
        private final boolean clicked;

        public static /* synthetic */ Link copy$default(Link link2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = link2.clicked;
            }
            return link2.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getClicked() {
            return this.clicked;
        }

        public final Link copy(boolean clicked) {
            return new Link(clicked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Link) && this.clicked == ((Link) other).clicked;
        }

        public int hashCode() {
            return Boolean.hashCode(this.clicked);
        }

        public String toString() {
            return "Link(clicked=" + this.clicked + ')';
        }

        public Link(boolean z) {
            super(null);
            this.clicked = z;
        }

        public final boolean getClicked() {
            return this.clicked;
        }
    }

    public final Object toResponseValue() {
        if (this instanceof Text) {
            return ((Text) this).getText();
        }
        if (this instanceof SingleChoice) {
            return ((SingleChoice) this).getSelectedChoice();
        }
        if (this instanceof MultipleChoice) {
            return ((MultipleChoice) this).getSelectedChoices();
        }
        if (this instanceof Rating) {
            Integer rating = ((Rating) this).getRating();
            if (rating != null) {
                return rating.toString();
            }
            return null;
        }
        if (!(this instanceof Link)) {
            throw new NoWhenBranchMatchedException();
        }
        if (((Link) this).getClicked()) {
            return "link clicked";
        }
        return null;
    }
}
