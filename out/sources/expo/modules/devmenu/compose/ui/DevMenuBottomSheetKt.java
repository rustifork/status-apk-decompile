package expo.modules.devmenu.compose.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import com.composables.core.ModalBottomSheetState;
import com.composables.core.SheetDetent;
import expo.modules.devmenu.compose.DevMenuAction;
import expo.modules.devmenu.compose.DevMenuState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DevMenuBottomSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005j\u0002`\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"DevMenuBottomSheet", "", "state", "Lexpo/modules/devmenu/compose/DevMenuState;", "onAction", "Lkotlin/Function1;", "Lexpo/modules/devmenu/compose/DevMenuAction;", "Lexpo/modules/devmenu/compose/DevMenuActionHandler;", "(Lexpo/modules/devmenu/compose/DevMenuState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DevMenuBottomSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuBottomSheet$lambda$2(DevMenuState devMenuState, Function1 function1, int i, int i2, Composer composer, int i3) {
        DevMenuBottomSheet(devMenuState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuBottomSheet$lambda$9(DevMenuState devMenuState, Function1 function1, int i, int i2, Composer composer, int i3) {
        DevMenuBottomSheet(devMenuState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuBottomSheet$lambda$1$lambda$0(DevMenuAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DevMenuBottomSheet(final DevMenuState state, Function1<? super DevMenuAction, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super DevMenuAction, Unit> function12;
        final Function1<? super DevMenuAction, Unit> function13;
        final DevMenuState.AppInfo appInfo;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1709905553);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DevMenuBottomSheet)P(1)14@527L2,18@631L90,21@747L26,23@800L233,23@777L256,34@1081L446,53@1598L215,61@1828L190,69@2023L264,51@1531L756:DevMenuBottomSheet.kt#aaq0h9");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                function12 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function12) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i4 == 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuBottomSheet.kt#9igjgp");
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: expo.modules.devmenu.compose.ui.DevMenuBottomSheetKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DevMenuBottomSheetKt.DevMenuBottomSheet$lambda$1$lambda$0((DevMenuAction) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function13 = (Function1) objRememberedValue;
                } else {
                    function13 = function12;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1709905553, i3, -1, "expo.modules.devmenu.compose.ui.DevMenuBottomSheet (DevMenuBottomSheet.kt:15)");
                }
                appInfo = state.getAppInfo();
                if (appInfo != null) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.DevMenuBottomSheetKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DevMenuBottomSheetKt.DevMenuBottomSheet$lambda$2(state, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                final boolean zIsOpen = state.isOpen();
                boolean zIsOnboardingFinished = state.isOnboardingFinished();
                composerStartRestartGroup.startReplaceGroup(5004770);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuBottomSheet.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(zIsOnboardingFinished);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(!state.isOnboardingFinished()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                int i5 = i3;
                final ModalBottomSheetState modalBottomSheetStateRememberBottomSheetState = BottomSheetScaffoldKt.rememberBottomSheetState(composerStartRestartGroup, 0);
                Boolean boolValueOf = Boolean.valueOf(zIsOpen);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuBottomSheet.kt#9igjgp");
                boolean zChanged2 = composerStartRestartGroup.changed(zIsOpen) | composerStartRestartGroup.changedInstance(modalBottomSheetStateRememberBottomSheetState) | composerStartRestartGroup.changed(mutableState);
                DevMenuBottomSheetKt$DevMenuBottomSheet$2$1 devMenuBottomSheetKt$DevMenuBottomSheet$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || devMenuBottomSheetKt$DevMenuBottomSheet$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    devMenuBottomSheetKt$DevMenuBottomSheet$2$1RememberedValue = new DevMenuBottomSheetKt$DevMenuBottomSheet$2$1(zIsOpen, modalBottomSheetStateRememberBottomSheetState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(devMenuBottomSheetKt$DevMenuBottomSheet$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) devMenuBottomSheetKt$DevMenuBottomSheet$2$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuBottomSheet.kt#9igjgp");
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: expo.modules.devmenu.compose.ui.DevMenuBottomSheetKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DevMenuBottomSheetKt.DevMenuBottomSheet$lambda$6$lambda$5(modalBottomSheetStateRememberBottomSheetState, function13, (DevMenuAction) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final Function1 function14 = (Function1) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuBottomSheet.kt#9igjgp");
                boolean zChanged3 = ((i5 & 112) == 32) | composerStartRestartGroup.changed(zIsOpen) | composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: expo.modules.devmenu.compose.ui.DevMenuBottomSheetKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DevMenuBottomSheetKt.DevMenuBottomSheet$lambda$8$lambda$7(zIsOpen, mutableState, function13);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                BottomSheetScaffoldKt.BottomSheetScaffold(modalBottomSheetStateRememberBottomSheetState, (Function0) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1563155636, true, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.DevMenuBottomSheetKt.DevMenuBottomSheet.4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C62@1836L176:DevMenuBottomSheet.kt#aaq0h9");
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1563155636, i6, -1, "expo.modules.devmenu.compose.ui.DevMenuBottomSheet.<anonymous> (DevMenuBottomSheet.kt:62)");
                        }
                        AppInfoKt.AppInfo(appInfo.getAppName(), null, appInfo.getRuntimeVersion(), appInfo.getSdkVersion(), function14, composer2, 24576, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(789633195, true, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.DevMenuBottomSheetKt.DevMenuBottomSheet.5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C70@2029L254:DevMenuBottomSheet.kt#aaq0h9");
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(789633195, i6, -1, "expo.modules.devmenu.compose.ui.DevMenuBottomSheet.<anonymous> (DevMenuBottomSheet.kt:70)");
                        }
                        DevMenuScreenKt.DevMenuScreen(appInfo, state.getDevToolsSettings(), state.getCustomItems(), mutableState.getValue().booleanValue(), state.getShowFab(), function14, composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ModalBottomSheetState.$stable | 3456, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function13 = function12;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.DevMenuBottomSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DevMenuBottomSheetKt.DevMenuBottomSheet$lambda$9(state, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        function12 = function1;
        if ((i3 & 19) == 18) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            appInfo = state.getAppInfo();
            if (appInfo != null) {
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuBottomSheet$lambda$6$lambda$5(ModalBottomSheetState modalBottomSheetState, Function1 function1, DevMenuAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        boolean shouldCloseMenu = action.getShouldCloseMenu();
        if (Intrinsics.areEqual(action, DevMenuAction.Close.INSTANCE)) {
            modalBottomSheetState.setTargetDetent(SheetDetent.INSTANCE.getHidden());
            return Unit.INSTANCE;
        }
        function1.invoke(action);
        if (shouldCloseMenu) {
            modalBottomSheetState.setTargetDetent(SheetDetent.INSTANCE.getHidden());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuBottomSheet$lambda$8$lambda$7(boolean z, MutableState mutableState, Function1 function1) {
        if (z) {
            mutableState.setValue(false);
            function1.invoke(DevMenuAction.Close.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
