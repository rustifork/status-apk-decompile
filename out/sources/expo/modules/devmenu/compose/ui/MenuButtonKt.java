package expo.modules.devmenu.compose.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.profileinstaller.ProfileVerifier;
import com.composeunstyled.ButtonKt;
import com.facebook.react.uimanager.ViewProps;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import expo.modules.devmenu.compose.primitives.SpacerKt;
import expo.modules.devmenu.compose.primitives.SurfaceKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuButton.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009e\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001j\u0004\u0018\u0001`\b¢\u0006\u0002\b\u00032\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001j\u0004\u0018\u0001`\b¢\u0006\u0002\b\u00032\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001j\u0004\u0018\u0001`\b¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\u0012* \u0010\u0000\"\r\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u00032\r\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u0003¨\u0006\u0013"}, d2 = {"NewMenuButtonComposable", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "NewMenuButton", "modifier", "Landroidx/compose/ui/Modifier;", RewardPlus.ICON, "Lexpo/modules/devmenu/compose/ui/NewMenuButtonComposable;", "content", "rightComponent", "withSurface", "", "enabled", "spacedBy", "Landroidx/compose/ui/unit/Dp;", ViewProps.ON_CLICK, "NewMenuButton-0vH8DBg", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MenuButtonKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NewMenuButton_0vH8DBg$lambda$3(Modifier modifier, Function2 function2, Function2 function22, Function2 function23, boolean z, boolean z2, float f, Function0 function0, int i, int i2, Composer composer, int i3) {
        m14103NewMenuButton0vH8DBg(modifier, function2, function22, function23, z, z2, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121  */
    /* JADX INFO: renamed from: NewMenuButton-0vH8DBg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m14103NewMenuButton0vH8DBg(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function2<? super Composer, ? super Integer, Unit> function23, boolean z, boolean z2, float f, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function2<? super Composer, ? super Integer, Unit> function24;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function25;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function26;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9;
        Modifier.Companion companion;
        boolean z4;
        float fM14046get2D9Ej5fM;
        Function0<Unit> function02;
        final float f2;
        Composer composer2;
        Modifier modifier3;
        boolean z5;
        final Modifier modifier4;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        final Function2<? super Composer, ? super Integer, Unit> function28;
        final Function0<Unit> function03;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1274812819);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NewMenuButton)P(3,2!1,5,7!1,6:c#ui.unit.Dp)31@1156L509:MenuButton.kt#aaq0h9");
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                function24 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function24) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    function25 = function22;
                    i3 |= composerStartRestartGroup.changedInstance(function25) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        function26 = function23;
                        i3 |= composerStartRestartGroup.changedInstance(function26) ? 2048 : 1024;
                    }
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else {
                        if ((i & 24576) == 0) {
                            z3 = z;
                            i3 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
                        }
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
                        }
                        if ((i & 1572864) == 0) {
                            i3 |= ((i2 & 64) == 0 && composerStartRestartGroup.changed(f)) ? 1048576 : 524288;
                        }
                        i8 = i2 & 128;
                        if (i8 == 0) {
                            if ((i & 12582912) == 0) {
                                i9 = i8;
                                i3 |= composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
                            }
                            if ((i3 & 4793491) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.startDefaults();
                                ComposerKt.sourceInformation(composerStartRestartGroup, "28@1075L7,29@1112L2");
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    companion = i10 == 0 ? Modifier.INSTANCE : modifier2;
                                    if (i11 != 0) {
                                        function24 = null;
                                    }
                                    if (i4 != 0) {
                                        function25 = null;
                                    }
                                    if (i5 != 0) {
                                        function26 = null;
                                    }
                                    if (i6 != 0) {
                                        z3 = true;
                                    }
                                    z4 = i7 == 0 ? true : z2;
                                    if ((i2 & 64) == 0) {
                                        fM14046get2D9Ej5fM = NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14046get2D9Ej5fM();
                                        i3 &= -3670017;
                                    } else {
                                        fM14046get2D9Ej5fM = f;
                                    }
                                    if (i9 == 0) {
                                        composerStartRestartGroup.startReplaceGroup(1849434622);
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):MenuButton.kt#9igjgp");
                                        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = new Function0() { // from class: expo.modules.devmenu.compose.ui.MenuButtonKt$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                        }
                                        function02 = (Function0) objRememberedValue;
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        function02 = function0;
                                    }
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i2 & 64) != 0) {
                                        i3 &= -3670017;
                                    }
                                    fM14046get2D9Ej5fM = f;
                                    function02 = function0;
                                    companion = modifier2;
                                    z4 = z2;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1274812819, i3, -1, "expo.modules.devmenu.compose.ui.NewMenuButton (MenuButton.kt:30)");
                                }
                                final boolean z7 = z4;
                                final float f3 = fM14046get2D9Ej5fM;
                                final Function2<? super Composer, ? super Integer, Unit> function29 = function24;
                                final Function0<Unit> function04 = function02;
                                final Function2<? super Composer, ? super Integer, Unit> function210 = function25;
                                final Function2<? super Composer, ? super Integer, Unit> function211 = function26;
                                f2 = f3;
                                final ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1213582955, true, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.MenuButtonKt$NewMenuButton$contentComponent$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i12) {
                                        ComposerKt.sourceInformation(composer3, "C32@1207L454,32@1162L499:MenuButton.kt#aaq0h9");
                                        if ((i12 & 3) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1213582955, i12, -1, "expo.modules.devmenu.compose.ui.NewMenuButton.<anonymous> (MenuButton.kt:32)");
                                        }
                                        Function0<Unit> function05 = function04;
                                        boolean z8 = z7;
                                        final float f4 = f3;
                                        final Function2<Composer, Integer, Unit> function212 = function29;
                                        final Function2<Composer, Integer, Unit> function213 = function210;
                                        final Function2<Composer, Integer, Unit> function214 = function211;
                                        ButtonKt.m9853ButtonY0X4mI(function05, z8, null, 0L, 0L, null, 0L, 0.0f, null, 0, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-258172871, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.MenuButtonKt$NewMenuButton$contentComponent$1.1
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                                invoke(rowScope, composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(RowScope Button, Composer composer4, int i13) {
                                                Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                                ComposerKt.sourceInformation(composer4, "C37@1402L6,38@1459L7,33@1215L440:MenuButton.kt#aaq0h9");
                                                if ((i13 & 17) == 16 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-258172871, i13, -1, "expo.modules.devmenu.compose.ui.NewMenuButton.<anonymous>.<anonymous> (MenuButton.kt:33)");
                                                }
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Arrangement.HorizontalOrVertical horizontalOrVerticalM1027spacedBy0680j_4 = Arrangement.INSTANCE.m1027spacedBy0680j_4(f4);
                                                Modifier modifierM1224sizeInqDBjuR0$default = SizeKt.m1224sizeInqDBjuR0$default(PaddingKt.m1168padding3ABfNKs(BackgroundKt.m593backgroundbw27NRU$default(Modifier.INSTANCE, NewAppTheme.INSTANCE.getColors(composer4, 6).getBackground().getSubtle(), null, 2, null), NewAppTheme.INSTANCE.getSpacing(composer4, 6).m14047get3D9Ej5fM()), 0.0f, Dp.m7925constructorimpl(32), 0.0f, 0.0f, 13, null);
                                                Function2<Composer, Integer, Unit> function215 = function212;
                                                Function2<Composer, Integer, Unit> function216 = function213;
                                                Function2<Composer, Integer, Unit> function217 = function214;
                                                ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1027spacedBy0680j_4, centerVertically, composer4, 48);
                                                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                                                CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM1224sizeInqDBjuR0$default);
                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!(composer4.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer4.startReusableNode();
                                                if (composer4.getInserting()) {
                                                    composer4.createNode(constructor);
                                                } else {
                                                    composer4.useNode();
                                                }
                                                Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer4);
                                                Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                                                    composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                                                    composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                                                }
                                                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart(composer4, 1255250902, "C43@1576L38:MenuButton.kt#aaq0h9");
                                                composer4.startReplaceGroup(594681373);
                                                ComposerKt.sourceInformation(composer4, "41@1533L8");
                                                if (function215 != null) {
                                                    function215.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                composer4.startReplaceGroup(594682205);
                                                ComposerKt.sourceInformation(composer4, "42@1559L8");
                                                if (function216 != null) {
                                                    function216.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                SpacerKt.m14057SpacerorJrPs(0.0f, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer4, 0, 1);
                                                composer4.startReplaceGroup(594684765);
                                                ComposerKt.sourceInformation(composer4, "44@1639L8");
                                                if (function217 != null) {
                                                    function217.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                composer4.endNode();
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer3, 54), composer3, 0, 24576, 16380);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                if (!z3) {
                                    composerStartRestartGroup.startReplaceGroup(-1846964439);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "51@1741L12,53@1790L32,50@1692L130");
                                    modifier3 = companion;
                                    SurfaceKt.m14058RoundedSurfaceOu1YvPQ(modifier3, NewAppTheme.INSTANCE.getBorderRadius(composerStartRestartGroup, 6).m14010getXlD9Ej5fM(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-1451468391, true, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.MenuButtonKt$NewMenuButton$2
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i12) {
                                            ComposerKt.sourceInformation(composer3, "C54@1798L18:MenuButton.kt#aaq0h9");
                                            if ((i12 & 3) == 2 && composer3.getSkipping()) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1451468391, i12, -1, "expo.modules.devmenu.compose.ui.NewMenuButton.<anonymous> (MenuButton.kt:54)");
                                            }
                                            composableLambdaRememberComposableLambda.invoke(composer3, 6);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 24576, 12);
                                    composer2 = composerStartRestartGroup;
                                    composer2.endReplaceGroup();
                                    z5 = z7;
                                } else {
                                    Modifier modifier5 = companion;
                                    composer2 = composerStartRestartGroup;
                                    composer2.startReplaceGroup(-1846821870);
                                    ComposerKt.sourceInformation(composer2, "57@1838L57");
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifier5);
                                    modifier3 = modifier5;
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    z5 = z7;
                                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                                    if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                                        composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                                        composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                                    }
                                    Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer2, -177405638, "C58@1871L18:MenuButton.kt#aaq0h9");
                                    composableLambdaRememberComposableLambda.invoke(composer2, 6);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier4 = modifier3;
                                function27 = function24;
                                function28 = function25;
                                function03 = function04;
                                z6 = z5;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                f2 = f;
                                composer2 = composerStartRestartGroup;
                                modifier4 = modifier2;
                                function27 = function24;
                                function28 = function25;
                                z6 = z2;
                                function03 = function0;
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function212 = function26;
                            final boolean z8 = z3;
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.MenuButtonKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return MenuButtonKt.NewMenuButton_0vH8DBg$lambda$3(modifier4, function27, function28, function212, z8, z6, f2, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i3 |= 12582912;
                        i9 = i8;
                        if ((i3 & 4793491) == 4793490) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "28@1075L7,29@1112L2");
                            if ((i & 1) != 0) {
                                if (i10 == 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (i4 != 0) {
                                }
                                if (i5 != 0) {
                                }
                                if (i6 != 0) {
                                }
                                if (i7 == 0) {
                                }
                                if ((i2 & 64) == 0) {
                                }
                                if (i9 == 0) {
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                final boolean z72 = z4;
                                final float f32 = fM14046get2D9Ej5fM;
                                final Function2<? super Composer, ? super Integer, Unit> function292 = function24;
                                final Function0<Unit> function042 = function02;
                                final Function2<? super Composer, ? super Integer, Unit> function2102 = function25;
                                final Function2<? super Composer, ? super Integer, Unit> function2112 = function26;
                                f2 = f32;
                                final Function2<? super Composer, ? super Integer, Unit> composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1213582955, true, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.MenuButtonKt$NewMenuButton$contentComponent$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i12) {
                                        ComposerKt.sourceInformation(composer3, "C32@1207L454,32@1162L499:MenuButton.kt#aaq0h9");
                                        if ((i12 & 3) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1213582955, i12, -1, "expo.modules.devmenu.compose.ui.NewMenuButton.<anonymous> (MenuButton.kt:32)");
                                        }
                                        Function0<Unit> function05 = function042;
                                        boolean z82 = z72;
                                        final float f4 = f32;
                                        final Function2<? super Composer, ? super Integer, Unit> function2122 = function292;
                                        final Function2<? super Composer, ? super Integer, Unit> function213 = function2102;
                                        final Function2<? super Composer, ? super Integer, Unit> function214 = function2112;
                                        ButtonKt.m9853ButtonY0X4mI(function05, z82, null, 0L, 0L, null, 0L, 0.0f, null, 0, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-258172871, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.MenuButtonKt$NewMenuButton$contentComponent$1.1
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                                invoke(rowScope, composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(RowScope Button, Composer composer4, int i13) {
                                                Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                                ComposerKt.sourceInformation(composer4, "C37@1402L6,38@1459L7,33@1215L440:MenuButton.kt#aaq0h9");
                                                if ((i13 & 17) == 16 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-258172871, i13, -1, "expo.modules.devmenu.compose.ui.NewMenuButton.<anonymous>.<anonymous> (MenuButton.kt:33)");
                                                }
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Arrangement.HorizontalOrVertical horizontalOrVerticalM1027spacedBy0680j_4 = Arrangement.INSTANCE.m1027spacedBy0680j_4(f4);
                                                Modifier modifierM1224sizeInqDBjuR0$default = SizeKt.m1224sizeInqDBjuR0$default(PaddingKt.m1168padding3ABfNKs(BackgroundKt.m593backgroundbw27NRU$default(Modifier.INSTANCE, NewAppTheme.INSTANCE.getColors(composer4, 6).getBackground().getSubtle(), null, 2, null), NewAppTheme.INSTANCE.getSpacing(composer4, 6).m14047get3D9Ej5fM()), 0.0f, Dp.m7925constructorimpl(32), 0.0f, 0.0f, 13, null);
                                                Function2<Composer, Integer, Unit> function215 = function2122;
                                                Function2<Composer, Integer, Unit> function216 = function213;
                                                Function2<Composer, Integer, Unit> function217 = function214;
                                                ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1027spacedBy0680j_4, centerVertically, composer4, 48);
                                                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                                                CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, modifierM1224sizeInqDBjuR0$default);
                                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!(composer4.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer4.startReusableNode();
                                                if (composer4.getInserting()) {
                                                    composer4.createNode(constructor2);
                                                } else {
                                                    composer4.useNode();
                                                }
                                                Composer composerM4495constructorimpl2 = Updater.m4495constructorimpl(composer4);
                                                Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (composerM4495constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                                                    composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(iHashCode2));
                                                    composerM4495constructorimpl2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                                                }
                                                Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart(composer4, 1255250902, "C43@1576L38:MenuButton.kt#aaq0h9");
                                                composer4.startReplaceGroup(594681373);
                                                ComposerKt.sourceInformation(composer4, "41@1533L8");
                                                if (function215 != null) {
                                                    function215.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                composer4.startReplaceGroup(594682205);
                                                ComposerKt.sourceInformation(composer4, "42@1559L8");
                                                if (function216 != null) {
                                                    function216.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                SpacerKt.m14057SpacerorJrPs(0.0f, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer4, 0, 1);
                                                composer4.startReplaceGroup(594684765);
                                                ComposerKt.sourceInformation(composer4, "44@1639L8");
                                                if (function217 != null) {
                                                    function217.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                composer4.endNode();
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer3, 54), composer3, 0, 24576, 16380);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                if (!z3) {
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier4 = modifier3;
                                function27 = function24;
                                function28 = function25;
                                function03 = function042;
                                z6 = z5;
                            }
                        }
                        final Function2 function2122 = function26;
                        final boolean z82 = z3;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    z3 = z;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    if ((i & 1572864) == 0) {
                    }
                    i8 = i2 & 128;
                    if (i8 == 0) {
                    }
                    i9 = i8;
                    if ((i3 & 4793491) == 4793490) {
                    }
                    final Function2 function21222 = function26;
                    final boolean z822 = z3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                function26 = function23;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                z3 = z;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                if ((i & 1572864) == 0) {
                }
                i8 = i2 & 128;
                if (i8 == 0) {
                }
                i9 = i8;
                if ((i3 & 4793491) == 4793490) {
                }
                final Function2 function212222 = function26;
                final boolean z8222 = z3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            function25 = function22;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function26 = function23;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            z3 = z;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            if ((i & 1572864) == 0) {
            }
            i8 = i2 & 128;
            if (i8 == 0) {
            }
            i9 = i8;
            if ((i3 & 4793491) == 4793490) {
            }
            final Function2 function2122222 = function26;
            final boolean z82222 = z3;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        function24 = function2;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function25 = function22;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function26 = function23;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        z3 = z;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        if ((i & 1572864) == 0) {
        }
        i8 = i2 & 128;
        if (i8 == 0) {
        }
        i9 = i8;
        if ((i3 & 4793491) == 4793490) {
        }
        final Function2 function21222222 = function26;
        final boolean z822222 = z3;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
