package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4428e2 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4457f2 f6404a;

    public C4428e2(C4457f2 c4457f2) {
        this.f6404a = c4457f2;
    }

    public final Unit a(boolean z) {
        Y9 y9 = this.f6404a.e;
        if (y9 != null) {
            ((Z9) y9).a("WindowLifecycleHandler", "startObservingVisibility - Window visibility changed: " + z);
        }
        this.f6404a.c.setValue(Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return a(((Boolean) obj).booleanValue());
    }
}
