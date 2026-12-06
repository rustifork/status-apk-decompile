package com.apollographql.apollo.network.http;

import com.amazon.a.a.n.a.a.g;
import com.apollographql.apollo.api.ApolloRequest;
import com.apollographql.apollo.api.ApolloResponse;
import com.apollographql.apollo.api.CustomScalarAdapters;
import com.apollographql.apollo.api.DeferredFragmentIdentifier;
import com.apollographql.apollo.api.Error;
import com.apollographql.apollo.api.ExecutionContext;
import com.apollographql.apollo.api.Operation;
import com.apollographql.apollo.api.Operations;
import com.apollographql.apollo.api.Subscription;
import com.apollographql.apollo.api.http.DefaultHttpRequestComposer;
import com.apollographql.apollo.api.http.HttpHeader;
import com.apollographql.apollo.api.http.HttpRequest;
import com.apollographql.apollo.api.http.HttpRequestComposer;
import com.apollographql.apollo.api.http.HttpResponse;
import com.apollographql.apollo.api.internal.ResponseParserKt;
import com.apollographql.apollo.api.json.JsonReader;
import com.apollographql.apollo.api.json.JsonReaders;
import com.apollographql.apollo.exception.ApolloException;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.apollographql.apollo.exception.RouterError;
import com.apollographql.apollo.internal.DeferredJsonMerger;
import com.apollographql.apollo.internal.MultipartKt;
import com.apollographql.apollo.mpp.UtilsKt;
import com.apollographql.apollo.network.NetworkTransport;
import com.apollographql.apollo.network.http.HttpNetworkTransport;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.BufferedSource;

/* JADX INFO: compiled from: HttpNetworkTransport.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u0004/012B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0012\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0017H\u0016J:\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0012\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ.\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J4\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0012\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J<\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0012\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"H\u0002J<\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00130\u0012\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"H\u0002J@\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\b\b\u0000\u0010\u0014*\u00020\u0015*\b\u0012\u0004\u0012\u0002H\u00140\u00132\n\u0010&\u001a\u00060'j\u0002`(2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020,H\u0016J\u0006\u0010-\u001a\u00020.R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00060\u0010R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/apollographql/apollo/network/http/HttpNetworkTransport;", "Lcom/apollographql/apollo/network/NetworkTransport;", "httpRequestComposer", "Lcom/apollographql/apollo/api/http/HttpRequestComposer;", "engine", "Lcom/apollographql/apollo/network/http/HttpEngine;", "interceptors", "", "Lcom/apollographql/apollo/network/http/HttpInterceptor;", "exposeErrorBody", "", "<init>", "(Lcom/apollographql/apollo/api/http/HttpRequestComposer;Lcom/apollographql/apollo/network/http/HttpEngine;Ljava/util/List;Z)V", "getInterceptors", "()Ljava/util/List;", "engineInterceptor", "Lcom/apollographql/apollo/network/http/HttpNetworkTransport$EngineInterceptor;", "execute", "Lkotlinx/coroutines/flow/Flow;", "Lcom/apollographql/apollo/api/ApolloResponse;", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "request", "Lcom/apollographql/apollo/api/ApolloRequest;", "httpRequest", "Lcom/apollographql/apollo/api/http/HttpRequest;", "customScalarAdapters", "Lcom/apollographql/apollo/api/CustomScalarAdapters;", "errorResponse", "operation", "Lcom/apollographql/apollo/api/Operation;", "throwable", "", "httpResponse", "Lcom/apollographql/apollo/api/http/HttpResponse;", "singleResponse", "multipleResponses", "withHttpInfo", "requestUuid", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "millisStart", "", "dispose", "", "newBuilder", "Lcom/apollographql/apollo/network/http/HttpNetworkTransport$Builder;", coil3.intercept.EngineInterceptor.TAG, "Builder", "TransportHeadersInterceptor", "Companion", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HttpNetworkTransport implements NetworkTransport {
    private static final Companion Companion = new Companion(null);
    private final HttpEngine engine;
    private final EngineInterceptor engineInterceptor;
    private final boolean exposeErrorBody;
    private final HttpRequestComposer httpRequestComposer;
    private final List<HttpInterceptor> interceptors;

    public /* synthetic */ HttpNetworkTransport(HttpRequestComposer httpRequestComposer, HttpEngine httpEngine, List list, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpRequestComposer, httpEngine, list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private HttpNetworkTransport(HttpRequestComposer httpRequestComposer, HttpEngine httpEngine, List<? extends HttpInterceptor> list, boolean z) {
        this.httpRequestComposer = httpRequestComposer;
        this.engine = httpEngine;
        this.interceptors = list;
        this.exposeErrorBody = z;
        this.engineInterceptor = new EngineInterceptor();
    }

    public final List<HttpInterceptor> getInterceptors() {
        return this.interceptors;
    }

    @Override // com.apollographql.apollo.network.NetworkTransport
    public <D extends Operation.Data> Flow<ApolloResponse<D>> execute(ApolloRequest<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ExecutionContext.Element element = request.getExecutionContext().get(CustomScalarAdapters.INSTANCE);
        Intrinsics.checkNotNull(element);
        return execute(request, this.httpRequestComposer.compose(request), (CustomScalarAdapters) element);
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: renamed from: com.apollographql.apollo.network.http.HttpNetworkTransport$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: HttpNetworkTransport.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/apollographql/apollo/api/ApolloResponse;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.network.http.HttpNetworkTransport$execute$1", f = "HttpNetworkTransport.kt", i = {0, 0}, l = {71, 107}, m = "invokeSuspend", n = {"$this$flow", "millisStart"}, s = {"L$0", "J$0"})
    static final class AnonymousClass1<D> extends SuspendLambda implements Function2<FlowCollector<? super ApolloResponse<D>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CustomScalarAdapters $customScalarAdapters;
        final /* synthetic */ HttpRequest $httpRequest;
        final /* synthetic */ ApolloRequest<D> $request;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(HttpRequest httpRequest, ApolloRequest<D> apolloRequest, CustomScalarAdapters customScalarAdapters, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$httpRequest = httpRequest;
            this.$request = apolloRequest;
            this.$customScalarAdapters = customScalarAdapters;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HttpNetworkTransport.this.new AnonymousClass1(this.$httpRequest, this.$request, this.$customScalarAdapters, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super ApolloResponse<D>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x00e1, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r3, new com.apollographql.apollo.network.http.HttpNetworkTransport$execute$1$invokeSuspend$$inlined$map$1<>(r8, r9, r10, r11, r12), r14) == r1) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            long jCurrentTimeMillis;
            FlowCollector flowCollector;
            Throwable th;
            final HttpResponse httpResponse;
            Flow flowErrorResponse;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                jCurrentTimeMillis = UtilsKt.currentTimeMillis();
                try {
                    this.L$0 = flowCollector2;
                    this.J$0 = jCurrentTimeMillis;
                    this.label = 1;
                    Object objProceed = new DefaultHttpInterceptorChain(CollectionsKt.plus((Collection<? extends EngineInterceptor>) HttpNetworkTransport.this.getInterceptors(), HttpNetworkTransport.this.engineInterceptor), 0).proceed(this.$httpRequest, this);
                    if (objProceed != coroutine_suspended) {
                        flowCollector = flowCollector2;
                        obj = objProceed;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    flowCollector = flowCollector2;
                    th = th;
                    if (!(th instanceof CancellationException)) {
                        throw th;
                    }
                    httpResponse = null;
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
            jCurrentTimeMillis = this.J$0;
            flowCollector = (FlowCollector) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                if (!(th instanceof CancellationException)) {
                }
            }
            httpResponse = (HttpResponse) obj;
            th = null;
            final long j = jCurrentTimeMillis;
            if (httpResponse == null) {
                HttpNetworkTransport httpNetworkTransport = HttpNetworkTransport.this;
                Operation<D> operation = this.$request.getOperation();
                Intrinsics.checkNotNull(th);
                flowErrorResponse = FlowKt.flowOf(httpNetworkTransport.errorResponse(operation, th));
            } else {
                int statusCode = httpResponse.getStatusCode();
                flowErrorResponse = ((200 > statusCode || statusCode >= 300) && !MultipartKt.isGraphQLResponse(httpResponse)) ? HttpNetworkTransport.this.errorResponse(this.$request.getOperation(), httpResponse) : MultipartKt.isMultipart(httpResponse) ? HttpNetworkTransport.this.multipleResponses(this.$request.getOperation(), this.$customScalarAdapters, httpResponse) : HttpNetworkTransport.this.singleResponse(this.$request.getOperation(), this.$customScalarAdapters, httpResponse);
            }
            final Flow flow = flowErrorResponse;
            final HttpNetworkTransport httpNetworkTransport2 = HttpNetworkTransport.this;
            final ApolloRequest<D> apolloRequest = this.$request;
            this.L$0 = null;
            this.label = 2;
        }
    }

    public final <D extends Operation.Data> Flow<ApolloResponse<D>> execute(ApolloRequest<D> request, HttpRequest httpRequest, CustomScalarAdapters customScalarAdapters) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        return FlowKt.flow(new AnonymousClass1(httpRequest, request, customScalarAdapters, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <D extends Operation.Data> ApolloResponse<D> errorResponse(Operation<D> operation, Throwable throwable) {
        ApolloNetworkException apolloNetworkException;
        if (throwable instanceof ApolloException) {
            apolloNetworkException = (ApolloException) throwable;
        } else {
            apolloNetworkException = new ApolloNetworkException("Error while reading JSON response", throwable);
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        return new ApolloResponse.Builder(operation, uuidRandomUUID).exception(apolloNetworkException).isLast(true).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <D extends Operation.Data> Flow<ApolloResponse<D>> errorResponse(Operation<D> operation, HttpResponse httpResponse) {
        BufferedSource body;
        if (this.exposeErrorBody) {
            body = httpResponse.getBody();
        } else {
            BufferedSource body2 = httpResponse.getBody();
            if (body2 != null) {
                body2.close();
            }
            body = null;
        }
        return FlowKt.flowOf(errorResponse(operation, new ApolloHttpException(httpResponse.getStatusCode(), httpResponse.getHeaders(), body, "Http request failed with status code `" + httpResponse.getStatusCode() + "`", null, 16, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <D extends Operation.Data> Flow<ApolloResponse<D>> singleResponse(Operation<D> operation, CustomScalarAdapters customScalarAdapters, HttpResponse httpResponse) {
        BufferedSource body = httpResponse.getBody();
        Intrinsics.checkNotNull(body);
        return FlowKt.flowOf(Operations.toApolloResponse$default(JsonReaders.jsonReader(body), operation, null, customScalarAdapters, null, 2, null).newBuilder().isLast(true).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <D extends Operation.Data> Flow<ApolloResponse<D>> multipleResponses(final Operation<D> operation, final CustomScalarAdapters customScalarAdapters, HttpResponse httpResponse) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Flow<BufferedSource> flowMultipartBodyFlow = MultipartKt.multipartBodyFlow(httpResponse);
        return FlowKt.m16586catch(new Flow<ApolloResponse<D>>() { // from class: com.apollographql.apollo.network.http.HttpNetworkTransport$multipleResponses$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flowMultipartBodyFlow.collect(new AnonymousClass2(flowCollector, operation, customScalarAdapters, this, objectRef), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.apollographql.apollo.network.http.HttpNetworkTransport$multipleResponses$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ CustomScalarAdapters $customScalarAdapters$inlined;
                final /* synthetic */ Ref.ObjectRef $jsonMerger$inlined;
                final /* synthetic */ Operation $operation$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ HttpNetworkTransport this$0;

                /* JADX INFO: renamed from: com.apollographql.apollo.network.http.HttpNetworkTransport$multipleResponses$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.apollographql.apollo.network.http.HttpNetworkTransport$multipleResponses$$inlined$mapNotNull$1$2", f = "HttpNetworkTransport.kt", i = {}, l = {112}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, Operation operation, CustomScalarAdapters customScalarAdapters, HttpNetworkTransport httpNetworkTransport, Ref.ObjectRef objectRef) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$operation$inlined = operation;
                    this.$customScalarAdapters$inlined = customScalarAdapters;
                    this.this$0 = httpNetworkTransport;
                    this.$jsonMerger$inlined = objectRef;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) throws IOException {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        BufferedSource bufferedSource = (BufferedSource) obj;
                        ApolloResponse apolloResponseBuild = null;
                        if (this.$operation$inlined instanceof Subscription) {
                            JsonReader jsonReader = JsonReaders.jsonReader(bufferedSource);
                            jsonReader.beginObject();
                            List<Error> errors = null;
                            ApolloResponse response$default = null;
                            while (jsonReader.hasNext()) {
                                String strNextName = jsonReader.nextName();
                                if (Intrinsics.areEqual(strNextName, "payload")) {
                                    if (jsonReader.getPeekedToken() == JsonReader.Token.NULL) {
                                        jsonReader.skipValue();
                                    } else {
                                        response$default = Operations.parseResponse$default(jsonReader, this.$operation$inlined, (UUID) null, this.$customScalarAdapters$inlined, (Set) null, 2, (Object) null);
                                    }
                                } else if (Intrinsics.areEqual(strNextName, "errors")) {
                                    if (jsonReader.getPeekedToken() == JsonReader.Token.NULL) {
                                        jsonReader.skipValue();
                                    } else {
                                        errors = ResponseParserKt.readErrors(jsonReader);
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            if (errors != null) {
                                apolloResponseBuild = this.this$0.errorResponse(this.$operation$inlined, new RouterError(errors));
                            } else if (response$default != null) {
                                apolloResponseBuild = response$default;
                            }
                        } else {
                            if (this.$jsonMerger$inlined.element == null) {
                                this.$jsonMerger$inlined.element = (T) new DeferredJsonMerger();
                            }
                            Map<String, Object> mapMerge = ((DeferredJsonMerger) this.$jsonMerger$inlined.element).merge(bufferedSource);
                            Set<DeferredFragmentIdentifier> mergedFragmentIds = ((DeferredJsonMerger) this.$jsonMerger$inlined.element).getMergedFragmentIds();
                            boolean z = !((DeferredJsonMerger) this.$jsonMerger$inlined.element).getHasNext();
                            if (!((DeferredJsonMerger) this.$jsonMerger$inlined.element).getIsEmptyPayload()) {
                                apolloResponseBuild = Operations.toApolloResponse$default(JsonReaders.jsonReader((Map<String, ? extends Object>) mapMerge), this.$operation$inlined, null, this.$customScalarAdapters$inlined, mergedFragmentIds, 2, null).newBuilder().isLast(z).build();
                            }
                        }
                        if (apolloResponseBuild != null) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(apolloResponseBuild, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new AnonymousClass2(operation, null));
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: renamed from: com.apollographql.apollo.network.http.HttpNetworkTransport$multipleResponses$2, reason: invalid class name */
    /* JADX INFO: compiled from: HttpNetworkTransport.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/apollographql/apollo/api/ApolloResponse;", "throwable", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.network.http.HttpNetworkTransport$multipleResponses$2", f = "HttpNetworkTransport.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<D> extends SuspendLambda implements Function3<FlowCollector<? super ApolloResponse<D>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Operation<D> $operation;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Operation<D> operation, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$operation = operation;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super ApolloResponse<D>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$operation, continuation);
            anonymousClass2.L$0 = flowCollector;
            anonymousClass2.L$1 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (th instanceof ApolloException) {
                    Operation<D> operation = this.$operation;
                    UUID uuidRandomUUID = UUID.randomUUID();
                    Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                    this.L$0 = null;
                    this.label = 1;
                    if (flowCollector.emit(new ApolloResponse.Builder(operation, uuidRandomUUID).exception((ApolloException) th).build(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <D extends Operation.Data> ApolloResponse<D> withHttpInfo(ApolloResponse<D> apolloResponse, UUID uuid, HttpResponse httpResponse, long j) {
        ApolloResponse.Builder<D> builderRequestUuid = apolloResponse.newBuilder().requestUuid(uuid);
        if (httpResponse != null) {
            builderRequestUuid.addExecutionContext(new HttpInfo(j, UtilsKt.currentTimeMillis(), httpResponse.getStatusCode(), httpResponse.getHeaders()));
        }
        return builderRequestUuid.build();
    }

    /* JADX INFO: compiled from: HttpNetworkTransport.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apollographql/apollo/network/http/HttpNetworkTransport$EngineInterceptor;", "Lcom/apollographql/apollo/network/http/HttpInterceptor;", "<init>", "(Lcom/apollographql/apollo/network/http/HttpNetworkTransport;)V", "intercept", "Lcom/apollographql/apollo/api/http/HttpResponse;", "request", "Lcom/apollographql/apollo/api/http/HttpRequest;", "chain", "Lcom/apollographql/apollo/network/http/HttpInterceptorChain;", "(Lcom/apollographql/apollo/api/http/HttpRequest;Lcom/apollographql/apollo/network/http/HttpInterceptorChain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class EngineInterceptor implements HttpInterceptor {
        public EngineInterceptor() {
        }

        @Override // com.apollographql.apollo.network.http.HttpInterceptor
        public Object intercept(HttpRequest httpRequest, HttpInterceptorChain httpInterceptorChain, Continuation<? super HttpResponse> continuation) {
            return HttpNetworkTransport.this.engine.execute(httpRequest, continuation);
        }
    }

    @Override // com.apollographql.apollo.network.NetworkTransport
    public void dispose() {
        Iterator<T> it = this.interceptors.iterator();
        while (it.hasNext()) {
            ((HttpInterceptor) it.next()).dispose();
        }
        this.engine.close();
    }

    public final Builder newBuilder() {
        return new Builder().httpEngine(this.engine).interceptors(this.interceptors).httpRequestComposer(this.httpRequestComposer).exposeErrorBody(this.exposeErrorBody);
    }

    /* JADX INFO: compiled from: HttpNetworkTransport.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0016\u0010\u0014\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0007J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u0015J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\fJ\u0006\u0010\u0019\u001a\u00020\u001aR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/apollographql/apollo/network/http/HttpNetworkTransport$Builder;", "", "<init>", "()V", "httpRequestComposer", "Lcom/apollographql/apollo/api/http/HttpRequestComposer;", "serverUrl", "", "engine", "Lcom/apollographql/apollo/network/http/HttpEngine;", "interceptors", "", "Lcom/apollographql/apollo/network/http/HttpInterceptor;", "exposeErrorBody", "", "headers", "Lcom/apollographql/apollo/api/http/HttpHeader;", "addHttpHeader", "name", "value", "httpHeaders", "", "httpEngine", "addInterceptor", "interceptor", "build", "Lcom/apollographql/apollo/network/http/HttpNetworkTransport;", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private HttpEngine engine;
        private boolean exposeErrorBody;
        private HttpRequestComposer httpRequestComposer;
        private String serverUrl;
        private final List<HttpInterceptor> interceptors = new ArrayList();
        private final List<HttpHeader> headers = new ArrayList();

        public final Builder httpRequestComposer(HttpRequestComposer httpRequestComposer) {
            Intrinsics.checkNotNullParameter(httpRequestComposer, "httpRequestComposer");
            this.httpRequestComposer = httpRequestComposer;
            return this;
        }

        public final Builder serverUrl(String serverUrl) {
            Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
            this.serverUrl = serverUrl;
            return this;
        }

        public final Builder exposeErrorBody(boolean exposeErrorBody) {
            this.exposeErrorBody = exposeErrorBody;
            return this;
        }

        @Deprecated(message = "Use ApolloClient.Builder.addHttpHeader() instead")
        public final Builder addHttpHeader(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.add(new HttpHeader(name, value));
            return this;
        }

        @Deprecated(message = "Use ApolloClient.Builder.httpHeader() instead")
        public final Builder httpHeaders(List<HttpHeader> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            CollectionsKt.removeAll((List) this.interceptors, new Function1() { // from class: com.apollographql.apollo.network.http.HttpNetworkTransport$Builder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(HttpNetworkTransport.Builder.httpHeaders$lambda$5$lambda$4((HttpInterceptor) obj));
                }
            });
            this.headers.clear();
            this.headers.addAll(headers);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean httpHeaders$lambda$5$lambda$4(HttpInterceptor it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it instanceof TransportHeadersInterceptor;
        }

        public final Builder httpEngine(HttpEngine httpEngine) {
            Intrinsics.checkNotNullParameter(httpEngine, "httpEngine");
            this.engine = httpEngine;
            return this;
        }

        public final Builder interceptors(List<? extends HttpInterceptor> interceptors) {
            Intrinsics.checkNotNullParameter(interceptors, "interceptors");
            this.interceptors.clear();
            this.interceptors.addAll(interceptors);
            return this;
        }

        public final Builder addInterceptor(HttpInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.interceptors.add(interceptor);
            return this;
        }

        public final HttpNetworkTransport build() {
            DefaultHttpRequestComposer defaultHttpRequestComposer = this.httpRequestComposer;
            if (defaultHttpRequestComposer != null && this.serverUrl != null) {
                throw new IllegalStateException("It is an error to set both 'httpRequestComposer' and 'serverUrl'".toString());
            }
            if (defaultHttpRequestComposer == null) {
                String str = this.serverUrl;
                DefaultHttpRequestComposer defaultHttpRequestComposer2 = str != null ? new DefaultHttpRequestComposer(str) : null;
                if (defaultHttpRequestComposer2 != null) {
                    defaultHttpRequestComposer = defaultHttpRequestComposer2;
                } else {
                    throw new IllegalStateException("No HttpRequestComposer found. Use 'httpRequestComposer' or 'serverUrl'".toString());
                }
            }
            HttpRequestComposer httpRequestComposer = defaultHttpRequestComposer;
            if (!this.headers.isEmpty()) {
                this.interceptors.add(new TransportHeadersInterceptor(this.headers));
            }
            HttpEngine httpEngineDefaultHttpEngine$default = this.engine;
            if (httpEngineDefaultHttpEngine$default == null) {
                httpEngineDefaultHttpEngine$default = DefaultHttpEngine.DefaultHttpEngine$default(0L, 1, null);
            }
            return new HttpNetworkTransport(httpRequestComposer, httpEngineDefaultHttpEngine$default, this.interceptors, this.exposeErrorBody, null);
        }
    }

    /* JADX INFO: compiled from: HttpNetworkTransport.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apollographql/apollo/network/http/HttpNetworkTransport$TransportHeadersInterceptor;", "Lcom/apollographql/apollo/network/http/HttpInterceptor;", "headers", "", "Lcom/apollographql/apollo/api/http/HttpHeader;", "<init>", "(Ljava/util/List;)V", "intercept", "Lcom/apollographql/apollo/api/http/HttpResponse;", "request", "Lcom/apollographql/apollo/api/http/HttpRequest;", "chain", "Lcom/apollographql/apollo/network/http/HttpInterceptorChain;", "(Lcom/apollographql/apollo/api/http/HttpRequest;Lcom/apollographql/apollo/network/http/HttpInterceptorChain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class TransportHeadersInterceptor implements HttpInterceptor {
        private final List<HttpHeader> headers;

        public TransportHeadersInterceptor(List<HttpHeader> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // com.apollographql.apollo.network.http.HttpInterceptor
        public Object intercept(HttpRequest httpRequest, HttpInterceptorChain httpInterceptorChain, Continuation<? super HttpResponse> continuation) {
            return httpInterceptorChain.proceed(HttpRequest.newBuilder$default(httpRequest, null, null, 3, null).addHeaders(this.headers).build(), continuation);
        }
    }

    /* JADX INFO: compiled from: HttpNetworkTransport.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apollographql/apollo/network/http/HttpNetworkTransport$Companion;", "", "<init>", "()V", "Kind", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: HttpNetworkTransport.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apollographql/apollo/network/http/HttpNetworkTransport$Companion$Kind;", "", "<init>", "(Ljava/lang/String;I)V", g.f4327a, "PAYLOAD", "OTHER", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Kind {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Kind[] $VALUES;
            public static final Kind EMPTY = new Kind(g.f4327a, 0);
            public static final Kind PAYLOAD = new Kind("PAYLOAD", 1);
            public static final Kind OTHER = new Kind("OTHER", 2);

            private static final /* synthetic */ Kind[] $values() {
                return new Kind[]{EMPTY, PAYLOAD, OTHER};
            }

            public static EnumEntries<Kind> getEntries() {
                return $ENTRIES;
            }

            private Kind(String str, int i) {
            }

            static {
                Kind[] kindArr$values = $values();
                $VALUES = kindArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(kindArr$values);
            }

            public static Kind valueOf(String str) {
                return (Kind) Enum.valueOf(Kind.class, str);
            }

            public static Kind[] values() {
                return (Kind[]) $VALUES.clone();
            }
        }

        private Companion() {
        }
    }
}
