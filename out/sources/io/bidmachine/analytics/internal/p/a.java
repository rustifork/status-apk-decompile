package io.bidmachine.analytics.internal.p;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import io.bidmachine.analytics.internal.I.b;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.a.C6090a;
import io.bidmachine.analytics.internal.g.EnumC6099a;
import io.bidmachine.analytics.internal.g.EnumC6105g;
import io.bidmachine.analytics.internal.g.h;
import io.bidmachine.analytics.internal.h.InterfaceC6107b;
import io.bidmachine.analytics.internal.i.AbstractC6112a;
import io.bidmachine.analytics.internal.m.a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends io.bidmachine.analytics.internal.m.a {
    private final C6090a k;
    private final String l;
    private final AtomicBoolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private M f10269n;
    private final Lazy o;
    public static final K p = new K(null);
    private static final Lazy q = LazyKt.lazy(z.f10320a);
    private static final Lazy r = LazyKt.lazy(s.f10313a);
    private static final Lazy s = LazyKt.lazy(x.f10318a);
    private static final Lazy t = LazyKt.lazy(C.f10272a);
    private static final Lazy u = LazyKt.lazy(w.f10317a);
    private static final Lazy v = LazyKt.lazy(v.f10316a);
    private static final Lazy w = LazyKt.lazy(t.f10314a);
    private static final Lazy x = LazyKt.lazy(y.f10319a);
    private static final Lazy y = LazyKt.lazy(C6129k.f10305a);
    private static final Lazy z = LazyKt.lazy(C6130l.f10306a);
    private static final Lazy A = LazyKt.lazy(C6131m.f10307a);
    private static final Lazy B = LazyKt.lazy(C6132n.f10308a);
    private static final Lazy C = LazyKt.lazy(A.f10270a);
    private static final Lazy D = LazyKt.lazy(D.f10273a);
    private static final Lazy E = LazyKt.lazy(u.f10315a);
    private static final Lazy F = LazyKt.lazy(B.f10271a);
    private static final Lazy G = LazyKt.lazy(E.f10274a);
    private static final Lazy H = LazyKt.lazy(r.f10312a);
    private static final Lazy I = LazyKt.lazy(p.f10310a);
    private static final Lazy J = LazyKt.lazy(o.f10309a);
    private static final Lazy K = LazyKt.lazy(q.f10311a);
    private static final Lazy L = LazyKt.lazy(C6120b.f10296a);
    private static final Lazy M = LazyKt.lazy(C6124f.f10300a);
    private static final Lazy N = LazyKt.lazy(C6123e.f10299a);
    private static final Lazy O = LazyKt.lazy(C6121c.f10297a);
    private static final Lazy P = LazyKt.lazy(C6122d.f10298a);
    private static final Lazy Q = LazyKt.lazy(C6126h.f10302a);
    private static final Lazy R = LazyKt.lazy(C6127i.f10303a);
    private static final Lazy S = LazyKt.lazy(C6128j.f10304a);
    private static final Lazy T = LazyKt.lazy(C6125g.f10301a);
    private static final Lazy U = LazyKt.lazy(H.f10277a);
    private static final Lazy V = LazyKt.lazy(G.f10276a);
    private static final Lazy W = LazyKt.lazy(F.f10275a);
    private static final Lazy X = LazyKt.lazy(I.f10278a);
    private static final Lazy Y = LazyKt.lazy(J.f10279a);

    static final class A extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final A f10270a = new A();

        A() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("cmVnaXN0ZXJSZWNlaXZlcg==");
        }
    }

    static final class B extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final B f10271a = new B();

        B() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("c3Vic2NyaWJl");
        }
    }

    static final class C extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C f10272a = new C();

        C() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("dG9TdHJpbmc=");
        }
    }

    static final class D extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final D f10273a = new D();

        D() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("dW5yZWdpc3RlclJlY2VpdmVy");
        }
    }

    static final class E extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final E f10274a = new E();

        E() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("dW5zdWJzY3JpYmU=");
        }
    }

    static final class F extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final F f10275a = new F();

        F() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("RVNUSU1BVEVE");
        }
    }

    static final class G extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final G f10276a = new G();

        G() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("RVhBQ1Q=");
        }
    }

    static final class H extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final H f10277a = new H();

        H() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("UFVCTElTSEVSX0RFRklORUQ=");
        }
    }

    static final class I extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final I f10278a = new I();

        I() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("VU5ERUZJTkVE");
        }
    }

    static final class J extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final J f10279a = new J();

        J() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("bWF4X3JldmVudWVfZXZlbnRz");
        }
    }

    public static final class K {
        public /* synthetic */ K(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String A() {
            return (String) a.F.getValue();
        }

        public final String B() {
            return (String) a.t.getValue();
        }

        public final String C() {
            return (String) a.D.getValue();
        }

        public final String D() {
            return (String) a.G.getValue();
        }

        public final String E() {
            return (String) a.W.getValue();
        }

        public final String F() {
            return (String) a.V.getValue();
        }

        public final String G() {
            return (String) a.U.getValue();
        }

        public final String H() {
            return (String) a.X.getValue();
        }

        public final String I() {
            return (String) a.Y.getValue();
        }

        public final String a() {
            return (String) a.L.getValue();
        }

        public final String b() {
            return (String) a.O.getValue();
        }

        public final String c() {
            return (String) a.P.getValue();
        }

        public final String d() {
            return (String) a.N.getValue();
        }

        public final String e() {
            return (String) a.M.getValue();
        }

        public final String f() {
            return (String) a.T.getValue();
        }

        public final String g() {
            return (String) a.Q.getValue();
        }

        public final String h() {
            return (String) a.R.getValue();
        }

        public final String i() {
            return (String) a.S.getValue();
        }

        public final String j() {
            return (String) a.y.getValue();
        }

        public final String k() {
            return (String) a.z.getValue();
        }

        public final String l() {
            return (String) a.A.getValue();
        }

        public final String m() {
            return (String) a.B.getValue();
        }

        public final String n() {
            return (String) a.J.getValue();
        }

        public final String o() {
            return (String) a.I.getValue();
        }

        public final String p() {
            return (String) a.K.getValue();
        }

        public final String q() {
            return (String) a.H.getValue();
        }

        public final String r() {
            return (String) a.r.getValue();
        }

        public final String s() {
            return (String) a.w.getValue();
        }

        public final String t() {
            return (String) a.E.getValue();
        }

        public final String u() {
            return (String) a.v.getValue();
        }

        public final String v() {
            return (String) a.u.getValue();
        }

        public final String w() {
            return (String) a.s.getValue();
        }

        public final String x() {
            return (String) a.x.getValue();
        }

        public final String y() {
            return (String) a.q.getValue();
        }

        public final String z() {
            return (String) a.C.getValue();
        }

        private K() {
        }
    }

    public static final class L implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lazy f10280a = LazyKt.lazy(new C1774a());

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$L$a, reason: collision with other inner class name */
        static final class C1774a extends Lambda implements Function0 {
            C1774a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C1776a c1776a = C1776a.f10285a;
                return Proxy.newProxyInstance(c1776a.k().getClassLoader(), new Class[]{c1776a.k()}, L.this);
            }
        }

        private final Object a() {
            return this.f10280a.getValue();
        }

        public final Object b() {
            return a();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            System.nanoTime();
            String name = method.getName();
            K k = a.p;
            if (Intrinsics.areEqual(name, k.s())) {
                return "";
            }
            if (!Intrinsics.areEqual(name, k.x())) {
                if (Intrinsics.areEqual(name, k.r())) {
                    return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
                }
                if (Intrinsics.areEqual(name, k.w())) {
                    return Integer.valueOf(System.identityHashCode(obj));
                }
                if (Intrinsics.areEqual(name, k.B())) {
                    return String.valueOf(System.identityHashCode(obj));
                }
            }
            return null;
        }
    }

    public static final class M implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10282a;
        private volatile boolean c;
        private volatile InterfaceC6107b d;
        private final Lazy b = LazyKt.lazy(new C1775a());
        private final Map e = new LinkedHashMap();

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$M$a, reason: collision with other inner class name */
        static final class C1775a extends Lambda implements Function0 {
            C1775a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C1776a c1776a = C1776a.f10285a;
                return Proxy.newProxyInstance(c1776a.j().getClassLoader(), new Class[]{c1776a.j()}, M.this);
            }
        }

        public M(String str) {
            this.f10282a = str;
        }

        private final Object a() {
            return this.b.getValue();
        }

        public final Object b() {
            return a();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            K k = a.p;
            if (Intrinsics.areEqual(name, k.y())) {
                Object obj2 = objArr != null ? objArr[0] : null;
                if (this.c && obj2 != null) {
                    a(obj2);
                }
            } else {
                if (Intrinsics.areEqual(name, k.r())) {
                    return Boolean.valueOf(obj == (objArr != null ? ArraysKt.getOrNull(objArr, 0) : null));
                }
                if (Intrinsics.areEqual(name, k.w())) {
                    return Integer.valueOf(System.identityHashCode(obj));
                }
                if (Intrinsics.areEqual(name, k.B())) {
                    return String.valueOf(System.identityHashCode(obj));
                }
            }
            return null;
        }

        public final void a(boolean z) {
            this.c = z;
        }

        public final void a(InterfaceC6107b interfaceC6107b) {
            this.d = interfaceC6107b;
        }

        private final void a(Object obj) {
            InterfaceC6107b interfaceC6107b = this.d;
            if (interfaceC6107b == null) {
                return;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Class<?> cls = obj.getClass();
                Map map = this.e;
                K k = a.p;
                String strV = k.v();
                Object method = map.get(strV);
                if (method == null) {
                    method = cls.getMethod(k.v(), null);
                    map.put(strV, method);
                }
                Method method2 = (Method) method;
                Map map2 = this.e;
                String strU = k.u();
                Object method3 = map2.get(strU);
                if (method3 == null) {
                    method3 = cls.getMethod(k.u(), null);
                    map2.put(strU, method3);
                }
                Method method4 = (Method) method3;
                Object objInvoke = method2.invoke(obj, null);
                if (Intrinsics.areEqual(objInvoke instanceof String ? (String) objInvoke : null, this.f10282a)) {
                    Object objInvoke2 = method4.invoke(obj, null);
                    Bundle bundle = objInvoke2 instanceof Bundle ? (Bundle) objInvoke2 : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        try {
                            interfaceC6107b.a(g.a(bundle));
                        } catch (Throwable th) {
                            interfaceC6107b.a(new h("mimp", h.a.MONITOR_BAD_CONTENT, g.a(th)));
                        }
                    } else {
                        interfaceC6107b.a(new h("mimp", h.a.MONITOR_NO_CONTENT, null, 4, null));
                    }
                }
                Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m15024constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    static final class N extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final N f10284a = new N();

        N() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final L invoke() {
            return new L();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a, reason: collision with other inner class name */
    public static final class C1776a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1776a f10285a = new C1776a();
        private static final Lazy b = LazyKt.lazy(c.f10288a);
        private static final Lazy c = LazyKt.lazy(d.f10289a);
        private static final Lazy d = LazyKt.lazy(f.f10291a);
        private static final Lazy e = LazyKt.lazy(i.f10294a);
        private static final Lazy f = LazyKt.lazy(C1777a.f10286a);
        private static final Lazy g = LazyKt.lazy(h.f10293a);
        private static final Lazy h = LazyKt.lazy(b.f10287a);
        private static final Lazy i = LazyKt.lazy(g.f10292a);
        private static final Lazy j = LazyKt.lazy(j.f10295a);
        private static final Lazy k = LazyKt.lazy(e.f10290a);

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$a, reason: collision with other inner class name */
        static final class C1777a extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C1777a f10286a = new C1777a();

            C1777a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Class invoke() {
                return Class.forName(a.p.l());
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$b */
        static final class b extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f10287a = new b();

            b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Method invoke() {
                return C1776a.f10285a.a().getDeclaredMethod(a.p.t(), Context.class);
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$c */
        static final class c extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f10288a = new c();

            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Class invoke() {
                return Class.forName(a.p.j());
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$d */
        static final class d extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f10289a = new d();

            d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Class invoke() {
                return Class.forName(a.p.k());
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$e */
        static final class e extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f10290a = new e();

            e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Field invoke() throws IllegalAccessException {
                Field field;
                Field[] declaredFields = C1776a.f10285a.c().getDeclaredFields();
                int length = declaredFields.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        field = null;
                        break;
                    }
                    field = declaredFields[i];
                    if (Modifier.isStatic(field.getModifiers()) && Map.class.isAssignableFrom(field.getType())) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        Map map = obj instanceof Map ? (Map) obj : null;
                        if (map != null && map.containsKey(a.p.I())) {
                            break;
                        }
                    }
                    i++;
                }
                if (field == null) {
                    return null;
                }
                field.setAccessible(true);
                return field;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$f */
        static final class f extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final f f10291a = new f();

            f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Method invoke() {
                C1776a c1776a = C1776a.f10285a;
                return c1776a.c().getDeclaredMethod(a.p.z(), c1776a.d(), IntentFilter.class);
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$g */
        static final class g extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final g f10292a = new g();

            g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Method invoke() {
                C1776a c1776a = C1776a.f10285a;
                return c1776a.a().getDeclaredMethod(a.p.A(), c1776a.h(), String.class);
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$h */
        static final class h extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final h f10293a = new h();

            h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Class invoke() {
                return Class.forName(a.p.m());
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$i */
        static final class i extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final i f10294a = new i();

            i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Method invoke() {
                C1776a c1776a = C1776a.f10285a;
                return c1776a.c().getDeclaredMethod(a.p.C(), c1776a.d());
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$a$j */
        static final class j extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final j f10295a = new j();

            j() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Method invoke() {
                C1776a c1776a = C1776a.f10285a;
                return c1776a.a().getDeclaredMethod(a.p.D(), c1776a.h(), String.class);
            }
        }

        private C1776a() {
        }

        private final Field e() {
            return (Field) k.getValue();
        }

        private final Method f() {
            return (Method) d.getValue();
        }

        private final Method g() {
            return (Method) i.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class h() {
            return (Class) g.getValue();
        }

        private final Method i() {
            return (Method) j.getValue();
        }

        public final Class j() {
            return d();
        }

        public final Class k() {
            return h();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class a() {
            return (Class) f.getValue();
        }

        private final Method b() {
            return (Method) h.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class c() {
            return (Class) b.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class d() {
            return (Class) c.getValue();
        }

        public final void a(Context context, Object obj, String str) throws IllegalAccessException, InvocationTargetException {
            g().invoke(b().invoke(null, context), obj, str);
        }

        public final void b(Object obj, String str) throws IllegalAccessException, InvocationTargetException {
            f().invoke(null, obj, new IntentFilter(str));
        }

        public final void b(Context context, Object obj, String str) throws IllegalAccessException, InvocationTargetException {
            i().invoke(b().invoke(null, context), obj, str);
        }

        public final Object a(Object obj, String str) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Field fieldE = e();
                Object obj2 = fieldE != null ? fieldE.get(null) : null;
                Map map = obj2 instanceof Map ? (Map) obj2 : null;
                Object obj3 = map != null ? map.get(str) : null;
                List list = TypeIntrinsics.isMutableList(obj3) ? (List) obj3 : null;
                if (list != null) {
                    Iterator it = list.iterator();
                    int i2 = 0;
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            i2 = -1;
                            break;
                        }
                        Object next = it.next();
                        if (next == obj) {
                            break;
                        }
                        for (Field field : next.getClass().getDeclaredFields()) {
                            field.setAccessible(true);
                            if (field.get(next) == obj) {
                                break loop0;
                            }
                        }
                        i2++;
                    }
                    if (i2 > 0) {
                        list.add(0, list.remove(i2));
                    }
                }
                return Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$b, reason: case insensitive filesystem */
    static final class C6120b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6120b f10296a = new C6120b();

        C6120b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("QkFOTkVS");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$c, reason: case insensitive filesystem */
    static final class C6121c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6121c f10297a = new C6121c();

        C6121c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("SU5URVI=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$d, reason: case insensitive filesystem */
    static final class C6122d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6122d f10298a = new C6122d();

        C6122d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("SU5URVJTVElUSUFM");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$e, reason: case insensitive filesystem */
    static final class C6123e extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6123e f10299a = new C6123e();

        C6123e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("TEVBREVS");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$f, reason: case insensitive filesystem */
    static final class C6124f extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6124f f10300a = new C6124f();

        C6124f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("TVJFQw==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$g, reason: case insensitive filesystem */
    static final class C6125g extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6125g f10301a = new C6125g();

        C6125g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("TkFUSVZF");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$h, reason: case insensitive filesystem */
    static final class C6126h extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6126h f10302a = new C6126h();

        C6126h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("UkVXQVJE");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$i, reason: case insensitive filesystem */
    static final class C6127i extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6127i f10303a = new C6127i();

        C6127i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("UkVXQVJERUQ=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$j, reason: case insensitive filesystem */
    static final class C6128j extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6128j f10304a = new C6128j();

        C6128j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("UkVXQVJERURfSU5URVJTVElUSUFM");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$k, reason: case insensitive filesystem */
    static final class C6129k extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6129k f10305a = new C6129k();

        C6129k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("Y29tLmFwcGxvdmluLmltcGwuc2RrLkFwcExvdmluQnJvYWRjYXN0TWFuYWdlcg==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$l, reason: case insensitive filesystem */
    static final class C6130l extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6130l f10306a = new C6130l();

        C6130l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("Y29tLmFwcGxvdmluLmltcGwuc2RrLkFwcExvdmluQnJvYWRjYXN0TWFuYWdlciRSZWNlaXZlcg==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$m, reason: case insensitive filesystem */
    static final class C6131m extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6131m f10307a = new C6131m();

        C6131m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("Y29tLmFwcGxvdmluLmNvbW11bmljYXRvci5BcHBMb3ZpbkNvbW11bmljYXRvcg==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.a$n, reason: case insensitive filesystem */
    static final class C6132n extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C6132n f10308a = new C6132n();

        C6132n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("Y29tLmFwcGxvdmluLmNvbW11bmljYXRvci5BcHBMb3ZpbkNvbW11bmljYXRvclN1YnNjcmliZXI=");
        }
    }

    static final class o extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f10309a = new o();

        o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("YWRfZm9ybWF0");
        }
    }

    static final class p extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f10310a = new p();

        p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("bmV0d29ya19uYW1l");
        }
    }

    static final class q extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f10311a = new q();

        q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("cHJlY2lzaW9u");
        }
    }

    static final class r extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f10312a = new r();

        r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("cmV2ZW51ZQ==");
        }
    }

    static final class s extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f10313a = new s();

        s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("ZXF1YWxz");
        }
    }

    static final class t extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final t f10314a = new t();

        t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("Z2V0Q29tbXVuaWNhdG9ySWQ=");
        }
    }

    static final class u extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f10315a = new u();

        u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("Z2V0SW5zdGFuY2U=");
        }
    }

    static final class v extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final v f10316a = new v();

        v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("Z2V0TWVzc2FnZURhdGE=");
        }
    }

    static final class w extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w f10317a = new w();

        w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("Z2V0VG9waWM=");
        }
    }

    static final class x extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final x f10318a = new x();

        x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("aGFzaENvZGU=");
        }
    }

    static final class y extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y f10319a = new y();

        y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("b25NZXNzYWdlUmVjZWl2ZWQ=");
        }
    }

    static final class z extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final z f10320a = new z();

        z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.a("b25SZWNlaXZl");
        }
    }

    public a(C6090a c6090a) {
        super(c6090a);
        this.k = c6090a;
        this.l = "mimp";
        this.m = new AtomicBoolean();
        this.o = LazyKt.lazy(N.f10284a);
    }

    private final void L() throws IllegalAccessException, InvocationTargetException {
        if (this.m.compareAndSet(false, true)) {
            K k = p;
            M m = new M(k.I());
            C1776a c1776a = C1776a.f10285a;
            c1776a.b(m.b(), k.I());
            c1776a.a(m.b(), k.I());
            this.f10269n = m;
        }
    }

    private final L M() {
        return (L) this.o.getValue();
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public String a() {
        return this.l;
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    /* JADX INFO: renamed from: a */
    public void b(AbstractC6112a.b bVar) throws IllegalAccessException, InvocationTargetException {
        super.b(bVar);
        L();
        M m = this.f10269n;
        if (m == null) {
            return;
        }
        m.a((InterfaceC6107b) this);
    }

    @Override // io.bidmachine.analytics.internal.m.a
    public a.b b(Map map) {
        Object obj;
        String string;
        K k = p;
        Float fA = b.a(map.get(k.q()));
        if (fA == null || (obj = map.get(k.o())) == null || (string = obj.toString()) == null) {
            return null;
        }
        return new a.b(null, this.k.e().currentTimeMillis(), 0, fA, d(map), string, null, false, 197, null);
    }

    @Override // io.bidmachine.analytics.internal.m.a
    public EnumC6099a c(Map map) {
        String string;
        String upperCase;
        K k = p;
        Object obj = map.get(k.n());
        if (obj != null && (string = obj.toString()) != null && (upperCase = string.toUpperCase(Locale.US)) != null) {
            if (Intrinsics.areEqual(upperCase, k.a()) ? true : Intrinsics.areEqual(upperCase, k.e()) ? true : Intrinsics.areEqual(upperCase, k.d())) {
                return EnumC6099a.BANNER;
            }
            if (Intrinsics.areEqual(upperCase, k.b()) ? true : Intrinsics.areEqual(upperCase, k.c())) {
                return EnumC6099a.INTERSTITIAL;
            }
            if (Intrinsics.areEqual(upperCase, k.g()) ? true : Intrinsics.areEqual(upperCase, k.h()) ? true : Intrinsics.areEqual(upperCase, k.i())) {
                return EnumC6099a.REWARDED;
            }
            if (Intrinsics.areEqual(upperCase, k.f())) {
                return EnumC6099a.NATIVE;
            }
        }
        return null;
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void e(Context context) throws IllegalAccessException, InvocationTargetException {
        M m = this.f10269n;
        if (m != null) {
            m.a(false);
        }
        C1776a.f10285a.b(context, M().b(), p.I());
    }

    @Override // io.bidmachine.analytics.internal.m.a, io.bidmachine.analytics.internal.h.AbstractC6109d
    public void f(Context context) throws IllegalAccessException, InvocationTargetException {
        super.f(context);
        M m = this.f10269n;
        if (m != null) {
            m.a(true);
        }
        C1776a.f10285a.a(context, M().b(), p.I());
    }

    private final EnumC6105g d(Map map) {
        String string;
        String upperCase;
        K k = p;
        Object obj = map.get(k.p());
        if (obj != null && (string = obj.toString()) != null && (upperCase = string.toUpperCase(Locale.US)) != null) {
            if (Intrinsics.areEqual(upperCase, k.G()) ? true : Intrinsics.areEqual(upperCase, k.F())) {
                return EnumC6105g.PRECISE;
            }
            return Intrinsics.areEqual(upperCase, k.E()) ? true : Intrinsics.areEqual(upperCase, k.H()) ? EnumC6105g.ESTIMATED : EnumC6105g.ESTIMATED;
        }
        return EnumC6105g.ESTIMATED;
    }
}
