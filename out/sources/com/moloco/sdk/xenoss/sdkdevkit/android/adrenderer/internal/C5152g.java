package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5152g;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5152g {

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$a */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsFlow$1", f = "CountdownFlow.kt", i = {0, 0, 1, 1, 2, 2}, l = {30, 33, 34}, m = "invokeSuspend", n = {"$this$flow", "secondsLeft", "$this$flow", "secondsLeft", "$this$flow", "secondsLeft"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    public static final class a extends SuspendLambda implements Function2<FlowCollector<? super UInt>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9196a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.d = i;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector<? super UInt> flowCollector, Continuation<? super Unit> continuation) {
            return ((a) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.d, continuation);
            aVar.c = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0073 -> B:16:0x0049). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int iM15126constructorimpl;
            FlowCollector flowCollector;
            UInt uIntM15120boximpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.c;
                iM15126constructorimpl = this.d;
                UInt uIntM15120boximpl2 = UInt.m15120boximpl(iM15126constructorimpl);
                this.c = flowCollector2;
                this.f9196a = iM15126constructorimpl;
                this.b = 1;
                if (flowCollector2.emit(uIntM15120boximpl2, this) != coroutine_suspended) {
                    flowCollector = flowCollector2;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    iM15126constructorimpl = this.f9196a;
                    flowCollector = (FlowCollector) this.c;
                    ResultKt.throwOnFailure(obj);
                    iM15126constructorimpl = UInt.m15126constructorimpl(iM15126constructorimpl - 1);
                    uIntM15120boximpl = UInt.m15120boximpl(iM15126constructorimpl);
                    this.c = flowCollector;
                    this.f9196a = iM15126constructorimpl;
                    this.b = 3;
                    if (flowCollector.emit(uIntM15120boximpl, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            iM15126constructorimpl = this.f9196a;
            flowCollector = (FlowCollector) this.c;
            ResultKt.throwOnFailure(obj);
            if (Integer.compare(iM15126constructorimpl ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) <= 0) {
                this.c = flowCollector;
                this.f9196a = iM15126constructorimpl;
                this.b = 2;
                if (DelayKt.delay(1000L, this) != coroutine_suspended) {
                    iM15126constructorimpl = UInt.m15126constructorimpl(iM15126constructorimpl - 1);
                    uIntM15120boximpl = UInt.m15120boximpl(iM15126constructorimpl);
                    this.c = flowCollector;
                    this.f9196a = iM15126constructorimpl;
                    this.b = 3;
                    if (flowCollector.emit(uIntM15120boximpl, this) != coroutine_suspended) {
                        if (Integer.compare(iM15126constructorimpl ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) <= 0) {
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsStateFlow$1", f = "CountdownFlow.kt", i = {0, 0}, l = {83, 87, 89}, m = "invokeSuspend", n = {"$this$channelFlow", "countdownJob"}, s = {"L$0", "L$1"})
    public static final class b extends SuspendLambda implements Function2<ProducerScope<? super UInt>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9197a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ Ref.IntRef d;
        public final /* synthetic */ Flow<Boolean> e;
        public final /* synthetic */ Ref.IntRef f;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b$a */
        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Ref.IntRef f9198a;
            public final /* synthetic */ Ref.ObjectRef<Job> b;
            public final /* synthetic */ ProducerScope<UInt> c;
            public final /* synthetic */ Ref.IntRef d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref.IntRef intRef, Ref.ObjectRef<Job> objectRef, ProducerScope<? super UInt> producerScope, Ref.IntRef intRef2) {
                this.f9198a = intRef;
                this.b = objectRef;
                this.c = producerScope;
                this.d = intRef2;
            }

            public final Object a(boolean z, Continuation<? super Unit> continuation) {
                if (z) {
                    b.b(this.f9198a, this.b, this.c, this.d);
                } else {
                    b.c(this.b);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b$b, reason: collision with other inner class name */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsStateFlow$1$startCountdown$1", f = "CountdownFlow.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
        public static final class C1555b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9199a;
            public final /* synthetic */ Ref.IntRef b;
            public final /* synthetic */ Ref.ObjectRef<Job> c;
            public final /* synthetic */ Ref.IntRef d;
            public final /* synthetic */ ProducerScope<UInt> e;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b$b$a */
            public static final class a<T> implements FlowCollector {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Ref.IntRef f9200a;
                public final /* synthetic */ Ref.IntRef b;
                public final /* synthetic */ ProducerScope<UInt> c;

                /* JADX WARN: Multi-variable type inference failed */
                public a(Ref.IntRef intRef, Ref.IntRef intRef2, ProducerScope<? super UInt> producerScope) {
                    this.f9200a = intRef;
                    this.b = intRef2;
                    this.c = producerScope;
                }

                public final Object a(int i, Continuation<? super Unit> continuation) {
                    this.f9200a.element = i;
                    Ref.IntRef intRef = this.b;
                    if (i == intRef.element) {
                        return Unit.INSTANCE;
                    }
                    intRef.element = i;
                    Object objSend = this.c.send(UInt.m15120boximpl(i), continuation);
                    return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return a(((UInt) obj).getData(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1555b(Ref.IntRef intRef, Ref.ObjectRef<Job> objectRef, Ref.IntRef intRef2, ProducerScope<? super UInt> producerScope, Continuation<? super C1555b> continuation) {
                super(2, continuation);
                this.b = intRef;
                this.c = objectRef;
                this.d = intRef2;
                this.e = producerScope;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C1555b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1555b(this.b, this.c, this.d, this.e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f9199a;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow<UInt> flowA = C5152g.a(this.b.element);
                        a aVar = new a(this.b, this.d, this.e);
                        this.f9199a = 1;
                        if (flowA.collect(aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.c.element = null;
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    this.c.element = null;
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef, Flow<Boolean> flow, Ref.IntRef intRef2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.d = intRef;
            this.e = flow;
            this.f = intRef2;
        }

        /* JADX WARN: Type inference failed for: r8v1, types: [T, kotlinx.coroutines.Job] */
        public static final void b(Ref.IntRef intRef, Ref.ObjectRef<Job> objectRef, ProducerScope<? super UInt> producerScope, Ref.IntRef intRef2) {
            if (intRef.element == 0 || objectRef.element != null) {
                return;
            }
            objectRef.element = BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new C1555b(intRef, objectRef, intRef2, producerScope, null), 3, null);
        }

        public static final void c(Ref.ObjectRef<Job> objectRef) {
            Job job = objectRef.element;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            objectRef.element = null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.d, this.e, this.f, continuation);
            bVar.c = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
        
            if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r4, r9, r8) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
        
            if (r9.collect(r3, r8) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            final Ref.ObjectRef objectRef;
            ProducerScope producerScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope2 = (ProducerScope) this.c;
                objectRef = new Ref.ObjectRef();
                UInt uIntM15120boximpl = UInt.m15120boximpl(this.d.element);
                this.c = producerScope2;
                this.f9197a = objectRef;
                this.b = 1;
                if (producerScope2.send(uIntM15120boximpl, this) != coroutine_suspended) {
                    producerScope = producerScope2;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            objectRef = (Ref.ObjectRef) this.f9197a;
            producerScope = (ProducerScope) this.c;
            ResultKt.throwOnFailure(obj);
            Flow<Boolean> flow = this.e;
            if (flow == null) {
                b(this.f, objectRef, producerScope, this.d);
                Function0 function0 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$b$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5152g.b.b(objectRef);
                    }
                };
                this.c = null;
                this.f9197a = null;
                this.b = 2;
            } else {
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flow);
                a aVar = new a(this.f, objectRef, producerScope, this.d);
                this.c = null;
                this.f9197a = null;
                this.b = 3;
            }
        }

        public static final Unit b(Ref.ObjectRef objectRef) {
            c(objectRef);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ProducerScope<? super UInt> producerScope, Continuation<? super Unit> continuation) {
            return ((b) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Flow<UInt> a(int i) {
        return FlowKt.flow(new a(i, null));
    }

    public static /* synthetic */ StateFlow a(int i, CoroutineScope coroutineScope, Flow flow, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            flow = null;
        }
        return a(i, coroutineScope, flow);
    }

    public static final StateFlow<UInt> a(int i, CoroutineScope scope, Flow<Boolean> flow) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = i;
        return FlowKt.stateIn(FlowKt.channelFlow(new b(intRef2, flow, intRef, null)), scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), UInt.m15120boximpl(i));
    }
}
