package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes13.dex */
public final class Z7 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f6306a;

    public Z7(FlowCollector flowCollector) {
        this.f6306a = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        Y7 y7;
        if (continuation instanceof Y7) {
            y7 = (Y7) continuation;
            int i = y7.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                y7.b = i - Integer.MIN_VALUE;
            } else {
                y7 = new Y7(this, continuation);
            }
        }
        Object obj2 = y7.f6287a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = y7.b;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.f6306a;
            if (((AbstractC4451eo) obj) instanceof C4367bo) {
                y7.b = 1;
                if (flowCollector.emit(obj, y7) == coroutine_suspended) {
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
