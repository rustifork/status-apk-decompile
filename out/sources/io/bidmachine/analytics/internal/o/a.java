package io.bidmachine.analytics.internal.o;

import android.content.Context;
import io.bidmachine.analytics.internal.I.b;
import io.bidmachine.analytics.internal.a.C6090a;
import io.bidmachine.analytics.internal.g.EnumC6099a;
import io.bidmachine.analytics.internal.g.EnumC6105g;
import io.bidmachine.analytics.internal.g.h;
import io.bidmachine.analytics.internal.h.InterfaceC6107b;
import io.bidmachine.analytics.internal.i.AbstractC6112a;
import io.bidmachine.analytics.internal.m.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends io.bidmachine.analytics.internal.m.a {
    private final C6090a k;
    private final Function1 l;
    private final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private F f10234n;
    public static final A o = new A(null);
    private static final Lazy p = LazyKt.lazy(m.f10255a);
    private static final Lazy q = LazyKt.lazy(k.f10253a);
    private static final Lazy r = LazyKt.lazy(j.f10252a);
    private static final Lazy s = LazyKt.lazy(l.f10254a);
    private static final Lazy t = LazyKt.lazy(C6115b.f10244a);
    private static final Lazy u = LazyKt.lazy(C6116c.f10245a);
    private static final Lazy v = LazyKt.lazy(C6118e.f10247a);
    private static final Lazy w = LazyKt.lazy(C6117d.f10246a);
    private static final Lazy x = LazyKt.lazy(x.f10266a);
    private static final Lazy y = LazyKt.lazy(z.f10268a);
    private static final Lazy z = LazyKt.lazy(y.f10267a);
    private static final Lazy A = LazyKt.lazy(h.f10250a);
    private static final Lazy B = LazyKt.lazy(i.f10251a);
    private static final Lazy C = LazyKt.lazy(s.f10261a);
    private static final Lazy D = LazyKt.lazy(t.f10262a);
    private static final Lazy E = LazyKt.lazy(C6119f.f10248a);
    private static final Lazy F = LazyKt.lazy(g.f10249a);
    private static final Lazy G = LazyKt.lazy(q.f10259a);
    private static final Lazy H = LazyKt.lazy(r.f10260a);
    private static final Lazy I = LazyKt.lazy(n.f10256a);
    private static final Lazy J = LazyKt.lazy(p.f10258a);
    private static final Lazy K = LazyKt.lazy(v.f10264a);
    private static final Lazy L = LazyKt.lazy(u.f10263a);
    private static final Lazy M = LazyKt.lazy(o.f10257a);
    private static final Lazy N = LazyKt.lazy(w.f10265a);

    public static final class A {
        public /* synthetic */ A(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return (String) a.t.getValue();
        }

        public final String b() {
            return (String) a.u.getValue();
        }

        public final String c() {
            return (String) a.w.getValue();
        }

        public final String d() {
            return (String) a.v.getValue();
        }

        public final String e() {
            return (String) a.E.getValue();
        }

        public final String f() {
            return (String) a.F.getValue();
        }

        public final String g() {
            return (String) a.A.getValue();
        }

        public final String h() {
            return (String) a.B.getValue();
        }

        public final String i() {
            return (String) a.r.getValue();
        }

        public final String j() {
            return (String) a.q.getValue();
        }

        public final String k() {
            return (String) a.s.getValue();
        }

        public final String l() {
            return (String) a.p.getValue();
        }

        public final String m() {
            return (String) a.I.getValue();
        }

        public final String n() {
            return (String) a.M.getValue();
        }

        public final String o() {
            return (String) a.J.getValue();
        }

        public final String p() {
            return (String) a.G.getValue();
        }

        public final String q() {
            return (String) a.H.getValue();
        }

        public final String r() {
            return (String) a.C.getValue();
        }

        public final String s() {
            return (String) a.D.getValue();
        }

        public final String t() {
            return (String) a.L.getValue();
        }

        public final String u() {
            return (String) a.K.getValue();
        }

        public final String v() {
            return (String) a.N.getValue();
        }

        public final String w() {
            return (String) a.x.getValue();
        }

        public final String x() {
            return (String) a.z.getValue();
        }

        public final String y() {
            return (String) a.y.getValue();
        }

        private A() {
        }
    }

    public static final class B implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC6107b f10235a;
        private Method b;

        public B(InterfaceC6107b interfaceC6107b) {
            this.f10235a = interfaceC6107b;
        }

        private final JSONObject a(Object obj) {
            try {
                Method method = this.b;
                if (method == null) {
                    method = obj.getClass().getMethod(a.o.n(), null);
                    this.b = method;
                }
                Object objInvoke = method.invoke(obj, null);
                if (objInvoke instanceof JSONObject) {
                    return (JSONObject) objInvoke;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object orNull;
            String name = method.getName();
            A a2 = a.o;
            if (Intrinsics.areEqual(name, a2.m())) {
                return Boolean.valueOf(obj == (objArr != null ? ArraysKt.getOrNull(objArr, 0) : null));
            }
            if (Intrinsics.areEqual(name, a2.o())) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            if (Intrinsics.areEqual(name, a2.u())) {
                return a2.v();
            }
            if (Intrinsics.areEqual(method.getName(), a2.t()) && objArr != null && (orNull = ArraysKt.getOrNull(objArr, 0)) != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    JSONObject jSONObjectA = a(orNull);
                    if (jSONObjectA == null || jSONObjectA.length() <= 0) {
                        this.f10235a.a(new io.bidmachine.analytics.internal.g.h("isimp", h.a.MONITOR_NO_CONTENT, null, 4, null));
                        return null;
                    }
                    try {
                        this.f10235a.a(io.bidmachine.analytics.internal.I.g.a(jSONObjectA));
                    } catch (Throwable th) {
                        this.f10235a.a(new io.bidmachine.analytics.internal.g.h("isimp", h.a.MONITOR_BAD_CONTENT, io.bidmachine.analytics.internal.I.g.a(th)));
                    }
                    Result.m15024constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m15024constructorimpl(ResultKt.createFailure(th2));
                }
            }
            return null;
        }
    }

    public static final class C implements E {
        public static final C1767a e = new C1767a(null);
        private final Object b;
        private final Method c;
        private final Method d;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$C$a, reason: collision with other inner class name */
        public static final class C1767a {

            /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$C$a$a, reason: collision with other inner class name */
            static final class C1768a extends Lambda implements Function3 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C1768a f10236a = new C1768a();

                C1768a() {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final E invoke(Object obj, Method method, Method method2) {
                    return new C(obj, method, method2);
                }
            }

            public /* synthetic */ C1767a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final E a(InterfaceC6107b interfaceC6107b) {
                E.C1771a c1771a = E.f10238a;
                A a2 = a.o;
                return c1771a.a(interfaceC6107b, a2.e(), a2.f(), a2.p(), a2.q(), C1768a.f10236a);
            }

            private C1767a() {
            }
        }

        public C(Object obj, Method method, Method method2) {
            this.b = obj;
            this.c = method;
            this.d = method2;
        }

        @Override // io.bidmachine.analytics.internal.o.a.E
        public void a() throws IllegalAccessException, InvocationTargetException {
            this.c.invoke(null, this.b);
        }

        @Override // io.bidmachine.analytics.internal.o.a.E
        public void b() throws IllegalAccessException, InvocationTargetException {
            this.d.invoke(null, this.b);
        }
    }

    public static final class D implements E {
        public static final C1769a e = new C1769a(null);
        private final Object b;
        private final Method c;
        private final Method d;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$D$a, reason: collision with other inner class name */
        public static final class C1769a {

            /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$D$a$a, reason: collision with other inner class name */
            static final class C1770a extends Lambda implements Function3 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C1770a f10237a = new C1770a();

                C1770a() {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final E invoke(Object obj, Method method, Method method2) {
                    return new D(obj, method, method2);
                }
            }

            public /* synthetic */ C1769a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final E a(InterfaceC6107b interfaceC6107b) {
                E.C1771a c1771a = E.f10238a;
                A a2 = a.o;
                return c1771a.a(interfaceC6107b, a2.g(), a2.h(), a2.r(), a2.s(), C1770a.f10237a);
            }

            private C1769a() {
            }
        }

        public D(Object obj, Method method, Method method2) {
            this.b = obj;
            this.c = method;
            this.d = method2;
        }

        @Override // io.bidmachine.analytics.internal.o.a.E
        public void a() throws IllegalAccessException, InvocationTargetException {
            this.c.invoke(null, this.b);
        }

        @Override // io.bidmachine.analytics.internal.o.a.E
        public void b() throws IllegalAccessException, InvocationTargetException {
            this.d.invoke(null, this.b);
        }
    }

    public interface E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1771a f10238a = C1771a.f10239a;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$E$a, reason: collision with other inner class name */
        public static final class C1771a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ C1771a f10239a = new C1771a();

            private C1771a() {
            }

            public final E a(InterfaceC6107b interfaceC6107b, String str, String str2, String str3, String str4, Function3 function3) {
                Class<?> cls;
                Class<?> cls2;
                try {
                    cls = Class.forName(str);
                } catch (Throwable unused) {
                    cls = null;
                }
                if (cls == null) {
                    return null;
                }
                try {
                    cls2 = Class.forName(str2);
                } catch (Throwable unused2) {
                    cls2 = null;
                }
                if (cls2 == null) {
                    return null;
                }
                return (E) function3.invoke(Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new B(interfaceC6107b)), cls.getMethod(str3, cls2), cls.getMethod(str4, cls2));
            }
        }

        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$a, reason: collision with other inner class name */
    public static final class C1773a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1773a f10243a = new C1773a();

        C1773a() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final F invoke(InterfaceC6107b interfaceC6107b) {
            return new F(interfaceC6107b, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$b, reason: case insensitive filesystem */
    static final class C6115b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6115b f10244a = new C6115b();

        C6115b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("QkFOTkVS");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$c, reason: case insensitive filesystem */
    static final class C6116c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6116c f10245a = new C6116c();

        C6116c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("SU5URVJTVElUSUFM");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$d, reason: case insensitive filesystem */
    static final class C6117d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6117d f10246a = new C6117d();

        C6117d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("TkFUSVZFQUQ=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$e, reason: case insensitive filesystem */
    static final class C6118e extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6118e f10247a = new C6118e();

        C6118e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("UkVXQVJERURfVklERU8=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$f, reason: case insensitive filesystem */
    static final class C6119f extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6119f f10248a = new C6119f();

        C6119f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLmlyb25zb3VyY2UubWVkaWF0aW9uc2RrLklyb25Tb3VyY2U=");
        }
    }

    static final class g extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f10249a = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLmlyb25zb3VyY2UubWVkaWF0aW9uc2RrLmltcHJlc3Npb25EYXRhLkltcHJlc3Npb25EYXRhTGlzdGVuZXI=");
        }
    }

    static final class h extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f10250a = new h();

        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLnVuaXR5M2QubWVkaWF0aW9uLkxldmVsUGxheQ==");
        }
    }

    static final class i extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f10251a = new i();

        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLnVuaXR5M2QubWVkaWF0aW9uLmltcHJlc3Npb24uTGV2ZWxQbGF5SW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    static final class j extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f10252a = new j();

        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWRGb3JtYXQ=");
        }
    }

    static final class k extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f10253a = new k();

        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWROZXR3b3Jr");
        }
    }

    static final class l extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f10254a = new l();

        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cHJlY2lzaW9u");
        }
    }

    static final class m extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f10255a = new m();

        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cmV2ZW51ZQ==");
        }
    }

    static final class n extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f10256a = new n();

        n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("ZXF1YWxz");
        }
    }

    static final class o extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f10257a = new o();

        o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Z2V0QWxsRGF0YQ==");
        }
    }

    static final class p extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f10258a = new p();

        p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("aGFzaENvZGU=");
        }
    }

    static final class q extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f10259a = new q();

        q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWRkSW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    static final class r extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f10260a = new r();

        r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cmVtb3ZlSW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    static final class s extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f10261a = new s();

        s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWRkSW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    static final class t extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f10262a = new t();

        t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cmVtb3ZlSW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    static final class u extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f10263a = new u();

        u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("b25JbXByZXNzaW9uU3VjY2Vzcw==");
        }
    }

    static final class v extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f10264a = new v();

        v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("dG9TdHJpbmc=");
        }
    }

    static final class w extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w f10265a = new w();

        w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("TGlzdGVuZXI=");
        }
    }

    static final class x extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final x f10266a = new x();

        x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("QklE");
        }
    }

    static final class y extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y f10267a = new y();

        y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Q1BN");
        }
    }

    static final class z extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final z f10268a = new z();

        z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("UkFURQ==");
        }
    }

    public /* synthetic */ a(C6090a c6090a, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(c6090a, (i2 & 2) != 0 ? C1773a.f10243a : function1);
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public String a() {
        return this.m;
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    /* JADX INFO: renamed from: a */
    public void b(AbstractC6112a.b bVar) {
        super.b(bVar);
        this.f10234n = (F) this.l.invoke(this);
    }

    @Override // io.bidmachine.analytics.internal.m.a
    public a.b b(Map map) {
        Object obj;
        String string;
        A a2 = o;
        Float fA = b.a(map.get(a2.l()));
        if (fA == null || (obj = map.get(a2.j())) == null || (string = obj.toString()) == null) {
            return null;
        }
        return new a.b(null, this.k.e().currentTimeMillis(), 0, fA, d(map), string, null, false, 197, null);
    }

    @Override // io.bidmachine.analytics.internal.m.a
    public EnumC6099a c(Map map) {
        String string;
        String upperCase;
        A a2 = o;
        Object obj = map.get(a2.i());
        if (obj != null && (string = obj.toString()) != null && (upperCase = string.toUpperCase(Locale.US)) != null) {
            if (Intrinsics.areEqual(upperCase, a2.a())) {
                return EnumC6099a.BANNER;
            }
            if (Intrinsics.areEqual(upperCase, a2.b())) {
                return EnumC6099a.INTERSTITIAL;
            }
            if (Intrinsics.areEqual(upperCase, a2.d())) {
                return EnumC6099a.REWARDED;
            }
            if (Intrinsics.areEqual(upperCase, a2.c())) {
                return EnumC6099a.NATIVE;
            }
        }
        return null;
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void e(Context context) {
        F f = this.f10234n;
        if (f != null) {
            f.a();
        }
    }

    @Override // io.bidmachine.analytics.internal.m.a, io.bidmachine.analytics.internal.h.AbstractC6109d
    public void f(Context context) {
        super.f(context);
        F f = this.f10234n;
        if (f != null) {
            f.b();
        }
    }

    public a(C6090a c6090a, Function1 function1) {
        super(c6090a);
        this.k = c6090a;
        this.l = function1;
        this.m = "isimp";
    }

    private final EnumC6105g d(Map map) {
        String string;
        String upperCase;
        A a2 = o;
        Object obj = map.get(a2.k());
        if (obj == null || (string = obj.toString()) == null || (upperCase = string.toUpperCase(Locale.US)) == null) {
            return EnumC6105g.ESTIMATED;
        }
        return Intrinsics.areEqual(upperCase, a2.w()) ? true : Intrinsics.areEqual(upperCase, a2.y()) ? EnumC6105g.PRECISE : Intrinsics.areEqual(upperCase, a2.x()) ? EnumC6105g.ESTIMATED : EnumC6105g.ESTIMATED;
    }

    public static final class F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC6107b f10240a;
        private final E b;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$F$a, reason: collision with other inner class name */
        static final class C1772a extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC6107b f10241a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1772a(InterfaceC6107b interfaceC6107b) {
                super(0);
                this.f10241a = interfaceC6107b;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final E invoke() {
                return D.e.a(this.f10241a);
            }
        }

        static final class b extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC6107b f10242a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(InterfaceC6107b interfaceC6107b) {
                super(0);
                this.f10242a = interfaceC6107b;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final E invoke() {
                return C.e.a(this.f10242a);
            }
        }

        public F(InterfaceC6107b interfaceC6107b, List list) {
            E e;
            this.f10240a = interfaceC6107b;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    e = null;
                    break;
                } else {
                    e = (E) ((Function0) it.next()).invoke();
                    if (e != null) {
                        break;
                    }
                }
            }
            if (e == null) {
                throw new IllegalArgumentException("No implementation found for isimp");
            }
            this.b = e;
        }

        public final void a() {
            this.b.b();
        }

        public final void b() {
            this.b.a();
        }

        public /* synthetic */ F(InterfaceC6107b interfaceC6107b, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC6107b, (i & 2) != 0 ? CollectionsKt.listOf((Object[]) new Function0[]{new C1772a(interfaceC6107b), new b(interfaceC6107b)}) : list);
        }
    }
}
