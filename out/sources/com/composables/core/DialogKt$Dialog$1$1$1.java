package com.composables.core;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Dialog.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class DialogKt$Dialog$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ State<Function0<Unit>> $currentDismiss$delegate;
    final /* synthetic */ DialogScope $scope;

    /* JADX WARN: Multi-variable type inference failed */
    DialogKt$Dialog$1$1$1(DialogScope dialogScope, State<? extends Function0<Unit>> state) {
        this.$scope = dialogScope;
        this.$currentDismiss$delegate = state;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final DialogScope dialogScope = this.$scope;
        final State<Function0<Unit>> state = this.$currentDismiss$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.composables.core.DialogKt$Dialog$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DialogKt$Dialog$1$1$1.invoke$lambda$0(dialogScope, state, (Offset) obj);
            }
        }, continuation, 7, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(DialogScope dialogScope, State state, Offset offset) {
        DialogKt.Dialog$lambda$6(state).invoke();
        dialogScope.getDialogState$core_release().setVisible(false);
        return Unit.INSTANCE;
    }
}
