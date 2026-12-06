package com.composables.core;

import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.MapSaverKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.Velocity;
import androidx.profileinstaller.ProfileVerifier;
import com.composables.core.androidx.compose.foundation.gestures.AnchoredDraggableKt;
import com.composables.core.androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import com.composables.core.androidx.compose.foundation.gestures.UnstyledAnchoredDraggableState;
import com.composables.core.androidx.compose.foundation.gestures.UnstyledDraggableAnchors;
import com.composeunstyled.UtilsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: BottomSheet.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u001a\u0089\u0001\u0010\u0000\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u000eH\u0002\u001a\u0090\u0001\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\n2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00190\f2#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00190\u000eH\u0007¢\u0006\u0002\u0010\u001a\u001aq\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00152\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020'2\u001c\u0010(\u001a\u0018\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001c0\u000e¢\u0006\u0002\b*¢\u0006\u0002\b+H\u0007¢\u0006\u0004\b,\u0010-\u001aA\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n012\u0006\u00102\u001a\u0002032!\u00104\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\u001c0\u000eH\u0000\u001a=\u00106\u001a\u00020\u001c*\u00020)2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u00109\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0002\u0010=¨\u0006>²\u0006\n\u0010?\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020AX\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"Saver", "Landroidx/compose/runtime/saveable/Saver;", "Lcom/composables/core/BottomSheetState;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "sheetDetents", "", "Lcom/composables/core/SheetDetent;", "velocityThreshold", "Lkotlin/Function0;", "positionalThreshold", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "totalDistance", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "confirmDetentChange", "", "rememberBottomSheetState", "initialDetent", "detents", "Landroidx/compose/ui/unit/Dp;", "(Lcom/composables/core/SheetDetent;Ljava/util/List;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lcom/composables/core/BottomSheetState;", "BottomSheet", "", "state", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "Lcom/composables/core/BottomSheetScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "BottomSheet-bogVsAg", "(Lcom/composables/core/BottomSheetState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "sheetState", "Lcom/composables/core/androidx/compose/foundation/gestures/UnstyledAnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "onFling", "velocity", "DragIndication", "indication", "Landroidx/compose/foundation/Indication;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "onClickLabel", "", "(Lcom/composables/core/BottomSheetScope;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/Indication;Landroidx/compose/foundation/interaction/MutableInteractionSource;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "core_release", "containerHeight", "detentIndex", "", "goUp"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BottomSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheet_bogVsAg$lambda$32(BottomSheetState bottomSheetState, Modifier modifier, boolean z, Shape shape, long j, long j2, PaddingValues paddingValues, Function3 function3, int i, int i2, Composer composer, int i3) {
        m9720BottomSheetbogVsAg(bottomSheetState, modifier, z, shape, j, j2, paddingValues, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DragIndication$lambda$43(BottomSheetScope bottomSheetScope, Modifier modifier, Indication indication, MutableInteractionSource mutableInteractionSource, String str, int i, int i2, Composer composer, int i3) {
        DragIndication(bottomSheetScope, modifier, indication, mutableInteractionSource, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberBottomSheetState$lambda$4$lambda$3(SheetDetent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    private static final Saver<BottomSheetState, ?> Saver(final AnimationSpec<Float> animationSpec, final CoroutineScope coroutineScope, final List<SheetDetent> list, final Function0<Float> function0, final Function1<? super Float, Float> function1, final DecayAnimationSpec<Float> decayAnimationSpec, final Function1<? super SheetDetent, Boolean> function12) {
        return MapSaverKt.mapSaver(new Function2() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BottomSheetKt.Saver$lambda$0((SaverScope) obj, (BottomSheetState) obj2);
            }
        }, new Function1() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomSheetKt.Saver$lambda$2(list, coroutineScope, animationSpec, function0, function1, decayAnimationSpec, function12, (Map) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map Saver$lambda$0(SaverScope mapSaver, BottomSheetState it) {
        Intrinsics.checkNotNullParameter(mapSaver, "$this$mapSaver");
        Intrinsics.checkNotNullParameter(it, "it");
        return MapsKt.mapOf(TuplesKt.to("detent", it.getCurrentDetent().getIdentifier()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BottomSheetState Saver$lambda$2(List list, CoroutineScope coroutineScope, AnimationSpec animationSpec, Function0 function0, Function1 function1, DecayAnimationSpec decayAnimationSpec, Function1 function12, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Object obj = map.get("detent");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SheetDetent sheetDetent = (SheetDetent) it.next();
            if (Intrinsics.areEqual(sheetDetent.getIdentifier(), obj)) {
                return new BottomSheetState(sheetDetent, list, coroutineScope, animationSpec, function0, function1, decayAnimationSpec, function12);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final BottomSheetState rememberBottomSheetState(final SheetDetent initialDetent, List<SheetDetent> list, AnimationSpec<Float> animationSpec, Function1<? super SheetDetent, Boolean> function1, DecayAnimationSpec<Float> decayAnimationSpec, Function0<Dp> function0, Function1<? super Dp, Dp> function12, Composer composer, int i, int i2) {
        Function1<? super SheetDetent, Boolean> function13;
        final Function0<Dp> function02;
        final Function1<? super Dp, Dp> function14;
        Object[] objArr;
        Intrinsics.checkNotNullParameter(initialDetent, "initialDetent");
        composer.startReplaceGroup(-260811382);
        List<SheetDetent> listListOf = (i2 & 2) != 0 ? CollectionsKt.listOf((Object[]) new SheetDetent[]{SheetDetent.INSTANCE.getHidden(), SheetDetent.INSTANCE.getFullyExpanded()}) : list;
        AnimationSpec<Float> animationSpecTween$default = (i2 & 4) != 0 ? AnimationSpecKt.tween$default(0, 0, null, 7, null) : animationSpec;
        if ((i2 & 8) != 0) {
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(BottomSheetKt.rememberBottomSheetState$lambda$4$lambda$3((SheetDetent) obj));
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            function13 = (Function1) objRememberedValue;
        } else {
            function13 = function1;
        }
        DecayAnimationSpec<Float> decayAnimationSpecRememberSplineBasedDecay = (i2 & 16) != 0 ? SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composer, 0) : decayAnimationSpec;
        if ((i2 & 32) != 0) {
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BottomSheetKt.rememberBottomSheetState$lambda$6$lambda$5();
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            function02 = (Function0) objRememberedValue2;
        } else {
            function02 = function0;
        }
        if ((i2 & 64) != 0) {
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BottomSheetKt.rememberBottomSheetState$lambda$8$lambda$7((Dp) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            function14 = (Function1) objRememberedValue3;
        } else {
            function14 = function12;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-260811382, i, -1, "com.composables.core.rememberBottomSheetState (BottomSheet.kt:85)");
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Density density = (Density) objConsume;
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, -954203484, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue4 = composer.rememberedValue();
        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue4);
        }
        final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object[] objArr2 = new Object[0];
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(density);
        int i3 = (458752 & i) ^ ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        boolean z = ((i3 > 131072 && composer.changed(function02)) || (i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | zChanged;
        Object objRememberedValue5 = composer.rememberedValue();
        if (z || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = new Function0() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(BottomSheetKt.rememberBottomSheetState$lambda$11$lambda$10(density, function02));
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        }
        Function0 function03 = (Function0) objRememberedValue5;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        int i4 = (3670016 & i) ^ 1572864;
        boolean zChanged2 = composer.changed(density) | ((i4 > 1048576 && composer.changed(function14)) || (i & 1572864) == 1048576);
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue6 = new Function1() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Float.valueOf(BottomSheetKt.rememberBottomSheetState$lambda$14$lambda$13(density, function14, ((Float) obj).floatValue()));
                }
            };
            composer.updateRememberedValue(objRememberedValue6);
        }
        composer.endReplaceGroup();
        Saver<BottomSheetState, ?> Saver = Saver(animationSpecTween$default, coroutineScope, listListOf, function03, (Function1) objRememberedValue6, decayAnimationSpecRememberSplineBasedDecay, function13);
        final DecayAnimationSpec<Float> decayAnimationSpec2 = decayAnimationSpecRememberSplineBasedDecay;
        final Function1<? super SheetDetent, Boolean> function15 = function13;
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = ((i3 > 131072 && composer.changed(function02)) || (i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 131072) | ((((i & 14) ^ 6) > 4 && composer.changed(initialDetent)) || (i & 6) == 4) | composer.changedInstance(listListOf) | composer.changedInstance(coroutineScope) | composer.changedInstance(animationSpecTween$default) | composer.changed(density) | ((i4 > 1048576 && composer.changed(function14)) || (i & 1572864) == 1048576) | composer.changedInstance(decayAnimationSpec2) | ((((i & 7168) ^ 3072) > 2048 && composer.changed(function15)) || (i & 3072) == 2048);
        Object objRememberedValue7 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
            final AnimationSpec<Float> animationSpec2 = animationSpecTween$default;
            objArr = objArr2;
            final List<SheetDetent> list2 = listListOf;
            Object obj = new Function0() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BottomSheetKt.rememberBottomSheetState$lambda$20$lambda$19(initialDetent, list2, coroutineScope, animationSpec2, decayAnimationSpec2, function15, density, function02, function14);
                }
            };
            composer.updateRememberedValue(obj);
            objRememberedValue7 = obj;
        } else {
            objArr = objArr2;
        }
        composer.endReplaceGroup();
        BottomSheetState bottomSheetState = (BottomSheetState) RememberSaveableKt.m4621rememberSaveable(objArr, (Saver) Saver, (String) null, (Function0) objRememberedValue7, composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return bottomSheetState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float rememberBottomSheetState$lambda$11$lambda$10(Density density, Function0 function0) {
        return density.mo755toPx0680j_4(((Dp) function0.invoke()).m7939unboximpl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float rememberBottomSheetState$lambda$14$lambda$13(Density density, Function1 function1, float f) {
        return density.mo755toPx0680j_4(((Dp) function1.invoke(Dp.m7923boximpl(density.mo751toDpu2uoSUM(f)))).m7939unboximpl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BottomSheetState rememberBottomSheetState$lambda$20$lambda$19(SheetDetent sheetDetent, List list, CoroutineScope coroutineScope, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Function1 function1, final Density density, final Function0 function0, final Function1 function12) {
        return new BottomSheetState(sheetDetent, list, coroutineScope, animationSpec, new Function0() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(BottomSheetKt.rememberBottomSheetState$lambda$20$lambda$19$lambda$16(density, function0));
            }
        }, new Function1() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(BottomSheetKt.rememberBottomSheetState$lambda$20$lambda$19$lambda$18(density, function12, ((Float) obj).floatValue()));
            }
        }, decayAnimationSpec, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float rememberBottomSheetState$lambda$20$lambda$19$lambda$16(Density density, Function0 function0) {
        return density.mo755toPx0680j_4(((Dp) function0.invoke()).m7939unboximpl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float rememberBottomSheetState$lambda$20$lambda$19$lambda$18(Density density, Function1 function1, float f) {
        return density.mo755toPx0680j_4(((Dp) function1.invoke(Dp.m7923boximpl(density.mo751toDpu2uoSUM(f)))).m7939unboximpl());
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0118  */
    /* JADX INFO: renamed from: BottomSheet-bogVsAg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9720BottomSheetbogVsAg(final BottomSheetState state, Modifier modifier, boolean z, Shape shape, long j, long j2, PaddingValues paddingValues, final Function3<? super BottomSheetScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier.Companion companion;
        int i4;
        boolean z2;
        int i5;
        Shape shape2;
        int i6;
        int i7;
        long jM5186unboximpl;
        int i8;
        int i9;
        int i10;
        final PaddingValues paddingValuesM1161PaddingValues0680j_4;
        Modifier modifier2;
        Shape shape3;
        boolean z3;
        long j3;
        long j4;
        Modifier modifier3;
        Shape shape4;
        Object objRememberedValue;
        Object objRememberedValue2;
        final Density density;
        Object objRememberedValue3;
        boolean zChanged;
        Object objRememberedValue4;
        Composer composer2;
        final Modifier modifier4;
        final Shape shape5;
        final long j5;
        final long j6;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1470695558);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                companion = modifier;
                i3 |= composerStartRestartGroup.changed(companion) ? 32 : 16;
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
                        shape2 = shape;
                        i3 |= composerStartRestartGroup.changed(shape2) ? 2048 : 1024;
                    }
                    i6 = i2 & 16;
                    if (i6 != 0) {
                        if ((i & 24576) == 0) {
                            i7 = i11;
                            i3 |= composerStartRestartGroup.changed(j) ? 16384 : 8192;
                        }
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            jM5186unboximpl = j2;
                            i3 |= ((i2 & 32) == 0 && composerStartRestartGroup.changed(jM5186unboximpl)) ? 131072 : 65536;
                        } else {
                            jM5186unboximpl = j2;
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= composerStartRestartGroup.changed(paddingValues) ? 1048576 : 524288;
                        }
                        if ((i2 & 128) != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i3 |= composerStartRestartGroup.changedInstance(content) ? 8388608 : 4194304;
                        }
                        int i12 = i3;
                        if ((4793491 & i3) != 4793490 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i7 != 0) {
                                    companion = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z2 = true;
                                }
                                Shape rectangleShape = i5 == 0 ? RectangleShapeKt.getRectangleShape() : shape2;
                                long jM5212getUnspecified0d7_KjU = i6 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j;
                                if ((i2 & 32) == 0) {
                                    ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = composerStartRestartGroup.consume(localContentColor);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                                    i9 = i12 & (-458753);
                                } else {
                                    i9 = i12;
                                }
                                if (i8 == 0) {
                                    i10 = i9;
                                    paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(0));
                                } else {
                                    i10 = i9;
                                    paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                                }
                                long j7 = jM5186unboximpl;
                                modifier2 = companion;
                                shape3 = rectangleShape;
                                z3 = z2;
                                j3 = jM5212getUnspecified0d7_KjU;
                                j4 = j7;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i2 & 32) != 0) {
                                    modifier2 = companion;
                                    shape3 = shape2;
                                    j4 = jM5186unboximpl;
                                    paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                                    i10 = i12 & (-458753);
                                    z3 = z2;
                                } else {
                                    modifier2 = companion;
                                    shape3 = shape2;
                                    j4 = jM5186unboximpl;
                                    paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                                    z3 = z2;
                                    i10 = i12;
                                }
                                j3 = j;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                modifier3 = modifier2;
                                shape4 = shape3;
                            } else {
                                modifier3 = modifier2;
                                shape4 = shape3;
                                ComposerKt.traceEventStart(1470695558, i10, -1, "com.composables.core.BottomSheet (BottomSheet.kt:347)");
                            }
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new BottomSheetScope(state, z3);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            BottomSheetScope bottomSheetScope = (BottomSheetScope) objRememberedValue;
                            composerStartRestartGroup.endReplaceGroup();
                            bottomSheetScope.setEnabled$core_release(z3);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume2 = composerStartRestartGroup.consume(localDensity);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            density = (Density) objConsume2;
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            boolean z5 = z3;
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m7923boximpl(Dp.INSTANCE.m7945getUnspecifiedD9Ej5fM()), null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            MutableState mutableState = (MutableState) objRememberedValue3;
                            composerStartRestartGroup.endReplaceGroup();
                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            zChanged = composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(state);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function1() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return BottomSheetKt.BottomSheet_bogVsAg$lambda$31$lambda$30(state, density, (IntSize) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composer2 = composerStartRestartGroup;
                            Modifier modifier5 = modifier3;
                            Shape shape6 = shape4;
                            BoxWithConstraintsKt.BoxWithConstraints(OnRemeasuredModifierKt.onSizeChanged(modifierFillMaxSize$default, (Function1) objRememberedValue4), Alignment.INSTANCE.getTopCenter(), false, ComposableLambdaKt.rememberComposableLambda(-1618377380, true, new BottomSheetKt$BottomSheet$2(density, mutableState, state, bottomSheetScope, modifier5, shape6, j3, paddingValuesM1161PaddingValues0680j_4, coroutineScope, j4, content), composer2, 54), composer2, 3120, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier4 = modifier5;
                            shape5 = shape6;
                            j5 = j3;
                            j6 = j4;
                            z4 = z5;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                            composer2 = composerStartRestartGroup;
                            modifier4 = companion;
                            z4 = z2;
                            j6 = jM5186unboximpl;
                            shape5 = shape2;
                            j5 = j;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return BottomSheetKt.BottomSheet_bogVsAg$lambda$32(state, modifier4, z4, shape5, j5, j6, paddingValuesM1161PaddingValues0680j_4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i3 |= 24576;
                    i7 = i11;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    if ((i2 & 128) != 0) {
                    }
                    int i122 = i3;
                    if ((4793491 & i3) != 4793490) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i7 != 0) {
                            }
                            if (i4 != 0) {
                            }
                            if (i5 == 0) {
                            }
                            if (i6 == 0) {
                            }
                            if ((i2 & 32) == 0) {
                            }
                            if (i8 == 0) {
                            }
                            long j72 = jM5186unboximpl;
                            modifier2 = companion;
                            shape3 = rectangleShape;
                            z3 = z2;
                            j3 = jM5212getUnspecified0d7_KjU;
                            j4 = j72;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            }
                            BottomSheetScope bottomSheetScope2 = (BottomSheetScope) objRememberedValue;
                            composerStartRestartGroup.endReplaceGroup();
                            bottomSheetScope2.setEnabled$core_release(z3);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)558@25470L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954203484, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            }
                            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume22 = composerStartRestartGroup.consume(localDensity2);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            density = (Density) objConsume22;
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            boolean z52 = z3;
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            }
                            MutableState mutableState2 = (MutableState) objRememberedValue3;
                            composerStartRestartGroup.endReplaceGroup();
                            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            zChanged = composerStartRestartGroup.changed(density) | composerStartRestartGroup.changedInstance(state);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue4 = new Function1() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return BottomSheetKt.BottomSheet_bogVsAg$lambda$31$lambda$30(state, density, (IntSize) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                composerStartRestartGroup.endReplaceGroup();
                                composer2 = composerStartRestartGroup;
                                Modifier modifier52 = modifier3;
                                Shape shape62 = shape4;
                                BoxWithConstraintsKt.BoxWithConstraints(OnRemeasuredModifierKt.onSizeChanged(modifierFillMaxSize$default2, (Function1) objRememberedValue4), Alignment.INSTANCE.getTopCenter(), false, ComposableLambdaKt.rememberComposableLambda(-1618377380, true, new BottomSheetKt$BottomSheet$2(density, mutableState2, state, bottomSheetScope2, modifier52, shape62, j3, paddingValuesM1161PaddingValues0680j_4, coroutineScope2, j4, content), composer2, 54), composer2, 3120, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier4 = modifier52;
                                shape5 = shape62;
                                j5 = j3;
                                j6 = j4;
                                z4 = z52;
                            }
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                shape2 = shape;
                i6 = i2 & 16;
                if (i6 != 0) {
                }
                i7 = i11;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                if ((i2 & 128) != 0) {
                }
                int i1222 = i3;
                if ((4793491 & i3) != 4793490) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            z2 = z;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            shape2 = shape;
            i6 = i2 & 16;
            if (i6 != 0) {
            }
            i7 = i11;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            if ((i2 & 128) != 0) {
            }
            int i12222 = i3;
            if ((4793491 & i3) != 4793490) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        companion = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        shape2 = shape;
        i6 = i2 & 16;
        if (i6 != 0) {
        }
        i7 = i11;
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        if ((i2 & 128) != 0) {
        }
        int i122222 = i3;
        if ((4793491 & i3) != 4793490) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float BottomSheet_bogVsAg$lambda$23(MutableState<Dp> mutableState) {
        return mutableState.getValue().m7939unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BottomSheet_bogVsAg$lambda$24(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m7923boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BottomSheet_bogVsAg$calculateDetents(final Density density, final BottomSheetState bottomSheetState, float f, float f2) {
        SheetDetent targetValue;
        final float fMo751toDpu2uoSUM = density.mo751toDpu2uoSUM(f);
        final float fMo751toDpu2uoSUM2 = density.mo751toDpu2uoSUM(f2);
        UnstyledDraggableAnchors<SheetDetent> UnstyledDraggableAnchors = AnchoredDraggableKt.UnstyledDraggableAnchors(new Function1() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomSheetKt.BottomSheet_bogVsAg$calculateDetents$lambda$29(density, bottomSheetState, fMo751toDpu2uoSUM, fMo751toDpu2uoSUM2, (DraggableAnchorsConfig) obj);
            }
        });
        if (bottomSheetState.isIdle()) {
            targetValue = bottomSheetState.getAnchoredDraggableState$core_release().getCurrentValue();
        } else {
            targetValue = bottomSheetState.getAnchoredDraggableState$core_release().getTargetValue();
        }
        bottomSheetState.getAnchoredDraggableState$core_release().updateAnchors(UnstyledDraggableAnchors, targetValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheet_bogVsAg$calculateDetents$lambda$29(Density density, BottomSheetState bottomSheetState, float f, float f2, DraggableAnchorsConfig UnstyledDraggableAnchors) {
        Intrinsics.checkNotNullParameter(UnstyledDraggableAnchors, "$this$UnstyledDraggableAnchors");
        bottomSheetState.setClosestDentToTop$core_release(Float.NaN);
        for (SheetDetent sheetDetent : bottomSheetState.getDetents$core_release()) {
            float fMo755toPx0680j_4 = density.mo755toPx0680j_4(Dp.m7925constructorimpl(f - Dp.m7925constructorimpl(RangesKt.coerceIn(sheetDetent.getCalculateDetentHeight().invoke(Dp.m7923boximpl(f), Dp.m7923boximpl(f2)).m7939unboximpl(), Dp.m7925constructorimpl(0), f2))));
            if (Float.isNaN(bottomSheetState.getClosestDentToTop$core_release()) || bottomSheetState.getClosestDentToTop$core_release() > fMo755toPx0680j_4) {
                bottomSheetState.setClosestDentToTop$core_release(fMo755toPx0680j_4);
            }
            UnstyledDraggableAnchors.at(sheetDetent, fMo755toPx0680j_4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheet_bogVsAg$lambda$31$lambda$30(BottomSheetState bottomSheetState, Density density, IntSize intSize) {
        BottomSheet_bogVsAg$calculateDetents(density, bottomSheetState, (int) (intSize.m8100unboximpl() & BodyPartID.bodyIdMax), bottomSheetState.getFullContentHeight());
        return Unit.INSTANCE;
    }

    public static final NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(final UnstyledAnchoredDraggableState<SheetDetent> sheetState, final Orientation orientation, final Function1<? super Float, Unit> onFling) {
        Intrinsics.checkNotNullParameter(sheetState, "sheetState");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(onFling, "onFling");
        return new NestedScrollConnection() { // from class: com.composables.core.BottomSheetKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection.1
            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
            public long mo1254onPreScrollOzD1aCk(long available, int source) {
                float fOffsetToFloat = offsetToFloat(available);
                if (fOffsetToFloat < 0.0f && NestedScrollSource.m6346equalsimpl0(source, NestedScrollSource.INSTANCE.m6358getUserInputWNlRxjI())) {
                    return toOffset(sheetState.dispatchRawDelta(fOffsetToFloat));
                }
                return Offset.INSTANCE.m4948getZeroF1C5BW0();
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
            public long mo903onPostScrollDzOQY0M(long consumed, long available, int source) {
                if (NestedScrollSource.m6346equalsimpl0(source, NestedScrollSource.INSTANCE.m6358getUserInputWNlRxjI())) {
                    return toOffset(sheetState.dispatchRawDelta(offsetToFloat(available)));
                }
                return Offset.INSTANCE.m4948getZeroF1C5BW0();
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPreFling-QWom1Mo */
            public Object mo1253onPreFlingQWom1Mo(long j, Continuation<? super Velocity> continuation) {
                float fVelocityToFloat = velocityToFloat(j);
                float fRequireOffset = sheetState.requireOffset();
                float fMinAnchor = sheetState.getAnchors().minAnchor();
                if (fVelocityToFloat < 0.0f && fRequireOffset > fMinAnchor) {
                    onFling.invoke(Boxing.boxFloat(fVelocityToFloat));
                } else {
                    j = Velocity.INSTANCE.m8174getZero9UxMQ8M();
                }
                return Velocity.m8154boximpl(j);
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
            public Object mo902onPostFlingRZ2iAVY(long j, long j2, Continuation<? super Velocity> continuation) {
                onFling.invoke(Boxing.boxFloat(velocityToFloat(j2)));
                return Velocity.m8154boximpl(j2);
            }

            private final long toOffset(float f) {
                float f2 = orientation == Orientation.Horizontal ? f : 0.0f;
                if (orientation != Orientation.Vertical) {
                    f = 0.0f;
                }
                return Offset.m4924constructorimpl((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & BodyPartID.bodyIdMax));
            }

            private final float velocityToFloat(long j) {
                return orientation == Orientation.Horizontal ? Velocity.m8163getXimpl(j) : Velocity.m8164getYimpl(j);
            }

            private final float offsetToFloat(long j) {
                return Float.intBitsToFloat((int) (orientation == Orientation.Horizontal ? j >> 32 : j & BodyPartID.bodyIdMax));
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DragIndication(final BottomSheetScope bottomSheetScope, Modifier modifier, Indication indication, MutableInteractionSource mutableInteractionSource, String str, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Indication indication2;
        int i4;
        MutableInteractionSource mutableInteractionSource2;
        int i5;
        String str2;
        Modifier.Companion companion;
        Indication indicationM9740rememberFocusRingIndication_dVmGfk;
        MutableInteractionSource mutableInteractionSource3;
        String str3;
        Indication indication3;
        Object objRememberedValue;
        final MutableState mutableState;
        Object objRememberedValue2;
        final MutableState mutableState2;
        boolean zChanged;
        Object objRememberedValue3;
        final Modifier modifier3;
        final MutableInteractionSource mutableInteractionSource4;
        final Indication indication4;
        final String str4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(bottomSheetScope, "<this>");
        Composer composerStartRestartGroup = composer.startRestartGroup(1013910399);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(bottomSheetScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i2 & 2) == 0) {
                    indication2 = indication;
                    int i7 = composerStartRestartGroup.changed(indication2) ? 256 : 128;
                    i3 |= i7;
                } else {
                    indication2 = indication;
                }
                i3 |= i7;
            } else {
                indication2 = indication;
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
                        str2 = str;
                        i3 |= composerStartRestartGroup.changed(str2) ? 16384 : 8192;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            companion = i6 == 0 ? Modifier.INSTANCE : modifier2;
                            if ((i2 & 2) == 0) {
                                float f = 8;
                                indicationM9740rememberFocusRingIndication_dVmGfk = FocusRingIndicationKt.m9740rememberFocusRingIndication_dVmGfk(Color.INSTANCE.m5203getBlue0d7_KjU(), Dp.m7925constructorimpl(4), PaddingKt.m1162PaddingValuesYgX7TsA(Dp.m7925constructorimpl(f), Dp.m7925constructorimpl(14)), Dp.m7925constructorimpl(f), composerStartRestartGroup, 3510, 0);
                                composerStartRestartGroup = composerStartRestartGroup;
                                i3 &= -897;
                            } else {
                                indicationM9740rememberFocusRingIndication_dVmGfk = indication2;
                            }
                            mutableInteractionSource3 = i4 == 0 ? null : mutableInteractionSource;
                            if (i5 == 0) {
                                indication3 = indicationM9740rememberFocusRingIndication_dVmGfk;
                                str3 = "Toggle sheet";
                            } else {
                                str3 = str;
                                indication3 = indicationM9740rememberFocusRingIndication_dVmGfk;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 2) != 0) {
                                i3 &= -897;
                            }
                            companion = modifier2;
                            indication3 = indication2;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            str3 = str2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1013910399, i3, -1, "com.composables.core.DragIndication (BottomSheet.kt:540)");
                        }
                        Object[] objArr = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BottomSheetKt.DragIndication$lambda$34$lambda$33();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr2 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BottomSheetKt.DragIndication$lambda$38$lambda$37();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(bottomSheetScope) | composerStartRestartGroup.changed(mutableState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BottomSheetKt.DragIndication$lambda$42$lambda$41(bottomSheetScope, mutableState, mutableState2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function0 = (Function0) objRememberedValue3;
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifier4 = companion;
                        MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                        BoxKt.Box(ClickableKt.m629clickableO2vRcR0(modifier4, mutableInteractionSource5, indication3, !bottomSheetScope.getEnabled$core_release() && bottomSheetScope.getState().getDetents$core_release().size() > 1, str3, Role.m7093boximpl(Role.INSTANCE.m7100getButtono7Vup1c()), function0), composerStartRestartGroup, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        mutableInteractionSource4 = mutableInteractionSource5;
                        indication4 = indication3;
                        str4 = str3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        indication4 = indication2;
                        mutableInteractionSource4 = mutableInteractionSource2;
                        str4 = str2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BottomSheetKt.DragIndication$lambda$43(bottomSheetScope, modifier3, indication4, mutableInteractionSource4, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                str2 = str;
                if ((i3 & 9363) == 9362) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i6 == 0) {
                        }
                        if ((i2 & 2) == 0) {
                        }
                        if (i4 == 0) {
                        }
                        if (i5 == 0) {
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        Object[] objArr3 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        Object[] objArr22 = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState2 = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr22, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(bottomSheetScope) | composerStartRestartGroup.changed(mutableState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new Function0() { // from class: com.composables.core.BottomSheetKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BottomSheetKt.DragIndication$lambda$42$lambda$41(bottomSheetScope, mutableState, mutableState2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            Function0 function02 = (Function0) objRememberedValue3;
                            composerStartRestartGroup.endReplaceGroup();
                            if (bottomSheetScope.getEnabled$core_release()) {
                                Modifier modifier42 = companion;
                                MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource3;
                                BoxKt.Box(ClickableKt.m629clickableO2vRcR0(modifier42, mutableInteractionSource52, indication3, !bottomSheetScope.getEnabled$core_release() && bottomSheetScope.getState().getDetents$core_release().size() > 1, str3, Role.m7093boximpl(Role.INSTANCE.m7100getButtono7Vup1c()), function02), composerStartRestartGroup, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier3 = modifier42;
                                mutableInteractionSource4 = mutableInteractionSource52;
                                indication4 = indication3;
                                str4 = str3;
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
            str2 = str;
            if ((i3 & 9363) == 9362) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i & 384) != 0) {
        }
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        mutableInteractionSource2 = mutableInteractionSource;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        str2 = str;
        if ((i3 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState DragIndication$lambda$34$lambda$33() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);
    }

    private static final int DragIndication$lambda$35(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void DragIndication$lambda$36(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState DragIndication$lambda$38$lambda$37() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    }

    private static final boolean DragIndication$lambda$39(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void DragIndication$lambda$40(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DragIndication$lambda$42$lambda$41(BottomSheetScope bottomSheetScope, MutableState mutableState, MutableState mutableState2) {
        if (DragIndication$lambda$35(mutableState) == -1) {
            DragIndication$lambda$36(mutableState, bottomSheetScope.getState().getDetents$core_release().indexOf(bottomSheetScope.getState().getCurrentDetent()));
        }
        if (DragIndication$lambda$35(mutableState) == bottomSheetScope.getState().getDetents$core_release().size() - 1) {
            DragIndication$lambda$40(mutableState2, false);
        }
        if (DragIndication$lambda$35(mutableState) == 0) {
            DragIndication$lambda$40(mutableState2, true);
        }
        DragIndication$lambda$36(mutableState, DragIndication$lambda$39(mutableState2) ? DragIndication$lambda$35(mutableState) + 1 : DragIndication$lambda$35(mutableState) - 1);
        bottomSheetScope.getState().setTargetDetent(bottomSheetScope.getState().getDetents$core_release().get(DragIndication$lambda$35(mutableState)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Dp rememberBottomSheetState$lambda$6$lambda$5() {
        return Dp.m7923boximpl(Dp.m7925constructorimpl(125));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Dp rememberBottomSheetState$lambda$8$lambda$7(Dp dp) {
        return Dp.m7923boximpl(Dp.m7925constructorimpl(56));
    }
}
