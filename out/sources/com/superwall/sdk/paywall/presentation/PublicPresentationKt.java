package com.superwall.sdk.paywall.presentation;

import com.appsflyer.AdRevenueScheme;
import com.facebook.internal.NativeProtocol;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.analytics.internal.TrackingLogic;
import com.superwall.sdk.analytics.internal.TrackingResult;
import com.superwall.sdk.analytics.internal.trackable.UserInitiatedEvent;
import com.superwall.sdk.dependencies.RequestFactory;
import com.superwall.sdk.misc.Either;
import com.superwall.sdk.misc.EitherKt;
import com.superwall.sdk.models.config.FeatureGatingBehavior;
import com.superwall.sdk.paywall.presentation.PaywallCloseReason;
import com.superwall.sdk.paywall.presentation.PublicPresentationKt;
import com.superwall.sdk.paywall.presentation.internal.InternalPresentationKt;
import com.superwall.sdk.paywall.presentation.internal.InternalPresentationLogic;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequest;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequestType;
import com.superwall.sdk.paywall.presentation.internal.request.PaywallOverrides;
import com.superwall.sdk.paywall.presentation.internal.request.PresentationInfo;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallResult;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallSkippedReason;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallState;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.utilities.ErrorTrackingKt;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: PublicPresentation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0080@¢\u0006\u0002\u0010\u0004\u001a\u001e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0080@¢\u0006\u0002\u0010\n\u001a\u0018\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\rH\u0000\u001a\u0012\u0010\u000e\u001a\u00020\u0001*\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010\u001a\n\u0010\u0011\u001a\u00020\u0001*\u00020\u000f\u001a\u0012\u0010\u0012\u001a\u00020\u0001*\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\u000f\u001aJ\u0010\u0014\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001cH\u0007\u001aJ\u0010\u001d\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001cH\u0002¨\u0006\u001f"}, d2 = {"dismissPaywall", "", NativeProtocol.WEB_DIALOG_PARAMS, "Lcom/superwall/sdk/paywall/presentation/DismissParams;", "(Lcom/superwall/sdk/paywall/presentation/DismissParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performTrackAndPresent", "context", "Lcom/superwall/sdk/paywall/presentation/TrackAndPresentContext;", "request", "Lcom/superwall/sdk/paywall/presentation/TrackAndPresentRequest;", "(Lcom/superwall/sdk/paywall/presentation/TrackAndPresentContext;Lcom/superwall/sdk/paywall/presentation/TrackAndPresentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerPaywall", "Lcom/superwall/sdk/paywall/presentation/RegisterContext;", "Lcom/superwall/sdk/paywall/presentation/RegisterRequest;", "dismiss", "Lcom/superwall/sdk/Superwall;", "(Lcom/superwall/sdk/Superwall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismissSync", "dismissForNextPaywall", "dismissSyncForNextPaywall", "register", AdRevenueScheme.PLACEMENT, "", "", "", "handler", "Lcom/superwall/sdk/paywall/presentation/PaywallPresentationHandler;", "feature", "Lkotlin/Function0;", "internallyRegister", "completion", "superwall_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PublicPresentationKt {

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.PublicPresentationKt$performTrackAndPresent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PublicPresentation.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.PublicPresentationKt", f = "PublicPresentation.kt", i = {0, 0, 1}, l = {97, 110, 112}, m = "performTrackAndPresent", n = {"context", "request", "request"}, s = {"L$0", "L$1", "L$0"})
    static final class C57861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C57861(Continuation<? super C57861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PublicPresentationKt.performTrackAndPresent(null, null, this);
        }
    }

    public static final void register(Superwall superwall, String placement) {
        Intrinsics.checkNotNullParameter(superwall, "<this>");
        Intrinsics.checkNotNullParameter(placement, "placement");
        register$default(superwall, placement, null, null, null, 14, null);
    }

    public static final void register(Superwall superwall, String placement, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(superwall, "<this>");
        Intrinsics.checkNotNullParameter(placement, "placement");
        register$default(superwall, placement, map, null, null, 12, null);
    }

    public static final void register(Superwall superwall, String placement, Map<String, ? extends Object> map, PaywallPresentationHandler paywallPresentationHandler) {
        Intrinsics.checkNotNullParameter(superwall, "<this>");
        Intrinsics.checkNotNullParameter(placement, "placement");
        register$default(superwall, placement, map, paywallPresentationHandler, null, 8, null);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissPaywall$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PublicPresentation.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissPaywall$2", f = "PublicPresentation.kt", i = {0, 0}, l = {49, 59}, m = "invokeSuspend", n = {"$this$withContext", "completionSignal"}, s = {"L$0", "L$1"})
    static final class C57842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DismissParams $params;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57842(DismissParams dismissParams, Continuation<? super C57842> continuation) {
            super(2, continuation);
            this.$params = dismissParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C57842 c57842 = new C57842(this.$params, continuation);
            c57842.L$0 = obj;
            return c57842;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C57842) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00b5, code lost:
        
            if (r3.await(r11) != r1) goto L46;
         */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C57842 c57842;
            Throwable th;
            CompletableDeferred completableDeferred;
            PaywallView paywallView;
            Object objBoxBoolean;
            Either.Failure failure;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                DismissParams dismissParams = this.$params;
                try {
                    paywallView = dismissParams.getPaywallView();
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        completableDeferred = completableDeferredCompletableDeferred$default;
                        if (ErrorTrackingKt.shouldLog(th)) {
                        }
                        failure = new Either.Failure(th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c57842 = this;
                }
                if (paywallView != null) {
                    Function5<PaywallView, PaywallResult, PaywallCloseReason, Function0<Unit>, Continuation<? super Unit>, Object> dismissAction = dismissParams.getDismissAction();
                    PaywallResult result = dismissParams.getResult();
                    PaywallCloseReason closeReason = dismissParams.getCloseReason();
                    Function0<Unit> function0 = new Function0() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissPaywall$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PublicPresentationKt.C57842.invokeSuspend$lambda$3$lambda$1$lambda$0(completableDeferredCompletableDeferred$default);
                        }
                    };
                    this.L$0 = coroutineScope;
                    this.L$1 = completableDeferredCompletableDeferred$default;
                    this.label = 1;
                    c57842 = this;
                    if (dismissAction.invoke(paywallView, result, closeReason, function0, c57842) != coroutine_suspended) {
                        completableDeferred = completableDeferredCompletableDeferred$default;
                        objBoxBoolean = Unit.INSTANCE;
                        failure = new Either.Success(objBoxBoolean);
                        EitherKt.onError(failure, new Function1() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissPaywall$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return PublicPresentationKt.C57842.invokeSuspend$lambda$4((Throwable) obj2);
                            }
                        });
                        c57842.L$0 = null;
                        c57842.L$1 = null;
                        c57842.label = 2;
                    }
                    return coroutine_suspended;
                }
                c57842 = this;
                objBoxBoolean = Boxing.boxBoolean(completableDeferredCompletableDeferred$default.complete(Unit.INSTANCE));
                completableDeferred = completableDeferredCompletableDeferred$default;
                failure = new Either.Success(objBoxBoolean);
                EitherKt.onError(failure, new Function1() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissPaywall$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicPresentationKt.C57842.invokeSuspend$lambda$4((Throwable) obj2);
                    }
                });
                c57842.L$0 = null;
                c57842.L$1 = null;
                c57842.label = 2;
                th = th;
                completableDeferred = completableDeferredCompletableDeferred$default;
                if (ErrorTrackingKt.shouldLog(th) && Superwall.INSTANCE.getInitialized()) {
                    ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th);
                }
                failure = new Either.Failure(th);
                EitherKt.onError(failure, new Function1() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissPaywall$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicPresentationKt.C57842.invokeSuspend$lambda$4((Throwable) obj2);
                    }
                });
                c57842.L$0 = null;
                c57842.L$1 = null;
                c57842.label = 2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                completableDeferred = (CompletableDeferred) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    c57842 = this;
                    try {
                        objBoxBoolean = Unit.INSTANCE;
                        failure = new Either.Success(objBoxBoolean);
                    } catch (Throwable th4) {
                        th = th4;
                        if (ErrorTrackingKt.shouldLog(th)) {
                            ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th);
                        }
                        failure = new Either.Failure(th);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    c57842 = this;
                    if (ErrorTrackingKt.shouldLog(th)) {
                    }
                    failure = new Either.Failure(th);
                }
                EitherKt.onError(failure, new Function1() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissPaywall$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PublicPresentationKt.C57842.invokeSuspend$lambda$4((Throwable) obj2);
                    }
                });
                c57842.L$0 = null;
                c57842.L$1 = null;
                c57842.label = 2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3$lambda$1$lambda$0(CompletableDeferred completableDeferred) {
            completableDeferred.complete(Unit.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4(Throwable th) {
            th.printStackTrace();
            return Unit.INSTANCE;
        }
    }

    public static final Object dismissPaywall(DismissParams dismissParams, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(dismissParams.getDispatcher(), new C57842(dismissParams, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0138, code lost:
    
        if (r11.emit(r12, r0) == r1) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object performTrackAndPresent(TrackAndPresentContext trackAndPresentContext, TrackAndPresentRequest trackAndPresentRequest, Continuation<? super Unit> continuation) throws Throwable {
        C57861 c57861;
        Either failure;
        if (continuation instanceof C57861) {
            c57861 = (C57861) continuation;
            if ((c57861.label & Integer.MIN_VALUE) != 0) {
                c57861.label -= Integer.MIN_VALUE;
            } else {
                c57861 = new C57861(continuation);
            }
        }
        Object objInvoke = c57861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57861.label;
        try {
        } catch (Throwable th) {
            if (ErrorTrackingKt.shouldLog(th) && Superwall.INSTANCE.getInitialized()) {
                ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th);
            }
            failure = new Either.Failure(th);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            try {
                TrackingLogic.INSTANCE.checkNotSuperwallEvent(trackAndPresentRequest.getPlacement());
                String placement = trackAndPresentRequest.getPlacement();
                Map<String, Object> params = trackAndPresentRequest.getParams();
                if (params == null) {
                    params = MapsKt.emptyMap();
                }
                UserInitiatedEvent.Track track = new UserInitiatedEvent.Track(placement, false, trackAndPresentRequest.isFeatureGatable(), params);
                Function2<UserInitiatedEvent.Track, Continuation<? super Result<TrackingResult>>, Object> track2 = trackAndPresentContext.getTrack();
                c57861.L$0 = trackAndPresentContext;
                c57861.L$1 = trackAndPresentRequest;
                c57861.label = 1;
                objInvoke = track2.invoke(track, c57861);
                if (objInvoke == coroutine_suspended) {
                }
                return coroutine_suspended;
            } catch (Throwable unused) {
                return Unit.INSTANCE;
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
                return Unit.INSTANCE;
            }
            trackAndPresentRequest = (TrackAndPresentRequest) c57861.L$0;
            ResultKt.throwOnFailure(objInvoke);
            failure = new Either.Success(Unit.INSTANCE);
            if (!(failure instanceof Either.Success)) {
            } else {
                if (!(failure instanceof Either.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Throwable error = ((Either.Failure) failure).getError();
                MutableSharedFlow<PaywallState> publisher = trackAndPresentRequest.getPublisher();
                PaywallState.PresentationError presentationError = new PaywallState.PresentationError(error);
                c57861.L$0 = null;
                c57861.L$1 = null;
                c57861.label = 3;
            }
            return Unit.INSTANCE;
        }
        trackAndPresentRequest = (TrackAndPresentRequest) c57861.L$1;
        trackAndPresentContext = (TrackAndPresentContext) c57861.L$0;
        ResultKt.throwOnFailure(objInvoke);
        Object value = ((Result) objInvoke).getValue();
        if (Result.m15030isFailureimpl(value)) {
            Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(value);
            if (thM15027exceptionOrNullimpl == null) {
                throw new Exception("Unknown error");
            }
            throw thM15027exceptionOrNullimpl;
        }
        Function4<PresentationInfo, PaywallOverrides, Boolean, PresentationRequestType, PresentationRequest> makePresentationRequest = trackAndPresentContext.getMakePresentationRequest();
        ResultKt.throwOnFailure(value);
        PresentationRequest presentationRequestInvoke = makePresentationRequest.invoke(new PresentationInfo.ExplicitTrigger(((TrackingResult) value).getData()), trackAndPresentRequest.getPaywallOverrides(), trackAndPresentContext.isPaywallPresented().invoke(), PresentationRequestType.Presentation.INSTANCE);
        Function3<PresentationRequest, MutableSharedFlow<PaywallState>, Continuation<? super Unit>, Object> present = trackAndPresentContext.getPresent();
        MutableSharedFlow<PaywallState> publisher2 = trackAndPresentRequest.getPublisher();
        c57861.L$0 = trackAndPresentRequest;
        c57861.L$1 = null;
        c57861.label = 2;
        if (present.invoke(presentationRequestInvoke, publisher2, c57861) == coroutine_suspended) {
            return coroutine_suspended;
        }
        failure = new Either.Success(Unit.INSTANCE);
        if (!(failure instanceof Either.Success)) {
        }
        return Unit.INSTANCE;
    }

    public static final void registerPaywall(RegisterContext context, RegisterRequest request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        BuildersKt__Builders_commonKt.launch$default(context.getCollectionScope(), null, null, new C57871(completableDeferredCompletableDeferred$default, mutableSharedFlowMutableSharedFlow$default, request, context, null), 3, null);
        context.getSerialTaskManager().addTask(new C57882(completableDeferredCompletableDeferred$default, context, request, mutableSharedFlowMutableSharedFlow$default, null));
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.PublicPresentationKt$registerPaywall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PublicPresentation.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.PublicPresentationKt$registerPaywall$1", f = "PublicPresentation.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
    static final class C57871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<Unit> $collectionWillStart;
        final /* synthetic */ RegisterContext $context;
        final /* synthetic */ MutableSharedFlow<PaywallState> $publisher;
        final /* synthetic */ RegisterRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57871(CompletableDeferred<Unit> completableDeferred, MutableSharedFlow<PaywallState> mutableSharedFlow, RegisterRequest registerRequest, RegisterContext registerContext, Continuation<? super C57871> continuation) {
            super(2, continuation);
            this.$collectionWillStart = completableDeferred;
            this.$publisher = mutableSharedFlow;
            this.$request = registerRequest;
            this.$context = registerContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C57871(this.$collectionWillStart, this.$publisher, this.$request, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C57871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$collectionWillStart.complete(Unit.INSTANCE);
                MutableSharedFlow<PaywallState> mutableSharedFlow = this.$publisher;
                final RegisterRequest registerRequest = this.$request;
                final RegisterContext registerContext = this.$context;
                this.label = 1;
                if (mutableSharedFlow.collect(new FlowCollector() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt.registerPaywall.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PaywallState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(PaywallState paywallState, Continuation<? super Unit> continuation) {
                        Function1<Throwable, Unit> onErrorHandler$superwall_release;
                        Function1<PaywallSkippedReason, Unit> onSkipHandler$superwall_release;
                        Function1<Throwable, Unit> onErrorHandler$superwall_release2;
                        Function0<Unit> completion;
                        Function2<PaywallInfo, PaywallResult, Unit> onDismissHandler$superwall_release;
                        Function1<PaywallInfo, Unit> onPresentHandler$superwall_release;
                        Function2<CustomCallback, Continuation<? super CustomCallbackResult>, Object> onCustomCallbackHandler$superwall_release;
                        Function2<String, Function2<? super CustomCallback, ? super Continuation<? super CustomCallbackResult>, ? extends Object>, Unit> registerCustomCallback;
                        RegisterRequest registerRequest2 = registerRequest;
                        RegisterContext registerContext2 = registerContext;
                        try {
                            Unit unit = null;
                            if (paywallState instanceof PaywallState.Presented) {
                                PaywallPresentationHandler handler = registerRequest2.getHandler();
                                if (handler != null && (onCustomCallbackHandler$superwall_release = handler.getOnCustomCallbackHandler$superwall_release()) != null && (registerCustomCallback = registerContext2.getRegisterCustomCallback()) != null) {
                                    registerCustomCallback.invoke(((PaywallState.Presented) paywallState).getPaywallInfo().getIdentifier(), onCustomCallbackHandler$superwall_release);
                                }
                                PaywallPresentationHandler handler2 = registerRequest2.getHandler();
                                if (handler2 != null && (onPresentHandler$superwall_release = handler2.getOnPresentHandler$superwall_release()) != null) {
                                    onPresentHandler$superwall_release.invoke(((PaywallState.Presented) paywallState).getPaywallInfo());
                                    unit = Unit.INSTANCE;
                                }
                            } else if (paywallState instanceof PaywallState.Dismissed) {
                                PaywallInfo paywallInfo = ((PaywallState.Dismissed) paywallState).getPaywallInfo();
                                PaywallResult paywallResult = ((PaywallState.Dismissed) paywallState).getPaywallResult();
                                Function1<String, Unit> unregisterCustomCallback = registerContext2.getUnregisterCustomCallback();
                                if (unregisterCustomCallback != null) {
                                    unregisterCustomCallback.invoke(paywallInfo.getIdentifier());
                                }
                                PaywallPresentationHandler handler3 = registerRequest2.getHandler();
                                if (handler3 != null && (onDismissHandler$superwall_release = handler3.getOnDismissHandler$superwall_release()) != null) {
                                    onDismissHandler$superwall_release.invoke(paywallInfo, paywallResult);
                                }
                                if ((paywallResult instanceof PaywallResult.Purchased) || (paywallResult instanceof PaywallResult.Restored)) {
                                    Function0<Unit> completion2 = registerRequest2.getCompletion();
                                    if (completion2 != null) {
                                        completion2.invoke();
                                        unit = Unit.INSTANCE;
                                    }
                                } else {
                                    if (!(paywallResult instanceof PaywallResult.Declined)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    PaywallCloseReason closeReason = paywallInfo.getCloseReason();
                                    FeatureGatingBehavior featureGatingBehavior = paywallInfo.getFeatureGatingBehavior();
                                    if (closeReason.getStateShouldComplete() && Intrinsics.areEqual(featureGatingBehavior, FeatureGatingBehavior.NonGated.INSTANCE) && (completion = registerRequest2.getCompletion()) != null) {
                                        completion.invoke();
                                    }
                                    if (Intrinsics.areEqual(closeReason, PaywallCloseReason.WebViewFailedToLoad.INSTANCE) && Intrinsics.areEqual(featureGatingBehavior, FeatureGatingBehavior.Gated.INSTANCE)) {
                                        Throwable thPresentationError = InternalPresentationLogic.INSTANCE.presentationError("SWKPresentationError", 106, "Webview Failed", "Trying to present gated paywall but the webview could not load.");
                                        PaywallPresentationHandler handler4 = registerRequest2.getHandler();
                                        if (handler4 != null && (onErrorHandler$superwall_release2 = handler4.getOnErrorHandler$superwall_release()) != null) {
                                            onErrorHandler$superwall_release2.invoke(thPresentationError);
                                        }
                                    }
                                    unit = Unit.INSTANCE;
                                }
                            } else if (paywallState instanceof PaywallState.Skipped) {
                                PaywallSkippedReason paywallSkippedReason = ((PaywallState.Skipped) paywallState).getPaywallSkippedReason();
                                PaywallPresentationHandler handler5 = registerRequest2.getHandler();
                                if (handler5 != null && (onSkipHandler$superwall_release = handler5.getOnSkipHandler$superwall_release()) != null) {
                                    onSkipHandler$superwall_release.invoke(paywallSkippedReason);
                                }
                                Function0<Unit> completion3 = registerRequest2.getCompletion();
                                if (completion3 != null) {
                                    completion3.invoke();
                                    unit = Unit.INSTANCE;
                                }
                            } else {
                                if (!(paywallState instanceof PaywallState.PresentationError)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                PaywallPresentationHandler handler6 = registerRequest2.getHandler();
                                if (handler6 != null && (onErrorHandler$superwall_release = handler6.getOnErrorHandler$superwall_release()) != null) {
                                    onErrorHandler$superwall_release.invoke(((PaywallState.PresentationError) paywallState).getError());
                                    unit = Unit.INSTANCE;
                                }
                            }
                            new Either.Success(unit);
                        } catch (Throwable th) {
                            if (ErrorTrackingKt.shouldLog(th) && Superwall.INSTANCE.getInitialized()) {
                                ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th);
                            }
                            new Either.Failure(th);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.PublicPresentationKt$registerPaywall$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PublicPresentation.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.PublicPresentationKt$registerPaywall$2", f = "PublicPresentation.kt", i = {}, l = {203, 204}, m = "invokeSuspend", n = {}, s = {})
    static final class C57882 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<Unit> $collectionWillStart;
        final /* synthetic */ RegisterContext $context;
        final /* synthetic */ MutableSharedFlow<PaywallState> $publisher;
        final /* synthetic */ RegisterRequest $request;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57882(CompletableDeferred<Unit> completableDeferred, RegisterContext registerContext, RegisterRequest registerRequest, MutableSharedFlow<PaywallState> mutableSharedFlow, Continuation<? super C57882> continuation) {
            super(1, continuation);
            this.$collectionWillStart = completableDeferred;
            this.$context = registerContext;
            this.$request = registerRequest;
            this.$publisher = mutableSharedFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C57882(this.$collectionWillStart, this.$context, this.$request, this.$publisher, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C57882) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
        
            if (com.superwall.sdk.paywall.presentation.PublicPresentationKt.performTrackAndPresent(r13, r6, r12) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            RegisterContext registerContext;
            RegisterRequest registerRequest;
            MutableSharedFlow<PaywallState> mutableSharedFlow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            try {
            } catch (Throwable th) {
                if (ErrorTrackingKt.shouldLog(th) && Superwall.INSTANCE.getInitialized()) {
                    ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th);
                }
                new Either.Failure(th);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CompletableDeferred<Unit> completableDeferred = this.$collectionWillStart;
                registerContext = this.$context;
                registerRequest = this.$request;
                mutableSharedFlow = this.$publisher;
                this.L$0 = registerContext;
                this.L$1 = registerRequest;
                this.L$2 = mutableSharedFlow;
                this.label = 1;
                if (completableDeferred.await(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                new Either.Success(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            mutableSharedFlow = (MutableSharedFlow) this.L$2;
            registerRequest = (RegisterRequest) this.L$1;
            registerContext = (RegisterContext) this.L$0;
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<PaywallState> mutableSharedFlow2 = mutableSharedFlow;
            TrackAndPresentContext trackAndPresentContext = registerContext.getTrackAndPresentContext();
            String placement = registerRequest.getPlacement();
            Map<String, Object> params = registerRequest.getParams();
            PaywallOverrides paywallOverrides = registerRequest.getPaywallOverrides();
            if (registerRequest.getCompletion() == null) {
                z = false;
            }
            TrackAndPresentRequest trackAndPresentRequest = new TrackAndPresentRequest(placement, params, paywallOverrides, z, mutableSharedFlow2);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
        }
    }

    public static final Object dismiss(Superwall superwall, Continuation<? super Unit> continuation) {
        Object objDismissPaywall = dismissPaywall(new DismissParams(Dispatchers.getMain(), superwall.getPaywallView(), new PaywallResult.Declined(), PaywallCloseReason.SystemLogic.INSTANCE, new AnonymousClass2(null)), continuation);
        return objDismissPaywall == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDismissPaywall : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismiss$2, reason: invalid class name */
    /* JADX INFO: compiled from: PublicPresentation.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\n"}, d2 = {"<anonymous>", "", "view", "Lcom/superwall/sdk/paywall/view/PaywallView;", "result", "Lcom/superwall/sdk/paywall/presentation/internal/state/PaywallResult;", "reason", "Lcom/superwall/sdk/paywall/presentation/PaywallCloseReason;", "completion", "Lkotlin/Function0;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismiss$2", f = "PublicPresentation.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function5<PaywallView, PaywallResult, PaywallCloseReason, Function0<? extends Unit>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(5, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(PaywallView paywallView, PaywallResult paywallResult, PaywallCloseReason paywallCloseReason, Function0<Unit> function0, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = paywallView;
            anonymousClass2.L$1 = paywallResult;
            anonymousClass2.L$2 = paywallCloseReason;
            anonymousClass2.L$3 = function0;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(PaywallView paywallView, PaywallResult paywallResult, PaywallCloseReason paywallCloseReason, Function0<? extends Unit> function0, Continuation<? super Unit> continuation) {
            return invoke2(paywallView, paywallResult, paywallCloseReason, (Function0<Unit>) function0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (InternalPresentationKt.dismiss((PaywallView) this.L$0, (PaywallResult) this.L$1, (PaywallCloseReason) this.L$2, (Function0) this.L$3, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissSync$1, reason: invalid class name */
    /* JADX INFO: compiled from: PublicPresentation.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissSync$1", f = "PublicPresentation.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Superwall $this_dismissSync;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Superwall superwall, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_dismissSync = superwall;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_dismissSync, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PublicPresentationKt.dismiss(this.$this_dismissSync, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    public static final void dismissSync(Superwall superwall) throws InterruptedException {
        Intrinsics.checkNotNullParameter(superwall, "<this>");
        BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(superwall, null), 1, null);
    }

    public static final Object dismissForNextPaywall(Superwall superwall, Continuation<? super Unit> continuation) {
        Object objDismissPaywall = dismissPaywall(new DismissParams(Dispatchers.getMain(), superwall.getPaywallView(), new PaywallResult.Declined(), PaywallCloseReason.ForNextPaywall.INSTANCE, new C57832(null)), continuation);
        return objDismissPaywall == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDismissPaywall : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissForNextPaywall$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PublicPresentation.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\n"}, d2 = {"<anonymous>", "", "view", "Lcom/superwall/sdk/paywall/view/PaywallView;", "result", "Lcom/superwall/sdk/paywall/presentation/internal/state/PaywallResult;", "reason", "Lcom/superwall/sdk/paywall/presentation/PaywallCloseReason;", "completion", "Lkotlin/Function0;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissForNextPaywall$2", f = "PublicPresentation.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
    static final class C57832 extends SuspendLambda implements Function5<PaywallView, PaywallResult, PaywallCloseReason, Function0<? extends Unit>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        int label;

        C57832(Continuation<? super C57832> continuation) {
            super(5, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(PaywallView paywallView, PaywallResult paywallResult, PaywallCloseReason paywallCloseReason, Function0<Unit> function0, Continuation<? super Unit> continuation) {
            C57832 c57832 = new C57832(continuation);
            c57832.L$0 = paywallView;
            c57832.L$1 = paywallResult;
            c57832.L$2 = paywallCloseReason;
            c57832.L$3 = function0;
            return c57832.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(PaywallView paywallView, PaywallResult paywallResult, PaywallCloseReason paywallCloseReason, Function0<? extends Unit> function0, Continuation<? super Unit> continuation) {
            return invoke2(paywallView, paywallResult, paywallCloseReason, (Function0<Unit>) function0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (InternalPresentationKt.dismiss((PaywallView) this.L$0, (PaywallResult) this.L$1, (PaywallCloseReason) this.L$2, (Function0) this.L$3, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissSyncForNextPaywall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PublicPresentation.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.PublicPresentationKt$dismissSyncForNextPaywall$1", f = "PublicPresentation.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
    static final class C57851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Superwall $this_dismissSyncForNextPaywall;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57851(Superwall superwall, Continuation<? super C57851> continuation) {
            super(2, continuation);
            this.$this_dismissSyncForNextPaywall = superwall;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C57851(this.$this_dismissSyncForNextPaywall, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C57851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PublicPresentationKt.dismissForNextPaywall(this.$this_dismissSyncForNextPaywall, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    public static final void dismissSyncForNextPaywall(Superwall superwall) throws InterruptedException {
        Intrinsics.checkNotNullParameter(superwall, "<this>");
        BuildersKt__BuildersKt.runBlocking$default(null, new C57851(superwall, null), 1, null);
    }

    public static /* synthetic */ void register$default(Superwall superwall, String str, Map map, PaywallPresentationHandler paywallPresentationHandler, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            paywallPresentationHandler = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        register(superwall, str, map, paywallPresentationHandler, function0);
    }

    public static final void register(Superwall superwall, String placement, Map<String, ? extends Object> map, PaywallPresentationHandler paywallPresentationHandler, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(superwall, "<this>");
        Intrinsics.checkNotNullParameter(placement, "placement");
        internallyRegister(superwall, placement, map, paywallPresentationHandler, function0);
    }

    static /* synthetic */ void internallyRegister$default(Superwall superwall, String str, Map map, PaywallPresentationHandler paywallPresentationHandler, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            paywallPresentationHandler = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        internallyRegister(superwall, str, map, paywallPresentationHandler, function0);
    }

    private static final void internallyRegister(final Superwall superwall, String str, Map<String, ? extends Object> map, PaywallPresentationHandler paywallPresentationHandler, Function0<Unit> function0) {
        registerPaywall(new RegisterContext(Dispatchers.getMain(), CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), superwall.getSerialTaskManager(), new TrackAndPresentContext(new PublicPresentationKt$internallyRegister$registerContext$1(superwall, null), new Function4() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return PublicPresentationKt.internallyRegister$lambda$3(superwall, (PresentationInfo) obj, (PaywallOverrides) obj2, ((Boolean) obj3).booleanValue(), (PresentationRequestType) obj4);
            }
        }, new Function0() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(superwall.isPaywallPresented());
            }
        }, new PublicPresentationKt$internallyRegister$registerContext$4(superwall, null)), new Function2() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PublicPresentationKt.internallyRegister$lambda$5(superwall, (String) obj, (Function2) obj2);
            }
        }, new Function1() { // from class: com.superwall.sdk.paywall.presentation.PublicPresentationKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PublicPresentationKt.internallyRegister$lambda$6(superwall, (String) obj);
            }
        }), new RegisterRequest(str, map, paywallPresentationHandler, function0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PresentationRequest internallyRegister$lambda$3(Superwall superwall, PresentationInfo info, PaywallOverrides paywallOverrides, boolean z, PresentationRequestType type) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(type, "type");
        return RequestFactory.DefaultImpls.makePresentationRequest$default(superwall.getDependencyContainer$superwall_release(), info, paywallOverrides, null, null, null, z, type, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit internallyRegister$lambda$5(Superwall superwall, String paywallId, Function2 callbackHandler) {
        Intrinsics.checkNotNullParameter(paywallId, "paywallId");
        Intrinsics.checkNotNullParameter(callbackHandler, "callbackHandler");
        superwall.getDependencyContainer$superwall_release().getCustomCallbackRegistry().register(paywallId, callbackHandler);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit internallyRegister$lambda$6(Superwall superwall, String paywallId) {
        Intrinsics.checkNotNullParameter(paywallId, "paywallId");
        superwall.getDependencyContainer$superwall_release().getCustomCallbackRegistry().unregister(paywallId);
        return Unit.INSTANCE;
    }
}
