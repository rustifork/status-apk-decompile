package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
public final class Ap implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dp f5773a;

    public Ap(CoroutineScope coroutineScope, Dp dp) {
        this.f5773a = dp;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Z9 z9 = this.f5773a.c;
        if (z9 != null) {
            z9.a("VideoSurfaceViewabilityController", "Viewability " + zBooleanValue);
        }
        if (zBooleanValue) {
            InterfaceC4901ul interfaceC4901ul = this.f5773a.h;
            if (interfaceC4901ul != null) {
                interfaceC4901ul.a();
            }
        } else {
            InterfaceC4901ul interfaceC4901ul2 = this.f5773a.h;
            if (interfaceC4901ul2 != null) {
                interfaceC4901ul2.b();
            }
        }
        return Unit.INSTANCE;
    }
}
