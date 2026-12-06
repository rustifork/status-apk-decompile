package io.bidmachine.analytics.internal.H;

import android.database.sqlite.SQLiteDatabase;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.g.C6101c;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements io.bidmachine.analytics.internal.H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f10107a;
    private final Lazy b = LazyKt.lazy(new a());

    static final class a extends Lambda implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.F.a invoke() {
            return new io.bidmachine.analytics.internal.F.a(b.this.f10107a);
        }
    }

    public b(SQLiteDatabase sQLiteDatabase) {
        this.f10107a = sQLiteDatabase;
    }

    private final io.bidmachine.analytics.internal.F.a a() {
        return (io.bidmachine.analytics.internal.F.a) this.b.getValue();
    }

    @Override // io.bidmachine.analytics.internal.H.a
    public Object a(C6101c c6101c) {
        return a().a(io.bidmachine.analytics.internal.G.b.b(c6101c));
    }

    @Override // io.bidmachine.analytics.internal.H.a
    public Object a(String str) {
        return a().b(str);
    }

    @Override // io.bidmachine.analytics.internal.H.a
    public Object a(long j) {
        return a().a(g.a(new Date(System.currentTimeMillis() - Duration.m16402getInWholeMillisecondsimpl(j))));
    }
}
