package io.bidmachine.analytics.internal.a;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6091b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lazy f10144a;
    private final Lazy b = LazyKt.lazy(a.f10145a);

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.b$a */
    static final class a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10145a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.a invoke() {
            return new io.bidmachine.analytics.internal.q.a();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.b$b, reason: collision with other inner class name */
    static final class C1757b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.analytics.internal.J.b f10146a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1757b(io.bidmachine.analytics.internal.J.b bVar) {
            super(0);
            this.f10146a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.b invoke() {
            return new io.bidmachine.analytics.internal.q.b(this.f10146a);
        }
    }

    public C6091b(io.bidmachine.analytics.internal.J.b bVar) {
        this.f10144a = LazyKt.lazy(new C1757b(bVar));
    }

    public final io.bidmachine.analytics.internal.q.a a() {
        return (io.bidmachine.analytics.internal.q.a) this.b.getValue();
    }

    public final io.bidmachine.analytics.internal.q.b b() {
        return (io.bidmachine.analytics.internal.q.b) this.f10144a.getValue();
    }
}
