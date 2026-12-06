package com.superwall.sdk.paywall.presentation.internal.operators;

import com.superwall.sdk.billing.BillingError;
import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.misc.Either;
import com.superwall.sdk.models.events.EventData;
import com.superwall.sdk.models.triggers.Experiment;
import com.superwall.sdk.paywall.manager.PaywallManager;
import com.superwall.sdk.paywall.presentation.internal.PaywallPresentationRequestStatusReason;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequest;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequestType;
import com.superwall.sdk.paywall.presentation.internal.request.PaywallOverrides;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallState;
import com.superwall.sdk.paywall.presentation.rule_logic.RuleEvaluationOutcome;
import com.superwall.sdk.paywall.request.PaywallRequest;
import com.superwall.sdk.paywall.request.ResponseIdentifiers;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.paywall.view.delegate.PaywallViewDelegateAdapter;
import com.superwall.sdk.paywall.view.webview.WebviewChecker;
import com.superwall.sdk.storage.LocalStorage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: GetPaywallVC.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u001aR\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0080@¢\u0006\u0002\u0010\u0010\u001a:\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0082@¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"getPaywallView", "Lkotlin/Result;", "Lcom/superwall/sdk/paywall/view/PaywallView;", "request", "Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;", "rulesOutcome", "Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;", "debugInfo", "", "", "", "paywallStatePublisher", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/superwall/sdk/paywall/presentation/internal/state/PaywallState;", "dependencyContainer", "Lcom/superwall/sdk/dependencies/DependencyContainer;", "(Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;Ljava/util/Map;Lkotlinx/coroutines/flow/MutableSharedFlow;Lcom/superwall/sdk/dependencies/DependencyContainer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "presentationFailure", "", "error", "(Ljava/lang/Throwable;Ljava/util/Map;Lkotlinx/coroutines/flow/MutableSharedFlow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "superwall_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GetPaywallVCKt {

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.GetPaywallVCKt$getPaywallView$1, reason: invalid class name */
    /* JADX INFO: compiled from: GetPaywallVC.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.GetPaywallVCKt", f = "GetPaywallVC.kt", i = {0, 0, 0, 0, 1, 1}, l = {28, 64, 87}, m = "getPaywallView", n = {"request", "debugInfo", "paywallStatePublisher", "dependencyContainer", "debugInfo", "paywallStatePublisher"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object paywallView = GetPaywallVCKt.getPaywallView(null, null, null, null, null, this);
            return paywallView == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? paywallView : Result.m15023boximpl(paywallView);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.GetPaywallVCKt$presentationFailure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GetPaywallVC.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.GetPaywallVCKt", f = "GetPaywallVC.kt", i = {0}, l = {103}, m = "presentationFailure", n = {"error"}, s = {"L$0"})
    static final class C57971 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C57971(Continuation<? super C57971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetPaywallVCKt.presentationFailure(null, null, null, this);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(3:13|67|68)(2:14|15))(7:16|72|17|45|(1:47)(2:48|(1:50)(2:56|57))|51|(1:53)(2:54|55)))(1:21))(3:22|(1:25)|66)|26|(1:28)(1:29)|30|69|31|(1:36)(1:35)|37|(6:39|40|70|41|(5:44|45|(0)(0)|51|(0)(0))|66)(2:60|61)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01a3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01b6, code lost:
    
        if (r0 == r1) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0144 A[Catch: all -> 0x004a, TryCatch #2 {all -> 0x004a, blocks: (B:17:0x0045, B:45:0x013e, B:47:0x0144, B:51:0x0165, B:54:0x016c, B:55:0x0173, B:48:0x0151, B:50:0x0155, B:56:0x0174, B:57:0x0179), top: B:72:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0151 A[Catch: all -> 0x004a, TryCatch #2 {all -> 0x004a, blocks: (B:17:0x0045, B:45:0x013e, B:47:0x0144, B:51:0x0165, B:54:0x016c, B:55:0x0173, B:48:0x0151, B:50:0x0155, B:56:0x0174, B:57:0x0179), top: B:72:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016c A[Catch: all -> 0x004a, TryCatch #2 {all -> 0x004a, blocks: (B:17:0x0045, B:45:0x013e, B:47:0x0144, B:51:0x0165, B:54:0x016c, B:55:0x0173, B:48:0x0151, B:50:0x0155, B:56:0x0174, B:57:0x0179), top: B:72:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getPaywallView(PresentationRequest presentationRequest, RuleEvaluationOutcome ruleEvaluationOutcome, Map<String, ? extends Object> map, MutableSharedFlow<PaywallState> mutableSharedFlow, DependencyContainer dependencyContainer, Continuation<? super Result<PaywallView>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        DependencyContainer dependencyContainer2;
        PresentationRequest presentationRequest2;
        Map<String, ? extends Object> map2;
        Object obj;
        MutableSharedFlow<PaywallState> mutableSharedFlow2;
        MutableSharedFlow<PaywallState> mutableSharedFlow3;
        Map<String, ? extends Object> map3;
        Either either;
        Object objM15024constructorimpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object paywallView = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(paywallView);
            LocalStorage storage = dependencyContainer.getStorage();
            anonymousClass12.L$0 = presentationRequest;
            anonymousClass12.L$1 = map;
            anonymousClass12.L$2 = mutableSharedFlow;
            dependencyContainer2 = dependencyContainer;
            anonymousClass12.L$3 = dependencyContainer2;
            anonymousClass12.label = 1;
            Object experiment$default = GetExperimentKt.getExperiment$default(presentationRequest, ruleEvaluationOutcome, map, mutableSharedFlow, storage, null, anonymousClass12, 32, null);
            if (experiment$default != coroutine_suspended) {
                presentationRequest2 = presentationRequest;
                map2 = map;
                obj = experiment$default;
                mutableSharedFlow2 = mutableSharedFlow;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            DependencyContainer dependencyContainer3 = (DependencyContainer) anonymousClass12.L$3;
            mutableSharedFlow2 = (MutableSharedFlow) anonymousClass12.L$2;
            map2 = (Map) anonymousClass12.L$1;
            presentationRequest2 = (PresentationRequest) anonymousClass12.L$0;
            ResultKt.throwOnFailure(paywallView);
            obj = paywallView;
            dependencyContainer2 = dependencyContainer3;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(paywallView);
                return Result.m15024constructorimpl(ResultKt.createFailure((Throwable) paywallView));
            }
            mutableSharedFlow3 = (MutableSharedFlow) anonymousClass12.L$1;
            map3 = (Map) anonymousClass12.L$0;
            try {
                ResultKt.throwOnFailure(paywallView);
                either = (Either) paywallView;
                if (!(either instanceof Either.Success)) {
                    Result.Companion companion = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(((Either.Success) either).getValue());
                } else {
                    if (!(either instanceof Either.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(((Either.Failure) either).getError()));
                }
                if (!Result.m15031isSuccessimpl(objM15024constructorimpl)) {
                    return objM15024constructorimpl;
                }
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
                Intrinsics.checkNotNull(thM15027exceptionOrNullimpl);
                throw thM15027exceptionOrNullimpl;
            } catch (Throwable th) {
                th = th;
                Result.Companion companion3 = Result.INSTANCE;
                anonymousClass12.L$0 = null;
                anonymousClass12.L$1 = null;
                anonymousClass12.L$2 = null;
                anonymousClass12.L$3 = null;
                anonymousClass12.label = 3;
                paywallView = presentationFailure(th, map3, mutableSharedFlow3, anonymousClass12);
            }
        }
        Experiment experiment = (Experiment) obj;
        ResponseIdentifiers responseIdentifiers = new ResponseIdentifiers(experiment.getVariant().getPaywallId(), experiment);
        EventData eventData = presentationRequest2.getPresentationInfo().getEventData();
        PaywallOverrides paywallOverrides = presentationRequest2.getPaywallOverrides();
        DependencyContainer dependencyContainer4 = dependencyContainer2;
        PaywallRequest paywallRequestMakePaywallRequest = dependencyContainer4.makePaywallRequest(eventData, responseIdentifiers, new PaywallRequest.Overrides(paywallOverrides != null ? paywallOverrides.getProductsByName() : null, presentationRequest2.getPresentationInfo().getFreeTrialOverride()), presentationRequest2.getFlags().isDebuggerLaunched(), presentationRequest2.getPresentationSourceType());
        boolean z = (Intrinsics.areEqual(presentationRequest2.getFlags().getType(), PresentationRequestType.GetImplicitPresentationResult.INSTANCE) || Intrinsics.areEqual(presentationRequest2.getFlags().getType(), PresentationRequestType.GetPresentationResult.INSTANCE)) ? false : true;
        PaywallViewDelegateAdapter paywallViewDelegateAdapter = presentationRequest2.getFlags().getType().getPaywallViewDelegateAdapter();
        if (WebviewChecker.INSTANCE.getWebviewExists()) {
            PaywallManager paywallManager = dependencyContainer4.getPaywallManager();
            anonymousClass12.L$0 = map2;
            anonymousClass12.L$1 = mutableSharedFlow2;
            anonymousClass12.L$2 = null;
            anonymousClass12.L$3 = null;
            anonymousClass12.label = 2;
            try {
                paywallView = paywallManager.getPaywallView(paywallRequestMakePaywallRequest, z, false, paywallViewDelegateAdapter, anonymousClass12);
                if (paywallView != coroutine_suspended) {
                    either = (Either) paywallView;
                    if (!(either instanceof Either.Success)) {
                    }
                    if (!Result.m15031isSuccessimpl(objM15024constructorimpl)) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                anonymousClass12 = anonymousClass12;
                mutableSharedFlow3 = mutableSharedFlow2;
                map3 = map2;
                Result.Companion companion32 = Result.INSTANCE;
                anonymousClass12.L$0 = null;
                anonymousClass12.L$1 = null;
                anonymousClass12.L$2 = null;
                anonymousClass12.L$3 = null;
                anonymousClass12.label = 3;
                paywallView = presentationFailure(th, map3, mutableSharedFlow3, anonymousClass12);
            }
            return coroutine_suspended;
        }
        Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.paywallPresentation, "Paywalls cannot be presented because the Android System WebView has been disabled by the user.", null, null, 24, null);
        Result.Companion companion4 = Result.INSTANCE;
        return Result.m15024constructorimpl(ResultKt.createFailure(new PaywallPresentationRequestStatusReason.NoPaywallView(null, 1, null)));
    }

    public static /* synthetic */ Object getPaywallView$default(PresentationRequest presentationRequest, RuleEvaluationOutcome ruleEvaluationOutcome, Map map, MutableSharedFlow mutableSharedFlow, DependencyContainer dependencyContainer, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            mutableSharedFlow = null;
        }
        return getPaywallView(presentationRequest, ruleEvaluationOutcome, map, mutableSharedFlow, dependencyContainer, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object presentationFailure(Throwable th, Map<String, ? extends Object> map, MutableSharedFlow<PaywallState> mutableSharedFlow, Continuation<? super Throwable> continuation) {
        C57971 c57971;
        Throwable th2;
        if (continuation instanceof C57971) {
            c57971 = (C57971) continuation;
            if ((c57971.label & Integer.MIN_VALUE) != 0) {
                c57971.label -= Integer.MIN_VALUE;
            } else {
                c57971 = new C57971(continuation);
            }
        }
        Object obj = c57971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57971.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Logger.INSTANCE.debug(LogLevel.error, LogScope.paywallPresentation, "Error Getting Paywall View", map, th);
            if (mutableSharedFlow != null) {
                PaywallState presentationError = new PaywallState.PresentationError(th);
                c57971.L$0 = th;
                c57971.label = 1;
                if (mutableSharedFlow.emit(presentationError, c57971) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            th2 = th;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th2 = (Throwable) c57971.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (th2 instanceof BillingError) {
            return new PaywallPresentationRequestStatusReason.SubscriptionStatusTimeout("Google Play Billing is not available or has an error: " + th2.getMessage());
        }
        return new PaywallPresentationRequestStatusReason.NoPaywallView("The paywall view could not be created: " + th2.getMessage());
    }
}
