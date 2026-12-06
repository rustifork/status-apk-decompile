package com.composables.core;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.DragInteractionKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.composables.core.ScrollAreaKt;
import com.composables.core.ThumbVisibility;
import io.bidmachine.protobuf.EventTypeExtended;
import io.ktor.http.ContentDisposition;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: ScrollArea.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\u001a=\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001aY\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010\u001b\u001aW\u0010\u001c\u001a\u00020\f*\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u001e2\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010$\u001aW\u0010%\u001a\u00020\f*\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010&\u001a\u00020\u001e2\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010$\u001a]\u0010'\u001a\u00020\f*\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u001e2\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0002\u0010*\u001a/\u0010+\u001a\u00020\f*\u00020#2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007¢\u0006\u0002\u0010.\u001a,\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002012\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010<\u001a\u000205H\u0002\u001a,\u0010=\u001a\u0002092\u0006\u0010:\u001a\u0002012\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010<\u001a\u000205H\u0002\u001a,\u0010>\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u000e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0@2\u0006\u0010:\u001a\u000201H\u0002\u001a$\u0010B\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010:\u001a\u000201H\u0002\u001a\"\u0010C\u001a\u00020\f*\u00020D2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010E\u001a\u00020FH\u0082@¢\u0006\u0002\u0010G\"\u0018\u0010/\u001a\u000200*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103\"\u0018\u00104\u001a\u000205*\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\"\u000e\u0010H\u001a\u00020IX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010J\u001a\u00020IX\u0080T¢\u0006\u0002\n\u0000\"\u0015\u0010K\u001a\u00020L*\u00020\u00018F¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006O²\u0006\n\u0010P\u001a\u000205X\u008a\u008e\u0002²\u0006\n\u0010Q\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010S\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010T\u001a\u00020 X\u008a\u0084\u0002²\u0006\u0012\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0@X\u008a\u0084\u0002²\u0006\n\u0010V\u001a\u000201X\u008a\u0084\u0002"}, d2 = {"rememberScrollAreaState", "Lcom/composables/core/ScrollAreaState;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "(Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;I)Lcom/composables/core/ScrollAreaState;", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/Composer;I)Lcom/composables/core/ScrollAreaState;", "lazyGridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/runtime/Composer;I)Lcom/composables/core/ScrollAreaState;", "ScrollArea", "", "state", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Lcom/composables/core/ScrollAreaScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/composables/core/ScrollAreaState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffectSides", "", "Lcom/composables/core/OverscrollSides;", "(Lcom/composables/core/ScrollAreaState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/OverscrollEffect;Ljava/util/List;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "VerticalScrollbar", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "reverseLayout", "thumb", "Lcom/composables/core/ScrollbarScope;", "(Lcom/composables/core/ScrollAreaScope;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "HorizontalScrollbar", "reverseLayout2", "ScrollBar", "reverse", "isVertical", "(Lcom/composables/core/ScrollAreaScope;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Thumb", "thumbVisibility", "Lcom/composables/core/ThumbVisibility;", "(Lcom/composables/core/ScrollbarScope;Landroidx/compose/ui/Modifier;Lcom/composables/core/ThumbVisibility;ZLandroidx/compose/runtime/Composer;II)V", "thumbPixelRange", "Lkotlin/ranges/IntRange;", "Lcom/composables/core/SliderAdapter;", "getThumbPixelRange", "(Lcom/composables/core/SliderAdapter;)Lkotlin/ranges/IntRange;", ContentDisposition.Parameters.Size, "", "getSize", "(Lkotlin/ranges/IntRange;)I", "verticalMeasurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "sliderAdapter", "setContainerSize", "scrollThickness", "horizontalMeasurePolicy", "scrollbarDrag", "draggedInteraction", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "scrollOnPressTrack", "detectScrollViaTrackGestures", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "scroller", "Lcom/composables/core/TrackPressScroller;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;ZLcom/composables/core/TrackPressScroller;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DelayBeforeSecondScrollOnTrackPress", "", "DelayBetweenScrollsOnTrackPress", "maxScrollOffset", "", "getMaxScrollOffset", "(Lcom/composables/core/ScrollAreaState;)D", "core_release", "containerSize", "show", "isHovered", "isDraggingList", "currentInteractionSource", "currentDraggedInteraction", "currentSliderAdapter"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScrollAreaKt {
    public static final long DelayBeforeSecondScrollOnTrackPress = 300;
    public static final long DelayBetweenScrollsOnTrackPress = 100;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalScrollbar$lambda$9(ScrollAreaScope scrollAreaScope, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, Function3 function3, int i, int i2, Composer composer, int i3) {
        HorizontalScrollbar(scrollAreaScope, modifier, z, mutableInteractionSource, z2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScrollArea$lambda$3(ScrollAreaState scrollAreaState, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        ScrollArea(scrollAreaState, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScrollArea$lambda$5(ScrollAreaState scrollAreaState, Modifier modifier, OverscrollEffect overscrollEffect, List list, Function3 function3, int i, int i2, Composer composer, int i3) {
        ScrollArea(scrollAreaState, modifier, overscrollEffect, list, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScrollBar$lambda$28(ScrollAreaScope scrollAreaScope, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, boolean z3, Function3 function3, int i, int i2, Composer composer, int i3) {
        ScrollBar(scrollAreaScope, modifier, z, mutableInteractionSource, z2, z3, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Thumb$lambda$36(ScrollbarScope scrollbarScope, Modifier modifier, ThumbVisibility thumbVisibility, boolean z, int i, int i2, Composer composer, int i3) {
        Thumb(scrollbarScope, modifier, thumbVisibility, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalScrollbar$lambda$7(ScrollAreaScope scrollAreaScope, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, Function3 function3, int i, int i2, Composer composer, int i3) {
        VerticalScrollbar(scrollAreaScope, modifier, z, mutableInteractionSource, z2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final ScrollAreaState rememberScrollAreaState(ScrollState scrollState, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        composer.startReplaceGroup(-566932451);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-566932451, i, -1, "com.composables.core.rememberScrollAreaState (ScrollArea.kt:68)");
        }
        composer.startReplaceGroup(5004770);
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(scrollState)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new ScrollStateScrollAreaState(scrollState);
            composer.updateRememberedValue(objRememberedValue);
        }
        ScrollStateScrollAreaState scrollStateScrollAreaState = (ScrollStateScrollAreaState) objRememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return scrollStateScrollAreaState;
    }

    public static final ScrollAreaState rememberScrollAreaState(LazyListState lazyListState, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        composer.startReplaceGroup(1772667992);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1772667992, i, -1, "com.composables.core.rememberScrollAreaState (ScrollArea.kt:78)");
        }
        composer.startReplaceGroup(5004770);
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(lazyListState)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new LazyListScrollAreaState(lazyListState);
            composer.updateRememberedValue(objRememberedValue);
        }
        LazyListScrollAreaState lazyListScrollAreaState = (LazyListScrollAreaState) objRememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return lazyListScrollAreaState;
    }

    public static final ScrollAreaState rememberScrollAreaState(LazyGridState lazyGridState, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyGridState, "lazyGridState");
        composer.startReplaceGroup(-93880656);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-93880656, i, -1, "com.composables.core.rememberScrollAreaState (ScrollArea.kt:88)");
        }
        composer.startReplaceGroup(5004770);
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(lazyGridState)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new LazyGridScrollAreaScrollAreaState(lazyGridState);
            composer.updateRememberedValue(objRememberedValue);
        }
        LazyGridScrollAreaScrollAreaState lazyGridScrollAreaScrollAreaState = (LazyGridScrollAreaScrollAreaState) objRememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return lazyGridScrollAreaScrollAreaState;
    }

    public static final void ScrollArea(ScrollAreaState state, Modifier modifier, Function3<? super ScrollAreaScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        final ScrollAreaState scrollAreaState;
        final Function3<? super ScrollAreaScope, ? super Composer, ? super Integer, Unit> function3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1014701288);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(state) : composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1014701288, i3, -1, "com.composables.core.ScrollArea (ScrollArea.kt:118)");
            }
            ScrollArea(state, modifier3, OverscrollKt.rememberOverscrollEffect(composerStartRestartGroup, 0), CollectionsKt.listOf((Object[]) new OverscrollSides[]{OverscrollSides.m9752boximpl(OverscrollSides.INSTANCE.m9764getVerticalFfLkZdc()), OverscrollSides.m9752boximpl(OverscrollSides.INSTANCE.m9760getHorizontalFfLkZdc())}), content, composerStartRestartGroup, (i3 & 14) | 3072 | (i3 & 112) | ((i3 << 6) & 57344), 0);
            scrollAreaState = state;
            function3 = content;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            function3 = content;
            modifier2 = modifier;
            scrollAreaState = state;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScrollAreaKt.ScrollArea$lambda$3(scrollAreaState, modifier2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ScrollArea(final ScrollAreaState state, Modifier modifier, OverscrollEffect overscrollEffect, List<OverscrollSides> list, final Function3<? super ScrollAreaScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        OverscrollEffect overscrollEffect2;
        int i4;
        List<OverscrollSides> list2;
        OverscrollEffect overscrollEffectRememberOverscrollEffect;
        int i5;
        final Modifier modifier3;
        final OverscrollEffect overscrollEffect3;
        final List<OverscrollSides> listListOf;
        Object objRememberedValue;
        Object objRememberedValue2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1550375884);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(state) : composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    overscrollEffect2 = overscrollEffect;
                    int i7 = composerStartRestartGroup.changed(overscrollEffect2) ? 256 : 128;
                    i3 |= i7;
                } else {
                    overscrollEffect2 = overscrollEffect;
                }
                i3 |= i7;
            } else {
                overscrollEffect2 = overscrollEffect;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    list2 = list;
                    i3 |= composerStartRestartGroup.changedInstance(list2) ? 2048 : 1024;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    i3 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
                }
                if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        Modifier.Companion companion = i6 == 0 ? Modifier.INSTANCE : modifier2;
                        if ((i2 & 4) == 0) {
                            overscrollEffectRememberOverscrollEffect = OverscrollKt.rememberOverscrollEffect(composerStartRestartGroup, 0);
                            i3 &= -897;
                        } else {
                            overscrollEffectRememberOverscrollEffect = overscrollEffect2;
                        }
                        if (i4 == 0) {
                            i5 = i3;
                            modifier3 = companion;
                            overscrollEffect3 = overscrollEffectRememberOverscrollEffect;
                            listListOf = CollectionsKt.listOf((Object[]) new OverscrollSides[]{OverscrollSides.m9752boximpl(OverscrollSides.INSTANCE.m9764getVerticalFfLkZdc()), OverscrollSides.m9752boximpl(OverscrollSides.INSTANCE.m9760getHorizontalFfLkZdc())});
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1550375884, i5, -1, "com.composables.core.ScrollArea (ScrollArea.kt:149)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) objRememberedValue2;
                            composerStartRestartGroup.endReplaceGroup();
                            ScrollArea_androidKt.NoOverscroll(ComposableLambdaKt.rememberComposableLambda(-761153891, true, new Function2<Composer, Integer, Unit>() { // from class: com.composables.core.ScrollAreaKt.ScrollArea.2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                    invoke(composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i8) {
                                    if ((i8 & 3) == 2 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-761153891, i8, -1, "com.composables.core.ScrollArea.<anonymous> (ScrollArea.kt:154)");
                                    }
                                    Modifier modifier5 = modifier3;
                                    composer2.startReplaceGroup(1849434622);
                                    CoroutineScope coroutineScope2 = coroutineScope;
                                    OverscrollEffect overscrollEffect4 = overscrollEffect3;
                                    List<OverscrollSides> list3 = listListOf;
                                    MutableSharedFlow<Unit> mutableSharedFlow2 = mutableSharedFlow;
                                    ScrollAreaState scrollAreaState = state;
                                    Object objRememberedValue3 = composer2.rememberedValue();
                                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = new ScrollAreaKt$ScrollArea$2$1$1(coroutineScope2, overscrollEffect4, list3, mutableSharedFlow2, scrollAreaState);
                                        composer2.updateRememberedValue(objRememberedValue3);
                                    }
                                    composer2.endReplaceGroup();
                                    Modifier modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(modifier5, (ScrollAreaKt$ScrollArea$2$1$1) objRememberedValue3, null, 2, null);
                                    OverscrollEffect overscrollEffect5 = overscrollEffect3;
                                    if (overscrollEffect5 != null) {
                                        modifierNestedScroll$default = OverscrollKt.overscroll(modifierNestedScroll$default, overscrollEffect5);
                                    }
                                    Function3<ScrollAreaScope, Composer, Integer, Unit> function3 = content;
                                    ScrollAreaState scrollAreaState2 = state;
                                    MutableSharedFlow<Unit> mutableSharedFlow3 = mutableSharedFlow;
                                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierNestedScroll$default);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor);
                                    } else {
                                        composer2.useNode();
                                    }
                                    Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer2);
                                    Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    composer2.startReplaceGroup(1849434622);
                                    Object objRememberedValue4 = composer2.rememberedValue();
                                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue4 = new ScrollAreaScope(boxScopeInstance, scrollAreaState2, mutableSharedFlow3);
                                        composer2.updateRememberedValue(objRememberedValue4);
                                    }
                                    composer2.endReplaceGroup();
                                    function3.invoke((ScrollAreaScope) objRememberedValue4, composer2, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier4 = modifier3;
                        } else {
                            i5 = i3;
                            modifier3 = companion;
                            overscrollEffect3 = overscrollEffectRememberOverscrollEffect;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        i5 = i3;
                        modifier3 = modifier2;
                        overscrollEffect3 = overscrollEffect2;
                    }
                    listListOf = list2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    final MutableSharedFlow<Unit> mutableSharedFlow2 = (MutableSharedFlow) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    ScrollArea_androidKt.NoOverscroll(ComposableLambdaKt.rememberComposableLambda(-761153891, true, new Function2<Composer, Integer, Unit>() { // from class: com.composables.core.ScrollAreaKt.ScrollArea.2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i8) {
                            if ((i8 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-761153891, i8, -1, "com.composables.core.ScrollArea.<anonymous> (ScrollArea.kt:154)");
                            }
                            Modifier modifier5 = modifier3;
                            composer2.startReplaceGroup(1849434622);
                            CoroutineScope coroutineScope22 = coroutineScope2;
                            OverscrollEffect overscrollEffect4 = overscrollEffect3;
                            List<OverscrollSides> list3 = listListOf;
                            MutableSharedFlow<Unit> mutableSharedFlow22 = mutableSharedFlow2;
                            ScrollAreaState scrollAreaState = state;
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new ScrollAreaKt$ScrollArea$2$1$1(coroutineScope22, overscrollEffect4, list3, mutableSharedFlow22, scrollAreaState);
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            composer2.endReplaceGroup();
                            Modifier modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(modifier5, (ScrollAreaKt$ScrollArea$2$1$1) objRememberedValue3, null, 2, null);
                            OverscrollEffect overscrollEffect5 = overscrollEffect3;
                            if (overscrollEffect5 != null) {
                                modifierNestedScroll$default = OverscrollKt.overscroll(modifierNestedScroll$default, overscrollEffect5);
                            }
                            Function3<ScrollAreaScope, Composer, Integer, Unit> function3 = content;
                            ScrollAreaState scrollAreaState2 = state;
                            MutableSharedFlow<Unit> mutableSharedFlow3 = mutableSharedFlow2;
                            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierNestedScroll$default);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer2);
                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            composer2.startReplaceGroup(1849434622);
                            Object objRememberedValue4 = composer2.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new ScrollAreaScope(boxScopeInstance, scrollAreaState2, mutableSharedFlow3);
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            composer2.endReplaceGroup();
                            function3.invoke((ScrollAreaScope) objRememberedValue4, composer2, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier4 = modifier3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier4 = modifier2;
                    overscrollEffect3 = overscrollEffect2;
                    listListOf = list2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ScrollAreaKt.ScrollArea$lambda$5(state, modifier4, overscrollEffect3, listListOf, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= 3072;
            list2 = list;
            if ((i2 & 16) != 0) {
            }
            if ((i3 & 9363) != 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i6 == 0) {
                    }
                    if ((i2 & 4) == 0) {
                    }
                    if (i4 == 0) {
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 384) != 0) {
        }
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        list2 = list;
        if ((i2 & 16) != 0) {
        }
        if ((i3 & 9363) != 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void VerticalScrollbar(final ScrollAreaScope scrollAreaScope, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, final Function3<? super ScrollbarScope, ? super Composer, ? super Integer, Unit> thumb, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z3;
        int i5;
        MutableInteractionSource mutableInteractionSource2;
        int i6;
        boolean z4;
        final boolean z5;
        final MutableInteractionSource mutableInteractionSource3;
        final boolean z6;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(scrollAreaScope, "<this>");
        Intrinsics.checkNotNullParameter(thumb, "thumb");
        Composer composerStartRestartGroup = composer.startRestartGroup(974533410);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(scrollAreaScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 2;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    z3 = z;
                    i3 |= composerStartRestartGroup.changed(z3) ? 256 : 128;
                }
                i5 = i2 & 4;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i3 |= composerStartRestartGroup.changed(mutableInteractionSource2) ? 2048 : 1024;
                    }
                    i6 = i2 & 8;
                    if (i6 != 0) {
                        if ((i & 24576) == 0) {
                            z4 = z2;
                            i3 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
                        }
                        if ((i2 & 16) != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= composerStartRestartGroup.changedInstance(thumb) ? 131072 : 65536;
                        }
                        if ((74899 & i3) == 74898 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                            z6 = z3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            z5 = z4;
                        } else {
                            Modifier.Companion companion = i7 == 0 ? Modifier.INSTANCE : modifier2;
                            if (i4 != 0) {
                                z3 = true;
                            }
                            if (i5 != 0) {
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                            }
                            boolean z7 = i6 == 0 ? false : z4;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(974533410, i3, -1, "com.composables.core.VerticalScrollbar (ScrollArea.kt:324)");
                            }
                            int i8 = (i3 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 3) & 3670016);
                            boolean z8 = z3;
                            Modifier modifier4 = companion;
                            MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                            ScrollBar(scrollAreaScope, modifier4, z8, mutableInteractionSource4, z7, true, thumb, composerStartRestartGroup, i8, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z5 = z7;
                            mutableInteractionSource3 = mutableInteractionSource4;
                            z6 = z8;
                            modifier3 = modifier4;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ScrollAreaKt.VerticalScrollbar$lambda$7(scrollAreaScope, modifier3, z6, mutableInteractionSource3, z5, thumb, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i3 |= 24576;
                    z4 = z2;
                    if ((i2 & 16) != 0) {
                    }
                    if ((74899 & i3) == 74898) {
                        if (i7 == 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        int i82 = (i3 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 3) & 3670016);
                        boolean z82 = z3;
                        Modifier modifier42 = companion;
                        MutableInteractionSource mutableInteractionSource42 = mutableInteractionSource2;
                        ScrollBar(scrollAreaScope, modifier42, z82, mutableInteractionSource42, z7, true, thumb, composerStartRestartGroup, i82, 0);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        z5 = z7;
                        mutableInteractionSource3 = mutableInteractionSource42;
                        z6 = z82;
                        modifier3 = modifier42;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                mutableInteractionSource2 = mutableInteractionSource;
                i6 = i2 & 8;
                if (i6 != 0) {
                }
                z4 = z2;
                if ((i2 & 16) != 0) {
                }
                if ((74899 & i3) == 74898) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            z3 = z;
            i5 = i2 & 4;
            if (i5 != 0) {
            }
            mutableInteractionSource2 = mutableInteractionSource;
            i6 = i2 & 8;
            if (i6 != 0) {
            }
            z4 = z2;
            if ((i2 & 16) != 0) {
            }
            if ((74899 & i3) == 74898) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 2;
        if (i4 == 0) {
        }
        z3 = z;
        i5 = i2 & 4;
        if (i5 != 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        i6 = i2 & 8;
        if (i6 != 0) {
        }
        z4 = z2;
        if ((i2 & 16) != 0) {
        }
        if ((74899 & i3) == 74898) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HorizontalScrollbar(final ScrollAreaScope scrollAreaScope, Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, final Function3<? super ScrollbarScope, ? super Composer, ? super Integer, Unit> thumb, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z3;
        int i5;
        MutableInteractionSource mutableInteractionSource2;
        int i6;
        boolean z4;
        final boolean z5;
        final MutableInteractionSource mutableInteractionSource3;
        final boolean z6;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(scrollAreaScope, "<this>");
        Intrinsics.checkNotNullParameter(thumb, "thumb");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1262891184);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(scrollAreaScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 2;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    z3 = z;
                    i3 |= composerStartRestartGroup.changed(z3) ? 256 : 128;
                }
                i5 = i2 & 4;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i3 |= composerStartRestartGroup.changed(mutableInteractionSource2) ? 2048 : 1024;
                    }
                    i6 = i2 & 8;
                    if (i6 != 0) {
                        if ((i & 24576) == 0) {
                            z4 = z2;
                            i3 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
                        }
                        if ((i2 & 16) != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= composerStartRestartGroup.changedInstance(thumb) ? 131072 : 65536;
                        }
                        if ((74899 & i3) == 74898 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                            z6 = z3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            z5 = z4;
                        } else {
                            Modifier.Companion companion = i7 == 0 ? Modifier.INSTANCE : modifier2;
                            if (i4 != 0) {
                                z3 = true;
                            }
                            if (i5 != 0) {
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                            }
                            boolean z7 = i6 == 0 ? false : z4;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1262891184, i3, -1, "com.composables.core.HorizontalScrollbar (ScrollArea.kt:334)");
                            }
                            int i8 = (i3 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 3) & 3670016);
                            boolean z8 = z3;
                            Modifier modifier4 = companion;
                            MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                            ScrollBar(scrollAreaScope, modifier4, z8, mutableInteractionSource4, z7, false, thumb, composerStartRestartGroup, i8, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z5 = z7;
                            mutableInteractionSource3 = mutableInteractionSource4;
                            z6 = z8;
                            modifier3 = modifier4;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ScrollAreaKt.HorizontalScrollbar$lambda$9(scrollAreaScope, modifier3, z6, mutableInteractionSource3, z5, thumb, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i3 |= 24576;
                    z4 = z2;
                    if ((i2 & 16) != 0) {
                    }
                    if ((74899 & i3) == 74898) {
                        if (i7 == 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        int i82 = (i3 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 3) & 3670016);
                        boolean z82 = z3;
                        Modifier modifier42 = companion;
                        MutableInteractionSource mutableInteractionSource42 = mutableInteractionSource2;
                        ScrollBar(scrollAreaScope, modifier42, z82, mutableInteractionSource42, z7, false, thumb, composerStartRestartGroup, i82, 0);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        z5 = z7;
                        mutableInteractionSource3 = mutableInteractionSource42;
                        z6 = z82;
                        modifier3 = modifier42;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                mutableInteractionSource2 = mutableInteractionSource;
                i6 = i2 & 8;
                if (i6 != 0) {
                }
                z4 = z2;
                if ((i2 & 16) != 0) {
                }
                if ((74899 & i3) == 74898) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            z3 = z;
            i5 = i2 & 4;
            if (i5 != 0) {
            }
            mutableInteractionSource2 = mutableInteractionSource;
            i6 = i2 & 8;
            if (i6 != 0) {
            }
            z4 = z2;
            if ((i2 & 16) != 0) {
            }
            if ((74899 & i3) == 74898) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 2;
        if (i4 == 0) {
        }
        z3 = z;
        i5 = i2 & 4;
        if (i5 != 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        i6 = i2 & 8;
        if (i6 != 0) {
        }
        z4 = z2;
        if ((i2 & 16) != 0) {
        }
        if ((74899 & i3) == 74898) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void ScrollBar(final ScrollAreaScope scrollAreaScope, final Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, boolean z3, final Function3<? super ScrollbarScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        ScrollAreaScope scrollAreaScope2;
        int i3;
        boolean z4;
        int i4;
        final MutableInteractionSource mutableInteractionSource2;
        int i5;
        boolean z5;
        boolean z6;
        Density density;
        boolean z7;
        Object objRememberedValue;
        final MutableState mutableState;
        boolean z8;
        Object objRememberedValue2;
        Object objRememberedValue3;
        final MutableState mutableState2;
        float fMo755toPx0680j_4;
        Object objRememberedValue4;
        CoroutineScope coroutineScope;
        boolean zChanged;
        Object objRememberedValue5;
        Density density2;
        MutableState mutableState3;
        int i6;
        SliderAdapter sliderAdapter;
        boolean zChanged2;
        Object objRememberedValue6;
        MutableInteractionSource mutableInteractionSource3;
        MeasurePolicy measurePolicy;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final MutableInteractionSource mutableInteractionSource4;
        final boolean z9;
        final boolean z10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final boolean z11 = z3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-674775856);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
            scrollAreaScope2 = scrollAreaScope;
        } else {
            scrollAreaScope2 = scrollAreaScope;
            if ((i & 6) == 0) {
                i3 = (composerStartRestartGroup.changedInstance(scrollAreaScope2) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
        }
        if ((i2 & 1) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                z4 = z;
                i3 |= composerStartRestartGroup.changed(z4) ? 256 : 128;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i3 |= composerStartRestartGroup.changed(mutableInteractionSource2) ? 2048 : 1024;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        z5 = z2;
                        i3 |= composerStartRestartGroup.changed(z5) ? 16384 : 8192;
                    }
                    if ((i2 & 16) == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i3 |= composerStartRestartGroup.changed(z11) ? 131072 : 65536;
                    }
                    if ((i2 & 32) == 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i3 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : 524288;
                    }
                    if ((i3 & 599187) == 599186 || !composerStartRestartGroup.getSkipping()) {
                        z6 = i7 == 0 ? true : z4;
                        if (i4 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue7;
                        }
                        boolean z12 = i5 == 0 ? false : z5;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-674775856, i3, -1, "com.composables.core.ScrollBar (ScrollArea.kt:345)");
                        }
                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localDensity);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (Density) objConsume;
                        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = composerStartRestartGroup.consume(localLayoutDirection);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        z7 = objConsume2 != LayoutDirection.Rtl ? !z12 : z12;
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableState = (MutableState) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        z8 = (i3 & 7168) != 2048;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z8 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ScrollAreaKt.ScrollBar$lambda$27$lambda$15$lambda$14(mutableState, mutableInteractionSource2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.DisposableEffect(mutableInteractionSource2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, (i3 >> 9) & 14);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        mutableState2 = (MutableState) objRememberedValue3;
                        composerStartRestartGroup.endReplaceGroup();
                        fMo755toPx0680j_4 = density.mo755toPx0680j_4(Dp.m7925constructorimpl(16));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ScrollAreaState scrollAreaState = scrollAreaScope2.getScrollAreaState();
                        int iScrollBar$lambda$27$lambda$17 = ScrollBar$lambda$27$lambda$17(mutableState2);
                        int i8 = i3;
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        zChanged = composerStartRestartGroup.changed(scrollAreaState) | composerStartRestartGroup.changed(iScrollBar$lambda$27$lambda$17) | composerStartRestartGroup.changed(fMo755toPx0680j_4) | composerStartRestartGroup.changed(z7) | ((i8 & 458752) != 131072) | composerStartRestartGroup.changed(coroutineScope);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            density2 = density;
                            mutableState3 = mutableState;
                            i6 = -1633490746;
                            objRememberedValue5 = new SliderAdapter(scrollAreaScope2.getScrollAreaState(), ScrollBar$lambda$27$lambda$17(mutableState2), fMo755toPx0680j_4, z7, z3, coroutineScope);
                            z11 = z3;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            density2 = density;
                            mutableState3 = mutableState;
                            i6 = -1633490746;
                        }
                        sliderAdapter = (SliderAdapter) objRememberedValue5;
                        composerStartRestartGroup.endReplaceGroup();
                        int iScrollBar$lambda$27$lambda$172 = ScrollBar$lambda$27$lambda$17(mutableState2);
                        composerStartRestartGroup.startReplaceGroup(i6);
                        zChanged2 = composerStartRestartGroup.changed(iScrollBar$lambda$27$lambda$172) | composerStartRestartGroup.changed(sliderAdapter);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                            objRememberedValue6 = new ScrollbarScope(mutableState3, sliderAdapter, mutableInteractionSource5, scrollAreaScope.getScrollAreaState(), scrollAreaScope.getOnScrolledEvents$core_release());
                            mutableInteractionSource3 = mutableInteractionSource5;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        ScrollbarScope scrollbarScope = (ScrollbarScope) objRememberedValue6;
                        composerStartRestartGroup.endReplaceGroup();
                        int iMo749roundToPx0680j_4 = density2.mo749roundToPx0680j_4(Dp.m7925constructorimpl(8));
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(487460000);
                            composerStartRestartGroup.startReplaceGroup(i6);
                            boolean zChanged3 = composerStartRestartGroup.changed(sliderAdapter) | composerStartRestartGroup.changed(iMo749roundToPx0680j_4);
                            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (zChanged3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = horizontalMeasurePolicy(sliderAdapter, new Function1() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ScrollAreaKt.ScrollBar$lambda$27$lambda$24$lambda$23(mutableState2, ((Integer) obj).intValue());
                                    }
                                }, iMo749roundToPx0680j_4);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            measurePolicy = (MeasurePolicy) objRememberedValue8;
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(487297250);
                            composerStartRestartGroup.startReplaceGroup(i6);
                            boolean zChanged4 = composerStartRestartGroup.changed(sliderAdapter) | composerStartRestartGroup.changed(iMo749roundToPx0680j_4);
                            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                            if (zChanged4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = verticalMeasurePolicy(sliderAdapter, new Function1() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ScrollAreaKt.ScrollBar$lambda$27$lambda$22$lambda$21(mutableState2, ((Integer) obj).intValue());
                                    }
                                }, iMo749roundToPx0680j_4);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                            }
                            measurePolicy = (MeasurePolicy) objRememberedValue9;
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        Modifier modifierHoverable$default = HoverableKt.hoverable$default(modifier, mutableInteractionSource3, false, 2, null);
                        if (z6) {
                            modifierHoverable$default = scrollOnPressTrack(modifierHoverable$default, z11, z7, sliderAdapter);
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHoverable$default);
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
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        function3.invoke(scrollbarScope, composerStartRestartGroup, Integer.valueOf((i8 >> 15) & 112));
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z9 = z6;
                        z10 = z12;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z10 = z5;
                        z9 = z4;
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ScrollAreaKt.ScrollBar$lambda$28(scrollAreaScope, modifier, z9, mutableInteractionSource4, z10, z11, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                z5 = z2;
                if ((i2 & 16) == 0) {
                }
                if ((i2 & 32) == 0) {
                }
                if ((i3 & 599187) == 599186) {
                    if (i7 == 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localDensity2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (Density) objConsume3;
                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume22 = composerStartRestartGroup.consume(localLayoutDirection2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (objConsume22 != LayoutDirection.Rtl) {
                    }
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 7168) != 2048) {
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z8) {
                        objRememberedValue2 = new Function1() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ScrollAreaKt.ScrollBar$lambda$27$lambda$15$lambda$14(mutableState, mutableInteractionSource2, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.DisposableEffect(mutableInteractionSource2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, (i3 >> 9) & 14);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        }
                        mutableState2 = (MutableState) objRememberedValue3;
                        composerStartRestartGroup.endReplaceGroup();
                        fMo755toPx0680j_4 = density.mo755toPx0680j_4(Dp.m7925constructorimpl(16));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ScrollAreaState scrollAreaState2 = scrollAreaScope2.getScrollAreaState();
                        int iScrollBar$lambda$27$lambda$173 = ScrollBar$lambda$27$lambda$17(mutableState2);
                        int i82 = i3;
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        zChanged = composerStartRestartGroup.changed(scrollAreaState2) | composerStartRestartGroup.changed(iScrollBar$lambda$27$lambda$173) | composerStartRestartGroup.changed(fMo755toPx0680j_4) | composerStartRestartGroup.changed(z7) | ((i82 & 458752) != 131072) | composerStartRestartGroup.changed(coroutineScope);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            density2 = density;
                            mutableState3 = mutableState;
                            i6 = -1633490746;
                            objRememberedValue5 = new SliderAdapter(scrollAreaScope2.getScrollAreaState(), ScrollBar$lambda$27$lambda$17(mutableState2), fMo755toPx0680j_4, z7, z3, coroutineScope);
                            z11 = z3;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            sliderAdapter = (SliderAdapter) objRememberedValue5;
                            composerStartRestartGroup.endReplaceGroup();
                            int iScrollBar$lambda$27$lambda$1722 = ScrollBar$lambda$27$lambda$17(mutableState2);
                            composerStartRestartGroup.startReplaceGroup(i6);
                            zChanged2 = composerStartRestartGroup.changed(iScrollBar$lambda$27$lambda$1722) | composerStartRestartGroup.changed(sliderAdapter);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (zChanged2) {
                                MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource2;
                                objRememberedValue6 = new ScrollbarScope(mutableState3, sliderAdapter, mutableInteractionSource52, scrollAreaScope.getScrollAreaState(), scrollAreaScope.getOnScrolledEvents$core_release());
                                mutableInteractionSource3 = mutableInteractionSource52;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                ScrollbarScope scrollbarScope2 = (ScrollbarScope) objRememberedValue6;
                                composerStartRestartGroup.endReplaceGroup();
                                int iMo749roundToPx0680j_42 = density2.mo749roundToPx0680j_4(Dp.m7925constructorimpl(8));
                                if (z11) {
                                }
                                Modifier modifierHoverable$default2 = HoverableKt.hoverable$default(modifier, mutableInteractionSource3, false, 2, null);
                                if (z6) {
                                }
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHoverable$default2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                }
                                composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                Updater.m4502setimpl(composerM4495constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!composerM4495constructorimpl.getInserting()) {
                                    composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                    function3.invoke(scrollbarScope2, composerStartRestartGroup, Integer.valueOf((i82 >> 15) & 112));
                                    composerStartRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    z9 = z6;
                                    z10 = z12;
                                }
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            mutableInteractionSource2 = mutableInteractionSource;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            z5 = z2;
            if ((i2 & 16) == 0) {
            }
            if ((i2 & 32) == 0) {
            }
            if ((i3 & 599187) == 599186) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        z4 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        z5 = z2;
        if ((i2 & 16) == 0) {
        }
        if ((i2 & 32) == 0) {
        }
        if ((i3 & 599187) == 599186) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    private static final int ScrollBar$lambda$27$lambda$17(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void ScrollBar$lambda$27$lambda$18(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScrollBar$lambda$27$lambda$22$lambda$21(MutableState mutableState, int i) {
        ScrollBar$lambda$27$lambda$18(mutableState, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScrollBar$lambda$27$lambda$24$lambda$23(MutableState mutableState, int i) {
        ScrollBar$lambda$27$lambda$18(mutableState, i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Thumb(final ScrollbarScope scrollbarScope, Modifier modifier, ThumbVisibility thumbVisibility, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        ThumbVisibility thumbVisibility2;
        int i5;
        boolean z2;
        ThumbVisibility thumbVisibility3;
        boolean z3;
        ThumbVisibility thumbVisibility4;
        int i6;
        Continuation continuation;
        MutableState mutableState;
        final Modifier modifier3;
        final ThumbVisibility thumbVisibility5;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(scrollbarScope, "<this>");
        Composer composerStartRestartGroup = composer.startRestartGroup(699897841);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(scrollbarScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 2;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    thumbVisibility2 = thumbVisibility;
                    i3 |= composerStartRestartGroup.changed(thumbVisibility2) ? 256 : 128;
                }
                i5 = i2 & 4;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        z2 = z;
                        i3 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
                    }
                    if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                        final Modifier.Companion companion = i7 == 0 ? Modifier.INSTANCE : modifier2;
                        thumbVisibility3 = i4 == 0 ? ThumbVisibility.AlwaysVisible.INSTANCE : thumbVisibility2;
                        final boolean z5 = i5 == 0 ? true : z2;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(699897841, i3, -1, "com.composables.core.Thumb (ScrollArea.kt:405)");
                        }
                        final ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1326197392, true, new Function2<Composer, Integer, Unit>() { // from class: com.composables.core.ScrollAreaKt$Thumb$content$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i8) {
                                if ((i8 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1326197392, i8, -1, "com.composables.core.Thumb.<anonymous> (ScrollArea.kt:407)");
                                }
                                Modifier modifierScrollbarDrag = companion;
                                boolean z6 = z5;
                                ScrollbarScope scrollbarScope2 = scrollbarScope;
                                if (z6) {
                                    modifierScrollbarDrag = ScrollAreaKt.scrollbarDrag(modifierScrollbarDrag, scrollbarScope2.getMutableInteractionSource(), scrollbarScope2.getDragInteraction$core_release(), scrollbarScope2.getSliderAdapter());
                                }
                                BoxKt.Box(modifierScrollbarDrag, composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        if (!Intrinsics.areEqual(thumbVisibility3, ThumbVisibility.AlwaysVisible.INSTANCE)) {
                            composerStartRestartGroup.startReplaceGroup(-1409057768);
                            composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                            z3 = z5;
                            thumbVisibility4 = thumbVisibility3;
                        } else if (!(thumbVisibility3 instanceof ThumbVisibility.HideWhileIdle)) {
                            z3 = z5;
                            thumbVisibility4 = thumbVisibility3;
                            composerStartRestartGroup.startReplaceGroup(-1408213359);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1408950446);
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            MutableState mutableState2 = (MutableState) objRememberedValue;
                            composerStartRestartGroup.endReplaceGroup();
                            State<Boolean> stateCollectIsHoveredAsState = HoverInteractionKt.collectIsHoveredAsState(scrollbarScope.getMutableInteractionSource(), composerStartRestartGroup, 0);
                            State<Boolean> stateCollectIsDraggedAsState = DragInteractionKt.collectIsDraggedAsState(scrollbarScope.getScrollAreaState().getInteractionSource(), composerStartRestartGroup, 0);
                            Boolean boolValueOf = Boolean.valueOf(Thumb$lambda$30(mutableState2));
                            Boolean boolValueOf2 = Boolean.valueOf(Thumb$lambda$33(stateCollectIsDraggedAsState));
                            Boolean boolValueOf3 = Boolean.valueOf(Thumb$lambda$32(stateCollectIsHoveredAsState));
                            composerStartRestartGroup.startReplaceGroup(-1224400529);
                            boolean zChanged = ((i3 & 896) == 256) | composerStartRestartGroup.changed(stateCollectIsDraggedAsState) | composerStartRestartGroup.changed(stateCollectIsHoveredAsState);
                            ScrollAreaKt$Thumb$1$1 scrollAreaKt$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (zChanged || scrollAreaKt$Thumb$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                i6 = 6;
                                continuation = null;
                                thumbVisibility4 = thumbVisibility3;
                                mutableState = mutableState2;
                                scrollAreaKt$Thumb$1$1RememberedValue = new ScrollAreaKt$Thumb$1$1(thumbVisibility3, stateCollectIsDraggedAsState, stateCollectIsHoveredAsState, mutableState2, null);
                                composerStartRestartGroup.updateRememberedValue(scrollAreaKt$Thumb$1$1RememberedValue);
                            } else {
                                i6 = 6;
                                continuation = null;
                                mutableState = mutableState2;
                                thumbVisibility4 = thumbVisibility3;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            z3 = z5;
                            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, boolValueOf3, (Function2) scrollAreaKt$Thumb$1$1RememberedValue, composerStartRestartGroup, 0);
                            Unit unit = Unit.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composerStartRestartGroup.changedInstance(scrollbarScope);
                            ScrollAreaKt$Thumb$2$1 scrollAreaKt$Thumb$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (zChangedInstance || scrollAreaKt$Thumb$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                scrollAreaKt$Thumb$2$1RememberedValue = new ScrollAreaKt$Thumb$2$1(scrollbarScope, mutableState, continuation);
                                composerStartRestartGroup.updateRememberedValue(scrollAreaKt$Thumb$2$1RememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) scrollAreaKt$Thumb$2$1RememberedValue, composerStartRestartGroup, i6);
                            ThumbVisibility.HideWhileIdle hideWhileIdle = (ThumbVisibility.HideWhileIdle) thumbVisibility4;
                            AnimatedVisibilityKt.AnimatedVisibility(Thumb$lambda$30(mutableState), (Modifier) null, hideWhileIdle.getEnter(), hideWhileIdle.getExit(), (String) null, ComposableLambdaKt.rememberComposableLambda(1247927061, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.composables.core.ScrollAreaKt.Thumb.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                                    invoke(animatedVisibilityScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i8) {
                                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1247927061, i8, -1, "com.composables.core.Thumb.<anonymous> (ScrollArea.kt:442)");
                                    }
                                    composableLambdaRememberComposableLambda.invoke(composer2, 6);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        thumbVisibility5 = thumbVisibility4;
                        z4 = z3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        thumbVisibility5 = thumbVisibility2;
                        z4 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.ScrollAreaKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ScrollAreaKt.Thumb$lambda$36(scrollbarScope, modifier3, thumbVisibility5, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                z2 = z;
                if ((i3 & 1171) == 1170) {
                    if (i7 == 0) {
                    }
                    if (i4 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    final Function2<? super Composer, ? super Integer, Unit> composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1326197392, true, new Function2<Composer, Integer, Unit>() { // from class: com.composables.core.ScrollAreaKt$Thumb$content$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i8) {
                            if ((i8 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1326197392, i8, -1, "com.composables.core.Thumb.<anonymous> (ScrollArea.kt:407)");
                            }
                            Modifier modifierScrollbarDrag = companion;
                            boolean z6 = z5;
                            ScrollbarScope scrollbarScope2 = scrollbarScope;
                            if (z6) {
                                modifierScrollbarDrag = ScrollAreaKt.scrollbarDrag(modifierScrollbarDrag, scrollbarScope2.getMutableInteractionSource(), scrollbarScope2.getDragInteraction$core_release(), scrollbarScope2.getSliderAdapter());
                            }
                            BoxKt.Box(modifierScrollbarDrag, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    if (!Intrinsics.areEqual(thumbVisibility3, ThumbVisibility.AlwaysVisible.INSTANCE)) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = companion;
                    thumbVisibility5 = thumbVisibility4;
                    z4 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            thumbVisibility2 = thumbVisibility;
            i5 = i2 & 4;
            if (i5 == 0) {
            }
            z2 = z;
            if ((i3 & 1171) == 1170) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 2;
        if (i4 == 0) {
        }
        thumbVisibility2 = thumbVisibility;
        i5 = i2 & 4;
        if (i5 == 0) {
        }
        z2 = z;
        if ((i3 & 1171) == 1170) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Thumb$lambda$30(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Thumb$lambda$31(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntRange getThumbPixelRange(SliderAdapter sliderAdapter) {
        int iRoundToInt = MathKt.roundToInt(sliderAdapter.getPosition());
        return RangesKt.until(iRoundToInt, MathKt.roundToInt(sliderAdapter.getThumbSize()) + iRoundToInt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getSize(IntRange intRange) {
        return (intRange.getLast() + 1) - intRange.getFirst();
    }

    /* JADX INFO: renamed from: com.composables.core.ScrollAreaKt$verticalMeasurePolicy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScrollArea.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C24131 implements MeasurePolicy {
        final /* synthetic */ int $scrollThickness;
        final /* synthetic */ Function1<Integer, Unit> $setContainerSize;
        final /* synthetic */ SliderAdapter $sliderAdapter;

        /* JADX WARN: Multi-variable type inference failed */
        C24131(Function1<? super Integer, Unit> function1, SliderAdapter sliderAdapter, int i) {
            this.$setContainerSize = function1;
            this.$sliderAdapter = sliderAdapter;
            this.$scrollThickness = i;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final MeasureResult mo378measure3p2s80s(MeasureScope MeasurePolicy, List<? extends Measurable> measurables, long j) {
            Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            this.$setContainerSize.invoke(Integer.valueOf(Constraints.m7877getMaxHeightimpl(j)));
            final IntRange thumbPixelRange = ScrollAreaKt.getThumbPixelRange(this.$sliderAdapter);
            Measurable measurable = (Measurable) CollectionsKt.firstOrNull((List) measurables);
            final Placeable placeableMo6593measureBRTryo0 = measurable != null ? measurable.mo6593measureBRTryo0(Constraints.INSTANCE.m7888fixedJhjzzOo(ConstraintsKt.m7895constrainWidthK40F9xA(j, this.$scrollThickness), ScrollAreaKt.getSize(thumbPixelRange))) : null;
            if (placeableMo6593measureBRTryo0 == null) {
                return MeasureScope.layout$default(MeasurePolicy, 0, Constraints.m7877getMaxHeightimpl(j), null, new Function1() { // from class: com.composables.core.ScrollAreaKt$verticalMeasurePolicy$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScrollAreaKt.C24131.measure_3p2s80s$lambda$0((Placeable.PlacementScope) obj);
                    }
                }, 4, null);
            }
            return MeasureScope.layout$default(MeasurePolicy, placeableMo6593measureBRTryo0.getWidth(), Constraints.m7877getMaxHeightimpl(j), null, new Function1() { // from class: com.composables.core.ScrollAreaKt$verticalMeasurePolicy$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScrollAreaKt.C24131.measure_3p2s80s$lambda$1(placeableMo6593measureBRTryo0, thumbPixelRange, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit measure_3p2s80s$lambda$0(Placeable.PlacementScope layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit measure_3p2s80s$lambda$1(Placeable placeable, IntRange intRange, Placeable.PlacementScope layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Placeable.PlacementScope.place$default(layout, placeable, 0, intRange.getFirst(), 0.0f, 4, null);
            return Unit.INSTANCE;
        }
    }

    private static final MeasurePolicy verticalMeasurePolicy(SliderAdapter sliderAdapter, Function1<? super Integer, Unit> function1, int i) {
        return new C24131(function1, sliderAdapter, i);
    }

    /* JADX INFO: renamed from: com.composables.core.ScrollAreaKt$horizontalMeasurePolicy$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScrollArea.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements MeasurePolicy {
        final /* synthetic */ int $scrollThickness;
        final /* synthetic */ Function1<Integer, Unit> $setContainerSize;
        final /* synthetic */ SliderAdapter $sliderAdapter;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super Integer, Unit> function1, SliderAdapter sliderAdapter, int i) {
            this.$setContainerSize = function1;
            this.$sliderAdapter = sliderAdapter;
            this.$scrollThickness = i;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final MeasureResult mo378measure3p2s80s(MeasureScope MeasurePolicy, List<? extends Measurable> measurables, long j) {
            Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            this.$setContainerSize.invoke(Integer.valueOf(Constraints.m7878getMaxWidthimpl(j)));
            final IntRange thumbPixelRange = ScrollAreaKt.getThumbPixelRange(this.$sliderAdapter);
            if (measurables.isEmpty()) {
                return MeasureScope.layout$default(MeasurePolicy, Constraints.m7878getMaxWidthimpl(j), Constraints.m7877getMaxHeightimpl(j), null, new Function1() { // from class: com.composables.core.ScrollAreaKt$horizontalMeasurePolicy$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScrollAreaKt.AnonymousClass1.measure_3p2s80s$lambda$0((Placeable.PlacementScope) obj);
                    }
                }, 4, null);
            }
            final Placeable placeableMo6593measureBRTryo0 = ((Measurable) CollectionsKt.first((List) measurables)).mo6593measureBRTryo0(Constraints.INSTANCE.m7888fixedJhjzzOo(ScrollAreaKt.getSize(thumbPixelRange), ConstraintsKt.m7894constrainHeightK40F9xA(j, this.$scrollThickness)));
            return MeasureScope.layout$default(MeasurePolicy, Constraints.m7878getMaxWidthimpl(j), placeableMo6593measureBRTryo0.getHeight(), null, new Function1() { // from class: com.composables.core.ScrollAreaKt$horizontalMeasurePolicy$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScrollAreaKt.AnonymousClass1.measure_3p2s80s$lambda$1(placeableMo6593measureBRTryo0, thumbPixelRange, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit measure_3p2s80s$lambda$0(Placeable.PlacementScope layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit measure_3p2s80s$lambda$1(Placeable placeable, IntRange intRange, Placeable.PlacementScope layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Placeable.PlacementScope.place$default(layout, placeable, intRange.getFirst(), 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }
    }

    private static final MeasurePolicy horizontalMeasurePolicy(SliderAdapter sliderAdapter, Function1<? super Integer, Unit> function1, int i) {
        return new AnonymousClass1(function1, sliderAdapter, i);
    }

    /* JADX INFO: renamed from: com.composables.core.ScrollAreaKt$scrollbarDrag$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScrollArea.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C24121 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ MutableState<DragInteraction.Start> $draggedInteraction;
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ SliderAdapter $sliderAdapter;

        C24121(MutableInteractionSource mutableInteractionSource, MutableState<DragInteraction.Start> mutableState, SliderAdapter sliderAdapter) {
            this.$interactionSource = mutableInteractionSource;
            this.$draggedInteraction = mutableState;
            this.$sliderAdapter = sliderAdapter;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            composer.startReplaceGroup(-1610673004);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1610673004, i, -1, "com.composables.core.scrollbarDrag.<anonymous> (ScrollArea.kt:502)");
            }
            final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(this.$interactionSource, composer, 0);
            final State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(this.$draggedInteraction, composer, 0);
            final State stateRememberUpdatedState3 = SnapshotStateKt.rememberUpdatedState(this.$sliderAdapter, composer, 0);
            Unit unit = Unit.INSTANCE;
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(stateRememberUpdatedState) | composer.changed(stateRememberUpdatedState2) | composer.changed(stateRememberUpdatedState3);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1

                    /* JADX INFO: renamed from: com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ScrollArea.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1$1", f = "ScrollArea.kt", i = {0, 1}, l = {509, EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "interaction"}, s = {"L$0", "L$0"})
                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ State<MutableState<DragInteraction.Start>> $currentDraggedInteraction$delegate;
                        final /* synthetic */ State<MutableInteractionSource> $currentInteractionSource$delegate;
                        final /* synthetic */ State<SliderAdapter> $currentSliderAdapter$delegate;
                        private /* synthetic */ Object L$0;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(State<? extends MutableInteractionSource> state, State<? extends MutableState<DragInteraction.Start>> state2, State<SliderAdapter> state3, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$currentInteractionSource$delegate = state;
                            this.$currentDraggedInteraction$delegate = state2;
                            this.$currentSliderAdapter$delegate = state3;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentInteractionSource$delegate, this.$currentDraggedInteraction$delegate, this.$currentSliderAdapter$delegate, continuation);
                            anonymousClass1.L$0 = obj;
                            return anonymousClass1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
                        /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invokeSuspend(Object obj) {
                            AwaitPointerEventScope awaitPointerEventScope;
                            DragInteraction.Start start;
                            DragInteraction.Cancel cancel;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
                                this.L$0 = awaitPointerEventScope2;
                                this.label = 1;
                                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope2, false, null, this, 2, null);
                                if (obj != coroutine_suspended) {
                                    awaitPointerEventScope = awaitPointerEventScope2;
                                }
                                return coroutine_suspended;
                            }
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                start = (DragInteraction.Start) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                if (!((Boolean) obj).booleanValue()) {
                                    cancel = new DragInteraction.Stop(start);
                                } else {
                                    cancel = new DragInteraction.Cancel(start);
                                }
                                ScrollAreaKt.C24121.invoke$lambda$0(this.$currentInteractionSource$delegate).tryEmit(cancel);
                                ScrollAreaKt.C24121.invoke$lambda$1(this.$currentDraggedInteraction$delegate).setValue(null);
                                return Unit.INSTANCE;
                            }
                            awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            DragInteraction.Start start2 = new DragInteraction.Start();
                            ScrollAreaKt.C24121.invoke$lambda$0(this.$currentInteractionSource$delegate).tryEmit(start2);
                            ScrollAreaKt.C24121.invoke$lambda$1(this.$currentDraggedInteraction$delegate).setValue(start2);
                            ScrollAreaKt.C24121.invoke$lambda$2(this.$currentSliderAdapter$delegate).onDragStarted();
                            long id = ((PointerInputChange) obj).getId();
                            final State<SliderAdapter> state = this.$currentSliderAdapter$delegate;
                            this.L$0 = start2;
                            this.label = 2;
                            obj = DragGestureDetectorKt.m823dragjO51t88(awaitPointerEventScope, id, 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0078: INVOKE (r11v8 'obj' java.lang.Object) = 
                                  (r1v2 'awaitPointerEventScope' androidx.compose.ui.input.pointer.AwaitPointerEventScope)
                                  (r4v8 'id' long)
                                  (wrap:kotlin.jvm.functions.Function1:0x006e: CONSTRUCTOR (r11v5 'state' androidx.compose.runtime.State<com.composables.core.SliderAdapter> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.State):void (m), WRAPPED] call: com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.State):void type: CONSTRUCTOR)
                                  (r10v0 'this' com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1$1 A[IMMUTABLE_TYPE, THIS])
                                 STATIC call: androidx.compose.foundation.gestures.DragGestureDetectorKt.drag-jO51t88(androidx.compose.ui.input.pointer.AwaitPointerEventScope, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object A[MD:(androidx.compose.ui.input.pointer.AwaitPointerEventScope, long, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit>, kotlin.coroutines.Continuation<? super java.lang.Boolean>):java.lang.Object (m)] in method: com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1.1.invokeSuspend(java.lang.Object):java.lang.Object, file: classes9.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 15 more
                                */
                            /*
                                this = this;
                                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r1 = r10.label
                                r2 = 2
                                r3 = 1
                                if (r1 == 0) goto L26
                                if (r1 == r3) goto L1e
                                if (r1 != r2) goto L16
                                java.lang.Object r0 = r10.L$0
                                androidx.compose.foundation.interaction.DragInteraction$Start r0 = (androidx.compose.foundation.interaction.DragInteraction.Start) r0
                                kotlin.ResultKt.throwOnFailure(r11)
                                goto L80
                            L16:
                                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r11.<init>(r0)
                                throw r11
                            L1e:
                                java.lang.Object r1 = r10.L$0
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                                kotlin.ResultKt.throwOnFailure(r11)
                                goto L41
                            L26:
                                kotlin.ResultKt.throwOnFailure(r11)
                                java.lang.Object r11 = r10.L$0
                                r4 = r11
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope r4 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r4
                                r7 = r10
                                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                                r10.L$0 = r4
                                r10.label = r3
                                r5 = 0
                                r6 = 0
                                r8 = 2
                                r9 = 0
                                java.lang.Object r11 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r4, r5, r6, r7, r8, r9)
                                if (r11 != r0) goto L40
                                goto L7e
                            L40:
                                r1 = r4
                            L41:
                                androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
                                androidx.compose.foundation.interaction.DragInteraction$Start r3 = new androidx.compose.foundation.interaction.DragInteraction$Start
                                r3.<init>()
                                androidx.compose.runtime.State<androidx.compose.foundation.interaction.MutableInteractionSource> r4 = r10.$currentInteractionSource$delegate
                                androidx.compose.foundation.interaction.MutableInteractionSource r4 = com.composables.core.ScrollAreaKt.C24121.access$invoke$lambda$0(r4)
                                r5 = r3
                                androidx.compose.foundation.interaction.Interaction r5 = (androidx.compose.foundation.interaction.Interaction) r5
                                r4.tryEmit(r5)
                                androidx.compose.runtime.State<androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.DragInteraction$Start>> r4 = r10.$currentDraggedInteraction$delegate
                                androidx.compose.runtime.MutableState r4 = com.composables.core.ScrollAreaKt.C24121.access$invoke$lambda$1(r4)
                                r4.setValue(r3)
                                androidx.compose.runtime.State<com.composables.core.SliderAdapter> r4 = r10.$currentSliderAdapter$delegate
                                com.composables.core.SliderAdapter r4 = com.composables.core.ScrollAreaKt.C24121.access$invoke$lambda$2(r4)
                                r4.onDragStarted()
                                long r4 = r11.getId()
                                androidx.compose.runtime.State<com.composables.core.SliderAdapter> r11 = r10.$currentSliderAdapter$delegate
                                com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1$1$$ExternalSyntheticLambda0 r6 = new com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1$1$$ExternalSyntheticLambda0
                                r6.<init>(r11)
                                r11 = r10
                                kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
                                r10.L$0 = r3
                                r10.label = r2
                                java.lang.Object r11 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m823dragjO51t88(r1, r4, r6, r11)
                                if (r11 != r0) goto L7f
                            L7e:
                                return r0
                            L7f:
                                r0 = r3
                            L80:
                                java.lang.Boolean r11 = (java.lang.Boolean) r11
                                boolean r11 = r11.booleanValue()
                                if (r11 == 0) goto L90
                                androidx.compose.foundation.interaction.DragInteraction$Stop r11 = new androidx.compose.foundation.interaction.DragInteraction$Stop
                                r11.<init>(r0)
                                androidx.compose.foundation.interaction.DragInteraction r11 = (androidx.compose.foundation.interaction.DragInteraction) r11
                                goto L97
                            L90:
                                androidx.compose.foundation.interaction.DragInteraction$Cancel r11 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
                                r11.<init>(r0)
                                androidx.compose.foundation.interaction.DragInteraction r11 = (androidx.compose.foundation.interaction.DragInteraction) r11
                            L97:
                                androidx.compose.runtime.State<androidx.compose.foundation.interaction.MutableInteractionSource> r0 = r10.$currentInteractionSource$delegate
                                androidx.compose.foundation.interaction.MutableInteractionSource r0 = com.composables.core.ScrollAreaKt.C24121.access$invoke$lambda$0(r0)
                                androidx.compose.foundation.interaction.Interaction r11 = (androidx.compose.foundation.interaction.Interaction) r11
                                r0.tryEmit(r11)
                                androidx.compose.runtime.State<androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.DragInteraction$Start>> r11 = r10.$currentDraggedInteraction$delegate
                                androidx.compose.runtime.MutableState r11 = com.composables.core.ScrollAreaKt.C24121.access$invoke$lambda$1(r11)
                                r0 = 0
                                r11.setValue(r0)
                                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                                return r11
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.composables.core.ScrollAreaKt$scrollbarDrag$1$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invokeSuspend$lambda$0(State state, PointerInputChange pointerInputChange) {
                            ScrollAreaKt.C24121.invoke$lambda$2(state).m9780onDragDeltak4lQ0M(PointerEventKt.positionChange(pointerInputChange));
                            pointerInputChange.consume();
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(stateRememberUpdatedState, stateRememberUpdatedState2, stateRememberUpdatedState3, null), continuation);
                        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(composed, unit, (PointerInputEventHandler) objRememberedValue);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return modifierPointerInput;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MutableInteractionSource invoke$lambda$0(State<? extends MutableInteractionSource> state) {
            return state.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MutableState<DragInteraction.Start> invoke$lambda$1(State<? extends MutableState<DragInteraction.Start>> state) {
            return state.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SliderAdapter invoke$lambda$2(State<SliderAdapter> state) {
            return state.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier scrollbarDrag(Modifier modifier, MutableInteractionSource mutableInteractionSource, MutableState<DragInteraction.Start> mutableState, SliderAdapter sliderAdapter) {
        return ComposedModifierKt.composed$default(modifier, null, new C24121(mutableInteractionSource, mutableState, sliderAdapter), 1, null);
    }

    private static final Modifier scrollOnPressTrack(Modifier modifier, final boolean z, final boolean z2, final SliderAdapter sliderAdapter) {
        return ComposedModifierKt.composed$default(modifier, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.composables.core.ScrollAreaKt.scrollOnPressTrack.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return invoke(modifier2, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composer.startReplaceGroup(1383253924);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1383253924, i, -1, "com.composables.core.scrollOnPressTrack.<anonymous> (ScrollArea.kt:533)");
                }
                ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composer, -954203484, "CC(remember):Effects.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                    composer.updateRememberedValue(objRememberedValue);
                }
                CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged = composer.changed(sliderAdapter) | composer.changed(coroutineScope) | composer.changed(z2);
                SliderAdapter sliderAdapter2 = sliderAdapter;
                boolean z3 = z2;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new TrackPressScroller(coroutineScope, sliderAdapter2, z3);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                final TrackPressScroller trackPressScroller = (TrackPressScroller) objRememberedValue2;
                composer.endReplaceGroup();
                Modifier.Companion companion = Modifier.INSTANCE;
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(z) | composer.changedInstance(trackPressScroller);
                final boolean z4 = z;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.composables.core.ScrollAreaKt$scrollOnPressTrack$1$1$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            Object objDetectScrollViaTrackGestures = ScrollAreaKt.detectScrollViaTrackGestures(pointerInputScope, z4, trackPressScroller, continuation);
                            return objDetectScrollViaTrackGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectScrollViaTrackGestures : Unit.INSTANCE;
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, trackPressScroller, (PointerInputEventHandler) objRememberedValue3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return modifierPointerInput;
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: com.composables.core.ScrollAreaKt$detectScrollViaTrackGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScrollArea.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.composables.core.ScrollAreaKt$detectScrollViaTrackGestures$2", f = "ScrollArea.kt", i = {0, 1, 1, 2, 2}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_PRESENTING_VALUE, TTAdConstant.STYLE_SIZE_RADIO_2_3, 667}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
    static final class C24102 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isVertical;
        final /* synthetic */ TrackPressScroller $scroller;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C24102(TrackPressScroller trackPressScroller, boolean z, Continuation<? super C24102> continuation) {
            super(2, continuation);
            this.$scroller = trackPressScroller;
            this.$isVertical = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24102 c24102 = new C24102(this.$scroller, this.$isVertical, continuation);
            c24102.L$0 = obj;
            return c24102;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((C24102) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
        
            if (r12 == r0) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0094 -> B:26:0x0097). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            AwaitPointerEventScope awaitPointerEventScope2;
            PointerInputChange pointerInputChange;
            PointerInputChange pointerInputChange2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.L$0;
                this.L$0 = awaitPointerEventScope3;
                this.label = 1;
                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope3, false, null, this, 3, null);
                if (obj != coroutine_suspended) {
                    awaitPointerEventScope = awaitPointerEventScope3;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    pointerInputChange = (PointerInputChange) this.L$1;
                    awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    pointerInputChange2 = (PointerInputChange) obj;
                    if (pointerInputChange2 == null) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointerInputChange = (PointerInputChange) this.L$1;
                awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                pointerInputChange2 = (PointerInputChange) obj;
                if (pointerInputChange2 == null) {
                    if (pointerInputChange2.getPressed()) {
                        this.$scroller.onMovePressed(ScrollAreaKt.detectScrollViaTrackGestures$onScrollAxis(pointerInputChange2.getPosition(), this.$isVertical));
                        if (this.$isVertical) {
                            this.L$0 = awaitPointerEventScope2;
                            this.L$1 = pointerInputChange;
                            this.label = 3;
                            obj = DragGestureDetectorKt.m810awaitHorizontalDragOrCancellationrnUCldI(awaitPointerEventScope2, pointerInputChange.getId(), this);
                        } else {
                            this.L$0 = awaitPointerEventScope2;
                            this.L$1 = pointerInputChange;
                            this.label = 2;
                            Object objM818awaitVerticalDragOrCancellationrnUCldI = DragGestureDetectorKt.m818awaitVerticalDragOrCancellationrnUCldI(awaitPointerEventScope2, pointerInputChange.getId(), this);
                            if (objM818awaitVerticalDragOrCancellationrnUCldI != coroutine_suspended) {
                                pointerInputChange2 = (PointerInputChange) objM818awaitVerticalDragOrCancellationrnUCldI;
                                if (pointerInputChange2 == null) {
                                    this.$scroller.onGestureCancelled();
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    this.$scroller.onRelease();
                }
                return Unit.INSTANCE;
            }
            awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
            this.$scroller.onPress(ScrollAreaKt.detectScrollViaTrackGestures$onScrollAxis(pointerInputChange3.getPosition(), this.$isVertical));
            awaitPointerEventScope2 = awaitPointerEventScope;
            pointerInputChange = pointerInputChange3;
            if (this.$isVertical) {
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object detectScrollViaTrackGestures(PointerInputScope pointerInputScope, boolean z, TrackPressScroller trackPressScroller, Continuation<? super Unit> continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C24102(trackPressScroller, z, null), continuation);
        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
    }

    public static final double getMaxScrollOffset(ScrollAreaState scrollAreaState) {
        Intrinsics.checkNotNullParameter(scrollAreaState, "<this>");
        return RangesKt.coerceAtLeast(scrollAreaState.getContentSize() - scrollAreaState.getViewportSize(), 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ScrollBar$lambda$27$lambda$15$lambda$14(final MutableState mutableState, final MutableInteractionSource mutableInteractionSource, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.composables.core.ScrollAreaKt$ScrollBar$lambda$27$lambda$15$lambda$14$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                DragInteraction.Start start = (DragInteraction.Start) mutableState.getValue();
                if (start != null) {
                    mutableInteractionSource.tryEmit(new DragInteraction.Cancel(start));
                    mutableState.setValue(null);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Thumb$lambda$32(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Thumb$lambda$33(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float detectScrollViaTrackGestures$onScrollAxis(long j, boolean z) {
        return Float.intBitsToFloat((int) (z ? j & BodyPartID.bodyIdMax : j >> 32));
    }
}
