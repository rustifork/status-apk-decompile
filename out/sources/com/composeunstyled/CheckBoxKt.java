package com.composeunstyled;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.selection.ToggleableKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckBox.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¬\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00010\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Checkbox", "", "checked", "", "modifier", "Landroidx/compose/ui/Modifier;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "enabled", "onCheckedChange", "Lkotlin/Function1;", "shape", "Landroidx/compose/ui/graphics/Shape;", ViewProps.BORDER_COLOR, ViewProps.BORDER_WIDTH, "Landroidx/compose/ui/unit/Dp;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indication", "Landroidx/compose/foundation/Indication;", "contentDescription", "", "checkIcon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Checkbox-jVfCSGM", "(ZLandroidx/compose/ui/Modifier;JJZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/Shape;JFLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CheckBoxKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Checkbox_jVfCSGM$lambda$4(boolean z, Modifier modifier, long j, long j2, boolean z2, Function1 function1, Shape shape, long j3, float f, MutableInteractionSource mutableInteractionSource, Indication indication, String str, Function2 function2, int i, int i2, int i3, Composer composer, int i4) {
        m9856CheckboxjVfCSGM(z, modifier, j, j2, z2, function1, shape, j3, f, mutableInteractionSource, indication, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0378 A[LOOP:0: B:216:0x0372->B:218:0x0378, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0129  */
    /* JADX INFO: renamed from: Checkbox-jVfCSGM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9856CheckboxjVfCSGM(final boolean z, Modifier modifier, long j, long j2, boolean z2, Function1<? super Boolean, Unit> function1, Shape shape, long j3, float f, MutableInteractionSource mutableInteractionSource, Indication indication, String str, final Function2<? super Composer, ? super Integer, Unit> checkIcon, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        long jM5211getTransparent0d7_KjU;
        long jM5186unboximpl;
        int i7;
        boolean z3;
        int i8;
        Function1<? super Boolean, Unit> function12;
        int i9;
        Shape shape2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        MutableInteractionSource mutableInteractionSource2;
        Shape shape3;
        Indication indication2;
        int i18;
        final String str2;
        Indication indication3;
        float f2;
        boolean z4;
        int i19;
        int i20;
        long j4;
        List listCreateListBuilder;
        Indication indication4;
        boolean z5;
        long j5;
        float f3;
        Iterator it;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Shape shape4;
        Composer composer2;
        final boolean z6;
        final long j6;
        final Modifier modifier3;
        final MutableInteractionSource mutableInteractionSource3;
        final Function1<? super Boolean, Unit> function13;
        final Indication indication5;
        final long j7;
        final float f4;
        final String str3;
        final long j8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(checkIcon, "checkIcon");
        Composer composerStartRestartGroup = composer.startRestartGroup(1311293288);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i21 = i3 & 2;
        if (i21 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
                i6 = i21;
                jM5211getTransparent0d7_KjU = j;
            } else {
                i6 = i21;
                jM5211getTransparent0d7_KjU = j;
                if ((i & 384) == 0) {
                    i4 |= composerStartRestartGroup.changed(jM5211getTransparent0d7_KjU) ? 256 : 128;
                }
            }
            if ((i & 3072) != 0) {
                jM5186unboximpl = j2;
                i4 |= ((i3 & 8) == 0 && composerStartRestartGroup.changed(jM5186unboximpl)) ? 2048 : 1024;
            } else {
                jM5186unboximpl = j2;
            }
            i7 = i3 & 16;
            if (i7 == 0) {
                i4 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    z3 = z2;
                    i4 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
                }
                i8 = i3 & 32;
                if (i8 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function12 = function1;
                } else {
                    function12 = function1;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(function12) ? 131072 : 65536;
                    }
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    shape2 = shape;
                } else {
                    shape2 = shape;
                    if ((i & 1572864) == 0) {
                        i4 |= composerStartRestartGroup.changed(shape2) ? 1048576 : 524288;
                    }
                }
                i10 = i3 & 128;
                if (i10 != 0) {
                    i4 |= 12582912;
                } else {
                    if ((i & 12582912) == 0) {
                        i11 = i10;
                        i4 |= composerStartRestartGroup.changed(j3) ? 8388608 : 4194304;
                    }
                    i12 = i3 & 256;
                    if (i12 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i4 |= composerStartRestartGroup.changed(f) ? 67108864 : 33554432;
                        }
                        i13 = i3 & 512;
                        if (i13 == 0) {
                            if ((i & C.ENCODING_PCM_32BIT) == 0) {
                                i14 = i13;
                                i4 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 536870912 : 268435456;
                            }
                            if ((i2 & 6) != 0) {
                                i15 = i2 | (((i3 & 1024) == 0 && composerStartRestartGroup.changed(indication)) ? 4 : 2);
                            } else {
                                i15 = i2;
                            }
                            i16 = i3 & 2048;
                            if (i16 == 0) {
                                i15 |= 48;
                                i17 = i16;
                            } else if ((i2 & 48) == 0) {
                                i17 = i16;
                                i15 |= composerStartRestartGroup.changed(str) ? 32 : 16;
                            } else {
                                i17 = i16;
                            }
                            int i22 = i15;
                            if ((i3 & 4096) == 0) {
                                i22 |= 384;
                            } else if ((i2 & 384) == 0) {
                                i22 |= composerStartRestartGroup.changedInstance(checkIcon) ? 256 : 128;
                            }
                            if ((306783379 & i4) == 306783378 || (i22 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i6 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i5 != 0) {
                                        jM5211getTransparent0d7_KjU = Color.INSTANCE.m5211getTransparent0d7_KjU();
                                    }
                                    if ((i3 & 8) != 0) {
                                        ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = composerStartRestartGroup.consume(localContentColor);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                                        i4 &= -7169;
                                    }
                                    if (i7 != 0) {
                                        z3 = true;
                                    }
                                    if (i8 != 0) {
                                        function12 = null;
                                    }
                                    Shape rectangleShape = i9 == 0 ? RectangleShapeKt.getRectangleShape() : shape2;
                                    long jM5212getUnspecified0d7_KjU = i11 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j3;
                                    float fM7925constructorimpl = i12 == 0 ? Dp.m7925constructorimpl(1) : f;
                                    mutableInteractionSource2 = i14 == 0 ? null : mutableInteractionSource;
                                    if ((i3 & 1024) == 0) {
                                        ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                        int i23 = i22;
                                        shape3 = rectangleShape;
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume2 = composerStartRestartGroup.consume(localIndication);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        indication2 = (Indication) objConsume2;
                                        i18 = i23 & (-15);
                                    } else {
                                        int i24 = i22;
                                        shape3 = rectangleShape;
                                        indication2 = indication;
                                        i18 = i24;
                                    }
                                    if (i17 == 0) {
                                        indication3 = indication2;
                                        f2 = fM7925constructorimpl;
                                        z4 = z3;
                                        str2 = null;
                                    } else {
                                        str2 = str;
                                        indication3 = indication2;
                                        f2 = fM7925constructorimpl;
                                        z4 = z3;
                                    }
                                    shape2 = shape3;
                                    i19 = i4;
                                    i20 = i18;
                                    j4 = jM5212getUnspecified0d7_KjU;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 8) != 0) {
                                        i4 &= -7169;
                                    }
                                    if ((i3 & 1024) != 0) {
                                        i22 &= -15;
                                    }
                                    f2 = f;
                                    mutableInteractionSource2 = mutableInteractionSource;
                                    indication3 = indication;
                                    str2 = str;
                                    z4 = z3;
                                    i19 = i4;
                                    i20 = i22;
                                    j4 = j3;
                                }
                                composerStartRestartGroup.endDefaults();
                                long j9 = jM5211getTransparent0d7_KjU;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1311293288, i19, i20, "com.composeunstyled.Checkbox (CheckBox.kt:77)");
                                }
                                composerStartRestartGroup.startReplaceGroup(1727452370);
                                listCreateListBuilder = CollectionsKt.createListBuilder();
                                if (j4 != 16 && !Float.isNaN(f2)) {
                                    listCreateListBuilder.add(BorderKt.m605borderxT4_qwU(Modifier.INSTANCE, f2, j4, shape2));
                                }
                                listCreateListBuilder.add(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, shape2), j9, null, 2, null));
                                if (function12 == null) {
                                    Indication indication6 = indication3;
                                    boolean z7 = z4;
                                    indication4 = indication6;
                                    z5 = z7;
                                    listCreateListBuilder.add(ToggleableKt.m1502toggleableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource2, indication6, z7, Role.m7093boximpl(Role.INSTANCE.m7102getCheckboxo7Vup1c()), function12));
                                } else {
                                    indication4 = indication3;
                                    z5 = z4;
                                }
                                composerStartRestartGroup.startReplaceGroup(1727474277);
                                if (str2 == null) {
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    j5 = j4;
                                    composerStartRestartGroup.startReplaceGroup(5004770);
                                    boolean z8 = (i20 & 112) == 32;
                                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (z8 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function1() { // from class: com.composeunstyled.CheckBoxKt$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return CheckBoxKt.Checkbox_jVfCSGM$lambda$2$lambda$1$lambda$0(str2, (SemanticsPropertyReceiver) obj);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    f3 = f2;
                                    listCreateListBuilder.add(SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue, 1, null));
                                } else {
                                    j5 = j4;
                                    f3 = f2;
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                List listBuild = CollectionsKt.build(listCreateListBuilder);
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Intrinsics.checkNotNull(companion2, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                Modifier.Companion companionThen = companion2;
                                it = listBuild.iterator();
                                while (it.hasNext()) {
                                    companionThen = companionThen.then((Modifier) it.next());
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                Modifier modifierThen = modifier2.then(companionThen);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                composerStartRestartGroup.startReplaceGroup(-469484480);
                                if (z) {
                                    CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(jM5186unboximpl)), ComposableLambdaKt.rememberComposableLambda(-914495223, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.CheckBoxKt$Checkbox$2$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i25) {
                                            if ((i25 & 3) == 2 && composer3.getSkipping()) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-914495223, i25, -1, "com.composeunstyled.Checkbox.<anonymous>.<anonymous> (CheckBox.kt:108)");
                                            }
                                            checkIcon.invoke(composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                shape4 = shape2;
                                composer2 = composerStartRestartGroup;
                                z6 = z5;
                                j6 = jM5186unboximpl;
                                modifier3 = modifier2;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                function13 = function12;
                                indication5 = indication4;
                                j7 = j5;
                                f4 = f3;
                                str3 = str2;
                                j8 = j9;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                indication5 = indication;
                                composer2 = composerStartRestartGroup;
                                z6 = z3;
                                j8 = jM5211getTransparent0d7_KjU;
                                modifier3 = modifier2;
                                function13 = function12;
                                mutableInteractionSource3 = mutableInteractionSource;
                                str3 = str;
                                shape4 = shape2;
                                j6 = jM5186unboximpl;
                                j7 = j3;
                                f4 = f;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.CheckBoxKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CheckBoxKt.Checkbox_jVfCSGM$lambda$4(z, modifier3, j8, j6, z6, function13, shape4, j7, f4, mutableInteractionSource3, indication5, str3, checkIcon, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i4 |= C.ENCODING_PCM_32BIT;
                        i14 = i13;
                        if ((i2 & 6) != 0) {
                        }
                        i16 = i3 & 2048;
                        if (i16 == 0) {
                        }
                        int i222 = i15;
                        if ((i3 & 4096) == 0) {
                        }
                        if ((306783379 & i4) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i6 != 0) {
                                }
                                if (i5 != 0) {
                                }
                                if ((i3 & 8) != 0) {
                                }
                                if (i7 != 0) {
                                }
                                if (i8 != 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i11 == 0) {
                                }
                                if (i12 == 0) {
                                }
                                if (i14 == 0) {
                                }
                                if ((i3 & 1024) == 0) {
                                }
                                if (i17 == 0) {
                                }
                                shape2 = shape3;
                                i19 = i4;
                                i20 = i18;
                                j4 = jM5212getUnspecified0d7_KjU;
                                composerStartRestartGroup.endDefaults();
                                long j92 = jM5211getTransparent0d7_KjU;
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                composerStartRestartGroup.startReplaceGroup(1727452370);
                                listCreateListBuilder = CollectionsKt.createListBuilder();
                                if (j4 != 16) {
                                    listCreateListBuilder.add(BorderKt.m605borderxT4_qwU(Modifier.INSTANCE, f2, j4, shape2));
                                }
                                listCreateListBuilder.add(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, shape2), j92, null, 2, null));
                                if (function12 == null) {
                                }
                                composerStartRestartGroup.startReplaceGroup(1727474277);
                                if (str2 == null) {
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                List listBuild2 = CollectionsKt.build(listCreateListBuilder);
                                Modifier.Companion companion22 = Modifier.INSTANCE;
                                Intrinsics.checkNotNull(companion22, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                Modifier.Companion companionThen2 = companion22;
                                it = listBuild2.iterator();
                                while (it.hasNext()) {
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                Modifier modifierThen2 = modifier2.then(companionThen2);
                                Alignment center2 = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (!composerStartRestartGroup.getInserting()) {
                                }
                                composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!composerM4495constructorimpl.getInserting()) {
                                    composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                    composerStartRestartGroup.startReplaceGroup(-469484480);
                                    if (z) {
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    shape4 = shape2;
                                    composer2 = composerStartRestartGroup;
                                    z6 = z5;
                                    j6 = jM5186unboximpl;
                                    modifier3 = modifier2;
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    function13 = function12;
                                    indication5 = indication4;
                                    j7 = j5;
                                    f4 = f3;
                                    str3 = str2;
                                    j8 = j92;
                                }
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i13 = i3 & 512;
                    if (i13 == 0) {
                    }
                    i14 = i13;
                    if ((i2 & 6) != 0) {
                    }
                    i16 = i3 & 2048;
                    if (i16 == 0) {
                    }
                    int i2222 = i15;
                    if ((i3 & 4096) == 0) {
                    }
                    if ((306783379 & i4) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                i11 = i10;
                i12 = i3 & 256;
                if (i12 == 0) {
                }
                i13 = i3 & 512;
                if (i13 == 0) {
                }
                i14 = i13;
                if ((i2 & 6) != 0) {
                }
                i16 = i3 & 2048;
                if (i16 == 0) {
                }
                int i22222 = i15;
                if ((i3 & 4096) == 0) {
                }
                if ((306783379 & i4) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            z3 = z2;
            i8 = i3 & 32;
            if (i8 != 0) {
            }
            i9 = i3 & 64;
            if (i9 != 0) {
            }
            i10 = i3 & 128;
            if (i10 != 0) {
            }
            i11 = i10;
            i12 = i3 & 256;
            if (i12 == 0) {
            }
            i13 = i3 & 512;
            if (i13 == 0) {
            }
            i14 = i13;
            if ((i2 & 6) != 0) {
            }
            i16 = i3 & 2048;
            if (i16 == 0) {
            }
            int i222222 = i15;
            if ((i3 & 4096) == 0) {
            }
            if ((306783379 & i4) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        z3 = z2;
        i8 = i3 & 32;
        if (i8 != 0) {
        }
        i9 = i3 & 64;
        if (i9 != 0) {
        }
        i10 = i3 & 128;
        if (i10 != 0) {
        }
        i11 = i10;
        i12 = i3 & 256;
        if (i12 == 0) {
        }
        i13 = i3 & 512;
        if (i13 == 0) {
        }
        i14 = i13;
        if ((i2 & 6) != 0) {
        }
        i16 = i3 & 2048;
        if (i16 == 0) {
        }
        int i2222222 = i15;
        if ((i3 & 4096) == 0) {
        }
        if ((306783379 & i4) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Checkbox_jVfCSGM$lambda$2$lambda$1$lambda$0(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }
}
