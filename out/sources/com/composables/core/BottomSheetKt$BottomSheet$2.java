package com.composables.core;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import com.composables.core.androidx.compose.foundation.gestures.AnchoredDraggableKt;
import com.composables.core.androidx.compose.foundation.gestures.UnstyledAnchoredDraggableState;
import com.composeunstyled.UtilsKt;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: BottomSheet.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BottomSheetKt$BottomSheet$2 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ MutableState<Dp> $containerHeight$delegate;
    final /* synthetic */ Function3<BottomSheetScope, Composer, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Density $density;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ BottomSheetScope $scope;
    final /* synthetic */ Shape $shape;
    final /* synthetic */ BottomSheetState $state;

    /* JADX WARN: Multi-variable type inference failed */
    BottomSheetKt$BottomSheet$2(Density density, MutableState<Dp> mutableState, BottomSheetState bottomSheetState, BottomSheetScope bottomSheetScope, Modifier modifier, Shape shape, long j, PaddingValues paddingValues, CoroutineScope coroutineScope, long j2, Function3<? super BottomSheetScope, ? super Composer, ? super Integer, Unit> function3) {
        this.$density = density;
        this.$containerHeight$delegate = mutableState;
        this.$state = bottomSheetState;
        this.$scope = bottomSheetScope;
        this.$modifier = modifier;
        this.$shape = shape;
        this.$backgroundColor = j;
        this.$contentPadding = paddingValues;
        this.$coroutineScope = coroutineScope;
        this.$contentColor = j2;
        this.$content = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
        invoke(boxWithConstraintsScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(Density density, MutableState mutableState, IntSize intSize) {
        BottomSheetKt.BottomSheet_bogVsAg$lambda$24(mutableState, density.mo752toDpu2uoSUM((int) (intSize.m8100unboximpl() & BodyPartID.bodyIdMax)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$5$lambda$4(BottomSheetState bottomSheetState, Density density, MutableState mutableState, IntSize intSize) {
        bottomSheetState.setFullContentHeight$core_release((int) (intSize.m8100unboximpl() & BodyPartID.bodyIdMax));
        BottomSheetKt.BottomSheet_bogVsAg$calculateDetents(density, bottomSheetState, density.mo755toPx0680j_4(BottomSheetKt.BottomSheet_bogVsAg$lambda$23(mutableState)), (int) (intSize.m8100unboximpl() & BodyPartID.bodyIdMax));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult invoke$lambda$17$lambda$10$lambda$9(BottomSheetState bottomSheetState, MutableState mutableState, Density density, MeasureScope layout, Measurable measurable, Constraints constraints) {
        int iM7877getMaxHeightimpl;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (Dp.m7930equalsimpl0(BottomSheetKt.BottomSheet_bogVsAg$lambda$23(mutableState), Dp.INSTANCE.m7945getUnspecifiedD9Ej5fM())) {
            iM7877getMaxHeightimpl = Constraints.m7877getMaxHeightimpl(constraints.getValue());
        } else {
            Iterator<T> it = bottomSheetState.getDetents$core_release().iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Dp dpM7923boximpl = Dp.m7923boximpl(((SheetDetent) it.next()).getCalculateDetentHeight().invoke(Dp.m7923boximpl(BottomSheetKt.BottomSheet_bogVsAg$lambda$23(mutableState)), Dp.m7923boximpl(density.mo752toDpu2uoSUM(Constraints.m7877getMaxHeightimpl(constraints.getValue())))).m7939unboximpl());
            while (it.hasNext()) {
                Dp dpM7923boximpl2 = Dp.m7923boximpl(((SheetDetent) it.next()).getCalculateDetentHeight().invoke(Dp.m7923boximpl(BottomSheetKt.BottomSheet_bogVsAg$lambda$23(mutableState)), Dp.m7923boximpl(density.mo752toDpu2uoSUM(Constraints.m7877getMaxHeightimpl(constraints.getValue())))).m7939unboximpl());
                if (dpM7923boximpl.compareTo(dpM7923boximpl2) < 0) {
                    dpM7923boximpl = dpM7923boximpl2;
                }
            }
            iM7877getMaxHeightimpl = layout.mo749roundToPx0680j_4(dpM7923boximpl.m7939unboximpl());
        }
        final Placeable placeableMo6593measureBRTryo0 = measurable.mo6593measureBRTryo0(Constraints.m7868copyZbe2FdA$default(constraints.getValue(), 0, 0, 0, iM7877getMaxHeightimpl, 7, null));
        return MeasureScope.layout$default(layout, placeableMo6593measureBRTryo0.getWidth(), placeableMo6593measureBRTryo0.getHeight(), null, new Function1() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomSheetKt$BottomSheet$2.invoke$lambda$17$lambda$10$lambda$9$lambda$8(placeableMo6593measureBRTryo0, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$10$lambda$9$lambda$8(Placeable placeable, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.place$default(layout, placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset invoke$lambda$17$lambda$12$lambda$11(BottomSheetState bottomSheetState, MutableState mutableState, Density offset) {
        long jM8047constructorimpl;
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        if (Float.isNaN(bottomSheetState.getAnchoredDraggableState$core_release().getOffset())) {
            jM8047constructorimpl = IntOffset.m8047constructorimpl((((long) 0) << 32) | (((long) offset.mo749roundToPx0680j_4(BottomSheetKt.BottomSheet_bogVsAg$lambda$23(mutableState))) & BodyPartID.bodyIdMax));
        } else {
            jM8047constructorimpl = IntOffset.m8047constructorimpl((((long) 0) << 32) | (((long) ((int) bottomSheetState.getAnchoredDraggableState$core_release().requireOffset())) & BodyPartID.bodyIdMax));
        }
        return IntOffset.m8044boximpl(jM8047constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$14$lambda$13(CoroutineScope coroutineScope, BottomSheetState bottomSheetState, float f) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BottomSheetKt$BottomSheet$2$2$4$1$1(bottomSheetState, f, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        PaddingValues paddingValues;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        Modifier.Companion companionNestedScroll$default;
        Object objRememberedValue3;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1618377380, i2, -1, "com.composables.core.BottomSheet.<anonymous> (BottomSheet.kt:391)");
        }
        Modifier modifierMatchParentSize = BoxWithConstraints.matchParentSize(Modifier.INSTANCE);
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$density);
        final Density density = this.$density;
        final MutableState<Dp> mutableState = this.$containerHeight$delegate;
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function1() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BottomSheetKt$BottomSheet$2.invoke$lambda$2$lambda$1(density, mutableState, (IntSize) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierMatchParentSize, (Function1) objRememberedValue4);
        final BottomSheetState bottomSheetState = this.$state;
        final Density density2 = this.$density;
        final BottomSheetScope bottomSheetScope = this.$scope;
        Modifier modifier = this.$modifier;
        Shape shape = this.$shape;
        long j = this.$backgroundColor;
        PaddingValues paddingValues2 = this.$contentPadding;
        final MutableState<Dp> mutableState2 = this.$containerHeight$delegate;
        final CoroutineScope coroutineScope = this.$coroutineScope;
        long j2 = this.$contentColor;
        final Function3<BottomSheetScope, Composer, Integer, Unit> function3 = this.$content;
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierOnSizeChanged);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM4495constructorimpl2 = Updater.m4495constructorimpl(composer);
        Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM4495constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
            composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM4495constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
        }
        Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        Alignment topCenter = Alignment.INSTANCE.getTopCenter();
        Modifier.Companion companion = Modifier.INSTANCE;
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance3 = composer.changedInstance(bottomSheetState) | composer.changed(density2);
        Object objRememberedValue5 = composer.rememberedValue();
        if (!zChangedInstance3) {
            paddingValues = paddingValues2;
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            }
            composer.endReplaceGroup();
            Modifier modifierOnSizeChanged2 = OnRemeasuredModifierKt.onSizeChanged(companion, (Function1) objRememberedValue5);
            composer.startReplaceGroup(-1746271574);
            zChangedInstance = composer.changedInstance(bottomSheetState) | composer.changed(density2);
            objRememberedValue = composer.rememberedValue();
            if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function3() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return BottomSheetKt$BottomSheet$2.invoke$lambda$17$lambda$10$lambda$9(bottomSheetState, mutableState2, density2, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierLayout = LayoutModifierKt.layout(modifierOnSizeChanged2, (Function3) objRememberedValue);
            composer.startReplaceGroup(-1633490746);
            zChangedInstance2 = composer.changedInstance(bottomSheetState);
            objRememberedValue2 = composer.rememberedValue();
            if (!zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BottomSheetKt$BottomSheet$2.invoke$lambda$17$lambda$12$lambda$11(bottomSheetState, mutableState2, (Density) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            Modifier modifierOffset = OffsetKt.offset(modifierLayout, (Function1) objRememberedValue2);
            composer.startReplaceGroup(169163907);
            if (bottomSheetScope.getEnabled$core_release()) {
                companionNestedScroll$default = Modifier.INSTANCE;
            } else {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Object anchoredDraggableState$core_release = bottomSheetState.getAnchoredDraggableState$core_release();
                Orientation orientation = Orientation.Vertical;
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(anchoredDraggableState$core_release);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = BottomSheetKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(bottomSheetState.getAnchoredDraggableState$core_release(), Orientation.Vertical, new Function1() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BottomSheetKt$BottomSheet$2.invoke$lambda$17$lambda$14$lambda$13(coroutineScope, bottomSheetState, ((Float) obj).floatValue());
                        }
                    });
                    composer.updateRememberedValue(objRememberedValue6);
                }
                composer.endReplaceGroup();
                companionNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion2, (NestedScrollConnection) objRememberedValue6, null, 2, null);
            }
            composer.endReplaceGroup();
            Modifier modifierUnstyledAnchoredDraggable$default = AnchoredDraggableKt.unstyledAnchoredDraggable$default(modifierOffset.then(companionNestedScroll$default), (UnstyledAnchoredDraggableState) bottomSheetState.getAnchoredDraggableState$core_release(), Orientation.Vertical, !bottomSheetScope.getEnabled$core_release() && bottomSheetState.getDetents$core_release().size() > 1, (MutableInteractionSource) null, (OverscrollEffect) null, false, 56, (Object) null);
            Unit unit = Unit.INSTANCE;
            composer.startReplaceGroup(1849434622);
            objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = (PointerInputEventHandler) BottomSheetKt$BottomSheet$2$2$5$1.INSTANCE;
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            Modifier modifierPadding = PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(boxScopeInstance.align(SuspendingPointerInputFilterKt.pointerInput(modifierUnstyledAnchoredDraggable$default, unit, (PointerInputEventHandler) objRememberedValue3), Alignment.INSTANCE.getTopCenter()).then(modifier), shape), j, null, 2, null), paddingValues);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(topCenter, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierPadding);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.useNode();
            } else {
                composer.createNode(constructor2);
            }
            composerM4495constructorimpl = Updater.m4495constructorimpl(composer);
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j2)), ComposableLambdaKt.rememberComposableLambda(-143177048, true, new Function2<Composer, Integer, Unit>() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$2$6$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-143177048, i3, -1, "com.composables.core.BottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BottomSheet.kt:454)");
                    }
                    function3.invoke(bottomSheetScope, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                return;
            }
            ComposerKt.traceEventEnd();
            return;
        }
        paddingValues = paddingValues2;
        objRememberedValue5 = new Function1() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomSheetKt$BottomSheet$2.invoke$lambda$17$lambda$5$lambda$4(bottomSheetState, density2, mutableState2, (IntSize) obj);
            }
        };
        composer.updateRememberedValue(objRememberedValue5);
        composer.endReplaceGroup();
        Modifier modifierOnSizeChanged22 = OnRemeasuredModifierKt.onSizeChanged(companion, (Function1) objRememberedValue5);
        composer.startReplaceGroup(-1746271574);
        zChangedInstance = composer.changedInstance(bottomSheetState) | composer.changed(density2);
        objRememberedValue = composer.rememberedValue();
        if (!zChangedInstance) {
            objRememberedValue = new Function3() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BottomSheetKt$BottomSheet$2.invoke$lambda$17$lambda$10$lambda$9(bottomSheetState, mutableState2, density2, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierLayout2 = LayoutModifierKt.layout(modifierOnSizeChanged22, (Function3) objRememberedValue);
        composer.startReplaceGroup(-1633490746);
        zChangedInstance2 = composer.changedInstance(bottomSheetState);
        objRememberedValue2 = composer.rememberedValue();
        if (!zChangedInstance2) {
            objRememberedValue2 = new Function1() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BottomSheetKt$BottomSheet$2.invoke$lambda$17$lambda$12$lambda$11(bottomSheetState, mutableState2, (Density) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        Modifier modifierOffset2 = OffsetKt.offset(modifierLayout2, (Function1) objRememberedValue2);
        composer.startReplaceGroup(169163907);
        if (bottomSheetScope.getEnabled$core_release()) {
        }
        composer.endReplaceGroup();
        Modifier modifierUnstyledAnchoredDraggable$default2 = AnchoredDraggableKt.unstyledAnchoredDraggable$default(modifierOffset2.then(companionNestedScroll$default), (UnstyledAnchoredDraggableState) bottomSheetState.getAnchoredDraggableState$core_release(), Orientation.Vertical, !bottomSheetScope.getEnabled$core_release() && bottomSheetState.getDetents$core_release().size() > 1, (MutableInteractionSource) null, (OverscrollEffect) null, false, 56, (Object) null);
        Unit unit2 = Unit.INSTANCE;
        composer.startReplaceGroup(1849434622);
        objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
        }
        composer.endReplaceGroup();
        Modifier modifierPadding2 = PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(boxScopeInstance.align(SuspendingPointerInputFilterKt.pointerInput(modifierUnstyledAnchoredDraggable$default2, unit2, (PointerInputEventHandler) objRememberedValue3), Alignment.INSTANCE.getTopCenter()).then(modifier), shape), j, null, 2, null), paddingValues);
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(topCenter, false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap22 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier22 = ComposedModifierKt.materializeModifier(composer, modifierPadding2);
        Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
        }
        composerM4495constructorimpl = Updater.m4495constructorimpl(composer);
        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy22, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!composerM4495constructorimpl.getInserting()) {
            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance22 = BoxScopeInstance.INSTANCE;
        CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j2)), ComposableLambdaKt.rememberComposableLambda(-143177048, true, new Function2<Composer, Integer, Unit>() { // from class: com.composables.core.BottomSheetKt$BottomSheet$2$2$6$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                if ((i3 & 3) == 2 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-143177048, i3, -1, "com.composables.core.BottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BottomSheet.kt:454)");
                }
                function3.invoke(bottomSheetScope, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, ProvidedValue.$stable | 48);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
        }
    }
}
