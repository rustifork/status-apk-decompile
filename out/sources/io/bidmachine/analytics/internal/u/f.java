package io.bidmachine.analytics.internal.u;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.a.C6090a;
import io.bidmachine.analytics.internal.a.f;
import io.bidmachine.analytics.internal.h.InterfaceC6106a;
import io.bidmachine.analytics.internal.r.a;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends io.bidmachine.analytics.internal.r.a implements InterfaceC6106a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f10536n = new b(null);
    private final C6090a g;
    private final Function1 h;
    private Context i;
    private io.bidmachine.analytics.internal.u.b j;
    private e k;
    private boolean l;
    private final String m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10537a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.u.b invoke(Context context) {
            return new io.bidmachine.analytics.internal.u.b(context);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10538a;
        /* synthetic */ Object b;
        int d;

        c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return f.this.a(null, this);
        }
    }

    public /* synthetic */ f(C6090a c6090a, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c6090a, (i & 2) != 0 ? a.f10537a : function1);
    }

    private final g d() {
        return this.g.d().c();
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public String a() {
        return this.m;
    }

    @Override // io.bidmachine.analytics.internal.r.a
    public boolean c() {
        return this.l;
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.h.AbstractC6109d
    public void e(Context context) {
        super.e(context);
        io.bidmachine.analytics.internal.u.b bVar = this.j;
        if (bVar != null) {
            bVar.j();
        }
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.h.AbstractC6109d
    public void f(Context context) {
        io.bidmachine.analytics.internal.u.b bVar = this.j;
        if (bVar != null) {
            bVar.i();
        }
        super.f(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.analytics.internal.r.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(ReaderConfig.Rule rule, Continuation continuation) throws FileNotFoundException {
        c cVar;
        f fVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.d = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objA = cVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            io.bidmachine.analytics.internal.u.b bVar = this.j;
            if (bVar == null) {
                throw new IllegalArgumentException("Not configured");
            }
            Duration.Companion companion = Duration.INSTANCE;
            long jM16402getInWholeMillisecondsimpl = Duration.m16402getInWholeMillisecondsimpl(DurationKt.toDuration(10, DurationUnit.SECONDS));
            cVar.f10538a = this;
            cVar.d = 1;
            objA = bVar.a(jM16402getInWholeMillisecondsimpl, cVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            fVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (f) cVar.f10538a;
            ResultKt.throwOnFailure(objA);
        }
        io.bidmachine.analytics.internal.u.a aVar = (io.bidmachine.analytics.internal.u.a) objA;
        fVar.d().a(aVar);
        e eVar = fVar.k;
        if (aVar != null && eVar != null) {
            eVar.a();
            eVar.a(io.bidmachine.analytics.internal.v.b.f10542a.a(aVar));
        }
        if (aVar == null) {
            throw new FileNotFoundException("Data not received yet");
        }
        if (aVar.f()) {
            throw new FileNotFoundException("Data is empty");
        }
        return aVar.b();
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void d(Context context) {
        this.i = context;
    }

    public f(C6090a c6090a, Function1 function1) {
        this.g = c6090a;
        this.h = function1;
        this.l = true;
        this.m = "apur";
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.h.AbstractC6109d
    /* JADX INFO: renamed from: a */
    public void b(a.C1782a c1782a) {
        super.b(c1782a);
        Context context = this.i;
        if (context != null) {
            if (c1782a.c().size() == 1) {
                ReaderConfig.Rule rule = (ReaderConfig.Rule) CollectionsKt.first(c1782a.c());
                if (rule instanceof ReaderConfig.Rule.PurRule) {
                    ReaderConfig.Rule.PurRule purRule = (ReaderConfig.Rule.PurRule) rule;
                    List listSplit$default = StringsKt.split$default((CharSequence) io.bidmachine.analytics.internal.I.g.b(purRule.getPath()), new String[]{"-"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2) {
                        f.a aVar = io.bidmachine.analytics.internal.a.f.d;
                        io.bidmachine.analytics.internal.a.f fVarA = aVar.a(StringsKt.trim((CharSequence) listSplit$default.get(0)).toString());
                        if (fVarA != null) {
                            io.bidmachine.analytics.internal.a.f fVarA2 = aVar.a(StringsKt.trim((CharSequence) listSplit$default.get(1)).toString());
                            if (fVarA2 != null) {
                                io.bidmachine.analytics.internal.u.b bVar = this.j;
                                if (bVar == null) {
                                    bVar = (io.bidmachine.analytics.internal.u.b) this.h.invoke(context);
                                }
                                this.j = bVar;
                                io.bidmachine.analytics.internal.a.f fVarL = bVar.l();
                                if (fVarL != null) {
                                    if (fVarL.compareTo(fVarA) >= 0 && fVarL.compareTo(fVarA2) <= 0) {
                                        if (bVar.u()) {
                                            if (bVar.t()) {
                                                this.l = purRule.getShouldReport();
                                                e eVar = this.k;
                                                if (eVar != null) {
                                                    Result.m15023boximpl(eVar.b());
                                                }
                                                String query = purRule.getQuery();
                                                this.k = query != null ? e.c.a(query) : null;
                                                return;
                                            }
                                            throw new IllegalStateException("No permission");
                                        }
                                        throw new IllegalStateException("No host found");
                                    }
                                    throw new IllegalStateException(("Version " + fVarL + " not supported by config").toString());
                                }
                                throw new IllegalStateException("Version not found");
                            }
                            throw new IllegalStateException("Max version not found");
                        }
                        throw new IllegalStateException("Min version not found");
                    }
                    throw new IllegalStateException("Path should contains min and max value");
                }
                throw new IllegalStateException(("Reader " + a() + " accept only PurRule").toString());
            }
            throw new IllegalStateException(("Reader " + a() + " should contains only one rule, received " + c1782a.c().size()).toString());
        }
        throw new IllegalArgumentException("Context is null");
    }

    @Override // io.bidmachine.analytics.internal.h.InterfaceC6106a
    public Object a(String str) {
        e eVar;
        if (!Intrinsics.areEqual(str, "iap") || (eVar = this.k) == null) {
            return null;
        }
        Object objC = eVar.c();
        return (Boolean) (Result.m15030isFailureimpl(objC) ? null : objC);
    }
}
