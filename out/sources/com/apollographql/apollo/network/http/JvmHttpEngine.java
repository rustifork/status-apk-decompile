package com.apollographql.apollo.network.http;

import com.apollographql.apollo.api.http.HttpBody;
import com.apollographql.apollo.api.http.HttpHeader;
import com.apollographql.apollo.api.http.HttpMethod;
import com.apollographql.apollo.api.http.HttpRequest;
import com.apollographql.apollo.api.http.HttpResponse;
import com.apollographql.apollo.api.http.UploadsHttpBody;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.apollographql.apollo.network.OkHttpExtensionsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;

/* JADX INFO: compiled from: DefaultHttpEngine.jvm.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\rJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/apollographql/apollo/network/http/JvmHttpEngine;", "Lcom/apollographql/apollo/network/http/HttpEngine;", "httpCallFactory", "Lkotlin/Function0;", "Lokhttp3/Call$Factory;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "(Lokhttp3/Call$Factory;)V", "timeoutMillis", "", "(J)V", "connectTimeoutMillis", "readTimeoutMillis", "(JJ)V", "callFactory", "getCallFactory", "()Lokhttp3/Call$Factory;", "callFactory$delegate", "Lkotlin/Lazy;", "execute", "Lcom/apollographql/apollo/api/http/HttpResponse;", "request", "Lcom/apollographql/apollo/api/http/HttpRequest;", "(Lcom/apollographql/apollo/api/http/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "", "Companion", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class JvmHttpEngine implements HttpEngine {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: callFactory$delegate, reason: from kotlin metadata */
    private final Lazy callFactory;
    private final Function0<Call.Factory> httpCallFactory;

    /* JADX INFO: renamed from: com.apollographql.apollo.network.http.JvmHttpEngine$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultHttpEngine.jvm.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.network.http.JvmHttpEngine", f = "DefaultHttpEngine.jvm.kt", i = {}, l = {53}, m = "execute", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JvmHttpEngine.this.execute(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Call.Factory _init_$lambda$1(Call.Factory factory) {
        return factory;
    }

    @Override // com.apollographql.apollo.network.http.HttpEngine, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JvmHttpEngine(Function0<? extends Call.Factory> httpCallFactory) {
        Intrinsics.checkNotNullParameter(httpCallFactory, "httpCallFactory");
        this.httpCallFactory = httpCallFactory;
        this.callFactory = LazyKt.lazy(new Function0() { // from class: com.apollographql.apollo.network.http.JvmHttpEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JvmHttpEngine.callFactory_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Call.Factory callFactory_delegate$lambda$0(JvmHttpEngine jvmHttpEngine) {
        return jvmHttpEngine.httpCallFactory.invoke();
    }

    private final Call.Factory getCallFactory() {
        return (Call.Factory) this.callFactory.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JvmHttpEngine(final Call.Factory httpCallFactory) {
        this((Function0<? extends Call.Factory>) new Function0() { // from class: com.apollographql.apollo.network.http.JvmHttpEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JvmHttpEngine._init_$lambda$1(httpCallFactory);
            }
        });
        Intrinsics.checkNotNullParameter(httpCallFactory, "httpCallFactory");
    }

    public JvmHttpEngine(long j) {
        this(j, j);
    }

    public JvmHttpEngine(long j, long j2) {
        this(OkHttpExtensionsKt.getDefaultOkHttpClientBuilder().connectTimeout(j, TimeUnit.MILLISECONDS).readTimeout(j2, TimeUnit.MILLISECONDS).build());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.apollographql.apollo.network.http.HttpEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(HttpRequest httpRequest, Continuation<? super HttpResponse> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        Companion companion;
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
            Companion companion2 = INSTANCE;
            Call.Factory callFactory = getCallFactory();
            Request okHttpRequest = companion2.toOkHttpRequest(httpRequest);
            anonymousClass1.L$0 = companion2;
            anonymousClass1.label = 1;
            Object objExecute = companion2.execute(callFactory, okHttpRequest, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objExecute;
            companion = companion2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (Companion) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return companion.toApolloHttpResponse((Response) obj);
    }

    /* JADX INFO: compiled from: DefaultHttpEngine.jvm.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006J\u001a\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000bJ\n\u0010\f\u001a\u00020\r*\u00020\b¨\u0006\u000e"}, d2 = {"Lcom/apollographql/apollo/network/http/JvmHttpEngine$Companion;", "", "<init>", "()V", "toOkHttpRequest", "Lokhttp3/Request;", "Lcom/apollographql/apollo/api/http/HttpRequest;", "execute", "Lokhttp3/Response;", "Lokhttp3/Call$Factory;", "request", "(Lokhttp3/Call$Factory;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toApolloHttpResponse", "Lcom/apollographql/apollo/api/http/HttpResponse;", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Request toOkHttpRequest(HttpRequest httpRequest) {
            Intrinsics.checkNotNullParameter(httpRequest, "<this>");
            Request.Builder builderHeaders = new Request.Builder().url(httpRequest.getUrl()).headers(OkHttpExtensionsKt.toOkHttpHeaders(httpRequest.getHeaders()));
            if (httpRequest.getMethod() == HttpMethod.Get) {
                builderHeaders.get();
            } else {
                final HttpBody body = httpRequest.getBody();
                if (body == null) {
                    throw new IllegalStateException("HTTP POST requires a request body".toString());
                }
                builderHeaders.post(new RequestBody() { // from class: com.apollographql.apollo.network.http.JvmHttpEngine$Companion$toOkHttpRequest$1$2
                    @Override // okhttp3.RequestBody
                    /* JADX INFO: renamed from: contentType */
                    public MediaType get$contentType() {
                        return MediaType.INSTANCE.get(body.getContentType());
                    }

                    @Override // okhttp3.RequestBody
                    public long contentLength() {
                        return body.getContentLength();
                    }

                    @Override // okhttp3.RequestBody
                    public boolean isOneShot() {
                        return body instanceof UploadsHttpBody;
                    }

                    @Override // okhttp3.RequestBody
                    public void writeTo(BufferedSink sink) {
                        Intrinsics.checkNotNullParameter(sink, "sink");
                        body.writeTo(sink);
                    }
                });
            }
            return builderHeaders.build();
        }

        public final HttpResponse toApolloHttpResponse(Response response) {
            Intrinsics.checkNotNullParameter(response, "<this>");
            HttpResponse.Builder builder = new HttpResponse.Builder(response.code());
            ResponseBody responseBodyBody = response.body();
            Intrinsics.checkNotNull(responseBodyBody);
            HttpResponse.Builder builderBody = builder.body(responseBodyBody.getSource());
            Headers headers = response.headers();
            IntRange intRangeUntil = RangesKt.until(0, headers.size());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                arrayList.add(new HttpHeader(headers.name(iNextInt), headers.value(iNextInt)));
            }
            return builderBody.addHeaders(arrayList).build();
        }

        public final Object execute(Call.Factory factory, Request request, Continuation<? super Response> continuation) throws IOException {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            final Call callNewCall = factory.newCall(request);
            cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.apollographql.apollo.network.http.JvmHttpEngine$Companion$execute$2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    callNewCall.cancel();
                }
            });
            Response responseExecute = null;
            try {
                responseExecute = callNewCall.execute();
                e = null;
            } catch (IOException e) {
                e = e;
            }
            if (e != null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl2.resumeWith(Result.m15024constructorimpl(ResultKt.createFailure(new ApolloNetworkException("Failed to execute GraphQL http network request", e))));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                Intrinsics.checkNotNull(responseExecute);
                cancellableContinuationImpl2.resumeWith(Result.m15024constructorimpl(responseExecute));
            }
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }
    }
}
