package io.bidmachine.internal;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes4.dex */
public final class K extends Thread {
    public static final d i = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10770a;
    private final Function0 b;
    private final Function1 c;
    private final Function1 d;
    private volatile long e;
    private volatile int f;
    private volatile WeakReference g;
    private J h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10771a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10772a = new b();

        b() {
            super(1);
        }

        public final void a(long j) throws InterruptedException {
            Thread.sleep(j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InterruptedException {
            a(((Number) obj).longValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class c extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10773a = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final J invoke(Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new J(it);
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    public /* synthetic */ K(long j, Function0 function0, Function1 function1, Function1 function12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? a.f10771a : function0, (i2 & 4) != 0 ? b.f10772a : function1, (i2 & 8) != 0 ? c.f10773a : function12);
    }

    private final J b() {
        Context context;
        WeakReference weakReference = this.g;
        if (weakReference == null || (context = (Context) weakReference.get()) == null) {
            return null;
        }
        J j = this.h;
        if (j != null) {
            return j;
        }
        J j2 = (J) this.d.invoke(context);
        this.h = j2;
        return j2;
    }

    private final Object e() {
        try {
            Result.Companion companion = Result.INSTANCE;
            J jB = b();
            if (jB != null) {
                long jLongValue = this.e;
                if (jLongValue == 0) {
                    jLongValue = ((Number) this.b.invoke()).longValue();
                }
                long j = this.f10770a;
                jB.a(new I(j, jLongValue - j, jLongValue != 0));
            }
            return Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void f() {
        try {
            setName(a());
        } catch (Throwable unused) {
        }
        e();
    }

    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new WeakReference(context.getApplicationContext());
    }

    public final void c() {
        a(2);
    }

    public final void d() {
        a(1);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (this.f < 2) {
            f();
            try {
                this.c.invoke(200L);
            } catch (InterruptedException unused) {
                if (this.f == 2) {
                    f();
                    this.c.invoke(5000L);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        f();
        try {
            this.c.invoke(5000L);
            Unit unit2 = Unit.INSTANCE;
        } catch (Throwable unused2) {
        }
    }

    private final String a() {
        return "bm:s:" + this.f + AbstractJsonLexerKt.COLON + this.f10770a + AbstractJsonLexerKt.COLON + (this.e < this.f10770a ? "" : String.valueOf(this.e - this.f10770a)) + AbstractJsonLexerKt.COLON + (((Number) this.b.invoke()).longValue() - this.f10770a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(long j, Function0 currentTimeProvider, Function1 sleeper, Function1 storageFactory) {
        super("bm:s:0:" + j);
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        Intrinsics.checkNotNullParameter(sleeper, "sleeper");
        Intrinsics.checkNotNullParameter(storageFactory, "storageFactory");
        this.f10770a = j;
        this.b = currentTimeProvider;
        this.c = sleeper;
        this.d = storageFactory;
    }

    private final void a(int i2) {
        if (i2 < this.f) {
            return;
        }
        if (i2 == 2) {
            this.e = ((Number) this.b.invoke()).longValue();
            this.f = i2;
            try {
                interrupt();
                Unit unit = Unit.INSTANCE;
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        this.f = i2;
    }
}
