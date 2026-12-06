package com.posthog.internal;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogContext.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H&J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/posthog/internal/PostHogContext;", "", "getStaticContext", "", "", "getDynamicContext", "getSdkInfo", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogContext {
    Map<String, Object> getDynamicContext();

    Map<String, Object> getSdkInfo();

    Map<String, Object> getStaticContext();
}
