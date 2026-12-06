package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes14.dex */
public final class x {
    public static final Unit a(float f, long j, long j2, int i, int i2, Composer composer, int i3) {
        a(f, j, j2, composer, i | 1, i2);
        return Unit.INSTANCE;
    }

    public static final Unit a(float f, int i, float f2, long j, long j2, int i2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        a(f, i, f2, j, j2, i2, modifier, composer, i3 | 1, i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a0 A[LOOP:0: B:114:0x0209->B:125:0x02a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02aa A[EDGE_INSN: B:135:0x02aa->B:127:0x02aa BREAK  A[LOOP:0: B:114:0x0209->B:125:0x02a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(float f, int i, float f2, long j, long j2, int i2, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        float fM7925constructorimpl;
        int i8;
        long j3;
        int i9;
        long j4;
        int i10;
        int i11;
        float f3;
        long j5;
        long j6;
        final long j7;
        final int i12;
        final float f4;
        final int i13;
        final Modifier modifier2;
        final long j8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-293854230);
        int i14 = i4 & 1;
        if (i14 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i15 = i4 & 2;
        if (i15 != 0) {
            i5 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                i6 = i;
                i5 |= composerStartRestartGroup.changed(i6) ? 32 : 16;
            }
            i7 = i4 & 4;
            if (i7 == 0) {
                i5 |= 384;
            } else {
                if ((i3 & 384) == 0) {
                    fM7925constructorimpl = f2;
                    i5 |= composerStartRestartGroup.changed(fM7925constructorimpl) ? 256 : 128;
                }
                i8 = i4 & 8;
                if (i8 == 0) {
                    if ((i3 & 3072) == 0) {
                        j3 = j;
                        i5 |= composerStartRestartGroup.changed(j3) ? 2048 : 1024;
                    }
                    i9 = i4 & 16;
                    if (i9 == 0) {
                        i5 |= 24576;
                        j4 = j2;
                    } else {
                        j4 = j2;
                        if ((i3 & 24576) == 0) {
                            i5 |= composerStartRestartGroup.changed(j4) ? 16384 : 8192;
                        }
                    }
                    i10 = i4 & 32;
                    if (i10 == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i5 |= composerStartRestartGroup.changed(i2) ? 131072 : 65536;
                    }
                    i11 = i4 & 64;
                    if (i11 == 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        i5 |= composerStartRestartGroup.changed(modifier) ? 1048576 : 524288;
                    }
                    if ((i5 & 599187) != 599186 && composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        f3 = f;
                        i13 = i2;
                        i12 = i6;
                        j8 = j4;
                        f4 = fM7925constructorimpl;
                        j7 = j3;
                        modifier2 = modifier;
                    } else {
                        float f5 = i14 == 0 ? 4.8f : f;
                        if (i15 != 0) {
                            i6 = 5;
                        }
                        if (i7 != 0) {
                            fM7925constructorimpl = Dp.m7925constructorimpl(12);
                        }
                        long jM5213getWhite0d7_KjU = i8 == 0 ? Color.INSTANCE.m5213getWhite0d7_KjU() : j3;
                        long jM5206getGray0d7_KjU = i9 == 0 ? Color.INSTANCE.m5206getGray0d7_KjU() : j4;
                        int i16 = i10 == 0 ? 9 : i2;
                        Modifier modifier3 = i11 == 0 ? Modifier.INSTANCE : modifier;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-293854230, i5, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.RatingBar (RatingBar.kt:45)");
                        }
                        int iFloor = (int) Math.floor(f5);
                        int iRoundToInt = MathKt.roundToInt(10.0f * f5) - (iFloor * 10);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        f3 = f5;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                        LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                        long j9 = jM5206getGray0d7_KjU;
                        ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion.getConstructor();
                        int i17 = i16;
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifier3);
                        Modifier modifier4 = modifier3;
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (!composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerStartRestartGroup.disableReusing();
                        Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, density, companion.getSetDensity());
                        Updater.m4502setimpl(composerM4495constructorimpl, layoutDirection, companion.getSetLayoutDirection());
                        Updater.m4502setimpl(composerM4495constructorimpl, viewConfiguration, companion.getSetViewConfiguration());
                        composerStartRestartGroup.enableReusing();
                        function3MaterializerOf.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        composerStartRestartGroup.startReplaceableGroup(-678309503);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceableGroup(1767013527);
                        if (1 > i6) {
                            int i18 = 1;
                            while (true) {
                                if (i18 <= iFloor) {
                                    composerStartRestartGroup.startReplaceableGroup(-1057077637);
                                    IconKt.m2352Iconww6aTOc(StarKt.getStar(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m1220size3ABfNKs(Modifier.INSTANCE, fM7925constructorimpl), jM5213getWhite0d7_KjU, composerStartRestartGroup, (i5 & 7168) | 48, 0);
                                    composerStartRestartGroup.endReplaceableGroup();
                                    j5 = jM5213getWhite0d7_KjU;
                                } else if (i18 == iFloor + 1 && 1 <= iRoundToInt && iRoundToInt < 10) {
                                    composerStartRestartGroup.startReplaceableGroup(-1056685549);
                                    long j10 = jM5213getWhite0d7_KjU;
                                    a(fM7925constructorimpl, j10, j9, composerStartRestartGroup, (i5 >> 6) & 1022, 0);
                                    j5 = j10;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    j5 = jM5213getWhite0d7_KjU;
                                    composerStartRestartGroup.startReplaceableGroup(-1056438386);
                                    long j11 = j9;
                                    IconKt.m2352Iconww6aTOc(StarKt.getStar(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m1220size3ABfNKs(Modifier.INSTANCE, fM7925constructorimpl), j11, composerStartRestartGroup, ((i5 >> 3) & 7168) | 48, 0);
                                    j6 = j11;
                                    composerStartRestartGroup.endReplaceableGroup();
                                    if (i18 != i6) {
                                        break;
                                    }
                                    i18++;
                                    jM5213getWhite0d7_KjU = j5;
                                    j9 = j6;
                                }
                                j6 = j9;
                                if (i18 != i6) {
                                }
                            }
                        } else {
                            j5 = jM5213getWhite0d7_KjU;
                            j6 = j9;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        SpacerKt.Spacer(SizeKt.m1225width3ABfNKs(Modifier.INSTANCE, Dp.m7925constructorimpl(4)), composerStartRestartGroup, 6);
                        TextKt.m2504TextfLXpl1I(String.valueOf(f3), null, Color.INSTANCE.m5213getWhite0d7_KjU(), TextUnitKt.getSp(i17), null, null, null, 0L, null, null, 0L, 0, false, 1, null, null, composerStartRestartGroup, 384, 3072, 57330);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j7 = j5;
                        i12 = i6;
                        f4 = fM7925constructorimpl;
                        i13 = i17;
                        modifier2 = modifier4;
                        j8 = j6;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        final float f6 = f3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return x.a(f6, i12, f4, j7, j8, i13, modifier2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i5 |= 3072;
                j3 = j;
                i9 = i4 & 16;
                if (i9 == 0) {
                }
                i10 = i4 & 32;
                if (i10 == 0) {
                }
                i11 = i4 & 64;
                if (i11 == 0) {
                }
                if ((i5 & 599187) != 599186) {
                    if (i14 == 0) {
                    }
                    if (i15 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i8 == 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i11 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    int iFloor2 = (int) Math.floor(f5);
                    int iRoundToInt2 = MathKt.roundToInt(10.0f * f5) - (iFloor2 * 10);
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    f3 = f5;
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    LayoutDirection layoutDirection2 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                    long j92 = jM5206getGray0d7_KjU;
                    ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                    int i172 = i16;
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf2 = LayoutKt.materializerOf(modifier3);
                    Modifier modifier42 = modifier3;
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (!composerStartRestartGroup.getInserting()) {
                    }
                    composerStartRestartGroup.disableReusing();
                    Composer composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
                    Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyRowMeasurePolicy2, companion2.getSetMeasurePolicy());
                    Updater.m4502setimpl(composerM4495constructorimpl2, density2, companion2.getSetDensity());
                    Updater.m4502setimpl(composerM4495constructorimpl2, layoutDirection2, companion2.getSetLayoutDirection());
                    Updater.m4502setimpl(composerM4495constructorimpl2, viewConfiguration2, companion2.getSetViewConfiguration());
                    composerStartRestartGroup.enableReusing();
                    function3MaterializerOf2.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    composerStartRestartGroup.startReplaceableGroup(-678309503);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(1767013527);
                    if (1 > i6) {
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m1225width3ABfNKs(Modifier.INSTANCE, Dp.m7925constructorimpl(4)), composerStartRestartGroup, 6);
                    TextKt.m2504TextfLXpl1I(String.valueOf(f3), null, Color.INSTANCE.m5213getWhite0d7_KjU(), TextUnitKt.getSp(i172), null, null, null, 0L, null, null, 0L, 0, false, 1, null, null, composerStartRestartGroup, 384, 3072, 57330);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    j7 = j5;
                    i12 = i6;
                    f4 = fM7925constructorimpl;
                    i13 = i172;
                    modifier2 = modifier42;
                    j8 = j6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            fM7925constructorimpl = f2;
            i8 = i4 & 8;
            if (i8 == 0) {
            }
            j3 = j;
            i9 = i4 & 16;
            if (i9 == 0) {
            }
            i10 = i4 & 32;
            if (i10 == 0) {
            }
            i11 = i4 & 64;
            if (i11 == 0) {
            }
            if ((i5 & 599187) != 599186) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i6 = i;
        i7 = i4 & 4;
        if (i7 == 0) {
        }
        fM7925constructorimpl = f2;
        i8 = i4 & 8;
        if (i8 == 0) {
        }
        j3 = j;
        i9 = i4 & 16;
        if (i9 == 0) {
        }
        i10 = i4 & 32;
        if (i10 == 0) {
        }
        i11 = i4 & 64;
        if (i11 == 0) {
        }
        if ((i5 & 599187) != 599186) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(float f, long j, long j2, Composer composer, final int i, final int i2) {
        float f2;
        int i3;
        long jM5213getWhite0d7_KjU;
        long j3;
        final float fM7925constructorimpl;
        Object objRememberedValue;
        final long j4;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2016551008);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            f2 = f;
        } else if ((i & 6) == 0) {
            f2 = f;
            i3 = (composerStartRestartGroup.changed(f2) ? 4 : 2) | i;
        } else {
            f2 = f;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
            jM5213getWhite0d7_KjU = j;
        } else {
            jM5213getWhite0d7_KjU = j;
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(jM5213getWhite0d7_KjU) ? 32 : 16;
            }
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                j3 = j2;
                i3 |= composerStartRestartGroup.changed(j3) ? 256 : 128;
            }
            if ((i3 & 147) != 146 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                fM7925constructorimpl = f2;
                j4 = jM5213getWhite0d7_KjU;
                j5 = j3;
            } else {
                fM7925constructorimpl = i4 == 0 ? Dp.m7925constructorimpl(12) : f2;
                if (i5 != 0) {
                    jM5213getWhite0d7_KjU = Color.INSTANCE.m5213getWhite0d7_KjU();
                }
                long j6 = jM5213getWhite0d7_KjU;
                long jM5206getGray0d7_KjU = i6 == 0 ? Color.INSTANCE.m5206getGray0d7_KjU() : j3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2016551008, i3, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.HalfStar (RatingBar.kt:95)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM1220size3ABfNKs = SizeKt.m1220size3ABfNKs(companion, fM7925constructorimpl);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifierM1220size3ABfNKs);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (!composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerStartRestartGroup.disableReusing();
                Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m4502setimpl(composerM4495constructorimpl, density, companion2.getSetDensity());
                Updater.m4502setimpl(composerM4495constructorimpl, layoutDirection, companion2.getSetLayoutDirection());
                Updater.m4502setimpl(composerM4495constructorimpl, viewConfiguration, companion2.getSetViewConfiguration());
                composerStartRestartGroup.enableReusing();
                function3MaterializerOf.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                composerStartRestartGroup.startReplaceableGroup(-2137368960);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Icons icons = Icons.INSTANCE;
                IconKt.m2352Iconww6aTOc(StarKt.getStar(icons.getDefault()), (String) null, boxScopeInstance.matchParentSize(companion), jM5206getGray0d7_KjU, composerStartRestartGroup, ((i3 << 3) & 7168) | 48, 0);
                long j7 = jM5206getGray0d7_KjU;
                ImageVector star = StarKt.getStar(icons.getDefault());
                Modifier modifierMatchParentSize = boxScopeInstance.matchParentSize(companion);
                composerStartRestartGroup.startReplaceableGroup(-1749569609);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return x.a((ContentDrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                IconKt.m2352Iconww6aTOc(star, (String) null, DrawModifierKt.drawWithContent(modifierMatchParentSize, (Function1) objRememberedValue), j6, composerStartRestartGroup, ((i3 << 6) & 7168) | 48, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j4 = j6;
                j5 = j7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return x.a(fM7925constructorimpl, j4, j5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 384;
        j3 = j2;
        if ((i3 & 147) != 146) {
            if (i4 == 0) {
            }
            if (i5 != 0) {
            }
            long j62 = jM5213getWhite0d7_KjU;
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM1220size3ABfNKs2 = SizeKt.m1220size3ABfNKs(companion3, fM7925constructorimpl);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection2 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf2 = LayoutKt.materializerOf(modifierM1220size3ABfNKs2);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
            }
            composerStartRestartGroup.startReusableNode();
            if (!composerStartRestartGroup.getInserting()) {
            }
            composerStartRestartGroup.disableReusing();
            Composer composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
            Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion22.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl2, density2, companion22.getSetDensity());
            Updater.m4502setimpl(composerM4495constructorimpl2, layoutDirection2, companion22.getSetLayoutDirection());
            Updater.m4502setimpl(composerM4495constructorimpl2, viewConfiguration2, companion22.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf2.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-2137368960);
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            Icons icons2 = Icons.INSTANCE;
            IconKt.m2352Iconww6aTOc(StarKt.getStar(icons2.getDefault()), (String) null, boxScopeInstance2.matchParentSize(companion3), jM5206getGray0d7_KjU, composerStartRestartGroup, ((i3 << 3) & 7168) | 48, 0);
            long j72 = jM5206getGray0d7_KjU;
            ImageVector star2 = StarKt.getStar(icons2.getDefault());
            Modifier modifierMatchParentSize2 = boxScopeInstance2.matchParentSize(companion3);
            composerStartRestartGroup.startReplaceableGroup(-1749569609);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            composerStartRestartGroup.endReplaceableGroup();
            IconKt.m2352Iconww6aTOc(star2, (String) null, DrawModifierKt.drawWithContent(modifierMatchParentSize2, (Function1) objRememberedValue), j62, composerStartRestartGroup, ((i3 << 6) & 7168) | 48, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
            }
            j4 = j62;
            j5 = j72;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit a(ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        float fM5001getWidthimpl = Size.m5001getWidthimpl(drawWithContent.mo5755getSizeNHjbRc()) / 2.0f;
        float fM4998getHeightimpl = Size.m4998getHeightimpl(drawWithContent.mo5755getSizeNHjbRc());
        int iM5165getIntersectrtfAjoo = ClipOp.INSTANCE.m5165getIntersectrtfAjoo();
        DrawContext drawContext = drawWithContent.getDrawContext();
        long jMo5676getSizeNHjbRc = drawContext.mo5676getSizeNHjbRc();
        drawContext.getCanvas().save();
        drawContext.getTransform().mo5679clipRectN_I0leg(0.0f, 0.0f, fM5001getWidthimpl, fM4998getHeightimpl, iM5165getIntersectrtfAjoo);
        drawWithContent.drawContent();
        drawContext.getCanvas().restore();
        drawContext.mo5677setSizeuvyYCjk(jMo5676getSizeNHjbRc);
        return Unit.INSTANCE;
    }
}
