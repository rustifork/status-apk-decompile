package io.bidmachine.analytics.internal.k;

import io.bidmachine.analytics.internal.a.C6090a;
import io.bidmachine.analytics.internal.j.AbstractC6114a;
import io.bidmachine.analytics.internal.q.a;
import io.bidmachine.analytics.internal.q.b;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC6114a {
    public static final h q = new h(null);
    private static final Lazy r = LazyKt.lazy(f.f10197a);
    private static final Lazy s = LazyKt.lazy(g.f10198a);
    private static final Lazy t = LazyKt.lazy(d.f10195a);
    private static final Lazy u = LazyKt.lazy(e.f10196a);
    private static final Lazy v = LazyKt.lazy(c.f10194a);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f10191n;
    private final b o;
    private final C1763a p;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.k.a$a, reason: collision with other inner class name */
    private final class C1763a implements a.InterfaceC6135d {
        public C1763a() {
        }

        @Override // io.bidmachine.analytics.internal.q.a.InterfaceC6135d
        public void a(a.C6134c c6134c) {
            Map mapA = a.this.a(AbstractC6114a.i.c(), a.this.f());
            String strC = c6134c.c();
            if (strC != null) {
                mapA.put(a.q.d(), strC);
            }
            String strD = c6134c.d();
            if (strD != null) {
                mapA.put(a.q.e(), strD);
            }
            Double dE = c6134c.e();
            if (dE != null) {
                mapA.put(a.q.b(), Double.valueOf(dE.doubleValue()));
            }
            String strA = c6134c.a();
            if (strA != null) {
                mapA.put(a.q.c(), strA);
            }
            Map mapB = c6134c.b();
            if (mapB.isEmpty()) {
                mapB = null;
            }
            if (mapB != null) {
                mapA.put(a.q.a(), mapB);
            }
            a.this.a(mapA);
        }
    }

    private final class b implements b.InterfaceC1781b {
        public b() {
        }

        @Override // io.bidmachine.analytics.internal.q.b.InterfaceC1781b
        public void a(b.C6158a c6158a) {
            Map mapA = a.this.a(AbstractC6114a.i.d(), a.this.g());
            String strC = c6158a.c();
            if (strC != null) {
                mapA.put(a.q.d(), strC);
            }
            String strD = c6158a.d();
            if (strD != null) {
                mapA.put(a.q.e(), strD);
            }
            Double dE = c6158a.e();
            if (dE != null) {
                mapA.put(a.q.b(), Double.valueOf(dE.doubleValue()));
            }
            String strA = c6158a.a();
            if (strA != null) {
                mapA.put(a.q.c(), strA);
            }
            Map mapB = c6158a.b();
            if (mapB.isEmpty()) {
                mapB = null;
            }
            if (mapB != null) {
                mapA.put(a.q.a(), mapB);
            }
            a.this.a(mapA);
        }
    }

    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10194a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("MnclRXZtFmchB3Xt9GdzV3Y=");
        }
    }

    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f10195a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("QZ15WZ2VmcfRnblZXZ==");
        }
    }

    static final class e extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10196a = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("Qej5WZyJXdj9VZ15WZ2VmcfRnblZXZ==");
        }
    }

    static final class f extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f10197a = new f();

        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("smcvdHdl52Xu9Wa0FWakVWb=");
        }
    }

    static final class g extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f10198a = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("smcvdHdl52Xu9Wa0FmepRXZu9Wb=");
        }
    }

    public static final class h {
        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return (String) a.v.getValue();
        }

        public final String b() {
            return (String) a.t.getValue();
        }

        public final String c() {
            return (String) a.u.getValue();
        }

        public final String d() {
            return (String) a.r.getValue();
        }

        public final String e() {
            return (String) a.s.getValue();
        }

        private h() {
        }
    }

    public a(C6090a c6090a) {
        super(c6090a);
        this.f10191n = "mia";
        this.o = new b();
        this.p = new C1763a();
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public String a() {
        return this.f10191n;
    }

    @Override // io.bidmachine.analytics.internal.j.AbstractC6114a
    public void l() {
        h().b((a.InterfaceC6135d) this.p);
    }

    @Override // io.bidmachine.analytics.internal.j.AbstractC6114a
    public void m() {
        i().b((b.InterfaceC1781b) this.o);
    }

    @Override // io.bidmachine.analytics.internal.j.AbstractC6114a
    public void n() {
        h().a((a.InterfaceC6135d) this.p);
    }

    @Override // io.bidmachine.analytics.internal.j.AbstractC6114a
    public void o() {
        i().a((b.InterfaceC1781b) this.o);
    }
}
