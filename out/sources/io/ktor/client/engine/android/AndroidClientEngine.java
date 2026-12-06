package io.ktor.client.engine.android;

import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.client.plugins.sse.SSECapability;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.ResponseAdapter;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethodKt;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.OutgoingContentKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidClientEngine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lio/ktor/client/engine/android/AndroidClientEngine;", "Lio/ktor/client/engine/HttpClientEngineBase;", "Lio/ktor/client/engine/android/AndroidEngineConfig;", "config", "<init>", "(Lio/ktor/client/engine/android/AndroidEngineConfig;)V", "Lio/ktor/client/request/HttpRequestData;", "data", "Lio/ktor/client/request/HttpResponseData;", "execute", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "urlString", "Ljava/net/HttpURLConnection;", "getProxyAwareConnection", "(Ljava/lang/String;)Ljava/net/HttpURLConnection;", "Lio/ktor/client/engine/android/AndroidEngineConfig;", "getConfig", "()Lio/ktor/client/engine/android/AndroidEngineConfig;", "", "Lio/ktor/client/engine/HttpClientEngineCapability;", "supportedCapabilities", "Ljava/util/Set;", "getSupportedCapabilities", "()Ljava/util/Set;", "ktor-client-android"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidClientEngine extends HttpClientEngineBase {
    private final AndroidEngineConfig config;
    private final Set<HttpClientEngineCapability<?>> supportedCapabilities;

    /* JADX INFO: renamed from: io.ktor.client.engine.android.AndroidClientEngine$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidClientEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.engine.android.AndroidClientEngine", f = "AndroidClientEngine.kt", i = {0, 1, 1, 1, 1}, l = {38, 80, 83}, m = "execute", n = {"data", "data", "callContext", "requestTime", "outgoingContent"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidClientEngine.this.execute(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidClientEngine(AndroidEngineConfig config) {
        super("ktor-android");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.supportedCapabilities = SetsKt.setOf((Object[]) new HttpClientEngineCapability[]{HttpTimeoutCapability.INSTANCE, SSECapability.INSTANCE});
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public AndroidEngineConfig getConfig() {
        return this.config;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine
    public Set<HttpClientEngineCapability<?>> getSupportedCapabilities() {
        return this.supportedCapabilities;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // io.ktor.client.engine.HttpClientEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(HttpRequestData httpRequestData, Continuation<? super HttpResponseData> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        final HttpRequestData httpRequestData2;
        Object objCallContext;
        final CoroutineContext coroutineContext;
        final GMTDate gMTDateGMTDate$default;
        final OutgoingContent body;
        final HttpURLConnection proxyAwareConnection;
        GMTDate gMTDate;
        HttpURLConnection httpURLConnection;
        OutgoingContent outgoingContent;
        HttpRequestData httpRequestData3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            httpRequestData2 = httpRequestData;
            anonymousClass1.L$0 = httpRequestData2;
            anonymousClass1.label = 1;
            objCallContext = UtilsKt.callContext(anonymousClass1);
            if (objCallContext != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            httpURLConnection = (HttpURLConnection) anonymousClass1.L$4;
            outgoingContent = (OutgoingContent) anonymousClass1.L$3;
            gMTDate = (GMTDate) anonymousClass1.L$2;
            coroutineContext = (CoroutineContext) anonymousClass1.L$1;
            httpRequestData3 = (HttpRequestData) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            body = outgoingContent;
            httpRequestData2 = httpRequestData3;
            proxyAwareConnection = httpURLConnection;
            gMTDateGMTDate$default = gMTDate;
            Function1 function1 = new Function1() { // from class: io.ktor.client.engine.android.AndroidClientEngine$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AndroidClientEngine.execute$lambda$5(coroutineContext, httpRequestData2, body, gMTDateGMTDate$default, (HttpURLConnection) obj2);
                }
            };
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
            Object objTimeoutAwareConnection = AndroidURLConnectionUtilsKt.timeoutAwareConnection(proxyAwareConnection, httpRequestData2, function1, anonymousClass1);
            return objTimeoutAwareConnection == coroutine_suspended ? coroutine_suspended : objTimeoutAwareConnection;
        }
        HttpRequestData httpRequestData4 = (HttpRequestData) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        objCallContext = obj;
        httpRequestData2 = httpRequestData4;
        coroutineContext = (CoroutineContext) objCallContext;
        gMTDateGMTDate$default = DateJvmKt.GMTDate$default(null, 1, null);
        String urlString = httpRequestData2.getUrl().getUrlString();
        body = httpRequestData2.getBody();
        String str = httpRequestData2.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
        Long lBoxLong = str != null ? Boxing.boxLong(Long.parseLong(str)) : body.getContentLength();
        proxyAwareConnection = getProxyAwareConnection(urlString);
        proxyAwareConnection.setConnectTimeout(getConfig().getConnectTimeout());
        proxyAwareConnection.setReadTimeout(getConfig().getSocketTimeout());
        AndroidURLConnectionUtilsKt.setupTimeoutAttributes(proxyAwareConnection, httpRequestData2);
        if (proxyAwareConnection instanceof HttpsURLConnection) {
            getConfig().getSslManager().invoke(proxyAwareConnection);
        }
        proxyAwareConnection.setRequestMethod(httpRequestData2.getMethod().getValue());
        proxyAwareConnection.setUseCaches(false);
        proxyAwareConnection.setInstanceFollowRedirects(false);
        final boolean z = !HttpMethodKt.getSupportsRequestBody(httpRequestData2.getMethod()) && OutgoingContentKt.isEmpty(httpRequestData2.getBody());
        UtilsKt.mergeHeaders(httpRequestData2.getHeaders(), httpRequestData2.getBody(), new Function2<String, String, Unit>() { // from class: io.ktor.client.engine.android.AndroidClientEngine$execute$lambda$1$$inlined$forEachHeader$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                invoke2(str2, str3);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String key, String value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                if (z && Intrinsics.areEqual(key, HttpHeaders.INSTANCE.getContentLength())) {
                    return;
                }
                proxyAwareConnection.addRequestProperty(key, value);
            }
        });
        getConfig().getRequestConfig().invoke(proxyAwareConnection);
        if (!HttpMethodKt.getSupportsRequestBody(httpRequestData2.getMethod())) {
            if (!OutgoingContentKt.isEmpty(body)) {
                throw new IllegalStateException(("Request of type " + httpRequestData2.getMethod() + " couldn't send a body with the [Android] engine.").toString());
            }
            Function1 function12 = new Function1() { // from class: io.ktor.client.engine.android.AndroidClientEngine$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AndroidClientEngine.execute$lambda$5(coroutineContext, httpRequestData2, body, gMTDateGMTDate$default, (HttpURLConnection) obj2);
                }
            };
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
            Object objTimeoutAwareConnection2 = AndroidURLConnectionUtilsKt.timeoutAwareConnection(proxyAwareConnection, httpRequestData2, function12, anonymousClass1);
            if (objTimeoutAwareConnection2 == coroutine_suspended) {
            }
        } else {
            if (lBoxLong == null && proxyAwareConnection.getRequestProperty(HttpHeaders.INSTANCE.getTransferEncoding()) == null) {
                proxyAwareConnection.addRequestProperty(HttpHeaders.INSTANCE.getTransferEncoding(), "chunked");
            }
            if (lBoxLong != null) {
                proxyAwareConnection.setFixedLengthStreamingMode(lBoxLong.longValue());
            } else {
                proxyAwareConnection.setChunkedStreamingMode(0);
            }
            proxyAwareConnection.setDoOutput(true);
            OutputStream outputStream = proxyAwareConnection.getOutputStream();
            Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
            anonymousClass1.L$0 = httpRequestData2;
            anonymousClass1.L$1 = coroutineContext;
            anonymousClass1.L$2 = gMTDateGMTDate$default;
            anonymousClass1.L$3 = body;
            anonymousClass1.L$4 = proxyAwareConnection;
            anonymousClass1.label = 2;
            if (AndroidClientEngineKt.writeTo(body, outputStream, coroutineContext, anonymousClass1) != coroutine_suspended) {
                gMTDate = gMTDateGMTDate$default;
                httpURLConnection = proxyAwareConnection;
                outgoingContent = body;
                httpRequestData3 = httpRequestData2;
                body = outgoingContent;
                httpRequestData2 = httpRequestData3;
                proxyAwareConnection = httpURLConnection;
                gMTDateGMTDate$default = gMTDate;
                Function1 function122 = new Function1() { // from class: io.ktor.client.engine.android.AndroidClientEngine$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AndroidClientEngine.execute$lambda$5(coroutineContext, httpRequestData2, body, gMTDateGMTDate$default, (HttpURLConnection) obj2);
                    }
                };
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.label = 3;
                Object objTimeoutAwareConnection22 = AndroidURLConnectionUtilsKt.timeoutAwareConnection(proxyAwareConnection, httpRequestData2, function122, anonymousClass1);
                if (objTimeoutAwareConnection22 == coroutine_suspended) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HttpResponseData execute$lambda$5(CoroutineContext coroutineContext, HttpRequestData httpRequestData, OutgoingContent outgoingContent, GMTDate gMTDate, HttpURLConnection current) throws IOException {
        HttpStatusCode httpStatusCodeFromValue;
        CoroutineContext coroutineContext2;
        Object obj;
        String lowerCase;
        Intrinsics.checkNotNullParameter(current, "current");
        int responseCode = current.getResponseCode();
        String responseMessage = current.getResponseMessage();
        if (responseMessage != null) {
            httpStatusCodeFromValue = new HttpStatusCode(responseCode, responseMessage);
        } else {
            httpStatusCodeFromValue = HttpStatusCode.INSTANCE.fromValue(responseCode);
        }
        HttpStatusCode httpStatusCode = httpStatusCodeFromValue;
        ByteReadChannel byteReadChannelContent = AndroidURLConnectionUtilsKt.content(current, responseCode, coroutineContext);
        Map<String, List<String>> headerFields = current.getHeaderFields();
        Intrinsics.checkNotNullExpressionValue(headerFields, "getHeaderFields(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(headerFields.size()));
        Iterator<T> it = headerFields.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            if (str != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            }
            linkedHashMap.put(lowerCase, entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!StringsKt.isBlank((CharSequence) entry2.getKey())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        HttpProtocolVersion http_1_1 = HttpProtocolVersion.INSTANCE.getHTTP_1_1();
        HeadersImpl headersImpl = new HeadersImpl(linkedHashMap2);
        ResponseAdapter responseAdapter = (ResponseAdapter) httpRequestData.getAttributes().getOrNull(HttpRequestKt.getResponseAdapterAttributeKey());
        if (responseAdapter != null) {
            coroutineContext2 = coroutineContext;
            Object objAdapt = responseAdapter.adapt(httpRequestData, httpStatusCode, headersImpl, byteReadChannelContent, outgoingContent, coroutineContext2);
            httpStatusCode = httpStatusCode;
            if (objAdapt != null) {
                obj = objAdapt;
            }
            return new HttpResponseData(httpStatusCode, gMTDate, headersImpl, http_1_1, obj, coroutineContext2);
        }
        coroutineContext2 = coroutineContext;
        obj = byteReadChannelContent;
        return new HttpResponseData(httpStatusCode, gMTDate, headersImpl, http_1_1, obj, coroutineContext2);
    }

    private final HttpURLConnection getProxyAwareConnection(String urlString) throws IOException {
        URLConnection uRLConnectionOpenConnection;
        URL url = new URL(urlString);
        Proxy proxy = getConfig().getProxy();
        if (proxy == null || (uRLConnectionOpenConnection = url.openConnection(proxy)) == null) {
            uRLConnectionOpenConnection = url.openConnection();
            Intrinsics.checkNotNullExpressionValue(uRLConnectionOpenConnection, "openConnection(...)");
        }
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }
}
