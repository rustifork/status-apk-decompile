package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
public final class W7 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6243a;

    public W7(CoroutineScope coroutineScope, C4803r8 c4803r8) {
        this.f6243a = c4803r8;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        C4803r8 c4803r8 = this.f6243a;
        c4803r8.x.a();
        c4803r8.j.set(Kh.f);
        return Unit.INSTANCE;
    }
}
