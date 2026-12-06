package expo.modules.devmenu.compose.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.profileinstaller.ProfileVerifier;
import com.amazon.device.simplesignin.SimpleSignInService;
import expo.modules.devmenu.DevToolsSettings;
import expo.modules.devmenu.compose.DevMenuAction;
import expo.modules.devmenu.compose.DevMenuState;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import expo.modules.devmenu.compose.primitives.SpacerKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevMenuScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\rj\u0002`\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"DevMenuScreen", "", "appInfo", "Lexpo/modules/devmenu/compose/DevMenuState$AppInfo;", "devToolsSettings", "Lexpo/modules/devmenu/DevToolsSettings;", "customItems", "", "Lexpo/modules/devmenu/compose/DevMenuState$CustomItem;", "shouldShowOnboarding", "", "showFab", "onAction", "Lkotlin/Function1;", "Lexpo/modules/devmenu/compose/DevMenuAction;", "Lexpo/modules/devmenu/compose/DevMenuActionHandler;", "(Lexpo/modules/devmenu/compose/DevMenuState$AppInfo;Lexpo/modules/devmenu/DevToolsSettings;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "DevMenuScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DevMenuScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuScreen$lambda$16(DevMenuState.AppInfo appInfo, DevToolsSettings devToolsSettings, List list, boolean z, boolean z2, Function1 function1, int i, int i2, Composer composer, int i3) {
        DevMenuScreen(appInfo, devToolsSettings, list, z, z2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuScreen$lambda$4(DevMenuState.AppInfo appInfo, DevToolsSettings devToolsSettings, List list, boolean z, boolean z2, Function1 function1, int i, int i2, Composer composer, int i3) {
        DevMenuScreen(appInfo, devToolsSettings, list, z, z2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuScreenPreview$lambda$18(int i, Composer composer, int i2) {
        DevMenuScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuScreen$lambda$1$lambda$0(DevMenuAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DevMenuScreen(final DevMenuState.AppInfo appInfo, final DevToolsSettings devToolsSettings, List<DevMenuState.CustomItem> list, boolean z, boolean z2, Function1<? super DevMenuAction, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        List<DevMenuState.CustomItem> list2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        Function1<? super DevMenuAction, Unit> function12;
        final Function1<? super DevMenuAction, Unit> function13;
        DevToolsSettings devToolsSettings2;
        final DevMenuState.AppInfo appInfo2;
        final boolean z5;
        Composer composer2;
        final boolean z6;
        final Function1<? super DevMenuAction, Unit> function14;
        final List<DevMenuState.CustomItem> list3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(devToolsSettings, "devToolsSettings");
        Composer composerStartRestartGroup = composer.startRestartGroup(595496624);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DevMenuScreen)P(!1,2!1,4,5)27@1113L2,38@1278L1368:DevMenuScreen.kt#aaq0h9");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(appInfo) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(devToolsSettings) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                list2 = list;
                i3 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    z3 = z;
                    i3 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        z4 = z2;
                        i3 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
                    }
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        function12 = function1;
                    } else {
                        function12 = function1;
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= composerStartRestartGroup.changedInstance(function12) ? 131072 : 65536;
                        }
                    }
                    if ((i3 & 74899) == 74898 || !composerStartRestartGroup.getSkipping()) {
                        List<DevMenuState.CustomItem> listEmptyList = i7 == 0 ? CollectionsKt.emptyList() : list2;
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        }
                        if (i6 == 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuScreen.kt#9igjgp");
                            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DevMenuScreenKt.DevMenuScreen$lambda$1$lambda$0((DevMenuAction) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            function13 = (Function1) objRememberedValue;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            function13 = function12;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(595496624, i3, -1, "expo.modules.devmenu.compose.ui.DevMenuScreen (DevMenuScreen.kt:28)");
                        }
                        composerStartRestartGroup.startReplaceGroup(1041614248);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "31@1195L58,30@1154L105");
                        if (!z3) {
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuScreen.kt#9igjgp");
                            boolean z7 = (458752 & i3) == 131072;
                            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (z7 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DevMenuScreenKt.DevMenuScreen$lambda$3$lambda$2(function13);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            OnboardingKt.Onboarding((Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup2 != null) {
                                final List<DevMenuState.CustomItem> list4 = listEmptyList;
                                final boolean z8 = z3;
                                final boolean z9 = z4;
                                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return DevMenuScreenKt.DevMenuScreen$lambda$4(appInfo, devToolsSettings, list4, z8, z9, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        devToolsSettings2 = devToolsSettings;
                        List<DevMenuState.CustomItem> list5 = listEmptyList;
                        final Function1<? super DevMenuAction, Unit> function15 = function13;
                        boolean z10 = z4;
                        boolean z11 = z3;
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                            composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                        }
                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1800957474, "C39@1291L40,41@1356L7,41@1337L31,44@1442L7,43@1374L622,62@2021L7,62@2002L31,75@2314L49,77@2424L7,77@2369L145,84@2616L20,81@2520L122:DevMenuScreen.kt#aaq0h9");
                        BundlerInfoKt.BundlerInfo(appInfo.getHostUrl(), composerStartRestartGroup, 0);
                        SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14046get2D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM1027spacedBy0680j_4 = Arrangement.INSTANCE.m1027spacedBy0680j_4(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14046get2D9Ej5fM());
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1027spacedBy0680j_4, centerVertically, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
                        Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM4495constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                            composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(iHashCode2));
                            composerM4495constructorimpl2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                        }
                        Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1320126522, "C51@1711L34,47@1523L230,58@1948L34,54@1761L229:DevMenuScreen.kt#aaq0h9");
                        Function2<Composer, Integer, Unit> function2M14090getLambda$586806337$expo_dev_menu_release = ComposableSingletons$DevMenuScreenKt.INSTANCE.m14090getLambda$586806337$expo_dev_menu_release();
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuScreen.kt#9igjgp");
                        int i8 = i3 & 458752;
                        boolean z12 = i8 == 131072;
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (z12 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DevMenuScreenKt.DevMenuScreen$lambda$15$lambda$9$lambda$6$lambda$5(function15);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        int i9 = i3;
                        QuickActionKt.QuickAction("Reload", function2M14090getLambda$586806337$expo_dev_menu_release, modifierWeight$default, (Function0) objRememberedValue3, composerStartRestartGroup, 54, 0);
                        Function2<Composer, Integer, Unit> function2M14089getLambda$1901712984$expo_dev_menu_release = ComposableSingletons$DevMenuScreenKt.INSTANCE.m14089getLambda$1901712984$expo_dev_menu_release();
                        Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuScreen.kt#9igjgp");
                        boolean z13 = i8 == 131072;
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (z13 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DevMenuScreenKt.DevMenuScreen$lambda$15$lambda$9$lambda$8$lambda$7(function15);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        QuickActionKt.QuickAction("Go home", function2M14089getLambda$1901712984$expo_dev_menu_release, modifierWeight$default2, (Function0) objRememberedValue4, composerStartRestartGroup, 54, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14049get5D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
                        composerStartRestartGroup.startReplaceGroup(-1327355065);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2148L107,65@2077L186,72@2290L7,72@2271L31");
                        if (!list5.isEmpty()) {
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuScreen.kt#9igjgp");
                            boolean z14 = i8 == 131072;
                            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (z14 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function1() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DevMenuScreenKt.DevMenuScreen$lambda$15$lambda$11$lambda$10(function15, (DevMenuState.CustomItem) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            CustomItemsSectionKt.CustomItemsSection(list5, (Function1) objRememberedValue5, composerStartRestartGroup, (i9 >> 6) & 14);
                            SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14049get5D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ToolsSectionKt.ToolsSection(function15, devToolsSettings2, z10, composerStartRestartGroup, ((i9 >> 15) & 14) | (i9 & 112) | ((i9 >> 6) & 896));
                        Modifier modifierM1170paddingVpY3zN4$default = PaddingKt.m1170paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14050get6D9Ej5fM(), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1170paddingVpY3zN4$default);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM4495constructorimpl3 = Updater.m4495constructorimpl(composerStartRestartGroup);
                        Updater.m4502setimpl(composerM4495constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM4495constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl3.rememberedValue(), Integer.valueOf(iHashCode3))) {
                            composerM4495constructorimpl3.updateRememberedValue(Integer.valueOf(iHashCode3));
                            composerM4495constructorimpl3.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash3);
                        }
                        Updater.m4502setimpl(composerM4495constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 804205137, "C78@2446L62:DevMenuScreen.kt#aaq0h9");
                        WarningKt.Warning("Debugging not working? Try manually reloading first", composerStartRestartGroup, 6);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String appVersion = appInfo.getAppVersion();
                        String runtimeVersion = appInfo.getRuntimeVersion();
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DevMenuScreen.kt#9igjgp");
                        boolean z15 = (i9 & 14) == 4;
                        Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (z15 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            appInfo2 = appInfo;
                            objRememberedValue6 = new Function0() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return appInfo2.toJson();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        } else {
                            appInfo2 = appInfo;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        SystemSectionKt.SystemSection(appVersion, runtimeVersion, (Function0) objRememberedValue6, composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z5 = z10;
                        composer2 = composerStartRestartGroup;
                        z6 = z11;
                        function14 = function15;
                        list3 = list5;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        devToolsSettings2 = devToolsSettings;
                        composer2 = composerStartRestartGroup;
                        list3 = list2;
                        function14 = function12;
                        z6 = z3;
                        z5 = z4;
                        appInfo2 = appInfo;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        final DevMenuState.AppInfo appInfo3 = appInfo2;
                        final DevToolsSettings devToolsSettings3 = devToolsSettings2;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DevMenuScreenKt.DevMenuScreen$lambda$16(appInfo3, devToolsSettings3, list3, z6, z5, function14, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                z4 = z2;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                if ((i3 & 74899) == 74898) {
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
                    composerStartRestartGroup.startReplaceGroup(1041614248);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "31@1195L58,30@1154L105");
                    if (!z3) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            z3 = z;
            i5 = i2 & 16;
            if (i5 == 0) {
            }
            z4 = z2;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            if ((i3 & 74899) == 74898) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        list2 = list;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z3 = z;
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        z4 = z2;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        if ((i3 & 74899) == 74898) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuScreen$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(DevMenuAction.FinishOnboarding.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuScreen$lambda$15$lambda$9$lambda$6$lambda$5(Function1 function1) {
        function1.invoke(DevMenuAction.Reload.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuScreen$lambda$15$lambda$9$lambda$8$lambda$7(Function1 function1) {
        function1.invoke(DevMenuAction.GoHome.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DevMenuScreen$lambda$15$lambda$11$lambda$10(Function1 function1, DevMenuState.CustomItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        function1.invoke(new DevMenuAction.TriggerCustomCallback(item.getName(), item.getShouldCollapse()));
        return Unit.INSTANCE;
    }

    public static final void DevMenuScreenPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2078574031);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DevMenuScreenPreview)94@2784L6,95@2851L7,92@2726L370:DevMenuScreen.kt#aaq0h9");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2078574031, i, -1, "expo.modules.devmenu.compose.ui.DevMenuScreenPreview (DevMenuScreen.kt:91)");
            }
            Modifier modifierM1170paddingVpY3zN4$default = PaddingKt.m1170paddingVpY3zN4$default(BackgroundKt.m593backgroundbw27NRU$default(Modifier.INSTANCE, NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBackground().getDefault(), null, 2, null), NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14048get4D9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1170paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 776212830, "C97@2874L218:DevMenuScreen.kt#aaq0h9");
            DevMenuScreen(new DevMenuState.AppInfo("Expo App", "http://localhost:19006", null, SimpleSignInService.SDK_VERSION, null, null, 52, null), new DevToolsSettings(false, false, false, 7, null), null, false, false, null, composerStartRestartGroup, 0, 60);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.DevMenuScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DevMenuScreenKt.DevMenuScreenPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
