package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes14.dex */
public class S implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f9146a = 0;

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isEnoughAreaVisibleFlow$1", f = "ViewVisibilityTracker.kt", i = {0, 0, 1, 1}, l = {71, 72}, m = "invokeSuspend", n = {"$this$flow", "rect", "$this$flow", "rect"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class a extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9147a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ View d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, Continuation<? super a> continuation) {
            super(2, continuation);
            this.d = view;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((a) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.d, continuation);
            aVar.c = obj;
            return aVar;
        }

        /* JADX WARN: Path cross not found for [B:13:0x0044, B:16:0x004e], limit reached: 22 */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0060 A[PHI: r1 r5
          0x0060: PHI (r1v2 android.graphics.Rect) = (r1v3 android.graphics.Rect), (r1v5 android.graphics.Rect) binds: [B:18:0x005d, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x0060: PHI (r5v2 kotlinx.coroutines.flow.FlowCollector) = (r5v3 kotlinx.coroutines.flow.FlowCollector), (r5v5 kotlinx.coroutines.flow.FlowCollector) binds: [B:18:0x005d, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006c -> B:11:0x003c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Rect rect;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.c;
                rect = new Rect(0, 0, 0, 0);
            } else {
                if (i == 1) {
                    rect = (Rect) this.f9147a;
                    flowCollector = (FlowCollector) this.c;
                    ResultKt.throwOnFailure(obj);
                    this.c = flowCollector;
                    this.f9147a = rect;
                    this.b = 2;
                    if (DelayKt.delay(500L, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rect = (Rect) this.f9147a;
                flowCollector = (FlowCollector) this.c;
                ResultKt.throwOnFailure(obj);
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(!this.d.isShown() && this.d.getGlobalVisibleRect(rect));
            this.c = flowCollector;
            this.f9147a = rect;
            this.b = 1;
            if (flowCollector.emit(boolBoxBoolean, this) != coroutine_suspended) {
                this.c = flowCollector;
                this.f9147a = rect;
                this.b = 2;
                if (DelayKt.delay(500L, this) != coroutine_suspended) {
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(!this.d.isShown() && this.d.getGlobalVisibleRect(rect));
                    this.c = flowCollector;
                    this.f9147a = rect;
                    this.b = 1;
                    if (flowCollector.emit(boolBoxBoolean2, this) != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1", f = "ViewVisibilityTracker.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9148a;
        public /* synthetic */ Object b;
        public final /* synthetic */ View c;
        public final /* synthetic */ S d;

        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1$1", f = "ViewVisibilityTracker.kt", i = {}, l = {47, 56}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9149a;
            public /* synthetic */ boolean b;
            public final /* synthetic */ View c;
            public final /* synthetic */ ProducerScope<Boolean> d;
            public final /* synthetic */ S e;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.S$b$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1$1$1", f = "ViewVisibilityTracker.kt", i = {}, l = {50, 52}, m = "invokeSuspend", n = {}, s = {})
            public static final class C1545a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9150a;
                public /* synthetic */ Object b;
                public final /* synthetic */ S c;
                public final /* synthetic */ View d;
                public final /* synthetic */ ProducerScope<Boolean> e;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.S$b$a$a$a, reason: collision with other inner class name */
                @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1$1$1$1", f = "ViewVisibilityTracker.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
                public static final class C1546a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public int f9151a;
                    public /* synthetic */ boolean b;
                    public final /* synthetic */ ProducerScope<Boolean> c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C1546a(ProducerScope<? super Boolean> producerScope, Continuation<? super C1546a> continuation) {
                        super(2, continuation);
                        this.c = producerScope;
                    }

                    public final Object a(boolean z, Continuation<? super Unit> continuation) {
                        return ((C1546a) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C1546a c1546a = new C1546a(this.c, continuation);
                        c1546a.b = ((Boolean) obj).booleanValue();
                        return c1546a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                        return a(bool.booleanValue(), continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.f9151a;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            boolean z = this.b;
                            ProducerScope<Boolean> producerScope = this.c;
                            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                            this.f9151a = 1;
                            if (producerScope.send(boolBoxBoolean, this) == coroutine_suspended) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C1545a(S s, View view, ProducerScope<? super Boolean> producerScope, Continuation<? super C1545a> continuation) {
                    super(2, continuation);
                    this.c = s;
                    this.d = view;
                    this.e = producerScope;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                    return ((C1545a) create(bool, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1545a c1545a = new C1545a(this.c, this.d, this.e, continuation);
                    c1545a.b = obj;
                    return c1545a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
                
                    if (kotlinx.coroutines.flow.FlowKt.collectLatest(r6, r1, r5) == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
                
                    if (r6.send(r1, r5) == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
                
                    return r0;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.f9150a;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (Intrinsics.areEqual((Boolean) this.b, Boxing.boxBoolean(false))) {
                            ProducerScope<Boolean> producerScope = this.e;
                            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                            this.f9150a = 2;
                        } else {
                            Flow<Boolean> flowB = this.c.b(this.d);
                            C1546a c1546a = new C1546a(this.e, null);
                            this.f9150a = 1;
                        }
                    } else {
                        if (i != 1 && i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(View view, ProducerScope<? super Boolean> producerScope, S s, Continuation<? super a> continuation) {
                super(2, continuation);
                this.c = view;
                this.d = producerScope;
                this.e = s;
            }

            public final Object a(boolean z, Continuation<? super Unit> continuation) {
                return ((a) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.c, this.d, this.e, continuation);
                aVar.b = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return a(bool.booleanValue(), continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
            
                if (kotlinx.coroutines.flow.FlowKt.collectLatest(r8, r1, r7) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
            
                if (r8.send(r1, r7) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f9149a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.b) {
                        Flow flowB = T.b(ViewTreeLifecycleOwner.get(this.c));
                        C1545a c1545a = new C1545a(this.e, this.c, this.d, null);
                        this.f9149a = 1;
                    } else {
                        ProducerScope<Boolean> producerScope = this.d;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                        this.f9149a = 2;
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, S s, Continuation<? super b> continuation) {
            super(2, continuation);
            this.c = view;
            this.d = s;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((b) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.c, this.d, continuation);
            bVar.b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9148a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = (ProducerScope) this.b;
                Flow flowB = T.b(this.c);
                a aVar = new a(this.c, producerScope, this.d, null);
                this.f9148a = 1;
                if (FlowKt.collectLatest(flowB, aVar, this) == coroutine_suspended) {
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

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.Q
    public Flow<Boolean> a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return T.b(FlowKt.channelFlow(new b(view, this, null)));
    }

    public Flow<Boolean> b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return T.b(FlowKt.flow(new a(view, null)));
    }
}
