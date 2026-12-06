package io.bidmachine.analytics.internal.h;

import io.bidmachine.analytics.internal.a.C6090a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C6090a f10182a;
    final /* synthetic */ String b;
    final /* synthetic */ Throwable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(C6090a c6090a, String str, Throwable th) {
        super(0);
        this.f10182a = c6090a;
        this.b = str;
        this.c = th;
    }

    public final void a() {
        C6110e.f10176a.a(this.f10182a, this.b, this.c);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
