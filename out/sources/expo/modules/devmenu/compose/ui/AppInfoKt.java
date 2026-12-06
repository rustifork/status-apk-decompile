package expo.modules.devmenu.compose.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.amazon.a.a.o.b;
import com.amazon.device.simplesignin.SimpleSignInService;
import com.composeunstyled.ButtonKt;
import expo.modules.devmenu.compose.DevMenuAction;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import expo.modules.devmenu.compose.primitives.AppIconKt;
import expo.modules.devmenu.compose.primitives.SpacerKt;
import expo.modules.devmenu.compose.primitives.TextKt;
import expo.modules.updates.UpdatesConfiguration;
import io.bidmachine.displays.NativePlacementBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tj\u0002`\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"AppInfo", "", "appName", "", "modifier", "Landroidx/compose/ui/Modifier;", UpdatesConfiguration.UPDATES_CONFIGURATION_RUNTIME_VERSION_KEY, b.I, "onAction", "Lkotlin/Function1;", "Lexpo/modules/devmenu/compose/DevMenuAction;", "Lexpo/modules/devmenu/compose/DevMenuActionHandler;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "AppInfoPreview", "(Landroidx/compose/runtime/Composer;I)V", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppInfoKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppInfo$lambda$6(String str, Modifier modifier, String str2, String str3, Function1 function1, int i, int i2, Composer composer, int i3) {
        AppInfo(str, modifier, str2, str3, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppInfoPreview$lambda$8(int i, Composer composer, int i2) {
        AppInfoPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppInfo$lambda$1$lambda$0(DevMenuAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AppInfo(final String appName, Modifier modifier, String str, String str2, Function1<? super DevMenuAction, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str3;
        int i5;
        String str4;
        int i6;
        Function1<? super DevMenuAction, Unit> function12;
        int i7;
        int iHashCode;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int iHashCode2;
        Composer composerM4495constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        String str5;
        Modifier modifier3;
        final Function1<? super DevMenuAction, Unit> function13;
        int i8;
        int i9;
        float f;
        int i10;
        int i11;
        Object objRememberedValue;
        final Modifier modifier4;
        final Function1<? super DevMenuAction, Unit> function14;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(appName, "appName");
        Composer composerStartRestartGroup = composer.startRestartGroup(1132894364);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AppInfo)P(!2,3,4)27@1086L2,29@1095L1265:AppInfo.kt#aaq0h9");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(appName) ? 4 : 2) | i;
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
                    str3 = str;
                    i3 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        str4 = str2;
                        i3 |= composerStartRestartGroup.changed(str4) ? 2048 : 1024;
                    }
                    i6 = i2 & 16;
                    if (i6 != 0) {
                        if ((i & 24576) == 0) {
                            function12 = function1;
                            i3 |= composerStartRestartGroup.changedInstance(function12) ? 16384 : 8192;
                        }
                        i7 = i3;
                        if ((i7 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
                            Modifier modifier5 = i12 == 0 ? Modifier.INSTANCE : modifier2;
                            if (i4 != 0) {
                                str3 = null;
                            }
                            if (i5 != 0) {
                                str4 = null;
                            }
                            if (i6 != 0) {
                                composerStartRestartGroup.startReplaceGroup(1849434622);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AppInfo.kt#9igjgp");
                                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function1() { // from class: expo.modules.devmenu.compose.ui.AppInfoKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return AppInfoKt.AppInfo$lambda$1$lambda$0((DevMenuAction) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                function12 = (Function1) objRememberedValue2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1132894364, i7, -1, "expo.modules.devmenu.compose.ui.AppInfo (AppInfo.kt:28)");
                            }
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                            if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                                composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                            }
                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1273112983, "C34@1234L9,36@1268L7,36@1249L31,39@1355L7,38@1286L615,61@1907L38,64@1975L47,67@2069L12,68@2125L6,63@1951L405:AppInfo.kt#aaq0h9");
                            AppIconKt.m14055AppIconkHDZbjc(0.0f, composerStartRestartGroup, 0, 1);
                            SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14047get3D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM1027spacedBy0680j_4 = Arrangement.INSTANCE.m1027spacedBy0680j_4(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14042get1D9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1027spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (!composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
                            Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4495constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                                composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(iHashCode2));
                                composerM4495constructorimpl2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                            }
                            Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1242643744, "C43@1436L4,41@1382L109:AppInfo.kt#aaq0h9");
                            String str6 = str4;
                            str5 = str3;
                            TextKt.m14061NewTextnUFttAo(appName, TextStyle.m7372mergedA7vx0o$default(NewAppTheme.INSTANCE.getFont(composerStartRestartGroup, 6).getLg(), 0L, 0L, FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, 0, 0, null, null, 16777211, null), 0L, 0, false, 0, (Modifier) null, composerStartRestartGroup, i7 & 14, NativePlacementBuilder.ICON_ASSET_ID);
                            if (str5 == null) {
                                composerStartRestartGroup.startReplaceGroup(-1242510445);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "49@1622L4,50@1661L6,47@1537L155");
                                i9 = 0;
                                str3 = str5;
                                modifier3 = modifier5;
                                function13 = function12;
                                f = 0.0f;
                                i8 = i7;
                                i10 = 16384;
                                TextKt.m14061NewTextnUFttAo("Runtime version: " + str5, NewAppTheme.INSTANCE.getFont(composerStartRestartGroup, 6).getMd(), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getText().getSecondary(), 0, false, 0, (Modifier) null, composerStartRestartGroup, 0, 120);
                                composerStartRestartGroup.endReplaceGroup();
                                str4 = str6;
                            } else {
                                str3 = str5;
                                modifier3 = modifier5;
                                function13 = function12;
                                i8 = i7;
                                i9 = 0;
                                f = 0.0f;
                                i10 = 16384;
                                if (str6 != null) {
                                    composerStartRestartGroup.startReplaceGroup(-1242309317);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "55@1817L4,56@1856L6,53@1740L147");
                                    str4 = str6;
                                    TextKt.m14061NewTextnUFttAo("SDK version: " + str4, NewAppTheme.INSTANCE.getFont(composerStartRestartGroup, 6).getMd(), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getText().getSecondary(), 0, false, 0, (Modifier) null, composerStartRestartGroup, 0, 120);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    str4 = str6;
                                    composerStartRestartGroup.startReplaceGroup(-1242150752);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            SpacerKt.m14057SpacerorJrPs(f, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, i9, 1);
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AppInfo.kt#9igjgp");
                            i11 = (57344 & i8) != i10 ? i9 : 1;
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (i11 == 0 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: expo.modules.devmenu.compose.ui.AppInfoKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AppInfoKt.AppInfo$lambda$5$lambda$4$lambda$3(function13);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ButtonKt.m9853ButtonY0X4mI((Function0) objRememberedValue, false, RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(NewAppTheme.INSTANCE.getBorderRadius(composerStartRestartGroup, 6).m14005getFullD9Ej5fM()), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBackground().getElement(), 0L, null, 0L, 0.0f, SizeKt.m1220size3ABfNKs(rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), Dp.m7925constructorimpl(36)), 0, null, null, null, null, ComposableSingletons$AppInfoKt.INSTANCE.m14088getLambda$1571584122$expo_dev_menu_release(), composerStartRestartGroup, 0, 24576, 16114);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier4 = modifier3;
                            function14 = function13;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier4 = modifier2;
                            function14 = function12;
                        }
                        final String str7 = str3;
                        final String str8 = str4;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.AppInfoKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return AppInfoKt.AppInfo$lambda$6(appName, modifier4, str7, str8, function14, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i3 |= 24576;
                    function12 = function1;
                    i7 = i3;
                    if ((i7 & 9363) != 9362) {
                        if (i12 == 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center2, centerVertically2, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (!composerStartRestartGroup.getInserting()) {
                        }
                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4495constructorimpl.getInserting()) {
                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                            composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1273112983, "C34@1234L9,36@1268L7,36@1249L31,39@1355L7,38@1286L615,61@1907L38,64@1975L47,67@2069L12,68@2125L6,63@1951L405:AppInfo.kt#aaq0h9");
                            AppIconKt.m14055AppIconkHDZbjc(0.0f, composerStartRestartGroup, 0, 1);
                            SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14047get3D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM1027spacedBy0680j_42 = Arrangement.INSTANCE.m1027spacedBy0680j_4(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14042get1D9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1027spacedBy0680j_42, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier22 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                            Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (!composerStartRestartGroup.getInserting()) {
                            }
                            composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
                            Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4495constructorimpl2.getInserting()) {
                                composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(iHashCode2));
                                composerM4495constructorimpl2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                                Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1242643744, "C43@1436L4,41@1382L109:AppInfo.kt#aaq0h9");
                                String str62 = str4;
                                str5 = str3;
                                TextKt.m14061NewTextnUFttAo(appName, TextStyle.m7372mergedA7vx0o$default(NewAppTheme.INSTANCE.getFont(composerStartRestartGroup, 6).getLg(), 0L, 0L, FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, 0, 0, null, null, 16777211, null), 0L, 0, false, 0, (Modifier) null, composerStartRestartGroup, i7 & 14, NativePlacementBuilder.ICON_ASSET_ID);
                                if (str5 == null) {
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                SpacerKt.m14057SpacerorJrPs(f, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, i9, 1);
                                composerStartRestartGroup.startReplaceGroup(5004770);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AppInfo.kt#9igjgp");
                                if ((57344 & i8) != i10) {
                                }
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (i11 == 0) {
                                    objRememberedValue = new Function0() { // from class: expo.modules.devmenu.compose.ui.AppInfoKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AppInfoKt.AppInfo$lambda$5$lambda$4$lambda$3(function13);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    composerStartRestartGroup.endReplaceGroup();
                                    ButtonKt.m9853ButtonY0X4mI((Function0) objRememberedValue, false, RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(NewAppTheme.INSTANCE.getBorderRadius(composerStartRestartGroup, 6).m14005getFullD9Ej5fM()), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBackground().getElement(), 0L, null, 0L, 0.0f, SizeKt.m1220size3ABfNKs(rowScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), Dp.m7925constructorimpl(36)), 0, null, null, null, null, ComposableSingletons$AppInfoKt.INSTANCE.m14088getLambda$1571584122$expo_dev_menu_release(), composerStartRestartGroup, 0, 24576, 16114);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    modifier4 = modifier3;
                                    function14 = function13;
                                }
                            }
                        }
                    }
                    final String str72 = str3;
                    final String str82 = str4;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                str4 = str2;
                i6 = i2 & 16;
                if (i6 != 0) {
                }
                function12 = function1;
                i7 = i3;
                if ((i7 & 9363) != 9362) {
                }
                final String str722 = str3;
                final String str822 = str4;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            str3 = str;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            str4 = str2;
            i6 = i2 & 16;
            if (i6 != 0) {
            }
            function12 = function1;
            i7 = i3;
            if ((i7 & 9363) != 9362) {
            }
            final String str7222 = str3;
            final String str8222 = str4;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        str3 = str;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        str4 = str2;
        i6 = i2 & 16;
        if (i6 != 0) {
        }
        function12 = function1;
        i7 = i3;
        if ((i7 & 9363) != 9362) {
        }
        final String str72222 = str3;
        final String str82222 = str4;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppInfo$lambda$5$lambda$4$lambda$3(Function1 function1) {
        function1.invoke(DevMenuAction.Close.INSTANCE);
        return Unit.INSTANCE;
    }

    public static final void AppInfoPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1799540755);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AppInfoPreview)84@2476L210:AppInfo.kt#aaq0h9");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1799540755, i, -1, "expo.modules.devmenu.compose.ui.AppInfoPreview (AppInfo.kt:83)");
            }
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 400737957, "C85@2489L73,90@2568L39,92@2613L69:AppInfo.kt#aaq0h9");
            AppInfo("Expo App", null, SimpleSignInService.SDK_VERSION, null, null, composerStartRestartGroup, 390, 26);
            SpacerKt.m14057SpacerorJrPs(0.0f, SizeKt.m1220size3ABfNKs(Modifier.INSTANCE, Dp.m7925constructorimpl(30)), composerStartRestartGroup, 48, 1);
            AppInfo("Expo App", null, null, SimpleSignInService.SDK_VERSION, null, composerStartRestartGroup, 3078, 22);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.AppInfoKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppInfoKt.AppInfoPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
