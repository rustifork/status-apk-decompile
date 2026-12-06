package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
public final class J2 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P2 f5952a;

    public J2(CoroutineScope coroutineScope, P2 p2) {
        this.f5952a = p2;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f5952a.getClass();
        String str = "Window Lifecycle Observer Callback " + zBooleanValue;
        this.f5952a.e.set(zBooleanValue);
        P2 p2 = this.f5952a;
        if (p2.e.get()) {
            Oh oh = p2.c().f6103a;
            oh.f.set(false);
            oh.a();
        } else {
            Oh oh2 = p2.c().f6103a;
            oh2.b.setValue(EnumC4340aq.f6344a);
            oh2.f.set(true);
            AbstractC4547i7.a(oh2.e);
            oh2.e = null;
        }
        P2 p22 = this.f5952a;
        if (p22.e.get()) {
            p22.g.a();
        } else {
            p22.g.b();
        }
        return Unit.INSTANCE;
    }
}
