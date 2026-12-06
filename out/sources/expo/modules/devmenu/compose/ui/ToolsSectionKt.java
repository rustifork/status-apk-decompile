package expo.modules.devmenu.compose.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import expo.modules.devmenu.DevToolsSettings;
import expo.modules.devmenu.compose.DevMenuAction;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import expo.modules.devmenu.compose.primitives.DividerKt;
import expo.modules.devmenu.compose.primitives.SpacerKt;
import expo.modules.devmenu.compose.primitives.SurfaceKt;
import expo.modules.devmenu.compose.primitives.ToggleSwitchKt;
import expo.modules.devmenu.compose.ui.ToolsSectionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolsSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003j\u0002`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"ToolsSection", "", "onAction", "Lkotlin/Function1;", "Lexpo/modules/devmenu/compose/DevMenuAction;", "Lexpo/modules/devmenu/compose/DevMenuActionHandler;", "devToolsSettings", "Lexpo/modules/devmenu/DevToolsSettings;", "showFab", "", "(Lkotlin/jvm/functions/Function1;Lexpo/modules/devmenu/DevToolsSettings;ZLandroidx/compose/runtime/Composer;I)V", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToolsSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolsSection$lambda$0(Function1 function1, DevToolsSettings devToolsSettings, boolean z, int i, Composer composer, int i2) {
        ToolsSection(function1, devToolsSettings, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ToolsSection(final Function1<? super DevMenuAction, Unit> onAction, final DevToolsSettings devToolsSettings, final boolean z, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(devToolsSettings, "devToolsSettings");
        Composer composerStartRestartGroup = composer.startRestartGroup(433925417);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ToolsSection)P(1)21@799L23,25@845L7,25@826L31,27@876L2395,27@861L2410:ToolsSection.kt#aaq0h9");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onAction) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(devToolsSettings) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(433925417, i2, -1, "expo.modules.devmenu.compose.ui.ToolsSection (ToolsSection.kt:20)");
            }
            Section.INSTANCE.Header("TOOLS", composerStartRestartGroup, 54);
            SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14047get3D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
            SurfaceKt.m14058RoundedSurfaceOu1YvPQ(null, 0.0f, 0L, null, ComposableLambdaKt.rememberComposableLambda(-218210118, true, new AnonymousClass1(onAction, devToolsSettings, z), composerStartRestartGroup, 54), composerStartRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.ToolsSectionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ToolsSectionKt.ToolsSection$lambda$0(onAction, devToolsSettings, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.devmenu.compose.ui.ToolsSectionKt$ToolsSection$1, reason: invalid class name */
    /* JADX INFO: compiled from: ToolsSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ DevToolsSettings $devToolsSettings;
        final /* synthetic */ Function1<DevMenuAction, Unit> $onAction;
        final /* synthetic */ boolean $showFab;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super DevMenuAction, Unit> function1, DevToolsSettings devToolsSettings, boolean z) {
            this.$onAction = function1;
            this.$devToolsSettings = devToolsSettings;
            this.$showFab = z;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$1$lambda$0(Function1 function1) {
            function1.invoke(DevMenuAction.TogglePerformanceMonitor.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$3$lambda$2(Function1 function1) {
            function1.invoke(DevMenuAction.ToggleElementInspector.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$5$lambda$4(Function1 function1) {
            function1.invoke(DevMenuAction.OpenJSDebugger.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$7$lambda$6(Function1 function1, DevToolsSettings devToolsSettings) {
            function1.invoke(new DevMenuAction.ToggleFastRefresh(!devToolsSettings.isHotLoadingEnabled()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8(Function1 function1) {
            function1.invoke(DevMenuAction.ToggleFab.INSTANCE);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C28@882L2385:ToolsSection.kt#aaq0h9");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-218210118, i, -1, "expo.modules.devmenu.compose.ui.ToolsSection.<anonymous> (ToolsSection.kt:28)");
            }
            final Function1<DevMenuAction, Unit> function1 = this.$onAction;
            final DevToolsSettings devToolsSettings = this.$devToolsSettings;
            final boolean z = this.$showFab;
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer);
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1227172631, "C42@1213L70,29@897L394,47@1299L27,62@1644L68,49@1334L386,67@1728L27,82@2063L60,69@1763L368,87@2139L27,102@2486L108,107@2614L102,89@2174L550,112@2760L6,112@2732L50,127@3099L79,132@3198L55,114@2790L471:ToolsSection.kt#aaq0h9");
            Function2<Composer, Integer, Unit> function2M14096getLambda$574652971$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.m14096getLambda$574652971$expo_dev_menu_release();
            Function2<Composer, Integer, Unit> lambda$377178868$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.getLambda$377178868$expo_dev_menu_release();
            composer.startReplaceGroup(5004770);
            ComposerKt.sourceInformation(composer, "CC(remember):ToolsSection.kt#9igjgp");
            boolean zChanged = composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: expo.modules.devmenu.compose.ui.ToolsSectionKt$ToolsSection$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ToolsSectionKt.AnonymousClass1.invoke$lambda$10$lambda$1$lambda$0(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            MenuButtonKt.m14103NewMenuButton0vH8DBg(null, function2M14096getLambda$574652971$expo_dev_menu_release, lambda$377178868$expo_dev_menu_release, null, false, false, 0.0f, (Function0) objRememberedValue, composer, 25008, 105);
            float f = (float) 0.5d;
            DividerKt.m14056DividerkbKKJSQ(Dp.m7925constructorimpl(f), 0L, composer, 6, 2);
            Function2<Composer, Integer, Unit> function2M14092getLambda$1404781364$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.m14092getLambda$1404781364$expo_dev_menu_release();
            Function2<Composer, Integer, Unit> function2M14094getLambda$1522418133$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.m14094getLambda$1522418133$expo_dev_menu_release();
            composer.startReplaceGroup(5004770);
            ComposerKt.sourceInformation(composer, "CC(remember):ToolsSection.kt#9igjgp");
            boolean zChanged2 = composer.changed(function1);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: expo.modules.devmenu.compose.ui.ToolsSectionKt$ToolsSection$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ToolsSectionKt.AnonymousClass1.invoke$lambda$10$lambda$3$lambda$2(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            MenuButtonKt.m14103NewMenuButton0vH8DBg(null, function2M14092getLambda$1404781364$expo_dev_menu_release, function2M14094getLambda$1522418133$expo_dev_menu_release, null, false, false, 0.0f, (Function0) objRememberedValue2, composer, 25008, 105);
            DividerKt.m14056DividerkbKKJSQ(Dp.m7925constructorimpl(f), 0L, composer, 6, 2);
            Function2<Composer, Integer, Unit> lambda$741785101$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.getLambda$741785101$expo_dev_menu_release();
            Function2<Composer, Integer, Unit> lambda$624148332$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.getLambda$624148332$expo_dev_menu_release();
            composer.startReplaceGroup(5004770);
            ComposerKt.sourceInformation(composer, "CC(remember):ToolsSection.kt#9igjgp");
            boolean zChanged3 = composer.changed(function1);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: expo.modules.devmenu.compose.ui.ToolsSectionKt$ToolsSection$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ToolsSectionKt.AnonymousClass1.invoke$lambda$10$lambda$5$lambda$4(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            MenuButtonKt.m14103NewMenuButton0vH8DBg(null, lambda$741785101$expo_dev_menu_release, lambda$624148332$expo_dev_menu_release, null, false, false, 0.0f, (Function0) objRememberedValue3, composer, 25008, 105);
            DividerKt.m14056DividerkbKKJSQ(Dp.m7925constructorimpl(f), 0L, composer, 6, 2);
            Function2<Composer, Integer, Unit> function2M14093getLambda$1406615730$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.m14093getLambda$1406615730$expo_dev_menu_release();
            Function2<Composer, Integer, Unit> function2M14095getLambda$1524252499$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.m14095getLambda$1524252499$expo_dev_menu_release();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1641889268, true, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.ToolsSectionKt$ToolsSection$1$1$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    ComposerKt.sourceInformation(composer2, "C103@2498L86:ToolsSection.kt#aaq0h9");
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1641889268, i2, -1, "expo.modules.devmenu.compose.ui.ToolsSection.<anonymous>.<anonymous>.<anonymous> (ToolsSection.kt:103)");
                    }
                    ToggleSwitchKt.ToggleSwitch(devToolsSettings.isHotLoadingEnabled(), null, composer2, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54);
            composer.startReplaceGroup(-1633490746);
            ComposerKt.sourceInformation(composer, "CC(remember):ToolsSection.kt#9igjgp");
            boolean zChanged4 = composer.changed(function1) | composer.changed(devToolsSettings);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: expo.modules.devmenu.compose.ui.ToolsSectionKt$ToolsSection$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ToolsSectionKt.AnonymousClass1.invoke$lambda$10$lambda$7$lambda$6(function1, devToolsSettings);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            MenuButtonKt.m14103NewMenuButton0vH8DBg(null, function2M14093getLambda$1406615730$expo_dev_menu_release, function2M14095getLambda$1524252499$expo_dev_menu_release, composableLambdaRememberComposableLambda, false, false, 0.0f, (Function0) objRememberedValue4, composer, 28080, 97);
            DividerKt.m14056DividerkbKKJSQ(0.0f, NewAppTheme.INSTANCE.getColors(composer, 6).getBorder().getDefault(), composer, 0, 1);
            Function2<Composer, Integer, Unit> lambda$739950735$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.getLambda$739950735$expo_dev_menu_release();
            Function2<Composer, Integer, Unit> lambda$622313966$expo_dev_menu_release = ComposableSingletons$ToolsSectionKt.INSTANCE.getLambda$622313966$expo_dev_menu_release();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(504677197, true, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.ToolsSectionKt$ToolsSection$1$1$6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    ComposerKt.sourceInformation(composer2, "C128@3111L57:ToolsSection.kt#aaq0h9");
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(504677197, i2, -1, "expo.modules.devmenu.compose.ui.ToolsSection.<anonymous>.<anonymous>.<anonymous> (ToolsSection.kt:128)");
                    }
                    ToggleSwitchKt.ToggleSwitch(z, null, composer2, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54);
            composer.startReplaceGroup(5004770);
            ComposerKt.sourceInformation(composer, "CC(remember):ToolsSection.kt#9igjgp");
            boolean zChanged5 = composer.changed(function1);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: expo.modules.devmenu.compose.ui.ToolsSectionKt$ToolsSection$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ToolsSectionKt.AnonymousClass1.invoke$lambda$10$lambda$9$lambda$8(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            composer.endReplaceGroup();
            MenuButtonKt.m14103NewMenuButton0vH8DBg(null, lambda$739950735$expo_dev_menu_release, lambda$622313966$expo_dev_menu_release, composableLambdaRememberComposableLambda2, false, false, 0.0f, (Function0) objRememberedValue5, composer, 28080, 97);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
