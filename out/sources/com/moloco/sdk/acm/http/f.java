package com.moloco.sdk.acm.http;

import com.moloco.sdk.MetricsRequest;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: classes14.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpClient f8608a;
    public final String b;
    public final String c;

    @DebugMetadata(c = "com.moloco.sdk.acm.http.PostMetricsRequestImpl", f = "PostMetricsRequest.kt", i = {}, l = {54}, m = "execute-0E7RQCE", n = {}, s = {})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f8609a;
        public int c;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f8609a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = f.this.a(null, null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.acm.http.PostMetricsRequestImpl", f = "PostMetricsRequest.kt", i = {0, 1, 1}, l = {145, EACTags.HISTORICAL_BYTES}, m = "makeMetricsRequest-BWLJW6A", n = {"this", "this", "responseStatus"}, s = {"L$0", "L$0", "L$1"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8610a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            Object objA = f.this.a(0L, null, null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    public f(HttpClient httpClient, String apiUrl) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        this.f8608a = httpClient;
        this.b = apiUrl;
        this.c = "PostMetricsRequest";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.acm.http.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(d dVar, Function1<? super HeadersBuilder, Unit> function1, Continuation<? super Result<String>> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        a aVar2 = aVar;
        Object obj = aVar2.f8609a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        aVar2.c = 1;
        Object objA = a(5000L, dVar, function1, aVar2);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0103 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:13:0x0039, B:49:0x00f5, B:51:0x0103, B:52:0x0121), top: B:59:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0121 A[Catch: Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:13:0x0039, B:49:0x00f5, B:51:0x0103, B:52:0x0121), top: B:59:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(final long j, d dVar, Function1<? super HeadersBuilder, Unit> function1, Continuation<? super Result<String>> continuation) {
        b bVar;
        f fVar;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        f fVar2;
        HttpStatusCode httpStatusCode;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objExecute = bVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            try {
                HttpClient httpClient = this.f8608a;
                String str = this.b;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
                HttpRequestKt.url(httpRequestBuilder, str);
                HttpTimeoutKt.timeout(httpRequestBuilder, new Function1() { // from class: com.moloco.sdk.acm.http.f$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return f.a(j, (HttpTimeoutConfig) obj);
                    }
                });
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getProtoBuf());
                HttpRequestKt.headers(httpRequestBuilder, function1);
                byte[] bArrA = a(dVar);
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
                httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                bVar.f8610a = this;
                bVar.e = 1;
                objExecute = httpStatement.execute(bVar);
                if (objExecute != coroutine_suspended) {
                    fVar = this;
                }
                return coroutine_suspended;
            } catch (Exception e) {
                e = e;
                fVar = this;
                fVar2 = fVar;
                Exception exc = e;
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f8620a, fVar2.c, "Post Metrics Request Exception", exc, false, 8, null);
                Result.Companion companion = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(exc));
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpStatusCode = (HttpStatusCode) bVar.b;
            fVar2 = (f) bVar.f8610a;
            try {
                ResultKt.throwOnFailure(objExecute);
                String str2 = (String) objExecute;
                if (!Intrinsics.areEqual(httpStatusCode, HttpStatusCode.INSTANCE.getOK())) {
                    com.moloco.sdk.acm.services.e.b(com.moloco.sdk.acm.services.e.f8620a, fVar2.c, "Post Metrics Request Success: " + str2, false, 4, null);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m15024constructorimpl(str2);
                }
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f8620a, fVar2.c, "Post Metrics Request Error: " + str2, null, false, 12, null);
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(new Exception("PostMetricsRequest Error: " + httpStatusCode)));
            } catch (Exception e2) {
                e = e2;
                Exception exc2 = e;
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f8620a, fVar2.c, "Post Metrics Request Exception", exc2, false, 8, null);
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(exc2));
            }
        }
        fVar = (f) bVar.f8610a;
        try {
            ResultKt.throwOnFailure(objExecute);
        } catch (Exception e3) {
            e = e3;
            fVar2 = fVar;
            Exception exc22 = e;
            com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f8620a, fVar2.c, "Post Metrics Request Exception", exc22, false, 8, null);
            Result.Companion companion42 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(exc22));
        }
        HttpResponse httpResponse = (HttpResponse) objExecute;
        HttpStatusCode status = httpResponse.getStatus();
        bVar.f8610a = fVar;
        bVar.b = status;
        bVar.e = 2;
        objExecute = HttpResponseKt.bodyAsText$default(httpResponse, null, bVar, 1, null);
        if (objExecute != coroutine_suspended) {
            fVar2 = fVar;
            httpStatusCode = status;
            String str22 = (String) objExecute;
            if (!Intrinsics.areEqual(httpStatusCode, HttpStatusCode.INSTANCE.getOK())) {
            }
        }
        return coroutine_suspended;
    }

    public static final Unit a(long j, HttpTimeoutConfig timeout) {
        Intrinsics.checkNotNullParameter(timeout, "$this$timeout");
        timeout.setRequestTimeoutMillis(Long.valueOf(j));
        return Unit.INSTANCE;
    }

    public final byte[] a(d dVar) {
        MetricsRequest.PostMetricsRequest postMetricsRequestBuild = MetricsRequest.PostMetricsRequest.newBuilder().addAllCounts(dVar.a()).addAllDurations(dVar.b()).build();
        Intrinsics.checkNotNullExpressionValue(postMetricsRequestBuild, "build(...)");
        byte[] byteArray = postMetricsRequestBuild.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
