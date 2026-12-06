package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.uo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4904uo implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f6757a;

    public C4904uo(FlowCollector flowCollector) {
        this.f6757a = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        C4875to c4875to;
        if (continuation instanceof C4875to) {
            c4875to = (C4875to) continuation;
            int i = c4875to.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4875to.b = i - Integer.MIN_VALUE;
            } else {
                c4875to = new C4875to(this, continuation);
            }
        }
        Object obj2 = c4875to.f6737a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4875to.b;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.f6757a;
            AbstractC4451eo abstractC4451eo = (AbstractC4451eo) obj;
            if (Intrinsics.areEqual(abstractC4451eo, C4959wp.f6804a) || (abstractC4451eo instanceof C4367bo)) {
                c4875to.b = 1;
                if (flowCollector.emit(obj, c4875to) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
