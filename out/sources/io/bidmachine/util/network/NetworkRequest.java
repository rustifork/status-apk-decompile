package io.bidmachine.util.network;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.taskmanager.CancelableTask;
import io.bidmachine.util.taskmanager.TaskManager;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import io.bidmachine.util.taskmanager.coroutine.NetworkTaskManager;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: NetworkRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 e*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0006defghiB«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010\u0019J\u001a\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\u000fH\u0002J\u0006\u0010I\u001a\u00020JJ\u0006\u0010'\u001a\u00020KJ&\u0010L\u001a\u00020J2\b\b\u0002\u0010M\u001a\u00020K2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010E2\u0006\u0010O\u001a\u00020PH\u0002J&\u0010L\u001a\u00020J2\b\b\u0002\u0010M\u001a\u00020K2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010E2\u0006\u0010Q\u001a\u00020RH\u0002J!\u0010S\u001a\u00020J2\b\u0010N\u001a\u0004\u0018\u00010E2\b\u0010T\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010UJ7\u0010V\u001a\u00020J2\b\b\u0002\u0010M\u001a\u00020K2\b\u0010N\u001a\u0004\u0018\u00010E2\u0018\u0010W\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\u0004\u0012\u00020J0XH\u0082\bJ\u0010\u0010Y\u001a\u00020G2\u0006\u0010\u0003\u001a\u00020ZH\u0002J\b\u0010[\u001a\u00020JH\u0002J\u0012\u0010\\\u001a\u00020J2\b\b\u0002\u0010]\u001a\u00020+H\u0007J\b\u0010^\u001a\u00020JH\u0002J\b\u0010_\u001a\u00020JH\u0007J'\u0010`\u001a\u00020J2\u001c\u0010W\u001a\u0018\u0012\u000e\u0012\f0aR\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020J0XH\u0082\bJ\b\u0010b\u001a\u00020JH\u0002J\b\u0010c\u001a\u00020JH\u0002R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f@BX\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b5\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u0010\u0010A\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010C\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006j"}, d2 = {"Lio/bidmachine/util/network/NetworkRequest;", "ResponseType", "", "url", "", FirebaseAnalytics.Param.METHOD, "Lio/bidmachine/util/network/Method;", "headers", "", "queryParameters", "redirect", "Lio/bidmachine/util/network/Redirect;", "timeoutMs", "", "connectTimeoutMs", "", "readTimeoutMs", "requestProcessor", "Lio/bidmachine/util/network/RequestProcessor;", "responseProcessor", "Lio/bidmachine/util/network/ResponseProcessor;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lio/bidmachine/util/network/NetworkRequest$Listener;", "metadataListener", "Lio/bidmachine/util/network/NetworkRequest$MetadataListener;", "(Ljava/lang/String;Lio/bidmachine/util/network/Method;Ljava/util/Map;Ljava/util/Map;Lio/bidmachine/util/network/Redirect;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lio/bidmachine/util/network/RequestProcessor;Lio/bidmachine/util/network/ResponseProcessor;Lio/bidmachine/util/network/NetworkRequest$Listener;Lio/bidmachine/util/network/NetworkRequest$MetadataListener;)V", "getConnectTimeoutMs", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "connectionCount", "<set-?>", "Lkotlin/time/Duration;", "executionTime", "getExecutionTime-FghU774", "()Lkotlin/time/Duration;", "getHeaders", "()Ljava/util/Map;", "isDataReceived", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isDestroyed", "isNotified", "isSend", "lastTaskManager", "Lio/bidmachine/util/taskmanager/TaskManager;", "getListener", "()Lio/bidmachine/util/network/NetworkRequest$Listener;", "getMetadataListener", "()Lio/bidmachine/util/network/NetworkRequest$MetadataListener;", "getMethod", "()Lio/bidmachine/util/network/Method;", "processTask", "Lio/bidmachine/util/taskmanager/CancelableTask;", "getQueryParameters", "getReadTimeoutMs", "getRedirect", "()Lio/bidmachine/util/network/Redirect;", "requestData", "", "getRequestProcessor", "()Lio/bidmachine/util/network/RequestProcessor;", "getResponseProcessor", "()Lio/bidmachine/util/network/ResponseProcessor;", "getTimeoutMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "timeoutTask", "getUrl", "()Ljava/lang/String;", "createResponseMetadataOrNull", "Lio/bidmachine/util/network/ResponseMetadata;", "httpURLConnection", "Ljava/net/HttpURLConnection;", "responseCode", "destroy", "", "", "notifyError", "skipCheck", "responseMetadata", "networkError", "Lio/bidmachine/util/network/NetworkError;", "throwable", "", "notifySuccess", "response", "(Lio/bidmachine/util/network/ResponseMetadata;Ljava/lang/Object;)V", "notifyWithAction", "action", "Lkotlin/Function1;", "openConnection", "Ljava/net/URL;", "processTimeout", "send", "taskManager", "sendInternal", "sendSync", "sendWithAction", "Lio/bidmachine/util/network/NetworkRequest$ProcessTask;", "startTimeout", "stopTimeout", "Builder", "Companion", "Listener", "MetadataListener", "ProcessTask", "TimeoutTask", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NetworkRequest<ResponseType> {
    public static final String HEADER_USER_AGENT = "User-Agent";
    private static final int MAX_CONNECTION_COUNT = 20;
    private final Integer connectTimeoutMs;
    private int connectionCount;
    private Duration executionTime;
    private final Map<String, String> headers;
    private final AtomicBoolean isDataReceived;
    private final AtomicBoolean isDestroyed;
    private final AtomicBoolean isNotified;
    private final AtomicBoolean isSend;
    private TaskManager lastTaskManager;
    private final Listener<ResponseType> listener;
    private final MetadataListener metadataListener;
    private final Method method;
    private CancelableTask processTask;
    private final Map<String, String> queryParameters;
    private final Integer readTimeoutMs;
    private final Redirect redirect;
    private byte[] requestData;
    private final RequestProcessor requestProcessor;
    private final ResponseProcessor<ResponseType> responseProcessor;
    private final Long timeoutMs;
    private CancelableTask timeoutTask;
    private final String url;
    private static final TaskManager TASK_MANAGER = new NetworkTaskManager();
    private static final TaskManager TIME_OUT_TASK_MANAGER = new CoroutineTaskManager(new CoroutineName("NetworkTimeOutTaskManager").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(Dispatchers.getIO()));

    /* JADX INFO: compiled from: NetworkRequest.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00018\u0001H&¢\u0006\u0002\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lio/bidmachine/util/network/NetworkRequest$Listener;", "ResponseType", "", "onError", "", "networkError", "Lio/bidmachine/util/network/NetworkError;", "onSuccess", "response", "(Ljava/lang/Object;)V", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface Listener<ResponseType> {
        void onError(NetworkError networkError);

        void onSuccess(ResponseType response);
    }

    /* JADX INFO: compiled from: NetworkRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lio/bidmachine/util/network/NetworkRequest$MetadataListener;", "", "onReceived", "", "responseMetadata", "Lio/bidmachine/util/network/ResponseMetadata;", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface MetadataListener {
        void onReceived(ResponseMetadata responseMetadata);
    }

    public final void send() {
        send$default(this, null, 1, null);
    }

    public NetworkRequest(String url, Method method, Map<String, String> headers, Map<String, String> queryParameters, Redirect redirect, Long l, Integer num, Integer num2, RequestProcessor requestProcessor, ResponseProcessor<ResponseType> responseProcessor, Listener<ResponseType> listener, MetadataListener metadataListener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.queryParameters = queryParameters;
        this.redirect = redirect;
        this.timeoutMs = l;
        this.connectTimeoutMs = num;
        this.readTimeoutMs = num2;
        this.requestProcessor = requestProcessor;
        this.responseProcessor = responseProcessor;
        this.listener = listener;
        this.metadataListener = metadataListener;
        this.isSend = new AtomicBoolean(false);
        this.isNotified = new AtomicBoolean(false);
        this.isDestroyed = new AtomicBoolean(false);
        this.isDataReceived = new AtomicBoolean(false);
    }

    public final String getUrl() {
        return this.url;
    }

    public final Method getMethod() {
        return this.method;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ NetworkRequest(java.lang.String r16, io.bidmachine.util.network.Method r17, java.util.Map r18, java.util.Map r19, io.bidmachine.util.network.Redirect r20, java.lang.Long r21, java.lang.Integer r22, java.lang.Integer r23, io.bidmachine.util.network.RequestProcessor r24, io.bidmachine.util.network.ResponseProcessor r25, io.bidmachine.util.network.NetworkRequest.Listener r26, io.bidmachine.util.network.NetworkRequest.MetadataListener r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 4
            if (r1 == 0) goto Lf
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r5 = r1
            goto L11
        Lf:
            r5 = r18
        L11:
            r1 = r0 & 8
            if (r1 == 0) goto L1e
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r6 = r1
            goto L20
        L1e:
            r6 = r19
        L20:
            r1 = r0 & 16
            if (r1 == 0) goto L28
            io.bidmachine.util.network.Redirect r1 = io.bidmachine.util.network.Redirect.Manual
            r7 = r1
            goto L2a
        L28:
            r7 = r20
        L2a:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L31
            r8 = r2
            goto L33
        L31:
            r8 = r21
        L33:
            r1 = r0 & 64
            if (r1 == 0) goto L39
            r9 = r2
            goto L3b
        L39:
            r9 = r22
        L3b:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L41
            r10 = r2
            goto L43
        L41:
            r10 = r23
        L43:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L49
            r11 = r2
            goto L4b
        L49:
            r11 = r24
        L4b:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L51
            r12 = r2
            goto L53
        L51:
            r12 = r25
        L53:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L59
            r13 = r2
            goto L5b
        L59:
            r13 = r26
        L5b:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L66
            r14 = r2
            r3 = r16
            r4 = r17
            r2 = r15
            goto L6d
        L66:
            r14 = r27
            r2 = r15
            r3 = r16
            r4 = r17
        L6d:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.network.NetworkRequest.<init>(java.lang.String, io.bidmachine.util.network.Method, java.util.Map, java.util.Map, io.bidmachine.util.network.Redirect, java.lang.Long, java.lang.Integer, java.lang.Integer, io.bidmachine.util.network.RequestProcessor, io.bidmachine.util.network.ResponseProcessor, io.bidmachine.util.network.NetworkRequest$Listener, io.bidmachine.util.network.NetworkRequest$MetadataListener, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Map<String, String> getQueryParameters() {
        return this.queryParameters;
    }

    public final Redirect getRedirect() {
        return this.redirect;
    }

    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final Integer getConnectTimeoutMs() {
        return this.connectTimeoutMs;
    }

    public final Integer getReadTimeoutMs() {
        return this.readTimeoutMs;
    }

    public final RequestProcessor getRequestProcessor() {
        return this.requestProcessor;
    }

    public final ResponseProcessor<ResponseType> getResponseProcessor() {
        return this.responseProcessor;
    }

    public final Listener<ResponseType> getListener() {
        return this.listener;
    }

    public final MetadataListener getMetadataListener() {
        return this.metadataListener;
    }

    /* JADX INFO: renamed from: getExecutionTime-FghU774, reason: not valid java name and from getter */
    public final Duration getExecutionTime() {
        return this.executionTime;
    }

    public static /* synthetic */ void send$default(NetworkRequest networkRequest, TaskManager taskManager, int i, Object obj) {
        if ((i & 1) != 0) {
            taskManager = TASK_MANAGER;
        }
        networkRequest.send(taskManager);
    }

    public final boolean isDestroyed() {
        return this.isDestroyed.get();
    }

    public final void destroy() {
        TaskManager taskManager;
        this.isDestroyed.set(true);
        stopTimeout();
        CancelableTask cancelableTask = this.processTask;
        if (cancelableTask != null && (taskManager = this.lastTaskManager) != null) {
            taskManager.cancel(cancelableTask);
        }
        this.lastTaskManager = null;
        this.processTask = null;
        this.requestData = null;
    }

    private final void sendWithAction(Function1<? super NetworkRequest<ResponseType>.ProcessTask, Unit> action) {
        if (isDestroyed()) {
            notifyError$default((NetworkRequest) this, true, (ResponseMetadata) null, (Throwable) new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"), 2, (Object) null);
            return;
        }
        if (this.isSend.compareAndSet(false, true)) {
            startTimeout();
            try {
                ProcessTask processTask = new ProcessTask();
                action.invoke(processTask);
                this.processTask = processTask;
            } catch (Throwable th) {
                notifyError$default((NetworkRequest) this, false, (ResponseMetadata) null, th, 3, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendInternal() {
        Throwable th;
        HttpURLConnection httpURLConnectionOpenConnection;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Function0<Unit> function0 = new Function0<Unit>(this) { // from class: io.bidmachine.util.network.NetworkRequest$sendInternal$finishAction$1
            final /* synthetic */ NetworkRequest<ResponseType> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.this$0.getExecutionTime() == null) {
                    NetworkRequest<ResponseType> networkRequest = this.this$0;
                    Duration.Companion companion = Duration.INSTANCE;
                    ((NetworkRequest) networkRequest).executionTime = Duration.m16389boximpl(DurationKt.toDuration(SystemClock.elapsedRealtime() - jElapsedRealtime, DurationUnit.MILLISECONDS));
                }
            }
        };
        ResponseType responsetypeProcess = (ResponseType) null;
        try {
            httpURLConnectionOpenConnection = openConnection(new URL(NetworkUtils.appendQueryParameters(this.url, this.queryParameters)));
        } catch (RequestInDestroyedStateException unused) {
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionOpenConnection = null;
        }
        try {
            if (!isDestroyed()) {
                int responseCode = httpURLConnectionOpenConnection.getResponseCode();
                if (!isDestroyed()) {
                    ResponseMetadata responseMetadataCreateResponseMetadataOrNull = createResponseMetadataOrNull(httpURLConnectionOpenConnection, responseCode);
                    if (responseCode == 200) {
                        ResponseProcessor<ResponseType> responseProcessor = this.responseProcessor;
                        if (responseProcessor != null) {
                            responsetypeProcess = responseProcessor.process(httpURLConnectionOpenConnection);
                        }
                        function0.invoke();
                        notifySuccess(responseMetadataCreateResponseMetadataOrNull, responsetypeProcess);
                    } else if (responseCode != 204) {
                        function0.invoke();
                        notifyError$default((NetworkRequest) this, false, responseMetadataCreateResponseMetadataOrNull, (Throwable) new IllegalResponseException(responseCode), 1, (Object) null);
                    } else {
                        function0.invoke();
                        notifySuccess(responseMetadataCreateResponseMetadataOrNull, null);
                    }
                }
            }
        } catch (RequestInDestroyedStateException unused2) {
            responsetypeProcess = (ResponseType) httpURLConnectionOpenConnection;
        } catch (Throwable th3) {
            th = th3;
            try {
                notifyError$default((NetworkRequest) this, false, (ResponseMetadata) null, th, 3, (Object) null);
            } finally {
                function0.invoke();
                NetworkUtilsKt.disconnectSafely(httpURLConnectionOpenConnection);
            }
        }
    }

    private final HttpURLConnection openConnection(URL url) throws Throwable {
        int i = this.connectionCount + 1;
        this.connectionCount = i;
        if (i > 20) {
            throw new IllegalStateException("The maximum number of connections for one request has been reached");
        }
        if (isDestroyed()) {
            throw new RequestInDestroyedStateException();
        }
        HttpURLConnection httpURLConnection = null;
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setInstanceFollowRedirects(this.redirect == Redirect.Native);
            httpURLConnection2.setDoInput(true);
            httpURLConnection2.setUseCaches(false);
            httpURLConnection2.setAllowUserInteraction(false);
            try {
                RequestProcessor requestProcessor = this.requestProcessor;
                if (requestProcessor != null) {
                    requestProcessor.setupConnection(httpURLConnection2);
                }
                httpURLConnection2.setRequestMethod(this.method.getNetworkName());
                for (Map.Entry<String, String> entry : this.headers.entrySet()) {
                    httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                }
                Integer num = this.connectTimeoutMs;
                if (num != null && num.intValue() >= 0) {
                    httpURLConnection2.setConnectTimeout(this.connectTimeoutMs.intValue());
                }
                Integer num2 = this.readTimeoutMs;
                if (num2 != null && num2.intValue() >= 0) {
                    httpURLConnection2.setReadTimeout(this.readTimeoutMs.intValue());
                }
                if (this.isDataReceived.compareAndSet(false, true)) {
                    RequestProcessor requestProcessor2 = this.requestProcessor;
                    this.requestData = requestProcessor2 != null ? requestProcessor2.getBody() : null;
                }
                byte[] bArr = this.requestData;
                if (bArr != null) {
                    httpURLConnection2.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    Intrinsics.checkNotNullExpressionValue(outputStream, "httpURLConnection.outputStream");
                    BufferedOutputStream bufferedOutputStream = outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, 8192);
                    try {
                        bufferedOutputStream.write(bArr);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedOutputStream, null);
                    } finally {
                    }
                }
                if (isDestroyed()) {
                    throw new RequestInDestroyedStateException();
                }
                if (this.redirect == Redirect.Manual) {
                    int responseCode = httpURLConnection2.getResponseCode();
                    switch (responseCode) {
                        case 301:
                        case 302:
                        case 303:
                        case 305:
                        case 307:
                        case 308:
                            String headerField = httpURLConnection2.getHeaderField("Location");
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            String str = headerField;
                            if (str == null || str.length() == 0) {
                                throw new IllegalArgumentException("Location header url could not be null or empty when server responds with " + responseCode + " code");
                            }
                            URL url2 = new URL(url, headerField);
                            if (!NetworkUtilsKt.isHttp(url2)) {
                                throw new IllegalArgumentException("Location header url is not http or https, but has " + url2.getProtocol() + " protocol");
                            }
                            return openConnection(url2);
                    }
                }
                return httpURLConnection2;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                NetworkUtilsKt.disconnectSafely(httpURLConnection);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void startTimeout() {
        stopTimeout();
        Long l = this.timeoutMs;
        if (l == null || l.longValue() <= 0) {
            return;
        }
        try {
            NetworkRequest<ResponseType> networkRequest = this;
            TimeoutTask timeoutTask = new TimeoutTask();
            TIME_OUT_TASK_MANAGER.scheduleSafely(timeoutTask, this.timeoutMs.longValue());
            this.timeoutTask = timeoutTask;
            Unit unit = Unit.INSTANCE;
        } catch (Throwable unused) {
        }
    }

    private final void stopTimeout() {
        CancelableTask cancelableTask = this.timeoutTask;
        if (cancelableTask != null) {
            TIME_OUT_TASK_MANAGER.cancel(cancelableTask);
        }
        this.timeoutTask = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processTimeout() {
        if (isDestroyed()) {
            return;
        }
        destroy();
        TaskManager taskManager = this.lastTaskManager;
        if (taskManager == null) {
            taskManager = TASK_MANAGER;
        }
        taskManager.executeSafely(new Runnable() { // from class: io.bidmachine.util.network.NetworkRequest$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NetworkRequest.processTimeout$lambda$9(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processTimeout$lambda$9(NetworkRequest this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        notifyError$default(this$0, true, (ResponseMetadata) null, new NetworkError(new TimeoutException("NetworkRequest timeout reached")), 2, (Object) null);
    }

    private final ResponseMetadata createResponseMetadataOrNull(HttpURLConnection httpURLConnection, int responseCode) {
        if (this.metadataListener == null) {
            return null;
        }
        URL url = httpURLConnection.getURL();
        Intrinsics.checkNotNullExpressionValue(url, "httpURLConnection.url");
        return new ResponseMetadata(url, responseCode, httpURLConnection.getHeaderFields());
    }

    static /* synthetic */ void notifyError$default(NetworkRequest networkRequest, boolean z, ResponseMetadata responseMetadata, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            responseMetadata = null;
        }
        networkRequest.notifyError(z, responseMetadata, th);
    }

    private final void notifyError(boolean skipCheck, ResponseMetadata responseMetadata, Throwable throwable) {
        notifyError(skipCheck, responseMetadata, new NetworkError(throwable));
    }

    static /* synthetic */ void notifyError$default(NetworkRequest networkRequest, boolean z, ResponseMetadata responseMetadata, NetworkError networkError, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            responseMetadata = null;
        }
        networkRequest.notifyError(z, responseMetadata, networkError);
    }

    private final void notifyWithAction(boolean skipCheck, ResponseMetadata responseMetadata, Function1<? super Listener<ResponseType>, Unit> action) {
        if (this.isNotified.compareAndSet(false, true) || skipCheck) {
            if (!isDestroyed() || skipCheck) {
                MetadataListener metadataListener = getMetadataListener();
                if (metadataListener != null) {
                    metadataListener.onReceived(responseMetadata);
                }
                Listener<ResponseType> listener = getListener();
                if (listener != null) {
                    action.invoke(listener);
                }
            }
        }
    }

    static /* synthetic */ void notifyWithAction$default(NetworkRequest networkRequest, boolean z, ResponseMetadata responseMetadata, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if (networkRequest.isNotified.compareAndSet(false, true) || z) {
            if (!networkRequest.isDestroyed() || z) {
                MetadataListener metadataListener = networkRequest.getMetadataListener();
                if (metadataListener != null) {
                    metadataListener.onReceived(responseMetadata);
                }
                Listener<ResponseType> listener = networkRequest.getListener();
                if (listener != null) {
                    function1.invoke(listener);
                }
            }
        }
    }

    /* JADX INFO: compiled from: NetworkRequest.kt */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\r\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u0017\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\tJ\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\tJ\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010$J\u0018\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010$2\b\b\u0002\u0010&\u001a\u00020'H\u0007J\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010$J\u001b\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010*J\"\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010,J\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0011J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\"\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010,J\u001b\u00101\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010*J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u001c\u00104\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001bJ\u001b\u00105\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u00106J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u00108\u001a\u0004\u0018\u00010\tR\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lio/bidmachine/util/network/NetworkRequest$Builder;", "ResponseType", "", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", FirebaseAnalytics.Param.METHOD, "Lio/bidmachine/util/network/Method;", "(Landroid/net/Uri;Lio/bidmachine/util/network/Method;)V", "url", "", "(Ljava/lang/String;Lio/bidmachine/util/network/Method;)V", "connectTimeoutMs", "", "Ljava/lang/Integer;", "headers", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lio/bidmachine/util/network/NetworkRequest$Listener;", "metadataListener", "Lio/bidmachine/util/network/NetworkRequest$MetadataListener;", "queryParameters", "readTimeoutMs", "redirect", "Lio/bidmachine/util/network/Redirect;", "requestProcessor", "Lio/bidmachine/util/network/RequestProcessor;", "responseProcessor", "Lio/bidmachine/util/network/ResponseProcessor;", "timeoutMs", "", "Ljava/lang/Long;", "addHeader", "key", "value", "addQueryParameter", "build", "Lio/bidmachine/util/network/NetworkRequest;", "send", "taskManager", "Lio/bidmachine/util/taskmanager/TaskManager;", "sendSync", "setConnectTimeoutMs", "(Ljava/lang/Integer;)Lio/bidmachine/util/network/NetworkRequest$Builder;", "setHeaders", "", InAppPurchaseConstants.METHOD_SET_LISTENER, "setMetadataListener", "setQueryParameters", "parameters", "setReadTimeoutMs", "setRedirect", "setRequestProcessor", "setResponseProcessor", "setTimeoutMs", "(Ljava/lang/Long;)Lio/bidmachine/util/network/NetworkRequest$Builder;", "setUserAgentHeader", "userAgent", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder<ResponseType> {
        private Integer connectTimeoutMs;
        private final Map<String, String> headers;
        private Listener<ResponseType> listener;
        private MetadataListener metadataListener;
        private final Method method;
        private final Map<String, String> queryParameters;
        private Integer readTimeoutMs;
        private Redirect redirect;
        private RequestProcessor requestProcessor;
        private ResponseProcessor<ResponseType> responseProcessor;
        private Long timeoutMs;
        private final String url;

        public final NetworkRequest<ResponseType> send() {
            return send$default(this, null, 1, null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Builder(Uri uri, Method method) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(method, "method");
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            this(string, method);
        }

        public Builder(String url, Method method) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(method, "method");
            this.redirect = Redirect.Manual;
            this.url = url;
            this.method = method;
            this.headers = new HashMap();
            this.queryParameters = new HashMap();
        }

        public final Builder<ResponseType> setHeaders(Map<String, String> headers) {
            UtilsKt.setSafely(this.headers, headers);
            return this;
        }

        public final Builder<ResponseType> addHeader(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.put(key, value);
            return this;
        }

        public final Builder<ResponseType> setUserAgentHeader(String userAgent) {
            if (userAgent != null && userAgent.length() > 0) {
                addHeader("User-Agent", userAgent);
            }
            return this;
        }

        public final Builder<ResponseType> setQueryParameters(Map<String, String> parameters) {
            UtilsKt.setSafely(this.queryParameters, parameters);
            return this;
        }

        public final Builder<ResponseType> addQueryParameter(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.queryParameters.put(key, value);
            return this;
        }

        public final Builder<ResponseType> setRedirect(Redirect redirect) {
            Intrinsics.checkNotNullParameter(redirect, "redirect");
            this.redirect = redirect;
            return this;
        }

        public final Builder<ResponseType> setTimeoutMs(Long timeoutMs) {
            this.timeoutMs = timeoutMs;
            return this;
        }

        public final Builder<ResponseType> setConnectTimeoutMs(Integer connectTimeoutMs) {
            this.connectTimeoutMs = connectTimeoutMs;
            return this;
        }

        public final Builder<ResponseType> setReadTimeoutMs(Integer readTimeoutMs) {
            this.readTimeoutMs = readTimeoutMs;
            return this;
        }

        public final Builder<ResponseType> setRequestProcessor(RequestProcessor requestProcessor) {
            this.requestProcessor = requestProcessor;
            return this;
        }

        public final Builder<ResponseType> setResponseProcessor(ResponseProcessor<ResponseType> responseProcessor) {
            this.responseProcessor = responseProcessor;
            return this;
        }

        public final Builder<ResponseType> setListener(Listener<ResponseType> listener) {
            this.listener = listener;
            return this;
        }

        public final Builder<ResponseType> setMetadataListener(MetadataListener metadataListener) {
            this.metadataListener = metadataListener;
            return this;
        }

        public final NetworkRequest<ResponseType> build() {
            return new NetworkRequest<>(this.url, this.method, this.headers, this.queryParameters, this.redirect, this.timeoutMs, this.connectTimeoutMs, this.readTimeoutMs, this.requestProcessor, this.responseProcessor, this.listener, this.metadataListener);
        }

        public static /* synthetic */ NetworkRequest send$default(Builder builder, TaskManager taskManager, int i, Object obj) {
            if ((i & 1) != 0) {
                taskManager = NetworkRequest.TASK_MANAGER;
            }
            return builder.send(taskManager);
        }

        public final NetworkRequest<ResponseType> send(TaskManager taskManager) {
            Intrinsics.checkNotNullParameter(taskManager, "taskManager");
            NetworkRequest<ResponseType> networkRequestBuild = build();
            networkRequestBuild.send(taskManager);
            return networkRequestBuild;
        }

        public final NetworkRequest<ResponseType> sendSync() {
            NetworkRequest<ResponseType> networkRequestBuild = build();
            networkRequestBuild.sendSync();
            return networkRequestBuild;
        }
    }

    /* JADX INFO: compiled from: NetworkRequest.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lio/bidmachine/util/network/NetworkRequest$ProcessTask;", "Lio/bidmachine/util/taskmanager/CancelableTask;", "(Lio/bidmachine/util/network/NetworkRequest;)V", "runTask", "", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class ProcessTask extends CancelableTask {
        public ProcessTask() {
        }

        @Override // io.bidmachine.util.taskmanager.CancelableTask
        public void runTask() {
            NetworkRequest.this.sendInternal();
        }
    }

    /* JADX INFO: compiled from: NetworkRequest.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lio/bidmachine/util/network/NetworkRequest$TimeoutTask;", "Lio/bidmachine/util/taskmanager/CancelableTask;", "(Lio/bidmachine/util/network/NetworkRequest;)V", "runTask", "", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class TimeoutTask extends CancelableTask {
        public TimeoutTask() {
        }

        @Override // io.bidmachine.util.taskmanager.CancelableTask
        public void runTask() {
            NetworkRequest.this.processTimeout();
        }
    }

    public final void send(TaskManager taskManager) {
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        if (isDestroyed()) {
            notifyError$default((NetworkRequest) this, true, (ResponseMetadata) null, (Throwable) new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"), 2, (Object) null);
            return;
        }
        if (this.isSend.compareAndSet(false, true)) {
            startTimeout();
            try {
                ProcessTask processTask = new ProcessTask();
                taskManager.execute(processTask);
                this.lastTaskManager = taskManager;
                this.processTask = processTask;
            } catch (Throwable th) {
                notifyError$default((NetworkRequest) this, false, (ResponseMetadata) null, th, 3, (Object) null);
            }
        }
    }

    public final void sendSync() {
        if (isDestroyed()) {
            notifyError$default((NetworkRequest) this, true, (ResponseMetadata) null, (Throwable) new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"), 2, (Object) null);
            return;
        }
        if (this.isSend.compareAndSet(false, true)) {
            startTimeout();
            try {
                ProcessTask processTask = new ProcessTask();
                processTask.run();
                this.processTask = processTask;
            } catch (Throwable th) {
                notifyError$default((NetworkRequest) this, false, (ResponseMetadata) null, th, 3, (Object) null);
            }
        }
    }

    private final void notifySuccess(ResponseMetadata responseMetadata, ResponseType response) {
        if (this.isNotified.compareAndSet(false, true) && !isDestroyed()) {
            MetadataListener metadataListener = getMetadataListener();
            if (metadataListener != null) {
                metadataListener.onReceived(responseMetadata);
            }
            Listener<ResponseType> listener = getListener();
            if (listener != null) {
                listener.onSuccess(response);
            }
        }
    }

    private final void notifyError(boolean skipCheck, ResponseMetadata responseMetadata, NetworkError networkError) {
        if (this.isNotified.compareAndSet(false, true) || skipCheck) {
            if (!isDestroyed() || skipCheck) {
                MetadataListener metadataListener = getMetadataListener();
                if (metadataListener != null) {
                    metadataListener.onReceived(responseMetadata);
                }
                Listener<ResponseType> listener = getListener();
                if (listener != null) {
                    listener.onError(networkError);
                }
            }
        }
    }
}
