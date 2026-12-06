package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: com.inmobi.media.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4768q1 implements InterfaceC4380c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4796r1 f6648a;
    public final Context b;
    public final Z9 c;
    public final C4399d0 d;
    public final CoroutineScope e;
    public final C4682n0 f;

    public C4768q1(Context context, Gd gd, C4796r1 adManagerContext) {
        Intrinsics.checkNotNullParameter(adManagerContext, "adManagerContext");
        this.f6648a = adManagerContext;
        C4740p1 c4740p1 = new C4740p1(CoroutineExceptionHandler.INSTANCE, this);
        this.b = context;
        this.c = gd.f5894a;
        C4399d0 c4399d0 = new C4399d0();
        this.d = c4399d0;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(c4740p1));
        this.e = CoroutineScope;
        this.f = new C4682n0(CoroutineScope, adManagerContext, c4399d0);
    }

    @Override // com.inmobi.media.InterfaceC4380c9
    public final CoroutineScope a() {
        return this.e;
    }

    @Override // com.inmobi.media.InterfaceC4380c9
    public final C4682n0 b() {
        return this.f;
    }

    @Override // com.inmobi.media.InterfaceC4380c9
    public final Y9 c() {
        return this.c;
    }
}
