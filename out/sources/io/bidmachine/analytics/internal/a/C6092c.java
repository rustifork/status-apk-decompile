package io.bidmachine.analytics.internal.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6092c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10147a;
    private final Lazy b = LazyKt.lazy(new b());
    private final Lazy c = LazyKt.lazy(new a());
    private final Lazy d = LazyKt.lazy(new d());
    private final Lazy e = LazyKt.lazy(new f());
    private final Lazy f = LazyKt.lazy(new C1758c());
    private final Lazy g = LazyKt.lazy(new e());

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.c$a */
    static final class a extends Lambda implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SQLiteDatabase invoke() {
            return C6092c.this.c().getWritableDatabase();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.c$b */
    static final class b extends Lambda implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.E.a invoke() {
            return new io.bidmachine.analytics.internal.E.a(C6092c.this.a());
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.c$c, reason: collision with other inner class name */
    static final class C1758c extends Lambda implements Function0 {
        C1758c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.H.b invoke() {
            return new io.bidmachine.analytics.internal.H.b(C6092c.this.b());
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.c$d */
    static final class d extends Lambda implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.H.d invoke() {
            io.bidmachine.analytics.internal.H.d dVar = new io.bidmachine.analytics.internal.H.d(C6092c.this.b());
            dVar.b();
            return dVar;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.c$e */
    static final class e extends Lambda implements Function0 {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.J.a invoke() {
            return new io.bidmachine.analytics.internal.J.a(C6092c.this.a(), null, 0, 6, null);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.c$f */
    static final class f extends Lambda implements Function0 {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.H.f invoke() {
            io.bidmachine.analytics.internal.H.f fVar = new io.bidmachine.analytics.internal.H.f(C6092c.this.b());
            fVar.b();
            return fVar;
        }
    }

    public C6092c(Context context) {
        this.f10147a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.analytics.internal.E.a c() {
        return (io.bidmachine.analytics.internal.E.a) this.b.getValue();
    }

    public final io.bidmachine.analytics.internal.H.a d() {
        return (io.bidmachine.analytics.internal.H.a) this.f.getValue();
    }

    public final io.bidmachine.analytics.internal.H.c e() {
        return (io.bidmachine.analytics.internal.H.c) this.d.getValue();
    }

    public final io.bidmachine.analytics.internal.J.b f() {
        return (io.bidmachine.analytics.internal.J.b) this.g.getValue();
    }

    public final io.bidmachine.analytics.internal.H.e g() {
        return (io.bidmachine.analytics.internal.H.e) this.e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SQLiteDatabase b() {
        return (SQLiteDatabase) this.c.getValue();
    }

    public final Context a() {
        return this.f10147a;
    }
}
