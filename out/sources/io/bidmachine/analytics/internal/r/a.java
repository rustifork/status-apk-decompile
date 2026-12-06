package io.bidmachine.analytics.internal.r;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.I.f;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.g.h;
import io.bidmachine.analytics.internal.h.AbstractC6109d;
import io.bidmachine.analytics.internal.h.InterfaceC6108c;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends AbstractC6109d {
    private final Lazy d = LazyKt.lazy(d.f10469a);
    private Job e;
    private C1782a f;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.r.a$a, reason: collision with other inner class name */
    public static final class C1782a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f10466a;
        private final List b;
        private final InterfaceC6108c c;

        public C1782a(long j, List list, InterfaceC6108c interfaceC6108c) {
            this.f10466a = j;
            this.b = list;
            this.c = interfaceC6108c;
        }

        public final InterfaceC6108c a() {
            return this.c;
        }

        public final long b() {
            return this.f10466a;
        }

        public final List c() {
            return this.b;
        }
    }

    static final class b extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10467a;
        Object b;
        Object c;
        int d;
        private /* synthetic */ Object e;
        final /* synthetic */ C1782a f;
        final /* synthetic */ a g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C1782a c1782a, a aVar, Continuation continuation) {
            super(2, continuation);
            this.f = c1782a;
            this.g = aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            b bVar = new b(this.f, this.g, continuation);
            bVar.e = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
        
            r11 = r7;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b8 -> B:11:0x0041). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            a aVar;
            Collection collection;
            Iterator it;
            CoroutineScope coroutineScope2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.d;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.e;
            } else {
                if (i == 1) {
                    it = (Iterator) this.c;
                    collection = (Collection) this.b;
                    aVar = (a) this.f10467a;
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.e;
                    ResultKt.throwOnFailure(obj);
                    Object value = ((Result) obj).getValue();
                    if (Result.m15030isFailureimpl(value)) {
                        value = null;
                    }
                    InterfaceC6108c.a aVar2 = (InterfaceC6108c.a) value;
                    if (aVar2 == null) {
                        collection.add(aVar2);
                        coroutineScope2 = coroutineScope3;
                    } else {
                        coroutineScope2 = coroutineScope3;
                    }
                    if (it.hasNext()) {
                        ReaderConfig.Rule rule = (ReaderConfig.Rule) it.next();
                        this.e = coroutineScope2;
                        this.f10467a = aVar;
                        this.b = collection;
                        this.c = it;
                        this.d = 1;
                        Object objB = aVar.b(rule, this);
                        if (objB != coroutine_suspended) {
                            coroutineScope3 = coroutineScope2;
                            value = objB;
                            if (Result.m15030isFailureimpl(value)) {
                            }
                            InterfaceC6108c.a aVar22 = (InterfaceC6108c.a) value;
                            if (aVar22 == null) {
                            }
                            if (it.hasNext()) {
                                List list = (List) collection;
                                if (this.g.c()) {
                                    this.f.a().a(list);
                                }
                                long jB = this.f.b();
                                this.e = coroutineScope2;
                                this.f10467a = null;
                                this.b = null;
                                this.c = null;
                                this.d = 2;
                                if (DelayKt.delay(jB, this) != coroutine_suspended) {
                                    coroutineScope = coroutineScope2;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.e;
                ResultKt.throwOnFailure(obj);
            }
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.INSTANCE;
            }
            List listC = this.f.c();
            a aVar3 = this.g;
            ArrayList arrayList = new ArrayList();
            CoroutineScope coroutineScope4 = coroutineScope;
            it = listC.iterator();
            coroutineScope2 = coroutineScope4;
            aVar = aVar3;
            collection = arrayList;
            if (it.hasNext()) {
            }
            return coroutine_suspended;
        }
    }

    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10468a;
        Object b;
        /* synthetic */ Object c;
        int e;

        c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            Object objB = a.this.b(null, this);
            return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Result.m15023boximpl(objB);
        }
    }

    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f10469a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineScope invoke() {
            return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(f.g.a().c()));
        }
    }

    public abstract Object a(ReaderConfig.Rule rule, Continuation continuation);

    public boolean c() {
        return true;
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void e(Context context) {
        Job job = this.e;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void f(Context context) {
        Job job = this.e;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        C1782a c1782a = this.f;
        if (c1782a == null) {
            return;
        }
        this.e = BuildersKt__Builders_commonKt.launch$default(b(), null, null, new b(c1782a, this, null), 3, null);
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(C1782a c1782a) {
        this.f = c1782a;
    }

    public final CoroutineScope b() {
        return (CoroutineScope) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ReaderConfig.Rule rule, Continuation continuation) throws Throwable {
        c cVar;
        Throwable th;
        a aVar;
        Object objM15024constructorimpl;
        h.a aVar2;
        String strA;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.e = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objA = cVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            try {
                Result.Companion companion = Result.INSTANCE;
                cVar.f10468a = this;
                cVar.b = rule;
                cVar.e = 1;
                objA = a(rule, cVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = this;
            } catch (Throwable th2) {
                th = th2;
                aVar = this;
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rule = (ReaderConfig.Rule) cVar.b;
            aVar = (a) cVar.f10468a;
            try {
                ResultKt.throwOnFailure(objA);
            } catch (Throwable th3) {
                th = th3;
                Result.Companion companion22 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
        }
        objM15024constructorimpl = Result.m15024constructorimpl((String) objA);
        ReaderConfig.Rule rule2 = rule;
        String str = (String) (Result.m15030isFailureimpl(objM15024constructorimpl) ? null : objM15024constructorimpl);
        if (str != null) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m15024constructorimpl(new InterfaceC6108c.a(rule2, str, null, 4, null));
        }
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
        if (!(thM15027exceptionOrNullimpl instanceof CancellationException)) {
            if (thM15027exceptionOrNullimpl instanceof FileNotFoundException) {
                aVar2 = h.a.READER_NO_CONTENT;
            } else if (thM15027exceptionOrNullimpl instanceof SecurityException) {
                aVar2 = h.a.READER_NO_ACCESS;
            } else {
                aVar2 = thM15027exceptionOrNullimpl instanceof IllegalStateException ? h.a.READER_BAD_CONTENT : h.a.READER_INVALID;
            }
            if (thM15027exceptionOrNullimpl == null || (strA = g.a(thM15027exceptionOrNullimpl)) == null) {
                strA = "";
            }
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m15024constructorimpl(new InterfaceC6108c.a(rule2, null, new h(aVar.a(), aVar2, strA), 2, null));
        }
        throw thM15027exceptionOrNullimpl;
    }
}
