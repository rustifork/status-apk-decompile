package com.posthog.internal.surveys;

import com.posthog.PostHogConfig;
import com.posthog.surveys.SurveyAppearanceWidgetType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GsonSurveyAppearanceWidgetTypeAdapter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/posthog/internal/surveys/GsonSurveyAppearanceWidgetTypeAdapter;", "Lcom/posthog/internal/surveys/GsonSurveyEnumAdapter;", "Lcom/posthog/surveys/SurveyAppearanceWidgetType;", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GsonSurveyAppearanceWidgetTypeAdapter extends GsonSurveyEnumAdapter<SurveyAppearanceWidgetType> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GsonSurveyAppearanceWidgetTypeAdapter(PostHogConfig config) {
        super(config, new Function1() { // from class: com.posthog.internal.surveys.GsonSurveyAppearanceWidgetTypeAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GsonSurveyAppearanceWidgetTypeAdapter._init_$lambda$0((SurveyAppearanceWidgetType) obj);
            }
        }, new Function1() { // from class: com.posthog.internal.surveys.GsonSurveyAppearanceWidgetTypeAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GsonSurveyAppearanceWidgetTypeAdapter._init_$lambda$1((String) obj);
            }
        });
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(SurveyAppearanceWidgetType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurveyAppearanceWidgetType _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SurveyAppearanceWidgetType.INSTANCE.fromValue(it);
    }
}
