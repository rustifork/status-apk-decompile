package com.apollographql.apollo.interceptor;

import com.apollographql.apollo.api.ApolloRequest;
import com.apollographql.apollo.api.ApolloResponse;
import com.apollographql.apollo.api.Operation;
import com.apollographql.apollo.exception.ApolloException;
import com.apollographql.apollo.network.NetworkMonitor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RetryOnErrorInterceptor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\b0\u0007\"\b\b\u0000\u0010\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/apollographql/apollo/interceptor/DefaultRetryOnErrorInterceptorImpl;", "Lcom/apollographql/apollo/interceptor/ApolloInterceptor;", "networkMonitor", "Lcom/apollographql/apollo/network/NetworkMonitor;", "<init>", "(Lcom/apollographql/apollo/network/NetworkMonitor;)V", "intercept", "Lkotlinx/coroutines/flow/Flow;", "Lcom/apollographql/apollo/api/ApolloResponse;", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "request", "Lcom/apollographql/apollo/api/ApolloRequest;", "chain", "Lcom/apollographql/apollo/interceptor/ApolloInterceptorChain;", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class DefaultRetryOnErrorInterceptorImpl implements ApolloInterceptor {
    private final NetworkMonitor networkMonitor;

    public DefaultRetryOnErrorInterceptorImpl(NetworkMonitor networkMonitor) {
        this.networkMonitor = networkMonitor;
    }

    @Override // com.apollographql.apollo.interceptor.ApolloInterceptor
    public <D extends Operation.Data> Flow<ApolloResponse<D>> intercept(ApolloRequest<D> request, ApolloInterceptorChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Boolean failFastIfOffline = request.getFailFastIfOffline();
        boolean zBooleanValue = failFastIfOffline != null ? failFastIfOffline.booleanValue() : false;
        Boolean retryOnError = request.getRetryOnError();
        boolean zBooleanValue2 = retryOnError != null ? retryOnError.booleanValue() : false;
        if (!zBooleanValue && !zBooleanValue2) {
            return chain.proceed(request);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        return FlowKt.retryWhen(FlowKt.onEach(FlowKt.flow(new AnonymousClass1(zBooleanValue, this, request, chain.proceed(request), null)), new AnonymousClass2(zBooleanValue2, intRef, null)), new AnonymousClass3(intRef, this, null));
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: renamed from: com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$1, reason: invalid class name */
    /* JADX INFO: compiled from: RetryOnErrorInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/apollographql/apollo/api/ApolloResponse;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$1", f = "RetryOnErrorInterceptor.kt", i = {}, l = {65, 67}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1<D> extends SuspendLambda implements Function2<FlowCollector<? super ApolloResponse<D>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<ApolloResponse<D>> $downStream;
        final /* synthetic */ boolean $failFastIfOffline;
        final /* synthetic */ ApolloRequest<D> $request;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DefaultRetryOnErrorInterceptorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, DefaultRetryOnErrorInterceptorImpl defaultRetryOnErrorInterceptorImpl, ApolloRequest<D> apolloRequest, Flow<ApolloResponse<D>> flow, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$failFastIfOffline = z;
            this.this$0 = defaultRetryOnErrorInterceptorImpl;
            this.$request = apolloRequest;
            this.$downStream = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$failFastIfOffline, this.this$0, this.$request, this.$downStream, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super ApolloResponse<D>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        
            if (r6.emit(new com.apollographql.apollo.api.ApolloResponse.Builder(r5.$request.getOperation(), r5.$request.getRequestUuid()).exception(com.apollographql.apollo.interceptor.RetryOnErrorInterceptorKt.OfflineApolloException).build(), r5) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r6, r5.$downStream, r5) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            StateFlow<Boolean> stateFlowIsOnline;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                if (this.$failFastIfOffline) {
                    NetworkMonitor networkMonitor = this.this$0.networkMonitor;
                    boolean zAreEqual = false;
                    if (networkMonitor != null && (stateFlowIsOnline = networkMonitor.isOnline()) != null) {
                        zAreEqual = Intrinsics.areEqual(stateFlowIsOnline.getValue(), Boxing.boxBoolean(false));
                    }
                    if (zAreEqual) {
                        this.label = 1;
                    }
                }
                this.label = 2;
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: renamed from: com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$2, reason: invalid class name */
    /* JADX INFO: compiled from: RetryOnErrorInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "it", "Lcom/apollographql/apollo/api/ApolloResponse;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$2", f = "RetryOnErrorInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<D> extends SuspendLambda implements Function2<ApolloResponse<D>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.IntRef $attempt;
        final /* synthetic */ boolean $retryOnError;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, Ref.IntRef intRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$retryOnError = z;
            this.$attempt = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$retryOnError, this.$attempt, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ApolloResponse<D> apolloResponse, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(apolloResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws RetryException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ApolloResponse apolloResponse = (ApolloResponse) this.L$0;
            if (this.$retryOnError && apolloResponse.exception != null) {
                ApolloException apolloException = apolloResponse.exception;
                Intrinsics.checkNotNull(apolloException);
                if (RetryOnErrorInterceptorKt.isRecoverable(apolloException)) {
                    throw RetryException.INSTANCE;
                }
            }
            this.$attempt.element = 0;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: renamed from: com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$3, reason: invalid class name */
    /* JADX INFO: compiled from: RetryOnErrorInterceptor.kt */
    @Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/apollographql/apollo/api/ApolloResponse;", "cause", "", "<unused var>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$3", f = "RetryOnErrorInterceptor.kt", i = {}, l = {79, 81}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3<D> extends SuspendLambda implements Function4<FlowCollector<? super ApolloResponse<D>>, Throwable, Long, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Ref.IntRef $attempt;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DefaultRetryOnErrorInterceptorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Ref.IntRef intRef, DefaultRetryOnErrorInterceptorImpl defaultRetryOnErrorInterceptorImpl, Continuation<? super AnonymousClass3> continuation) {
            super(4, continuation);
            this.$attempt = intRef;
            this.this$0 = defaultRetryOnErrorInterceptorImpl;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Throwable th, Long l, Continuation<? super Boolean> continuation) {
            return invoke((FlowCollector) obj, th, l.longValue(), continuation);
        }

        public final Object invoke(FlowCollector<? super ApolloResponse<D>> flowCollector, Throwable th, long j, Continuation<? super Boolean> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$attempt, this.this$0, continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
        
            if (com.apollographql.apollo.network.NetworkMonitorKt.waitForNetwork(r8.this$0.networkMonitor, r8) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
        
            if (kotlinx.coroutines.DelayKt.m16537delayVtjQ1oo(kotlin.time.DurationKt.toDuration(java.lang.Math.pow(2.0d, r8.$attempt.element), kotlin.time.DurationUnit.SECONDS), r8) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (((Throwable) this.L$0) instanceof RetryException) {
                    this.$attempt.element++;
                    if (this.this$0.networkMonitor != null) {
                        this.label = 1;
                    } else {
                        Duration.Companion companion = Duration.INSTANCE;
                        this.label = 2;
                    }
                } else {
                    z = false;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(z);
        }
    }
}
