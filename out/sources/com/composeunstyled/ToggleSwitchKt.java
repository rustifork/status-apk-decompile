package com.composeunstyled;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnPlacedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToggleSwitch.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008a\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001aX\u008a\u0084\u0002"}, d2 = {"ToggleSwitch", "", "toggled", "", "modifier", "Landroidx/compose/ui/Modifier;", "onToggled", "Lkotlin/Function1;", "enabled", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indication", "Landroidx/compose/foundation/Indication;", "thumb", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "ToggleSwitch-Yod850M", "(ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/graphics/Shape;JLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "core_release", "trackWidth", "Landroidx/compose/ui/unit/Dp;", "thumbWidth", "actualTrackWidth", "offset"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToggleSwitchKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleSwitch_Yod850M$lambda$19(boolean z, Modifier modifier, Function1 function1, boolean z2, Shape shape, long j, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Indication indication, Function2 function2, int i, int i2, Composer composer, int i3) {
        m9924ToggleSwitchYod850M(z, modifier, function1, z2, shape, j, paddingValues, mutableInteractionSource, indication, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0365 A[LOOP:0: B:177:0x035f->B:179:0x0365, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011e  */
    /* JADX INFO: renamed from: ToggleSwitch-Yod850M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9924ToggleSwitchYod850M(final boolean z, Modifier modifier, Function1<? super Boolean, Unit> function1, boolean z2, Shape shape, long j, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Indication indication, final Function2<? super Composer, ? super Integer, Unit> thumb, Composer composer, final int i, final int i2) {
        int i3;
        Modifier.Companion companion;
        int i4;
        Function1<? super Boolean, Unit> function12;
        int i5;
        boolean z3;
        int i6;
        Shape shape2;
        int i7;
        int i8;
        long jM5212getUnspecified0d7_KjU;
        int i9;
        int i10;
        int i11;
        boolean z4;
        Shape rectangleShape;
        PaddingValues noPadding;
        MutableInteractionSource mutableInteractionSource2;
        Indication indication2;
        Indication indication3;
        boolean z5;
        Object objRememberedValue;
        final MutableState mutableState;
        Object objRememberedValue2;
        int i12;
        final MutableState mutableState2;
        final float fCalculateStartPadding;
        final float fCalculateEndPadding;
        Function1<? super Boolean, Unit> function13;
        boolean zChanged;
        Object objRememberedValue3;
        float fM7925constructorimpl;
        final Density density;
        boolean zChanged2;
        Object objRememberedValue4;
        Indication indication4;
        boolean z6;
        Iterator it;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean zChanged3;
        Object objRememberedValue5;
        int currentCompositeKeyHash2;
        Composer composerM4495constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        Composer composer2;
        final Shape shape3;
        final PaddingValues paddingValues2;
        final Indication indication5;
        final MutableInteractionSource mutableInteractionSource3;
        final boolean z7;
        final Function1<? super Boolean, Unit> function14;
        final long j2;
        final Modifier modifier2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(thumb, "thumb");
        Composer composerStartRestartGroup = composer.startRestartGroup(871364252);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                companion = modifier;
                i3 |= composerStartRestartGroup.changed(companion) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    function12 = function1;
                    i3 |= composerStartRestartGroup.changedInstance(function12) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        z3 = z2;
                        i3 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
                    }
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else {
                        if ((i & 24576) == 0) {
                            shape2 = shape;
                            i3 |= composerStartRestartGroup.changed(shape2) ? 16384 : 8192;
                        }
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else {
                            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i8 = i13;
                                jM5212getUnspecified0d7_KjU = j;
                                i3 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 131072 : 65536;
                            }
                            i9 = i2 & 64;
                            if (i9 == 0) {
                                i3 |= 1572864;
                            } else if ((i & 1572864) == 0) {
                                i3 |= composerStartRestartGroup.changed(paddingValues) ? 1048576 : 524288;
                            }
                            i10 = i2 & 128;
                            if (i10 != 0) {
                                if ((i & 12582912) == 0) {
                                    i11 = i10;
                                    i3 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 8388608 : 4194304;
                                }
                                if ((i & 100663296) == 0) {
                                    i3 |= ((i2 & 256) == 0 && composerStartRestartGroup.changed(indication)) ? 67108864 : 33554432;
                                }
                                if ((i2 & 512) != 0) {
                                    i3 |= C.ENCODING_PCM_32BIT;
                                } else if ((i & C.ENCODING_PCM_32BIT) == 0) {
                                    i3 |= composerStartRestartGroup.changedInstance(thumb) ? 536870912 : 268435456;
                                }
                                if ((306783379 & i3) != 306783378 || !composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                        if (i8 != 0) {
                                            companion = Modifier.INSTANCE;
                                        }
                                        if (i4 != 0) {
                                            function12 = null;
                                        }
                                        z4 = i5 == 0 ? true : z3;
                                        rectangleShape = i6 == 0 ? RectangleShapeKt.getRectangleShape() : shape2;
                                        if (i7 != 0) {
                                            jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                        }
                                        noPadding = i9 == 0 ? UtilsKt.getNoPadding() : paddingValues;
                                        mutableInteractionSource2 = i11 == 0 ? null : mutableInteractionSource;
                                        if ((i2 & 256) == 0) {
                                            ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                            Object objConsume = composerStartRestartGroup.consume(localIndication);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            indication2 = (Indication) objConsume;
                                            i3 &= -234881025;
                                        } else {
                                            indication2 = indication;
                                        }
                                    } else {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        if ((i2 & 256) != 0) {
                                            i3 &= -234881025;
                                        }
                                        mutableInteractionSource2 = mutableInteractionSource;
                                        indication2 = indication;
                                        z4 = z3;
                                        rectangleShape = shape2;
                                        noPadding = paddingValues;
                                    }
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        indication3 = indication2;
                                        z5 = z4;
                                    } else {
                                        indication3 = indication2;
                                        z5 = z4;
                                        ComposerKt.traceEventStart(871364252, i3, -1, "com.composeunstyled.ToggleSwitch (ToggleSwitch.kt:69)");
                                    }
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m7923boximpl(Dp.m7925constructorimpl(0)), null, 2, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableState = (MutableState) objRememberedValue;
                                    composerStartRestartGroup.endReplaceGroup();
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                                        i12 = i3;
                                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m7923boximpl(Dp.m7925constructorimpl(0)), null, 2, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    } else {
                                        i12 = i3;
                                    }
                                    mutableState2 = (MutableState) objRememberedValue2;
                                    composerStartRestartGroup.endReplaceGroup();
                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume2 = composerStartRestartGroup.consume(localLayoutDirection);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    LayoutDirection layoutDirection = (LayoutDirection) objConsume2;
                                    fCalculateStartPadding = PaddingKt.calculateStartPadding(noPadding, layoutDirection);
                                    fCalculateEndPadding = PaddingKt.calculateEndPadding(noPadding, layoutDirection);
                                    function13 = function12;
                                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                                    zChanged = composerStartRestartGroup.changed(fCalculateStartPadding) | composerStartRestartGroup.changed(fCalculateEndPadding);
                                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = new Function0() { // from class: com.composeunstyled.ToggleSwitchKt$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return ToggleSwitchKt.ToggleSwitch_Yod850M$lambda$7$lambda$6(fCalculateStartPadding, fCalculateEndPadding, mutableState);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    State stateDerivedStateOf = SnapshotStateKt.derivedStateOf((Function0) objRememberedValue3);
                                    if (!z) {
                                        fM7925constructorimpl = Dp.m7925constructorimpl(ToggleSwitch_Yod850M$lambda$8(stateDerivedStateOf) - ToggleSwitch_Yod850M$lambda$4(mutableState2));
                                    } else {
                                        fM7925constructorimpl = Dp.m7925constructorimpl(0);
                                    }
                                    State<Dp> stateM476animateDpAsStateAjpBEmI = AnimateAsStateKt.m476animateDpAsStateAjpBEmI(fM7925constructorimpl, null, null, null, composerStartRestartGroup, 0, 14);
                                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume3 = composerStartRestartGroup.consume(localDensity);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    density = (Density) objConsume3;
                                    Modifier modifierM592backgroundbw27NRU = BackgroundKt.m592backgroundbw27NRU(ClipKt.clip(SizeKt.m1227widthInVpY3zN4$default(companion, Dp.m7925constructorimpl(48), 0.0f, 2, null), rectangleShape), jM5212getUnspecified0d7_KjU, rectangleShape);
                                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                                    zChanged2 = composerStartRestartGroup.changed(density);
                                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue4 = new Function1() { // from class: com.composeunstyled.ToggleSwitchKt$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ToggleSwitchKt.ToggleSwitch_Yod850M$lambda$12$lambda$11(density, mutableState, (LayoutCoordinates) obj);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    Modifier modifierOnPlaced = OnPlacedModifierKt.onPlaced(modifierM592backgroundbw27NRU, (Function1) objRememberedValue4);
                                    List listCreateListBuilder = CollectionsKt.createListBuilder();
                                    if (function13 == null) {
                                        Indication indication6 = indication3;
                                        boolean z8 = z5;
                                        indication4 = indication6;
                                        z6 = z8;
                                        listCreateListBuilder.add(ToggleableKt.m1502toggleableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource2, indication6, z8, Role.m7093boximpl(Role.INSTANCE.m7106getSwitcho7Vup1c()), function13));
                                    } else {
                                        indication4 = indication3;
                                        z6 = z5;
                                    }
                                    List listBuild = CollectionsKt.build(listCreateListBuilder);
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Intrinsics.checkNotNull(companion2, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                    Modifier.Companion companionThen = companion2;
                                    for (it = listBuild.iterator(); it.hasNext(); it = it) {
                                        companionThen = companionThen.then((Modifier) it.next());
                                    }
                                    Modifier modifierThen = modifierOnPlaced.then(PaddingKt.padding(companionThen, noPadding));
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    long j3 = jM5212getUnspecified0d7_KjU;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    Modifier modifier3 = companion;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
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
                                    Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    Modifier modifierM1123offsetVpY3zN4$default = OffsetKt.m1123offsetVpY3zN4$default(Modifier.INSTANCE, ToggleSwitch_Yod850M$lambda$9(stateM476animateDpAsStateAjpBEmI), 0.0f, 2, null);
                                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                                    zChanged3 = composerStartRestartGroup.changed(density);
                                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue5 = new Function1() { // from class: com.composeunstyled.ToggleSwitchKt$$ExternalSyntheticLambda2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ToggleSwitchKt.ToggleSwitch_Yod850M$lambda$18$lambda$16$lambda$15(density, mutableState2, (LayoutCoordinates) obj);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    Modifier modifierOnPlaced2 = OnPlacedModifierKt.onPlaced(modifierM1123offsetVpY3zN4$default, (Function1) objRememberedValue5);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnPlaced2);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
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
                                    Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!composerM4495constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                        composerM4495constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                    thumb.invoke(composerStartRestartGroup, Integer.valueOf((i12 >> 27) & 14));
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    composer2 = composerStartRestartGroup;
                                    shape3 = rectangleShape;
                                    paddingValues2 = noPadding;
                                    indication5 = indication4;
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    z7 = z6;
                                    function14 = function13;
                                    j2 = j3;
                                    modifier2 = modifier3;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    mutableInteractionSource3 = mutableInteractionSource;
                                    composer2 = composerStartRestartGroup;
                                    modifier2 = companion;
                                    function14 = function12;
                                    paddingValues2 = paddingValues;
                                    j2 = jM5212getUnspecified0d7_KjU;
                                    z7 = z3;
                                    shape3 = shape2;
                                    indication5 = indication;
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.ToggleSwitchKt$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return ToggleSwitchKt.ToggleSwitch_Yod850M$lambda$19(z, modifier2, function14, z7, shape3, j2, paddingValues2, mutableInteractionSource3, indication5, thumb, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i3 |= 12582912;
                            i11 = i10;
                            if ((i & 100663296) == 0) {
                            }
                            if ((i2 & 512) != 0) {
                            }
                            if ((306783379 & i3) != 306783378) {
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0) {
                                    if (i8 != 0) {
                                    }
                                    if (i4 != 0) {
                                    }
                                    if (i5 == 0) {
                                    }
                                    if (i6 == 0) {
                                    }
                                    if (i7 != 0) {
                                    }
                                    if (i9 == 0) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    if ((i2 & 256) == 0) {
                                    }
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    }
                                    mutableState = (MutableState) objRememberedValue;
                                    composerStartRestartGroup.endReplaceGroup();
                                    composerStartRestartGroup.startReplaceGroup(1849434622);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                                    }
                                    mutableState2 = (MutableState) objRememberedValue2;
                                    composerStartRestartGroup.endReplaceGroup();
                                    ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume22 = composerStartRestartGroup.consume(localLayoutDirection2);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    LayoutDirection layoutDirection2 = (LayoutDirection) objConsume22;
                                    fCalculateStartPadding = PaddingKt.calculateStartPadding(noPadding, layoutDirection2);
                                    fCalculateEndPadding = PaddingKt.calculateEndPadding(noPadding, layoutDirection2);
                                    function13 = function12;
                                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                                    zChanged = composerStartRestartGroup.changed(fCalculateStartPadding) | composerStartRestartGroup.changed(fCalculateEndPadding);
                                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged) {
                                        objRememberedValue3 = new Function0() { // from class: com.composeunstyled.ToggleSwitchKt$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return ToggleSwitchKt.ToggleSwitch_Yod850M$lambda$7$lambda$6(fCalculateStartPadding, fCalculateEndPadding, mutableState);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                        composerStartRestartGroup.endReplaceGroup();
                                        State stateDerivedStateOf2 = SnapshotStateKt.derivedStateOf((Function0) objRememberedValue3);
                                        if (!z) {
                                        }
                                        State<Dp> stateM476animateDpAsStateAjpBEmI2 = AnimateAsStateKt.m476animateDpAsStateAjpBEmI(fM7925constructorimpl, null, null, null, composerStartRestartGroup, 0, 14);
                                        ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume32 = composerStartRestartGroup.consume(localDensity2);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        density = (Density) objConsume32;
                                        Modifier modifierM592backgroundbw27NRU2 = BackgroundKt.m592backgroundbw27NRU(ClipKt.clip(SizeKt.m1227widthInVpY3zN4$default(companion, Dp.m7925constructorimpl(48), 0.0f, 2, null), rectangleShape), jM5212getUnspecified0d7_KjU, rectangleShape);
                                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                                        zChanged2 = composerStartRestartGroup.changed(density);
                                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                        if (!zChanged2) {
                                            objRememberedValue4 = new Function1() { // from class: com.composeunstyled.ToggleSwitchKt$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return ToggleSwitchKt.ToggleSwitch_Yod850M$lambda$12$lambda$11(density, mutableState, (LayoutCoordinates) obj);
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                            composerStartRestartGroup.endReplaceGroup();
                                            Modifier modifierOnPlaced3 = OnPlacedModifierKt.onPlaced(modifierM592backgroundbw27NRU2, (Function1) objRememberedValue4);
                                            List listCreateListBuilder2 = CollectionsKt.createListBuilder();
                                            if (function13 == null) {
                                            }
                                            List listBuild2 = CollectionsKt.build(listCreateListBuilder2);
                                            Modifier.Companion companion22 = Modifier.INSTANCE;
                                            Intrinsics.checkNotNull(companion22, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                            Modifier.Companion companionThen2 = companion22;
                                            while (it.hasNext()) {
                                            }
                                            Modifier modifierThen2 = modifierOnPlaced3.then(PaddingKt.padding(companionThen2, noPadding));
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                            long j32 = jM5212getUnspecified0d7_KjU;
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen2);
                                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                            Modifier modifier32 = companion;
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                            }
                                            composerStartRestartGroup.startReusableNode();
                                            if (!composerStartRestartGroup.getInserting()) {
                                            }
                                            composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!composerM4495constructorimpl.getInserting()) {
                                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                                Modifier modifierM1123offsetVpY3zN4$default2 = OffsetKt.m1123offsetVpY3zN4$default(Modifier.INSTANCE, ToggleSwitch_Yod850M$lambda$9(stateM476animateDpAsStateAjpBEmI2), 0.0f, 2, null);
                                                composerStartRestartGroup.startReplaceGroup(-1633490746);
                                                zChanged3 = composerStartRestartGroup.changed(density);
                                                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                                if (!zChanged3) {
                                                    objRememberedValue5 = new Function1() { // from class: com.composeunstyled.ToggleSwitchKt$$ExternalSyntheticLambda2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return ToggleSwitchKt.ToggleSwitch_Yod850M$lambda$18$lambda$16$lambda$15(density, mutableState2, (LayoutCoordinates) obj);
                                                        }
                                                    };
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                                    composerStartRestartGroup.endReplaceGroup();
                                                    Modifier modifierOnPlaced22 = OnPlacedModifierKt.onPlaced(modifierM1123offsetVpY3zN4$default2, (Function1) objRememberedValue5);
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                                    Modifier modifierMaterializeModifier22 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnPlaced22);
                                                    Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                                    }
                                                    composerStartRestartGroup.startReusableNode();
                                                    if (!composerStartRestartGroup.getInserting()) {
                                                    }
                                                    composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
                                                    Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy22, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                    Updater.m4502setimpl(composerM4495constructorimpl2, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                    if (!composerM4495constructorimpl2.getInserting()) {
                                                        composerM4495constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                                        composerM4495constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                                        Updater.m4502setimpl(composerM4495constructorimpl2, modifierMaterializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                                        BoxScopeInstance boxScopeInstance22 = BoxScopeInstance.INSTANCE;
                                                        thumb.invoke(composerStartRestartGroup, Integer.valueOf((i12 >> 27) & 14));
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        composerStartRestartGroup.endNode();
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        composerStartRestartGroup.endNode();
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                        }
                                                        composer2 = composerStartRestartGroup;
                                                        shape3 = rectangleShape;
                                                        paddingValues2 = noPadding;
                                                        indication5 = indication4;
                                                        mutableInteractionSource3 = mutableInteractionSource2;
                                                        z7 = z6;
                                                        function14 = function13;
                                                        j2 = j32;
                                                        modifier2 = modifier32;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        i8 = i13;
                        jM5212getUnspecified0d7_KjU = j;
                        i9 = i2 & 64;
                        if (i9 == 0) {
                        }
                        i10 = i2 & 128;
                        if (i10 != 0) {
                        }
                        i11 = i10;
                        if ((i & 100663296) == 0) {
                        }
                        if ((i2 & 512) != 0) {
                        }
                        if ((306783379 & i3) != 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    shape2 = shape;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    i8 = i13;
                    jM5212getUnspecified0d7_KjU = j;
                    i9 = i2 & 64;
                    if (i9 == 0) {
                    }
                    i10 = i2 & 128;
                    if (i10 != 0) {
                    }
                    i11 = i10;
                    if ((i & 100663296) == 0) {
                    }
                    if ((i2 & 512) != 0) {
                    }
                    if ((306783379 & i3) != 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                z3 = z2;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                shape2 = shape;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                i8 = i13;
                jM5212getUnspecified0d7_KjU = j;
                i9 = i2 & 64;
                if (i9 == 0) {
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                }
                i11 = i10;
                if ((i & 100663296) == 0) {
                }
                if ((i2 & 512) != 0) {
                }
                if ((306783379 & i3) != 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            function12 = function1;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            z3 = z2;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            shape2 = shape;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            i8 = i13;
            jM5212getUnspecified0d7_KjU = j;
            i9 = i2 & 64;
            if (i9 == 0) {
            }
            i10 = i2 & 128;
            if (i10 != 0) {
            }
            i11 = i10;
            if ((i & 100663296) == 0) {
            }
            if ((i2 & 512) != 0) {
            }
            if ((306783379 & i3) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        companion = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function12 = function1;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        z3 = z2;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        shape2 = shape;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        i8 = i13;
        jM5212getUnspecified0d7_KjU = j;
        i9 = i2 & 64;
        if (i9 == 0) {
        }
        i10 = i2 & 128;
        if (i10 != 0) {
        }
        i11 = i10;
        if ((i & 100663296) == 0) {
        }
        if ((i2 & 512) != 0) {
        }
        if ((306783379 & i3) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    private static final float ToggleSwitch_Yod850M$lambda$1(MutableState<Dp> mutableState) {
        return mutableState.getValue().m7939unboximpl();
    }

    private static final void ToggleSwitch_Yod850M$lambda$2(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m7923boximpl(f));
    }

    private static final float ToggleSwitch_Yod850M$lambda$4(MutableState<Dp> mutableState) {
        return mutableState.getValue().m7939unboximpl();
    }

    private static final void ToggleSwitch_Yod850M$lambda$5(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m7923boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Dp ToggleSwitch_Yod850M$lambda$7$lambda$6(float f, float f2, MutableState mutableState) {
        return Dp.m7923boximpl(Dp.m7925constructorimpl(Dp.m7925constructorimpl(ToggleSwitch_Yod850M$lambda$1(mutableState) - f) - f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleSwitch_Yod850M$lambda$12$lambda$11(Density density, MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ToggleSwitch_Yod850M$lambda$2(mutableState, density.mo752toDpu2uoSUM((int) (it.mo6601getSizeYbymL2g() >> 32)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToggleSwitch_Yod850M$lambda$18$lambda$16$lambda$15(Density density, MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ToggleSwitch_Yod850M$lambda$5(mutableState, density.mo752toDpu2uoSUM((int) (it.mo6601getSizeYbymL2g() >> 32)));
        return Unit.INSTANCE;
    }

    private static final float ToggleSwitch_Yod850M$lambda$8(State<Dp> state) {
        return state.getValue().m7939unboximpl();
    }

    private static final float ToggleSwitch_Yod850M$lambda$9(State<Dp> state) {
        return state.getValue().m7939unboximpl();
    }
}
