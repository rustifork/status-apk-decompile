package com.posthog.internal.replay;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogSessionReplayHandler.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0005H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, d2 = {"Lcom/posthog/internal/replay/PostHogSessionReplayHandler;", "", "start", "", "resumeCurrent", "", "stop", "isActive", "onEvent", "event", "", DiagnosticsEntry.PROPERTIES_KEY, "", "onSessionIdChanged", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogSessionReplayHandler {
    boolean isActive();

    void onEvent(String event, Map<String, ? extends Object> properties);

    void onSessionIdChanged();

    void start(boolean resumeCurrent);

    void stop();

    /* JADX INFO: compiled from: PostHogSessionReplayHandler.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onEvent$default(PostHogSessionReplayHandler postHogSessionReplayHandler, String str, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onEvent");
            }
            if ((i & 2) != 0) {
                map = null;
            }
            postHogSessionReplayHandler.onEvent(str, map);
        }
    }
}
