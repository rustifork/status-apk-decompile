package com.composables.core;

import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScrollArea.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ScrollAreaKt$ScrollArea$2$1$1$onPostFling$2 extends FunctionReferenceImpl implements Function2<Velocity, Continuation<? super Velocity>, Object>, SuspendFunction {
    ScrollAreaKt$ScrollArea$2$1$1$onPostFling$2(Object obj) {
        super(2, obj, Intrinsics.Kotlin.class, "suspendConversion0", "onPostFling_RZ2iAVY$suspendConversion0$16(Lkotlin/jvm/functions/Function1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Velocity velocity, Continuation<? super Velocity> continuation) {
        return m9769invokeQWom1Mo(velocity.getPackedValue(), continuation);
    }

    /* JADX INFO: renamed from: invoke-QWom1Mo, reason: not valid java name */
    public final Object m9769invokeQWom1Mo(long j, Continuation<? super Velocity> continuation) {
        return ScrollAreaKt$ScrollArea$2$1$1.onPostFling_RZ2iAVY$suspendConversion0$16((Function1) this.receiver, j, continuation);
    }
}
