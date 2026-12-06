package io.bidmachine.analytics.internal.a;

import android.content.Context;
import io.bidmachine.util.time.SystemTimeManagerInstance;
import io.bidmachine.util.time.TimeManagerInstance;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6090a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10139a;
    private final Lazy b = LazyKt.lazy(new b());
    private final Lazy c = LazyKt.lazy(new c());
    private final Lazy d = LazyKt.lazy(new C1756a());
    private final Lazy e = LazyKt.lazy(d.f10143a);

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.a$a, reason: collision with other inner class name */
    static final class C1756a extends Lambda implements Function0 {
        C1756a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C6091b invoke() {
            return new C6091b(C6090a.this.c().f());
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.a$b */
    static final class b extends Lambda implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C6092c invoke() {
            return new C6092c(C6090a.this.a());
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.a$c */
    static final class c extends Lambda implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.a.d invoke() {
            return new io.bidmachine.analytics.internal.a.d(C6090a.this.a());
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.a$d */
    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f10143a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SystemTimeManagerInstance invoke() {
            return new SystemTimeManagerInstance();
        }
    }

    public C6090a(Context context) {
        this.f10139a = context.getApplicationContext();
    }

    public final Context a() {
        return this.f10139a;
    }

    public final C6091b b() {
        return (C6091b) this.d.getValue();
    }

    public final C6092c c() {
        return (C6092c) this.b.getValue();
    }

    public final io.bidmachine.analytics.internal.a.d d() {
        return (io.bidmachine.analytics.internal.a.d) this.c.getValue();
    }

    public final TimeManagerInstance e() {
        return (TimeManagerInstance) this.e.getValue();
    }
}
