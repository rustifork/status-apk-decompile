package io.bidmachine.analytics.internal.l;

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

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f10199n;
    private final b o;
    private final C1764a p;
    public static final u q = new u(null);
    private static final Lazy r = LazyKt.lazy(q.f10216a);
    private static final Lazy s = LazyKt.lazy(l.f10211a);
    private static final Lazy t = LazyKt.lazy(k.f10210a);
    private static final Lazy u = LazyKt.lazy(e.f10204a);
    private static final Lazy v = LazyKt.lazy(m.f10212a);
    private static final Lazy w = LazyKt.lazy(r.f10217a);
    private static final Lazy x = LazyKt.lazy(h.f10207a);
    private static final Lazy y = LazyKt.lazy(n.f10213a);
    private static final Lazy z = LazyKt.lazy(t.f10219a);
    private static final Lazy A = LazyKt.lazy(s.f10218a);
    private static final Lazy B = LazyKt.lazy(p.f10215a);
    private static final Lazy C = LazyKt.lazy(g.f10206a);
    private static final Lazy D = LazyKt.lazy(i.f10208a);
    private static final Lazy E = LazyKt.lazy(f.f10205a);
    private static final Lazy F = LazyKt.lazy(c.f10202a);
    private static final Lazy G = LazyKt.lazy(d.f10203a);
    private static final Lazy H = LazyKt.lazy(j.f10209a);
    private static final Lazy I = LazyKt.lazy(o.f10214a);

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.l.a$a, reason: collision with other inner class name */
    private final class C1764a implements a.W {
        public C1764a() {
        }

        @Override // io.bidmachine.analytics.internal.q.a.W
        public void a(a.V v) {
            Map map;
            Map mapA = a.this.a(AbstractC6114a.i.c(), a.this.f());
            if (v instanceof a.V.b) {
                u uVar = a.q;
                mapA.put(uVar.l(), uVar.r());
                a.V.b bVar = (a.V.b) v;
                String strH = bVar.h();
                if (strH != null) {
                    mapA.put(uVar.j(), strH);
                }
                String strI = bVar.i();
                if (strI != null) {
                    mapA.put(uVar.n(), strI);
                }
                String strE = bVar.e();
                if (strE != null) {
                    mapA.put(uVar.e(), strE);
                }
                Double dJ = bVar.j();
                if (dJ != null) {
                    mapA.put(uVar.i(), Double.valueOf(dJ.doubleValue()));
                }
                String strC = bVar.c();
                if (strC != null) {
                    mapA.put(uVar.c(), strC);
                }
                String strF = bVar.f();
                if (strF != null) {
                    mapA.put(uVar.g(), strF);
                }
                String strD = bVar.d();
                if (strD != null) {
                    mapA.put(uVar.d(), strD);
                }
                String strA = bVar.a();
                if (strA != null) {
                    mapA.put(uVar.a(), strA);
                }
                Map mapB = bVar.b();
                if (mapB != null) {
                    if (mapB.isEmpty()) {
                        mapB = null;
                    }
                    if (mapB != null) {
                        mapA.put(uVar.b(), mapB);
                    }
                }
                Map mapG = bVar.g();
                if (mapG != null) {
                    map = mapG.isEmpty() ? null : mapG;
                    if (map != null) {
                        mapA.put(uVar.h(), map);
                    }
                }
            } else if (v instanceof a.V.C1778a) {
                u uVar2 = a.q;
                mapA.put(uVar2.l(), uVar2.q());
                a.V.C1778a c1778a = (a.V.C1778a) v;
                String strI2 = c1778a.i();
                if (strI2 != null) {
                    mapA.put(uVar2.j(), strI2);
                }
                String strG = c1778a.g();
                if (strG != null) {
                    mapA.put(uVar2.n(), strG);
                }
                Long lE = c1778a.e();
                if (lE != null) {
                    mapA.put(uVar2.i(), Long.valueOf(lE.longValue()));
                }
                String strB = c1778a.b();
                if (strB != null) {
                    mapA.put(uVar2.c(), strB);
                }
                String strC2 = c1778a.c();
                if (strC2 != null) {
                    mapA.put(uVar2.g(), strC2);
                }
                String strH2 = c1778a.h();
                if (strH2 != null) {
                    mapA.put(uVar2.p(), strH2);
                }
                Long lF = c1778a.f();
                if (lF != null) {
                    mapA.put(uVar2.m(), Long.valueOf(lF.longValue()));
                }
                Map mapA2 = c1778a.a();
                if (mapA2 != null) {
                    if (mapA2.isEmpty()) {
                        mapA2 = null;
                    }
                    if (mapA2 != null) {
                        mapA.put(uVar2.b(), mapA2);
                    }
                }
                Map mapD = c1778a.d();
                if (mapD != null) {
                    map = mapD.isEmpty() ? null : mapD;
                    if (map != null) {
                        mapA.put(uVar2.h(), map);
                    }
                }
            }
            a.this.a(mapA);
        }
    }

    private final class b implements b.F0 {
        public b() {
        }

        @Override // io.bidmachine.analytics.internal.q.b.F0
        public void a(b.E0 e0) {
            Map mapA = a.this.a(AbstractC6114a.i.d(), a.this.g());
            String strF = e0.f();
            if (strF != null) {
                mapA.put(a.q.o(), strF);
            }
            String strD = e0.d();
            if (strD != null) {
                mapA.put(a.q.j(), strD);
            }
            String strC = e0.c();
            if (strC != null) {
                mapA.put(a.q.i(), strC);
            }
            String strA = e0.a();
            if (strA != null) {
                mapA.put(a.q.c(), strA);
            }
            String strE = e0.e();
            if (strE != null) {
                mapA.put(a.q.k(), strE);
            }
            String strG = e0.g();
            if (strG != null) {
                mapA.put(a.q.p(), strG);
            }
            Map mapB = e0.b();
            if (mapB.isEmpty()) {
                mapB = null;
            }
            if (mapB != null) {
                mapA.put(a.q.f(), mapB);
            }
            a.this.a(mapA);
        }
    }

    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10202a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("QWaft2YhJGbsF2Y=");
        }
    }

    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f10203a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("wcyVGdl1WYyFGcft2YhJGbsF2Y==");
        }
    }

    static final class e extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10204a = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("k3YuVmcyV3Y=");
        }
    }

    static final class f extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f10205a = new f();

        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("AZp9lbvlGdhNWasBXdkVGZ==");
        }
    }

    static final class g extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f10206a = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("4WZr9GdfRnblZXZ=");
        }
    }

    static final class h extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f10207a = new h();

        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("zFmc0hXZ");
        }
    }

    static final class i extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f10208a = new i();

        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("QWafJXZkJ3b=");
        }
    }

    static final class j extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f10209a = new j();

        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("zJXZ0VWbhJXYw9lcl5GdyFGc");
        }
    }

    static final class k extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f10210a = new k();

        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("U2YpJHc=");
        }
    }

    static final class l extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f10211a = new l();

        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("AZp9FdjVHZvJHc==");
        }
    }

    static final class m extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f10212a = new m();

        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("QY0FGZfV2chh2YyVHc==");
        }
    }

    static final class n extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f10213a = new n();

        n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("AZul2afV2chh2YyVHc==");
        }
    }

    static final class o extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f10214a = new o();

        o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("QZtlGdfV2chh2YyVHc==");
        }
    }

    static final class p extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f10215a = new p();

        p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("4WZr9GdfV2chh2YyVHc=");
        }
    }

    static final class q extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f10216a = new q();

        q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("QZwlHdfV2chh2YyVHc==");
        }
    }

    static final class r extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f10217a = new r();

        r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("lJXd0Fmbnl2c");
        }
    }

    static final class s extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f10218a = new s();

        s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("42bpRHcpJ3YzJWdz9VZy9Gdz9VehxGc=");
        }
    }

    static final class t extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f10219a = new t();

        t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("Q3clVXclJ3Xu9Wa0F2YpZWayVmd=");
        }
    }

    public static final class u {
        public /* synthetic */ u(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return (String) a.F.getValue();
        }

        public final String b() {
            return (String) a.G.getValue();
        }

        public final String c() {
            return (String) a.u.getValue();
        }

        public final String d() {
            return (String) a.E.getValue();
        }

        public final String e() {
            return (String) a.C.getValue();
        }

        public final String f() {
            return (String) a.x.getValue();
        }

        public final String g() {
            return (String) a.D.getValue();
        }

        public final String h() {
            return (String) a.H.getValue();
        }

        public final String i() {
            return (String) a.t.getValue();
        }

        public final String j() {
            return (String) a.s.getValue();
        }

        public final String k() {
            return (String) a.v.getValue();
        }

        public final String l() {
            return (String) a.y.getValue();
        }

        public final String m() {
            return (String) a.I.getValue();
        }

        public final String n() {
            return (String) a.B.getValue();
        }

        public final String o() {
            return (String) a.r.getValue();
        }

        public final String p() {
            return (String) a.w.getValue();
        }

        public final String q() {
            return (String) a.A.getValue();
        }

        public final String r() {
            return (String) a.z.getValue();
        }

        private u() {
        }
    }

    public a(C6090a c6090a) {
        super(c6090a);
        this.f10199n = "mip";
        this.o = new b();
        this.p = new C1764a();
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public String a() {
        return this.f10199n;
    }

    @Override // io.bidmachine.analytics.internal.j.AbstractC6114a
    public void l() {
        h().b((a.W) this.p);
    }

    @Override // io.bidmachine.analytics.internal.j.AbstractC6114a
    public void m() {
        i().b((b.F0) this.o);
    }

    @Override // io.bidmachine.analytics.internal.j.AbstractC6114a
    public void n() {
        h().a((a.W) this.p);
    }

    @Override // io.bidmachine.analytics.internal.j.AbstractC6114a
    public void o() {
        i().a((b.F0) this.o);
    }
}
