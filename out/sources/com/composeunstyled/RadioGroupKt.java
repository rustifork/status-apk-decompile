package com.composeunstyled;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.runtime.EffectsKt;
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
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadioGroup.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a]\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a§\u0001\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b%\u0010&\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"LocalInnerRadioGroupState", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/composeunstyled/InnerRadioGroupState;", "RadioGroup", "", "value", "", "onValueChange", "Lkotlin/Function1;", "contentDescription", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "RadioButton", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "selectedColor", "enabled", "", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indication", "Landroidx/compose/foundation/Indication;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "Landroidx/compose/foundation/layout/RowScope;", "RadioButton-Pjqhl4k", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJJZLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RadioGroupKt {
    private static final ProvidableCompositionLocal<InnerRadioGroupState> LocalInnerRadioGroupState = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RadioGroupKt.LocalInnerRadioGroupState$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioButton_Pjqhl4k$lambda$14(String str, Modifier modifier, Shape shape, long j, long j2, long j3, boolean z, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Indication indication, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        m9892RadioButtonPjqhl4k(str, modifier, shape, j, j2, j3, z, paddingValues, mutableInteractionSource, indication, horizontal, vertical, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioGroup$lambda$8(String str, Function1 function1, String str2, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        RadioGroup(str, function1, str2, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InnerRadioGroupState LocalInnerRadioGroupState$lambda$0() {
        return new InnerRadioGroupState();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RadioGroup(final String str, final Function1<? super String, Unit> onValueChange, final String str2, Modifier modifier, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier.Companion companion;
        final FocusManager focusManager;
        Object objRememberedValue;
        final InnerRadioGroupState innerRadioGroupState;
        boolean z;
        Object objRememberedValue2;
        boolean z2;
        Object objRememberedValue3;
        boolean zChangedInstance;
        Object objRememberedValue4;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-659283555);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i2 & 16) == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
            }
            if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                companion = i4 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-659283555, i3, -1, "com.composeunstyled.RadioGroup (RadioGroup.kt:34)");
                }
                ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localFocusManager);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new InnerRadioGroupState();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                innerRadioGroupState = (InnerRadioGroupState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                z = ((i3 & 14) != 4) | ((i3 & 112) != 32);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RadioGroupKt.RadioGroup$lambda$3$lambda$2(innerRadioGroupState, str, onValueChange);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.SideEffect((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                Modifier modifierSelectableGroup = SelectableGroupKt.selectableGroup(companion);
                composerStartRestartGroup.startReplaceGroup(5004770);
                z2 = (i3 & 896) != 256;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RadioGroupKt.RadioGroup$lambda$5$lambda$4(str2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierSelectableGroup, false, (Function1) objRememberedValue3, 1, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance = composerStartRestartGroup.changedInstance(focusManager);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.RadioGroupKt$RadioGroup$3$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                            return m9893invokeZmokQxo(keyEvent.m6310unboximpl());
                        }

                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                        public final Boolean m9893invokeZmokQxo(android.view.KeyEvent event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            long jM6321getKeyZmokQxo = KeyEvent_androidKt.m6321getKeyZmokQxo(event);
                            boolean z3 = true;
                            if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6086getDirectionDownEK5gGoQ()) || Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6090getDirectionRightEK5gGoQ())) {
                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                    focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4819getNextdhqQ8s());
                                }
                            } else if (!Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6091getDirectionUpEK5gGoQ()) && !Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6089getDirectionLeftEK5gGoQ())) {
                                z3 = false;
                            } else if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4820getPreviousdhqQ8s());
                            }
                            return Boolean.valueOf(z3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(modifierSemantics$default, (Function1) objRememberedValue4);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnKeyEvent);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                CompositionLocalKt.CompositionLocalProvider(LocalInnerRadioGroupState.provides(innerRadioGroupState), ComposableLambdaKt.rememberComposableLambda(-473005, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.RadioGroupKt$RadioGroup$4$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i5) {
                        if ((i5 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-473005, i5, -1, "com.composeunstyled.RadioGroup.<anonymous>.<anonymous> (RadioGroup.kt:72)");
                        }
                        content.invoke(columnScopeInstance, composer2, 0);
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
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                companion = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                final Modifier modifier3 = companion;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadioGroupKt.RadioGroup$lambda$8(str, onValueChange, str2, modifier3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i2 & 16) == 0) {
        }
        if ((i3 & 9363) == 9362) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            focusManager = (FocusManager) objConsume2;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            innerRadioGroupState = (InnerRadioGroupState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            z = ((i3 & 14) != 4) | ((i3 & 112) != 32);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue2 = new Function0() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadioGroupKt.RadioGroup$lambda$3$lambda$2(innerRadioGroupState, str, onValueChange);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.SideEffect((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                Modifier modifierSelectableGroup2 = SelectableGroupKt.selectableGroup(companion);
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i3 & 896) != 256) {
                }
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    objRememberedValue3 = new Function1() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RadioGroupKt.RadioGroup$lambda$5$lambda$4(str2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierSelectableGroup2, false, (Function1) objRememberedValue3, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance = composerStartRestartGroup.changedInstance(focusManager);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        objRememberedValue4 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.RadioGroupKt$RadioGroup$3$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                return m9893invokeZmokQxo(keyEvent.m6310unboximpl());
                            }

                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                            public final Boolean m9893invokeZmokQxo(android.view.KeyEvent event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                long jM6321getKeyZmokQxo = KeyEvent_androidKt.m6321getKeyZmokQxo(event);
                                boolean z3 = true;
                                if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6086getDirectionDownEK5gGoQ()) || Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6090getDirectionRightEK5gGoQ())) {
                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                        focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4819getNextdhqQ8s());
                                    }
                                } else if (!Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6091getDirectionUpEK5gGoQ()) && !Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6089getDirectionLeftEK5gGoQ())) {
                                    z3 = false;
                                } else if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                    focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4820getPreviousdhqQ8s());
                                }
                                return Boolean.valueOf(z3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierOnKeyEvent2 = KeyInputModifierKt.onKeyEvent(modifierSemantics$default2, (Function1) objRememberedValue4);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnKeyEvent2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (!composerStartRestartGroup.getInserting()) {
                        }
                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4495constructorimpl.getInserting()) {
                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                            final ColumnScope columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            CompositionLocalKt.CompositionLocalProvider(LocalInnerRadioGroupState.provides(innerRadioGroupState), ComposableLambdaKt.rememberComposableLambda(-473005, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.RadioGroupKt$RadioGroup$4$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                    invoke(composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i5) {
                                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-473005, i5, -1, "com.composeunstyled.RadioGroup.<anonymous>.<anonymous> (RadioGroup.kt:72)");
                                    }
                                    content.invoke(columnScopeInstance2, composer2, 0);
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
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioGroup$lambda$3$lambda$2(InnerRadioGroupState innerRadioGroupState, String str, Function1 function1) {
        innerRadioGroupState.setValue(str);
        innerRadioGroupState.setOnValueChange(function1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioGroup$lambda$5$lambda$4(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str != null) {
            SemanticsPropertiesKt.setContentDescription(semantics, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012e  */
    /* JADX INFO: renamed from: RadioButton-Pjqhl4k, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9892RadioButtonPjqhl4k(final String value, Modifier modifier, Shape shape, long j, long j2, long j3, boolean z, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Indication indication, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        Shape rectangleShape;
        int i6;
        int i7;
        int i8;
        long jM5212getUnspecified0d7_KjU;
        int i9;
        long jM5212getUnspecified0d7_KjU2;
        int i10;
        boolean z2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long jM5212getUnspecified0d7_KjU3;
        PaddingValues noPadding;
        MutableInteractionSource mutableInteractionSource2;
        Modifier modifier2;
        Indication indication2;
        Indication indication3;
        Arrangement.Horizontal horizontal2;
        int i19;
        Modifier modifier3;
        Alignment.Vertical top;
        final InnerRadioGroupState innerRadioGroupState;
        Object objRememberedValue;
        boolean zChanged;
        Object objRememberedValue2;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final Shape shape2;
        final long j4;
        final boolean z3;
        final PaddingValues paddingValues2;
        final MutableInteractionSource mutableInteractionSource3;
        final Arrangement.Horizontal horizontal3;
        final long j5;
        final Modifier modifier4;
        final Indication indication4;
        final Alignment.Vertical vertical2;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1582684592);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(value) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i20 = i3 & 2;
        if (i20 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i & 384) == 0) {
                    rectangleShape = shape;
                    i4 |= composerStartRestartGroup.changed(rectangleShape) ? 256 : 128;
                }
                i6 = i3 & 8;
                if (i6 != 0) {
                    i4 |= 3072;
                } else if ((i & 3072) == 0) {
                    i4 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    i4 |= 24576;
                    i8 = i20;
                    jM5212getUnspecified0d7_KjU = j2;
                } else {
                    i8 = i20;
                    jM5212getUnspecified0d7_KjU = j2;
                    if ((i & 24576) == 0) {
                        i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 16384 : 8192;
                    }
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    jM5212getUnspecified0d7_KjU2 = j3;
                } else {
                    jM5212getUnspecified0d7_KjU2 = j3;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU2) ? 131072 : 65536;
                    }
                }
                i10 = i3 & 64;
                if (i10 != 0) {
                    i4 |= 1572864;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i & 1572864) == 0) {
                        i4 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    i4 |= composerStartRestartGroup.changed(paddingValues) ? 8388608 : 4194304;
                }
                i12 = i3 & 256;
                if (i12 == 0) {
                    if ((i & 100663296) == 0) {
                        i13 = i12;
                        i4 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 67108864 : 33554432;
                    }
                    if ((i & C.ENCODING_PCM_32BIT) == 0) {
                        i4 |= ((i3 & 512) == 0 && composerStartRestartGroup.changed(indication)) ? 536870912 : 268435456;
                    }
                    i14 = i3 & 1024;
                    if (i14 == 0) {
                        i16 = i2 | 6;
                        i15 = i14;
                    } else if ((i2 & 6) == 0) {
                        i15 = i14;
                        i16 = i2 | (composerStartRestartGroup.changed(horizontal) ? 4 : 2);
                    } else {
                        i15 = i14;
                        i16 = i2;
                    }
                    i17 = i3 & 2048;
                    if (i17 == 0) {
                        i16 |= 48;
                        i18 = i17;
                    } else if ((i2 & 48) == 0) {
                        i18 = i17;
                        i16 |= composerStartRestartGroup.changed(vertical) ? 32 : 16;
                    } else {
                        i18 = i17;
                    }
                    int i21 = i16;
                    if ((i3 & 4096) == 0) {
                        i21 |= 384;
                    } else if ((i2 & 384) == 0) {
                        i21 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
                    }
                    if ((306783379 & i4) == 306783378 || (i21 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            Modifier.Companion companion = i8 == 0 ? Modifier.INSTANCE : modifier;
                            if (i5 != 0) {
                                rectangleShape = RectangleShapeKt.getRectangleShape();
                            }
                            jM5212getUnspecified0d7_KjU3 = i6 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j;
                            if (i7 != 0) {
                                jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                            }
                            if (i9 != 0) {
                                jM5212getUnspecified0d7_KjU2 = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                            }
                            if (i10 != 0) {
                                z2 = true;
                            }
                            noPadding = i11 == 0 ? UtilsKt.getNoPadding() : paddingValues;
                            mutableInteractionSource2 = i13 == 0 ? null : mutableInteractionSource;
                            if ((i3 & 512) == 0) {
                                ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                modifier2 = companion;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume = composerStartRestartGroup.consume(localIndication);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                indication2 = (Indication) objConsume;
                                i4 &= -1879048193;
                            } else {
                                modifier2 = companion;
                                indication2 = indication;
                            }
                            Arrangement.Horizontal start = i15 == 0 ? Arrangement.INSTANCE.getStart() : horizontal;
                            if (i18 == 0) {
                                horizontal2 = start;
                                i19 = i4;
                                top = Alignment.INSTANCE.getTop();
                                indication3 = indication2;
                                modifier3 = modifier2;
                                composerStartRestartGroup.endDefaults();
                                long j7 = jM5212getUnspecified0d7_KjU;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1582684592, i19, i21, "com.composeunstyled.RadioButton (RadioGroup.kt:97)");
                                }
                                ProvidableCompositionLocal<InnerRadioGroupState> providableCompositionLocal = LocalInnerRadioGroupState;
                                int i22 = i21;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                innerRadioGroupState = (InnerRadioGroupState) objConsume2;
                                boolean zAreEqual = Intrinsics.areEqual(innerRadioGroupState.getValue(), value);
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                int i23 = i19;
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return RadioGroupKt.RadioButton_Pjqhl4k$lambda$10$lambda$9((SemanticsPropertyReceiver) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                Modifier modifierM593backgroundbw27NRU$default = BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(SemanticsModifierKt.semantics(modifier3, true, (Function1) objRememberedValue), rectangleShape), jM5212getUnspecified0d7_KjU3, null, 2, null);
                                Role roleM7093boximpl = Role.m7093boximpl(Role.INSTANCE.m7105getRadioButtono7Vup1c());
                                Modifier modifier5 = modifier3;
                                composerStartRestartGroup.startReplaceGroup(-1633490746);
                                zChanged = composerStartRestartGroup.changed(innerRadioGroupState) | ((i23 & 14) != 4);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function1() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return RadioGroupKt.RadioButton_Pjqhl4k$lambda$12$lambda$11(innerRadioGroupState, value, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                Indication indication5 = indication3;
                                Modifier modifierPadding = PaddingKt.padding(ToggleableKt.m1502toggleableO2vRcR0(modifierM593backgroundbw27NRU$default, zAreEqual, mutableInteractionSource2, indication5, z2, roleM7093boximpl, (Function1) objRememberedValue2), noPadding);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal2, top, composerStartRestartGroup, (((i22 << 3) & 1008) >> 3) & 126);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                Arrangement.Horizontal horizontal4 = horizontal2;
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
                                CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(!zAreEqual ? j7 : jM5212getUnspecified0d7_KjU2)), ComposableLambdaKt.rememberComposableLambda(-1405461644, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.RadioGroupKt$RadioButton$3$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i24) {
                                        if ((i24 & 3) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1405461644, i24, -1, "com.composeunstyled.RadioButton.<anonymous>.<anonymous> (RadioGroup.kt:123)");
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
                                composer2 = composerStartRestartGroup;
                                shape2 = rectangleShape;
                                j4 = jM5212getUnspecified0d7_KjU2;
                                z3 = z2;
                                paddingValues2 = noPadding;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                horizontal3 = horizontal4;
                                j5 = jM5212getUnspecified0d7_KjU3;
                                modifier4 = modifier5;
                                indication4 = indication5;
                                vertical2 = top;
                                j6 = j7;
                            } else {
                                indication3 = indication2;
                                horizontal2 = start;
                                i19 = i4;
                                modifier3 = modifier2;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i3 & 512) != 0) {
                                i4 &= -1879048193;
                            }
                            modifier3 = modifier;
                            jM5212getUnspecified0d7_KjU3 = j;
                            noPadding = paddingValues;
                            mutableInteractionSource2 = mutableInteractionSource;
                            indication3 = indication;
                            horizontal2 = horizontal;
                            i19 = i4;
                        }
                        top = vertical;
                        composerStartRestartGroup.endDefaults();
                        long j72 = jM5212getUnspecified0d7_KjU;
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        ProvidableCompositionLocal<InnerRadioGroupState> providableCompositionLocal2 = LocalInnerRadioGroupState;
                        int i222 = i21;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume22 = composerStartRestartGroup.consume(providableCompositionLocal2);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        innerRadioGroupState = (InnerRadioGroupState) objConsume22;
                        boolean zAreEqual2 = Intrinsics.areEqual(innerRadioGroupState.getValue(), value);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        int i232 = i19;
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM593backgroundbw27NRU$default2 = BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(SemanticsModifierKt.semantics(modifier3, true, (Function1) objRememberedValue), rectangleShape), jM5212getUnspecified0d7_KjU3, null, 2, null);
                        Role roleM7093boximpl2 = Role.m7093boximpl(Role.INSTANCE.m7105getRadioButtono7Vup1c());
                        Modifier modifier52 = modifier3;
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged = composerStartRestartGroup.changed(innerRadioGroupState) | ((i232 & 14) != 4);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RadioGroupKt.RadioButton_Pjqhl4k$lambda$12$lambda$11(innerRadioGroupState, value, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            composerStartRestartGroup.endReplaceGroup();
                            Indication indication52 = indication3;
                            Modifier modifierPadding2 = PaddingKt.padding(ToggleableKt.m1502toggleableO2vRcR0(modifierM593backgroundbw27NRU$default2, zAreEqual2, mutableInteractionSource2, indication52, z2, roleM7093boximpl2, (Function1) objRememberedValue2), noPadding);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal2, top, composerStartRestartGroup, (((i222 << 3) & 1008) >> 3) & 126);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            Arrangement.Horizontal horizontal42 = horizontal2;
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
                                CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(!zAreEqual2 ? j72 : jM5212getUnspecified0d7_KjU2)), ComposableLambdaKt.rememberComposableLambda(-1405461644, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.RadioGroupKt$RadioButton$3$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i24) {
                                        if ((i24 & 3) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1405461644, i24, -1, "com.composeunstyled.RadioButton.<anonymous>.<anonymous> (RadioGroup.kt:123)");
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
                                composer2 = composerStartRestartGroup;
                                shape2 = rectangleShape;
                                j4 = jM5212getUnspecified0d7_KjU2;
                                z3 = z2;
                                paddingValues2 = noPadding;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                horizontal3 = horizontal42;
                                j5 = jM5212getUnspecified0d7_KjU3;
                                modifier4 = modifier52;
                                indication4 = indication52;
                                vertical2 = top;
                                j6 = j72;
                            }
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier4 = modifier;
                        j5 = j;
                        horizontal3 = horizontal;
                        vertical2 = vertical;
                        composer2 = composerStartRestartGroup;
                        shape2 = rectangleShape;
                        j6 = jM5212getUnspecified0d7_KjU;
                        j4 = jM5212getUnspecified0d7_KjU2;
                        z3 = z2;
                        paddingValues2 = paddingValues;
                        mutableInteractionSource3 = mutableInteractionSource;
                        indication4 = indication;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.RadioGroupKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RadioGroupKt.RadioButton_Pjqhl4k$lambda$14(value, modifier4, shape2, j5, j6, j4, z3, paddingValues2, mutableInteractionSource3, indication4, horizontal3, vertical2, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i4 |= 100663296;
                i13 = i12;
                if ((i & C.ENCODING_PCM_32BIT) == 0) {
                }
                i14 = i3 & 1024;
                if (i14 == 0) {
                }
                i17 = i3 & 2048;
                if (i17 == 0) {
                }
                int i212 = i16;
                if ((i3 & 4096) == 0) {
                }
                if ((306783379 & i4) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 == 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i7 != 0) {
                        }
                        if (i9 != 0) {
                        }
                        if (i10 != 0) {
                        }
                        if (i11 == 0) {
                        }
                        if (i13 == 0) {
                        }
                        if ((i3 & 512) == 0) {
                        }
                        if (i15 == 0) {
                        }
                        if (i18 == 0) {
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            rectangleShape = shape;
            i6 = i3 & 8;
            if (i6 != 0) {
            }
            i7 = i3 & 16;
            if (i7 != 0) {
            }
            i9 = i3 & 32;
            if (i9 != 0) {
            }
            i10 = i3 & 64;
            if (i10 != 0) {
            }
            i11 = i3 & 128;
            if (i11 != 0) {
            }
            i12 = i3 & 256;
            if (i12 == 0) {
            }
            i13 = i12;
            if ((i & C.ENCODING_PCM_32BIT) == 0) {
            }
            i14 = i3 & 1024;
            if (i14 == 0) {
            }
            i17 = i3 & 2048;
            if (i17 == 0) {
            }
            int i2122 = i16;
            if ((i3 & 4096) == 0) {
            }
            if ((306783379 & i4) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        rectangleShape = shape;
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        i7 = i3 & 16;
        if (i7 != 0) {
        }
        i9 = i3 & 32;
        if (i9 != 0) {
        }
        i10 = i3 & 64;
        if (i10 != 0) {
        }
        i11 = i3 & 128;
        if (i11 != 0) {
        }
        i12 = i3 & 256;
        if (i12 == 0) {
        }
        i13 = i12;
        if ((i & C.ENCODING_PCM_32BIT) == 0) {
        }
        i14 = i3 & 1024;
        if (i14 == 0) {
        }
        i17 = i3 & 2048;
        if (i17 == 0) {
        }
        int i21222 = i16;
        if ((i3 & 4096) == 0) {
        }
        if ((306783379 & i4) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioButton_Pjqhl4k$lambda$10$lambda$9(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioButton_Pjqhl4k$lambda$12$lambda$11(InnerRadioGroupState innerRadioGroupState, String str, boolean z) {
        if (z) {
            innerRadioGroupState.getOnValueChange().invoke(str);
        }
        return Unit.INSTANCE;
    }
}
