package com.moloco.sdk.internal.services.bidtoken;

import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.login.LoginLogger;
import com.google.protobuf.InvalidProtocolBufferException;
import com.moloco.sdk.BidToken;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.publisher.MolocoAdError;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import java.net.UnknownHostException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes14.dex */
public final class c implements InterfaceC5125a {
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8945a;
    public final HttpClient b;
    public final j c;
    public final g d;
    public final String e;

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenApiImpl$fetchBidToken$2", f = "BidTokenApi.kt", i = {0, 0, 0, 1}, l = {80, 127}, m = "invokeSuspend", n = {"lastResult", "serverBidTokenApiTimer", "attempt", "lastResult"}, s = {"L$0", "L$3", "I$2", "L$0"})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.internal.x<k, com.moloco.sdk.internal.m>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8946a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public int f;
        public int g;
        public int h;
        public final /* synthetic */ MetricsRecorder j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MetricsRecorder metricsRecorder, Continuation<? super a> continuation) {
            super(2, continuation);
            this.j = metricsRecorder;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.internal.x<k, com.moloco.sdk.internal.m>> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(this.j, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00f6  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x01f7  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0243  */
        /* JADX WARN: Type inference failed for: r10v1, types: [T, com.moloco.sdk.internal.x, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v0, types: [T, com.moloco.sdk.internal.x$a] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x01ee -> B:30:0x01f0). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            int i;
            MetricsRecorder metricsRecorder;
            c cVar;
            int i2;
            Ref.ObjectRef objectRef2;
            Object objA;
            TimerEvent timerEventStartTimerEvent;
            int i3;
            ?? r10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.h;
            int i5 = 1;
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = new x.a(new com.moloco.sdk.internal.m("retry max parameter is 0", MolocoAdError.ErrorType.UNKNOWN.getErrorCode()));
                int iE = c.this.c.e();
                c cVar2 = c.this;
                objectRef = objectRef3;
                i = 0;
                metricsRecorder = this.j;
                cVar = cVar2;
                i2 = iE;
                if (i < i2) {
                }
            } else if (i4 == 1) {
                i = this.g;
                i3 = this.f;
                i2 = this.e;
                TimerEvent timerEvent = (TimerEvent) this.d;
                metricsRecorder = (MetricsRecorder) this.c;
                c cVar3 = (c) this.b;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.f8946a;
                ResultKt.throwOnFailure(obj);
                timerEventStartTimerEvent = timerEvent;
                cVar = cVar3;
                objectRef2 = objectRef4;
                objA = obj;
                r10 = (com.moloco.sdk.internal.x) objA;
                objectRef2.element = r10;
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, cVar.e, "Received bidtoken fetch result: " + ((Object) r10), null, false, 12, null);
                if (r10 instanceof x.a) {
                }
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = this.f;
                int i7 = this.e;
                MetricsRecorder metricsRecorder2 = (MetricsRecorder) this.c;
                cVar = (c) this.b;
                Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.f8946a;
                ResultKt.throwOnFailure(obj);
                i2 = i7;
                objectRef = objectRef5;
                metricsRecorder = metricsRecorder2;
                int i8 = 1;
                char c = 2;
                i = i6 + 1;
                i5 = i8;
                if (i < i2) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, cVar.e, "Fetching bidtoken, attempt #" + i, null, false, 12, null);
                    timerEventStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f8645n.c());
                    this.f8946a = objectRef;
                    this.b = cVar;
                    this.c = metricsRecorder;
                    this.d = timerEventStartTimerEvent;
                    this.e = i2;
                    this.f = i;
                    this.g = i;
                    this.h = i5;
                    objA = cVar.a(d.f8948a, this);
                    if (objA != coroutine_suspended) {
                        objectRef2 = objectRef;
                        i3 = i;
                        r10 = (com.moloco.sdk.internal.x) objA;
                        objectRef2.element = r10;
                        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                        MolocoLogger.info$default(molocoLogger2, cVar.e, "Received bidtoken fetch result: " + ((Object) r10), null, false, 12, null);
                        if (r10 instanceof x.a) {
                            int i9 = i;
                            if (!(r10 instanceof x.b)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
                            TimerEvent timerEventWithTag = timerEventStartTimerEvent.withTag(dVar.c(), "success");
                            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f;
                            metricsRecorder.recordTimerEvent(timerEventWithTag.withTag(dVar2.c(), String.valueOf(i9)));
                            metricsRecorder.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.w.c()).withTag(dVar.c(), "success").withTag(dVar2.c(), String.valueOf(i9)));
                            return r10;
                        }
                        int iB = ((com.moloco.sdk.internal.m) ((x.a) r10).a()).b();
                        com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.d;
                        i8 = i5;
                        TimerEvent timerEventWithTag2 = timerEventStartTimerEvent.withTag(dVar3.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                        com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.b;
                        int i10 = i;
                        TimerEvent timerEventWithTag3 = timerEventWithTag2.withTag(dVar4.c(), String.valueOf(iB));
                        com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.f;
                        metricsRecorder.recordTimerEvent(timerEventWithTag3.withTag(dVar5.c(), String.valueOf(i10)));
                        metricsRecorder.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.w.c()).withTag(dVar3.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar4.c(), String.valueOf(iB)).withTag(dVar5.c(), String.valueOf(i10)));
                        if (400 <= iB && iB < 500 && iB != 429) {
                            MolocoLogger.info$default(molocoLogger2, cVar.e, "Received 4xx error: " + iB, null, false, 12, null);
                            return r10;
                        }
                        MolocoLogger.info$default(molocoLogger2, cVar.e, "Received non-4xx or " + iB + " error: " + iB, null, false, 12, null);
                        long jD = cVar.c.d() * ((long) (i10 + 1));
                        MolocoLogger.info$default(molocoLogger2, cVar.e, "Retrying after delay: " + jD, null, false, 12, null);
                        this.f8946a = objectRef2;
                        this.b = cVar;
                        this.c = metricsRecorder;
                        this.d = null;
                        this.e = i2;
                        this.f = i3;
                        c = 2;
                        this.h = 2;
                        if (DelayKt.delay(jD, this) != coroutine_suspended) {
                            i6 = i3;
                            objectRef = objectRef2;
                            i = i6 + 1;
                            i5 = i8;
                            if (i < i2) {
                                return objectRef.element;
                            }
                        }
                    }
                    return coroutine_suspended;
                }
            }
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenApiImpl", f = "BidTokenApi.kt", i = {0}, l = {LossReason.LOSS_REASON_CREATIVE_FILTERED_CREATIVE_ATTRIBUTE_EXCLUSIONS_VALUE, LossReason.LOSS_REASON_CREATIVE_FILTERED_AD_TYPE_EXCLUSIONS_VALUE}, m = "fetchBidTokenWork", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8947a;
        public /* synthetic */ Object b;
        public int d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return c.this.a((String) null, this);
        }
    }

    public c(String sdkVersion, HttpClient httpClient, j httpRequestInfo, g deviceRequestInfo) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(httpRequestInfo, "httpRequestInfo");
        Intrinsics.checkNotNullParameter(deviceRequestInfo, "deviceRequestInfo");
        this.f8945a = sdkVersion;
        this.b = httpClient;
        this.c = httpRequestInfo;
        this.d = deviceRequestInfo;
        this.e = "BidTokenApi";
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.InterfaceC5125a
    public Object a(MetricsRecorder metricsRecorder, Continuation<? super com.moloco.sdk.internal.x<k, com.moloco.sdk.internal.m>> continuation) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new a(metricsRecorder, null), continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0106, code lost:
    
        if (r11 == r1) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Continuation<? super com.moloco.sdk.internal.x<k, com.moloco.sdk.internal.m>> continuation) {
        b bVar;
        Exception exc;
        c cVar;
        UnknownHostException unknownHostException;
        HttpRequestTimeoutException httpRequestTimeoutException;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        KType kTypeTypeOf3;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objExecute = bVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objExecute);
                try {
                    HttpClient httpClient = this.b;
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
                    HttpRequestKt.url(httpRequestBuilder, str);
                    HttpRequestKt.headers(httpRequestBuilder, new Function1() { // from class: com.moloco.sdk.internal.services.bidtoken.c$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return c.a(this.f$0, (HeadersBuilder) obj);
                        }
                    });
                    HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getProtoBuf());
                    byte[] bArrA = a();
                    if (bArrA == null) {
                        httpRequestBuilder.setBody(NullBody.INSTANCE);
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(byte[].class);
                        try {
                            kTypeTypeOf2 = Reflection.typeOf(byte[].class);
                        } catch (Throwable unused) {
                            kTypeTypeOf2 = null;
                        }
                        httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kTypeTypeOf2));
                    } else if (bArrA instanceof OutgoingContent) {
                        httpRequestBuilder.setBody(bArrA);
                        httpRequestBuilder.setBodyType(null);
                    } else {
                        httpRequestBuilder.setBody(bArrA);
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(byte[].class);
                        try {
                            kTypeTypeOf = Reflection.typeOf(byte[].class);
                        } catch (Throwable unused2) {
                            kTypeTypeOf = null;
                        }
                        httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kTypeTypeOf));
                    }
                    com.moloco.sdk.xenoss.sdkdevkit.android.core.a.a(httpRequestBuilder, this.c.f());
                    httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                    bVar.f8947a = this;
                    bVar.d = 1;
                    objExecute = httpStatement.execute(bVar);
                    if (objExecute != coroutine_suspended) {
                        cVar = this;
                    }
                    return coroutine_suspended;
                } catch (HttpRequestTimeoutException e) {
                    httpRequestTimeoutException = e;
                    cVar = this;
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, cVar.e, "Request timeout exception", httpRequestTimeoutException, false, 8, null);
                    return new x.a(new com.moloco.sdk.internal.m("bidtoken request failed due to timeout", EnumC5126b.c.c()));
                } catch (UnknownHostException e2) {
                    unknownHostException = e2;
                    cVar = this;
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, cVar.e, "Unknown Host Request exception", unknownHostException, false, 8, null);
                    return new x.a(new com.moloco.sdk.internal.m("bidtoken request failed due to not being able to connect to host", EnumC5126b.d.c()));
                } catch (Exception e3) {
                    exc = e3;
                    cVar = this;
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, cVar.e, "Bid Token API Request exception", exc, false, 8, null);
                    return new x.a(new com.moloco.sdk.internal.m("bidtoken request failed due to unknown exception", EnumC5126b.b.c()));
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecute);
                if (objExecute != null) {
                    BidToken.BidTokenResponseV3 from = BidToken.BidTokenResponseV3.parseFrom((byte[]) objExecute);
                    String bidToken = from.getBidToken();
                    Intrinsics.checkNotNullExpressionValue(bidToken, "getBidToken(...)");
                    String pk = from.getPk();
                    Intrinsics.checkNotNullExpressionValue(pk, "getPk(...)");
                    Intrinsics.checkNotNull(from);
                    return new x.b(new k(bidToken, pk, e.a(from)));
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
            }
            cVar = (c) bVar.f8947a;
            try {
                ResultKt.throwOnFailure(objExecute);
            } catch (HttpRequestTimeoutException e4) {
                httpRequestTimeoutException = e4;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, cVar.e, "Request timeout exception", httpRequestTimeoutException, false, 8, null);
                return new x.a(new com.moloco.sdk.internal.m("bidtoken request failed due to timeout", EnumC5126b.c.c()));
            } catch (UnknownHostException e5) {
                unknownHostException = e5;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, cVar.e, "Unknown Host Request exception", unknownHostException, false, 8, null);
                return new x.a(new com.moloco.sdk.internal.m("bidtoken request failed due to not being able to connect to host", EnumC5126b.d.c()));
            } catch (Exception e6) {
                exc = e6;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, cVar.e, "Bid Token API Request exception", exc, false, 8, null);
                return new x.a(new com.moloco.sdk.internal.m("bidtoken request failed due to unknown exception", EnumC5126b.b.c()));
            }
            HttpResponse httpResponse = (HttpResponse) objExecute;
            if (Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.INSTANCE.getOK())) {
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(byte[].class);
                try {
                    kTypeTypeOf3 = Reflection.typeOf(byte[].class);
                } catch (Throwable unused3) {
                    kTypeTypeOf3 = null;
                }
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass3, kTypeTypeOf3);
                bVar.f8947a = null;
                bVar.d = 2;
                objExecute = call.bodyNullable(typeInfo, bVar);
            } else {
                return new x.a(new com.moloco.sdk.internal.m("bidtoken request failed", httpResponse.getStatus().getValue()));
            }
        } catch (InvalidProtocolBufferException e7) {
            return new x.a(new com.moloco.sdk.internal.m("Bidtoken parsing failed. Reason: " + e7, HttpStatusCode.INSTANCE.getBadRequest().getValue()));
        }
    }

    public static final Unit a(c cVar, HeadersBuilder headers) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        com.moloco.sdk.internal.n.a(headers, cVar.f8945a, cVar.d.j(), null, 4, null);
        return Unit.INSTANCE;
    }

    public final byte[] a() {
        byte[] byteArray = BidToken.BidTokenRequestV3.newBuilder().build().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
