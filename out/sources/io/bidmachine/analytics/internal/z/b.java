package io.bidmachine.analytics.internal.z;

import com.explorestack.protobuf.Struct;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.internal.g.C6102d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final a g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1797b f10552a;
    private final io.bidmachine.analytics.internal.H.c b;
    private final String c;
    private final CoroutineScope d;
    private Job e;
    private final AtomicBoolean f = new AtomicBoolean(false);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.z.b$b, reason: collision with other inner class name */
    public static final class C1797b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MonitorConfig f10553a;
        private final String b;
        private final Struct c;

        public C1797b(MonitorConfig monitorConfig, String str, Struct struct) {
            this.f10553a = monitorConfig;
            this.b = str;
            this.c = struct;
        }

        public final Struct a() {
            return this.c;
        }

        public final MonitorConfig b() {
            return this.f10553a;
        }

        public final String c() {
            return this.b;
        }
    }

    static final class c extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10554a;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list, Continuation continuation) {
            super(2, continuation);
            this.c = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new c(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10554a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                List list = this.c;
                this.f10554a = 1;
                if (bVar.a(list, this) == coroutine_suspended) {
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

    static final class d extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10555a;

        d(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new d(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        
            if (r7.a(0, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10555a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long interval = b.this.f10552a.b().getInterval();
                this.f10555a = 1;
                if (DelayKt.delay(interval, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            b bVar = b.this;
            this.f10555a = 2;
        }
    }

    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10556a;
        Object b;
        /* synthetic */ Object c;
        int e;

        e(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return b.this.a((List) null, this);
        }
    }

    static final class f extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10557a;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(List list, Continuation continuation) {
            super(2, continuation);
            this.c = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new f(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10557a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                io.bidmachine.analytics.internal.B.a aVar = new io.bidmachine.analytics.internal.B.a(b.this.f10552a.b().getUrl(), b.this.f10552a.b().getName(), b.this.f10552a.a(), this.c, null, 16, null);
                this.f10557a = 1;
                objA = aVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = ((Result) obj).getValue();
            }
            b bVar = b.this;
            List list = this.c;
            if (Result.m15031isSuccessimpl(objA)) {
                bVar.b.b(list);
            }
            b bVar2 = b.this;
            List list2 = this.c;
            if (Result.m15027exceptionOrNullimpl(objA) != null) {
                bVar2.b.c(list2);
            }
            return Result.m15023boximpl(objA);
        }
    }

    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10558a;
        Object b;
        /* synthetic */ Object c;
        int e;

        g(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            Object objA = b.this.a(0, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    static final class h extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10559a;
        final /* synthetic */ C6102d c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(C6102d c6102d, Continuation continuation) {
            super(2, continuation);
            this.c = c6102d;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new h(this.c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
        
            if (r5.a(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
        
            if (r5.a(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10559a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Result.m15031isSuccessimpl(b.this.a(this.c))) {
                    b bVar = b.this;
                    int batchSize = bVar.f10552a.b().getBatchSize();
                    this.f10559a = 1;
                } else {
                    b bVar2 = b.this;
                    List listListOf = CollectionsKt.listOf(this.c);
                    this.f10559a = 2;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public b(io.bidmachine.analytics.internal.I.f fVar, C1797b c1797b, io.bidmachine.analytics.internal.H.c cVar) {
        this.f10552a = c1797b;
        this.b = cVar;
        this.c = c1797b.b().getName();
        this.d = CoroutineScopeKt.CoroutineScope(new CoroutineName("AnalyticsMonitor: " + c1797b.b().getName()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(fVar.c()));
    }

    public final String b() {
        return this.c;
    }

    public final void b(C6102d c6102d) {
        if (this.f.get()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new h(c6102d, null), 3, null);
    }

    public final void a() {
        if (this.f.compareAndSet(false, true)) {
            Object objA = this.b.a(this.f10552a.b().getName(), this.f10552a.c());
            if (Result.m15031isSuccessimpl(objA)) {
                BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new c((List) objA, null), 3, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(C6102d c6102d) {
        try {
            Result.Companion companion = Result.INSTANCE;
            return this.b.a(c6102d);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, Continuation continuation) {
        g gVar;
        b bVar;
        Object obj;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.e = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object obj2 = gVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.e;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj2);
                Result.Companion companion = Result.INSTANCE;
                Object objA = this.b.a(this.f10552a.b().getName(), this.f10552a.c(), this.f10552a.b().getBatchSize());
                if (Result.m15031isSuccessimpl(objA)) {
                    List list = (List) objA;
                    if (!list.isEmpty() && list.size() >= i) {
                        gVar.f10558a = this;
                        gVar.b = objA;
                        gVar.e = 1;
                        if (a(list, gVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        a(this, false, 1, null);
                    }
                }
                bVar = this;
                obj = objA;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = gVar.b;
                bVar = (b) gVar.f10558a;
                ResultKt.throwOnFailure(obj2);
            }
            if (Result.m15027exceptionOrNullimpl(obj) != null) {
                a(bVar, false, 1, null);
            }
            return Result.m15024constructorimpl(Result.m15023boximpl(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, Continuation continuation) {
        e eVar;
        Object objA;
        b bVar;
        Object obj;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.e = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object obj2 = eVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            objA = this.b.a(list);
            if (Result.m15031isSuccessimpl(objA)) {
                List listChunked = CollectionsKt.chunked(list, this.f10552a.b().getBatchSize());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
                Iterator it = listChunked.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(this.d, null, null, new f((List) it.next(), null), 3, null));
                }
                eVar.f10556a = this;
                eVar.b = objA;
                eVar.e = 1;
                if (AwaitKt.awaitAll(arrayList, eVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = this;
                obj = objA;
            } else {
                bVar = this;
                if (Result.m15027exceptionOrNullimpl(objA) != null) {
                    bVar.a(true);
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = eVar.b;
            bVar = (b) eVar.f10556a;
            ResultKt.throwOnFailure(obj2);
        }
        bVar.a(true);
        objA = obj;
        if (Result.m15027exceptionOrNullimpl(objA) != null) {
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ void a(b bVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        bVar.a(z);
    }

    private final void a(boolean z) {
        Job job;
        if (this.f.get()) {
            return;
        }
        if (z || (job = this.e) == null || !job.isActive()) {
            Job job2 = this.e;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.e = BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new d(null), 3, null);
        }
    }
}
