package io.bidmachine.analytics.internal.z;

import com.explorestack.protobuf.Struct;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.C.a;
import io.bidmachine.analytics.internal.I.f;
import io.bidmachine.analytics.internal.g.C6103e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10560a;
    private final io.bidmachine.analytics.internal.H.e b;
    private final String c;
    private final CoroutineScope d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReaderConfig f10561a;
        private final String b;
        private final Struct c;
        private final a.InterfaceC1748a d;

        public a(ReaderConfig readerConfig, String str, Struct struct, a.InterfaceC1748a interfaceC1748a) {
            this.f10561a = readerConfig;
            this.b = str;
            this.c = struct;
            this.d = interfaceC1748a;
        }

        public final a.InterfaceC1748a a() {
            return this.d;
        }

        public final Struct b() {
            return this.c;
        }

        public final ReaderConfig c() {
            return this.f10561a;
        }
    }

    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10562a;
        /* synthetic */ Object b;
        int d;

        b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            Object objA = c.this.a((String) null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.z.c$c, reason: collision with other inner class name */
    static final class C1798c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10563a;
        /* synthetic */ Object b;
        int d;

        C1798c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return c.this.a((List) null, this);
        }
    }

    static final class d extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10564a;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List list, Continuation continuation) {
            super(2, continuation);
            this.c = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return c.this.new d(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10564a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                io.bidmachine.analytics.internal.C.a aVar = new io.bidmachine.analytics.internal.C.a(c.this.f10560a.c().getUrl(), c.this.f10560a.c().getName(), c.this.f10560a.b(), this.c, c.this.f10560a.a(), null, 32, null);
                this.f10564a = 1;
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
            c cVar = c.this;
            List list = this.c;
            if (Result.m15031isSuccessimpl(objA)) {
                io.bidmachine.analytics.internal.H.e eVar = cVar.b;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((C6103e) obj2).b() != null) {
                        arrayList.add(obj2);
                    }
                }
                eVar.b(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (((C6103e) obj3).b() == null) {
                        arrayList2.add(obj3);
                    }
                }
                cVar.b.c(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    cVar.a((C6103e) it.next());
                }
            }
            c cVar2 = c.this;
            List list2 = this.c;
            if (Result.m15027exceptionOrNullimpl(objA) != null) {
                cVar2.b.c(list2);
            }
            return Result.m15023boximpl(objA);
        }
    }

    static final class e extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10565a;
        int b;
        final /* synthetic */ String d;
        final /* synthetic */ List e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, List list, Continuation continuation) {
            super(2, continuation);
            this.d = str;
            this.e = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return c.this.new e(this.d, this.e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
        
            if (r10.a(r1, r9) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List arrayList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                c cVar = c.this;
                String str = this.d;
                List list = this.e;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((C6103e) obj2).b() != null) {
                        arrayList2.add(obj2);
                    }
                }
                cVar.a(str, arrayList2);
                List<C6103e> list2 = this.e;
                c cVar2 = c.this;
                for (C6103e c6103e : list2) {
                    if (Result.m15030isFailureimpl(cVar2.a(c6103e))) {
                        arrayList.add(c6103e);
                    }
                }
                c cVar3 = c.this;
                String str2 = this.d;
                this.f10565a = arrayList;
                this.b = 1;
                if (cVar3.a(str2, this) != coroutine_suspended) {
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
            arrayList = (List) this.f10565a;
            ResultKt.throwOnFailure(obj);
            ((Result) obj).getValue();
            if (!arrayList.isEmpty()) {
                c cVar4 = c.this;
                this.f10565a = null;
                this.b = 2;
            }
            return Unit.INSTANCE;
        }
    }

    public c(f fVar, a aVar, io.bidmachine.analytics.internal.H.e eVar) {
        this.f10560a = aVar;
        this.b = eVar;
        this.c = aVar.c().getName();
        this.d = CoroutineScopeKt.CoroutineScope(new CoroutineName("AnalyticsMonitor: " + aVar.c().getName()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(fVar.c()));
    }

    public final void b(String str, List list) {
        BuildersKt__Builders_commonKt.launch$default(this.d, null, null, new e(str, list, null), 3, null);
    }

    public final String a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(String str, List list) {
        try {
            Result.Companion companion = Result.INSTANCE;
            io.bidmachine.analytics.internal.H.e eVar = this.b;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C6103e) it.next()).e());
            }
            return Result.m15024constructorimpl(Result.m15023boximpl(eVar.a(str, arrayList)));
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
    public final Object a(String str, Continuation continuation) {
        b bVar;
        Object objA;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                objA = this.b.a(str);
                if (Result.m15031isSuccessimpl(objA)) {
                    List list = (List) objA;
                    if (!list.isEmpty()) {
                        bVar.f10562a = objA;
                        bVar.d = 1;
                        if (a(list, bVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objA = bVar.f10562a;
                ResultKt.throwOnFailure(obj);
            }
            return Result.m15024constructorimpl(Result.m15023boximpl(objA));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(C6103e c6103e) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (c6103e.b() != null) {
                return this.b.a(c6103e);
            }
            Object objA = this.b.a(c6103e.d(), c6103e.e());
            if (Result.m15030isFailureimpl(objA)) {
                objA = null;
            }
            C6103e c6103e2 = (C6103e) objA;
            if (c6103e2 == null) {
                return this.b.a(c6103e);
            }
            return this.b.b(C6103e.a(c6103e, c6103e2.c(), null, 0L, null, null, null, (this.f10560a.c().getUniqueOnly() && Intrinsics.areEqual(c6103e.a(), c6103e2.a())) ? false : true, 62, null));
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
    public final Object a(List list, Continuation continuation) {
        C1798c c1798c;
        if (continuation instanceof C1798c) {
            c1798c = (C1798c) continuation;
            int i = c1798c.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1798c.d = i - Integer.MIN_VALUE;
            } else {
                c1798c = new C1798c(continuation);
            }
        }
        Object obj = c1798c.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c1798c.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Object objA = this.b.a(list);
            if (Result.m15031isSuccessimpl(objA)) {
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.d, null, null, new d(list, null), 3, null);
                c1798c.f10563a = objA;
                c1798c.d = 1;
                if (deferredAsync$default.await(c1798c) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
