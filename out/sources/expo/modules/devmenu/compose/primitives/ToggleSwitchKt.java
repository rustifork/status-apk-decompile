package expo.modules.devmenu.compose.primitives;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ToggleSwitch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"ToggleSwitch", "", "isToggled", "", "onToggled", "Lkotlin/Function1;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "expo-dev-menu_release", "animatedBackgroundColor", "Landroidx/compose/ui/graphics/Color;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToggleSwitchKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleSwitch$lambda$1(boolean z, Function1 function1, int i, int i2, Composer composer, int i3) {
        ToggleSwitch(z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ToggleSwitch(final boolean z, Function1<? super Boolean, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super Boolean, Unit> function12;
        int i4;
        long jColor;
        final Function1<? super Boolean, Unit> function13;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-138368786);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ToggleSwitch)24@915L200,39@1228L12,36@1119L427:ToggleSwitch.kt#k98qbf");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                function12 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function12) ? 32 : 16;
            }
            i4 = i3;
            if ((i4 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                Function1<? super Boolean, Unit> function14 = i5 == 0 ? null : function12;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-138368786, i4, -1, "expo.modules.devmenu.compose.primitives.ToggleSwitch (ToggleSwitch.kt:23)");
                }
                composerStartRestartGroup.startReplaceGroup(171587961);
                ComposerKt.sourceInformation(composerStartRestartGroup, "28@1016L11");
                if (!z) {
                    jColor = ColorKt.Color(4281648985L);
                } else if (NewAppTheme.INSTANCE.isDarkTheme(composerStartRestartGroup, 6)) {
                    jColor = ColorKt.Color(4282795590L);
                } else {
                    jColor = ColorKt.Color(4293519851L);
                }
                composerStartRestartGroup.endReplaceGroup();
                State<Color> stateM456animateColorAsStateeuL9pac = SingleValueAnimationKt.m456animateColorAsStateeuL9pac(jColor, null, null, null, composerStartRestartGroup, 0, 14);
                RoundedCornerShape roundedCornerShapeM1533RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(NewAppTheme.INSTANCE.getBorderRadius(composerStartRestartGroup, 6).m14005getFullD9Ej5fM());
                long jToggleSwitch$lambda$0 = ToggleSwitch$lambda$0(stateM456animateColorAsStateeuL9pac);
                function13 = function14;
                com.composeunstyled.ToggleSwitchKt.m9924ToggleSwitchYod850M(z, SizeKt.m1225width3ABfNKs(Modifier.INSTANCE, Dp.m7925constructorimpl(52)), function13, false, roundedCornerShapeM1533RoundedCornerShape0680j_4, jToggleSwitch$lambda$0, null, null, null, ComposableSingletons$ToggleSwitchKt.INSTANCE.getLambda$773325232$expo_dev_menu_release(), composerStartRestartGroup, (i4 & 14) | 805306416 | ((i4 << 3) & 896), 456);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function13 = function12;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.primitives.ToggleSwitchKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ToggleSwitchKt.ToggleSwitch$lambda$1(z, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        function12 = function1;
        i4 = i3;
        if ((i4 & 19) == 18) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            composerStartRestartGroup.startReplaceGroup(171587961);
            ComposerKt.sourceInformation(composerStartRestartGroup, "28@1016L11");
            if (!z) {
            }
            composerStartRestartGroup.endReplaceGroup();
            State<Color> stateM456animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m456animateColorAsStateeuL9pac(jColor, null, null, null, composerStartRestartGroup, 0, 14);
            RoundedCornerShape roundedCornerShapeM1533RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(NewAppTheme.INSTANCE.getBorderRadius(composerStartRestartGroup, 6).m14005getFullD9Ej5fM());
            long jToggleSwitch$lambda$02 = ToggleSwitch$lambda$0(stateM456animateColorAsStateeuL9pac2);
            function13 = function14;
            com.composeunstyled.ToggleSwitchKt.m9924ToggleSwitchYod850M(z, SizeKt.m1225width3ABfNKs(Modifier.INSTANCE, Dp.m7925constructorimpl(52)), function13, false, roundedCornerShapeM1533RoundedCornerShape0680j_42, jToggleSwitch$lambda$02, null, null, null, ComposableSingletons$ToggleSwitchKt.INSTANCE.getLambda$773325232$expo_dev_menu_release(), composerStartRestartGroup, (i4 & 14) | 805306416 | ((i4 << 3) & 896), 456);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    private static final long ToggleSwitch$lambda$0(State<Color> state) {
        return state.getValue().m5186unboximpl();
    }
}
