package com.composables.core;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.composables.core.ThumbVisibility;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ScrollArea.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.composables.core.ScrollAreaKt$Thumb$1$1", f = "ScrollArea.kt", i = {}, l = {432}, m = "invokeSuspend", n = {}, s = {})
final class ScrollAreaKt$Thumb$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $isDraggingList$delegate;
    final /* synthetic */ State<Boolean> $isHovered$delegate;
    final /* synthetic */ MutableState<Boolean> $show$delegate;
    final /* synthetic */ ThumbVisibility $thumbVisibility;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollAreaKt$Thumb$1$1(ThumbVisibility thumbVisibility, State<Boolean> state, State<Boolean> state2, MutableState<Boolean> mutableState, Continuation<? super ScrollAreaKt$Thumb$1$1> continuation) {
        super(2, continuation);
        this.$thumbVisibility = thumbVisibility;
        this.$isDraggingList$delegate = state;
        this.$isHovered$delegate = state2;
        this.$show$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScrollAreaKt$Thumb$1$1(this.$thumbVisibility, this.$isDraggingList$delegate, this.$isHovered$delegate, this.$show$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScrollAreaKt$Thumb$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (ScrollAreaKt.Thumb$lambda$33(this.$isDraggingList$delegate) || ScrollAreaKt.Thumb$lambda$32(this.$isHovered$delegate)) {
                ScrollAreaKt.Thumb$lambda$31(this.$show$delegate, true);
            }
            if (ScrollAreaKt.Thumb$lambda$30(this.$show$delegate) && !ScrollAreaKt.Thumb$lambda$32(this.$isHovered$delegate)) {
                this.label = 1;
                if (DelayKt.m16537delayVtjQ1oo(((ThumbVisibility.HideWhileIdle) this.$thumbVisibility).m9784getHideDelayUwyO8pc(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ScrollAreaKt.Thumb$lambda$31(this.$show$delegate, false);
        return Unit.INSTANCE;
    }
}
