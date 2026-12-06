package com.superwall.sdk.analytics.internal;

import com.superwall.sdk.Superwall;
import com.superwall.sdk.analytics.internal.TrackingLogic;
import com.superwall.sdk.analytics.internal.trackable.Trackable;
import com.superwall.sdk.analytics.internal.trackable.TrackableSuperwallEvent;
import com.superwall.sdk.analytics.superwall.SuperwallEventInfo;
import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.dependencies.RequestFactory;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.misc.Either;
import com.superwall.sdk.models.config.Config;
import com.superwall.sdk.models.config.FeatureFlags;
import com.superwall.sdk.models.events.EventData;
import com.superwall.sdk.paywall.presentation.LastPresentationItems;
import com.superwall.sdk.paywall.presentation.PublicPresentationKt;
import com.superwall.sdk.paywall.presentation.get_presentation_result.PublicGetPresentationResultKt;
import com.superwall.sdk.paywall.presentation.internal.InternalPresentationKt;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequest;
import com.superwall.sdk.paywall.presentation.internal.PresentationRequestType;
import com.superwall.sdk.paywall.presentation.internal.operators.WaitForSubsStatusAndConfigKt;
import com.superwall.sdk.paywall.presentation.internal.request.PresentationInfo;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallState;
import com.superwall.sdk.paywall.presentation.result.PresentationResult;
import com.superwall.sdk.storage.DisableVerboseEvents;
import com.superwall.sdk.storage.core_data.CoreDataManager;
import com.superwall.sdk.utilities.ErrorTrackingKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\b\u001a\"\u0010\t\u001a\u00020\n*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\r\u001a.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\r¨\u0006\u0011"}, d2 = {"track", "Lkotlin/Result;", "Lcom/superwall/sdk/analytics/internal/TrackingResult;", "Lcom/superwall/sdk/Superwall;", "event", "Lcom/superwall/sdk/analytics/internal/trackable/Trackable;", "(Lcom/superwall/sdk/Superwall;Lcom/superwall/sdk/analytics/internal/trackable/Trackable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackSync", "(Lcom/superwall/sdk/Superwall;Lcom/superwall/sdk/analytics/internal/trackable/Trackable;)Ljava/lang/Object;", "handleImplicitTrigger", "", "eventData", "Lcom/superwall/sdk/models/events/EventData;", "(Lcom/superwall/sdk/Superwall;Lcom/superwall/sdk/analytics/internal/trackable/Trackable;Lcom/superwall/sdk/models/events/EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "internallyHandleImplicitTrigger", "Lcom/superwall/sdk/misc/Either;", "", "superwall_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TrackingKt {

    /* JADX INFO: renamed from: com.superwall.sdk.analytics.internal.TrackingKt$track$1, reason: invalid class name */
    /* JADX INFO: compiled from: Tracking.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.analytics.internal.TrackingKt", f = "Tracking.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {40, 46, 101}, m = "track", n = {"$this$track", "event", "$this$track", "event", "eventCreatedAt", "parameters", "eventData"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1"})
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
            Object objTrack = TrackingKt.track(null, null, this);
            return objTrack == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTrack : Result.m15023boximpl(objTrack);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae A[Catch: all -> 0x017b, TryCatch #0 {all -> 0x017b, blocks: (B:14:0x0036, B:54:0x016e, B:19:0x004f, B:32:0x00a8, B:34:0x00ae, B:35:0x00e1, B:37:0x0100, B:39:0x0106, B:41:0x0110, B:44:0x0125, B:46:0x0135, B:47:0x0140, B:49:0x0155, B:22:0x005d, B:28:0x007e, B:25:0x0066), top: B:72:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0135 A[Catch: all -> 0x017b, TryCatch #0 {all -> 0x017b, blocks: (B:14:0x0036, B:54:0x016e, B:19:0x004f, B:32:0x00a8, B:34:0x00ae, B:35:0x00e1, B:37:0x0100, B:39:0x0106, B:41:0x0110, B:44:0x0125, B:46:0x0135, B:47:0x0140, B:49:0x0155, B:22:0x005d, B:28:0x007e, B:25:0x0066), top: B:72:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0155 A[Catch: all -> 0x017b, TryCatch #0 {all -> 0x017b, blocks: (B:14:0x0036, B:54:0x016e, B:19:0x004f, B:32:0x00a8, B:34:0x00ae, B:35:0x00e1, B:37:0x0100, B:39:0x0106, B:41:0x0110, B:44:0x0125, B:46:0x0135, B:47:0x0140, B:49:0x0155, B:22:0x005d, B:28:0x007e, B:25:0x0066), top: B:72:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object track(Superwall superwall, Trackable trackable, Continuation<? super Result<TrackingResult>> continuation) {
        AnonymousClass1 anonymousClass1;
        Either failure;
        Superwall superwall2;
        Trackable trackable2;
        Date date;
        Trackable trackable3;
        TrackingParameters trackingParameters;
        EventData eventData;
        Boolean boolBoxBoolean;
        TrackingParameters trackingParameters2;
        EventData eventData2;
        FeatureFlags featureFlags;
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
        try {
        } catch (Throwable th) {
            if (ErrorTrackingKt.shouldLog(th) && Superwall.INSTANCE.getInitialized()) {
                ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th);
            }
            failure = new Either.Failure(th);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<Boolean> hasInitialized = Superwall.INSTANCE.getHasInitialized();
            superwall2 = superwall;
            anonymousClass1.L$0 = superwall2;
            trackable2 = trackable;
            anonymousClass1.L$1 = trackable2;
            anonymousClass1.label = 1;
            if (FlowKt.first(hasInitialized, anonymousClass1) == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            Trackable trackable4 = (Trackable) anonymousClass1.L$1;
            Superwall superwall3 = (Superwall) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            trackable2 = trackable4;
            superwall2 = superwall3;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eventData2 = (EventData) anonymousClass1.L$1;
                trackingParameters2 = (TrackingParameters) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                trackingParameters = trackingParameters2;
                eventData = eventData2;
                failure = new Either.Success(new TrackingResult(eventData, trackingParameters));
                if (failure instanceof Either.Success) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m15024constructorimpl(((Either.Success) failure).getValue());
                }
                if (!(failure instanceof Either.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(((Either.Failure) failure).getError()));
            }
            Date date2 = (Date) anonymousClass1.L$2;
            trackable3 = (Trackable) anonymousClass1.L$1;
            Superwall superwall4 = (Superwall) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            date = date2;
            superwall2 = superwall4;
            trackingParameters = (TrackingParameters) obj;
            if (trackable3 instanceof TrackableSuperwallEvent) {
                SuperwallEventInfo superwallEventInfo = new SuperwallEventInfo(((TrackableSuperwallEvent) trackable3).getSuperwallPlacement(), trackingParameters.getDelegateParams());
                superwall2.getDependencyContainer$superwall_release().getDelegateAdapter().handleSuperwallEvent(superwallEventInfo);
                superwall2.emitSuperwallEvent$superwall_release(superwallEventInfo);
                Logger.debug$default(Logger.INSTANCE, LogLevel.debug, LogScope.placements, "Logged Event", trackingParameters.getAudienceFilterParams(), null, 16, null);
            }
            eventData = new EventData((String) null, trackable3.getRawName(), trackingParameters.getAudienceFilterParams(), date, 1, (DefaultConstructorMarker) null);
            Config config = superwall2.getDependencyContainer$superwall_release().getConfigManager().getConfig();
            boolBoxBoolean = (config != null || (featureFlags = config.getFeatureFlags()) == null) ? null : Boxing.boxBoolean(featureFlags.getDisableVerboseEvents());
            Boolean bool = (Boolean) superwall2.getDependencyContainer$superwall_release().getStorage().read(DisableVerboseEvents.INSTANCE);
            if (boolBoxBoolean == null) {
                boolBoxBoolean = bool;
            }
            if (TrackingLogic.INSTANCE.isNotDisabledVerboseEvent(trackable3, boolBoxBoolean, superwall2.getDependencyContainer$superwall_release().makeIsSandbox())) {
                superwall2.getDependencyContainer$superwall_release().getEventsQueue().enqueue(eventData, trackable3);
            }
            CoreDataManager.saveEventData$default(superwall2.getDependencyContainer$superwall_release().getStorage().getCoreDataManager(), eventData, null, 2, null);
            if (trackable3.getCanImplicitlyTriggerPaywall()) {
                Superwall companion3 = Superwall.INSTANCE.getInstance();
                anonymousClass1.L$0 = trackingParameters;
                anonymousClass1.L$1 = eventData;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                if (handleImplicitTrigger(companion3, trackable3, eventData, anonymousClass1) != coroutine_suspended) {
                    trackingParameters2 = trackingParameters;
                    eventData2 = eventData;
                    trackingParameters = trackingParameters2;
                    eventData = eventData2;
                }
                return coroutine_suspended;
            }
            failure = new Either.Success(new TrackingResult(eventData, trackingParameters));
            if (failure instanceof Either.Success) {
            }
        }
        Date date3 = new Date();
        TrackingLogic.Companion companion4 = TrackingLogic.INSTANCE;
        String id = superwall2.getDependencyContainer$superwall_release().getAppSessionManager().getAppSession().getId();
        anonymousClass1.L$0 = superwall2;
        anonymousClass1.L$1 = trackable2;
        anonymousClass1.L$2 = date3;
        anonymousClass1.label = 2;
        Object objProcessParameters = companion4.processParameters(trackable2, id, anonymousClass1);
        if (objProcessParameters == coroutine_suspended) {
            return coroutine_suspended;
        }
        date = date3;
        obj = objProcessParameters;
        trackable3 = trackable2;
        trackingParameters = (TrackingParameters) obj;
        if (trackable3 instanceof TrackableSuperwallEvent) {
        }
        eventData = new EventData((String) null, trackable3.getRawName(), trackingParameters.getAudienceFilterParams(), date, 1, (DefaultConstructorMarker) null);
        Config config2 = superwall2.getDependencyContainer$superwall_release().getConfigManager().getConfig();
        if (config2 != null) {
            Boolean bool2 = (Boolean) superwall2.getDependencyContainer$superwall_release().getStorage().read(DisableVerboseEvents.INSTANCE);
            if (boolBoxBoolean == null) {
            }
            if (TrackingLogic.INSTANCE.isNotDisabledVerboseEvent(trackable3, boolBoxBoolean, superwall2.getDependencyContainer$superwall_release().makeIsSandbox())) {
            }
            CoreDataManager.saveEventData$default(superwall2.getDependencyContainer$superwall_release().getStorage().getCoreDataManager(), eventData, null, 2, null);
            if (trackable3.getCanImplicitlyTriggerPaywall()) {
            }
            failure = new Either.Success(new TrackingResult(eventData, trackingParameters));
        }
        if (failure instanceof Either.Success) {
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.analytics.internal.TrackingKt$trackSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Tracking.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/superwall/sdk/analytics/internal/TrackingResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.analytics.internal.TrackingKt$trackSync$1", f = "Tracking.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C57271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends TrackingResult>>, Object> {
        final /* synthetic */ Trackable $event;
        final /* synthetic */ Superwall $this_trackSync;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57271(Superwall superwall, Trackable trackable, Continuation<? super C57271> continuation) {
            super(2, continuation);
            this.$this_trackSync = superwall;
            this.$event = trackable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C57271(this.$this_trackSync, this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends TrackingResult>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<TrackingResult>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<TrackingResult>> continuation) {
            return ((C57271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objTrack;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objTrack = TrackingKt.track(this.$this_trackSync, this.$event, this);
                if (objTrack == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objTrack = ((Result) obj).getValue();
            }
            return Result.m15023boximpl(objTrack);
        }
    }

    public static final Object trackSync(Superwall superwall, Trackable event) {
        Intrinsics.checkNotNullParameter(superwall, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        return ((Result) BuildersKt__BuildersKt.runBlocking$default(null, new C57271(superwall, event, null), 1, null)).getValue();
    }

    /* JADX INFO: renamed from: com.superwall.sdk.analytics.internal.TrackingKt$handleImplicitTrigger$2, reason: invalid class name */
    /* JADX INFO: compiled from: Tracking.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.analytics.internal.TrackingKt$handleImplicitTrigger$2", f = "Tracking.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Trackable $event;
        final /* synthetic */ EventData $eventData;
        final /* synthetic */ Superwall $this_handleImplicitTrigger;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Superwall superwall, Trackable trackable, EventData eventData, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_handleImplicitTrigger = superwall;
            this.$event = trackable;
            this.$eventData = eventData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_handleImplicitTrigger, this.$event, this.$eventData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.superwall.sdk.analytics.internal.TrackingKt$handleImplicitTrigger$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Tracking.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.superwall.sdk.analytics.internal.TrackingKt$handleImplicitTrigger$2$1", f = "Tracking.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ Trackable $event;
            final /* synthetic */ EventData $eventData;
            final /* synthetic */ Superwall $this_handleImplicitTrigger;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Superwall superwall, Trackable trackable, EventData eventData, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$this_handleImplicitTrigger = superwall;
                this.$event = trackable;
                this.$eventData = eventData;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_handleImplicitTrigger, this.$event, this.$eventData, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (TrackingKt.internallyHandleImplicitTrigger(this.$this_handleImplicitTrigger, this.$event, this.$eventData, this) == coroutine_suspended) {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$this_handleImplicitTrigger.getSerialTaskManager().addTask(new AnonymousClass1(this.$this_handleImplicitTrigger, this.$event, this.$eventData, null));
            return Unit.INSTANCE;
        }
    }

    public static final Object handleImplicitTrigger(Superwall superwall, Trackable trackable, EventData eventData, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(superwall, trackable, eventData, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.superwall.sdk.analytics.internal.TrackingKt$internallyHandleImplicitTrigger$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Tracking.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/superwall/sdk/misc/Either;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.analytics.internal.TrackingKt$internallyHandleImplicitTrigger$2", f = "Tracking.kt", i = {0, 2, 2, 3, 3, 4, 4}, l = {156, 158, 174, 179, 181, 198}, m = "invokeSuspend", n = {"request", "request", "statePublisher", "request", "lastPresentationItems", "request", "lastPresentationItems"}, s = {"L$2", "L$1", "L$2", "L$1", "L$2", "L$1", "L$2"})
    static final class C57262 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends Unit, Throwable>>, Object> {
        final /* synthetic */ Trackable $event;
        final /* synthetic */ EventData $eventData;
        final /* synthetic */ Superwall $this_internallyHandleImplicitTrigger;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57262(EventData eventData, Superwall superwall, Trackable trackable, Continuation<? super C57262> continuation) {
            super(2, continuation);
            this.$eventData = eventData;
            this.$this_internallyHandleImplicitTrigger = superwall;
            this.$event = trackable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C57262(this.$eventData, this.$this_internallyHandleImplicitTrigger, this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends Unit, Throwable>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Either<Unit, Throwable>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<Unit, Throwable>> continuation) {
            return ((C57262) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:63:0x016a, code lost:
        
            if (com.superwall.sdk.paywall.presentation.internal.operators.LogErrorsKt.logErrors(r6, r5, r0, r18) == r2) goto L64;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00d5 A[Catch: all -> 0x0177, TryCatch #1 {all -> 0x0177, blocks: (B:6:0x0015, B:65:0x016d, B:9:0x0026, B:51:0x012a, B:57:0x0140, B:12:0x0037, B:45:0x0113, B:47:0x0119, B:15:0x004b, B:28:0x00a7, B:30:0x00d5, B:36:0x00ed, B:38:0x00f5, B:41:0x0101, B:52:0x012f, B:54:0x0137, B:62:0x015d, B:23:0x006d), top: B:77:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00ed A[Catch: all -> 0x0177, TryCatch #1 {all -> 0x0177, blocks: (B:6:0x0015, B:65:0x016d, B:9:0x0026, B:51:0x012a, B:57:0x0140, B:12:0x0037, B:45:0x0113, B:47:0x0119, B:15:0x004b, B:28:0x00a7, B:30:0x00d5, B:36:0x00ed, B:38:0x00f5, B:41:0x0101, B:52:0x012f, B:54:0x0137, B:62:0x015d, B:23:0x006d), top: B:77:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0119 A[Catch: all -> 0x0177, TryCatch #1 {all -> 0x0177, blocks: (B:6:0x0015, B:65:0x016d, B:9:0x0026, B:51:0x012a, B:57:0x0140, B:12:0x0037, B:45:0x0113, B:47:0x0119, B:15:0x004b, B:28:0x00a7, B:30:0x00d5, B:36:0x00ed, B:38:0x00f5, B:41:0x0101, B:52:0x012f, B:54:0x0137, B:62:0x015d, B:23:0x006d), top: B:77:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x015a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Superwall superwall;
            PresentationRequest presentationRequest;
            DependencyContainer dependencyContainer$superwall_release;
            Trackable trackable;
            TrackingLogic.ImplicitTriggerOutcome implicitTriggerOutcomeCanTriggerPaywall;
            MutableSharedFlow<PaywallState> mutableSharedFlowMutableSharedFlow$default;
            LastPresentationItems last;
            Object objInternallyGetPresentationResult;
            PresentationRequest presentationRequest2;
            Superwall superwall2;
            MutableSharedFlow<PaywallState> mutableSharedFlow;
            LastPresentationItems lastPresentationItems;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        EventData eventData = this.$eventData;
                        superwall = this.$this_internallyHandleImplicitTrigger;
                        Trackable trackable2 = this.$event;
                        PresentationRequest presentationRequestMakePresentationRequest$default = RequestFactory.DefaultImpls.makePresentationRequest$default(superwall.getDependencyContainer$superwall_release(), new PresentationInfo.ImplicitTrigger(eventData), null, null, null, null, superwall.isPaywallPresented(), PresentationRequestType.Presentation.INSTANCE, 30, null);
                        try {
                            dependencyContainer$superwall_release = superwall.getDependencyContainer$superwall_release();
                            this.L$0 = superwall;
                            this.L$1 = trackable2;
                            this.L$2 = presentationRequestMakePresentationRequest$default;
                            this.label = 1;
                            break;
                        } catch (Throwable th) {
                            th = th;
                            presentationRequest = presentationRequestMakePresentationRequest$default;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 2;
                            break;
                        }
                        if (WaitForSubsStatusAndConfigKt.waitForEntitlementsAndConfig(presentationRequestMakePresentationRequest$default, null, dependencyContainer$superwall_release, this) != coroutine_suspended) {
                            trackable = trackable2;
                            presentationRequest = presentationRequestMakePresentationRequest$default;
                            implicitTriggerOutcomeCanTriggerPaywall = TrackingLogic.INSTANCE.canTriggerPaywall(trackable, CollectionsKt.toSet(superwall.getDependencyContainer$superwall_release().getConfigManager().getTriggersByEventName().keySet()), superwall.getPaywallView());
                            mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
                            if (!Intrinsics.areEqual(implicitTriggerOutcomeCanTriggerPaywall, TrackingLogic.ImplicitTriggerOutcome.DeepLinkTrigger.INSTANCE)) {
                                this.L$0 = superwall;
                                this.L$1 = presentationRequest;
                                this.L$2 = mutableSharedFlowMutableSharedFlow$default;
                                this.label = 3;
                                if (PublicPresentationKt.dismiss(superwall, this) != coroutine_suspended) {
                                    presentationRequest2 = presentationRequest;
                                    superwall2 = superwall;
                                    mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default;
                                    mutableSharedFlowMutableSharedFlow$default = mutableSharedFlow;
                                    superwall = superwall2;
                                    presentationRequest = presentationRequest2;
                                    presentationRequest.getFlags().setPaywallPresented(superwall.isPaywallPresented());
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                    if (InternalPresentationKt.internallyPresent(superwall, presentationRequest, mutableSharedFlowMutableSharedFlow$default, this) == coroutine_suspended) {
                                    }
                                    return new Either.Success(Unit.INSTANCE);
                                }
                            } else {
                                if (Intrinsics.areEqual(implicitTriggerOutcomeCanTriggerPaywall, TrackingLogic.ImplicitTriggerOutcome.ClosePaywallThenTriggerPaywall.INSTANCE)) {
                                    last = superwall.getPresentationItems().getLast();
                                    if (last != null) {
                                        this.L$0 = superwall;
                                        this.L$1 = presentationRequest;
                                        this.L$2 = last;
                                        this.label = 4;
                                        objInternallyGetPresentationResult = PublicGetPresentationResultKt.internallyGetPresentationResult(superwall, trackable, true, this);
                                        if (objInternallyGetPresentationResult != coroutine_suspended) {
                                            presentationRequest2 = presentationRequest;
                                            superwall2 = superwall;
                                            if (((PresentationResult) objInternallyGetPresentationResult) instanceof PresentationResult.Paywall) {
                                                this.L$0 = superwall2;
                                                this.L$1 = presentationRequest2;
                                                this.L$2 = last;
                                                this.label = 5;
                                                if (PublicPresentationKt.dismissForNextPaywall(superwall2, this) != coroutine_suspended) {
                                                    lastPresentationItems = last;
                                                    mutableSharedFlowMutableSharedFlow$default = lastPresentationItems.getStatePublisher();
                                                    superwall = superwall2;
                                                    presentationRequest = presentationRequest2;
                                                    presentationRequest.getFlags().setPaywallPresented(superwall.isPaywallPresented());
                                                    this.L$0 = null;
                                                    this.L$1 = null;
                                                    this.L$2 = null;
                                                    this.label = 6;
                                                    if (InternalPresentationKt.internallyPresent(superwall, presentationRequest, mutableSharedFlowMutableSharedFlow$default, this) == coroutine_suspended) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (Intrinsics.areEqual(implicitTriggerOutcomeCanTriggerPaywall, TrackingLogic.ImplicitTriggerOutcome.TriggerPaywall.INSTANCE) || !Intrinsics.areEqual(implicitTriggerOutcomeCanTriggerPaywall, TrackingLogic.ImplicitTriggerOutcome.DontTriggerPaywall.INSTANCE)) {
                                    presentationRequest.getFlags().setPaywallPresented(superwall.isPaywallPresented());
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                    if (InternalPresentationKt.internallyPresent(superwall, presentationRequest, mutableSharedFlowMutableSharedFlow$default, this) == coroutine_suspended) {
                                    }
                                }
                                return new Either.Success(Unit.INSTANCE);
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        presentationRequest = (PresentationRequest) this.L$2;
                        trackable = (Trackable) this.L$1;
                        superwall = (Superwall) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            implicitTriggerOutcomeCanTriggerPaywall = TrackingLogic.INSTANCE.canTriggerPaywall(trackable, CollectionsKt.toSet(superwall.getDependencyContainer$superwall_release().getConfigManager().getTriggersByEventName().keySet()), superwall.getPaywallView());
                            mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
                            if (!Intrinsics.areEqual(implicitTriggerOutcomeCanTriggerPaywall, TrackingLogic.ImplicitTriggerOutcome.DeepLinkTrigger.INSTANCE)) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 2;
                            break;
                        }
                        return coroutine_suspended;
                    case 2:
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        return new Either.Success(Unit.INSTANCE);
                    case 3:
                        mutableSharedFlow = (MutableSharedFlow) this.L$2;
                        presentationRequest2 = (PresentationRequest) this.L$1;
                        superwall2 = (Superwall) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutableSharedFlowMutableSharedFlow$default = mutableSharedFlow;
                        superwall = superwall2;
                        presentationRequest = presentationRequest2;
                        presentationRequest.getFlags().setPaywallPresented(superwall.isPaywallPresented());
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                        if (InternalPresentationKt.internallyPresent(superwall, presentationRequest, mutableSharedFlowMutableSharedFlow$default, this) == coroutine_suspended) {
                        }
                        return new Either.Success(Unit.INSTANCE);
                    case 4:
                        LastPresentationItems lastPresentationItems2 = (LastPresentationItems) this.L$2;
                        presentationRequest2 = (PresentationRequest) this.L$1;
                        superwall2 = (Superwall) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        last = lastPresentationItems2;
                        objInternallyGetPresentationResult = obj;
                        if (((PresentationResult) objInternallyGetPresentationResult) instanceof PresentationResult.Paywall) {
                        }
                        return new Either.Success(Unit.INSTANCE);
                    case 5:
                        lastPresentationItems = (LastPresentationItems) this.L$2;
                        presentationRequest2 = (PresentationRequest) this.L$1;
                        superwall2 = (Superwall) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutableSharedFlowMutableSharedFlow$default = lastPresentationItems.getStatePublisher();
                        superwall = superwall2;
                        presentationRequest = presentationRequest2;
                        presentationRequest.getFlags().setPaywallPresented(superwall.isPaywallPresented());
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                        if (InternalPresentationKt.internallyPresent(superwall, presentationRequest, mutableSharedFlowMutableSharedFlow$default, this) == coroutine_suspended) {
                        }
                        return new Either.Success(Unit.INSTANCE);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                if (ErrorTrackingKt.shouldLog(th3) && Superwall.INSTANCE.getInitialized()) {
                    ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th3);
                }
                return new Either.Failure(th3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object internallyHandleImplicitTrigger(Superwall superwall, Trackable trackable, EventData eventData, Continuation<? super Either<Unit, Throwable>> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C57262(eventData, superwall, trackable, null), continuation);
    }
}
