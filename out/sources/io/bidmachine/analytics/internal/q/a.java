package io.bidmachine.analytics.internal.q;

import io.bidmachine.analytics.internal.I.e;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.a.f;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f10322a;
    private U b;
    private final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    private final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    private final e e = new e();
    private final Lazy f = LazyKt.lazy(new X());
    private final Lazy g = LazyKt.lazy(new Y());
    private final Lazy h = LazyKt.lazy(new Z());
    private final Lazy i = LazyKt.lazy(new a0());
    public static final T j = new T(null);
    private static final Lazy k = LazyKt.lazy(C6137f.f10353a);
    private static final Lazy l = LazyKt.lazy(C6140i.f10356a);
    private static final Lazy m = LazyKt.lazy(C6136e.f10352a);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Lazy f10321n = LazyKt.lazy(C6139h.f10355a);
    private static final Lazy o = LazyKt.lazy(H.f10330a);
    private static final Lazy p = LazyKt.lazy(R.f10340a);
    private static final Lazy q = LazyKt.lazy(C6155x.f10371a);
    private static final Lazy r = LazyKt.lazy(C6157z.f10373a);
    private static final Lazy s = LazyKt.lazy(C6146o.f10362a);
    private static final Lazy t = LazyKt.lazy(L.f10334a);
    private static final Lazy u = LazyKt.lazy(M.f10335a);
    private static final Lazy v = LazyKt.lazy(N.f10336a);
    private static final Lazy w = LazyKt.lazy(O.f10337a);
    private static final Lazy x = LazyKt.lazy(Q.f10339a);
    private static final Lazy y = LazyKt.lazy(P.f10338a);
    private static final Lazy z = LazyKt.lazy(S.f10341a);
    private static final Lazy A = LazyKt.lazy(G.f10329a);
    private static final Lazy B = LazyKt.lazy(D.f10326a);
    private static final Lazy C = LazyKt.lazy(F.f10328a);
    private static final Lazy D = LazyKt.lazy(C6156y.f10372a);
    private static final Lazy E = LazyKt.lazy(C6153v.f10369a);
    private static final Lazy F = LazyKt.lazy(A.f10323a);
    private static final Lazy G = LazyKt.lazy(C6154w.f10370a);
    private static final Lazy H = LazyKt.lazy(C6151t.f10367a);
    private static final Lazy I = LazyKt.lazy(C6152u.f10368a);
    private static final Lazy J = LazyKt.lazy(B.f10324a);
    private static final Lazy K = LazyKt.lazy(J.f10332a);
    private static final Lazy L = LazyKt.lazy(C.f10325a);
    private static final Lazy M = LazyKt.lazy(E.f10327a);
    private static final Lazy N = LazyKt.lazy(I.f10331a);
    private static final Lazy O = LazyKt.lazy(C6150s.f10366a);
    private static final Lazy P = LazyKt.lazy(C6149r.f10365a);
    private static final Lazy Q = LazyKt.lazy(C6147p.f10363a);
    private static final Lazy R = LazyKt.lazy(K.f10333a);
    private static final Lazy S = LazyKt.lazy(C6148q.f10364a);
    private static final Lazy T = LazyKt.lazy(C6143l.f10359a);
    private static final Lazy U = LazyKt.lazy(C6142k.f10358a);
    private static final Lazy V = LazyKt.lazy(C6141j.f10357a);
    private static final Lazy W = LazyKt.lazy(C6144m.f10360a);
    private static final Lazy X = LazyKt.lazy(C6145n.f10361a);
    private static final Lazy Y = LazyKt.lazy(C6138g.f10354a);

    static final class A extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final A f10323a = new A();

        A() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AZJJXZkJ3T0V2Z==");
        }
    }

    static final class B extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final B f10324a = new B();

        B() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("MnclRXZtFmchBlcl5GdyFGU0V2Z=");
        }
    }

    static final class C extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C f10325a = new C();

        C() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2YpJHU0V2Z=");
        }
    }

    static final class D extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final D f10326a = new D();

        D() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("klEdjVHZvJHU0V2Z");
        }
    }

    static final class E extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final E f10327a = new E();

        E() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("l1WaUV2chh2YyVHU0V2Z");
        }
    }

    static final class F extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final F f10328a = new F();

        F() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gblt2bUV2chh2YyVHU0V2Z==");
        }
    }

    static final class G extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G f10329a = new G();

        G() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QZ15WZ2VmU0V2Z==");
        }
    }

    static final class H extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final H f10330a = new H();

        H() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gbvl2cyVmVrR2U0V2Z==");
        }
    }

    static final class I extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final I f10331a = new I();

        I() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lJXd0Fmbnl2U0V2Z");
        }
    }

    static final class J extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final J f10332a = new J();

        J() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("1t2U0V2Z");
        }
    }

    static final class K extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final K f10333a = new K();

        K() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lNmc192U0V2Z");
        }
    }

    static final class L extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final L f10334a = new L();

        L() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("UGZvNEazFGa=");
        }
    }

    static final class M extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final M f10335a = new M();

        M() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("cmbpJHdT9Gd=");
        }
    }

    static final class N extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final N f10336a = new N();

        N() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("UWduVmdlJFZBt2YhJHd=");
        }
    }

    static final class O extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final O f10337a = new O();

        O() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("42bpRHcpJ3YzJWdTVmcvR3U5FGbQt2YhJHd=");
        }
    }

    static final class P extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final P f10338a = new P();

        P() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QZzFGajJXdQVmcvR3U5FGbQt2YhJHVk5WQ5ZWayVmd==");
        }
    }

    static final class Q extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Q f10339a = new Q();

        Q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2chh2YyVHUlJ3b0NVehxGU5ZWayVmd=");
        }
    }

    static final class R extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final R f10340a = new R();

        R() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AZp9mck5WY==");
        }
    }

    static final class S extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S f10341a = new S();

        S() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set invoke() {
            T t = a.j;
            return SetsKt.setOf((Object[]) new String[]{t.M(), t.L()});
        }
    }

    public static final class T {
        public /* synthetic */ T(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set O() {
            return (Set) a.z.getValue();
        }

        public final String A() {
            return (String) a.M.getValue();
        }

        public final String B() {
            return (String) a.C.getValue();
        }

        public final String C() {
            return (String) a.A.getValue();
        }

        public final String D() {
            return (String) a.o.getValue();
        }

        public final String E() {
            return (String) a.N.getValue();
        }

        public final String F() {
            return (String) a.K.getValue();
        }

        public final String G() {
            return (String) a.R.getValue();
        }

        public final String H() {
            return (String) a.t.getValue();
        }

        public final String I() {
            return (String) a.u.getValue();
        }

        public final String J() {
            return (String) a.v.getValue();
        }

        public final String K() {
            return (String) a.w.getValue();
        }

        public final String L() {
            return (String) a.y.getValue();
        }

        public final String M() {
            return (String) a.x.getValue();
        }

        public final String N() {
            return (String) a.p.getValue();
        }

        public final String b() {
            return (String) a.k.getValue();
        }

        public final String c() {
            return (String) a.Y.getValue();
        }

        public final String d() {
            return (String) a.f10321n.getValue();
        }

        public final String e() {
            return (String) a.l.getValue();
        }

        public final String f() {
            return (String) a.V.getValue();
        }

        public final String g() {
            return (String) a.U.getValue();
        }

        public final String h() {
            return (String) a.T.getValue();
        }

        public final String i() {
            return (String) a.W.getValue();
        }

        public final String j() {
            return (String) a.X.getValue();
        }

        public final String k() {
            return (String) a.s.getValue();
        }

        public final String l() {
            return (String) a.Q.getValue();
        }

        public final String m() {
            return (String) a.S.getValue();
        }

        public final String n() {
            return (String) a.P.getValue();
        }

        public final String o() {
            return (String) a.O.getValue();
        }

        public final String p() {
            return (String) a.H.getValue();
        }

        public final String q() {
            return (String) a.I.getValue();
        }

        public final String r() {
            return (String) a.E.getValue();
        }

        public final String s() {
            return (String) a.G.getValue();
        }

        public final String t() {
            return (String) a.q.getValue();
        }

        public final String u() {
            return (String) a.D.getValue();
        }

        public final String v() {
            return (String) a.r.getValue();
        }

        public final String w() {
            return (String) a.F.getValue();
        }

        public final String x() {
            return (String) a.J.getValue();
        }

        public final String y() {
            return (String) a.L.getValue();
        }

        public final String z() {
            return (String) a.B.getValue();
        }

        private T() {
        }

        public final String a() {
            return (String) a.m.getValue();
        }
    }

    private static final class U {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10342a;
        private final Field b;
        private final Object c;
        private final Object d;

        public U(Object obj, Field field, Object obj2, Object obj3) {
            this.f10342a = obj;
            this.b = field;
            this.c = obj2;
            this.d = obj3;
        }

        public final Field a() {
            return this.b;
        }

        public final Object b() {
            return this.c;
        }

        public final Object c() {
            return this.f10342a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof U)) {
                return false;
            }
            U u = (U) obj;
            return Intrinsics.areEqual(this.f10342a, u.f10342a) && Intrinsics.areEqual(this.b, u.b) && Intrinsics.areEqual(this.c, u.c) && Intrinsics.areEqual(this.d, u.d);
        }

        public int hashCode() {
            return (((((this.f10342a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return super.toString();
        }
    }

    public static abstract class V {

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$V$a, reason: collision with other inner class name */
        public static final class C1778a extends V {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f10343a;
            private final String b;
            private final Long c;
            private final String d;
            private final String e;
            private final String f;
            private final Long g;
            private final Map h;
            private final Map i;

            public C1778a(String str, String str2, Long l, String str3, String str4, String str5, Long l2, Map map, Map map2) {
                super(null);
                this.f10343a = str;
                this.b = str2;
                this.c = l;
                this.d = str3;
                this.e = str4;
                this.f = str5;
                this.g = l2;
                this.h = map;
                this.i = map2;
            }

            public final Map a() {
                return this.h;
            }

            public final String b() {
                return this.d;
            }

            public final String c() {
                return this.e;
            }

            public final Map d() {
                return this.i;
            }

            public final Long e() {
                return this.c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1778a)) {
                    return false;
                }
                C1778a c1778a = (C1778a) obj;
                return Intrinsics.areEqual(this.f10343a, c1778a.f10343a) && Intrinsics.areEqual(this.b, c1778a.b) && Intrinsics.areEqual(this.c, c1778a.c) && Intrinsics.areEqual(this.d, c1778a.d) && Intrinsics.areEqual(this.e, c1778a.e) && Intrinsics.areEqual(this.f, c1778a.f) && Intrinsics.areEqual(this.g, c1778a.g) && Intrinsics.areEqual(this.h, c1778a.h) && Intrinsics.areEqual(this.i, c1778a.i);
            }

            public final Long f() {
                return this.g;
            }

            public final String g() {
                return this.b;
            }

            public final String h() {
                return this.f;
            }

            public int hashCode() {
                String str = this.f10343a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.b;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Long l = this.c;
                int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
                String str3 = this.d;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.e;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                Long l2 = this.g;
                int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
                Map map = this.h;
                int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
                Map map2 = this.i;
                return iHashCode8 + (map2 != null ? map2.hashCode() : 0);
            }

            public final String i() {
                return this.f10343a;
            }

            public String toString() {
                return super.toString();
            }
        }

        public static final class b extends V {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f10344a;
            private final String b;
            private final String c;
            private final Double d;
            private final String e;
            private final String f;
            private final String g;
            private final String h;
            private final Map i;
            private final Map j;

            public b(String str, String str2, String str3, Double d, String str4, String str5, String str6, String str7, Map map, Map map2) {
                super(null);
                this.f10344a = str;
                this.b = str2;
                this.c = str3;
                this.d = d;
                this.e = str4;
                this.f = str5;
                this.g = str6;
                this.h = str7;
                this.i = map;
                this.j = map2;
            }

            public final String a() {
                return this.h;
            }

            public final Map b() {
                return this.i;
            }

            public final String c() {
                return this.e;
            }

            public final String d() {
                return this.g;
            }

            public final String e() {
                return this.c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f10344a, bVar.f10344a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual((Object) this.d, (Object) bVar.d) && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g) && Intrinsics.areEqual(this.h, bVar.h) && Intrinsics.areEqual(this.i, bVar.i) && Intrinsics.areEqual(this.j, bVar.j);
            }

            public final String f() {
                return this.f;
            }

            public final Map g() {
                return this.j;
            }

            public final String h() {
                return this.f10344a;
            }

            public int hashCode() {
                String str = this.f10344a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.b;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.c;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Double d = this.d;
                int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
                String str4 = this.e;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.g;
                int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.h;
                int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
                Map map = this.i;
                int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
                Map map2 = this.j;
                return iHashCode9 + (map2 != null ? map2.hashCode() : 0);
            }

            public final String i() {
                return this.b;
            }

            public final Double j() {
                return this.d;
            }

            public String toString() {
                return super.toString();
            }
        }

        public /* synthetic */ V(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private V() {
        }
    }

    public interface W {
        void a(V v);
    }

    static final class X extends Lambda implements Function0 {
        X() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            a aVar = a.this;
            try {
                e eVar = aVar.e;
                T t = a.j;
                Class clsA = eVar.a(t.b());
                if (clsA == null) {
                    return null;
                }
                Object objA = e.a(aVar.e, clsA, t.t(), (List) null, 4, (Object) null);
                return objA == null ? e.a(aVar.e, clsA, t.v(), (List) null, 4, (Object) null) : objA;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    static final class Y extends Lambda implements Function0 {
        Y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(a.this.P() != null);
        }
    }

    static final class Z extends Lambda implements Function0 {
        Z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            Object objA;
            a aVar = a.this;
            try {
                e eVar = aVar.e;
                T t = a.j;
                Class clsA = eVar.a(t.d());
                if (clsA == null || (objA = e.a(aVar.e, clsA, t.D(), (List) null, 4, (Object) null)) == null) {
                    return null;
                }
                return objA.toString();
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$a, reason: collision with other inner class name */
    private final class C1779a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10348a;

        public C1779a(Object obj) {
            this.f10348a = obj;
        }

        private final Object a(Object obj, Method method, Object[] objArr) {
            if (Intrinsics.areEqual(method.getDeclaringClass(), Object.class)) {
                String name = method.getName();
                T t = a.j;
                if (Intrinsics.areEqual(name, t.k())) {
                    return Boolean.valueOf(obj == (objArr != null ? ArraysKt.getOrNull(objArr, 0) : null));
                }
                if (Intrinsics.areEqual(name, t.H())) {
                    return Integer.valueOf(System.identityHashCode(obj));
                }
                if (Intrinsics.areEqual(name, t.I())) {
                    return String.valueOf(System.identityHashCode(obj));
                }
                return null;
            }
            if (objArr != null) {
                String name2 = method.getName();
                T t2 = a.j;
                if (Intrinsics.areEqual(name2, t2.J())) {
                    Object orNull = ArraysKt.getOrNull(objArr, 0);
                    if (orNull != null && a.this.a((Class) orNull.getClass()) && !a.this.c.isEmpty()) {
                        a aVar = a.this;
                        aVar.a(aVar.a(orNull));
                    }
                } else if (Intrinsics.areEqual(name2, t2.K())) {
                    Object orNull2 = ArraysKt.getOrNull(objArr, 0);
                    if (orNull2 != null && a.this.a((Class) orNull2.getClass()) && !a.this.d.isEmpty()) {
                        a aVar2 = a.this;
                        aVar2.a((V) aVar2.b(orNull2));
                    }
                } else if (t2.O().contains(name2)) {
                    Object orNull3 = ArraysKt.getOrNull(objArr, 0);
                    if (!a.this.d.isEmpty() && orNull3 != null && a.this.a((Class) orNull3.getClass())) {
                        a aVar3 = a.this;
                        aVar3.a((V) aVar3.c(orNull3));
                    }
                }
            }
            return objArr == null ? method.invoke(this.f10348a, null) : method.invoke(this.f10348a, Arrays.copyOf(objArr, objArr.length));
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            try {
                System.nanoTime();
                Object objA = a(obj, method, objArr);
                System.nanoTime();
                return objA;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    static final class a0 extends Lambda implements Function0 {
        a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f invoke() {
            String strQ = a.this.Q();
            if (strQ == null) {
                return null;
            }
            return f.d.a(StringsKt.replace$default(strQ, a.j.N(), "", false, 4, (Object) null));
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$b, reason: case insensitive filesystem */
    private static final class C6133b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10350a;
        private final Field b;
        private final Object c;

        public C6133b(Object obj, Field field, Object obj2) {
            this.f10350a = obj;
            this.b = field;
            this.c = obj2;
        }

        public final Field a() {
            return this.b;
        }

        public final Object b() {
            return this.c;
        }

        public final Object c() {
            return this.f10350a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6133b)) {
                return false;
            }
            C6133b c6133b = (C6133b) obj;
            return Intrinsics.areEqual(this.f10350a, c6133b.f10350a) && Intrinsics.areEqual(this.b, c6133b.b) && Intrinsics.areEqual(this.c, c6133b.c);
        }

        public int hashCode() {
            return (((this.f10350a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$c, reason: case insensitive filesystem */
    public static final class C6134c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10351a;
        private final String b;
        private final String c;
        private final Double d;
        private final Map e;

        public C6134c(String str, String str2, String str3, Double d, Map map) {
            this.f10351a = str;
            this.b = str2;
            this.c = str3;
            this.d = d;
            this.e = map;
        }

        public final String a() {
            return this.c;
        }

        public final Map b() {
            return this.e;
        }

        public final String c() {
            return this.b;
        }

        public final String d() {
            return this.f10351a;
        }

        public final Double e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6134c)) {
                return false;
            }
            C6134c c6134c = (C6134c) obj;
            return Intrinsics.areEqual(this.f10351a, c6134c.f10351a) && Intrinsics.areEqual(this.b, c6134c.b) && Intrinsics.areEqual(this.c, c6134c.c) && Intrinsics.areEqual((Object) this.d, (Object) c6134c.d) && Intrinsics.areEqual(this.e, c6134c.e);
        }

        public int hashCode() {
            String str = this.f10351a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Double d = this.d;
            return ((iHashCode3 + (d != null ? d.hashCode() : 0)) * 31) + this.e.hashCode();
        }

        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$d, reason: case insensitive filesystem */
    public interface InterfaceC6135d {
        void a(C6134c c6134c);
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$e, reason: case insensitive filesystem */
    static final class C6136e extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6136e f10352a = new C6136e();

        C6136e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("yVGbk5WYIlHdpZXa0NWY");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$f, reason: case insensitive filesystem */
    static final class C6137f extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6137f f10353a = new C6137f();

        C6137f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("0NXdqRWQusGZz5CdzVnakFmLt92Y");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$g, reason: case insensitive filesystem */
    static final class C6138g extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6138g f10354a = new C6138g();

        C6138g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("usGZz5CdzVnakFmLt92Y");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$h, reason: case insensitive filesystem */
    static final class C6139h extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6139h f10355a = new C6139h();

        C6139h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AbpRXVusGZz5CdzVnakFmLt92Y==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$i, reason: case insensitive filesystem */
    static final class C6140i extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6140i f10356a = new C6140i();

        C6140i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gclxGZuFGS5RXa2lGdjFUSusGZz5CdzVnakFmLt92Y==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$j, reason: case insensitive filesystem */
    static final class C6141j extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6141j f10357a = new C6141j();

        C6141j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("Qnb192YfNnbvl2czVmcw1WafRWY=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$k, reason: case insensitive filesystem */
    static final class C6142k extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6142k f10358a = new C6142k();

        C6142k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("Qnbl1WZjFGbw9VZ15WZ2VmcfRWY=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$l, reason: case insensitive filesystem */
    static final class C6143l extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6143l f10359a = new C6143l();

        C6143l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("0lmb19VZ15WZ2VmcfRWY");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$m, reason: case insensitive filesystem */
    static final class C6144m extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6144m f10360a = new C6144m();

        C6144m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("z1WYyFGcft2YhJGbsF2Y");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$n, reason: case insensitive filesystem */
    static final class C6145n extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6145n f10361a = new C6145n();

        C6145n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("MXbhJXYw9lcl5GdyFGc=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$o, reason: case insensitive filesystem */
    static final class C6146o extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6146o f10362a = new C6146o();

        C6146o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("zxWY1FXZ");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$p, reason: case insensitive filesystem */
    static final class C6147p extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6147p f10363a = new C6147p();

        C6147p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("05WdvN0cu9WazNXZyBXbJRWQ0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$q, reason: case insensitive filesystem */
    static final class C6148q extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6148q f10364a = new C6148q();

        C6148q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("way92d0VmTlVnblZXZSRWQ0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$r, reason: case insensitive filesystem */
    static final class C6149r extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6149r f10365a = new C6149r();

        C6149r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("05WZtV2YhxGUlVnblZXZSRWQ0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$s, reason: case insensitive filesystem */
    static final class C6150s extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6150s f10366a = new C6150s();

        C6150s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("Adp5WVlVnblZXZSRWQ0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$t, reason: case insensitive filesystem */
    static final class C6151t extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6151t f10367a = new C6151t();

        C6151t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AZJt2YhJGbsF2Q0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$u, reason: case insensitive filesystem */
    static final class C6152u extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6152u f10368a = new C6152u();

        C6152u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("zJXZ0VWbhJXYQt2YhJGbsF2Q0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$v, reason: case insensitive filesystem */
    static final class C6153v extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6153v f10369a = new C6153v();

        C6153v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("k3YuVmcyV3Q0V2Z=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$w, reason: case insensitive filesystem */
    static final class C6154w extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6154w f10370a = new C6154w();

        C6154w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("klkbvlGdhNWasBXdkVGR0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$x, reason: case insensitive filesystem */
    static final class C6155x extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6155x f10371a = new C6155x();

        C6155x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lNmbhR3culEdsVXYmVGR0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$y, reason: case insensitive filesystem */
    static final class C6156y extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6156y f10372a = new C6156y();

        C6156y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gblt2bURnblZXR0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$z, reason: case insensitive filesystem */
    static final class C6157z extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6157z f10373a = new C6157z();

        C6157z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2YuFGdz5WS0V2Z=");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object P() {
        return this.f.getValue();
    }

    private final synchronized boolean V() {
        boolean zT;
        if (S()) {
            zT = T();
        } else {
            W();
            zT = false;
        }
        return zT;
    }

    public final String Q() {
        return (String) this.h.getValue();
    }

    public final f R() {
        return (f) this.i.getValue();
    }

    public final boolean S() {
        return (this.c.isEmpty() && this.d.isEmpty()) ? false : true;
    }

    public final synchronized boolean T() {
        Object objM15024constructorimpl;
        if (this.f10322a) {
            return true;
        }
        Object objP = P();
        if (objP == null) {
            return false;
        }
        Class clsA = this.e.a(j.e());
        if (clsA == null) {
            return false;
        }
        C6133b c6133bD = d(objP);
        if (c6133bD == null) {
            return false;
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(clsA.getClassLoader(), new Class[]{clsA}, new C1779a(c6133bD.b()));
        try {
            Result.Companion companion = Result.INSTANCE;
            c6133bD.a().setAccessible(true);
            c6133bD.a().set(c6133bD.c(), objNewProxyInstance);
            objM15024constructorimpl = Result.m15024constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = bool;
        }
        if (!((Boolean) objM15024constructorimpl).booleanValue()) {
            return false;
        }
        this.b = new U(c6133bD.c(), c6133bD.a(), c6133bD.b(), objNewProxyInstance);
        this.f10322a = true;
        return true;
    }

    public final boolean U() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    public final synchronized void W() {
        U u2 = this.b;
        if (u2 == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            u2.a().setAccessible(true);
            u2.a().set(u2.c(), u2.b());
            Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        this.b = null;
        this.f10322a = false;
    }

    private final C6133b d(Object obj) {
        Object objM15024constructorimpl;
        Field declaredField;
        Object obj2;
        Class clsA = this.e.a(j.e());
        if (clsA == null) {
            return null;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(j.a());
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null) {
                try {
                    declaredField.setAccessible(true);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable unused2) {
                }
                try {
                    obj2 = declaredField.get(obj);
                } catch (Throwable unused3) {
                    obj2 = null;
                }
                if (obj2 != null && clsA.isAssignableFrom(obj2.getClass())) {
                    return new C6133b(obj, declaredField, obj2);
                }
                return null;
            }
        }
        for (Field field : this.e.b(obj.getClass())) {
            if (clsA.isAssignableFrom(field.getType())) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(field.get(obj));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
                    objM15024constructorimpl = null;
                }
                if (objM15024constructorimpl != null) {
                    return new C6133b(obj, field, objM15024constructorimpl);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V.b c(Object obj) {
        String str;
        String string;
        String str2;
        String string2;
        String str3;
        String string3;
        String str4;
        Map map;
        e eVar = this.e;
        T t2 = j;
        Object objA = e.a(eVar, obj, t2.C(), (List) null, 4, (Object) null);
        Number number = objA instanceof Number ? (Number) objA : null;
        Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
        Object objA2 = e.a(this.e, obj, t2.z(), (List) null, 4, (Object) null);
        String string4 = objA2 != null ? objA2.toString() : null;
        Object objA3 = e.a(this.e, obj, t2.B(), (List) null, 4, (Object) null);
        String string5 = objA3 != null ? objA3.toString() : null;
        Object objA4 = e.a(this.e, obj, t2.u(), (List) null, 4, (Object) null);
        String string6 = objA4 != null ? objA4.toString() : null;
        Object objA5 = e.a(this.e, obj, t2.r(), (List) null, 4, (Object) null);
        String string7 = objA5 != null ? objA5.toString() : null;
        Object objA6 = e.a(this.e, obj, t2.w(), (List) null, 4, (Object) null);
        if (objA6 != null) {
            str = string7;
            string = objA6.toString();
        } else {
            str = string7;
            string = null;
        }
        Object objA7 = e.a(this.e, obj, t2.s(), (List) null, 4, (Object) null);
        if (objA7 != null) {
            str2 = str;
            string2 = objA7.toString();
        } else {
            str2 = str;
            string2 = null;
        }
        Object objA8 = e.a(this.e, obj, t2.p(), (List) null, 4, (Object) null);
        if (objA8 != null) {
            str3 = str2;
            string3 = objA8.toString();
        } else {
            str3 = str2;
            string3 = null;
        }
        Object objA9 = e.a(this.e, obj, t2.q(), (List) null, 4, (Object) null);
        if (objA9 instanceof Map) {
            str4 = str3;
            map = (Map) objA9;
        } else {
            str4 = str3;
            map = null;
        }
        Object objA10 = e.a(this.e, obj, t2.x(), (List) null, 4, (Object) null);
        return new V.b(string4, string5, string6, dValueOf, str4, string, string2, string3, map, objA10 instanceof Map ? (Map) objA10 : null);
    }

    public final void b(InterfaceC6135d interfaceC6135d) {
        this.c.remove(interfaceC6135d);
        V();
    }

    public final void b(W w2) {
        this.d.remove(w2);
        V();
    }

    public final boolean a(InterfaceC6135d interfaceC6135d) {
        this.c.add(interfaceC6135d);
        return V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V.C1778a b(Object obj) {
        String str;
        String string;
        String str2;
        Map map;
        e eVar = this.e;
        T t2 = j;
        Object objA = e.a(eVar, obj, t2.y(), (List) null, 4, (Object) null);
        Object objA2 = e.a(this.e, obj, t2.A(), (List) null, 4, (Object) null);
        Object objA3 = e.a(this.e, obj, t2.F(), (List) null, 4, (Object) null);
        String string2 = objA3 != null ? objA3.toString() : null;
        Object objA4 = e.a(this.e, obj, t2.B(), (List) null, 4, (Object) null);
        String string3 = objA4 != null ? objA4.toString() : null;
        Number number = objA instanceof Number ? (Number) objA : null;
        Long lValueOf = number != null ? Long.valueOf(number.longValue()) : null;
        Object objA5 = e.a(this.e, obj, t2.r(), (List) null, 4, (Object) null);
        String string4 = objA5 != null ? objA5.toString() : null;
        Object objA6 = e.a(this.e, obj, t2.w(), (List) null, 4, (Object) null);
        String string5 = objA6 != null ? objA6.toString() : null;
        Object objA7 = e.a(this.e, obj, t2.E(), (List) null, 4, (Object) null);
        if (objA7 != null) {
            str = string4;
            string = objA7.toString();
        } else {
            str = string4;
            string = null;
        }
        Number number2 = objA2 instanceof Number ? (Number) objA2 : null;
        Long lValueOf2 = number2 != null ? Long.valueOf(number2.longValue()) : null;
        Object objA8 = e.a(this.e, obj, t2.q(), (List) null, 4, (Object) null);
        if (objA8 instanceof Map) {
            str2 = str;
            map = (Map) objA8;
        } else {
            str2 = str;
            map = null;
        }
        Object objA9 = e.a(this.e, obj, t2.x(), (List) null, 4, (Object) null);
        return new V.C1778a(string2, string3, lValueOf, str2, string5, string, lValueOf2, map, objA9 instanceof Map ? (Map) objA9 : null);
    }

    public final boolean a(W w2) {
        this.d.add(w2);
        return V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C6134c a(Object obj) {
        e eVar = this.e;
        T t2 = j;
        Object objA = e.a(eVar, obj, t2.C(), (List) null, 4, (Object) null);
        Number number = objA instanceof Number ? (Number) objA : null;
        Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objA2 = e.a(this.e, obj, t2.o(), (List) null, 4, (Object) null);
        if (objA2 != null) {
            linkedHashMap.put(t2.h(), objA2);
        }
        Object objA3 = e.a(this.e, obj, t2.n(), (List) null, 4, (Object) null);
        if (objA3 != null) {
            linkedHashMap.put(t2.g(), objA3);
        }
        Object objA4 = e.a(this.e, obj, t2.l(), (List) null, 4, (Object) null);
        if (objA4 != null) {
            linkedHashMap.put(t2.f(), objA4);
        }
        Object objA5 = e.a(this.e, obj, t2.q(), (List) null, 4, (Object) null);
        Map map = objA5 instanceof Map ? (Map) objA5 : null;
        if (map != null) {
            linkedHashMap.put(t2.i(), map);
        }
        Object objA6 = e.a(this.e, obj, t2.x(), (List) null, 4, (Object) null);
        Map map2 = objA6 instanceof Map ? (Map) objA6 : null;
        if (map2 != null) {
            linkedHashMap.put(t2.j(), map2);
        }
        Object objA7 = e.a(this.e, obj, t2.G(), (List) null, 4, (Object) null);
        String string = objA7 != null ? objA7.toString() : null;
        Object objA8 = e.a(this.e, obj, t2.m(), (List) null, 4, (Object) null);
        String string2 = objA8 != null ? objA8.toString() : null;
        Object objA9 = e.a(this.e, obj, t2.r(), (List) null, 4, (Object) null);
        return new C6134c(string, string2, objA9 != null ? objA9.toString() : null, dValueOf, linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(C6134c c6134c) {
        Object objM15024constructorimpl;
        for (InterfaceC6135d interfaceC6135d : this.c) {
            try {
                Result.Companion companion = Result.INSTANCE;
                interfaceC6135d.a(c6134c);
                objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(V v2) {
        Object objM15024constructorimpl;
        for (W w2 : this.d) {
            try {
                Result.Companion companion = Result.INSTANCE;
                w2.a(v2);
                objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Class cls) {
        return cls != null && StringsKt.startsWith$default(cls.getName(), j.c(), false, 2, (Object) null);
    }
}
