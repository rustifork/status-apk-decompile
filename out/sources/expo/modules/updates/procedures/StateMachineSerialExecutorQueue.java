package expo.modules.updates.procedures;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import expo.modules.core.logging.LoggerTimer;
import expo.modules.updates.logging.IUpdatesLogger;
import expo.modules.updates.procedures.StateMachineProcedure;
import expo.modules.updates.statemachine.UpdatesStateEvent;
import expo.modules.updates.statemachine.UpdatesStateValue;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: StateMachineSerialExecutorQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lexpo/modules/updates/procedures/StateMachineSerialExecutorQueue;", "", "updatesLogger", "Lexpo/modules/updates/logging/IUpdatesLogger;", "stateMachineProcedureContext", "Lexpo/modules/updates/procedures/StateMachineProcedure$StateMachineProcedureContext;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lexpo/modules/updates/logging/IUpdatesLogger;Lexpo/modules/updates/procedures/StateMachineProcedure$StateMachineProcedureContext;Lkotlinx/coroutines/CoroutineScope;)V", "procedureChannel", "Lkotlinx/coroutines/channels/Channel;", "Lexpo/modules/updates/procedures/StateMachineSerialExecutorQueue$ProcedureHolder;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "executorJob", "Lkotlinx/coroutines/Job;", "executeProcedure", "", "holder", "(Lexpo/modules/updates/procedures/StateMachineSerialExecutorQueue$ProcedureHolder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueExecution", "stateMachineProcedure", "Lexpo/modules/updates/procedures/StateMachineProcedure;", "ProcedureHolder", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StateMachineSerialExecutorQueue {
    private final Job executorJob;
    private final Mutex mutex;
    private final Channel<ProcedureHolder> procedureChannel;
    private final CoroutineScope scope;
    private final StateMachineProcedure.StateMachineProcedureContext stateMachineProcedureContext;
    private final IUpdatesLogger updatesLogger;

    /* JADX INFO: renamed from: expo.modules.updates.procedures.StateMachineSerialExecutorQueue$executeProcedure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StateMachineSerialExecutorQueue.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.procedures.StateMachineSerialExecutorQueue", f = "StateMachineSerialExecutorQueue.kt", i = {0}, l = {43, EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY}, m = "executeProcedure", n = {"holder"}, s = {"L$0"})
    static final class C60851 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C60851(Continuation<? super C60851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StateMachineSerialExecutorQueue.this.executeProcedure(null, this);
        }
    }

    public StateMachineSerialExecutorQueue(IUpdatesLogger updatesLogger, StateMachineProcedure.StateMachineProcedureContext stateMachineProcedureContext, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(updatesLogger, "updatesLogger");
        Intrinsics.checkNotNullParameter(stateMachineProcedureContext, "stateMachineProcedureContext");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.updatesLogger = updatesLogger;
        this.stateMachineProcedureContext = stateMachineProcedureContext;
        this.scope = scope;
        this.procedureChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.executorJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }

    public /* synthetic */ StateMachineSerialExecutorQueue(IUpdatesLogger iUpdatesLogger, StateMachineProcedure.StateMachineProcedureContext stateMachineProcedureContext, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iUpdatesLogger, stateMachineProcedureContext, (i & 4) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()) : coroutineScope);
    }

    /* JADX INFO: compiled from: StateMachineSerialExecutorQueue.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lexpo/modules/updates/procedures/StateMachineSerialExecutorQueue$ProcedureHolder;", "", "procedure", "Lexpo/modules/updates/procedures/StateMachineProcedure;", "onComplete", "Lkotlinx/coroutines/CompletableDeferred;", "", "<init>", "(Lexpo/modules/updates/procedures/StateMachineProcedure;Lkotlinx/coroutines/CompletableDeferred;)V", "getProcedure", "()Lexpo/modules/updates/procedures/StateMachineProcedure;", "getOnComplete", "()Lkotlinx/coroutines/CompletableDeferred;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class ProcedureHolder {
        private final CompletableDeferred<Unit> onComplete;
        private final StateMachineProcedure procedure;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProcedureHolder copy$default(ProcedureHolder procedureHolder, StateMachineProcedure stateMachineProcedure, CompletableDeferred completableDeferred, int i, Object obj) {
            if ((i & 1) != 0) {
                stateMachineProcedure = procedureHolder.procedure;
            }
            if ((i & 2) != 0) {
                completableDeferred = procedureHolder.onComplete;
            }
            return procedureHolder.copy(stateMachineProcedure, completableDeferred);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StateMachineProcedure getProcedure() {
            return this.procedure;
        }

        public final CompletableDeferred<Unit> component2() {
            return this.onComplete;
        }

        public final ProcedureHolder copy(StateMachineProcedure procedure, CompletableDeferred<Unit> onComplete) {
            Intrinsics.checkNotNullParameter(procedure, "procedure");
            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
            return new ProcedureHolder(procedure, onComplete);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProcedureHolder)) {
                return false;
            }
            ProcedureHolder procedureHolder = (ProcedureHolder) other;
            return Intrinsics.areEqual(this.procedure, procedureHolder.procedure) && Intrinsics.areEqual(this.onComplete, procedureHolder.onComplete);
        }

        public int hashCode() {
            return (this.procedure.hashCode() * 31) + this.onComplete.hashCode();
        }

        public String toString() {
            return "ProcedureHolder(procedure=" + this.procedure + ", onComplete=" + this.onComplete + ")";
        }

        public ProcedureHolder(StateMachineProcedure procedure, CompletableDeferred<Unit> onComplete) {
            Intrinsics.checkNotNullParameter(procedure, "procedure");
            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
            this.procedure = procedure;
            this.onComplete = onComplete;
        }

        public final StateMachineProcedure getProcedure() {
            return this.procedure;
        }

        public final CompletableDeferred<Unit> getOnComplete() {
            return this.onComplete;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.procedures.StateMachineSerialExecutorQueue$1, reason: invalid class name */
    /* JADX INFO: compiled from: StateMachineSerialExecutorQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.procedures.StateMachineSerialExecutorQueue$1", f = "StateMachineSerialExecutorQueue.kt", i = {}, l = {35, 36}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StateMachineSerialExecutorQueue.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
        
            if (r7.this$0.executeProcedure(r8, r7) == r0) goto L20;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ChannelIterator it;
            ChannelIterator channelIterator;
            Object objHasNext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                it = StateMachineSerialExecutorQueue.this.procedureChannel.iterator();
                this.L$0 = it;
                this.label = 1;
                objHasNext = it.hasNext(this);
                if (objHasNext != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                channelIterator = (ChannelIterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                it = channelIterator;
                this.L$0 = it;
                this.label = 1;
                objHasNext = it.hasNext(this);
                if (objHasNext != coroutine_suspended) {
                    channelIterator = it;
                    obj = objHasNext;
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    ProcedureHolder procedureHolder = (ProcedureHolder) channelIterator.next();
                    this.L$0 = channelIterator;
                    this.label = 2;
                }
                return coroutine_suspended;
            }
            channelIterator = (ChannelIterator) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        if (r7.await(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeProcedure(final ProcedureHolder procedureHolder, Continuation<? super Unit> continuation) {
        C60851 c60851;
        if (continuation instanceof C60851) {
            c60851 = (C60851) continuation;
            if ((c60851.label & Integer.MIN_VALUE) != 0) {
                c60851.label -= Integer.MIN_VALUE;
            } else {
                c60851 = new C60851(continuation);
            }
        }
        Object obj = c60851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c60851.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LoggerTimer loggerTimerStartTimer = this.updatesLogger.startTimer(procedureHolder.getProcedure().getLoggerTimerLabel());
            StateMachineProcedure procedure = procedureHolder.getProcedure();
            StateMachineProcedure.ProcedureContext procedureContext = new StateMachineProcedure.ProcedureContext() { // from class: expo.modules.updates.procedures.StateMachineSerialExecutorQueue.executeProcedure.2
                private boolean isCompleted;

                @Override // expo.modules.updates.procedures.StateMachineProcedure.ProcedureContext
                public void onComplete() {
                    this.isCompleted = true;
                    loggerTimerStartTimer.mo13995stopUwyO8pc();
                    procedureHolder.getOnComplete().complete(Unit.INSTANCE);
                }

                @Override // expo.modules.updates.procedures.StateMachineProcedure.StateMachineProcedureContext
                public void processStateEvent(UpdatesStateEvent event) throws Exception {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!this.isCompleted) {
                        this.stateMachineProcedureContext.processStateEvent(event);
                        return;
                    }
                    throw new Exception("Cannot set state after procedure completion");
                }

                @Override // expo.modules.updates.procedures.StateMachineProcedure.StateMachineProcedureContext
                @Deprecated(message = "Avoid needing to access current state to know how to transition to next state")
                public UpdatesStateValue getCurrentState() throws Exception {
                    if (!this.isCompleted) {
                        return this.stateMachineProcedureContext.getCurrentState();
                    }
                    throw new Exception("Cannot get state after procedure completion");
                }

                @Override // expo.modules.updates.procedures.StateMachineProcedure.StateMachineProcedureContext
                public void resetStateAfterRestart() throws Exception {
                    if (!this.isCompleted) {
                        this.stateMachineProcedureContext.resetStateAfterRestart();
                        return;
                    }
                    throw new Exception("Cannot reset state after procedure completion");
                }
            };
            c60851.L$0 = procedureHolder;
            c60851.label = 1;
            if (procedure.run(procedureContext, c60851) != coroutine_suspended) {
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
        procedureHolder = (ProcedureHolder) c60851.L$0;
        ResultKt.throwOnFailure(obj);
        CompletableDeferred<Unit> onComplete = procedureHolder.getOnComplete();
        c60851.L$0 = null;
        c60851.label = 2;
    }

    /* JADX INFO: renamed from: expo.modules.updates.procedures.StateMachineSerialExecutorQueue$queueExecution$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StateMachineSerialExecutorQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.procedures.StateMachineSerialExecutorQueue$queueExecution$1", f = "StateMachineSerialExecutorQueue.kt", i = {0, 1}, l = {95, 84}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C60861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StateMachineProcedure $stateMachineProcedure;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C60861(StateMachineProcedure stateMachineProcedure, Continuation<? super C60861> continuation) {
            super(2, continuation);
            this.$stateMachineProcedure = stateMachineProcedure;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StateMachineSerialExecutorQueue.this.new C60861(this.$stateMachineProcedure, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C60861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            StateMachineSerialExecutorQueue stateMachineSerialExecutorQueue;
            StateMachineProcedure stateMachineProcedure;
            Mutex mutex2;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = StateMachineSerialExecutorQueue.this.mutex;
                    stateMachineSerialExecutorQueue = StateMachineSerialExecutorQueue.this;
                    stateMachineProcedure = this.$stateMachineProcedure;
                    this.L$0 = mutex;
                    this.L$1 = stateMachineSerialExecutorQueue;
                    this.L$2 = stateMachineProcedure;
                    this.label = 1;
                    if (mutex.lock(null, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                stateMachineProcedure = (StateMachineProcedure) this.L$2;
                stateMachineSerialExecutorQueue = (StateMachineSerialExecutorQueue) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                Channel channel = stateMachineSerialExecutorQueue.procedureChannel;
                ProcedureHolder procedureHolder = new ProcedureHolder(stateMachineProcedure, completableDeferredCompletableDeferred$default);
                this.L$0 = mutex;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (channel.send(procedureHolder, this) != coroutine_suspended) {
                    mutex2 = mutex;
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                mutex2 = mutex;
                th = th3;
                mutex2.unlock(null);
                throw th;
            }
        }
    }

    public final void queueExecution(StateMachineProcedure stateMachineProcedure) {
        Intrinsics.checkNotNullParameter(stateMachineProcedure, "stateMachineProcedure");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C60861(stateMachineProcedure, null), 3, null);
    }
}
