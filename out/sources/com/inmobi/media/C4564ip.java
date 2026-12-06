package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.ip, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4564ip implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f6498a;

    public C4564ip(FlowCollector flowCollector) {
        this.f6498a = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        C4537hp c4537hp;
        if (continuation instanceof C4537hp) {
            c4537hp = (C4537hp) continuation;
            int i = c4537hp.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4537hp.b = i - Integer.MIN_VALUE;
            } else {
                c4537hp = new C4537hp(this, continuation);
            }
        }
        Object obj2 = c4537hp.f6480a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4537hp.b;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.f6498a;
            Boolean boolBoxBoolean = Boxing.boxBoolean(((EnumC4340aq) obj) == EnumC4340aq.b);
            c4537hp.b = 1;
            if (flowCollector.emit(boolBoxBoolean, c4537hp) == coroutine_suspended) {
                return coroutine_suspended;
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
