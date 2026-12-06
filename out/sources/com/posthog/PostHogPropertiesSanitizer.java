package com.posthog;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogPropertiesSanitizer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/posthog/PostHogPropertiesSanitizer;", "", "sanitize", "", "", DiagnosticsEntry.PROPERTIES_KEY, "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogPropertiesSanitizer {
    Map<String, Object> sanitize(Map<String, Object> properties);
}
