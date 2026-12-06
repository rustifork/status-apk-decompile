package com.posthog.internal.surveys;

import com.posthog.surveys.Survey;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogSurveysHandler.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¨\u0006\f"}, d2 = {"Lcom/posthog/internal/surveys/PostHogSurveysHandler;", "", "onEvent", "", "event", "", DiagnosticsEntry.PROPERTIES_KEY, "", "onSurveysLoaded", "surveys", "", "Lcom/posthog/surveys/Survey;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogSurveysHandler {
    void onEvent(String event, Map<String, ? extends Object> properties);

    void onSurveysLoaded(List<Survey> surveys);

    /* JADX INFO: compiled from: PostHogSurveysHandler.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onEvent$default(PostHogSurveysHandler postHogSurveysHandler, String str, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onEvent");
            }
            if ((i & 2) != 0) {
                map = null;
            }
            postHogSurveysHandler.onEvent(str, map);
        }
    }
}
