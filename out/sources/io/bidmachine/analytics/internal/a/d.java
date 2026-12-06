package io.bidmachine.analytics.internal.a;

import android.content.Context;
import io.bidmachine.analytics.internal.u.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10154a;
    private final Lazy b = LazyKt.lazy(b.f10156a);
    private final Lazy c = LazyKt.lazy(c.f10157a);
    private final Lazy d = LazyKt.lazy(a.f10155a);

    static final class a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10155a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.s.b invoke() {
            return new io.bidmachine.analytics.internal.s.b();
        }
    }

    static final class b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10156a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.t.e invoke() {
            return new io.bidmachine.analytics.internal.t.e(0, 1, null);
        }
    }

    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10157a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            return new g();
        }
    }

    public d(Context context) {
        this.f10154a = context.getApplicationContext();
    }

    public final io.bidmachine.analytics.internal.s.b a() {
        return (io.bidmachine.analytics.internal.s.b) this.d.getValue();
    }

    public final io.bidmachine.analytics.internal.t.e b() {
        return (io.bidmachine.analytics.internal.t.e) this.b.getValue();
    }

    public final g c() {
        return (g) this.c.getValue();
    }
}
