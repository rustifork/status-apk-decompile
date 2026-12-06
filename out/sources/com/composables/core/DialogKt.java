package com.composables.core;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.MapSaverKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.composeunstyled.Modal_androidKt;
import com.composeunstyled.UtilsKt;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Dialog.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0017\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001aM\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001al\u0010\u0015\u001a\u00020\t*\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\"2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b#\u0010$\u001a;\u0010%\u001a\u00020\t*\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010&\u001a\u00020\u001f2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007¢\u0006\u0004\b'\u0010(\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)²\u0006\u0010\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u000eX\u008a\u0084\u0002"}, d2 = {"DialogStateSaver", "Landroidx/compose/runtime/saveable/Saver;", "Lcom/composables/core/DialogState;", "", "rememberDialogState", "initiallyVisible", "", "(ZLandroidx/compose/runtime/Composer;II)Lcom/composables/core/DialogState;", "Dialog", "", "state", DiagnosticsEntry.PROPERTIES_KEY, "Lcom/composables/core/DialogProperties;", "onDismiss", "Lkotlin/Function0;", "content", "Lkotlin/Function1;", "Lcom/composables/core/DialogScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/composables/core/DialogState;Lcom/composables/core/DialogProperties;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DialogPanel", "modifier", "Landroidx/compose/ui/Modifier;", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "DialogPanel-dNgdfXs", "(Lcom/composables/core/DialogScope;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Scrim", "scrimColor", "Scrim-T042LqI", "(Lcom/composables/core/DialogScope;Landroidx/compose/ui/Modifier;JLandroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Landroidx/compose/runtime/Composer;II)V", "core_release", "currentDismiss"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DialogKt {
    private static final Saver<DialogState, Object> DialogStateSaver = MapSaverKt.mapSaver(new Function2() { // from class: com.composables.core.DialogKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return DialogKt.DialogStateSaver$lambda$2$lambda$0((SaverScope) obj, (DialogState) obj2);
        }
    }, new Function1() { // from class: com.composables.core.DialogKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return DialogKt.DialogStateSaver$lambda$2$lambda$1((Map) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Dialog$lambda$9(DialogState dialogState, DialogProperties dialogProperties, Function0 function0, Function3 function3, int i, int i2, Composer composer, int i3) {
        Dialog(dialogState, dialogProperties, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogPanel_dNgdfXs$lambda$10(DialogScope dialogScope, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, Shape shape, long j, long j2, PaddingValues paddingValues, Function2 function2, int i, int i2, Composer composer, int i3) {
        m9734DialogPaneldNgdfXs(dialogScope, modifier, enterTransition, exitTransition, shape, j, j2, paddingValues, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Scrim_T042LqI$lambda$11(DialogScope dialogScope, Modifier modifier, long j, EnterTransition enterTransition, ExitTransition exitTransition, int i, int i2, Composer composer, int i3) {
        m9735ScrimT042LqI(dialogScope, modifier, j, enterTransition, exitTransition, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map DialogStateSaver$lambda$2$lambda$0(SaverScope mapSaver, DialogState it) {
        Intrinsics.checkNotNullParameter(mapSaver, "$this$mapSaver");
        Intrinsics.checkNotNullParameter(it, "it");
        return MapsKt.mapOf(TuplesKt.to("visible", Boolean.valueOf(it.getVisible())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogState DialogStateSaver$lambda$2$lambda$1(Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj = it.get("visible");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return new DialogState(((Boolean) obj).booleanValue());
    }

    public static final DialogState rememberDialogState(final boolean z, Composer composer, int i, int i2) {
        composer.startReplaceGroup(-557756073);
        boolean z2 = true;
        if ((i2 & 1) != 0) {
            z = false;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-557756073, i, -1, "com.composables.core.rememberDialogState (Dialog.kt:76)");
        }
        Object[] objArr = new Object[0];
        Saver<DialogState, Object> saver = DialogStateSaver;
        composer.startReplaceGroup(5004770);
        if ((((i & 14) ^ 6) <= 4 || !composer.changed(z)) && (i & 6) != 4) {
            z2 = false;
        }
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.composables.core.DialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DialogKt.rememberDialogState$lambda$4$lambda$3(z);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        DialogState dialogState = (DialogState) RememberSaveableKt.m4621rememberSaveable(objArr, (Saver) saver, (String) null, (Function0) objRememberedValue, composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return dialogState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogState rememberDialogState$lambda$4$lambda$3(boolean z) {
        return new DialogState(z);
    }

    public static final void Dialog(final DialogState state, final DialogProperties dialogProperties, Function0<Unit> function0, final Function3<? super DialogScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Function1 function1;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-544700166);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && composerStartRestartGroup.changed(dialogProperties)) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
        }
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    dialogProperties = new DialogProperties(false, false, 3, null);
                    i3 &= -113;
                }
                if (i4 != 0) {
                    function0 = ModalBottomSheetKt.getDoNothing();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-544700166, i3, -1, "com.composables.core.Dialog (Dialog.kt:127)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new DialogScope(state);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final DialogScope dialogScope = (DialogScope) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            dialogScope.getVisibleState$core_release().setTargetState$animation_core(Boolean.valueOf(state.getVisible()));
            final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function0, composerStartRestartGroup, (i3 >> 6) & 14);
            if (dialogScope.getVisibleState$core_release().getCurrentState().booleanValue() || dialogScope.getVisibleState$core_release().getTargetState().booleanValue() || !dialogScope.getVisibleState$core_release().isIdle()) {
                if (!dialogProperties.getDismissOnBackPress()) {
                    composerStartRestartGroup.startReplaceGroup(-775358777);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    DialogKt$Dialog$onKeyEvent$2$1 dialogKt$Dialog$onKeyEvent$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (dialogKt$Dialog$onKeyEvent$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        dialogKt$Dialog$onKeyEvent$2$1RememberedValue = new Function1<KeyEvent, Boolean>() { // from class: com.composables.core.DialogKt$Dialog$onKeyEvent$2$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                return m9738invokeZmokQxo(keyEvent.m6310unboximpl());
                            }

                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                            public final Boolean m9738invokeZmokQxo(android.view.KeyEvent it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return false;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(dialogKt$Dialog$onKeyEvent$2$1RememberedValue);
                    }
                    function1 = (Function1) dialogKt$Dialog$onKeyEvent$2$1RememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-775668467);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    boolean zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composables.core.DialogKt$Dialog$onKeyEvent$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                return m9737invokeZmokQxo(keyEvent.m6310unboximpl());
                            }

                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                            public final Boolean m9737invokeZmokQxo(android.view.KeyEvent event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                boolean z = false;
                                if (KeyEventType.m6314equalsimpl0(KeyEvent_androidKt.m6322getTypeZmokQxo(event), KeyEventType.INSTANCE.m6318getKeyDownCS__XNY()) && (Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6028getBackEK5gGoQ()) || Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6102getEscapeEK5gGoQ()))) {
                                    DialogKt.Dialog$lambda$6(stateRememberUpdatedState).invoke();
                                    dialogScope.getDialogState$core_release().setVisible(false);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function1 = (Function1) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceGroup();
                }
                Modal_androidKt.Modal(function1, ComposableLambdaKt.rememberComposableLambda(1917033534, true, new Function2<Composer, Integer, Unit>() { // from class: com.composables.core.DialogKt.Dialog.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i5) {
                        Modifier.Companion companionPointerInput;
                        if ((i5 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1917033534, i5, -1, "com.composables.core.Dialog.<anonymous> (Dialog.kt:146)");
                        }
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        composer2.startReplaceGroup(-271739594);
                        if (dialogProperties.getDismissOnClickOutside()) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Unit unit = Unit.INSTANCE;
                            composer2.startReplaceGroup(-1633490746);
                            boolean zChanged2 = composer2.changed(stateRememberUpdatedState);
                            DialogScope dialogScope2 = dialogScope;
                            State<Function0<Unit>> state2 = stateRememberUpdatedState;
                            DialogKt$Dialog$1$1$1 dialogKt$Dialog$1$1$1RememberedValue = composer2.rememberedValue();
                            if (zChanged2 || dialogKt$Dialog$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                dialogKt$Dialog$1$1$1RememberedValue = new DialogKt$Dialog$1$1$1(dialogScope2, state2);
                                composer2.updateRememberedValue(dialogKt$Dialog$1$1$1RememberedValue);
                            }
                            composer2.endReplaceGroup();
                            companionPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) dialogKt$Dialog$1$1$1RememberedValue);
                        } else {
                            companionPointerInput = Modifier.INSTANCE;
                        }
                        composer2.endReplaceGroup();
                        Modifier modifierThen = modifierFillMaxSize$default.then(companionPointerInput);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        Function3<DialogScope, Composer, Integer, Unit> function3 = content;
                        DialogScope dialogScope3 = dialogScope;
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierThen);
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
                        function3.invoke(dialogScope3, composer2, 6);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        final DialogProperties dialogProperties2 = dialogProperties;
        final Function0<Unit> function02 = function0;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.DialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DialogKt.Dialog$lambda$9(state, dialogProperties2, function02, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    /* JADX INFO: renamed from: DialogPanel-dNgdfXs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9734DialogPaneldNgdfXs(final DialogScope DialogPanel, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, Shape shape, long j, long j2, PaddingValues paddingValues, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        EnterTransition appearInstantly;
        int i5;
        ExitTransition disappearInstantly;
        int i6;
        Shape rectangleShape;
        int i7;
        int i8;
        long jM5212getUnspecified0d7_KjU;
        long jM5186unboximpl;
        PaddingValues paddingValuesM1161PaddingValues0680j_4;
        Composer composer2;
        final PaddingValues paddingValues2;
        final EnterTransition enterTransition2;
        final ExitTransition exitTransition2;
        final long j3;
        final long j4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(DialogPanel, "$this$DialogPanel");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-939532574);
        if ((Integer.MIN_VALUE & i2) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(DialogPanel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 1;
        if (i9 != 0) {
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
                    appearInstantly = enterTransition;
                    i3 |= composerStartRestartGroup.changed(appearInstantly) ? 256 : 128;
                }
                i5 = i2 & 4;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        disappearInstantly = exitTransition;
                        i3 |= composerStartRestartGroup.changed(disappearInstantly) ? 2048 : 1024;
                    }
                    i6 = i2 & 8;
                    if (i6 != 0) {
                        if ((i & 24576) == 0) {
                            rectangleShape = shape;
                            i3 |= composerStartRestartGroup.changed(rectangleShape) ? 16384 : 8192;
                        }
                        i7 = i2 & 16;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
                        }
                        if ((i & 1572864) == 0) {
                            i3 |= ((i2 & 32) == 0 && composerStartRestartGroup.changed(j2)) ? 1048576 : 524288;
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i3 |= composerStartRestartGroup.changed(paddingValues) ? 8388608 : 4194304;
                        }
                        if ((i2 & 128) != 0) {
                            i3 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            i3 |= composerStartRestartGroup.changedInstance(content) ? 67108864 : 33554432;
                        }
                        if ((38347923 & i3) != 38347922 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    appearInstantly = UtilsKt.getAppearInstantly();
                                }
                                if (i5 != 0) {
                                    disappearInstantly = UtilsKt.getDisappearInstantly();
                                }
                                if (i6 != 0) {
                                    rectangleShape = RectangleShapeKt.getRectangleShape();
                                }
                                jM5212getUnspecified0d7_KjU = i7 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j;
                                if ((i2 & 32) == 0) {
                                    ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = composerStartRestartGroup.consume(localContentColor);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                                    i3 &= -3670017;
                                } else {
                                    jM5186unboximpl = j2;
                                }
                                if (i8 == 0) {
                                    paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(0));
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-939532574, i3, -1, "com.composables.core.DialogPanel (Dialog.kt:184)");
                                }
                                PaddingValues paddingValues3 = paddingValuesM1161PaddingValues0680j_4;
                                AnimatedVisibilityKt.AnimatedVisibility(DialogPanel.getVisibleState$core_release(), (Modifier) null, appearInstantly, disappearInstantly, (String) null, ComposableLambdaKt.rememberComposableLambda(-72889590, true, new DialogKt$DialogPanel$1(modifier2, rectangleShape, jM5212getUnspecified0d7_KjU, paddingValues3, jM5186unboximpl, content), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 7168) | MutableTransitionState.$stable | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 896), 18);
                                composer2 = composerStartRestartGroup;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                paddingValues2 = paddingValues3;
                                enterTransition2 = appearInstantly;
                                exitTransition2 = disappearInstantly;
                                j3 = jM5212getUnspecified0d7_KjU;
                                j4 = jM5186unboximpl;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i2 & 32) != 0) {
                                    i3 &= -3670017;
                                }
                                jM5212getUnspecified0d7_KjU = j;
                                jM5186unboximpl = j2;
                            }
                            paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            PaddingValues paddingValues32 = paddingValuesM1161PaddingValues0680j_4;
                            AnimatedVisibilityKt.AnimatedVisibility(DialogPanel.getVisibleState$core_release(), (Modifier) null, appearInstantly, disappearInstantly, (String) null, ComposableLambdaKt.rememberComposableLambda(-72889590, true, new DialogKt$DialogPanel$1(modifier2, rectangleShape, jM5212getUnspecified0d7_KjU, paddingValues32, jM5186unboximpl, content), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 7168) | MutableTransitionState.$stable | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 896), 18);
                            composer2 = composerStartRestartGroup;
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            paddingValues2 = paddingValues32;
                            enterTransition2 = appearInstantly;
                            exitTransition2 = disappearInstantly;
                            j3 = jM5212getUnspecified0d7_KjU;
                            j4 = jM5186unboximpl;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            paddingValues2 = paddingValues;
                            composer2 = composerStartRestartGroup;
                            enterTransition2 = appearInstantly;
                            exitTransition2 = disappearInstantly;
                            j3 = j;
                            j4 = j2;
                        }
                        final Modifier modifier3 = modifier2;
                        final Shape shape2 = rectangleShape;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.DialogKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return DialogKt.DialogPanel_dNgdfXs$lambda$10(DialogPanel, modifier3, enterTransition2, exitTransition2, shape2, j3, j4, paddingValues2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i3 |= 24576;
                    rectangleShape = shape;
                    i7 = i2 & 16;
                    if (i7 != 0) {
                    }
                    if ((i & 1572864) == 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    if ((i2 & 128) != 0) {
                    }
                    if ((38347923 & i3) != 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                            }
                            if (i4 != 0) {
                            }
                            if (i5 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 == 0) {
                            }
                            if ((i2 & 32) == 0) {
                            }
                            if (i8 == 0) {
                                paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            PaddingValues paddingValues322 = paddingValuesM1161PaddingValues0680j_4;
                            AnimatedVisibilityKt.AnimatedVisibility(DialogPanel.getVisibleState$core_release(), (Modifier) null, appearInstantly, disappearInstantly, (String) null, ComposableLambdaKt.rememberComposableLambda(-72889590, true, new DialogKt$DialogPanel$1(modifier2, rectangleShape, jM5212getUnspecified0d7_KjU, paddingValues322, jM5186unboximpl, content), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 7168) | MutableTransitionState.$stable | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 896), 18);
                            composer2 = composerStartRestartGroup;
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            paddingValues2 = paddingValues322;
                            enterTransition2 = appearInstantly;
                            exitTransition2 = disappearInstantly;
                            j3 = jM5212getUnspecified0d7_KjU;
                            j4 = jM5186unboximpl;
                        }
                    }
                    final Modifier modifier32 = modifier2;
                    final Shape shape22 = rectangleShape;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                disappearInstantly = exitTransition;
                i6 = i2 & 8;
                if (i6 != 0) {
                }
                rectangleShape = shape;
                i7 = i2 & 16;
                if (i7 != 0) {
                }
                if ((i & 1572864) == 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                if ((i2 & 128) != 0) {
                }
                if ((38347923 & i3) != 38347922) {
                }
                final Modifier modifier322 = modifier2;
                final Shape shape222 = rectangleShape;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            appearInstantly = enterTransition;
            i5 = i2 & 4;
            if (i5 != 0) {
            }
            disappearInstantly = exitTransition;
            i6 = i2 & 8;
            if (i6 != 0) {
            }
            rectangleShape = shape;
            i7 = i2 & 16;
            if (i7 != 0) {
            }
            if ((i & 1572864) == 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            if ((i2 & 128) != 0) {
            }
            if ((38347923 & i3) != 38347922) {
            }
            final Modifier modifier3222 = modifier2;
            final Shape shape2222 = rectangleShape;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 2;
        if (i4 == 0) {
        }
        appearInstantly = enterTransition;
        i5 = i2 & 4;
        if (i5 != 0) {
        }
        disappearInstantly = exitTransition;
        i6 = i2 & 8;
        if (i6 != 0) {
        }
        rectangleShape = shape;
        i7 = i2 & 16;
        if (i7 != 0) {
        }
        if ((i & 1572864) == 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        if ((i2 & 128) != 0) {
        }
        if ((38347923 & i3) != 38347922) {
        }
        final Modifier modifier32222 = modifier2;
        final Shape shape22222 = rectangleShape;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Scrim-T042LqI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9735ScrimT042LqI(final DialogScope Scrim, Modifier modifier, long j, EnterTransition enterTransition, ExitTransition exitTransition, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        long j2;
        int i5;
        EnterTransition appearInstantly;
        int i6;
        ExitTransition exitTransition2;
        final Modifier modifier3;
        final long j3;
        final ExitTransition exitTransition3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(Scrim, "$this$Scrim");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1070934280);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(Scrim) ? 4 : 2) | i;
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
                j2 = j;
            } else {
                j2 = j;
                if ((i & 384) == 0) {
                    i3 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
                }
            }
            i5 = i2 & 4;
            if (i5 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    appearInstantly = enterTransition;
                    i3 |= composerStartRestartGroup.changed(appearInstantly) ? 2048 : 1024;
                }
                i6 = i2 & 8;
                if (i6 == 0) {
                    if ((i & 24576) == 0) {
                        exitTransition2 = exitTransition;
                        i3 |= composerStartRestartGroup.changed(exitTransition2) ? 16384 : 8192;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        final Modifier.Companion companion = i7 == 0 ? Modifier.INSTANCE : modifier2;
                        final long jM5175copywmQWz5c$default = i4 == 0 ? Color.m5175copywmQWz5c$default(Color.INSTANCE.m5202getBlack0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : j2;
                        if (i5 != 0) {
                            appearInstantly = UtilsKt.getAppearInstantly();
                        }
                        ExitTransition disappearInstantly = i6 == 0 ? UtilsKt.getDisappearInstantly() : exitTransition2;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1070934280, i3, -1, "com.composables.core.Scrim (Dialog.kt:218)");
                        }
                        int i8 = i3 >> 3;
                        AnimatedVisibilityKt.AnimatedVisibility(Scrim.getVisibleState$core_release(), (Modifier) null, appearInstantly, disappearInstantly, (String) null, ComposableLambdaKt.rememberComposableLambda(1398736672, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.composables.core.DialogKt$Scrim$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                                invoke(animatedVisibilityScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i9) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1398736672, i9, -1, "com.composables.core.Scrim.<anonymous> (Dialog.kt:224)");
                                }
                                BoxKt.Box(BackgroundKt.m593backgroundbw27NRU$default(FocusableKt.focusable$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, 2, null), jM5175copywmQWz5c$default, null, 2, null).then(companion), composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 196608 | MutableTransitionState.$stable | (i8 & 896) | (i8 & 7168), 18);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        j3 = jM5175copywmQWz5c$default;
                        exitTransition3 = disappearInstantly;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        j3 = j2;
                        exitTransition3 = exitTransition2;
                    }
                    final EnterTransition enterTransition2 = appearInstantly;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.DialogKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DialogKt.Scrim_T042LqI$lambda$11(Scrim, modifier3, j3, enterTransition2, exitTransition3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                exitTransition2 = exitTransition;
                if ((i3 & 9363) == 9362) {
                    if (i7 == 0) {
                    }
                    if (i4 == 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    int i82 = i3 >> 3;
                    AnimatedVisibilityKt.AnimatedVisibility(Scrim.getVisibleState$core_release(), (Modifier) null, appearInstantly, disappearInstantly, (String) null, ComposableLambdaKt.rememberComposableLambda(1398736672, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.composables.core.DialogKt$Scrim$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                            invoke(animatedVisibilityScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i9) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1398736672, i9, -1, "com.composables.core.Scrim.<anonymous> (Dialog.kt:224)");
                            }
                            BoxKt.Box(BackgroundKt.m593backgroundbw27NRU$default(FocusableKt.focusable$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, 2, null), jM5175copywmQWz5c$default, null, 2, null).then(companion), composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 196608 | MutableTransitionState.$stable | (i82 & 896) | (i82 & 7168), 18);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = companion;
                    j3 = jM5175copywmQWz5c$default;
                    exitTransition3 = disappearInstantly;
                }
                final EnterTransition enterTransition22 = appearInstantly;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            appearInstantly = enterTransition;
            i6 = i2 & 8;
            if (i6 == 0) {
            }
            exitTransition2 = exitTransition;
            if ((i3 & 9363) == 9362) {
            }
            final EnterTransition enterTransition222 = appearInstantly;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 2;
        if (i4 == 0) {
        }
        i5 = i2 & 4;
        if (i5 == 0) {
        }
        appearInstantly = enterTransition;
        i6 = i2 & 8;
        if (i6 == 0) {
        }
        exitTransition2 = exitTransition;
        if ((i3 & 9363) == 9362) {
        }
        final EnterTransition enterTransition2222 = appearInstantly;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> Dialog$lambda$6(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }
}
