package expo.modules.devmenu.compose.primitives;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: Divider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Divider", "", "thickness", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/Color;", "Divider-kbKKJSQ", "(FJLandroidx/compose/runtime/Composer;II)V", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DividerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Divider_kbKKJSQ$lambda$2(float f, long j, int i, int i2, Composer composer, int i3) {
        m14056DividerkbKKJSQ(f, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ed  */
    /* JADX INFO: renamed from: Divider-kbKKJSQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m14056DividerkbKKJSQ(final float f, final long j, Composer composer, final int i, final int i2) {
        int i3;
        boolean z;
        boolean z2;
        Object objRememberedValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(1102915138);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Divider)P(1:c#ui.unit.Dp,0:c#ui.graphics.Color)17@615L185,17@565L235:Divider.kt#k98qbf");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && composerStartRestartGroup.changed(j)) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "15@537L6");
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (i4 != 0) {
                    f = Dp.INSTANCE.m7943getHairlineD9Ej5fM();
                }
                if ((i2 & 2) != 0) {
                    j = NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBorder().getDefault();
                    i3 &= -113;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1102915138, i3, -1, "expo.modules.devmenu.compose.primitives.Divider (Divider.kt:16)");
                }
                z = true;
                Modifier modifierM1206height3ABfNKs = SizeKt.m1206height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Divider.kt#9igjgp");
                boolean z3 = (i3 & 14) != 4;
                if ((((i3 & 112) ^ 48) > 32 || !composerStartRestartGroup.changed(j)) && (i3 & 48) != 32) {
                    z = false;
                }
                z2 = z3 | z;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: expo.modules.devmenu.compose.primitives.DividerKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DividerKt.Divider_kbKKJSQ$lambda$1$lambda$0(f, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                CanvasKt.Canvas(modifierM1206height3ABfNKs, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                z = true;
                Modifier modifierM1206height3ABfNKs2 = SizeKt.m1206height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Divider.kt#9igjgp");
                if ((i3 & 14) != 4) {
                }
                if (((i3 & 112) ^ 48) > 32) {
                    z = false;
                    z2 = z3 | z;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new Function1() { // from class: expo.modules.devmenu.compose.primitives.DividerKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DividerKt.Divider_kbKKJSQ$lambda$1$lambda$0(f, j, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        composerStartRestartGroup.endReplaceGroup();
                        CanvasKt.Canvas(modifierM1206height3ABfNKs2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                } else {
                    z = false;
                    z2 = z3 | z;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z2) {
                    }
                }
            }
        }
        final float f2 = f;
        final long j2 = j;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: expo.modules.devmenu.compose.primitives.DividerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DividerKt.Divider_kbKKJSQ$lambda$2(f2, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Divider_kbKKJSQ$lambda$1$lambda$0(float f, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo755toPx0680j_4(f);
        float f3 = 2;
        DrawScope.m5741drawLineNGM6Ib0$default(Canvas, j, Offset.m4924constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Canvas.mo755toPx0680j_4(f) / f3)) & BodyPartID.bodyIdMax)), Offset.m4924constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5755getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Canvas.mo755toPx0680j_4(f) / f3)) & BodyPartID.bodyIdMax)), f2, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }
}
