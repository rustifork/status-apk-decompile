package com.apollographql.apollo.network.http;

import com.apollographql.apollo.ApolloCall;
import com.apollographql.apollo.ApolloClient;
import com.apollographql.apollo.api.Adapters;
import com.apollographql.apollo.api.CustomScalarAdapters;
import com.apollographql.apollo.api.Operation;
import com.apollographql.apollo.api.http.HttpBody;
import com.apollographql.apollo.api.http.HttpHeader;
import com.apollographql.apollo.api.http.HttpHeaders;
import com.apollographql.apollo.api.http.HttpMethod;
import com.apollographql.apollo.api.http.HttpRequest;
import com.apollographql.apollo.api.http.HttpResponse;
import com.apollographql.apollo.api.json.BufferedSinkJsonWriter;
import com.apollographql.apollo.api.json.BufferedSourceJsonReader;
import com.apollographql.apollo.api.json.JsonReader;
import com.apollographql.apollo.exception.ApolloException;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.apollographql.apollo.exception.DefaultApolloException;
import com.apollographql.apollo.exception.JsonDataException;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: BatchingHttpInterceptor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 %2\u00020\u0001:\u0002$%B'\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020 H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/apollographql/apollo/network/http/BatchingHttpInterceptor;", "Lcom/apollographql/apollo/network/http/HttpInterceptor;", "batchIntervalMillis", "", "maxBatchSize", "", "exposeErrorBody", "", "<init>", "(JIZ)V", "startMark", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "J", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "disposed", "interceptorChain", "Lcom/apollographql/apollo/network/http/HttpInterceptorChain;", "pendingRequests", "", "Lcom/apollographql/apollo/network/http/BatchingHttpInterceptor$PendingRequest;", "intercept", "Lcom/apollographql/apollo/api/http/HttpResponse;", "request", "Lcom/apollographql/apollo/api/http/HttpRequest;", "chain", "(Lcom/apollographql/apollo/api/http/HttpRequest;Lcom/apollographql/apollo/network/http/HttpInterceptorChain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executePendingRequests", "", "needLock", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispose", "PendingRequest", "Companion", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BatchingHttpInterceptor implements HttpInterceptor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long batchIntervalMillis;
    private final CoroutineDispatcher dispatcher;
    private boolean disposed;
    private final boolean exposeErrorBody;
    private HttpInterceptorChain interceptorChain;
    private final int maxBatchSize;
    private final Mutex mutex;
    private final List<PendingRequest> pendingRequests;
    private final CoroutineScope scope;
    private final long startMark;

    /* JADX INFO: renamed from: com.apollographql.apollo.network.http.BatchingHttpInterceptor$executePendingRequests$1, reason: invalid class name */
    /* JADX INFO: compiled from: BatchingHttpInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.network.http.BatchingHttpInterceptor", f = "BatchingHttpInterceptor.kt", i = {0, 1, 1, 1}, l = {284, 182}, m = "executePendingRequests", n = {"$this$withLock_u24default$iv", "pending", "exception", "responseHeader"}, s = {"L$0", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BatchingHttpInterceptor.this.executePendingRequests(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apollographql.apollo.network.http.BatchingHttpInterceptor$intercept$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BatchingHttpInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.network.http.BatchingHttpInterceptor", f = "BatchingHttpInterceptor.kt", i = {1, 1, 2, 2, 2}, l = {96, MBSupportMuteAdType.INTERSTITIAL_VIDEO, 109, 121}, m = "intercept", n = {"pendingRequest", "$this$withLock_u24default$iv", "pendingRequest", "$this$withLock_u24default$iv", "batchFull"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0"})
    static final class C23881 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C23881(Continuation<? super C23881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BatchingHttpInterceptor.this.intercept(null, null, this);
        }
    }

    public BatchingHttpInterceptor() {
        this(0L, 0, false, 7, null);
    }

    public BatchingHttpInterceptor(long j) {
        this(j, 0, false, 6, null);
    }

    public BatchingHttpInterceptor(long j, int i) {
        this(j, i, false, 4, null);
    }

    @JvmStatic
    public static final <D extends Operation.Data> void configureApolloCall(ApolloCall<D> apolloCall, boolean z) {
        INSTANCE.configureApolloCall(apolloCall, z);
    }

    @JvmStatic
    public static final void configureApolloClientBuilder(ApolloClient.Builder builder, boolean z) {
        INSTANCE.configureApolloClientBuilder(builder, z);
    }

    public BatchingHttpInterceptor(long j, int i, boolean z) {
        this.batchIntervalMillis = j;
        this.maxBatchSize = i;
        this.exposeErrorBody = z;
        this.startMark = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
        CoroutineDispatcher coroutineDispatcherLimitedParallelism$default = CoroutineDispatcher.limitedParallelism$default(Dispatchers.getDefault(), 1, null, 2, null);
        this.dispatcher = coroutineDispatcherLimitedParallelism$default;
        this.scope = CoroutineScopeKt.CoroutineScope(coroutineDispatcherLimitedParallelism$default);
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.pendingRequests = new ArrayList();
    }

    public /* synthetic */ BatchingHttpInterceptor(long j, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 10L : j, (i2 & 2) != 0 ? 10 : i, (i2 & 4) != 0 ? false : z);
    }

    /* JADX INFO: compiled from: BatchingHttpInterceptor.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apollographql/apollo/network/http/BatchingHttpInterceptor$PendingRequest;", "", "request", "Lcom/apollographql/apollo/api/http/HttpRequest;", "<init>", "(Lcom/apollographql/apollo/api/http/HttpRequest;)V", "getRequest", "()Lcom/apollographql/apollo/api/http/HttpRequest;", "deferred", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/apollographql/apollo/api/http/HttpResponse;", "getDeferred", "()Lkotlinx/coroutines/CompletableDeferred;", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PendingRequest {
        private final CompletableDeferred<HttpResponse> deferred;
        private final HttpRequest request;

        public PendingRequest(HttpRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
            this.deferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        }

        public final HttpRequest getRequest() {
            return this.request;
        }

        public final CompletableDeferred<HttpResponse> getDeferred() {
            return this.deferred;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fe A[PHI: r0 r2 r6
      0x00fe: PHI (r0v16 int) = (r0v14 int), (r0v14 int), (r0v22 int) binds: [B:49:0x00ed, B:51:0x00fb, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r2v5 ??) = (r2v4 ??), (r2v4 ??), (r2v9 ??) binds: [B:49:0x00ed, B:51:0x00fb, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r6v3 com.apollographql.apollo.network.http.BatchingHttpInterceptor$PendingRequest) = 
      (r6v2 com.apollographql.apollo.network.http.BatchingHttpInterceptor$PendingRequest)
      (r6v2 com.apollographql.apollo.network.http.BatchingHttpInterceptor$PendingRequest)
      (r6v5 com.apollographql.apollo.network.http.BatchingHttpInterceptor$PendingRequest)
     binds: [B:49:0x00ed, B:51:0x00fb, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.apollographql.apollo.network.http.BatchingHttpInterceptor] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.apollographql.apollo.network.http.HttpInterceptorChain] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // com.apollographql.apollo.network.http.HttpInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object intercept(HttpRequest httpRequest, HttpInterceptorChain httpInterceptorChain, Continuation<? super HttpResponse> continuation) throws Throwable {
        C23881 c23881;
        PendingRequest pendingRequest;
        Mutex mutex;
        PendingRequest pendingRequest2;
        int i;
        ?? r2 = httpInterceptorChain;
        if (continuation instanceof C23881) {
            c23881 = (C23881) continuation;
            if ((c23881.label & Integer.MIN_VALUE) != 0) {
                c23881.label -= Integer.MIN_VALUE;
            } else {
                c23881 = new C23881(continuation);
            }
        }
        Object obj = c23881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c23881.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                String strValueOf = HttpHeaders.valueOf(httpRequest.getHeaders(), "X-APOLLO-CAN-BE-BATCHED");
                if (!(strValueOf != null ? Boolean.parseBoolean(strValueOf) : true)) {
                    HttpRequest.Builder builderNewBuilder$default = HttpRequest.newBuilder$default(httpRequest, null, null, 3, null);
                    List<HttpHeader> headers = httpRequest.getHeaders();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : headers) {
                        if (!Intrinsics.areEqual(((HttpHeader) obj2).getName(), "X-APOLLO-CAN-BE-BATCHED")) {
                            arrayList.add(obj2);
                        }
                    }
                    HttpRequest httpRequestBuild = builderNewBuilder$default.addHeaders(arrayList).build();
                    c23881.label = 1;
                    Object objProceed = r2.proceed(httpRequestBuild, c23881);
                    if (objProceed != coroutine_suspended) {
                        return objProceed;
                    }
                } else {
                    this.interceptorChain = r2;
                    pendingRequest = new PendingRequest(httpRequest);
                    mutex = this.mutex;
                    c23881.L$0 = pendingRequest;
                    c23881.L$1 = mutex;
                    c23881.label = 2;
                    if (mutex.lock(null, c23881) != coroutine_suspended) {
                    }
                }
            }
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                i = c23881.I$0;
                r2 = (Mutex) c23881.L$1;
                pendingRequest2 = (PendingRequest) c23881.L$0;
                ResultKt.throwOnFailure(obj);
                if (!(i != 0)) {
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(null), 3, null);
                }
                CompletableDeferred<HttpResponse> deferred = pendingRequest2.getDeferred();
                c23881.L$0 = null;
                c23881.L$1 = null;
                c23881.label = 4;
                Object objAwait = deferred.await(c23881);
                return objAwait != coroutine_suspended ? coroutine_suspended : objAwait;
            }
            mutex = (Mutex) c23881.L$1;
            pendingRequest = (PendingRequest) c23881.L$0;
            ResultKt.throwOnFailure(obj);
            pendingRequest2 = pendingRequest;
            r2 = mutex;
            this.pendingRequests.add(pendingRequest2);
            i = this.pendingRequests.size() >= this.maxBatchSize ? 1 : 0;
            if (i != 0) {
                c23881.L$0 = pendingRequest2;
                c23881.L$1 = r2;
                c23881.I$0 = i;
                c23881.label = 3;
                if (executePendingRequests(false, c23881) != coroutine_suspended) {
                    if (!(i != 0)) {
                    }
                    CompletableDeferred<HttpResponse> deferred2 = pendingRequest2.getDeferred();
                    c23881.L$0 = null;
                    c23881.L$1 = null;
                    c23881.label = 4;
                    Object objAwait2 = deferred2.await(c23881);
                    if (objAwait2 != coroutine_suspended) {
                    }
                }
            }
        } finally {
            r2.unlock(null);
        }
    }

    /* JADX INFO: renamed from: com.apollographql.apollo.network.http.BatchingHttpInterceptor$intercept$3, reason: invalid class name */
    /* JADX INFO: compiled from: BatchingHttpInterceptor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.network.http.BatchingHttpInterceptor$intercept$3", f = "BatchingHttpInterceptor.kt", i = {}, l = {116, 117}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BatchingHttpInterceptor.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (r10.this$0.executePendingRequests(true, r10) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay((BatchingHttpInterceptor.this.batchIntervalMillis - (Duration.m16402getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m16511elapsedNowUwyO8pc(BatchingHttpInterceptor.this.startMark)) % BatchingHttpInterceptor.this.batchIntervalMillis)) - 1, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r4.lock(null, r2) == r3) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b0 A[Catch: Exception -> 0x0043, TryCatch #5 {Exception -> 0x0043, blocks: (B:13:0x003e, B:64:0x01a7, B:68:0x01b3, B:70:0x01b9, B:87:0x020f, B:89:0x0213, B:91:0x0220, B:92:0x0231, B:94:0x0237, B:96:0x023d, B:97:0x025b, B:98:0x0262, B:99:0x0263, B:100:0x0268, B:101:0x029a, B:102:0x029b, B:103:0x02a2, B:104:0x02a3, B:84:0x0208, B:105:0x02a4, B:106:0x02ab, B:107:0x02ac, B:109:0x02b0, B:111:0x02b6, B:114:0x02c0, B:115:0x02ef, B:113:0x02bb, B:71:0x01c7, B:77:0x01e4, B:78:0x0200, B:81:0x0203), top: B:152:0x003e, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02bb A[Catch: Exception -> 0x0043, TryCatch #5 {Exception -> 0x0043, blocks: (B:13:0x003e, B:64:0x01a7, B:68:0x01b3, B:70:0x01b9, B:87:0x020f, B:89:0x0213, B:91:0x0220, B:92:0x0231, B:94:0x0237, B:96:0x023d, B:97:0x025b, B:98:0x0262, B:99:0x0263, B:100:0x0268, B:101:0x029a, B:102:0x029b, B:103:0x02a2, B:104:0x02a3, B:84:0x0208, B:105:0x02a4, B:106:0x02ab, B:107:0x02ac, B:109:0x02b0, B:111:0x02b6, B:114:0x02c0, B:115:0x02ef, B:113:0x02bb, B:71:0x01c7, B:77:0x01e4, B:78:0x0200, B:81:0x0203), top: B:152:0x003e, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v13, types: [T, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executePendingRequests(boolean z, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        List list;
        Mutex mutex;
        List list2;
        List list3;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        HttpResponse httpResponse;
        int statusCode;
        BufferedSource body;
        Throwable th;
        Object objFromJson;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objProceed = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        ArrayList arrayList = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objProceed);
                if (z) {
                    mutex = this.mutex;
                    anonymousClass1.L$0 = mutex;
                    anonymousClass1.label = 1;
                } else {
                    list = CollectionsKt.toList(this.pendingRequests);
                    this.pendingRequests.clear();
                    list2 = list;
                    if (!list2.isEmpty()) {
                        return Unit.INSTANCE;
                    }
                    HttpRequest request = ((PendingRequest) CollectionsKt.first(list2)).getRequest();
                    List list4 = list2;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    Iterator it = list4.iterator();
                    while (it.hasNext()) {
                        HttpBody body2 = ((PendingRequest) it.next()).getRequest().getBody();
                        if (body2 == null) {
                            throw new IllegalStateException("empty body while batching queries".toString());
                        }
                        arrayList2.add(body2);
                    }
                    final ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(((PendingRequest) it2.next()).getRequest().getHeaders());
                    }
                    Iterator it3 = arrayList4.iterator();
                    if (!it3.hasNext()) {
                        throw new UnsupportedOperationException("Empty collection can't be reduced.");
                    }
                    Object next = it3.next();
                    while (it3.hasNext()) {
                        next = CollectionsKt.toList(CollectionsKt.intersect((List) next, CollectionsKt.toSet((List) it3.next())));
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : (Iterable) next) {
                        if (!Intrinsics.areEqual(((HttpHeader) obj).getName(), "X-APOLLO-CAN-BE-BATCHED")) {
                            arrayList5.add(obj);
                        }
                    }
                    HttpRequest httpRequestBuild = new HttpRequest.Builder(HttpMethod.Post, request.getUrl()).body(new HttpBody() { // from class: com.apollographql.apollo.network.http.BatchingHttpInterceptor$executePendingRequests$body$1
                        private final String contentType = "application/json";
                        private final long contentLength = -1;

                        @Override // com.apollographql.apollo.api.http.HttpBody
                        public String getContentType() {
                            return this.contentType;
                        }

                        @Override // com.apollographql.apollo.api.http.HttpBody
                        public long getContentLength() {
                            return this.contentLength;
                        }

                        @Override // com.apollographql.apollo.api.http.HttpBody
                        public void writeTo(BufferedSink bufferedSink) throws IOException {
                            Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
                            BufferedSinkJsonWriter bufferedSinkJsonWriter = new BufferedSinkJsonWriter(bufferedSink, null, 2, null);
                            List<HttpBody> list5 = arrayList3;
                            bufferedSinkJsonWriter.beginArray();
                            BufferedSinkJsonWriter bufferedSinkJsonWriter2 = bufferedSinkJsonWriter;
                            for (HttpBody httpBody : list5) {
                                Buffer buffer = new Buffer();
                                httpBody.writeTo(buffer);
                                bufferedSinkJsonWriter2.jsonValue(buffer.readUtf8());
                            }
                            bufferedSinkJsonWriter.endArray();
                        }
                    }).headers(arrayList5).build();
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                    objectRef4.element = CollectionsKt.emptyList();
                    try {
                        HttpInterceptorChain httpInterceptorChain = this.interceptorChain;
                        Intrinsics.checkNotNull(httpInterceptorChain);
                        anonymousClass1.L$0 = list2;
                        anonymousClass1.L$1 = objectRef3;
                        anonymousClass1.L$2 = objectRef4;
                        anonymousClass1.label = 2;
                        objProceed = httpInterceptorChain.proceed(httpRequestBuild, anonymousClass1);
                        if (objProceed != coroutine_suspended) {
                            list3 = list2;
                            objectRef = objectRef3;
                            objectRef2 = objectRef4;
                            httpResponse = (HttpResponse) objProceed;
                            statusCode = httpResponse.getStatusCode();
                            if (200 <= statusCode) {
                            }
                            if (!this.exposeErrorBody) {
                            }
                            throw new ApolloHttpException(httpResponse.getStatusCode(), httpResponse.getHeaders(), body, "HTTP error " + httpResponse.getStatusCode() + " while executing batched query", null, 16, null);
                        }
                        return coroutine_suspended;
                    } catch (Exception e) {
                        e = e;
                        list3 = list2;
                        objectRef = objectRef3;
                        objectRef2 = objectRef4;
                        objectRef.element = !(e instanceof ApolloException) ? (ApolloException) e : new DefaultApolloException("batched query failed with exception", e);
                    }
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef2 = (Ref.ObjectRef) anonymousClass1.L$2;
                    objectRef = (Ref.ObjectRef) anonymousClass1.L$1;
                    list3 = (List) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objProceed);
                        httpResponse = (HttpResponse) objProceed;
                        statusCode = httpResponse.getStatusCode();
                    } catch (Exception e2) {
                        e = e2;
                        objectRef.element = !(e instanceof ApolloException) ? (ApolloException) e : new DefaultApolloException("batched query failed with exception", e);
                    }
                    if (200 <= statusCode || statusCode >= 300) {
                        if (!this.exposeErrorBody) {
                            body = httpResponse.getBody();
                        } else {
                            BufferedSource body3 = httpResponse.getBody();
                            if (body3 != null) {
                                body3.close();
                            }
                            body = null;
                        }
                        throw new ApolloHttpException(httpResponse.getStatusCode(), httpResponse.getHeaders(), body, "HTTP error " + httpResponse.getStatusCode() + " while executing batched query", null, 16, null);
                    }
                    BufferedSource body4 = httpResponse.getBody();
                    if (body4 == null) {
                        throw new DefaultApolloException("null body when executing batched query", null, 2, null);
                    }
                    objectRef2.element = httpResponse.getHeaders();
                    BufferedSourceJsonReader bufferedSourceJsonReader = new BufferedSourceJsonReader(body4);
                    try {
                        BufferedSourceJsonReader bufferedSourceJsonReader2 = bufferedSourceJsonReader;
                        objFromJson = Adapters.AnyAdapter.fromJson(bufferedSourceJsonReader2, CustomScalarAdapters.Empty);
                        if (bufferedSourceJsonReader2.getPeekedToken() != JsonReader.Token.END_DOCUMENT) {
                            throw new JsonDataException("Expected END_DOCUMENT but was " + bufferedSourceJsonReader2.getPeekedToken());
                        }
                        try {
                            bufferedSourceJsonReader.close();
                            th = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        try {
                            bufferedSourceJsonReader.close();
                        } catch (Throwable th4) {
                            ExceptionsKt.addSuppressed(th3, th4);
                        }
                        th = th3;
                        objFromJson = null;
                    }
                    if (th == null) {
                        if (!(objFromJson instanceof List)) {
                            throw new DefaultApolloException("batched query response is not a list when executing batched query", null, 2, null);
                        }
                        if (((List) objFromJson).size() != list3.size()) {
                            throw new DefaultApolloException("batched query response count (" + ((List) objFromJson).size() + ") does not match the requested queries (" + list3.size() + ")", null, 2, null);
                        }
                        Iterable iterable = (Iterable) objFromJson;
                        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                        for (Object obj2 : iterable) {
                            if (obj2 == null) {
                                throw new DefaultApolloException("batched query response contains a null item", null, 2, null);
                            }
                            Buffer buffer = new Buffer();
                            Adapters.AnyAdapter.toJson(new BufferedSinkJsonWriter(buffer, null), CustomScalarAdapters.Empty, obj2);
                            arrayList6.add(buffer.readByteString());
                        }
                        arrayList = arrayList6;
                        if (objectRef.element == 0) {
                            Intrinsics.checkNotNull(arrayList);
                            int i2 = 0;
                            for (Object obj3 : arrayList) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                ((PendingRequest) list3.get(i2)).getDeferred().complete(new HttpResponse.Builder(200).body((ByteString) obj3).headers((List) objectRef2.element).build());
                                i2 = i3;
                            }
                            return Unit.INSTANCE;
                        }
                        Iterator it4 = list3.iterator();
                        while (it4.hasNext()) {
                            ((PendingRequest) it4.next()).getDeferred().completeExceptionally((Throwable) objectRef.element);
                        }
                        return Unit.INSTANCE;
                    }
                    throw th;
                }
                mutex = (Mutex) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objProceed);
            }
            list = CollectionsKt.toList(this.pendingRequests);
            this.pendingRequests.clear();
            list2 = list;
            if (!list2.isEmpty()) {
            }
        } finally {
            mutex.unlock(null);
        }
    }

    @Override // com.apollographql.apollo.network.http.HttpInterceptor
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.interceptorChain = null;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.disposed = true;
    }

    /* JADX INFO: compiled from: BatchingHttpInterceptor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J(\u0010\n\u001a\u00020\u0005\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000e2\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\u000f"}, d2 = {"Lcom/apollographql/apollo/network/http/BatchingHttpInterceptor$Companion;", "", "<init>", "()V", "configureApolloClientBuilder", "", "apolloClientBuilder", "Lcom/apollographql/apollo/ApolloClient$Builder;", "canBeBatched", "", "configureApolloCall", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "apolloCall", "Lcom/apollographql/apollo/ApolloCall;", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void configureApolloClientBuilder(ApolloClient.Builder apolloClientBuilder, boolean canBeBatched) {
            Intrinsics.checkNotNullParameter(apolloClientBuilder, "apolloClientBuilder");
            apolloClientBuilder.canBeBatched(Boolean.valueOf(canBeBatched));
        }

        @JvmStatic
        public final <D extends Operation.Data> void configureApolloCall(ApolloCall<D> apolloCall, boolean canBeBatched) {
            Intrinsics.checkNotNullParameter(apolloCall, "apolloCall");
            apolloCall.canBeBatched(Boolean.valueOf(canBeBatched));
        }
    }
}
