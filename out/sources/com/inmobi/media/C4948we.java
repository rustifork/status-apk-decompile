package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.we, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4948we implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f6796a;

    public C4948we(FlowCollector flowCollector) {
        this.f6796a = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        C4921ve c4921ve;
        if (continuation instanceof C4921ve) {
            c4921ve = (C4921ve) continuation;
            int i = c4921ve.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4921ve.b = i - Integer.MIN_VALUE;
            } else {
                c4921ve = new C4921ve(this, continuation);
            }
        }
        Object obj2 = c4921ve.f6773a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4921ve.b;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.f6796a;
            if (((AbstractC4355bd) obj) instanceof AbstractC4451eo) {
                c4921ve.b = 1;
                if (flowCollector.emit(obj, c4921ve) == coroutine_suspended) {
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
