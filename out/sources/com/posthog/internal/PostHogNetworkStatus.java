package com.posthog.internal;

import com.sun.jna.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogNetworkStatus.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/posthog/internal/PostHogNetworkStatus;", "", "isConnected", "", "register", "", Callback.METHOD_NAME, "Lkotlin/Function0;", "unregister", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogNetworkStatus {

    /* JADX INFO: compiled from: PostHogNetworkStatus.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void register(PostHogNetworkStatus postHogNetworkStatus, Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static void unregister(PostHogNetworkStatus postHogNetworkStatus) {
        }
    }

    boolean isConnected();

    void register(Function0<Unit> callback);

    void unregister();
}
