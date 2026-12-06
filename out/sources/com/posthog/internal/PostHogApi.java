package com.posthog.internal;

import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.common.net.HttpHeaders;
import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.posthog.PostHogConfig;
import com.posthog.PostHogEvent;
import com.posthog.internal.LocalEvaluationApiResponse;
import com.posthog.internal.logs.PostHogLogsOTLP;
import com.posthog.logs.PostHogLogRecord;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;

/* JADX INFO: compiled from: PostHogApi.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0014\u0010\u0017\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J/\u0010\u0018\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u001cH\u0000¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0017\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0002¢\u0006\u0002\u0010%J3\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u000f2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110*¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00130)H\u0002J\u009c\u0001\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\u000f2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001c2\u0018\b\u0002\u00104\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001c2$\b\u0002\u00105\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c\u0018\u00010\u001c2\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00152\b\b\u0002\u00107\u001a\u000208J\b\u00109\u001a\u0004\u0018\u00010:J\u001a\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u000f2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010?\u001a\u00020$2\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u000fH\u0002J\u0010\u0010B\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006D"}, d2 = {"Lcom/posthog/internal/PostHogApi;", "", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "mediaType", "Lokhttp3/MediaType;", "getMediaType", "()Lokhttp3/MediaType;", "mediaType$delegate", "Lkotlin/Lazy;", "client", "Lokhttp3/OkHttpClient;", "theHost", "", "getTheHost", "()Ljava/lang/String;", "batch", "", "events", "", "Lcom/posthog/PostHogEvent;", "snapshot", "sendLogs", "records", "Lcom/posthog/logs/PostHogLogRecord;", "resourceAttributes", "", "sendLogs$posthog", "executeNoBody", "request", "Lokhttp3/Request;", "parseRetryAfter", "", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;)Ljava/lang/Integer;", "makeRequest", "url", "serializer", "Lkotlin/Function1;", "Ljava/io/OutputStream;", "Lkotlin/ParameterName;", "name", "outputStream", "flags", "Lcom/posthog/internal/PostHogFlagsResponse;", "distinctId", "anonymousId", "deviceId", "groups", "personProperties", "groupProperties", "flagKeys", "disableGeoip", "", "remoteConfig", "Lcom/posthog/internal/PostHogRemoteConfigResponse;", "localEvaluation", "Lcom/posthog/internal/LocalEvaluationApiResponse;", "personalApiKey", DownloadModel.ETAG, "logResponse", "logRequest", "body", "logRequestHeaders", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogApi {
    private static final String APP_JSON_UTF_8 = "application/json; charset=utf-8";
    private static final Companion Companion = new Companion(null);
    private final OkHttpClient client;
    private final PostHogConfig config;

    /* JADX INFO: renamed from: mediaType$delegate, reason: from kotlin metadata */
    private final Lazy mediaType;

    public PostHogApi(PostHogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.mediaType = LazyKt.lazy(new Function0() { // from class: com.posthog.internal.PostHogApi$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostHogApi.mediaType_delegate$lambda$0();
            }
        });
        OkHttpClient httpClient = config.getHttpClient();
        this.client = httpClient == null ? new OkHttpClient.Builder().proxy(config.getProxy()).addInterceptor(new GzipRequestInterceptor(config)).build() : httpClient;
    }

    /* JADX INFO: compiled from: PostHogApi.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/posthog/internal/PostHogApi$Companion;", "", "<init>", "()V", "APP_JSON_UTF_8", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaType getMediaType() {
        return (MediaType) this.mediaType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaType mediaType_delegate$lambda$0() {
        try {
            return MediaType.INSTANCE.get(APP_JSON_UTF_8);
        } catch (Throwable unused) {
            return null;
        }
    }

    private final String getTheHost() {
        if (!StringsKt.endsWith$default(this.config.getHost(), DomExceptionUtils.SEPARATOR, false, 2, (Object) null)) {
            return this.config.getHost();
        }
        String strSubstring = this.config.getHost().substring(0, this.config.getHost().length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void batch(List<PostHogEvent> events) throws PostHogApiError, IOException {
        Intrinsics.checkNotNullParameter(events, "events");
        final PostHogBatchEvent postHogBatchEvent = new PostHogBatchEvent(this.config.getApiKey(), events, null, 4, null);
        final String str = getTheHost() + "/batch";
        executeNoBody(makeRequest(str, new Function1() { // from class: com.posthog.internal.PostHogApi$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogApi.batch$lambda$1(postHogBatchEvent, this, str, (OutputStream) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit batch$lambda$1(PostHogBatchEvent postHogBatchEvent, PostHogApi postHogApi, String str, OutputStream it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        postHogBatchEvent.setSentAt(postHogApi.config.getDateProvider().currentDate());
        postHogApi.logRequest(postHogBatchEvent, str);
        PostHogSerializer serializer = postHogApi.config.getSerializer();
        Writer outputStreamWriter = new OutputStreamWriter(it, Charsets.UTF_8);
        BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
        serializer.getGson().toJson(postHogBatchEvent, new TypeToken<PostHogBatchEvent>() { // from class: com.posthog.internal.PostHogApi$batch$lambda$1$$inlined$serialize$1
        }.getType(), bufferedWriter);
        bufferedWriter.flush();
        return Unit.INSTANCE;
    }

    public final void snapshot(final List<PostHogEvent> events) throws PostHogApiError, IOException {
        Intrinsics.checkNotNullParameter(events, "events");
        Iterator<T> it = events.iterator();
        while (it.hasNext()) {
            ((PostHogEvent) it.next()).setApiKey(this.config.getApiKey());
        }
        String str = getTheHost() + this.config.getSnapshotEndpoint();
        logRequest(events, str);
        executeNoBody(makeRequest(str, new Function1() { // from class: com.posthog.internal.PostHogApi$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogApi.snapshot$lambda$3(this.f$0, events, (OutputStream) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit snapshot$lambda$3(PostHogApi postHogApi, List list, OutputStream it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        PostHogSerializer serializer = postHogApi.config.getSerializer();
        Writer outputStreamWriter = new OutputStreamWriter(it, Charsets.UTF_8);
        BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
        serializer.getGson().toJson(list, new TypeToken<List<? extends PostHogEvent>>() { // from class: com.posthog.internal.PostHogApi$snapshot$lambda$3$$inlined$serialize$1
        }.getType(), bufferedWriter);
        bufferedWriter.flush();
        return Unit.INSTANCE;
    }

    public final void sendLogs$posthog(List<PostHogLogRecord> records, Map<String, ? extends Object> resourceAttributes) throws PostHogApiError, IOException {
        Intrinsics.checkNotNullParameter(records, "records");
        Intrinsics.checkNotNullParameter(resourceAttributes, "resourceAttributes");
        final Map<String, Object> mapBuildPayload = PostHogLogsOTLP.INSTANCE.buildPayload(records, resourceAttributes, this.config.getSdkName(), this.config.getSdkVersion());
        final String str = getTheHost() + "/i/v1/logs?token=" + this.config.getApiKey();
        executeNoBody(makeRequest(str, new Function1() { // from class: com.posthog.internal.PostHogApi$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogApi.sendLogs$lambda$4(this.f$0, mapBuildPayload, str, (OutputStream) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendLogs$lambda$4(PostHogApi postHogApi, Map map, String str, OutputStream it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        postHogApi.logRequest(map, str);
        PostHogSerializer serializer = postHogApi.config.getSerializer();
        Writer outputStreamWriter = new OutputStreamWriter(it, Charsets.UTF_8);
        BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
        serializer.getGson().toJson(map, new TypeToken<Map<String, ? extends Object>>() { // from class: com.posthog.internal.PostHogApi$sendLogs$lambda$4$$inlined$serialize$1
        }.getType(), bufferedWriter);
        bufferedWriter.flush();
        return Unit.INSTANCE;
    }

    private final void executeNoBody(Request request) throws PostHogApiError, IOException {
        logRequestHeaders(request);
        Response responseExecute = this.client.newCall(request).execute();
        try {
            Response responseLogResponse = logResponse(responseExecute);
            if (!responseLogResponse.isSuccessful()) {
                throw new PostHogApiError(responseLogResponse.code(), responseLogResponse.message(), responseLogResponse.body(), parseRetryAfter(responseLogResponse));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(responseExecute, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    private final Integer parseRetryAfter(Response response) {
        try {
            String strHeader$default = Response.header$default(response, "Retry-After", null, 2, null);
            if (strHeader$default != null) {
                return StringsKt.toIntOrNull(strHeader$default);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private final Request makeRequest(String url, final Function1<? super OutputStream, Unit> serializer) {
        return new Request.Builder().url(url).header("User-Agent", this.config.getUserAgent$posthog()).post(new RequestBody() { // from class: com.posthog.internal.PostHogApi$makeRequest$requestBody$1
            @Override // okhttp3.RequestBody
            /* JADX INFO: renamed from: contentType */
            public MediaType getContentType() {
                return this.this$0.getMediaType();
            }

            @Override // okhttp3.RequestBody
            public void writeTo(BufferedSink sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                OutputStream outputStream = sink.outputStream();
                try {
                    serializer.invoke(outputStream);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                } finally {
                }
            }
        }).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostHogFlagsResponse flags$default(PostHogApi postHogApi, String str, String str2, String str3, Map map, Map map2, Map map3, List list, boolean z, int i, Object obj) throws PostHogApiError, IOException {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            map3 = null;
        }
        if ((i & 64) != 0) {
            list = null;
        }
        if ((i & 128) != 0) {
            z = false;
        }
        return postHogApi.flags(str, str2, str3, map, map2, map3, list, z);
    }

    public final PostHogFlagsResponse flags(String distinctId, String anonymousId, String deviceId, Map<String, String> groups, Map<String, ? extends Object> personProperties, Map<String, ? extends Map<String, ? extends Object>> groupProperties, List<String> flagKeys, boolean disableGeoip) throws PostHogApiError, IOException {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        final PostHogFlagsRequest postHogFlagsRequest = new PostHogFlagsRequest(this.config.getApiKey(), distinctId, anonymousId, deviceId, groups, personProperties, groupProperties, this.config.getEvaluationContexts(), flagKeys, disableGeoip);
        String str = getTheHost() + "/flags/?v=2";
        logRequest(postHogFlagsRequest, str);
        Request requestMakeRequest = makeRequest(str, new Function1() { // from class: com.posthog.internal.PostHogApi$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PostHogApi.flags$lambda$6(this.f$0, postHogFlagsRequest, (OutputStream) obj);
            }
        });
        logRequestHeaders(requestMakeRequest);
        Response responseExecute = this.client.newCall(requestMakeRequest).execute();
        try {
            Response responseLogResponse = logResponse(responseExecute);
            if (!responseLogResponse.isSuccessful()) {
                throw new PostHogApiError(responseLogResponse.code(), responseLogResponse.message(), responseLogResponse.body(), null, 8, null);
            }
            ResponseBody responseBodyBody = responseLogResponse.body();
            if (responseBodyBody != null) {
                PostHogSerializer serializer = this.config.getSerializer();
                Reader readerCharStream = responseBodyBody.charStream();
                PostHogFlagsResponse postHogFlagsResponse = (PostHogFlagsResponse) serializer.getGson().fromJson(readerCharStream instanceof BufferedReader ? (BufferedReader) readerCharStream : new BufferedReader(readerCharStream, 8192), new TypeToken<PostHogFlagsResponse>() { // from class: com.posthog.internal.PostHogApi$flags$lambda$8$lambda$7$$inlined$deserialize$1
                }.getType());
                CloseableKt.closeFinally(responseExecute, null);
                return postHogFlagsResponse;
            }
            CloseableKt.closeFinally(responseExecute, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flags$lambda$6(PostHogApi postHogApi, PostHogFlagsRequest postHogFlagsRequest, OutputStream it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        PostHogSerializer serializer = postHogApi.config.getSerializer();
        Writer outputStreamWriter = new OutputStreamWriter(it, Charsets.UTF_8);
        BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
        serializer.getGson().toJson(postHogFlagsRequest, new TypeToken<PostHogFlagsRequest>() { // from class: com.posthog.internal.PostHogApi$flags$lambda$6$$inlined$serialize$1
        }.getType(), bufferedWriter);
        bufferedWriter.flush();
        return Unit.INSTANCE;
    }

    public final PostHogRemoteConfigResponse remoteConfig() throws PostHogApiError, IOException {
        String theHost = getTheHost();
        if (Intrinsics.areEqual(theHost, "https://us.i.posthog.com")) {
            theHost = PostHogConfig.DEFAULT_US_ASSETS_HOST;
        } else if (Intrinsics.areEqual(theHost, PostHogConfig.DEFAULT_EU_HOST)) {
            theHost = PostHogConfig.DEFAULT_EU_ASSETS_HOST;
        }
        Request requestBuild = new Request.Builder().url(theHost + "/array/" + this.config.getApiKey() + "/config").header("User-Agent", this.config.getUserAgent$posthog()).header("Content-Type", APP_JSON_UTF_8).get().build();
        logRequestHeaders(requestBuild);
        Response responseExecute = this.client.newCall(requestBuild).execute();
        try {
            Response responseLogResponse = logResponse(responseExecute);
            if (!responseLogResponse.isSuccessful()) {
                throw new PostHogApiError(responseLogResponse.code(), responseLogResponse.message(), responseLogResponse.body(), null, 8, null);
            }
            ResponseBody responseBodyBody = responseLogResponse.body();
            if (responseBodyBody != null) {
                PostHogSerializer serializer = this.config.getSerializer();
                Reader readerCharStream = responseBodyBody.charStream();
                PostHogRemoteConfigResponse postHogRemoteConfigResponse = (PostHogRemoteConfigResponse) serializer.getGson().fromJson(readerCharStream instanceof BufferedReader ? (BufferedReader) readerCharStream : new BufferedReader(readerCharStream, 8192), new TypeToken<PostHogRemoteConfigResponse>() { // from class: com.posthog.internal.PostHogApi$remoteConfig$lambda$10$lambda$9$$inlined$deserialize$1
                }.getType());
                CloseableKt.closeFinally(responseExecute, null);
                return postHogRemoteConfigResponse;
            }
            CloseableKt.closeFinally(responseExecute, null);
            return null;
        } finally {
        }
    }

    public static /* synthetic */ LocalEvaluationApiResponse localEvaluation$default(PostHogApi postHogApi, String str, String str2, int i, Object obj) throws PostHogApiError, IOException {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return postHogApi.localEvaluation(str, str2);
    }

    public final LocalEvaluationApiResponse localEvaluation(String personalApiKey, String etag) throws PostHogApiError, IOException {
        Intrinsics.checkNotNullParameter(personalApiKey, "personalApiKey");
        Request.Builder builderHeader = new Request.Builder().url(getTheHost() + "/api/feature_flag/local_evaluation/?token=" + this.config.getApiKey() + "&send_cohorts").header("User-Agent", this.config.getUserAgent$posthog()).header("Content-Type", APP_JSON_UTF_8).header(HttpHeaders.AUTHORIZATION, "Bearer " + personalApiKey);
        String str = etag;
        if (str != null && str.length() != 0) {
            builderHeader.header(HttpHeaders.IF_NONE_MATCH, etag);
        }
        Request requestBuild = builderHeader.get().build();
        logRequestHeaders(requestBuild);
        Response responseExecute = this.client.newCall(requestBuild).execute();
        try {
            Response responseLogResponse = logResponse(responseExecute);
            String strHeader$default = Response.header$default(responseLogResponse, "ETag", null, 2, null);
            if (responseLogResponse.code() == 304) {
                this.config.getLogger().log("Feature flags not modified (304), using cached data");
                LocalEvaluationApiResponse.Companion companion = LocalEvaluationApiResponse.INSTANCE;
                if (strHeader$default != null) {
                    etag = strHeader$default;
                }
                LocalEvaluationApiResponse localEvaluationApiResponseNotModified = companion.notModified(etag);
                CloseableKt.closeFinally(responseExecute, null);
                return localEvaluationApiResponseNotModified;
            }
            if (!responseLogResponse.isSuccessful()) {
                throw new PostHogApiError(responseLogResponse.code(), responseLogResponse.message(), responseLogResponse.body(), null, 8, null);
            }
            ResponseBody responseBodyBody = responseLogResponse.body();
            if (responseBodyBody != null) {
                PostHogSerializer serializer = this.config.getSerializer();
                Reader readerCharStream = responseBodyBody.charStream();
                LocalEvaluationApiResponse localEvaluationApiResponseSuccess = LocalEvaluationApiResponse.INSTANCE.success((LocalEvaluationResponse) serializer.getGson().fromJson(readerCharStream instanceof BufferedReader ? (BufferedReader) readerCharStream : new BufferedReader(readerCharStream, 8192), new TypeToken<LocalEvaluationResponse>() { // from class: com.posthog.internal.PostHogApi$localEvaluation$lambda$12$lambda$11$$inlined$deserialize$1
                }.getType()), strHeader$default);
                CloseableKt.closeFinally(responseExecute, null);
                return localEvaluationApiResponseSuccess;
            }
            LocalEvaluationApiResponse localEvaluationApiResponseSuccess2 = LocalEvaluationApiResponse.INSTANCE.success(null, null);
            CloseableKt.closeFinally(responseExecute, null);
            return localEvaluationApiResponseSuccess2;
        } finally {
        }
    }

    private final Response logResponse(Response response) {
        if (!this.config.getDebug()) {
            return response;
        }
        try {
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null) {
                return response;
            }
            MediaType mediaType = responseBodyBody.get$contentType();
            String strString = responseBodyBody.string();
            this.config.getLogger().log("Response " + response.request().url() + ": " + strString);
            ResponseBody.Companion companion = ResponseBody.INSTANCE;
            byte[] bytes = strString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return response.newBuilder().body(companion.create(bytes, mediaType)).build();
        } catch (Throwable unused) {
            return response;
        }
    }

    private final void logRequest(Object body, String url) {
        if (this.config.getDebug()) {
            try {
                String strSerializeObject = this.config.getSerializer().serializeObject(body);
                if (strSerializeObject != null) {
                    this.config.getLogger().log("Request " + url + "}: " + strSerializeObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private final void logRequestHeaders(Request request) {
        if (this.config.getDebug()) {
            try {
                Headers headers = request.headers();
                Set<String> setNames = headers.names();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setNames, 10));
                for (String str : setNames) {
                    arrayList.add(str + ": " + headers.get(str));
                }
                this.config.getLogger().log("Request headers for " + request.url() + ": " + CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
            } catch (Throwable unused) {
            }
        }
    }
}
