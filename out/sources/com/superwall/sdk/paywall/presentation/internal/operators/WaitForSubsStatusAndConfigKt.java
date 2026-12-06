package com.superwall.sdk.paywall.presentation.internal.operators;

import com.superwall.sdk.Superwall;
import com.superwall.sdk.analytics.internal.trackable.InternalSuperwallEvent;
import com.superwall.sdk.config.models.ConfigState;
import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.identity.IdentityState;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.paywall.presentation.internal.InternalPresentationLogic;
import com.superwall.sdk.paywall.presentation.internal.PaywallPresentationRequestStatus;
import com.superwall.sdk.paywall.presentation.internal.PaywallPresentationRequestStatusReason;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequest;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallState;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: WaitForSubsStatusAndConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0080@¢\u0006\u0002\u0010\u0006\u001a4\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0080@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"configOrThrow", "", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/superwall/sdk/config/models/ConfigState;", "retriesLeft", "", "(Lkotlinx/coroutines/flow/StateFlow;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForEntitlementsAndConfig", "request", "Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;", "paywallStatePublisher", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/superwall/sdk/paywall/presentation/internal/state/PaywallState;", "dependencyContainer", "Lcom/superwall/sdk/dependencies/DependencyContainer;", "(Lcom/superwall/sdk/paywall/presentation/internal/PresentationRequest;Lkotlinx/coroutines/flow/MutableSharedFlow;Lcom/superwall/sdk/dependencies/DependencyContainer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "superwall_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WaitForSubsStatusAndConfigKt {

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$configOrThrow$1, reason: invalid class name */
    /* JADX INFO: compiled from: WaitForSubsStatusAndConfig.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt", f = "WaitForSubsStatusAndConfig.kt", i = {0, 0}, l = {36, 43}, m = "configOrThrow", n = {"$this$configOrThrow", "retriesLeft"}, s = {"L$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return WaitForSubsStatusAndConfigKt.configOrThrow(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WaitForSubsStatusAndConfig.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt", f = "WaitForSubsStatusAndConfig.kt", i = {0, 0, 0, 2, 2, 2}, l = {56, 88, 107, 135, 154}, m = "waitForEntitlementsAndConfig", n = {"request", "paywallStatePublisher", "dependencyContainer", "request", "paywallStatePublisher", "dependencyContainer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C57991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C57991(Continuation<? super C57991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitForSubsStatusAndConfigKt.waitForEntitlementsAndConfig(null, null, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.m16547withTimeoutKLykuaI(r6, r10, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        if (configOrThrow(r8, r9 - 1, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object configOrThrow(StateFlow<? extends ConfigState> stateFlow, int i, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        long duration;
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
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (i > 0) {
                    Duration.Companion companion = Duration.INSTANCE;
                    duration = DurationKt.toDuration(1, DurationUnit.SECONDS);
                } else {
                    Duration.Companion companion2 = Duration.INSTANCE;
                    duration = DurationKt.toDuration(5, DurationUnit.SECONDS);
                }
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(stateFlow, null);
                anonymousClass1.L$0 = stateFlow;
                anonymousClass1.I$0 = i;
                anonymousClass1.label = 1;
            } else if (i2 == 1) {
                int i3 = anonymousClass1.I$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (TimeoutCancellationException e) {
            if (i > 0) {
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 2;
            } else {
                throw e;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object configOrThrow$default(StateFlow stateFlow, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return configOrThrow(stateFlow, i, continuation);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$configOrThrow$2, reason: invalid class name */
    /* JADX INFO: compiled from: WaitForSubsStatusAndConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/superwall/sdk/config/models/ConfigState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$configOrThrow$2", f = "WaitForSubsStatusAndConfig.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ConfigState>, Object> {
        final /* synthetic */ StateFlow<ConfigState> $this_configOrThrow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(StateFlow<? extends ConfigState> stateFlow, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_configOrThrow = stateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_configOrThrow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ConfigState> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$configOrThrow$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WaitForSubsStatusAndConfig.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "result", "Lcom/superwall/sdk/config/models/ConfigState;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$configOrThrow$2$1", f = "WaitForSubsStatusAndConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<ConfigState, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ConfigState configState, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(configState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ConfigState configState = (ConfigState) this.L$0;
                if (configState instanceof ConfigState.Failed) {
                    throw ((ConfigState.Failed) configState).getThrowable();
                }
                return Boxing.boxBoolean(configState instanceof ConfigState.Retrieved);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objFirst = FlowKt.first(this.$this_configOrThrow, new AnonymousClass1(null), this);
            return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(1:(1:(5:15|55|(1:57)|58|59)(2:16|17))(3:18|73|74))(4:19|95|20|52))(3:24|82|83))(4:25|93|26|27))(9:30|(1:32)(1:33)|89|34|35|87|36|(1:39)|81)|85|40|41|(1:48)|91|49|(1:52)|81|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
    
        if (r1 != r3) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0120, code lost:
    
        r8 = r12;
        r7 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0129, code lost:
    
        r0 = kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r4.ioScope(), null, null, new com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt.AnonymousClass4(r8, r4, null), 3, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0156, code lost:
    
        r0 = "Trying to present paywall without the Superwall config.";
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0159, code lost:
    
        r0 = "Trying to present paywall without the Superwall config. Error: " + r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x016e, code lost:
    
        r1 = new com.superwall.sdk.paywall.presentation.internal.state.PaywallState.PresentationError(com.superwall.sdk.paywall.presentation.internal.InternalPresentationLogic.INSTANCE.presentationError("SWKPresentationError", 104, "No Config", r0));
        r2.L$0 = null;
        r2.L$1 = null;
        r2.L$2 = null;
        r2.label = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0189, code lost:
    
        if (r7.emit(r1, r2) == r3) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0192, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01d3, code lost:
    
        r1 = new com.superwall.sdk.paywall.presentation.internal.state.PaywallState.PresentationError(r0);
        r2.L$0 = null;
        r2.L$1 = null;
        r2.L$2 = null;
        r2.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e4, code lost:
    
        if (r14.emit(r1, r2) == r3) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object waitForEntitlementsAndConfig(PresentationRequest presentationRequest, MutableSharedFlow<PaywallState> mutableSharedFlow, DependencyContainer dependencyContainer, Continuation<? super Unit> continuation) throws PaywallPresentationRequestStatusReason.NoConfig, PaywallPresentationRequestStatusReason.SubscriptionStatusTimeout {
        C57991 c57991;
        DependencyContainer dependencyContainer$superwall_release;
        MutableSharedFlow mutableSharedFlow2;
        DependencyContainer dependencyContainer2;
        PresentationRequest presentationRequest2;
        PresentationRequest presentationRequest3 = presentationRequest;
        if (continuation instanceof C57991) {
            c57991 = (C57991) continuation;
            if ((c57991.label & Integer.MIN_VALUE) != 0) {
                c57991.label -= Integer.MIN_VALUE;
            } else {
                c57991 = new C57991(continuation);
            }
        }
        Object objM16548withTimeoutOrNullKLykuaI = c57991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57991.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
            dependencyContainer$superwall_release = dependencyContainer == null ? Superwall.INSTANCE.getInstance().getDependencyContainer$superwall_release() : dependencyContainer;
            try {
                Duration.Companion companion = Duration.INSTANCE;
                long duration = DurationKt.toDuration(5, DurationUnit.SECONDS);
                C58002 c58002 = new C58002(presentationRequest3, null);
                c57991.L$0 = presentationRequest3;
                mutableSharedFlow2 = mutableSharedFlow;
                try {
                    c57991.L$1 = mutableSharedFlow2;
                    c57991.L$2 = dependencyContainer$superwall_release;
                    c57991.label = 1;
                    Object objM16547withTimeoutKLykuaI = TimeoutKt.m16547withTimeoutKLykuaI(duration, c58002, c57991);
                    if (objM16547withTimeoutKLykuaI != coroutine_suspended) {
                        dependencyContainer2 = dependencyContainer$superwall_release;
                        objM16548withTimeoutOrNullKLykuaI = objM16547withTimeoutKLykuaI;
                        presentationRequest2 = presentationRequest3;
                    }
                } catch (TimeoutCancellationException unused) {
                    BuildersKt__Builders_commonKt.launch$default(dependencyContainer$superwall_release.ioScope(), null, null, new AnonymousClass3(presentationRequest3, dependencyContainer$superwall_release, null), 3, null);
                    Logger.debug$default(Logger.INSTANCE, LogLevel.info, LogScope.paywallPresentation, "Timeout: Superwall.instance.entitlement.status has been \"unknown\" for over 5 seconds resulting in a failure.", null, null, 24, null);
                    Throwable thPresentationError = InternalPresentationLogic.INSTANCE.presentationError("SWKPresentationError", 105, AndroidInitializeBoldSDK.MSG_TIMEOUT, "The entitlement status failed to change from \"unknown\".");
                    if (mutableSharedFlow2 != null) {
                    }
                    throw new PaywallPresentationRequestStatusReason.SubscriptionStatusTimeout(null, 1, null);
                }
            } catch (TimeoutCancellationException unused2) {
                mutableSharedFlow2 = mutableSharedFlow;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            DependencyContainer dependencyContainer3 = (DependencyContainer) c57991.L$2;
            MutableSharedFlow mutableSharedFlow3 = (MutableSharedFlow) c57991.L$1;
            presentationRequest2 = (PresentationRequest) c57991.L$0;
            try {
                ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
                mutableSharedFlow2 = mutableSharedFlow3;
                dependencyContainer2 = dependencyContainer3;
            } catch (TimeoutCancellationException unused3) {
                dependencyContainer$superwall_release = dependencyContainer3;
                mutableSharedFlow2 = mutableSharedFlow3;
                presentationRequest3 = presentationRequest2;
                BuildersKt__Builders_commonKt.launch$default(dependencyContainer$superwall_release.ioScope(), null, null, new AnonymousClass3(presentationRequest3, dependencyContainer$superwall_release, null), 3, null);
                Logger.debug$default(Logger.INSTANCE, LogLevel.info, LogScope.paywallPresentation, "Timeout: Superwall.instance.entitlement.status has been \"unknown\" for over 5 seconds resulting in a failure.", null, null, 24, null);
                Throwable thPresentationError2 = InternalPresentationLogic.INSTANCE.presentationError("SWKPresentationError", 105, AndroidInitializeBoldSDK.MSG_TIMEOUT, "The entitlement status failed to change from \"unknown\".");
                if (mutableSharedFlow2 != null) {
                }
                throw new PaywallPresentationRequestStatusReason.SubscriptionStatusTimeout(null, 1, null);
            }
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
                throw new PaywallPresentationRequestStatusReason.SubscriptionStatusTimeout(null, 1, null);
            }
            if (i != 3) {
                if (i == 4) {
                    ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
                    throw new PaywallPresentationRequestStatusReason.NoConfig();
                }
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
                if (((IdentityState) objM16548withTimeoutOrNullKLykuaI) == null) {
                    Logger.debug$default(Logger.INSTANCE, LogLevel.warn, LogScope.paywallPresentation, "Timeout: identity did not become ready within 5s. Proceeding with current identity state.", null, null, 24, null);
                }
                return Unit.INSTANCE;
            }
            dependencyContainer2 = (DependencyContainer) c57991.L$2;
            MutableSharedFlow mutableSharedFlow4 = (MutableSharedFlow) c57991.L$1;
            PresentationRequest presentationRequest4 = (PresentationRequest) c57991.L$0;
            try {
                ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
                Duration.Companion companion2 = Duration.INSTANCE;
                long duration2 = DurationKt.toDuration(5, DurationUnit.SECONDS);
                WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$identityResolved$1 waitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$identityResolved$1 = new WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$identityResolved$1(dependencyContainer2, null);
                c57991.L$0 = null;
                c57991.L$1 = null;
                c57991.L$2 = null;
                c57991.label = 5;
                objM16548withTimeoutOrNullKLykuaI = TimeoutKt.m16548withTimeoutOrNullKLykuaI(duration2, waitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$identityResolved$1, c57991);
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
                boolean z = th instanceof TimeoutCancellationException;
                if (z) {
                }
                Logger.debug$default(Logger.INSTANCE, LogLevel.info, LogScope.paywallPresentation, "Timeout: The config could not be retrieved in a reasonable time.", null, null, 24, null);
                if (!z) {
                }
                if (mutableSharedFlow4 != null) {
                }
                throw new PaywallPresentationRequestStatusReason.NoConfig();
            }
        }
        StateFlow<ConfigState> configState$superwall_release = dependencyContainer2.getConfigManager().getConfigState$superwall_release();
        if (!(configState$superwall_release.getValue() instanceof ConfigState.Retrieving) && !(configState$superwall_release.getValue() instanceof ConfigState.Retrying) && !(configState$superwall_release.getValue() instanceof ConfigState.None)) {
            i2 = 0;
        }
        c57991.L$0 = presentationRequest2;
        c57991.L$1 = mutableSharedFlow2;
        c57991.L$2 = dependencyContainer2;
        c57991.label = 3;
        if (configOrThrow(configState$superwall_release, i2, c57991) != coroutine_suspended) {
            Duration.Companion companion22 = Duration.INSTANCE;
            long duration22 = DurationKt.toDuration(5, DurationUnit.SECONDS);
            WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$identityResolved$1 waitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$identityResolved$12 = new WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$identityResolved$1(dependencyContainer2, null);
            c57991.L$0 = null;
            c57991.L$1 = null;
            c57991.L$2 = null;
            c57991.label = 5;
            objM16548withTimeoutOrNullKLykuaI = TimeoutKt.m16548withTimeoutOrNullKLykuaI(duration22, waitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$identityResolved$12, c57991);
        }
        return coroutine_suspended;
    }

    public static /* synthetic */ Object waitForEntitlementsAndConfig$default(PresentationRequest presentationRequest, MutableSharedFlow mutableSharedFlow, DependencyContainer dependencyContainer, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            mutableSharedFlow = null;
        }
        if ((i & 4) != 0) {
            dependencyContainer = null;
        }
        return waitForEntitlementsAndConfig(presentationRequest, mutableSharedFlow, dependencyContainer, continuation);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WaitForSubsStatusAndConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/superwall/sdk/models/entitlements/SubscriptionStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$2", f = "WaitForSubsStatusAndConfig.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    static final class C58002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SubscriptionStatus>, Object> {
        final /* synthetic */ PresentationRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C58002(PresentationRequest presentationRequest, Continuation<? super C58002> continuation) {
            super(2, continuation);
            this.$request = presentationRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C58002(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SubscriptionStatus> continuation) {
            return ((C58002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            final StateFlow<SubscriptionStatus> entitlements = this.$request.getFlags().getEntitlements();
            this.label = 1;
            Object objFirst = FlowKt.first(new Flow<SubscriptionStatus>() { // from class: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$2$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$2$invokeSuspend$$inlined$filter$1$2", f = "WaitForSubsStatusAndConfig.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        Object L$1;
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

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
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
                            if (!(((SubscriptionStatus) obj) instanceof SubscriptionStatus.Unknown)) {
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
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

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super SubscriptionStatus> flowCollector, Continuation continuation) {
                    Object objCollect = entitlements.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }, this);
            return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$3, reason: invalid class name */
    /* JADX INFO: compiled from: WaitForSubsStatusAndConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$3", f = "WaitForSubsStatusAndConfig.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DependencyContainer $dependencyContainer;
        final /* synthetic */ PresentationRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(PresentationRequest presentationRequest, DependencyContainer dependencyContainer, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$request = presentationRequest;
            this.$dependencyContainer = dependencyContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$request, this.$dependencyContainer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InternalSuperwallEvent.PresentationRequest presentationRequest = new InternalSuperwallEvent.PresentationRequest(this.$request.getPresentationInfo().getEventData(), this.$request.getFlags().getType(), PaywallPresentationRequestStatus.Timeout.INSTANCE, new PaywallPresentationRequestStatusReason.SubscriptionStatusTimeout(null, 1, null), this.$dependencyContainer, null, 32, null);
                this.label = 1;
                if (this.$dependencyContainer.mo13605trackgIAlus(presentationRequest, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$4, reason: invalid class name */
    /* JADX INFO: compiled from: WaitForSubsStatusAndConfig.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt$waitForEntitlementsAndConfig$4", f = "WaitForSubsStatusAndConfig.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DependencyContainer $dependencyContainer;
        final /* synthetic */ PresentationRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(PresentationRequest presentationRequest, DependencyContainer dependencyContainer, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$request = presentationRequest;
            this.$dependencyContainer = dependencyContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$request, this.$dependencyContainer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InternalSuperwallEvent.PresentationRequest presentationRequest = new InternalSuperwallEvent.PresentationRequest(this.$request.getPresentationInfo().getEventData(), this.$request.getFlags().getType(), PaywallPresentationRequestStatus.Timeout.INSTANCE, new PaywallPresentationRequestStatusReason.NoConfig(), this.$dependencyContainer, null, 32, null);
                this.label = 1;
                if (this.$dependencyContainer.mo13605trackgIAlus(presentationRequest, this) == coroutine_suspended) {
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
}
