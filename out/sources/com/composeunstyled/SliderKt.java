package com.composeunstyled;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.profileinstaller.ProfileVerifier;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.moloco.sdk.BidRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a1\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001aY\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0010\u001a\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016\u001au\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u001f\u001a\u00020 2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\n0\"¢\u0006\u0002\b#2\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020\n0\"¢\u0006\u0002\b#H\u0007¢\u0006\u0002\u0010%\u001a$\u0010&\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u0003H\u0002\u001a\u001c\u0010(\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0001H\u0002\u001a \u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0002\u001a0\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0003H\u0002\u001a-\u00103\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u000207H\u0007¢\u0006\u0004\b8\u00109¨\u0006:²\u0006\n\u0010;\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010>\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"rememberSliderState", "Lcom/composeunstyled/SliderState;", "initialValue", "", "valueRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "steps", "", "(FLkotlin/ranges/ClosedFloatingPointRange;ILandroidx/compose/runtime/Composer;II)Lcom/composeunstyled/SliderState;", "CorrectValueSideEffect", "", "scaleToOffset", "Lkotlin/Function1;", "correctValue", "trackRange", "value", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;FLandroidx/compose/runtime/Composer;I)V", "waitRelease", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Slider", "state", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "track", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "thumb", "(Lcom/composeunstyled/SliderState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "sliderSemantics", "coerced", "sliderKeyboardInteractions", "calcFraction", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "pos", "scale", "a1", "b1", "x1", "a2", "b2", "Thumb", "shape", "Landroidx/compose/ui/graphics/Shape;", "color", "Landroidx/compose/ui/graphics/Color;", "Thumb-FNF3uiM", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JLandroidx/compose/runtime/Composer;II)V", "core_release", "thumbWidthPx", "rawOffset", "pressOffset", "sliderWidth"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SliderKt {

    /* JADX INFO: renamed from: com.composeunstyled.SliderKt$waitRelease$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.composeunstyled.SliderKt", f = "Slider.kt", i = {0, 0}, l = {BidRequest.SdkBidRequest.Imp.Native.NativeRequest.EventTrackers.EventType.CUSTOM_ACTION_15_VALUE}, m = "waitRelease", n = {"$this$waitRelease", "pass"}, s = {"L$0", "L$1"})
    static final class C24231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C24231(Continuation<? super C24231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SliderKt.waitRelease(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorrectValueSideEffect$lambda$3(Function1 function1, Function1 function12, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, float f, int i, Composer composer, int i2) {
        CorrectValueSideEffect(function1, function12, closedFloatingPointRange, closedFloatingPointRange2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Slider$lambda$34(SliderState sliderState, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ClosedFloatingPointRange closedFloatingPointRange, Orientation orientation, Function2 function2, Function2 function22, int i, int i2, Composer composer, int i3) {
        Slider(sliderState, modifier, z, mutableInteractionSource, closedFloatingPointRange, orientation, function2, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Thumb_FNF3uiM$lambda$37(Modifier modifier, Shape shape, long j, int i, int i2, Composer composer, int i3) {
        m9897ThumbFNF3uiM(modifier, shape, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final float calcFraction(float f, float f2, float f3) {
        float f4 = f2 - f;
        float f5 = f4 == 0.0f ? 0.0f : (f3 - f) / f4;
        float f6 = f5 >= 0.0f ? f5 : 0.0f;
        if (f6 > 1.0f) {
            return 1.0f;
        }
        return f6;
    }

    public static final SliderState rememberSliderState(float f, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i, Composer composer, int i2, int i3) {
        composer.startReplaceGroup(-939170361);
        if ((i3 & 1) != 0) {
            f = 0.0f;
        }
        if ((i3 & 2) != 0) {
            closedFloatingPointRange = RangesKt.rangeTo(0.0f, 1.0f);
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-939170361, i2, -1, "com.composeunstyled.rememberSliderState (Slider.kt:84)");
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new SliderState(f, closedFloatingPointRange, i);
            composer.updateRememberedValue(objRememberedValue);
        }
        SliderState sliderState = (SliderState) objRememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return sliderState;
    }

    private static final void CorrectValueSideEffect(final Function1<? super Float, Float> function1, final Function1<? super Float, Unit> function12, final ClosedFloatingPointRange<Float> closedFloatingPointRange, final ClosedFloatingPointRange<Float> closedFloatingPointRange2, final float f, Composer composer, final int i) {
        int i2;
        float f2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1623928529);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function12) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(closedFloatingPointRange) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(closedFloatingPointRange2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            f2 = f;
            i2 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
        } else {
            f2 = f;
        }
        if ((i2 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1623928529, i2, -1, "com.composeunstyled.CorrectValueSideEffect (Slider.kt:97)");
            }
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4) | ((57344 & i2) == 16384) | ((i2 & 7168) == 2048) | ((i2 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final float f3 = f2;
                Function0 function0 = new Function0() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SliderKt.CorrectValueSideEffect$lambda$2$lambda$1(closedFloatingPointRange, function1, f3, closedFloatingPointRange2, function12);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.SideEffect((Function0) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SliderKt.CorrectValueSideEffect$lambda$3(function1, function12, closedFloatingPointRange, closedFloatingPointRange2, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit CorrectValueSideEffect$lambda$2$lambda$1(ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, float f, ClosedFloatingPointRange closedFloatingPointRange2, Function1 function12) {
        float fFloatValue = (((Number) closedFloatingPointRange.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRange.getStart()).floatValue()) / 1000;
        float fFloatValue2 = ((Number) function1.invoke(Float.valueOf(f))).floatValue();
        if (Math.abs(fFloatValue2 - f) > fFloatValue && closedFloatingPointRange2.contains(Float.valueOf(f))) {
            function12.invoke(Float.valueOf(fFloatValue2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004a -> B:18:0x004d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object waitRelease(AwaitPointerEventScope awaitPointerEventScope, PointerEventPass pointerEventPass, Continuation<? super PointerInputChange> continuation) {
        C24231 c24231;
        int size;
        int i;
        if (continuation instanceof C24231) {
            c24231 = (C24231) continuation;
            if ((c24231.label & Integer.MIN_VALUE) != 0) {
                c24231.label -= Integer.MIN_VALUE;
            } else {
                c24231 = new C24231(continuation);
            }
        }
        Object objAwaitPointerEvent = c24231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c24231.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitPointerEvent);
            c24231.L$0 = awaitPointerEventScope;
            c24231.L$1 = pointerEventPass;
            c24231.label = 1;
            objAwaitPointerEvent = awaitPointerEventScope.awaitPointerEvent(pointerEventPass, c24231);
            if (objAwaitPointerEvent == coroutine_suspended) {
            }
            PointerEvent pointerEvent = (PointerEvent) objAwaitPointerEvent;
            List<PointerInputChange> changes = pointerEvent.getChanges();
            size = changes.size();
            i = 0;
            while (i < size) {
            }
            return pointerEvent.getChanges().get(0);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PointerEventPass pointerEventPass2 = (PointerEventPass) c24231.L$1;
        AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) c24231.L$0;
        ResultKt.throwOnFailure(objAwaitPointerEvent);
        pointerEventPass = pointerEventPass2;
        awaitPointerEventScope = awaitPointerEventScope2;
        PointerEvent pointerEvent2 = (PointerEvent) objAwaitPointerEvent;
        List<PointerInputChange> changes2 = pointerEvent2.getChanges();
        size = changes2.size();
        i = 0;
        while (i < size) {
            if (PointerEventKt.changedToUp(changes2.get(i))) {
                i++;
            } else {
                c24231.L$0 = awaitPointerEventScope;
                c24231.L$1 = pointerEventPass;
                c24231.label = 1;
                objAwaitPointerEvent = awaitPointerEventScope.awaitPointerEvent(pointerEventPass, c24231);
                if (objAwaitPointerEvent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                PointerEvent pointerEvent22 = (PointerEvent) objAwaitPointerEvent;
                List<PointerInputChange> changes22 = pointerEvent22.getChanges();
                size = changes22.size();
                i = 0;
                while (i < size) {
                }
            }
        }
        return pointerEvent22.getChanges().get(0);
    }

    public static /* synthetic */ Object waitRelease$default(AwaitPointerEventScope awaitPointerEventScope, PointerEventPass pointerEventPass, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            pointerEventPass = PointerEventPass.Main;
        }
        return waitRelease(awaitPointerEventScope, pointerEventPass, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Slider(final SliderState sliderState, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, ClosedFloatingPointRange<Float> closedFloatingPointRange, Orientation orientation, final Function2<? super Composer, ? super Integer, Unit> track, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        MutableInteractionSource mutableInteractionSource2;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo;
        int i6;
        Orientation orientation2;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange2;
        Modifier modifier3;
        Object objRememberedValue;
        MutableState mutableState;
        boolean z3;
        Object objRememberedValue2;
        final MutableState mutableState2;
        Object objRememberedValue3;
        final MutableFloatState mutableFloatState;
        Object objRememberedValue4;
        Object objRememberedValue5;
        MutableState mutableState3;
        Object objRememberedValue6;
        CoroutineScope coroutineScope;
        float fMax;
        final float fMin;
        float fSlider$lambda$16;
        int i7;
        boolean zChanged;
        Object objRememberedValue7;
        final MutableState mutableState4;
        float f;
        Modifier modifier4;
        MutableState mutableState5;
        boolean z4;
        final CoroutineScope coroutineScope2;
        int i8;
        int i9;
        final float f2;
        float f3;
        boolean zChanged2;
        SliderKt$Slider$1$1 sliderKt$Slider$1$1RememberedValue;
        boolean z5;
        Object objRememberedValue8;
        boolean zChanged3;
        float f4;
        ClosedFloatingPointRange<Float> closedFloatingPointRange3;
        final boolean z6;
        DraggableState draggableState;
        FocusRequester focusRequester;
        SliderKt$Slider$dragOnTap$1$1 sliderKt$Slider$dragOnTap$1$1;
        boolean zChangedInstance;
        PointerInputEventHandler pointerInputEventHandlerRememberedValue;
        SliderKt$Slider$3$1 sliderKt$Slider$3$1RememberedValue;
        Object objRememberedValue9;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Object objRememberedValue10;
        final float f5;
        boolean zChanged4;
        Object objRememberedValue11;
        int currentCompositeKeyHash2;
        Composer composerM4495constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        final Modifier modifier5;
        final boolean z7;
        final Orientation orientation3;
        final MutableInteractionSource mutableInteractionSource3;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i10;
        int i11;
        final SliderState state = sliderState;
        final Function2<? super Composer, ? super Integer, Unit> thumb = function2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(thumb, "thumb");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1049786808);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    z2 = z;
                    i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i3 |= composerStartRestartGroup.changed(mutableInteractionSource2) ? 2048 : 1024;
                    }
                    if ((i & 24576) != 0) {
                        if ((i2 & 16) == 0) {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                            int i13 = composerStartRestartGroup.changed(closedFloatingPointRangeRangeTo) ? 16384 : 8192;
                            i3 |= i13;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                        }
                        i3 |= i13;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange;
                    }
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i3 |= composerStartRestartGroup.changed(orientation == null ? -1 : orientation.ordinal()) ? 131072 : 65536;
                    }
                    if ((i2 & 64) != 0) {
                        i11 = (1572864 & i) == 0 ? composerStartRestartGroup.changedInstance(track) ? 1048576 : 524288 : 1572864;
                        if ((i2 & 128) == 0) {
                            i10 = (12582912 & i) == 0 ? composerStartRestartGroup.changedInstance(thumb) ? 8388608 : 4194304 : 12582912;
                            if ((4793491 & i3) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i12 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i4 != 0) {
                                        z2 = true;
                                    }
                                    if (i5 != 0) {
                                        mutableInteractionSource2 = null;
                                    }
                                    if ((i2 & 16) != 0) {
                                        i3 &= -57345;
                                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                    }
                                    if (i6 == 0) {
                                        orientation2 = Orientation.Horizontal;
                                    }
                                    final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                                    boolean z8 = z2;
                                    int i14 = i3;
                                    modifier3 = modifier2;
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1049786808, i14, -1, "com.composeunstyled.Slider (Slider.kt:172)");
                                    }
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableState = (MutableState) objRememberedValue;
                                    composerStartRestartGroup.endReplaceGroup();
                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = composerStartRestartGroup.consume(localLayoutDirection);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    z3 = objConsume == LayoutDirection.Rtl;
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    mutableState2 = (MutableState) objRememberedValue2;
                                    composerStartRestartGroup.endReplaceGroup();
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                    }
                                    mutableFloatState = (MutableFloatState) objRememberedValue3;
                                    composerStartRestartGroup.endReplaceGroup();
                                    float fCoerceIn = RangesKt.coerceIn(state.getValue(), closedFloatingPointRange2.getStart().floatValue(), closedFloatingPointRange2.getEndInclusive().floatValue());
                                    float fCalcFraction = calcFraction(closedFloatingPointRange2.getStart().floatValue(), closedFloatingPointRange2.getEndInclusive().floatValue(), fCoerceIn);
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue4 = new FocusRequester();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                    }
                                    FocusRequester focusRequester2 = (FocusRequester) objRememberedValue4;
                                    composerStartRestartGroup.endReplaceGroup();
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                    }
                                    mutableState3 = (MutableState) objRememberedValue5;
                                    composerStartRestartGroup.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue6 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                    }
                                    coroutineScope = (CoroutineScope) objRememberedValue6;
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    float fSlider$lambda$162 = Slider$lambda$16(mutableState3);
                                    float f6 = 2;
                                    fMax = Math.max(fSlider$lambda$162 - (Slider$lambda$6(mutableState) / f6), 0.0f);
                                    fMin = Math.min(Slider$lambda$6(mutableState) / f6, fMax);
                                    fSlider$lambda$16 = (Slider$lambda$16(mutableState3) - Slider$lambda$6(mutableState)) * fCalcFraction;
                                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                                    int i15 = i14 & 14;
                                    i7 = (57344 & i14) ^ 24576;
                                    zChanged = (i15 == 4) | composerStartRestartGroup.changed(fMin) | composerStartRestartGroup.changed(fMax) | ((i7 > 16384 && composerStartRestartGroup.changed(closedFloatingPointRange2)) || (i14 & 24576) == 16384);
                                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                    if (zChanged || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                        mutableState4 = mutableState3;
                                        f = fSlider$lambda$16;
                                        modifier4 = modifier3;
                                        mutableState5 = mutableState;
                                        z4 = z3;
                                        coroutineScope2 = coroutineScope;
                                        i8 = 16384;
                                        i9 = i7;
                                        f2 = fMax;
                                        objRememberedValue7 = new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return SliderKt.Slider$lambda$19$lambda$18(fMin, f2, sliderState, mutableState2, mutableFloatState, closedFloatingPointRange2, ((Float) obj).floatValue());
                                            }
                                        };
                                        f3 = fMin;
                                        state = sliderState;
                                        mutableState2 = mutableState2;
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                    } else {
                                        state = sliderState;
                                        mutableState4 = mutableState3;
                                        f = fSlider$lambda$16;
                                        modifier4 = modifier3;
                                        z4 = z3;
                                        coroutineScope2 = coroutineScope;
                                        i9 = i7;
                                        f2 = fMax;
                                        f3 = fMin;
                                        mutableState5 = mutableState;
                                        i8 = 16384;
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    DraggableState draggableStateRememberDraggableState = DraggableKt.rememberDraggableState((Function1) objRememberedValue7, composerStartRestartGroup, 0);
                                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                                    zChanged2 = ((i9 <= i8 && composerStartRestartGroup.changed(closedFloatingPointRange2)) || (i14 & 24576) == i8) | composerStartRestartGroup.changed(f3) | composerStartRestartGroup.changed(f2);
                                    sliderKt$Slider$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (zChanged2 || sliderKt$Slider$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        sliderKt$Slider$1$1RememberedValue = new SliderKt$Slider$1$1(closedFloatingPointRange2, f3, f2);
                                        composerStartRestartGroup.updateRememberedValue(sliderKt$Slider$1$1RememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    Function1 function1 = (Function1) ((KFunction) sliderKt$Slider$1$1RememberedValue);
                                    composerStartRestartGroup.startReplaceGroup(5004770);
                                    z5 = i15 != 4;
                                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                    if (!z5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue8 = new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return SliderKt.Slider$lambda$22$lambda$21(state, ((Float) obj).floatValue());
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    Modifier modifier6 = modifier4;
                                    CorrectValueSideEffect(function1, (Function1) objRememberedValue8, closedFloatingPointRange2, RangesKt.rangeTo(f3, f2), state.getValue(), composerStartRestartGroup, (i14 >> 6) & 896);
                                    composerStartRestartGroup = composerStartRestartGroup;
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    Object[] objArr = {draggableStateRememberDraggableState, mutableInteractionSource4, Float.valueOf(f2), Boolean.valueOf(z4)};
                                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                                    int i16 = i14 & 896;
                                    boolean z9 = z4;
                                    zChanged3 = (i16 != 256) | composerStartRestartGroup.changed(z9) | composerStartRestartGroup.changed(f2) | composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(draggableStateRememberDraggableState);
                                    Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                                    if (zChanged3) {
                                        f4 = f2;
                                        if (objRememberedValue12 != Composer.INSTANCE.getEmpty()) {
                                            closedFloatingPointRange3 = closedFloatingPointRange2;
                                            z6 = z8;
                                            draggableState = draggableStateRememberDraggableState;
                                            sliderKt$Slider$dragOnTap$1$1 = objRememberedValue12;
                                            focusRequester = focusRequester2;
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput((Modifier) companion, objArr, (PointerInputEventHandler) sliderKt$Slider$dragOnTap$1$1);
                                        Object[] objArr2 = {draggableState, mutableInteractionSource4, Boolean.valueOf(z6)};
                                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                                        DraggableState draggableState2 = draggableState;
                                        zChangedInstance = (i16 == 256) | ((i14 & 7168) == 2048) | composerStartRestartGroup.changedInstance(coroutineScope2);
                                        pointerInputEventHandlerRememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (zChangedInstance || pointerInputEventHandlerRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            pointerInputEventHandlerRememberedValue = new PointerInputEventHandler() { // from class: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1

                                                /* JADX INFO: renamed from: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1, reason: invalid class name */
                                                /* JADX INFO: compiled from: Slider.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                                @DebugMetadata(c = "com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1", f = "Slider.kt", i = {0, 1, 1}, l = {ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 257}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "press"}, s = {"L$0", "L$0", "L$1"})
                                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ CoroutineContext $currentContext;
                                                    final /* synthetic */ MutableInteractionSource $interactionSource;
                                                    final /* synthetic */ CoroutineScope $scope;
                                                    private /* synthetic */ Object L$0;
                                                    Object L$1;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(CoroutineContext coroutineContext, MutableInteractionSource mutableInteractionSource, CoroutineScope coroutineScope, Continuation<? super AnonymousClass1> continuation) {
                                                        super(2, continuation);
                                                        this.$currentContext = coroutineContext;
                                                        this.$interactionSource = mutableInteractionSource;
                                                        this.$scope = coroutineScope;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentContext, this.$interactionSource, this.$scope, continuation);
                                                        anonymousClass1.L$0 = obj;
                                                        return anonymousClass1;
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                                        return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
                                                    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
                                                    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
                                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007f -> B:24:0x0082). Please report as a decompilation issue!!! */
                                                    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                                                        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x0082
                                                        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
                                                        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                                                        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                                                        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                                                        */
                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                    */
                                                    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                                                        /*
                                                            r12 = this;
                                                            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                                            int r1 = r12.label
                                                            r2 = 2
                                                            r3 = 1
                                                            r4 = 0
                                                            if (r1 == 0) goto L2c
                                                            if (r1 == r3) goto L23
                                                            if (r1 != r2) goto L1b
                                                            java.lang.Object r1 = r12.L$1
                                                            androidx.compose.foundation.interaction.PressInteraction$Press r1 = (androidx.compose.foundation.interaction.PressInteraction.Press) r1
                                                            java.lang.Object r5 = r12.L$0
                                                            androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                                                            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L82
                                                            goto L82
                                                        L1b:
                                                            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                                                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                                            r13.<init>(r0)
                                                            throw r13
                                                        L23:
                                                            java.lang.Object r1 = r12.L$0
                                                            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                                                            kotlin.ResultKt.throwOnFailure(r13)
                                                            r5 = r1
                                                            goto L50
                                                        L2c:
                                                            kotlin.ResultKt.throwOnFailure(r13)
                                                            java.lang.Object r13 = r12.L$0
                                                            androidx.compose.ui.input.pointer.AwaitPointerEventScope r13 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r13
                                                            r5 = r13
                                                        L34:
                                                            kotlin.coroutines.CoroutineContext r13 = r12.$currentContext
                                                            boolean r13 = kotlinx.coroutines.JobKt.isActive(r13)
                                                            if (r13 == 0) goto L9a
                                                            r8 = r12
                                                            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                                                            r12.L$0 = r5
                                                            r12.L$1 = r4
                                                            r12.label = r3
                                                            r6 = 0
                                                            r7 = 0
                                                            r9 = 3
                                                            r10 = 0
                                                            java.lang.Object r13 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r5, r6, r7, r8, r9, r10)
                                                            if (r13 != r0) goto L50
                                                            goto L81
                                                        L50:
                                                            androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
                                                            androidx.compose.foundation.interaction.PressInteraction$Press r1 = new androidx.compose.foundation.interaction.PressInteraction$Press
                                                            long r6 = r13.getPosition()
                                                            r1.<init>(r6, r4)
                                                            androidx.compose.foundation.interaction.MutableInteractionSource r13 = r12.$interactionSource
                                                            if (r13 == 0) goto L72
                                                            kotlinx.coroutines.CoroutineScope r6 = r12.$scope
                                                            com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$1 r13 = new com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$1
                                                            androidx.compose.foundation.interaction.MutableInteractionSource r7 = r12.$interactionSource
                                                            r13.<init>(r7, r1, r4)
                                                            r9 = r13
                                                            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
                                                            r10 = 3
                                                            r11 = 0
                                                            r7 = 0
                                                            r8 = 0
                                                            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
                                                        L72:
                                                            r13 = r12
                                                            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13     // Catch: java.lang.Exception -> L82
                                                            r12.L$0 = r5     // Catch: java.lang.Exception -> L82
                                                            r12.L$1 = r1     // Catch: java.lang.Exception -> L82
                                                            r12.label = r2     // Catch: java.lang.Exception -> L82
                                                            java.lang.Object r13 = com.composeunstyled.SliderKt.waitRelease$default(r5, r4, r13, r3, r4)     // Catch: java.lang.Exception -> L82
                                                            if (r13 != r0) goto L82
                                                        L81:
                                                            return r0
                                                        L82:
                                                            androidx.compose.foundation.interaction.MutableInteractionSource r13 = r12.$interactionSource
                                                            if (r13 == 0) goto L34
                                                            kotlinx.coroutines.CoroutineScope r6 = r12.$scope
                                                            com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$3 r13 = new com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$3
                                                            androidx.compose.foundation.interaction.MutableInteractionSource r7 = r12.$interactionSource
                                                            r13.<init>(r7, r1, r4)
                                                            r9 = r13
                                                            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
                                                            r10 = 3
                                                            r11 = 0
                                                            r7 = 0
                                                            r8 = 0
                                                            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
                                                            goto L34
                                                        L9a:
                                                            kotlin.Unit r13 = kotlin.Unit.INSTANCE
                                                            return r13
                                                        */
                                                        throw new UnsupportedOperationException("Method not decompiled: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                                    }

                                                    /* JADX INFO: renamed from: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$1, reason: invalid class name and collision with other inner class name */
                                                    /* JADX INFO: compiled from: Slider.kt */
                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                                    @DebugMetadata(c = "com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$1", f = "Slider.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
                                                    static final class C03181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ MutableInteractionSource $interactionSource;
                                                        final /* synthetic */ PressInteraction.Press $press;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        C03181(MutableInteractionSource mutableInteractionSource, PressInteraction.Press press, Continuation<? super C03181> continuation) {
                                                            super(2, continuation);
                                                            this.$interactionSource = mutableInteractionSource;
                                                            this.$press = press;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                            return new C03181(this.$interactionSource, this.$press, continuation);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                            return ((C03181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                this.label = 1;
                                                                if (this.$interactionSource.emit(this.$press, this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }

                                                    /* JADX INFO: renamed from: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$3, reason: invalid class name */
                                                    /* JADX INFO: compiled from: Slider.kt */
                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                                    @DebugMetadata(c = "com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$3", f = "Slider.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
                                                    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ MutableInteractionSource $interactionSource;
                                                        final /* synthetic */ PressInteraction.Press $press;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        AnonymousClass3(MutableInteractionSource mutableInteractionSource, PressInteraction.Press press, Continuation<? super AnonymousClass3> continuation) {
                                                            super(2, continuation);
                                                            this.$interactionSource = mutableInteractionSource;
                                                            this.$press = press;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                            return new AnonymousClass3(this.$interactionSource, this.$press, continuation);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                this.label = 1;
                                                                if (this.$interactionSource.emit(new PressInteraction.Release(this.$press), this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                }

                                                @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                                                public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                                    CoroutineContext context = continuation.getContext();
                                                    if (z6) {
                                                        Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(context, mutableInteractionSource4, coroutineScope2, null), continuation);
                                                        return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(pointerInputEventHandlerRememberedValue);
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierSliderKeyboardInteractions = sliderKeyboardInteractions(FocusableKt.focusable(FocusRequesterModifierKt.focusRequester(SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, objArr2, (PointerInputEventHandler) pointerInputEventHandlerRememberedValue), focusRequester), z6, mutableInteractionSource4), z6, state);
                                        composerStartRestartGroup.startReplaceGroup(5004770);
                                        sliderKt$Slider$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (sliderKt$Slider$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                            sliderKt$Slider$3$1RememberedValue = new SliderKt$Slider$3$1(focusRequester, null);
                                            composerStartRestartGroup.updateRememberedValue(sliderKt$Slider$3$1RememberedValue);
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Orientation orientation4 = orientation2;
                                        Modifier modifierDraggable$default = DraggableKt.draggable$default(modifierSliderKeyboardInteractions, draggableState2, orientation4, false, mutableInteractionSource4, false, (Function3) sliderKt$Slider$3$1RememberedValue, null, false, LossReason.LOSS_REASON_CREATIVE_FILTERED_NOT_ALLOWED_IN_DEAL_VALUE, null);
                                        composerStartRestartGroup.startReplaceGroup(5004770);
                                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue9 = new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda6
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return SliderKt.Slider$lambda$27$lambda$26(mutableState4, (IntSize) obj);
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierThen = modifier6.then(sliderSemantics(OnRemeasuredModifierKt.onSizeChanged(modifierDraggable$default, (Function1) objRememberedValue9), z6, state, fCoerceIn));
                                        Alignment centerStart = Alignment.INSTANCE.getCenterStart();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(centerStart, false);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composerStartRestartGroup.startReusableNode();
                                        if (composerStartRestartGroup.getInserting()) {
                                            composerStartRestartGroup.useNode();
                                        } else {
                                            composerStartRestartGroup.createNode(constructor);
                                        }
                                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        track.invoke(composerStartRestartGroup, Integer.valueOf((i14 >> 18) & 14));
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        composerStartRestartGroup.startReplaceGroup(5004770);
                                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                            final MutableState mutableState6 = mutableState5;
                                            objRememberedValue10 = new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda7
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return SliderKt.Slider$lambda$33$lambda$29$lambda$28(mutableState6, (IntSize) obj);
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(companion2, (Function1) objRememberedValue10);
                                        composerStartRestartGroup.startReplaceGroup(5004770);
                                        f5 = f;
                                        zChanged4 = composerStartRestartGroup.changed(f5);
                                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                                        if (!zChanged4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue11 = new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda8
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return SliderKt.Slider$lambda$33$lambda$31$lambda$30(f5, (Density) obj);
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierOffset = OffsetKt.offset(modifierOnSizeChanged, (Function1) objRememberedValue11);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOffset);
                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composerStartRestartGroup.startReusableNode();
                                        if (composerStartRestartGroup.getInserting()) {
                                            composerStartRestartGroup.useNode();
                                        } else {
                                            composerStartRestartGroup.createNode(constructor2);
                                        }
                                        composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
                                        Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!composerM4495constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                            composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                            composerM4495constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                        }
                                        Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                        thumb = function2;
                                        thumb.invoke(composerStartRestartGroup, Integer.valueOf((i14 >> 21) & 14));
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        composerStartRestartGroup.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        composerStartRestartGroup.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        modifier5 = modifier6;
                                        z7 = z6;
                                        orientation3 = orientation4;
                                        mutableInteractionSource3 = mutableInteractionSource4;
                                        closedFloatingPointRange4 = closedFloatingPointRange3;
                                    } else {
                                        f4 = f2;
                                    }
                                    SliderKt$Slider$dragOnTap$1$1 sliderKt$Slider$dragOnTap$1$12 = new SliderKt$Slider$dragOnTap$1$1(z8, z9, f4, coroutineScope2, mutableState2, mutableFloatState, draggableStateRememberDraggableState, focusRequester2);
                                    closedFloatingPointRange3 = closedFloatingPointRange2;
                                    z6 = z8;
                                    draggableState = draggableStateRememberDraggableState;
                                    focusRequester = focusRequester2;
                                    sliderKt$Slider$dragOnTap$1$1 = sliderKt$Slider$dragOnTap$1$12;
                                    composerStartRestartGroup.updateRememberedValue(sliderKt$Slider$dragOnTap$1$1);
                                    composerStartRestartGroup.endReplaceGroup();
                                    Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput((Modifier) companion, objArr, (PointerInputEventHandler) sliderKt$Slider$dragOnTap$1$1);
                                    Object[] objArr22 = {draggableState, mutableInteractionSource4, Boolean.valueOf(z6)};
                                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                                    DraggableState draggableState22 = draggableState;
                                    zChangedInstance = (i16 == 256) | ((i14 & 7168) == 2048) | composerStartRestartGroup.changedInstance(coroutineScope2);
                                    pointerInputEventHandlerRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (zChangedInstance) {
                                        pointerInputEventHandlerRememberedValue = new PointerInputEventHandler() { // from class: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1

                                            /* JADX INFO: renamed from: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1, reason: invalid class name */
                                            /* JADX INFO: compiled from: Slider.kt */
                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                            @DebugMetadata(c = "com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1", f = "Slider.kt", i = {0, 1, 1}, l = {ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 257}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "press"}, s = {"L$0", "L$0", "L$1"})
                                            static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                                final /* synthetic */ CoroutineContext $currentContext;
                                                final /* synthetic */ MutableInteractionSource $interactionSource;
                                                final /* synthetic */ CoroutineScope $scope;
                                                private /* synthetic */ Object L$0;
                                                Object L$1;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(CoroutineContext coroutineContext, MutableInteractionSource mutableInteractionSource, CoroutineScope coroutineScope, Continuation<? super AnonymousClass1> continuation) {
                                                    super(2, continuation);
                                                    this.$currentContext = coroutineContext;
                                                    this.$interactionSource = mutableInteractionSource;
                                                    this.$scope = coroutineScope;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentContext, this.$interactionSource, this.$scope, continuation);
                                                    anonymousClass1.L$0 = obj;
                                                    return anonymousClass1;
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                                    return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                }

                                                /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                                                    jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x0082
                                                    	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
                                                    	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                                                    	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                                                    */
                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                                                    /*
                                                        r12 = this;
                                                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                                        int r1 = r12.label
                                                        r2 = 2
                                                        r3 = 1
                                                        r4 = 0
                                                        if (r1 == 0) goto L2c
                                                        if (r1 == r3) goto L23
                                                        if (r1 != r2) goto L1b
                                                        java.lang.Object r1 = r12.L$1
                                                        androidx.compose.foundation.interaction.PressInteraction$Press r1 = (androidx.compose.foundation.interaction.PressInteraction.Press) r1
                                                        java.lang.Object r5 = r12.L$0
                                                        androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                                                        kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L82
                                                        goto L82
                                                    L1b:
                                                        java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                                                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                                        r13.<init>(r0)
                                                        throw r13
                                                    L23:
                                                        java.lang.Object r1 = r12.L$0
                                                        androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                                                        kotlin.ResultKt.throwOnFailure(r13)
                                                        r5 = r1
                                                        goto L50
                                                    L2c:
                                                        kotlin.ResultKt.throwOnFailure(r13)
                                                        java.lang.Object r13 = r12.L$0
                                                        androidx.compose.ui.input.pointer.AwaitPointerEventScope r13 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r13
                                                        r5 = r13
                                                    L34:
                                                        kotlin.coroutines.CoroutineContext r13 = r12.$currentContext
                                                        boolean r13 = kotlinx.coroutines.JobKt.isActive(r13)
                                                        if (r13 == 0) goto L9a
                                                        r8 = r12
                                                        kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                                                        r12.L$0 = r5
                                                        r12.L$1 = r4
                                                        r12.label = r3
                                                        r6 = 0
                                                        r7 = 0
                                                        r9 = 3
                                                        r10 = 0
                                                        java.lang.Object r13 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r5, r6, r7, r8, r9, r10)
                                                        if (r13 != r0) goto L50
                                                        goto L81
                                                    L50:
                                                        androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
                                                        androidx.compose.foundation.interaction.PressInteraction$Press r1 = new androidx.compose.foundation.interaction.PressInteraction$Press
                                                        long r6 = r13.getPosition()
                                                        r1.<init>(r6, r4)
                                                        androidx.compose.foundation.interaction.MutableInteractionSource r13 = r12.$interactionSource
                                                        if (r13 == 0) goto L72
                                                        kotlinx.coroutines.CoroutineScope r6 = r12.$scope
                                                        com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$1 r13 = new com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$1
                                                        androidx.compose.foundation.interaction.MutableInteractionSource r7 = r12.$interactionSource
                                                        r13.<init>(r7, r1, r4)
                                                        r9 = r13
                                                        kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
                                                        r10 = 3
                                                        r11 = 0
                                                        r7 = 0
                                                        r8 = 0
                                                        kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
                                                    L72:
                                                        r13 = r12
                                                        kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13     // Catch: java.lang.Exception -> L82
                                                        r12.L$0 = r5     // Catch: java.lang.Exception -> L82
                                                        r12.L$1 = r1     // Catch: java.lang.Exception -> L82
                                                        r12.label = r2     // Catch: java.lang.Exception -> L82
                                                        java.lang.Object r13 = com.composeunstyled.SliderKt.waitRelease$default(r5, r4, r13, r3, r4)     // Catch: java.lang.Exception -> L82
                                                        if (r13 != r0) goto L82
                                                    L81:
                                                        return r0
                                                    L82:
                                                        androidx.compose.foundation.interaction.MutableInteractionSource r13 = r12.$interactionSource
                                                        if (r13 == 0) goto L34
                                                        kotlinx.coroutines.CoroutineScope r6 = r12.$scope
                                                        com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$3 r13 = new com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$3
                                                        androidx.compose.foundation.interaction.MutableInteractionSource r7 = r12.$interactionSource
                                                        r13.<init>(r7, r1, r4)
                                                        r9 = r13
                                                        kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
                                                        r10 = 3
                                                        r11 = 0
                                                        r7 = 0
                                                        r8 = 0
                                                        kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
                                                        goto L34
                                                    L9a:
                                                        kotlin.Unit r13 = kotlin.Unit.INSTANCE
                                                        return r13
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                                }

                                                /* JADX INFO: renamed from: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$1, reason: invalid class name and collision with other inner class name */
                                                /* JADX INFO: compiled from: Slider.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                                @DebugMetadata(c = "com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$1", f = "Slider.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
                                                static final class C03181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ MutableInteractionSource $interactionSource;
                                                    final /* synthetic */ PressInteraction.Press $press;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    C03181(MutableInteractionSource mutableInteractionSource, PressInteraction.Press press, Continuation<? super C03181> continuation) {
                                                        super(2, continuation);
                                                        this.$interactionSource = mutableInteractionSource;
                                                        this.$press = press;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        return new C03181(this.$interactionSource, this.$press, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                        return ((C03181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        int i = this.label;
                                                        if (i == 0) {
                                                            ResultKt.throwOnFailure(obj);
                                                            this.label = 1;
                                                            if (this.$interactionSource.emit(this.$press, this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            if (i != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.throwOnFailure(obj);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }

                                                /* JADX INFO: renamed from: com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$3, reason: invalid class name */
                                                /* JADX INFO: compiled from: Slider.kt */
                                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                                @DebugMetadata(c = "com.composeunstyled.SliderKt$Slider$dragOnTap$2$1$1$3", f = "Slider.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
                                                static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                    final /* synthetic */ MutableInteractionSource $interactionSource;
                                                    final /* synthetic */ PressInteraction.Press $press;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass3(MutableInteractionSource mutableInteractionSource, PressInteraction.Press press, Continuation<? super AnonymousClass3> continuation) {
                                                        super(2, continuation);
                                                        this.$interactionSource = mutableInteractionSource;
                                                        this.$press = press;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                        return new AnonymousClass3(this.$interactionSource, this.$press, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                        return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                        int i = this.label;
                                                        if (i == 0) {
                                                            ResultKt.throwOnFailure(obj);
                                                            this.label = 1;
                                                            if (this.$interactionSource.emit(new PressInteraction.Release(this.$press), this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                        } else {
                                                            if (i != 1) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            ResultKt.throwOnFailure(obj);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                            }

                                            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                                            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                                CoroutineContext context = continuation.getContext();
                                                if (z6) {
                                                    Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(context, mutableInteractionSource4, coroutineScope2, null), continuation);
                                                    return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(pointerInputEventHandlerRememberedValue);
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierSliderKeyboardInteractions2 = sliderKeyboardInteractions(FocusableKt.focusable(FocusRequesterModifierKt.focusRequester(SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput2, objArr22, (PointerInputEventHandler) pointerInputEventHandlerRememberedValue), focusRequester), z6, mutableInteractionSource4), z6, state);
                                        composerStartRestartGroup.startReplaceGroup(5004770);
                                        sliderKt$Slider$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (sliderKt$Slider$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Orientation orientation42 = orientation2;
                                        Modifier modifierDraggable$default2 = DraggableKt.draggable$default(modifierSliderKeyboardInteractions2, draggableState22, orientation42, false, mutableInteractionSource4, false, (Function3) sliderKt$Slider$3$1RememberedValue, null, false, LossReason.LOSS_REASON_CREATIVE_FILTERED_NOT_ALLOWED_IN_DEAL_VALUE, null);
                                        composerStartRestartGroup.startReplaceGroup(5004770);
                                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierThen2 = modifier6.then(sliderSemantics(OnRemeasuredModifierKt.onSizeChanged(modifierDraggable$default2, (Function1) objRememberedValue9), z6, state, fCoerceIn));
                                        Alignment centerStart2 = Alignment.INSTANCE.getCenterStart();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(centerStart2, false);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen2);
                                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                        }
                                        composerStartRestartGroup.startReusableNode();
                                        if (composerStartRestartGroup.getInserting()) {
                                        }
                                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!composerM4495constructorimpl.getInserting()) {
                                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                            track.invoke(composerStartRestartGroup, Integer.valueOf((i14 >> 18) & 14));
                                            Modifier.Companion companion22 = Modifier.INSTANCE;
                                            composerStartRestartGroup.startReplaceGroup(5004770);
                                            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                                            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                            }
                                            composerStartRestartGroup.endReplaceGroup();
                                            Modifier modifierOnSizeChanged2 = OnRemeasuredModifierKt.onSizeChanged(companion22, (Function1) objRememberedValue10);
                                            composerStartRestartGroup.startReplaceGroup(5004770);
                                            f5 = f;
                                            zChanged4 = composerStartRestartGroup.changed(f5);
                                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                                            if (!zChanged4) {
                                                objRememberedValue11 = new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda8
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return SliderKt.Slider$lambda$33$lambda$31$lambda$30(f5, (Density) obj);
                                                    }
                                                };
                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                                                composerStartRestartGroup.endReplaceGroup();
                                                Modifier modifierOffset2 = OffsetKt.offset(modifierOnSizeChanged2, (Function1) objRememberedValue11);
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier22 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOffset2);
                                                Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                                }
                                                composerStartRestartGroup.startReusableNode();
                                                if (composerStartRestartGroup.getInserting()) {
                                                }
                                                composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
                                                Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy22, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (!composerM4495constructorimpl2.getInserting()) {
                                                    composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                                    composerM4495constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                                    Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                                    BoxScopeInstance boxScopeInstance22 = BoxScopeInstance.INSTANCE;
                                                    thumb = function2;
                                                    thumb.invoke(composerStartRestartGroup, Integer.valueOf((i14 >> 21) & 14));
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    composerStartRestartGroup.endNode();
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    composerStartRestartGroup.endNode();
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                    }
                                                    modifier5 = modifier6;
                                                    z7 = z6;
                                                    orientation3 = orientation42;
                                                    mutableInteractionSource3 = mutableInteractionSource4;
                                                    closedFloatingPointRange4 = closedFloatingPointRange3;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i2 & 16) != 0) {
                                        i3 &= -57345;
                                    }
                                }
                                orientation2 = orientation;
                                final MutableInteractionSource mutableInteractionSource42 = mutableInteractionSource2;
                                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                                boolean z82 = z2;
                                int i142 = i3;
                                modifier3 = modifier2;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                }
                                mutableState = (MutableState) objRememberedValue;
                                composerStartRestartGroup.endReplaceGroup();
                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume2 = composerStartRestartGroup.consume(localLayoutDirection2);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                if (objConsume2 == LayoutDirection.Rtl) {
                                }
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                }
                                mutableState2 = (MutableState) objRememberedValue2;
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                }
                                mutableFloatState = (MutableFloatState) objRememberedValue3;
                                composerStartRestartGroup.endReplaceGroup();
                                float fCoerceIn2 = RangesKt.coerceIn(state.getValue(), closedFloatingPointRange2.getStart().floatValue(), closedFloatingPointRange2.getEndInclusive().floatValue());
                                float fCalcFraction2 = calcFraction(closedFloatingPointRange2.getStart().floatValue(), closedFloatingPointRange2.getEndInclusive().floatValue(), fCoerceIn2);
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                }
                                FocusRequester focusRequester22 = (FocusRequester) objRememberedValue4;
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                }
                                mutableState3 = (MutableState) objRememberedValue5;
                                composerStartRestartGroup.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                }
                                coroutineScope = (CoroutineScope) objRememberedValue6;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                float fSlider$lambda$1622 = Slider$lambda$16(mutableState3);
                                float f62 = 2;
                                fMax = Math.max(fSlider$lambda$1622 - (Slider$lambda$6(mutableState) / f62), 0.0f);
                                fMin = Math.min(Slider$lambda$6(mutableState) / f62, fMax);
                                fSlider$lambda$16 = (Slider$lambda$16(mutableState3) - Slider$lambda$6(mutableState)) * fCalcFraction2;
                                composerStartRestartGroup.startReplaceGroup(-1224400529);
                                int i152 = i142 & 14;
                                i7 = (57344 & i142) ^ 24576;
                                if (i7 > 16384) {
                                    zChanged = (i152 == 4) | composerStartRestartGroup.changed(fMin) | composerStartRestartGroup.changed(fMax) | ((i7 > 16384 && composerStartRestartGroup.changed(closedFloatingPointRange2)) || (i142 & 24576) == 16384);
                                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                    if (zChanged) {
                                        mutableState4 = mutableState3;
                                        f = fSlider$lambda$16;
                                        modifier4 = modifier3;
                                        mutableState5 = mutableState;
                                        z4 = z3;
                                        coroutineScope2 = coroutineScope;
                                        i8 = 16384;
                                        i9 = i7;
                                        f2 = fMax;
                                        objRememberedValue7 = new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return SliderKt.Slider$lambda$19$lambda$18(fMin, f2, sliderState, mutableState2, mutableFloatState, closedFloatingPointRange2, ((Float) obj).floatValue());
                                            }
                                        };
                                        f3 = fMin;
                                        state = sliderState;
                                        mutableState2 = mutableState2;
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                        composerStartRestartGroup.endReplaceGroup();
                                        DraggableState draggableStateRememberDraggableState2 = DraggableKt.rememberDraggableState((Function1) objRememberedValue7, composerStartRestartGroup, 0);
                                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                                        if (i9 <= i8) {
                                            zChanged2 = ((i9 <= i8 && composerStartRestartGroup.changed(closedFloatingPointRange2)) || (i142 & 24576) == i8) | composerStartRestartGroup.changed(f3) | composerStartRestartGroup.changed(f2);
                                            sliderKt$Slider$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                            if (zChanged2) {
                                                sliderKt$Slider$1$1RememberedValue = new SliderKt$Slider$1$1(closedFloatingPointRange2, f3, f2);
                                                composerStartRestartGroup.updateRememberedValue(sliderKt$Slider$1$1RememberedValue);
                                                composerStartRestartGroup.endReplaceGroup();
                                                Function1 function12 = (Function1) ((KFunction) sliderKt$Slider$1$1RememberedValue);
                                                composerStartRestartGroup.startReplaceGroup(5004770);
                                                if (i152 != 4) {
                                                }
                                                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                                if (!z5) {
                                                    objRememberedValue8 = new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda5
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return SliderKt.Slider$lambda$22$lambda$21(state, ((Float) obj).floatValue());
                                                        }
                                                    };
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                                                    composerStartRestartGroup.endReplaceGroup();
                                                    Modifier modifier62 = modifier4;
                                                    CorrectValueSideEffect(function12, (Function1) objRememberedValue8, closedFloatingPointRange2, RangesKt.rangeTo(f3, f2), state.getValue(), composerStartRestartGroup, (i142 >> 6) & 896);
                                                    composerStartRestartGroup = composerStartRestartGroup;
                                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                                    Object[] objArr3 = {draggableStateRememberDraggableState2, mutableInteractionSource42, Float.valueOf(f2), Boolean.valueOf(z4)};
                                                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                                                    int i162 = i142 & 896;
                                                    boolean z92 = z4;
                                                    zChanged3 = (i162 != 256) | composerStartRestartGroup.changed(z92) | composerStartRestartGroup.changed(f2) | composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(draggableStateRememberDraggableState2);
                                                    Object objRememberedValue122 = composerStartRestartGroup.rememberedValue();
                                                    if (zChanged3) {
                                                    }
                                                    SliderKt$Slider$dragOnTap$1$1 sliderKt$Slider$dragOnTap$1$122 = new SliderKt$Slider$dragOnTap$1$1(z82, z92, f4, coroutineScope2, mutableState2, mutableFloatState, draggableStateRememberDraggableState2, focusRequester22);
                                                    closedFloatingPointRange3 = closedFloatingPointRange2;
                                                    z6 = z82;
                                                    draggableState = draggableStateRememberDraggableState2;
                                                    focusRequester = focusRequester22;
                                                    sliderKt$Slider$dragOnTap$1$1 = sliderKt$Slider$dragOnTap$1$122;
                                                    composerStartRestartGroup.updateRememberedValue(sliderKt$Slider$dragOnTap$1$1);
                                                    composerStartRestartGroup.endReplaceGroup();
                                                    Modifier modifierPointerInput22 = SuspendingPointerInputFilterKt.pointerInput((Modifier) companion3, objArr3, (PointerInputEventHandler) sliderKt$Slider$dragOnTap$1$1);
                                                    Object[] objArr222 = {draggableState, mutableInteractionSource42, Boolean.valueOf(z6)};
                                                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                                                    DraggableState draggableState222 = draggableState;
                                                    zChangedInstance = (i162 == 256) | ((i142 & 7168) == 2048) | composerStartRestartGroup.changedInstance(coroutineScope2);
                                                    pointerInputEventHandlerRememberedValue = composerStartRestartGroup.rememberedValue();
                                                    if (zChangedInstance) {
                                                    }
                                                }
                                            }
                                        } else {
                                            zChanged2 = ((i9 <= i8 && composerStartRestartGroup.changed(closedFloatingPointRange2)) || (i142 & 24576) == i8) | composerStartRestartGroup.changed(f3) | composerStartRestartGroup.changed(f2);
                                            sliderKt$Slider$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                            if (zChanged2) {
                                            }
                                        }
                                    }
                                } else {
                                    zChanged = (i152 == 4) | composerStartRestartGroup.changed(fMin) | composerStartRestartGroup.changed(fMax) | ((i7 > 16384 && composerStartRestartGroup.changed(closedFloatingPointRange2)) || (i142 & 24576) == 16384);
                                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                    if (zChanged) {
                                    }
                                }
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                orientation3 = orientation;
                                modifier5 = modifier2;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                closedFloatingPointRange4 = closedFloatingPointRangeRangeTo;
                                z7 = z2;
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return SliderKt.Slider$lambda$34(state, modifier5, z7, mutableInteractionSource3, closedFloatingPointRange4, orientation3, track, thumb, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i3 |= i10;
                        if ((4793491 & i3) == 4793490) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i12 != 0) {
                                }
                                if (i4 != 0) {
                                }
                                if (i5 != 0) {
                                }
                                if ((i2 & 16) != 0) {
                                }
                                if (i6 == 0) {
                                    orientation2 = orientation;
                                }
                                final MutableInteractionSource mutableInteractionSource422 = mutableInteractionSource2;
                                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                                boolean z822 = z2;
                                int i1422 = i3;
                                modifier3 = modifier2;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                }
                                mutableState = (MutableState) objRememberedValue;
                                composerStartRestartGroup.endReplaceGroup();
                                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection22 = CompositionLocalsKt.getLocalLayoutDirection();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume22 = composerStartRestartGroup.consume(localLayoutDirection22);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                if (objConsume22 == LayoutDirection.Rtl) {
                                }
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                }
                                mutableState2 = (MutableState) objRememberedValue2;
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                }
                                mutableFloatState = (MutableFloatState) objRememberedValue3;
                                composerStartRestartGroup.endReplaceGroup();
                                float fCoerceIn22 = RangesKt.coerceIn(state.getValue(), closedFloatingPointRange2.getStart().floatValue(), closedFloatingPointRange2.getEndInclusive().floatValue());
                                float fCalcFraction22 = calcFraction(closedFloatingPointRange2.getStart().floatValue(), closedFloatingPointRange2.getEndInclusive().floatValue(), fCoerceIn22);
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                }
                                FocusRequester focusRequester222 = (FocusRequester) objRememberedValue4;
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                }
                                mutableState3 = (MutableState) objRememberedValue5;
                                composerStartRestartGroup.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                }
                                coroutineScope = (CoroutineScope) objRememberedValue6;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                float fSlider$lambda$16222 = Slider$lambda$16(mutableState3);
                                float f622 = 2;
                                fMax = Math.max(fSlider$lambda$16222 - (Slider$lambda$6(mutableState) / f622), 0.0f);
                                fMin = Math.min(Slider$lambda$6(mutableState) / f622, fMax);
                                fSlider$lambda$16 = (Slider$lambda$16(mutableState3) - Slider$lambda$6(mutableState)) * fCalcFraction22;
                                composerStartRestartGroup.startReplaceGroup(-1224400529);
                                int i1522 = i1422 & 14;
                                i7 = (57344 & i1422) ^ 24576;
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i3 |= i11;
                    if ((i2 & 128) == 0) {
                    }
                    i3 |= i10;
                    if ((4793491 & i3) == 4793490) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i & 24576) != 0) {
                }
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                if ((i2 & 64) != 0) {
                }
                i3 |= i11;
                if ((i2 & 128) == 0) {
                }
                i3 |= i10;
                if ((4793491 & i3) == 4793490) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            z2 = z;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i & 24576) != 0) {
            }
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            if ((i2 & 64) != 0) {
            }
            i3 |= i11;
            if ((i2 & 128) == 0) {
            }
            i3 |= i10;
            if ((4793491 & i3) == 4793490) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i & 24576) != 0) {
        }
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        if ((i2 & 64) != 0) {
        }
        i3 |= i11;
        if ((i2 & 128) == 0) {
        }
        i3 |= i10;
        if ((4793491 & i3) == 4793490) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    private static final float Slider$lambda$6(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    private static final void Slider$lambda$7(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    private static final void Slider$lambda$10(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Slider$lambda$9(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    private static final float Slider$lambda$12(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final float Slider$lambda$16(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    private static final void Slider$lambda$17(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    private static final float Slider$scaleToUserValue(float f, float f2, ClosedFloatingPointRange<Float> closedFloatingPointRange, float f3) {
        return scale(f, f2, f3, closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange.getEndInclusive().floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Slider$scaleToOffset(ClosedFloatingPointRange<Float> closedFloatingPointRange, float f, float f2, float f3) {
        return scale(closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange.getEndInclusive().floatValue(), f3, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Slider$lambda$19$lambda$18(float f, float f2, SliderState sliderState, MutableState mutableState, MutableFloatState mutableFloatState, ClosedFloatingPointRange closedFloatingPointRange, float f3) {
        Slider$lambda$10(mutableState, Slider$lambda$9(mutableState) + f3 + Slider$lambda$12(mutableFloatState));
        mutableFloatState.setFloatValue(0.0f);
        sliderState.setValue(Slider$scaleToUserValue(f, f2, closedFloatingPointRange, RangesKt.coerceIn(Slider$lambda$9(mutableState), f, f2)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Slider$lambda$22$lambda$21(SliderState sliderState, float f) {
        sliderState.setValue(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Slider$lambda$27$lambda$26(MutableState mutableState, IntSize intSize) {
        Slider$lambda$17(mutableState, (int) (intSize.m8100unboximpl() >> 32));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Slider$lambda$33$lambda$29$lambda$28(MutableState mutableState, IntSize intSize) {
        Slider$lambda$7(mutableState, (int) (intSize.m8100unboximpl() >> 32));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset Slider$lambda$33$lambda$31$lambda$30(float f, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m8044boximpl(IntOffset.m8047constructorimpl((((long) MathKt.roundToInt(f)) << 32) | (((long) 0) & BodyPartID.bodyIdMax)));
    }

    private static final Modifier sliderSemantics(Modifier modifier, final boolean z, final SliderState sliderState, final float f) {
        return ProgressSemanticsKt.progressSemantics(SemanticsModifierKt.semantics$default(modifier, false, new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SliderKt.sliderSemantics$lambda$36(z, sliderState, f, (SemanticsPropertyReceiver) obj);
            }
        }, 1, null), sliderState.getValue(), RangesKt.rangeTo(sliderState.getValueRange$core_release().getStart().floatValue(), sliderState.getValueRange$core_release().getEndInclusive().floatValue()), sliderState.getSteps());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sliderSemantics$lambda$36(boolean z, final SliderState sliderState, final float f, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (!z) {
            SemanticsPropertiesKt.disabled(semantics);
        }
        SemanticsPropertiesKt.setProgress$default(semantics, null, new Function1() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SliderKt.sliderSemantics$lambda$36$lambda$35(sliderState, f, ((Float) obj).floatValue()));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sliderSemantics$lambda$36$lambda$35(SliderState sliderState, float f, float f2) {
        int steps;
        float fCoerceIn = RangesKt.coerceIn(f2, sliderState.getValueRange$core_release().getStart().floatValue(), sliderState.getValueRange$core_release().getEndInclusive().floatValue());
        if (sliderState.getSteps() > 0 && (steps = sliderState.getSteps() + 1) >= 0) {
            float fAbs = fCoerceIn;
            float f3 = fAbs;
            int i = 0;
            while (true) {
                float fLerp = MathHelpersKt.lerp(sliderState.getValueRange$core_release().getStart().floatValue(), sliderState.getValueRange$core_release().getEndInclusive().floatValue(), i / (sliderState.getSteps() + 1));
                float f4 = fLerp - fCoerceIn;
                if (Math.abs(f4) <= fAbs) {
                    fAbs = Math.abs(f4);
                    f3 = fLerp;
                }
                if (i == steps) {
                    break;
                }
                i++;
            }
            fCoerceIn = f3;
        }
        if (fCoerceIn == f) {
            return false;
        }
        sliderState.setValue(fCoerceIn);
        return true;
    }

    private static final Modifier sliderKeyboardInteractions(Modifier modifier, boolean z, final SliderState sliderState) {
        return !z ? modifier : KeyInputModifierKt.onKeyEvent(modifier, new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.SliderKt.sliderKeyboardInteractions.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                return m9900invokeZmokQxo(keyEvent.m6310unboximpl());
            }

            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m9900invokeZmokQxo(android.view.KeyEvent event) {
                float fFloatValue;
                Intrinsics.checkNotNullParameter(event, "event");
                if (sliderState.getSteps() > 0) {
                    fFloatValue = (sliderState.getValueRange$core_release().getEndInclusive().floatValue() - sliderState.getValueRange$core_release().getStart().floatValue()) / sliderState.getSteps();
                } else {
                    fFloatValue = (sliderState.getValueRange$core_release().getEndInclusive().floatValue() - sliderState.getValueRange$core_release().getStart().floatValue()) * 0.01f;
                }
                float f = 2 * fFloatValue;
                long jM6321getKeyZmokQxo = KeyEvent_androidKt.m6321getKeyZmokQxo(event);
                boolean z2 = true;
                if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6090getDirectionRightEK5gGoQ()) || Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6091getDirectionUpEK5gGoQ())) {
                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                        SliderState sliderState2 = sliderState;
                        sliderState2.setValue(sliderState2.getValue() + fFloatValue);
                    }
                } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6089getDirectionLeftEK5gGoQ()) || Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6086getDirectionDownEK5gGoQ())) {
                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                        SliderState sliderState3 = sliderState;
                        sliderState3.setValue(sliderState3.getValue() - fFloatValue);
                    }
                } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6128getHomeEK5gGoQ())) {
                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                        SliderState sliderState4 = sliderState;
                        sliderState4.setValue(sliderState4.getValueRange$core_release().getStart().floatValue());
                    }
                } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6164getMoveEndEK5gGoQ())) {
                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                        SliderState sliderState5 = sliderState;
                        sliderState5.setValue(sliderState5.getValueRange$core_release().getEndInclusive().floatValue());
                    }
                } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6202getPageUpEK5gGoQ())) {
                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                        SliderState sliderState6 = sliderState;
                        sliderState6.setValue(sliderState6.getValue() + f);
                    }
                } else if (!Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6201getPageDownEK5gGoQ())) {
                    z2 = false;
                } else if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                    SliderState sliderState7 = sliderState;
                    sliderState7.setValue(sliderState7.getValue() - f);
                }
                return Boolean.valueOf(z2);
            }
        });
    }

    private static final float scale(float f, float f2, float f3, float f4, float f5) {
        return MathHelpersKt.lerp(f4, f5, calcFraction(f, f2, f3));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Thumb-FNF3uiM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9897ThumbFNF3uiM(Modifier modifier, Shape shape, long j, Composer composer, final int i, final int i2) {
        int i3;
        long j2;
        final long j3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-876257303);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(shape) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                j2 = j;
                i3 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if (i5 != 0) {
                    shape = RectangleShapeKt.getRectangleShape();
                }
                long jM5212getUnspecified0d7_KjU = i6 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-876257303, i3, -1, "com.composeunstyled.Thumb (Slider.kt:396)");
                }
                BoxKt.Box(SizeKt.m1220size3ABfNKs(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(modifier, shape), jM5212getUnspecified0d7_KjU, null, 2, null), Dp.m7925constructorimpl(24)), composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = jM5212getUnspecified0d7_KjU;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                j3 = j2;
            }
            final Shape shape2 = shape;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                final Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.SliderKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SliderKt.Thumb_FNF3uiM$lambda$37(modifier2, shape2, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 384;
        j2 = j;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            BoxKt.Box(SizeKt.m1220size3ABfNKs(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(modifier, shape), jM5212getUnspecified0d7_KjU, null, 2, null), Dp.m7925constructorimpl(24)), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
            j3 = jM5212getUnspecified0d7_KjU;
        }
        final Shape shape22 = shape;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
