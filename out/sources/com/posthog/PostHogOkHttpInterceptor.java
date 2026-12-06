package com.posthog;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.posthog.internal.PostHogRemoteConfig;
import com.posthog.internal.replay.RRPluginEvent;
import com.posthog.internal.replay.RRUtilsKt;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: PostHogOkHttpInterceptor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/posthog/PostHogOkHttpInterceptor;", "Lokhttp3/Interceptor;", "captureNetworkTelemetry", "", "postHog", "Lcom/posthog/PostHogInterface;", "<init>", "(ZLcom/posthog/PostHogInterface;)V", "(Z)V", "currentPostHog", "getCurrentPostHog", "()Lcom/posthog/PostHogInterface;", "isSessionReplayActive", "()Z", "isNetworkCaptureEnabled", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "addPostHogTracingHeaders", "Lokhttp3/Request;", "request", "captureNetworkEvent", "", "response", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogOkHttpInterceptor implements Interceptor {
    private boolean captureNetworkTelemetry;
    private final PostHogInterface postHog;

    public PostHogOkHttpInterceptor() {
        this(false, 1, null);
    }

    public PostHogOkHttpInterceptor(boolean z, PostHogInterface postHogInterface) {
        this.captureNetworkTelemetry = z;
        this.postHog = postHogInterface;
    }

    public /* synthetic */ PostHogOkHttpInterceptor(boolean z, PostHogInterface postHogInterface, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : postHogInterface);
    }

    public /* synthetic */ PostHogOkHttpInterceptor(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    public PostHogOkHttpInterceptor(boolean z) {
        this(z, null);
    }

    private final PostHogInterface getCurrentPostHog() {
        PostHogInterface postHogInterface = this.postHog;
        return postHogInterface == null ? PostHog.INSTANCE : postHogInterface;
    }

    private final boolean isSessionReplayActive() {
        PostHogInterface postHogInterface = this.postHog;
        return postHogInterface != null ? postHogInterface.isSessionReplayActive() : PostHog.INSTANCE.isSessionReplayActive();
    }

    private final boolean isNetworkCaptureEnabled() {
        PostHogRemoteConfig remoteConfigHolder;
        PostHogConfig config = getCurrentPostHog().getConfig();
        if (config == null || (remoteConfigHolder = config.getRemoteConfigHolder()) == null) {
            return true;
        }
        return remoteConfigHolder.getCaptureNetworkTiming();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request requestAddPostHogTracingHeaders = addPostHogTracingHeaders(chain.request());
        Response responseProceed = chain.proceed(requestAddPostHogTracingHeaders);
        captureNetworkEvent(requestAddPostHogTracingHeaders, responseProceed);
        return responseProceed;
    }

    private final Request addPostHogTracingHeaders(Request request) {
        PostHogConfig config = getCurrentPostHog().getConfig();
        if (config == null) {
            return request;
        }
        List tracingHeaders = config.getTracingHeaders();
        String strDistinctId = getCurrentPostHog().distinctId();
        UUID sessionId = getCurrentPostHog().getSessionId();
        return PostHogOkHttpInterceptorKt.addTracingHeadersToRequest(request, tracingHeaders, strDistinctId, sessionId != null ? sessionId.toString() : null);
    }

    private final void captureNetworkEvent(Request request, Response response) {
        if (this.captureNetworkTelemetry && isNetworkCaptureEnabled() && isSessionReplayActive()) {
            String url = request.url().getUrl();
            String strMethod = request.method();
            int iCode = response.code();
            long jSentRequestAtMillis = response.sentRequestAtMillis();
            long jReceivedResponseAtMillis = response.receivedResponseAtMillis();
            ResponseBody responseBodyBody = response.body();
            long contentLength = responseBodyBody != null ? responseBodyBody.getContentLength() : 0L;
            RequestBody requestBodyBody = request.body();
            long jContentLength = contentLength + (requestBodyBody != null ? requestBodyBody.contentLength() : 0L);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            boolean z = response.cacheResponse() != null;
            if (jContentLength >= 0) {
                linkedHashMap.put("transferSize", Long.valueOf(z ? 0L : jContentLength));
            }
            linkedHashMap.putAll(MapsKt.mapOf(TuplesKt.to("name", url), TuplesKt.to(FirebaseAnalytics.Param.METHOD, strMethod), TuplesKt.to("responseStatus", Integer.valueOf(iCode)), TuplesKt.to("timestamp", Long.valueOf(jSentRequestAtMillis)), TuplesKt.to(TypedValues.TransitionType.S_DURATION, Long.valueOf(jReceivedResponseAtMillis - jSentRequestAtMillis)), TuplesKt.to("initiatorType", "fetch"), TuplesKt.to("entryType", "resource")));
            RRUtilsKt.capture(CollectionsKt.listOf(new RRPluginEvent("rrweb/network@1", MapsKt.mapOf(TuplesKt.to("requests", CollectionsKt.listOf(linkedHashMap))), jReceivedResponseAtMillis)), this.postHog);
        }
    }
}
