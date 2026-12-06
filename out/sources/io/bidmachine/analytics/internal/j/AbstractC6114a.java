package io.bidmachine.analytics.internal.j;

import android.content.Context;
import io.bidmachine.analytics.internal.a.C6090a;
import io.bidmachine.analytics.internal.g.h;
import io.bidmachine.analytics.internal.h.InterfaceC6107b;
import io.bidmachine.analytics.internal.i.AbstractC6112a;
import io.bidmachine.analytics.internal.i.C6113b;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6114a extends AbstractC6112a implements InterfaceC6107b {
    public static final e i = new e(null);
    private static final Lazy j = LazyKt.lazy(C1762a.f10185a);
    private static final Lazy k = LazyKt.lazy(b.f10186a);
    private static final Lazy l = LazyKt.lazy(d.f10188a);
    private static final Lazy m = LazyKt.lazy(c.f10187a);
    private final C6090a d;
    private C6113b e;
    private InterfaceC6107b f;
    private final Lazy g = LazyKt.lazy(new g());
    private final Lazy h = LazyKt.lazy(new f());

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$a, reason: collision with other inner class name */
    static final class C1762a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1762a f10185a = new C1762a();

        C1762a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("rR2c");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$b */
    static final class b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10186a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("gclZ3XrR2c==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$c */
    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10187a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("qRWY");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$d */
    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f10188a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("mNXY");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$e */
    public static final class e {
        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return (String) AbstractC6114a.j.getValue();
        }

        public final String b() {
            return (String) AbstractC6114a.k.getValue();
        }

        public final String c() {
            return (String) AbstractC6114a.m.getValue();
        }

        public final String d() {
            return (String) AbstractC6114a.l.getValue();
        }

        private e() {
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$f */
    static final class f extends Lambda implements Function0 {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.a invoke() {
            return AbstractC6114a.this.d.b().a();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$g */
    static final class g extends Lambda implements Function0 {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.b invoke() {
            return AbstractC6114a.this.d.b().b();
        }
    }

    public AbstractC6114a(C6090a c6090a) {
        this.d = c6090a;
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void d(Context context) {
    }

    public final String f() {
        String string;
        io.bidmachine.analytics.internal.a.f fVarR = h().R();
        return (fVarR == null || (string = fVarR.toString()) == null) ? h().Q() : string;
    }

    public final String g() {
        String string;
        io.bidmachine.analytics.internal.a.f fVarZ0 = i().z0();
        return (fVarZ0 == null || (string = fVarZ0.toString()) == null) ? i().y0() : string;
    }

    public final io.bidmachine.analytics.internal.q.a h() {
        return (io.bidmachine.analytics.internal.q.a) this.h.getValue();
    }

    public final io.bidmachine.analytics.internal.q.b i() {
        return (io.bidmachine.analytics.internal.q.b) this.g.getValue();
    }

    public final boolean j() {
        C6113b c6113b = this.e;
        if (h().U()) {
            return c6113b == null || c6113b.a(h().R());
        }
        return false;
    }

    public final boolean k() {
        C6113b c6113b = this.e;
        if (i().C0()) {
            return c6113b == null || c6113b.b(i().z0());
        }
        return false;
    }

    public abstract void l();

    public abstract void m();

    public abstract void n();

    public abstract void o();

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(AbstractC6112a.b bVar) {
        Map mapEmptyMap;
        AbstractC6112a.InterfaceC1761a interfaceC1761aB = bVar.b();
        this.e = interfaceC1761aB instanceof C6113b ? (C6113b) interfaceC1761aB : null;
        this.f = bVar.a();
        io.bidmachine.analytics.internal.q.b bVarI = i();
        C6113b c6113b = this.e;
        if (c6113b == null || (mapEmptyMap = c6113b.a()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        bVarI.b(mapEmptyMap);
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void e(Context context) {
        if (k()) {
            m();
        }
        if (j()) {
            l();
        }
    }

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void f(Context context) {
        System.nanoTime();
        if (k()) {
            o();
        }
        System.nanoTime();
        a();
        System.nanoTime();
        if (j()) {
            n();
        }
        System.nanoTime();
        a();
    }

    @Override // io.bidmachine.analytics.internal.h.InterfaceC6107b
    public void a(Map map) {
        a();
        InterfaceC6107b interfaceC6107b = this.f;
        if (interfaceC6107b != null) {
            interfaceC6107b.a(map);
        }
    }

    @Override // io.bidmachine.analytics.internal.h.InterfaceC6107b
    public void a(h hVar) {
        InterfaceC6107b interfaceC6107b = this.f;
        if (interfaceC6107b != null) {
            interfaceC6107b.a(hVar);
        }
    }

    public final Map a(String str, String str2) {
        e eVar = i;
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(eVar.a(), str));
        if (str2 != null) {
            mapMutableMapOf.put(eVar.b(), str2);
        }
        return mapMutableMapOf;
    }
}
