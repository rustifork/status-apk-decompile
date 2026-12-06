package expo.modules.devmenu.compose.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import com.composeunstyled.ButtonKt;
import expo.modules.core.utilities.EmulatorUtilities;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import expo.modules.devmenu.compose.primitives.SpacerKt;
import expo.modules.devmenu.compose.primitives.TextKt;
import expo.modules.devmenu.compose.ripple.RippleFactoryKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Onboarding.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\t"}, d2 = {"SimulatorMessage", "", "(Landroidx/compose/runtime/Composer;I)V", "DeviceMessage", "Onboarding", "onOnboardingFinished", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OnboardingPreview", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OnboardingKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceMessage$lambda$4(int i, Composer composer, int i2) {
        DeviceMessage(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Onboarding$lambda$9(Function0 function0, int i, int i2, Composer composer, int i3) {
        Onboarding(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingPreview$lambda$10(int i, Composer composer, int i2) {
        OnboardingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimulatorMessage$lambda$3(int i, Composer composer, int i2) {
        SimulatorMessage(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SimulatorMessage(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(875349543);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SimulatorMessage)38@1451L24:Onboarding.kt#aaq0h9");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(875349543, i, -1, "expo.modules.devmenu.compose.ui.SimulatorMessage (Onboarding.kt:25)");
            }
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            builder.append("You can press ");
            int iPushStyle = builder.pushStyle(new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null));
            try {
                builder.append("⌘ + m");
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                builder.append(" on macOS or ");
                iPushStyle = builder.pushStyle(new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null));
                try {
                    builder.append("Ctrl + m");
                    Unit unit2 = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    builder.append(" on other platforms to get back to it at any time.");
                    TextKt.m14060NewTextnUFttAo(builder.toAnnotatedString(), (TextStyle) null, 0L, 0, false, 0, (Modifier) null, composerStartRestartGroup, 0, 126);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.OnboardingKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingKt.SimulatorMessage$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void DeviceMessage(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-867485547);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DeviceMessage)43@1515L123:Onboarding.kt#aaq0h9");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-867485547, i, -1, "expo.modules.devmenu.compose.ui.DeviceMessage (Onboarding.kt:42)");
            }
            TextKt.m14061NewTextnUFttAo("You can shake your device or long press anywhere on the screen with three fingers to get back to it at any time.", (TextStyle) null, 0L, 0, false, 0, (Modifier) null, composerStartRestartGroup, 6, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.OnboardingKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingKt.DeviceMessage$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Onboarding(Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Function0<Unit> function02;
        int i3;
        Function0<Unit> function03;
        final Function0<Unit> function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(-184766711);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Onboarding)47@1704L2,48@1729L52,52@1847L6,53@1914L7,53@1950L7,50@1785L1186:Onboarding.kt#aaq0h9");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            function02 = function0;
        } else if ((i & 6) == 0) {
            function02 = function0;
            i3 = i | (composerStartRestartGroup.changedInstance(function02) ? 4 : 2);
        } else {
            function02 = function0;
            i3 = i;
        }
        if ((i3 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Onboarding.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: expo.modules.devmenu.compose.ui.OnboardingKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function03 = (Function0) objRememberedValue;
            } else {
                function03 = function02;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-184766711, i3, -1, "expo.modules.devmenu.compose.ui.Onboarding (Onboarding.kt:47)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Onboarding.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = Boolean.valueOf(EmulatorUtilities.INSTANCE.isRunningOnEmulator());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            boolean zBooleanValue = ((Boolean) objRememberedValue2).booleanValue();
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM1169paddingVpY3zN4 = PaddingKt.m1169paddingVpY3zN4(BackgroundKt.m593backgroundbw27NRU$default(Modifier.INSTANCE, NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBackground().getDefault(), null, 2, null), NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14047get3D9Ej5fM(), NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14046get2D9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1169paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1650260242, "C55@1973L114,59@2112L7,59@2093L31,67@2239L7,67@2220L31,71@2348L12,72@2402L6,73@2483L6,69@2257L673,91@2955L7,91@2936L31:Onboarding.kt#aaq0h9");
            int i5 = i3;
            TextKt.m14061NewTextnUFttAo("This is the developer menu. It gives you access to useful tools in your development builds.", (TextStyle) null, 0L, 0, false, 0, (Modifier) null, composerStartRestartGroup, 6, 126);
            SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14046get2D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
            if (!zBooleanValue) {
                composerStartRestartGroup.startReplaceGroup(-1650117550);
                ComposerKt.sourceInformation(composerStartRestartGroup, "62@2155L15");
                DeviceMessage(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1650082737);
                ComposerKt.sourceInformation(composerStartRestartGroup, "64@2190L18");
                SimulatorMessage(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14047get3D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
            function04 = function03;
            ButtonKt.m9853ButtonY0X4mI(function04, false, RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(NewAppTheme.INSTANCE.getBorderRadius(composerStartRestartGroup, 6).m14007getMdD9Ej5fM()), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getButtons().getPrimary().m14026getBackground0d7_KjU(), 0L, null, 0L, 0.0f, null, 0, RippleFactoryKt.m14072rippleH2RKhps$default(false, 0.0f, NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getButtons().getPrimary().m14027getForeground0d7_KjU(), 3, null), null, null, null, ComposableSingletons$OnboardingKt.INSTANCE.getLambda$562906401$expo_dev_menu_release(), composerStartRestartGroup, i5 & 14, 24576, 15346);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.m14057SpacerorJrPs(NewAppTheme.INSTANCE.getSpacing(composerStartRestartGroup, 6).m14046get2D9Ej5fM(), null, composerStartRestartGroup, 0, 2);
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
            function04 = function02;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.OnboardingKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingKt.Onboarding$lambda$9(function04, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OnboardingPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1790909113);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(OnboardingPreview)98@3047L12:Onboarding.kt#aaq0h9");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1790909113, i, -1, "expo.modules.devmenu.compose.ui.OnboardingPreview (Onboarding.kt:97)");
            }
            Onboarding(null, composerStartRestartGroup, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.ui.OnboardingKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingKt.OnboardingPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
