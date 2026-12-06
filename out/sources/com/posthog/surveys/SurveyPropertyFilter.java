package com.posthog.surveys;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyPropertyFilter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/posthog/surveys/SurveyPropertyFilter;", "", "values", "", "", "operator", "Lcom/posthog/surveys/SurveyMatchType;", "<init>", "(Ljava/util/List;Lcom/posthog/surveys/SurveyMatchType;)V", "getValues", "()Ljava/util/List;", "getOperator", "()Lcom/posthog/surveys/SurveyMatchType;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyPropertyFilter {
    private final SurveyMatchType operator;
    private final List<String> values;

    public SurveyPropertyFilter(List<String> values, SurveyMatchType operator) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.values = values;
        this.operator = operator;
    }

    public final List<String> getValues() {
        return this.values;
    }

    public final SurveyMatchType getOperator() {
        return this.operator;
    }
}
