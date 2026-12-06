package com.superwall.sdk.paywall.presentation.internal.operators;

import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.models.triggers.Experiment;
import com.superwall.sdk.models.triggers.InternalTriggerResult;
import com.superwall.sdk.models.triggers.TriggerRuleOccurrence;
import com.superwall.sdk.paywall.presentation.internal.PaywallPresentationRequestStatusReason;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequest;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequestType;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallSkippedReason;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallState;
import com.superwall.sdk.paywall.presentation.rule_logic.RuleEvaluationOutcome;
import com.superwall.sdk.storage.LocalStorage;
import com.superwall.sdk.storage.core_data.CoreDataManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: GetExperiment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u0007\u001a\u0096\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122H\b\u0002\u0010\u0000\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0013H\u0080@¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"activateSession", "", "Lcom/superwall/sdk/Superwall;", "request", "Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;", "rulesOutcome", "Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;", "(Lcom/superwall/sdk/Superwall;Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExperiment", "Lcom/superwall/sdk/models/triggers/Experiment;", "debugInfo", "", "", "", "paywallStatePublisher", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/superwall/sdk/paywall/presentation/internal/state/PaywallState;", "storage", "Lcom/superwall/sdk/storage/LocalStorage;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "(Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;Ljava/util/Map;Lkotlinx/coroutines/flow/MutableSharedFlow;Lcom/superwall/sdk/storage/LocalStorage;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "superwall_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GetExperimentKt {

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.GetExperimentKt$getExperiment$1, reason: invalid class name */
    /* JADX INFO: compiled from: GetExperiment.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.GetExperimentKt", f = "GetExperiment.kt", i = {0, 0, 0, 1, 2, 3, 4, 5}, l = {62, 68, 78, 80, JpegTranscoderUtils.DEFAULT_JPEG_QUALITY, 101}, m = "getExperiment", n = {"rulesOutcome", "paywallStatePublisher", "storage", "errorType", "paywallStatePublisher", "errorType", "errorType", "errorType"}, s = {"L$0", "L$1", "L$2", "L$0", "L$0", "L$0", "L$0", "L$0"})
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
            return GetExperimentKt.getExperiment(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object activateSession(Superwall superwall, PresentationRequest presentationRequest, RuleEvaluationOutcome ruleEvaluationOutcome, Continuation<? super Unit> continuation) {
        if (Intrinsics.areEqual(presentationRequest.getFlags().getType(), PresentationRequestType.GetImplicitPresentationResult.INSTANCE) || Intrinsics.areEqual(presentationRequest.getFlags().getType(), PresentationRequestType.GetPresentationResult.INSTANCE)) {
            return Unit.INSTANCE;
        }
        Object objAttemptTriggerFire = GetPresenterKt.attemptTriggerFire(superwall, presentationRequest, ruleEvaluationOutcome.getTriggerResult(), continuation);
        return objAttemptTriggerFire == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAttemptTriggerFire : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0103, code lost:
    
        if (r0.emit(r2, r5) == r6) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object getExperiment(PresentationRequest presentationRequest, RuleEvaluationOutcome ruleEvaluationOutcome, Map<String, ? extends Object> map, MutableSharedFlow<PaywallState> mutableSharedFlow, LocalStorage localStorage, Function3<? super PresentationRequest, ? super RuleEvaluationOutcome, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Experiment> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        MutableSharedFlow mutableSharedFlow2;
        LocalStorage localStorage2;
        TriggerRuleOccurrence unsavedOccurrence;
        RuleEvaluationOutcome ruleEvaluationOutcome2 = ruleEvaluationOutcome;
        MutableSharedFlow mutableSharedFlow3 = mutableSharedFlow;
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
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                InternalTriggerResult triggerResult = ruleEvaluationOutcome2.getTriggerResult();
                if (triggerResult instanceof InternalTriggerResult.Paywall) {
                    return ((InternalTriggerResult.Paywall) ruleEvaluationOutcome2.getTriggerResult()).getExperiment();
                }
                if (triggerResult instanceof InternalTriggerResult.Holdout) {
                    anonymousClass1.L$0 = ruleEvaluationOutcome2;
                    anonymousClass1.L$1 = mutableSharedFlow3;
                    anonymousClass1.L$2 = localStorage;
                    anonymousClass1.label = 1;
                    if (function3.invoke(presentationRequest, ruleEvaluationOutcome2, anonymousClass1) != coroutine_suspended) {
                        localStorage2 = localStorage;
                        unsavedOccurrence = ruleEvaluationOutcome2.getUnsavedOccurrence();
                        if (unsavedOccurrence != null) {
                            CoreDataManager.save$default(localStorage2.getCoreDataManager(), unsavedOccurrence, null, 2, null);
                        }
                        PaywallPresentationRequestStatusReason.Holdout holdout = new PaywallPresentationRequestStatusReason.Holdout(((InternalTriggerResult.Holdout) ruleEvaluationOutcome2.getTriggerResult()).getExperiment());
                        if (mutableSharedFlow3 == null) {
                            PaywallState.Skipped skipped = new PaywallState.Skipped(new PaywallSkippedReason.Holdout(((InternalTriggerResult.Holdout) ruleEvaluationOutcome2.getTriggerResult()).getExperiment()));
                            anonymousClass1.L$0 = holdout;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 2;
                            if (mutableSharedFlow3.emit(skipped, anonymousClass1) != coroutine_suspended) {
                                throw holdout;
                            }
                        } else {
                            throw holdout;
                        }
                    }
                } else if (triggerResult instanceof InternalTriggerResult.NoAudienceMatch) {
                    anonymousClass1.L$0 = mutableSharedFlow3;
                    anonymousClass1.label = 3;
                    if (function3.invoke(presentationRequest, ruleEvaluationOutcome2, anonymousClass1) != coroutine_suspended) {
                        mutableSharedFlow2 = mutableSharedFlow3;
                        PaywallPresentationRequestStatusReason.NoAudienceMatch noAudienceMatch = new PaywallPresentationRequestStatusReason.NoAudienceMatch();
                        if (mutableSharedFlow2 != null) {
                            PaywallState.Skipped skipped2 = new PaywallState.Skipped(new PaywallSkippedReason.NoAudienceMatch());
                            anonymousClass1.L$0 = noAudienceMatch;
                            anonymousClass1.label = 4;
                            break;
                        }
                        throw noAudienceMatch;
                    }
                } else if (triggerResult instanceof InternalTriggerResult.PlacementNotFound) {
                    PaywallPresentationRequestStatusReason.PlacementNotFound placementNotFound = new PaywallPresentationRequestStatusReason.PlacementNotFound();
                    if (mutableSharedFlow3 != null) {
                        PaywallState.Skipped skipped3 = new PaywallState.Skipped(new PaywallSkippedReason.PlacementNotFound());
                        anonymousClass1.L$0 = placementNotFound;
                        anonymousClass1.label = 5;
                        if (mutableSharedFlow3.emit(skipped3, anonymousClass1) != coroutine_suspended) {
                            throw placementNotFound;
                        }
                    } else {
                        throw placementNotFound;
                    }
                } else {
                    if (!(triggerResult instanceof InternalTriggerResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (Intrinsics.areEqual(presentationRequest.getFlags().getType(), PresentationRequestType.GetImplicitPresentationResult.INSTANCE) || Intrinsics.areEqual(presentationRequest.getFlags().getType(), PresentationRequestType.GetPresentationResult.INSTANCE)) {
                        Logger.INSTANCE.debug(LogLevel.error, LogScope.paywallPresentation, "Error Getting Paywall view", map, ((InternalTriggerResult.Error) ruleEvaluationOutcome2.getTriggerResult()).getError());
                    }
                    PaywallPresentationRequestStatusReason.NoPaywallView noPaywallView = new PaywallPresentationRequestStatusReason.NoPaywallView(null, 1, null);
                    if (mutableSharedFlow3 != null) {
                        PaywallState.PresentationError presentationError = new PaywallState.PresentationError(((InternalTriggerResult.Error) ruleEvaluationOutcome2.getTriggerResult()).getError());
                        anonymousClass1.L$0 = noPaywallView;
                        anonymousClass1.label = 6;
                        if (mutableSharedFlow3.emit(presentationError, anonymousClass1) != coroutine_suspended) {
                            throw noPaywallView;
                        }
                    } else {
                        throw noPaywallView;
                    }
                }
                return coroutine_suspended;
            case 1:
                localStorage2 = (LocalStorage) anonymousClass1.L$2;
                MutableSharedFlow mutableSharedFlow4 = (MutableSharedFlow) anonymousClass1.L$1;
                RuleEvaluationOutcome ruleEvaluationOutcome3 = (RuleEvaluationOutcome) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                mutableSharedFlow3 = mutableSharedFlow4;
                ruleEvaluationOutcome2 = ruleEvaluationOutcome3;
                unsavedOccurrence = ruleEvaluationOutcome2.getUnsavedOccurrence();
                if (unsavedOccurrence != null) {
                }
                PaywallPresentationRequestStatusReason.Holdout holdout2 = new PaywallPresentationRequestStatusReason.Holdout(((InternalTriggerResult.Holdout) ruleEvaluationOutcome2.getTriggerResult()).getExperiment());
                if (mutableSharedFlow3 == null) {
                }
                break;
            case 2:
            case 4:
            case 5:
            case 6:
                PaywallPresentationRequestStatusReason paywallPresentationRequestStatusReason = (PaywallPresentationRequestStatusReason) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                throw paywallPresentationRequestStatusReason;
            case 3:
                mutableSharedFlow2 = (MutableSharedFlow) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                PaywallPresentationRequestStatusReason.NoAudienceMatch noAudienceMatch2 = new PaywallPresentationRequestStatusReason.NoAudienceMatch();
                if (mutableSharedFlow2 != null) {
                }
                throw noAudienceMatch2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.GetExperimentKt$getExperiment$2, reason: invalid class name */
    /* JADX INFO: compiled from: GetExperiment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "request", "Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;", "outcome", "Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.GetExperimentKt$getExperiment$2", f = "GetExperiment.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<PresentationRequest, RuleEvaluationOutcome, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PresentationRequest presentationRequest, RuleEvaluationOutcome ruleEvaluationOutcome, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = presentationRequest;
            anonymousClass2.L$1 = ruleEvaluationOutcome;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PresentationRequest presentationRequest = (PresentationRequest) this.L$0;
                RuleEvaluationOutcome ruleEvaluationOutcome = (RuleEvaluationOutcome) this.L$1;
                this.L$0 = null;
                this.label = 1;
                if (GetExperimentKt.activateSession(Superwall.INSTANCE.getInstance(), presentationRequest, ruleEvaluationOutcome, this) == coroutine_suspended) {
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

    public static /* synthetic */ Object getExperiment$default(PresentationRequest presentationRequest, RuleEvaluationOutcome ruleEvaluationOutcome, Map map, MutableSharedFlow mutableSharedFlow, LocalStorage localStorage, Function3 function3, Continuation continuation, int i, Object obj) throws Throwable {
        if ((i & 8) != 0) {
            mutableSharedFlow = null;
        }
        if ((i & 32) != 0) {
            function3 = new AnonymousClass2(null);
        }
        return getExperiment(presentationRequest, ruleEvaluationOutcome, map, mutableSharedFlow, localStorage, function3, continuation);
    }
}
