package com.composeunstyled;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.exoplayer2.C;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÁ\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001f¢\u0006\u0002\b H\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Button", "", ViewProps.ON_CLICK, "Lkotlin/Function0;", "enabled", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", ViewProps.BORDER_COLOR, ViewProps.BORDER_WIDTH, "Landroidx/compose/ui/unit/Dp;", "modifier", "Landroidx/compose/ui/Modifier;", ViewProps.ROLE, "Landroidx/compose/ui/semantics/Role;", "indication", "Landroidx/compose/foundation/Indication;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "Button-Y-0X4mI", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;JFLandroidx/compose/ui/Modifier;ILandroidx/compose/foundation/Indication;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ButtonKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Button_Y_0X4mI$lambda$2(Function0 function0, boolean z, Shape shape, long j, long j2, PaddingValues paddingValues, long j3, float f, Modifier modifier, int i, Indication indication, MutableInteractionSource mutableInteractionSource, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, Function3 function3, int i2, int i3, int i4, Composer composer, int i5) {
        m9853ButtonY0X4mI(function0, z, shape, j, j2, paddingValues, j3, f, modifier, i, indication, mutableInteractionSource, horizontal, vertical, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03e4 A[LOOP:0: B:235:0x03de->B:237:0x03e4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012f  */
    /* JADX INFO: renamed from: Button-Y-0X4mI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9853ButtonY0X4mI(final Function0<Unit> onClick, boolean z, Shape shape, long j, long j2, PaddingValues paddingValues, long j3, float f, Modifier modifier, int i, Indication indication, MutableInteractionSource mutableInteractionSource, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        Shape rectangleShape;
        int i7;
        long jM5212getUnspecified0d7_KjU;
        int i8;
        long jM5186unboximpl;
        int i9;
        PaddingValues noPadding;
        int i10;
        int i11;
        float fM7925constructorimpl;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Modifier.Companion companion;
        int iM7100getButtono7Vup1c;
        boolean z2;
        Indication indication2;
        int i21;
        boolean z3;
        Alignment.Vertical centerVertically;
        Indication indication3;
        long j4;
        Arrangement.Horizontal horizontal2;
        MutableInteractionSource mutableInteractionSource2;
        int i22;
        int i23;
        long j5;
        long j6;
        List listCreateListBuilder;
        boolean z4;
        long j7;
        float f2;
        Iterator it;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final long j8;
        final Alignment.Vertical vertical2;
        Composer composer2;
        final Shape shape2;
        final PaddingValues paddingValues2;
        final long j9;
        final Modifier modifier2;
        final int i24;
        final boolean z5;
        final Indication indication4;
        final MutableInteractionSource mutableInteractionSource3;
        final Arrangement.Horizontal horizontal3;
        final float f3;
        final long j10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1972804324);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changedInstance(onClick) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i25 = i4 & 2;
        if (i25 != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                i5 |= composerStartRestartGroup.changed(z) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= 384;
            } else {
                if ((i2 & 384) == 0) {
                    rectangleShape = shape;
                    i5 |= composerStartRestartGroup.changed(rectangleShape) ? 256 : 128;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= 3072;
                    jM5212getUnspecified0d7_KjU = j;
                } else {
                    jM5212getUnspecified0d7_KjU = j;
                    if ((i2 & 3072) == 0) {
                        i5 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 2048 : 1024;
                    }
                }
                if ((i2 & 24576) == 0) {
                    i8 = i25;
                    jM5186unboximpl = j2;
                    i5 |= ((i4 & 16) == 0 && composerStartRestartGroup.changed(jM5186unboximpl)) ? 16384 : 8192;
                } else {
                    i8 = i25;
                    jM5186unboximpl = j2;
                }
                i9 = i4 & 32;
                if (i9 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    noPadding = paddingValues;
                } else {
                    noPadding = paddingValues;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i5 |= composerStartRestartGroup.changed(noPadding) ? 131072 : 65536;
                    }
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    i5 |= composerStartRestartGroup.changed(j3) ? 1048576 : 524288;
                }
                i11 = i4 & 128;
                if (i11 != 0) {
                    i5 |= 12582912;
                    fM7925constructorimpl = f;
                } else {
                    fM7925constructorimpl = f;
                    if ((i2 & 12582912) == 0) {
                        i5 |= composerStartRestartGroup.changed(fM7925constructorimpl) ? 8388608 : 4194304;
                    }
                }
                i12 = i4 & 256;
                if (i12 == 0) {
                    if ((i2 & 100663296) == 0) {
                        i5 |= composerStartRestartGroup.changed(modifier) ? 67108864 : 33554432;
                    }
                    if ((i2 & C.ENCODING_PCM_32BIT) != 0) {
                        i13 = i12;
                        i5 |= ((i4 & 512) == 0 && composerStartRestartGroup.changed(i)) ? 536870912 : 268435456;
                    } else {
                        i13 = i12;
                    }
                    if ((i3 & 6) != 0) {
                        i14 = i3 | (((i4 & 1024) == 0 && composerStartRestartGroup.changed(indication)) ? 4 : 2);
                    } else {
                        i14 = i3;
                    }
                    i15 = i4 & 2048;
                    if (i15 == 0) {
                        i14 |= 48;
                        i16 = i15;
                    } else if ((i3 & 48) == 0) {
                        i16 = i15;
                        i14 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 32 : 16;
                    } else {
                        i16 = i15;
                    }
                    int i26 = i14;
                    i17 = i4 & 4096;
                    if (i17 == 0) {
                        i18 = i26 | 384;
                    } else if ((i3 & 384) == 0) {
                        i18 = i26 | (composerStartRestartGroup.changed(horizontal) ? 256 : 128);
                    } else {
                        i18 = i26;
                    }
                    i19 = i4 & 8192;
                    if (i19 == 0) {
                        i20 = i18 | 3072;
                    } else {
                        int i27 = i18;
                        if ((i3 & 3072) == 0) {
                            i20 = i27 | (composerStartRestartGroup.changed(vertical) ? 2048 : 1024);
                        } else {
                            i20 = i27;
                        }
                    }
                    if ((i4 & 16384) == 0) {
                        i20 |= 24576;
                    } else if ((i3 & 24576) == 0) {
                        i20 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
                    }
                    if ((306783379 & i5) == 306783378 || (i20 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            boolean z6 = i8 == 0 ? true : z;
                            if (i6 != 0) {
                                rectangleShape = RectangleShapeKt.getRectangleShape();
                            }
                            if (i7 != 0) {
                                jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                            }
                            if ((i4 & 16) != 0) {
                                ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume = composerStartRestartGroup.consume(localContentColor);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                                i5 &= -57345;
                            }
                            if (i9 != 0) {
                                noPadding = UtilsKt.getNoPadding();
                            }
                            long jM5212getUnspecified0d7_KjU2 = i10 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j3;
                            if (i11 != 0) {
                                fM7925constructorimpl = Dp.m7925constructorimpl(0);
                            }
                            companion = i13 == 0 ? Modifier.INSTANCE : modifier;
                            if ((i4 & 512) == 0) {
                                iM7100getButtono7Vup1c = Role.INSTANCE.m7100getButtono7Vup1c();
                                i5 &= -1879048193;
                            } else {
                                iM7100getButtono7Vup1c = i;
                            }
                            if ((i4 & 1024) == 0) {
                                ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                int i28 = i20;
                                z2 = z6;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume2 = composerStartRestartGroup.consume(localIndication);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                indication2 = (Indication) objConsume2;
                                i21 = i28 & (-15);
                            } else {
                                int i29 = i20;
                                z2 = z6;
                                indication2 = indication;
                                i21 = i29;
                            }
                            MutableInteractionSource mutableInteractionSource4 = i16 == 0 ? null : mutableInteractionSource;
                            Arrangement.HorizontalOrVertical center = i17 == 0 ? Arrangement.INSTANCE.getCenter() : horizontal;
                            if (i19 == 0) {
                                z3 = z2;
                                indication3 = indication2;
                                j4 = jM5186unboximpl;
                                horizontal2 = center;
                                centerVertically = Alignment.INSTANCE.getCenterVertically();
                            } else {
                                z3 = z2;
                                centerVertically = vertical;
                                indication3 = indication2;
                                j4 = jM5186unboximpl;
                                horizontal2 = center;
                            }
                            mutableInteractionSource2 = mutableInteractionSource4;
                            i22 = i5;
                            i23 = i21;
                            j5 = jM5212getUnspecified0d7_KjU2;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                            }
                            if ((i4 & 1024) != 0) {
                                i20 &= -15;
                            }
                            z3 = z;
                            j5 = j3;
                            companion = modifier;
                            iM7100getButtono7Vup1c = i;
                            indication3 = indication;
                            mutableInteractionSource2 = mutableInteractionSource;
                            centerVertically = vertical;
                            j4 = jM5186unboximpl;
                            i22 = i5;
                            i23 = i20;
                            horizontal2 = horizontal;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            j6 = jM5212getUnspecified0d7_KjU;
                        } else {
                            j6 = jM5212getUnspecified0d7_KjU;
                            ComposerKt.traceEventStart(-1972804324, i22, i23, "com.composeunstyled.Button (Button.kt:73)");
                        }
                        listCreateListBuilder = CollectionsKt.createListBuilder();
                        long j11 = j6;
                        z4 = z3;
                        Indication indication5 = indication3;
                        MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                        listCreateListBuilder.add(ClickableKt.m630clickableO2vRcR0$default(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, rectangleShape), j6, null, 2, null), mutableInteractionSource5, indication5, z4, null, Role.m7093boximpl(iM7100getButtono7Vup1c), onClick, 8, null));
                        int i30 = i23;
                        if (Dp.m7924compareTo0680j_4(fM7925constructorimpl, Dp.m7925constructorimpl(0)) > 0 && j5 != 16) {
                            listCreateListBuilder.add(BorderKt.m605borderxT4_qwU(Modifier.INSTANCE, fM7925constructorimpl, j5, rectangleShape));
                        }
                        if (z4) {
                            j7 = j5;
                            f2 = fM7925constructorimpl;
                        } else {
                            j7 = j5;
                            f2 = fM7925constructorimpl;
                            listCreateListBuilder.add(PointerIconKt.pointerHoverIcon$default(Modifier.INSTANCE, PointerIcon.INSTANCE.getDefault(), false, 2, null));
                        }
                        listCreateListBuilder.add(PaddingKt.padding(Modifier.INSTANCE, noPadding));
                        List listBuild = CollectionsKt.build(listCreateListBuilder);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        Intrinsics.checkNotNull(companion2, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                        Modifier.Companion companionThen = companion2;
                        it = listBuild.iterator();
                        while (it.hasNext()) {
                            companionThen = companionThen.then((Modifier) it.next());
                        }
                        Modifier modifierThen = companion.then(companionThen);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal2, centerVertically, composerStartRestartGroup, (((i30 >> 3) & 1008) >> 3) & 126);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Arrangement.Horizontal horizontal4 = horizontal2;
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
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                        final RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j4)), ComposableLambdaKt.rememberComposableLambda(834724160, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.ButtonKt$Button$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31) {
                                if ((i31 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(834724160, i31, -1, "com.composeunstyled.Button.<anonymous>.<anonymous> (Button.kt:99)");
                                }
                                content.invoke(rowScopeInstance, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j8 = j7;
                        vertical2 = centerVertically;
                        composer2 = composerStartRestartGroup;
                        shape2 = rectangleShape;
                        paddingValues2 = noPadding;
                        j9 = j11;
                        modifier2 = companion;
                        i24 = iM7100getButtono7Vup1c;
                        z5 = z4;
                        indication4 = indication5;
                        mutableInteractionSource3 = mutableInteractionSource5;
                        horizontal3 = horizontal4;
                        f3 = f2;
                        j10 = j4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z5 = z;
                        indication4 = indication;
                        mutableInteractionSource3 = mutableInteractionSource;
                        horizontal3 = horizontal;
                        vertical2 = vertical;
                        composer2 = composerStartRestartGroup;
                        shape2 = rectangleShape;
                        j10 = jM5186unboximpl;
                        paddingValues2 = noPadding;
                        j8 = j3;
                        f3 = fM7925constructorimpl;
                        j9 = jM5212getUnspecified0d7_KjU;
                        modifier2 = modifier;
                        i24 = i;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.ButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ButtonKt.Button_Y_0X4mI$lambda$2(onClick, z5, shape2, j9, j10, paddingValues2, j8, f3, modifier2, i24, indication4, mutableInteractionSource3, horizontal3, vertical2, content, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i5 |= 100663296;
                if ((i2 & C.ENCODING_PCM_32BIT) != 0) {
                }
                if ((i3 & 6) != 0) {
                }
                i15 = i4 & 2048;
                if (i15 == 0) {
                }
                int i262 = i14;
                i17 = i4 & 4096;
                if (i17 == 0) {
                }
                i19 = i4 & 8192;
                if (i19 == 0) {
                }
                if ((i4 & 16384) == 0) {
                }
                if ((306783379 & i5) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i8 == 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 != 0) {
                        }
                        if ((i4 & 16) != 0) {
                        }
                        if (i9 != 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (i13 == 0) {
                        }
                        if ((i4 & 512) == 0) {
                        }
                        if ((i4 & 1024) == 0) {
                        }
                        if (i16 == 0) {
                        }
                        if (i17 == 0) {
                        }
                        if (i19 == 0) {
                        }
                        mutableInteractionSource2 = mutableInteractionSource4;
                        i22 = i5;
                        i23 = i21;
                        j5 = jM5212getUnspecified0d7_KjU2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        listCreateListBuilder = CollectionsKt.createListBuilder();
                        long j112 = j6;
                        z4 = z3;
                        Indication indication52 = indication3;
                        MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource2;
                        listCreateListBuilder.add(ClickableKt.m630clickableO2vRcR0$default(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, rectangleShape), j6, null, 2, null), mutableInteractionSource52, indication52, z4, null, Role.m7093boximpl(iM7100getButtono7Vup1c), onClick, 8, null));
                        int i302 = i23;
                        if (Dp.m7924compareTo0680j_4(fM7925constructorimpl, Dp.m7925constructorimpl(0)) > 0) {
                            listCreateListBuilder.add(BorderKt.m605borderxT4_qwU(Modifier.INSTANCE, fM7925constructorimpl, j5, rectangleShape));
                        }
                        if (z4) {
                        }
                        listCreateListBuilder.add(PaddingKt.padding(Modifier.INSTANCE, noPadding));
                        List listBuild2 = CollectionsKt.build(listCreateListBuilder);
                        Modifier.Companion companion22 = Modifier.INSTANCE;
                        Intrinsics.checkNotNull(companion22, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                        Modifier.Companion companionThen2 = companion22;
                        it = listBuild2.iterator();
                        while (it.hasNext()) {
                        }
                        Modifier modifierThen2 = companion.then(companionThen2);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal2, centerVertically, composerStartRestartGroup, (((i302 >> 3) & 1008) >> 3) & 126);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        Arrangement.Horizontal horizontal42 = horizontal2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (!composerStartRestartGroup.getInserting()) {
                        }
                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4495constructorimpl.getInserting()) {
                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                            final RowScope rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j4)), ComposableLambdaKt.rememberComposableLambda(834724160, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.ButtonKt$Button$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31) {
                                    if ((i31 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(834724160, i31, -1, "com.composeunstyled.Button.<anonymous>.<anonymous> (Button.kt:99)");
                                    }
                                    content.invoke(rowScopeInstance2, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            j8 = j7;
                            vertical2 = centerVertically;
                            composer2 = composerStartRestartGroup;
                            shape2 = rectangleShape;
                            paddingValues2 = noPadding;
                            j9 = j112;
                            modifier2 = companion;
                            i24 = iM7100getButtono7Vup1c;
                            z5 = z4;
                            indication4 = indication52;
                            mutableInteractionSource3 = mutableInteractionSource52;
                            horizontal3 = horizontal42;
                            f3 = f2;
                            j10 = j4;
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            rectangleShape = shape;
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            i9 = i4 & 32;
            if (i9 != 0) {
            }
            i10 = i4 & 64;
            if (i10 != 0) {
            }
            i11 = i4 & 128;
            if (i11 != 0) {
            }
            i12 = i4 & 256;
            if (i12 == 0) {
            }
            if ((i2 & C.ENCODING_PCM_32BIT) != 0) {
            }
            if ((i3 & 6) != 0) {
            }
            i15 = i4 & 2048;
            if (i15 == 0) {
            }
            int i2622 = i14;
            i17 = i4 & 4096;
            if (i17 == 0) {
            }
            i19 = i4 & 8192;
            if (i19 == 0) {
            }
            if ((i4 & 16384) == 0) {
            }
            if ((306783379 & i5) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        rectangleShape = shape;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        i9 = i4 & 32;
        if (i9 != 0) {
        }
        i10 = i4 & 64;
        if (i10 != 0) {
        }
        i11 = i4 & 128;
        if (i11 != 0) {
        }
        i12 = i4 & 256;
        if (i12 == 0) {
        }
        if ((i2 & C.ENCODING_PCM_32BIT) != 0) {
        }
        if ((i3 & 6) != 0) {
        }
        i15 = i4 & 2048;
        if (i15 == 0) {
        }
        int i26222 = i14;
        i17 = i4 & 4096;
        if (i17 == 0) {
        }
        i19 = i4 & 8192;
        if (i19 == 0) {
        }
        if ((i4 & 16384) == 0) {
        }
        if ((306783379 & i5) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
