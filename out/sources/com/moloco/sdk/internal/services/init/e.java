package com.moloco.sdk.internal.services.init;

import android.net.Uri;
import com.facebook.login.LoginLogger;
import com.mbridge.msdk.MBridgeConstans;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.C5134j;
import com.moloco.sdk.internal.services.InterfaceC5135k;
import com.moloco.sdk.internal.services.init.j;
import com.moloco.sdk.internal.services.y;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.publisher.MediationInfo;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.reflect.TypeInfo;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
public final class e implements d {
    public static final int j = 8;
    public final y c;
    public final InterfaceC5135k d;
    public final com.moloco.sdk.internal.services.usertracker.f e;
    public final String f;
    public final long g;
    public final HttpClient h;
    public final Uri i;

    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitApiImpl", f = "InitApi.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {67, 157, 99}, m = "invoke", n = {"this", "appKey", "mediationInfo", "metricsRecorder", "httpRequestTimerEvent", "deviceInfo", "appInfo", "this", "metricsRecorder", "httpRequestTimerEvent", "this", "metricsRecorder", "httpRequestTimerEvent"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9013a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public Object g;
        public /* synthetic */ Object h;
        public int j;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.h = obj;
            this.j |= Integer.MIN_VALUE;
            return e.this.a(null, null, null, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitApiImpl$invoke$2", f = "InitApi.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Init.SDKInitResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9014a;
        public final /* synthetic */ HttpResponse b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HttpResponse httpResponse, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = httpResponse;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Init.SDKInitResponse> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KType kTypeTypeOf;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9014a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, f.f9015a, "Successful Init", null, false, 12, null);
                HttpClientCall call = this.b.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(byte[].class);
                try {
                    kTypeTypeOf = Reflection.typeOf(byte[].class);
                } catch (Throwable unused) {
                    kTypeTypeOf = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                this.f9014a = 1;
                obj = call.bodyNullable(typeInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj != null) {
                return Init.SDKInitResponse.parseFrom((byte[]) obj);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
        }
    }

    public e(y deviceInfoService, InterfaceC5135k appInfoService, com.moloco.sdk.internal.services.usertracker.f userTrackerService, String sdkVersion, String endpoint, long j2, HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(deviceInfoService, "deviceInfoService");
        Intrinsics.checkNotNullParameter(appInfoService, "appInfoService");
        Intrinsics.checkNotNullParameter(userTrackerService, "userTrackerService");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.c = deviceInfoService;
        this.d = appInfoService;
        this.e = userTrackerService;
        this.f = sdkVersion;
        this.g = j2;
        this.h = httpClient;
        this.i = Uri.parse(endpoint);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0173 A[Catch: Exception -> 0x0065, TRY_LEAVE, TryCatch #3 {Exception -> 0x0065, blocks: (B:21:0x0060, B:39:0x0161, B:41:0x0173, B:49:0x01ae, B:52:0x01ba, B:54:0x0208), top: B:67:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ae A[Catch: Exception -> 0x0065, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0065, blocks: (B:21:0x0060, B:39:0x0161, B:41:0x0173, B:49:0x01ae, B:52:0x01ba, B:54:0x0208), top: B:67:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // com.moloco.sdk.internal.services.init.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(String str, MediationInfo mediationInfo, MetricsRecorder metricsRecorder, Continuation<? super x<Init.SDKInitResponse, j>> continuation) {
        a aVar;
        final e eVar;
        MetricsRecorder metricsRecorder2;
        TimerEvent timerEvent;
        String str2;
        final MediationInfo mediationInfo2;
        final com.moloco.sdk.internal.services.x xVar;
        final C5134j c5134j;
        e eVar2;
        TimerEvent timerEvent2;
        MetricsRecorder metricsRecorder3;
        HttpStatusCode status;
        HttpStatusCode.Companion companion;
        MetricsRecorder metricsRecorder4;
        e eVar3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.j = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objExecute = aVar.h;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.j;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            TimerEvent timerEventStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.d.c());
            try {
                com.moloco.sdk.internal.services.x xVarInvoke = this.c.invoke();
                C5134j c5134jInvoke = this.d.invoke();
                com.moloco.sdk.internal.services.usertracker.f fVar = this.e;
                aVar.f9013a = this;
                str2 = str;
                aVar.b = str2;
                mediationInfo2 = mediationInfo;
                aVar.c = mediationInfo2;
                aVar.d = metricsRecorder;
                aVar.e = timerEventStartTimerEvent;
                aVar.f = xVarInvoke;
                aVar.g = c5134jInvoke;
                aVar.j = 1;
                Object objB = fVar.b(aVar);
                if (objB != coroutine_suspended) {
                    xVar = xVarInvoke;
                    objExecute = objB;
                    timerEvent = timerEventStartTimerEvent;
                    metricsRecorder2 = metricsRecorder;
                    c5134j = c5134jInvoke;
                    eVar = this;
                    String str3 = (String) objExecute;
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, f.f9015a, "Requesting Init with appKey: " + str2 + ", mref: " + str3 + ", url: " + eVar.i, false, 4, null);
                    HttpClient httpClient = eVar.h;
                    String string = eVar.i.buildUpon().appendQueryParameter(MBridgeConstans.APP_KEY, str2).appendQueryParameter("rid", str3).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, string);
                    HttpRequestKt.headers(httpRequestBuilder, new Function1() { // from class: com.moloco.sdk.internal.services.init.e$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return e.a(this.f$0, xVar, mediationInfo2, c5134j, (HeadersBuilder) obj);
                        }
                    });
                    com.moloco.sdk.xenoss.sdkdevkit.android.core.a.a(httpRequestBuilder, eVar.g);
                    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                    aVar.f9013a = eVar;
                    aVar.b = metricsRecorder2;
                    aVar.c = timerEvent;
                    aVar.d = null;
                    aVar.e = null;
                    aVar.f = null;
                    aVar.g = null;
                    aVar.j = 2;
                    objExecute = httpStatement.execute(aVar);
                    if (objExecute != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            } catch (Exception e) {
                e = e;
                eVar = this;
                metricsRecorder2 = metricsRecorder;
                timerEvent = timerEventStartTimerEvent;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                timerEvent2 = (TimerEvent) aVar.c;
                metricsRecorder3 = (MetricsRecorder) aVar.b;
                eVar2 = (e) aVar.f9013a;
                try {
                    ResultKt.throwOnFailure(objExecute);
                    HttpResponse httpResponse = (HttpResponse) objExecute;
                    status = httpResponse.getStatus();
                    companion = HttpStatusCode.INSTANCE;
                    if (Intrinsics.areEqual(status, companion.getOK())) {
                        if (!Intrinsics.areEqual(status, companion.getNotFound())) {
                            metricsRecorder3.recordTimerEvent(timerEvent2.withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(com.moloco.sdk.internal.client_metrics_data.d.b.c(), String.valueOf(status.getValue())));
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, f.f9015a, "SDK Init failed with status code: " + status, null, false, 12, null);
                            return new x.a(new j.b(status.getValue()));
                        }
                        metricsRecorder3.recordTimerEvent(timerEvent2.withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(com.moloco.sdk.internal.client_metrics_data.d.b.c(), String.valueOf(status.getValue())));
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, f.f9015a, "http status " + status + ": App not found or AppKey is not correct", null, false, 12, null);
                        return new x.a(new j.b(status.getValue()));
                    }
                    metricsRecorder3.recordTimerEvent(timerEvent2.withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), "success"));
                    CoroutineContext io2 = com.moloco.sdk.internal.scheduling.b.a().getIo();
                    b bVar = new b(httpResponse, null);
                    aVar.f9013a = eVar2;
                    aVar.b = metricsRecorder3;
                    aVar.c = timerEvent2;
                    aVar.j = 3;
                    objExecute = BuildersKt.withContext(io2, bVar, aVar);
                    if (objExecute != coroutine_suspended) {
                        metricsRecorder4 = metricsRecorder3;
                        eVar3 = eVar2;
                        return new x.b(objExecute);
                    }
                    return coroutine_suspended;
                } catch (Exception e2) {
                    e = e2;
                    eVar3 = eVar2;
                    timerEvent = timerEvent2;
                    eVar = eVar3;
                    metricsRecorder2 = metricsRecorder3;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                timerEvent2 = (TimerEvent) aVar.c;
                metricsRecorder4 = (MetricsRecorder) aVar.b;
                eVar3 = (e) aVar.f9013a;
                try {
                    ResultKt.throwOnFailure(objExecute);
                    try {
                        return new x.b(objExecute);
                    } catch (Exception e3) {
                        e = e3;
                        timerEvent = timerEvent2;
                        metricsRecorder2 = metricsRecorder4;
                        eVar = eVar3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    metricsRecorder3 = metricsRecorder4;
                    timerEvent = timerEvent2;
                    eVar = eVar3;
                    metricsRecorder2 = metricsRecorder3;
                }
            }
            timerEvent = timerEvent2;
            eVar = eVar3;
            metricsRecorder2 = metricsRecorder3;
        } else {
            c5134j = (C5134j) aVar.g;
            xVar = (com.moloco.sdk.internal.services.x) aVar.f;
            timerEvent = (TimerEvent) aVar.e;
            metricsRecorder2 = (MetricsRecorder) aVar.d;
            MediationInfo mediationInfo3 = (MediationInfo) aVar.c;
            String str4 = (String) aVar.b;
            eVar = (e) aVar.f9013a;
            try {
                ResultKt.throwOnFailure(objExecute);
                mediationInfo2 = mediationInfo3;
                str2 = str4;
                String str32 = (String) objExecute;
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, f.f9015a, "Requesting Init with appKey: " + str2 + ", mref: " + str32 + ", url: " + eVar.i, false, 4, null);
                HttpClient httpClient2 = eVar.h;
                String string2 = eVar.i.buildUpon().appendQueryParameter(MBridgeConstans.APP_KEY, str2).appendQueryParameter("rid", str32).build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                HttpRequestBuilder httpRequestBuilder2 = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder2, string2);
                HttpRequestKt.headers(httpRequestBuilder2, new Function1() { // from class: com.moloco.sdk.internal.services.init.e$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return e.a(this.f$0, xVar, mediationInfo2, c5134j, (HeadersBuilder) obj);
                    }
                });
                com.moloco.sdk.xenoss.sdkdevkit.android.core.a.a(httpRequestBuilder2, eVar.g);
                httpRequestBuilder2.setMethod(HttpMethod.INSTANCE.getGet());
                HttpStatement httpStatement2 = new HttpStatement(httpRequestBuilder2, httpClient2);
                aVar.f9013a = eVar;
                aVar.b = metricsRecorder2;
                aVar.c = timerEvent;
                aVar.d = null;
                aVar.e = null;
                aVar.f = null;
                aVar.g = null;
                aVar.j = 2;
                objExecute = httpStatement2.execute(aVar);
                if (objExecute != coroutine_suspended) {
                    eVar2 = eVar;
                    timerEvent2 = timerEvent;
                    metricsRecorder3 = metricsRecorder2;
                    HttpResponse httpResponse2 = (HttpResponse) objExecute;
                    status = httpResponse2.getStatus();
                    companion = HttpStatusCode.INSTANCE;
                    if (Intrinsics.areEqual(status, companion.getOK())) {
                    }
                }
                return coroutine_suspended;
            } catch (Exception e5) {
                e = e5;
            }
        }
        return eVar.a(e, timerEvent, metricsRecorder2);
    }

    public static final Unit a(e eVar, com.moloco.sdk.internal.services.x xVar, MediationInfo mediationInfo, C5134j c5134j, HeadersBuilder headers) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        com.moloco.sdk.internal.n.a(headers, eVar.f, xVar.x(), mediationInfo);
        String strB = c5134j.b();
        if (Intrinsics.areEqual(strB, "com.example.demo2")) {
            strB = "com.trickytribe.penetrator";
        }
        headers.append("X-Moloco-App-Bundle", strB);
        return Unit.INSTANCE;
    }

    public final x<Init.SDKInitResponse, j> a(Exception exc, TimerEvent timerEvent, MetricsRecorder metricsRecorder) {
        com.moloco.sdk.internal.services.init.b bVar;
        if (exc instanceof HttpRequestTimeoutException) {
            bVar = com.moloco.sdk.internal.services.init.b.f9009a;
        } else if (exc instanceof SSLHandshakeException) {
            bVar = com.moloco.sdk.internal.services.init.b.d;
        } else if (exc instanceof SocketException) {
            bVar = com.moloco.sdk.internal.services.init.b.c;
        } else {
            bVar = exc instanceof UnknownHostException ? com.moloco.sdk.internal.services.init.b.b : com.moloco.sdk.internal.services.init.b.f;
        }
        MolocoLogger.error$default(MolocoLogger.INSTANCE, f.f9015a, "SDK Init failed with client exception", exc, false, 8, null);
        metricsRecorder.recordTimerEvent(timerEvent.withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(com.moloco.sdk.internal.client_metrics_data.d.b.c(), bVar.name()));
        return new x.a(new j.a(bVar));
    }
}
