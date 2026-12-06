package com.composeunstyled;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.exoplayer2.C;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: deprecated.RadioGroup.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001aG\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a¿\u0001\u0010\u0011\u001a\u00020\u0006*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b)\u0010*\u001aÏ\u0001\u0010\u0011\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00182\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\f2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b)\u0010-¨\u0006."}, d2 = {"rememberRadioGroupState", "Lcom/composeunstyled/RadioGroupState;", "initialValue", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lcom/composeunstyled/RadioGroupState;", "RadioGroup", "", "state", "contentDescription", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Lcom/composeunstyled/RadioGroupScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/composeunstyled/RadioGroupState;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Radio", "value", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "selectedColor", "enabled", "", "shape", "Landroidx/compose/ui/graphics/Shape;", ViewProps.BORDER_COLOR, ViewProps.BORDER_WIDTH, "Landroidx/compose/ui/unit/Dp;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indication", "Landroidx/compose/foundation/Indication;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "Landroidx/compose/foundation/layout/RowScope;", "Radio-bQLPMV8", "(Lcom/composeunstyled/RadioGroupScope;Ljava/lang/String;Landroidx/compose/ui/Modifier;JJJZLandroidx/compose/ui/graphics/Shape;JFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "selected", "onSelectedChange", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;JJJZLandroidx/compose/ui/graphics/Shape;JFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Deprecated_RadioGroupKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioGroup$lambda$7(RadioGroupState radioGroupState, String str, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        RadioGroup(radioGroupState, str, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Radio_bQLPMV8$lambda$10(RadioGroupScope radioGroupScope, String str, Modifier modifier, long j, long j2, long j3, boolean z, Shape shape, long j4, float f, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Indication indication, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        m9859RadiobQLPMV8(radioGroupScope, str, modifier, j, j2, j3, z, shape, j4, f, paddingValues, mutableInteractionSource, indication, horizontal, vertical, (Function3<? super RowScope, ? super Composer, ? super Integer, Unit>) function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Radio_bQLPMV8$lambda$15(boolean z, Function1 function1, Modifier modifier, long j, long j2, long j3, boolean z2, Shape shape, long j4, float f, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Indication indication, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        m9860RadiobQLPMV8(z, (Function1<? super Boolean, Unit>) function1, modifier, j, j2, j3, z2, shape, j4, f, paddingValues, mutableInteractionSource, indication, horizontal, vertical, (Function3<? super RowScope, ? super Composer, ? super Integer, Unit>) function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    @Deprecated(message = "Use the RadioGroup overload that takes the value directly instead")
    public static final RadioGroupState rememberRadioGroupState(String str, Composer composer, int i, int i2) {
        composer.startReplaceGroup(-1857092826);
        if ((i2 & 1) != 0) {
            str = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1857092826, i, -1, "com.composeunstyled.rememberRadioGroupState (deprecated.RadioGroup.kt:42)");
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new RadioGroupState(str);
            composer.updateRememberedValue(objRememberedValue);
        }
        RadioGroupState radioGroupState = (RadioGroupState) objRememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return radioGroupState;
    }

    @Deprecated(message = "Use the RadioGroup overload that takes the value directly instead")
    public static final void RadioGroup(final RadioGroupState state, final String str, Modifier modifier, final Function3<? super RadioGroupScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-110721589);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-110721589, i3, -1, "com.composeunstyled.RadioGroup (deprecated.RadioGroup.kt:95)");
            }
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager = (FocusManager) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new RadioGroupScope(state);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            RadioGroupScope radioGroupScope = (RadioGroupScope) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSelectableGroup = SelectableGroupKt.selectableGroup(modifier);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i3 & 112) == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Deprecated_RadioGroupKt.RadioGroup$lambda$3$lambda$2(str, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierSelectableGroup, false, (Function1) objRememberedValue2, 1, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(focusManager);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$RadioGroup$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                        return m9861invokeZmokQxo(keyEvent.m6310unboximpl());
                    }

                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    public final Boolean m9861invokeZmokQxo(android.view.KeyEvent it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        long jM6321getKeyZmokQxo = KeyEvent_androidKt.m6321getKeyZmokQxo(it);
                        boolean z2 = true;
                        if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6086getDirectionDownEK5gGoQ()) || Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6090getDirectionRightEK5gGoQ())) {
                            if (UtilsKt.m9925isKeyDownZmokQxo(it)) {
                                focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4819getNextdhqQ8s());
                            }
                        } else if (!Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6091getDirectionUpEK5gGoQ()) && !Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6089getDirectionLeftEK5gGoQ())) {
                            z2 = false;
                        } else if (UtilsKt.m9925isKeyDownZmokQxo(it)) {
                            focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4820getPreviousdhqQ8s());
                        }
                        return Boolean.valueOf(z2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(modifierSemantics$default, (Function1) objRememberedValue3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnKeyEvent);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-2072327938);
            content.invoke(radioGroupScope, composerStartRestartGroup, Integer.valueOf((i3 >> 6) & 112));
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Deprecated_RadioGroupKt.RadioGroup$lambda$7(state, str, modifier2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioGroup$lambda$3$lambda$2(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str != null) {
            SemanticsPropertiesKt.setContentDescription(semantics, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013c  */
    @Deprecated(message = "Replace with RadioButton")
    /* JADX INFO: renamed from: Radio-bQLPMV8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9859RadiobQLPMV8(final RadioGroupScope Radio, final String value, Modifier modifier, long j, long j2, long j3, boolean z, Shape shape, long j4, float f, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Indication indication, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        long j5;
        int i8;
        final boolean z2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Arrangement.Horizontal start;
        int i21;
        int i22;
        int i23;
        long jM5212getUnspecified0d7_KjU;
        Shape rectangleShape;
        long jM5212getUnspecified0d7_KjU2;
        float fM7945getUnspecifiedD9Ej5fM;
        MutableInteractionSource mutableInteractionSource2;
        Modifier modifier2;
        Indication indication2;
        Arrangement.Horizontal horizontal2;
        long j6;
        boolean z3;
        long j7;
        Modifier modifier3;
        Alignment.Vertical top;
        PaddingValues paddingValues2;
        Indication indication3;
        boolean z4;
        Object objRememberedValue;
        Composer composer2;
        final Modifier modifier4;
        final long j8;
        final long j9;
        final long j10;
        final Shape shape2;
        final long j11;
        final float f2;
        final PaddingValues paddingValues3;
        final MutableInteractionSource mutableInteractionSource3;
        final Indication indication4;
        final Arrangement.Horizontal horizontal3;
        final Alignment.Vertical vertical2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(Radio, "$this$Radio");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1015992040);
        if ((Integer.MIN_VALUE & i3) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(Radio) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 1) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(value) ? 32 : 16;
        }
        int i24 = i3 & 2;
        if (i24 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                i4 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
            }
            i6 = i3 & 8;
            if (i6 == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                i4 |= composerStartRestartGroup.changed(j2) ? 16384 : 8192;
            }
            i7 = i3 & 16;
            if (i7 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                j5 = j3;
            } else {
                j5 = j3;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i4 |= composerStartRestartGroup.changed(j5) ? 131072 : 65536;
                }
            }
            i8 = i3 & 32;
            if (i8 == 0) {
                i4 |= 1572864;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 1572864) == 0) {
                    i4 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
                }
            }
            i9 = i3 & 64;
            if (i9 == 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                i4 |= composerStartRestartGroup.changed(shape) ? 8388608 : 4194304;
            }
            i10 = i3 & 128;
            if (i10 == 0) {
                i4 |= 100663296;
            } else {
                if ((i & 100663296) == 0) {
                    i11 = i4 | (composerStartRestartGroup.changed(j4) ? 67108864 : 33554432);
                }
                i12 = i3 & 256;
                if (i12 != 0) {
                    i11 |= C.ENCODING_PCM_32BIT;
                    i13 = i12;
                } else if ((i & C.ENCODING_PCM_32BIT) == 0) {
                    i13 = i12;
                    i11 |= composerStartRestartGroup.changed(f) ? 536870912 : 268435456;
                } else {
                    i13 = i12;
                }
                i14 = i11;
                i15 = i3 & 512;
                if (i15 != 0) {
                    i17 = i2 | 6;
                    i16 = i15;
                } else if ((i2 & 6) == 0) {
                    i16 = i15;
                    i17 = i2 | (composerStartRestartGroup.changed(paddingValues) ? 4 : 2);
                } else {
                    i16 = i15;
                    i17 = i2;
                }
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i17 |= 48;
                } else {
                    if ((i2 & 48) == 0) {
                        i19 = i18;
                        i17 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 32 : 16;
                    }
                    if ((i2 & 384) == 0) {
                        i17 |= ((i3 & 2048) == 0 && composerStartRestartGroup.changed(indication)) ? 256 : 128;
                    }
                    int i25 = i17;
                    i20 = i3 & 4096;
                    if (i20 == 0) {
                        i25 |= 3072;
                    } else {
                        if ((i2 & 3072) == 0) {
                            start = horizontal;
                            i25 |= composerStartRestartGroup.changed(start) ? 2048 : 1024;
                        }
                        i21 = i3 & 8192;
                        if (i21 == 0) {
                            i22 = i25;
                            if ((i2 & 24576) == 0) {
                                i22 |= composerStartRestartGroup.changed(vertical) ? 16384 : 8192;
                            }
                            if ((i3 & 16384) == 0) {
                                i22 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i22 |= composerStartRestartGroup.changedInstance(content) ? 131072 : 65536;
                            }
                            i23 = i22;
                            if ((i14 & 306783379) == 306783378 || (74899 & i23) != 74898 || !composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    Modifier.Companion companion = i24 == 0 ? Modifier.INSTANCE : modifier;
                                    jM5212getUnspecified0d7_KjU = i5 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j;
                                    long jM5212getUnspecified0d7_KjU3 = i6 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j2;
                                    long jM5212getUnspecified0d7_KjU4 = i7 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j5;
                                    if (i8 != 0) {
                                        z2 = true;
                                    }
                                    rectangleShape = i9 == 0 ? RectangleShapeKt.getRectangleShape() : shape;
                                    jM5212getUnspecified0d7_KjU2 = i10 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j4;
                                    fM7945getUnspecifiedD9Ej5fM = i13 == 0 ? Dp.INSTANCE.m7945getUnspecifiedD9Ej5fM() : f;
                                    PaddingValues noPadding = i16 == 0 ? UtilsKt.getNoPadding() : paddingValues;
                                    mutableInteractionSource2 = i19 == 0 ? null : mutableInteractionSource;
                                    if ((i3 & 2048) == 0) {
                                        ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                        modifier2 = companion;
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = composerStartRestartGroup.consume(localIndication);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        indication2 = (Indication) objConsume;
                                        i23 &= -897;
                                    } else {
                                        modifier2 = companion;
                                        indication2 = indication;
                                    }
                                    if (i20 != 0) {
                                        start = Arrangement.INSTANCE.getStart();
                                    }
                                    if (i21 == 0) {
                                        long j12 = jM5212getUnspecified0d7_KjU3;
                                        horizontal2 = start;
                                        j6 = j12;
                                        z3 = z2;
                                        j7 = jM5212getUnspecified0d7_KjU4;
                                        top = Alignment.INSTANCE.getTop();
                                        paddingValues2 = noPadding;
                                        modifier3 = modifier2;
                                    } else {
                                        long j13 = jM5212getUnspecified0d7_KjU3;
                                        horizontal2 = start;
                                        j6 = j13;
                                        z3 = z2;
                                        j7 = jM5212getUnspecified0d7_KjU4;
                                        modifier3 = modifier2;
                                        top = vertical;
                                        paddingValues2 = noPadding;
                                    }
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 2048) != 0) {
                                        i23 &= -897;
                                    }
                                    long j14 = j5;
                                    z3 = z2;
                                    j7 = j14;
                                    modifier3 = modifier;
                                    jM5212getUnspecified0d7_KjU = j;
                                    rectangleShape = shape;
                                    jM5212getUnspecified0d7_KjU2 = j4;
                                    fM7945getUnspecifiedD9Ej5fM = f;
                                    paddingValues2 = paddingValues;
                                    mutableInteractionSource2 = mutableInteractionSource;
                                    indication2 = indication;
                                    top = vertical;
                                    horizontal2 = start;
                                    j6 = j2;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    indication3 = indication2;
                                } else {
                                    indication3 = indication2;
                                    ComposerKt.traceEventStart(1015992040, i14, i23, "com.composeunstyled.Radio (deprecated.RadioGroup.kt:169)");
                                }
                                boolean zAreEqual = Intrinsics.areEqual(Radio.getState().getSelectedOption(), value);
                                composerStartRestartGroup.startReplaceGroup(-1633490746);
                                z4 = ((i14 & 14) != 4) | ((i14 & 112) != 32);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Deprecated_RadioGroupKt.Radio_bQLPMV8$lambda$9$lambda$8(Radio, value, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                long j15 = jM5212getUnspecified0d7_KjU;
                                Indication indication5 = indication3;
                                MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                                composer2 = composerStartRestartGroup;
                                m9860RadiobQLPMV8(zAreEqual, (Function1<? super Boolean, Unit>) objRememberedValue, modifier3, j15, j6, j7, z3, rectangleShape, jM5212getUnspecified0d7_KjU2, fM7945getUnspecifiedD9Ej5fM, paddingValues2, mutableInteractionSource4, indication5, horizontal2, top, content, composer2, i14 & 2147483520, i23 & 524286, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier4 = modifier3;
                                j8 = j15;
                                j9 = j6;
                                j10 = j7;
                                z2 = z3;
                                shape2 = rectangleShape;
                                j11 = jM5212getUnspecified0d7_KjU2;
                                f2 = fM7945getUnspecifiedD9Ej5fM;
                                paddingValues3 = paddingValues2;
                                mutableInteractionSource3 = mutableInteractionSource4;
                                indication4 = indication5;
                                horizontal3 = horizontal2;
                                vertical2 = top;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                modifier4 = modifier;
                                j8 = j;
                                shape2 = shape;
                                f2 = f;
                                paddingValues3 = paddingValues;
                                mutableInteractionSource3 = mutableInteractionSource;
                                indication4 = indication;
                                vertical2 = vertical;
                                composer2 = composerStartRestartGroup;
                                horizontal3 = start;
                                j10 = j5;
                                j9 = j2;
                                j11 = j4;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return Deprecated_RadioGroupKt.Radio_bQLPMV8$lambda$10(Radio, value, modifier4, j8, j9, j10, z2, shape2, j11, f2, paddingValues3, mutableInteractionSource3, indication4, horizontal3, vertical2, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i22 = i25 | 24576;
                        if ((i3 & 16384) == 0) {
                        }
                        i23 = i22;
                        if ((i14 & 306783379) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i24 == 0) {
                                }
                                if (i5 == 0) {
                                }
                                if (i6 == 0) {
                                }
                                if (i7 == 0) {
                                }
                                if (i8 != 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i10 == 0) {
                                }
                                if (i13 == 0) {
                                }
                                if (i16 == 0) {
                                }
                                if (i19 == 0) {
                                }
                                if ((i3 & 2048) == 0) {
                                }
                                if (i20 != 0) {
                                }
                                if (i21 == 0) {
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                boolean zAreEqual2 = Intrinsics.areEqual(Radio.getState().getSelectedOption(), value);
                                composerStartRestartGroup.startReplaceGroup(-1633490746);
                                z4 = ((i14 & 14) != 4) | ((i14 & 112) != 32);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!z4) {
                                    objRememberedValue = new Function1() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Deprecated_RadioGroupKt.Radio_bQLPMV8$lambda$9$lambda$8(Radio, value, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    composerStartRestartGroup.endReplaceGroup();
                                    long j152 = jM5212getUnspecified0d7_KjU;
                                    Indication indication52 = indication3;
                                    MutableInteractionSource mutableInteractionSource42 = mutableInteractionSource2;
                                    composer2 = composerStartRestartGroup;
                                    m9860RadiobQLPMV8(zAreEqual2, (Function1<? super Boolean, Unit>) objRememberedValue, modifier3, j152, j6, j7, z3, rectangleShape, jM5212getUnspecified0d7_KjU2, fM7945getUnspecifiedD9Ej5fM, paddingValues2, mutableInteractionSource42, indication52, horizontal2, top, content, composer2, i14 & 2147483520, i23 & 524286, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    modifier4 = modifier3;
                                    j8 = j152;
                                    j9 = j6;
                                    j10 = j7;
                                    z2 = z3;
                                    shape2 = rectangleShape;
                                    j11 = jM5212getUnspecified0d7_KjU2;
                                    f2 = fM7945getUnspecifiedD9Ej5fM;
                                    paddingValues3 = paddingValues2;
                                    mutableInteractionSource3 = mutableInteractionSource42;
                                    indication4 = indication52;
                                    horizontal3 = horizontal2;
                                    vertical2 = top;
                                }
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    start = horizontal;
                    i21 = i3 & 8192;
                    if (i21 == 0) {
                    }
                    if ((i3 & 16384) == 0) {
                    }
                    i23 = i22;
                    if ((i14 & 306783379) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                i19 = i18;
                if ((i2 & 384) == 0) {
                }
                int i252 = i17;
                i20 = i3 & 4096;
                if (i20 == 0) {
                }
                start = horizontal;
                i21 = i3 & 8192;
                if (i21 == 0) {
                }
                if ((i3 & 16384) == 0) {
                }
                i23 = i22;
                if ((i14 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i11 = i4;
            i12 = i3 & 256;
            if (i12 != 0) {
            }
            i14 = i11;
            i15 = i3 & 512;
            if (i15 != 0) {
            }
            i18 = i3 & 1024;
            if (i18 != 0) {
            }
            i19 = i18;
            if ((i2 & 384) == 0) {
            }
            int i2522 = i17;
            i20 = i3 & 4096;
            if (i20 == 0) {
            }
            start = horizontal;
            i21 = i3 & 8192;
            if (i21 == 0) {
            }
            if ((i3 & 16384) == 0) {
            }
            i23 = i22;
            if ((i14 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i3 & 8;
        if (i6 == 0) {
        }
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        i8 = i3 & 32;
        if (i8 == 0) {
        }
        i9 = i3 & 64;
        if (i9 == 0) {
        }
        i10 = i3 & 128;
        if (i10 == 0) {
        }
        i11 = i4;
        i12 = i3 & 256;
        if (i12 != 0) {
        }
        i14 = i11;
        i15 = i3 & 512;
        if (i15 != 0) {
        }
        i18 = i3 & 1024;
        if (i18 != 0) {
        }
        i19 = i18;
        if ((i2 & 384) == 0) {
        }
        int i25222 = i17;
        i20 = i3 & 4096;
        if (i20 == 0) {
        }
        start = horizontal;
        i21 = i3 & 8192;
        if (i21 == 0) {
        }
        if ((i3 & 16384) == 0) {
        }
        i23 = i22;
        if ((i14 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Radio_bQLPMV8$lambda$9$lambda$8(RadioGroupScope radioGroupScope, String str, boolean z) {
        radioGroupScope.getState().setSelectedOption(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03e6 A[LOOP:0: B:237:0x03e0->B:239:0x03e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013b  */
    @Deprecated(message = "Replace with RadioButton")
    /* JADX INFO: renamed from: Radio-bQLPMV8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9860RadiobQLPMV8(final boolean z, final Function1<? super Boolean, Unit> onSelectedChange, Modifier modifier, long j, long j2, long j3, boolean z2, Shape shape, long j4, float f, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Indication indication, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        long jM5212getUnspecified0d7_KjU;
        int i6;
        long jM5212getUnspecified0d7_KjU2;
        int i7;
        int i8;
        long jM5212getUnspecified0d7_KjU3;
        int i9;
        boolean z3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        MutableInteractionSource mutableInteractionSource2;
        Shape shape2;
        Indication indication2;
        boolean z4;
        long j5;
        float f2;
        PaddingValues paddingValues2;
        Alignment.Vertical top;
        int i24;
        Indication indication3;
        Arrangement.Horizontal horizontal2;
        long j6;
        Shape shape3;
        Object objRememberedValue;
        List listCreateListBuilder;
        Iterator it;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Alignment.Vertical vertical2;
        final boolean z5;
        final long j7;
        Composer composer2;
        final Modifier modifier3;
        final Shape shape4;
        final long j8;
        final float f3;
        final PaddingValues paddingValues3;
        final long j9;
        final Arrangement.Horizontal horizontal3;
        final long j10;
        final Indication indication4;
        final MutableInteractionSource mutableInteractionSource3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onSelectedChange, "onSelectedChange");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(884515896);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onSelectedChange) ? 32 : 16;
        }
        int i25 = i3 & 4;
        if (i25 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
                jM5212getUnspecified0d7_KjU = j;
            } else {
                jM5212getUnspecified0d7_KjU = j;
                if ((i & 3072) == 0) {
                    i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 2048 : 1024;
                }
            }
            i6 = i3 & 16;
            if (i6 == 0) {
                i4 |= 24576;
                jM5212getUnspecified0d7_KjU2 = j2;
            } else {
                jM5212getUnspecified0d7_KjU2 = j2;
                if ((i & 24576) == 0) {
                    i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU2) ? 16384 : 8192;
                }
            }
            i7 = i3 & 32;
            if (i7 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i8 = i25;
                    jM5212getUnspecified0d7_KjU3 = j3;
                    i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU3) ? 131072 : 65536;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i & 1572864) == 0) {
                        i4 |= composerStartRestartGroup.changed(z3) ? 1048576 : 524288;
                    }
                }
                i10 = i3 & 128;
                if (i10 != 0) {
                    i4 |= 12582912;
                } else {
                    if ((i & 12582912) == 0) {
                        i11 = i10;
                        i4 |= composerStartRestartGroup.changed(shape) ? 8388608 : 4194304;
                    }
                    i12 = i3 & 256;
                    if (i12 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i13 = i12;
                            i4 |= composerStartRestartGroup.changed(j4) ? 67108864 : 33554432;
                        }
                        i14 = i3 & 512;
                        if (i14 != 0) {
                            i4 |= C.ENCODING_PCM_32BIT;
                        } else {
                            if ((805306368 & i) == 0) {
                                i4 |= composerStartRestartGroup.changed(f) ? 536870912 : 268435456;
                            }
                            i15 = i3 & 1024;
                            if (i15 == 0) {
                                i17 = i2 | 6;
                                i16 = i15;
                            } else if ((i2 & 6) == 0) {
                                i16 = i15;
                                i17 = i2 | (composerStartRestartGroup.changed(paddingValues) ? 4 : 2);
                            } else {
                                i16 = i15;
                                i17 = i2;
                            }
                            i18 = i3 & 2048;
                            if (i18 == 0) {
                                i17 |= 48;
                            } else {
                                if ((i2 & 48) == 0) {
                                    i19 = i18;
                                    i17 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 32 : 16;
                                }
                                if ((i2 & 384) == 0) {
                                    i17 |= ((i3 & 4096) == 0 && composerStartRestartGroup.changed(indication)) ? 256 : 128;
                                }
                                int i26 = i17;
                                i20 = i3 & 8192;
                                if (i20 != 0) {
                                    i21 = i26 | 3072;
                                } else if ((i2 & 3072) == 0) {
                                    i21 = i26 | (composerStartRestartGroup.changed(horizontal) ? 2048 : 1024);
                                } else {
                                    i21 = i26;
                                }
                                i22 = i3 & 16384;
                                if (i22 == 0) {
                                    i23 = i21;
                                    if ((i2 & 24576) == 0) {
                                        i23 |= composerStartRestartGroup.changed(vertical) ? 16384 : 8192;
                                    }
                                    if ((i3 & 32768) == 0) {
                                        i23 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                    } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                        i23 |= composerStartRestartGroup.changedInstance(content) ? 131072 : 65536;
                                    }
                                    int i27 = i23;
                                    if ((i4 & 306783379) == 306783378 || (74899 & i27) != 74898 || !composerStartRestartGroup.getSkipping()) {
                                        composerStartRestartGroup.startDefaults();
                                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                            if (i8 != 0) {
                                                modifier2 = Modifier.INSTANCE;
                                            }
                                            if (i5 != 0) {
                                                jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                            }
                                            if (i6 != 0) {
                                                jM5212getUnspecified0d7_KjU2 = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                            }
                                            if (i7 != 0) {
                                                jM5212getUnspecified0d7_KjU3 = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                            }
                                            if (i9 != 0) {
                                                z3 = true;
                                            }
                                            Shape rectangleShape = i11 == 0 ? RectangleShapeKt.getRectangleShape() : shape;
                                            long jM5212getUnspecified0d7_KjU4 = i13 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j4;
                                            float fM7945getUnspecifiedD9Ej5fM = i14 == 0 ? Dp.INSTANCE.m7945getUnspecifiedD9Ej5fM() : f;
                                            PaddingValues noPadding = i16 == 0 ? UtilsKt.getNoPadding() : paddingValues;
                                            mutableInteractionSource2 = i19 == 0 ? null : mutableInteractionSource;
                                            if ((i3 & 4096) == 0) {
                                                ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                                shape2 = rectangleShape;
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                                Object objConsume = composerStartRestartGroup.consume(localIndication);
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                indication2 = (Indication) objConsume;
                                                i27 &= -897;
                                            } else {
                                                shape2 = rectangleShape;
                                                indication2 = indication;
                                            }
                                            Arrangement.Horizontal start = i20 == 0 ? Arrangement.INSTANCE.getStart() : horizontal;
                                            if (i22 == 0) {
                                                z4 = z3;
                                                j5 = jM5212getUnspecified0d7_KjU3;
                                                paddingValues2 = noPadding;
                                                i24 = i27;
                                                horizontal2 = start;
                                                top = Alignment.INSTANCE.getTop();
                                                f2 = fM7945getUnspecifiedD9Ej5fM;
                                                shape3 = shape2;
                                                indication3 = indication2;
                                                j6 = jM5212getUnspecified0d7_KjU4;
                                            } else {
                                                z4 = z3;
                                                j5 = jM5212getUnspecified0d7_KjU3;
                                                f2 = fM7945getUnspecifiedD9Ej5fM;
                                                paddingValues2 = noPadding;
                                                top = vertical;
                                                i24 = i27;
                                                indication3 = indication2;
                                                horizontal2 = start;
                                                j6 = jM5212getUnspecified0d7_KjU4;
                                                shape3 = shape2;
                                            }
                                        } else {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            if ((i3 & 4096) != 0) {
                                                i27 &= -897;
                                            }
                                            int i28 = i27;
                                            shape3 = shape;
                                            j5 = jM5212getUnspecified0d7_KjU3;
                                            i24 = i28;
                                            j6 = j4;
                                            f2 = f;
                                            paddingValues2 = paddingValues;
                                            mutableInteractionSource2 = mutableInteractionSource;
                                            indication3 = indication;
                                            top = vertical;
                                            z4 = z3;
                                            horizontal2 = horizontal;
                                        }
                                        composerStartRestartGroup.endDefaults();
                                        long j11 = jM5212getUnspecified0d7_KjU;
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(884515896, i4, i24, "com.composeunstyled.Radio (deprecated.RadioGroup.kt:233)");
                                        }
                                        composerStartRestartGroup.startReplaceGroup(1849434622);
                                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = new Function1() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$$ExternalSyntheticLambda2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Deprecated_RadioGroupKt.Radio_bQLPMV8$lambda$12$lambda$11((SemanticsPropertyReceiver) obj);
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierSemantics = SemanticsModifierKt.semantics(modifier2, true, (Function1) objRememberedValue);
                                        listCreateListBuilder = CollectionsKt.createListBuilder();
                                        boolean z6 = z4;
                                        listCreateListBuilder.add(ToggleableKt.m1502toggleableO2vRcR0(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, shape3), j11, null, 2, null), z, mutableInteractionSource2, indication3, z6, Role.m7093boximpl(Role.INSTANCE.m7105getRadioButtono7Vup1c()), onSelectedChange));
                                        if (Dp.m7924compareTo0680j_4(f2, Dp.m7925constructorimpl(0)) > 0 && j6 != 16) {
                                            listCreateListBuilder.add(BorderKt.m605borderxT4_qwU(Modifier.INSTANCE, f2, j6, shape3));
                                        }
                                        listCreateListBuilder.add(PaddingKt.padding(Modifier.INSTANCE, paddingValues2));
                                        List listBuild = CollectionsKt.build(listCreateListBuilder);
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        Shape shape5 = shape3;
                                        Intrinsics.checkNotNull(companion, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                        Modifier.Companion companionThen = companion;
                                        it = listBuild.iterator();
                                        while (it.hasNext()) {
                                            companionThen = companionThen.then((Modifier) it.next());
                                        }
                                        Modifier modifierThen = modifierSemantics.then(companionThen);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal2, top, composerStartRestartGroup, (((i24 >> 6) & 1008) >> 3) & 126);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                        long j12 = j6;
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composerStartRestartGroup.startReusableNode();
                                        if (!composerStartRestartGroup.getInserting()) {
                                            composerStartRestartGroup.createNode(constructor);
                                        } else {
                                            composerStartRestartGroup.useNode();
                                        }
                                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                                        final RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                        CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(!z ? jM5212getUnspecified0d7_KjU2 : j5)), ComposableLambdaKt.rememberComposableLambda(1827520404, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$Radio$5$1
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                invoke(composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer3, int i29) {
                                                if ((i29 & 3) == 2 && composer3.getSkipping()) {
                                                    composer3.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1827520404, i29, -1, "com.composeunstyled.Radio.<anonymous>.<anonymous> (deprecated.RadioGroup.kt:257)");
                                                }
                                                content.invoke(rowScopeInstance, composer3, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        composerStartRestartGroup.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        vertical2 = top;
                                        z5 = z6;
                                        j7 = j12;
                                        composer2 = composerStartRestartGroup;
                                        modifier3 = modifier2;
                                        shape4 = shape5;
                                        j8 = j5;
                                        long j13 = jM5212getUnspecified0d7_KjU2;
                                        f3 = f2;
                                        paddingValues3 = paddingValues2;
                                        j9 = j11;
                                        horizontal3 = horizontal2;
                                        j10 = j13;
                                        indication4 = indication3;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                    } else {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        mutableInteractionSource3 = mutableInteractionSource;
                                        indication4 = indication;
                                        horizontal3 = horizontal;
                                        vertical2 = vertical;
                                        composer2 = composerStartRestartGroup;
                                        modifier3 = modifier2;
                                        j8 = jM5212getUnspecified0d7_KjU3;
                                        j9 = jM5212getUnspecified0d7_KjU;
                                        shape4 = shape;
                                        j7 = j4;
                                        z5 = z3;
                                        j10 = jM5212getUnspecified0d7_KjU2;
                                        f3 = f;
                                        paddingValues3 = paddingValues;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return Deprecated_RadioGroupKt.Radio_bQLPMV8$lambda$15(z, onSelectedChange, modifier3, j9, j10, j8, z5, shape4, j7, f3, paddingValues3, mutableInteractionSource3, indication4, horizontal3, vertical2, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i23 = i21 | 24576;
                                if ((i3 & 32768) == 0) {
                                }
                                int i272 = i23;
                                if ((i4 & 306783379) == 306783378) {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i & 1) != 0) {
                                        if (i8 != 0) {
                                        }
                                        if (i5 != 0) {
                                        }
                                        if (i6 != 0) {
                                        }
                                        if (i7 != 0) {
                                        }
                                        if (i9 != 0) {
                                        }
                                        if (i11 == 0) {
                                        }
                                        if (i13 == 0) {
                                        }
                                        if (i14 == 0) {
                                        }
                                        if (i16 == 0) {
                                        }
                                        if (i19 == 0) {
                                        }
                                        if ((i3 & 4096) == 0) {
                                        }
                                        if (i20 == 0) {
                                        }
                                        if (i22 == 0) {
                                        }
                                        composerStartRestartGroup.endDefaults();
                                        long j112 = jM5212getUnspecified0d7_KjU;
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        composerStartRestartGroup.startReplaceGroup(1849434622);
                                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierSemantics2 = SemanticsModifierKt.semantics(modifier2, true, (Function1) objRememberedValue);
                                        listCreateListBuilder = CollectionsKt.createListBuilder();
                                        boolean z62 = z4;
                                        listCreateListBuilder.add(ToggleableKt.m1502toggleableO2vRcR0(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, shape3), j112, null, 2, null), z, mutableInteractionSource2, indication3, z62, Role.m7093boximpl(Role.INSTANCE.m7105getRadioButtono7Vup1c()), onSelectedChange));
                                        if (Dp.m7924compareTo0680j_4(f2, Dp.m7925constructorimpl(0)) > 0) {
                                            listCreateListBuilder.add(BorderKt.m605borderxT4_qwU(Modifier.INSTANCE, f2, j6, shape3));
                                        }
                                        listCreateListBuilder.add(PaddingKt.padding(Modifier.INSTANCE, paddingValues2));
                                        List listBuild2 = CollectionsKt.build(listCreateListBuilder);
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Shape shape52 = shape3;
                                        Intrinsics.checkNotNull(companion2, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                        Modifier.Companion companionThen2 = companion2;
                                        it = listBuild2.iterator();
                                        while (it.hasNext()) {
                                        }
                                        Modifier modifierThen2 = modifierSemantics2.then(companionThen2);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal2, top, composerStartRestartGroup, (((i24 >> 6) & 1008) >> 3) & 126);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen2);
                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        long j122 = j6;
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                        }
                                        composerStartRestartGroup.startReusableNode();
                                        if (!composerStartRestartGroup.getInserting()) {
                                        }
                                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!composerM4495constructorimpl.getInserting()) {
                                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                                            final RowScope rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(!z ? jM5212getUnspecified0d7_KjU2 : j5)), ComposableLambdaKt.rememberComposableLambda(1827520404, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.Deprecated_RadioGroupKt$Radio$5$1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                    invoke(composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer3, int i29) {
                                                    if ((i29 & 3) == 2 && composer3.getSkipping()) {
                                                        composer3.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1827520404, i29, -1, "com.composeunstyled.Radio.<anonymous>.<anonymous> (deprecated.RadioGroup.kt:257)");
                                                    }
                                                    content.invoke(rowScopeInstance2, composer3, 0);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            composerStartRestartGroup.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            if (ComposerKt.isTraceInProgress()) {
                                            }
                                            vertical2 = top;
                                            z5 = z62;
                                            j7 = j122;
                                            composer2 = composerStartRestartGroup;
                                            modifier3 = modifier2;
                                            shape4 = shape52;
                                            j8 = j5;
                                            long j132 = jM5212getUnspecified0d7_KjU2;
                                            f3 = f2;
                                            paddingValues3 = paddingValues2;
                                            j9 = j112;
                                            horizontal3 = horizontal2;
                                            j10 = j132;
                                            indication4 = indication3;
                                            mutableInteractionSource3 = mutableInteractionSource2;
                                        }
                                    }
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                }
                            }
                            i19 = i18;
                            if ((i2 & 384) == 0) {
                            }
                            int i262 = i17;
                            i20 = i3 & 8192;
                            if (i20 != 0) {
                            }
                            i22 = i3 & 16384;
                            if (i22 == 0) {
                            }
                            if ((i3 & 32768) == 0) {
                            }
                            int i2722 = i23;
                            if ((i4 & 306783379) == 306783378) {
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                            }
                        }
                        i15 = i3 & 1024;
                        if (i15 == 0) {
                        }
                        i18 = i3 & 2048;
                        if (i18 == 0) {
                        }
                        i19 = i18;
                        if ((i2 & 384) == 0) {
                        }
                        int i2622 = i17;
                        i20 = i3 & 8192;
                        if (i20 != 0) {
                        }
                        i22 = i3 & 16384;
                        if (i22 == 0) {
                        }
                        if ((i3 & 32768) == 0) {
                        }
                        int i27222 = i23;
                        if ((i4 & 306783379) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i13 = i12;
                    i14 = i3 & 512;
                    if (i14 != 0) {
                    }
                    i15 = i3 & 1024;
                    if (i15 == 0) {
                    }
                    i18 = i3 & 2048;
                    if (i18 == 0) {
                    }
                    i19 = i18;
                    if ((i2 & 384) == 0) {
                    }
                    int i26222 = i17;
                    i20 = i3 & 8192;
                    if (i20 != 0) {
                    }
                    i22 = i3 & 16384;
                    if (i22 == 0) {
                    }
                    if ((i3 & 32768) == 0) {
                    }
                    int i272222 = i23;
                    if ((i4 & 306783379) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                i11 = i10;
                i12 = i3 & 256;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i3 & 512;
                if (i14 != 0) {
                }
                i15 = i3 & 1024;
                if (i15 == 0) {
                }
                i18 = i3 & 2048;
                if (i18 == 0) {
                }
                i19 = i18;
                if ((i2 & 384) == 0) {
                }
                int i262222 = i17;
                i20 = i3 & 8192;
                if (i20 != 0) {
                }
                i22 = i3 & 16384;
                if (i22 == 0) {
                }
                if ((i3 & 32768) == 0) {
                }
                int i2722222 = i23;
                if ((i4 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i8 = i25;
            jM5212getUnspecified0d7_KjU3 = j3;
            i9 = i3 & 64;
            if (i9 != 0) {
            }
            i10 = i3 & 128;
            if (i10 != 0) {
            }
            i11 = i10;
            i12 = i3 & 256;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i3 & 512;
            if (i14 != 0) {
            }
            i15 = i3 & 1024;
            if (i15 == 0) {
            }
            i18 = i3 & 2048;
            if (i18 == 0) {
            }
            i19 = i18;
            if ((i2 & 384) == 0) {
            }
            int i2622222 = i17;
            i20 = i3 & 8192;
            if (i20 != 0) {
            }
            i22 = i3 & 16384;
            if (i22 == 0) {
            }
            if ((i3 & 32768) == 0) {
            }
            int i27222222 = i23;
            if ((i4 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i25;
        jM5212getUnspecified0d7_KjU3 = j3;
        i9 = i3 & 64;
        if (i9 != 0) {
        }
        i10 = i3 & 128;
        if (i10 != 0) {
        }
        i11 = i10;
        i12 = i3 & 256;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i3 & 512;
        if (i14 != 0) {
        }
        i15 = i3 & 1024;
        if (i15 == 0) {
        }
        i18 = i3 & 2048;
        if (i18 == 0) {
        }
        i19 = i18;
        if ((i2 & 384) == 0) {
        }
        int i26222222 = i17;
        i20 = i3 & 8192;
        if (i20 != 0) {
        }
        i22 = i3 & 16384;
        if (i22 == 0) {
        }
        if ((i3 & 32768) == 0) {
        }
        int i272222222 = i23;
        if ((i4 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Radio_bQLPMV8$lambda$12$lambda$11(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }
}
