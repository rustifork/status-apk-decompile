package com.superwall.sdk.paywall.presentation.internal.operators;

import android.app.Activity;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.analytics.internal.TrackingKt;
import com.superwall.sdk.analytics.internal.trackable.InternalSuperwallEvent;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.models.triggers.InternalTriggerResult;
import com.superwall.sdk.paywall.presentation.internal.InternalPresentationLogic;
import com.superwall.sdk.paywall.presentation.internal.PaywallPresentationRequestStatusReason;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequest;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequestType;
import com.superwall.sdk.paywall.presentation.internal.request.PresentationInfo;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallState;
import com.superwall.sdk.paywall.presentation.rule_logic.RuleEvaluationOutcome;
import com.superwall.sdk.paywall.view.PaywallView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: GetPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001at\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2(\u0010\u000b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H\u0080@¢\u0006\u0002\u0010\u0013\u001a\"\u0010\u000b\u001a\u00020\u000f*\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\rH\u0080@¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"getPresenterIfNecessary", "Landroid/app/Activity;", "paywallView", "Lcom/superwall/sdk/paywall/view/PaywallView;", "rulesOutcome", "Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;", "request", "Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;", "paywallStatePublisher", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/superwall/sdk/paywall/presentation/internal/state/PaywallState;", "attemptTriggerFire", "Lkotlin/Function3;", "Lcom/superwall/sdk/models/triggers/InternalTriggerResult;", "Lkotlin/coroutines/Continuation;", "", "", "activity", "Lkotlin/Function0;", "(Lcom/superwall/sdk/paywall/view/PaywallView;Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;Lkotlinx/coroutines/flow/MutableSharedFlow;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/superwall/sdk/Superwall;", "triggerResult", "(Lcom/superwall/sdk/Superwall;Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;Lcom/superwall/sdk/models/triggers/InternalTriggerResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "superwall_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GetPresenterKt {

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.GetPresenterKt$attemptTriggerFire$1, reason: invalid class name */
    /* JADX INFO: compiled from: GetPresenter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.GetPresenterKt", f = "GetPresenter.kt", i = {}, l = {111}, m = "attemptTriggerFire", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetPresenterKt.attemptTriggerFire(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.GetPresenterKt$getPresenterIfNecessary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GetPresenter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.GetPresenterKt", f = "GetPresenter.kt", i = {1, 1}, l = {43, 60, 81}, m = "getPresenterIfNecessary", n = {"paywallStatePublisher", "activity"}, s = {"L$0", "L$1"})
    static final class C57981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C57981(Continuation<? super C57981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetPresenterKt.getPresenterIfNecessary(null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        if (r1.emit(r2, r3) == r4) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getPresenterIfNecessary(PaywallView paywallView, RuleEvaluationOutcome ruleEvaluationOutcome, PresentationRequest presentationRequest, MutableSharedFlow<PaywallState> mutableSharedFlow, Function3<? super PresentationRequest, ? super InternalTriggerResult, ? super Continuation<? super Unit>, ? extends Object> function3, Function0<? extends Activity> function0, Continuation<? super Activity> continuation) throws PaywallPresentationRequestStatusReason.NoPresenter {
        C57981 c57981;
        MutableSharedFlow mutableSharedFlow2;
        Function0<? extends Activity> function02;
        Activity activityInvoke;
        if (continuation instanceof C57981) {
            c57981 = (C57981) continuation;
            if ((c57981.label & Integer.MIN_VALUE) != 0) {
                c57981.label -= Integer.MIN_VALUE;
            } else {
                c57981 = new C57981(continuation);
            }
        }
        Object obj = c57981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57981.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return null;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new PaywallPresentationRequestStatusReason.NoPresenter();
            }
            function02 = (Function0) c57981.L$1;
            mutableSharedFlow2 = (MutableSharedFlow) c57981.L$0;
            ResultKt.throwOnFailure(obj);
            activityInvoke = function02.invoke();
            if (activityInvoke == null) {
                return activityInvoke;
            }
            Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.paywallPresentation, "Current Activity is null, can't present paywall", null, null, 24, null);
            PaywallState.PresentationError presentationError = new PaywallState.PresentationError(InternalPresentationLogic.INSTANCE.presentationError("SWPresentationError", 103, "No Activity to present paywall on", "This usually happens when you call this method before a window was made key and visible."));
            if (mutableSharedFlow2 != null) {
                c57981.L$0 = null;
                c57981.L$1 = null;
                c57981.label = 3;
            }
            throw new PaywallPresentationRequestStatusReason.NoPresenter();
        }
        ResultKt.throwOnFailure(obj);
        PresentationRequestType type = presentationRequest.getFlags().getType();
        if (type instanceof PresentationRequestType.GetPaywall) {
            InternalTriggerResult triggerResult = ruleEvaluationOutcome.getTriggerResult();
            c57981.label = 1;
            if (function3.invoke(presentationRequest, triggerResult, c57981) != coroutine_suspended) {
                return null;
            }
        } else {
            if ((type instanceof PresentationRequestType.GetImplicitPresentationResult) || (type instanceof PresentationRequestType.GetPresentationResult) || (type instanceof PresentationRequestType.ConfirmAllAssignments)) {
                return null;
            }
            boolean z = type instanceof PresentationRequestType.Presentation;
            InternalTriggerResult triggerResult2 = ruleEvaluationOutcome.getTriggerResult();
            c57981.L$0 = mutableSharedFlow;
            c57981.L$1 = function0;
            c57981.label = 2;
            if (function3.invoke(presentationRequest, triggerResult2, c57981) != coroutine_suspended) {
                mutableSharedFlow2 = mutableSharedFlow;
                function02 = function0;
                activityInvoke = function02.invoke();
                if (activityInvoke == null) {
                }
            }
        }
        return coroutine_suspended;
    }

    public static /* synthetic */ Object getPresenterIfNecessary$default(PaywallView paywallView, RuleEvaluationOutcome ruleEvaluationOutcome, PresentationRequest presentationRequest, MutableSharedFlow mutableSharedFlow, Function3 function3, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            mutableSharedFlow = null;
        }
        return getPresenterIfNecessary(paywallView, ruleEvaluationOutcome, presentationRequest, mutableSharedFlow, function3, function0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object attemptTriggerFire(Superwall superwall, PresentationRequest presentationRequest, InternalTriggerResult internalTriggerResult, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
            String eventName = presentationRequest.getPresentationInfo().getEventName();
            if (eventName == null) {
                return Unit.INSTANCE;
            }
            PresentationInfo presentationInfo = presentationRequest.getPresentationInfo();
            if ((presentationInfo instanceof PresentationInfo.ExplicitTrigger) || (presentationInfo instanceof PresentationInfo.ImplicitTrigger)) {
                if ((internalTriggerResult instanceof InternalTriggerResult.Error) || (internalTriggerResult instanceof InternalTriggerResult.PlacementNotFound)) {
                    return Unit.INSTANCE;
                }
            } else if (!(presentationInfo instanceof PresentationInfo.FromIdentifier)) {
                throw new NoWhenBranchMatchedException();
            }
            InternalSuperwallEvent.TriggerFire triggerFire = new InternalSuperwallEvent.TriggerFire(internalTriggerResult, eventName, null, 4, null);
            anonymousClass1.label = 1;
            if (TrackingKt.track(superwall, triggerFire, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Result) obj).getValue();
        }
        return Unit.INSTANCE;
    }
}
