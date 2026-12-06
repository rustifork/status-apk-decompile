package com.composables.core;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import com.composeunstyled.UtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: Separators.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\t\u001a1\u0010\f\u001a\u00020\u0001*\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\f\u001a\u00020\u0001*\u00020\u00102\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u0011¨\u0006\u0012"}, d2 = {"HorizontalSeparator", "", "color", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "thickness", "Landroidx/compose/ui/unit/Dp;", "HorizontalSeparator-DxzAY5Q", "(JLandroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "VerticalSeparator", "VerticalSeparator-DxzAY5Q", "Separator", "Landroidx/compose/foundation/layout/ColumnScope;", "Separator-MBs18nI", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/RowScope;", "(Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SeparatorsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalSeparator_DxzAY5Q$lambda$2(long j, Modifier modifier, float f, int i, int i2, Composer composer, int i3) {
        m9774HorizontalSeparatorDxzAY5Q(j, modifier, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Separator_MBs18nI$lambda$6(ColumnScope columnScope, Modifier modifier, long j, float f, int i, int i2, Composer composer, int i3) {
        m9775SeparatorMBs18nI(columnScope, modifier, j, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Separator_MBs18nI$lambda$7(RowScope rowScope, Modifier modifier, long j, float f, int i, int i2, Composer composer, int i3) {
        m9776SeparatorMBs18nI(rowScope, modifier, j, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalSeparator_DxzAY5Q$lambda$5(long j, Modifier modifier, float f, int i, int i2, Composer composer, int i3) {
        m9777VerticalSeparatorDxzAY5Q(j, modifier, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: HorizontalSeparator-DxzAY5Q, reason: not valid java name */
    public static final void m9774HorizontalSeparatorDxzAY5Q(final long j, Modifier modifier, final float f, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-164002995);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i5 != 0) {
                f = Dp.INSTANCE.m7943getHairlineD9Ej5fM();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-164002995, i3, -1, "com.composables.core.HorizontalSeparator (Separators.kt:41)");
            }
            Modifier modifierM1206height3ABfNKs = SizeKt.m1206height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), f);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z = ((i3 & 896) == 256) | ((i3 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.composables.core.SeparatorsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SeparatorsKt.HorizontalSeparator_DxzAY5Q$lambda$1$lambda$0(f, j, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierM1206height3ABfNKs, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        final float f2 = f;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.SeparatorsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SeparatorsKt.HorizontalSeparator_DxzAY5Q$lambda$2(j, modifier2, f2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalSeparator_DxzAY5Q$lambda$1$lambda$0(float f, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo755toPx0680j_4(f);
        float f3 = 2;
        DrawScope.m5741drawLineNGM6Ib0$default(Canvas, j, Offset.m4924constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Canvas.mo755toPx0680j_4(f) / f3)) & BodyPartID.bodyIdMax)), Offset.m4924constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5755getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Canvas.mo755toPx0680j_4(f) / f3)) & BodyPartID.bodyIdMax)), f2, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: VerticalSeparator-DxzAY5Q, reason: not valid java name */
    public static final void m9777VerticalSeparatorDxzAY5Q(final long j, Modifier modifier, final float f, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1185769697);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i5 != 0) {
                f = Dp.INSTANCE.m7943getHairlineD9Ej5fM();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1185769697, i3, -1, "com.composables.core.VerticalSeparator (Separators.kt:82)");
            }
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m1225width3ABfNKs(modifier, f), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z = ((i3 & 896) == 256) | ((i3 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.composables.core.SeparatorsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SeparatorsKt.VerticalSeparator_DxzAY5Q$lambda$4$lambda$3(f, j, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxHeight$default, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        final float f2 = f;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.SeparatorsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SeparatorsKt.VerticalSeparator_DxzAY5Q$lambda$5(j, modifier2, f2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalSeparator_DxzAY5Q$lambda$4$lambda$3(float f, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo755toPx0680j_4(f);
        float f3 = 2;
        DrawScope.m5741drawLineNGM6Ib0$default(Canvas, j, Offset.m4924constructorimpl((((long) Float.floatToRawIntBits(Canvas.mo755toPx0680j_4(f) / f3)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & BodyPartID.bodyIdMax)), Offset.m4924constructorimpl((((long) Float.floatToRawIntBits(Canvas.mo755toPx0680j_4(f) / f3)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5755getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax)), f2, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Separator-MBs18nI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9775SeparatorMBs18nI(final ColumnScope Separator, Modifier modifier, long j, float f, Composer composer, final int i, final int i2) {
        int i3;
        final long jM5186unboximpl;
        float f2;
        Modifier modifier2;
        float fM7943getHairlineD9Ej5fM;
        final Modifier modifier3;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(Separator, "$this$Separator");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2024481017);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 48;
        } else if ((i & 48) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if ((i & 384) == 0) {
            if ((i2 & 2) == 0) {
                jM5186unboximpl = j;
                int i5 = composerStartRestartGroup.changed(jM5186unboximpl) ? 256 : 128;
                i3 |= i5;
            } else {
                jM5186unboximpl = j;
            }
            i3 |= i5;
        } else {
            jM5186unboximpl = j;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                i3 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
            }
            if ((i3 & 1169) == 1168 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -897;
                    }
                } else {
                    if (i4 != 0) {
                        modifier = Modifier.INSTANCE;
                    }
                    if ((i2 & 2) != 0) {
                        ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localContentColor);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                        i3 &= -897;
                    }
                    if (i6 == 0) {
                        modifier2 = modifier;
                        fM7943getHairlineD9Ej5fM = Dp.INSTANCE.m7943getHairlineD9Ej5fM();
                    }
                    long j2 = jM5186unboximpl;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2024481017, i3, -1, "com.composables.core.Separator (Separators.kt:123)");
                    }
                    m9774HorizontalSeparatorDxzAY5Q(j2, modifier2, fM7943getHairlineD9Ej5fM, composerStartRestartGroup, ((i3 >> 6) & 14) | (i3 & 112) | ((i3 >> 3) & 896), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    jM5186unboximpl = j2;
                    modifier3 = modifier2;
                    f3 = fM7943getHairlineD9Ej5fM;
                }
                modifier2 = modifier;
                fM7943getHairlineD9Ej5fM = f2;
                long j22 = jM5186unboximpl;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                m9774HorizontalSeparatorDxzAY5Q(j22, modifier2, fM7943getHairlineD9Ej5fM, composerStartRestartGroup, ((i3 >> 6) & 14) | (i3 & 112) | ((i3 >> 3) & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                jM5186unboximpl = j22;
                modifier3 = modifier2;
                f3 = fM7943getHairlineD9Ej5fM;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier;
                f3 = f2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.SeparatorsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SeparatorsKt.Separator_MBs18nI$lambda$6(Separator, modifier3, jM5186unboximpl, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 3072;
        f2 = f;
        if ((i3 & 1169) == 1168) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i4 != 0) {
                }
                if ((i2 & 2) != 0) {
                }
                if (i6 == 0) {
                    modifier2 = modifier;
                    fM7943getHairlineD9Ej5fM = f2;
                }
                long j222 = jM5186unboximpl;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                m9774HorizontalSeparatorDxzAY5Q(j222, modifier2, fM7943getHairlineD9Ej5fM, composerStartRestartGroup, ((i3 >> 6) & 14) | (i3 & 112) | ((i3 >> 3) & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                jM5186unboximpl = j222;
                modifier3 = modifier2;
                f3 = fM7943getHairlineD9Ej5fM;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Separator-MBs18nI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9776SeparatorMBs18nI(final RowScope Separator, Modifier modifier, long j, float f, Composer composer, final int i, final int i2) {
        int i3;
        final long jM5186unboximpl;
        float f2;
        Modifier modifier2;
        float fM7943getHairlineD9Ej5fM;
        final Modifier modifier3;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(Separator, "$this$Separator");
        Composer composerStartRestartGroup = composer.startRestartGroup(408838639);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 48;
        } else if ((i & 48) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if ((i & 384) == 0) {
            if ((i2 & 2) == 0) {
                jM5186unboximpl = j;
                int i5 = composerStartRestartGroup.changed(jM5186unboximpl) ? 256 : 128;
                i3 |= i5;
            } else {
                jM5186unboximpl = j;
            }
            i3 |= i5;
        } else {
            jM5186unboximpl = j;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                i3 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
            }
            if ((i3 & 1169) == 1168 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -897;
                    }
                } else {
                    if (i4 != 0) {
                        modifier = Modifier.INSTANCE;
                    }
                    if ((i2 & 2) != 0) {
                        ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localContentColor);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                        i3 &= -897;
                    }
                    if (i6 == 0) {
                        modifier2 = modifier;
                        fM7943getHairlineD9Ej5fM = Dp.INSTANCE.m7943getHairlineD9Ej5fM();
                    }
                    long j2 = jM5186unboximpl;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(408838639, i3, -1, "com.composables.core.Separator (Separators.kt:157)");
                    }
                    m9777VerticalSeparatorDxzAY5Q(j2, modifier2, fM7943getHairlineD9Ej5fM, composerStartRestartGroup, ((i3 >> 6) & 14) | (i3 & 112) | ((i3 >> 3) & 896), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    jM5186unboximpl = j2;
                    modifier3 = modifier2;
                    f3 = fM7943getHairlineD9Ej5fM;
                }
                modifier2 = modifier;
                fM7943getHairlineD9Ej5fM = f2;
                long j22 = jM5186unboximpl;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                m9777VerticalSeparatorDxzAY5Q(j22, modifier2, fM7943getHairlineD9Ej5fM, composerStartRestartGroup, ((i3 >> 6) & 14) | (i3 & 112) | ((i3 >> 3) & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                jM5186unboximpl = j22;
                modifier3 = modifier2;
                f3 = fM7943getHairlineD9Ej5fM;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier;
                f3 = f2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composables.core.SeparatorsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SeparatorsKt.Separator_MBs18nI$lambda$7(Separator, modifier3, jM5186unboximpl, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 3072;
        f2 = f;
        if ((i3 & 1169) == 1168) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i4 != 0) {
                }
                if ((i2 & 2) != 0) {
                }
                if (i6 == 0) {
                    modifier2 = modifier;
                    fM7943getHairlineD9Ej5fM = f2;
                }
                long j222 = jM5186unboximpl;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                m9777VerticalSeparatorDxzAY5Q(j222, modifier2, fM7943getHairlineD9Ej5fM, composerStartRestartGroup, ((i3 >> 6) & 14) | (i3 & 112) | ((i3 >> 3) & 896), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                jM5186unboximpl = j222;
                modifier3 = modifier2;
                f3 = fM7943getHairlineD9Ej5fM;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
