package com.composeunstyled;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.TextUnit;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.exoplayer2.C;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u009d\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u009d\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u001d2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aU\u0010 \u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Text", "", "text", "", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Landroidx/compose/ui/text/TextStyle;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", ViewProps.LINE_HEIGHT, "Landroidx/compose/ui/unit/TextUnit;", "fontSize", ViewProps.LETTER_SPACING, "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "color", "Landroidx/compose/ui/graphics/Color;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "singleLine", "", "minLines", "", "maxLines", ViewProps.OVERFLOW, "Landroidx/compose/ui/text/style/TextOverflow;", "Text-4CEPv18", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;IJJJLandroidx/compose/ui/text/font/FontWeight;JLandroidx/compose/ui/text/font/FontFamily;ZIIILandroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/text/AnnotatedString;", "Text-curKjrk", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;IJJLandroidx/compose/ui/text/font/FontWeight;JJLandroidx/compose/ui/text/font/FontFamily;ZIIILandroidx/compose/runtime/Composer;III)V", "mergeThemed", "mergeThemed-UwpzLow", "(Landroidx/compose/ui/text/TextStyle;IJJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JJLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/text/TextStyle;", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TextKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Text_4CEPv18$lambda$0(String str, Modifier modifier, TextStyle textStyle, int i, long j, long j2, long j3, FontWeight fontWeight, long j4, FontFamily fontFamily, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, Composer composer, int i8) {
        m9920Text4CEPv18(str, modifier, textStyle, i, j, j2, j3, fontWeight, j4, fontFamily, z, i2, i3, i4, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), RecomposeScopeImplKt.updateChangedFlags(i6), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Text_curKjrk$lambda$1(AnnotatedString annotatedString, Modifier modifier, TextStyle textStyle, int i, long j, long j2, FontWeight fontWeight, long j3, long j4, FontFamily fontFamily, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, Composer composer, int i8) {
        m9921TextcurKjrk(annotatedString, modifier, textStyle, i, j, j2, fontWeight, j3, j4, fontFamily, z, i2, i3, i4, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), RecomposeScopeImplKt.updateChangedFlags(i6), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX INFO: renamed from: Text-4CEPv18, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9920Text4CEPv18(final String text, Modifier modifier, TextStyle textStyle, int i, long j, long j2, long j3, FontWeight fontWeight, long j4, FontFamily fontFamily, boolean z, int i2, int i3, int i4, Composer composer, final int i5, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        TextStyle textStyle2;
        int i9;
        int i10;
        long jM8130getUnspecifiedXSAIIZE;
        int i11;
        long j5;
        long jM7388getLetterSpacingXSAIIZE;
        FontWeight fontWeight2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iM7787getUnspecifiede0LSkKk;
        long jM7383getFontSizeXSAIIZE;
        FontWeight fontWeight3;
        long jM5212getUnspecified0d7_KjU;
        FontFamily fontFamily2;
        int i20;
        int i21;
        int i22;
        int i23;
        int iM7832getClipgIe3tQ8;
        boolean z2;
        FontWeight fontWeight4;
        Composer composer2;
        final long j6;
        final TextStyle textStyle3;
        final int i24;
        final int i25;
        final int i26;
        final FontWeight fontWeight5;
        final Modifier modifier3;
        final long j7;
        final boolean z3;
        final FontFamily fontFamily3;
        final int i27;
        final long j8;
        final long j9;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i28;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(389445098);
        if ((i7 & 1) != 0) {
            i8 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i8 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        int i29 = i7 & 2;
        if (i29 != 0) {
            i8 |= 48;
        } else {
            if ((i5 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i5 & 384) != 0) {
                if ((i7 & 4) == 0) {
                    textStyle2 = textStyle;
                    int i30 = composerStartRestartGroup.changed(textStyle2) ? 256 : 128;
                    i8 |= i30;
                } else {
                    textStyle2 = textStyle;
                }
                i8 |= i30;
            } else {
                textStyle2 = textStyle;
            }
            if ((i5 & 3072) != 0) {
                if ((i7 & 8) == 0) {
                    i9 = i;
                    if (composerStartRestartGroup.changed(i9)) {
                        i28 = 2048;
                    }
                    i8 |= i28;
                } else {
                    i9 = i;
                }
                i28 = 1024;
                i8 |= i28;
            } else {
                i9 = i;
            }
            i10 = i7 & 16;
            if (i10 == 0) {
                i8 |= 24576;
                jM8130getUnspecifiedXSAIIZE = j;
            } else {
                jM8130getUnspecifiedXSAIIZE = j;
                if ((i5 & 24576) == 0) {
                    i8 |= composerStartRestartGroup.changed(jM8130getUnspecifiedXSAIIZE) ? 16384 : 8192;
                }
            }
            if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i7 & 32) == 0) {
                    i11 = i29;
                    j5 = j2;
                    int i31 = composerStartRestartGroup.changed(j5) ? 131072 : 65536;
                    i8 |= i31;
                } else {
                    i11 = i29;
                    j5 = j2;
                }
                i8 |= i31;
            } else {
                i11 = i29;
                j5 = j2;
            }
            if ((i5 & 1572864) != 0) {
                jM7388getLetterSpacingXSAIIZE = j3;
                i8 |= ((i7 & 64) == 0 && composerStartRestartGroup.changed(jM7388getLetterSpacingXSAIIZE)) ? 1048576 : 524288;
            } else {
                jM7388getLetterSpacingXSAIIZE = j3;
            }
            if ((i5 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    fontWeight2 = fontWeight;
                    int i32 = composerStartRestartGroup.changed(fontWeight2) ? 8388608 : 4194304;
                    i8 |= i32;
                } else {
                    fontWeight2 = fontWeight;
                }
                i8 |= i32;
            } else {
                fontWeight2 = fontWeight;
            }
            i12 = i7 & 256;
            if (i12 == 0) {
                i8 |= 100663296;
            } else {
                if ((i5 & 100663296) == 0) {
                    i13 = i12;
                    i8 |= composerStartRestartGroup.changed(j4) ? 67108864 : 33554432;
                }
                if ((i5 & C.ENCODING_PCM_32BIT) == 0) {
                    i8 |= ((i7 & 512) == 0 && composerStartRestartGroup.changed(fontFamily)) ? 536870912 : 268435456;
                }
                i14 = i7 & 1024;
                if (i14 != 0) {
                    i15 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    i15 = i6 | (composerStartRestartGroup.changed(z) ? 4 : 2);
                } else {
                    i15 = i6;
                }
                i16 = i7 & 2048;
                if (i16 == 0) {
                    if ((i6 & 48) == 0) {
                        i17 = i16;
                        i15 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
                    }
                    if ((i6 & 384) == 0) {
                        i15 |= ((i7 & 4096) == 0 && composerStartRestartGroup.changed(i3)) ? 256 : 128;
                    }
                    int i33 = i15;
                    i18 = i7 & 8192;
                    if (i18 == 0) {
                        i19 = i33 | 3072;
                    } else if ((i6 & 3072) == 0) {
                        i19 = i33 | (composerStartRestartGroup.changed(i4) ? 2048 : 1024);
                    } else {
                        i19 = i33;
                    }
                    if ((i8 & 306783379) == 306783378 || (i19 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i5 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                ProvidableCompositionLocal<TextStyle> localTextStyle = UtilsKt.getLocalTextStyle();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume = composerStartRestartGroup.consume(localTextStyle);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                i8 &= -897;
                                textStyle2 = (TextStyle) objConsume;
                            }
                            if ((i7 & 8) == 0) {
                                iM7787getUnspecifiede0LSkKk = TextAlign.INSTANCE.m7787getUnspecifiede0LSkKk();
                                i8 &= -7169;
                            } else {
                                iM7787getUnspecifiede0LSkKk = i9;
                            }
                            if (i10 != 0) {
                                jM8130getUnspecifiedXSAIIZE = TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE();
                            }
                            if ((i7 & 32) == 0) {
                                jM7383getFontSizeXSAIIZE = textStyle2.m7383getFontSizeXSAIIZE();
                                i8 &= -458753;
                            } else {
                                jM7383getFontSizeXSAIIZE = j5;
                            }
                            if ((i7 & 64) != 0) {
                                jM7388getLetterSpacingXSAIIZE = textStyle2.m7388getLetterSpacingXSAIIZE();
                                i8 &= -3670017;
                            }
                            if ((i7 & 128) == 0) {
                                fontWeight3 = textStyle2.getFontWeight();
                                i8 &= -29360129;
                            } else {
                                fontWeight3 = fontWeight2;
                            }
                            jM5212getUnspecified0d7_KjU = i13 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j4;
                            if ((i7 & 512) == 0) {
                                fontFamily2 = textStyle2.getFontFamily();
                                i8 &= -1879048193;
                            } else {
                                fontFamily2 = fontFamily;
                            }
                            boolean z4 = i14 == 0 ? false : z;
                            i20 = i17 == 0 ? 1 : i2;
                            int i34 = iM7787getUnspecifiede0LSkKk;
                            if ((i7 & 4096) == 0) {
                                i21 = z4 ? 1 : Integer.MAX_VALUE;
                                i19 &= -897;
                            } else {
                                i21 = i3;
                            }
                            if (i18 == 0) {
                                iM7832getClipgIe3tQ8 = TextOverflow.INSTANCE.m7832getClipgIe3tQ8();
                                int i35 = i8;
                                i22 = i19;
                                i23 = i35;
                            } else {
                                int i36 = i8;
                                i22 = i19;
                                i23 = i36;
                                iM7832getClipgIe3tQ8 = i4;
                            }
                            z2 = z4;
                            j5 = jM7383getFontSizeXSAIIZE;
                            i9 = i34;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i7 & 4) != 0) {
                                i8 &= -897;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                            }
                            if ((i7 & 64) != 0) {
                                i8 &= -3670017;
                            }
                            if ((i7 & 128) != 0) {
                                i8 &= -29360129;
                            }
                            if ((i7 & 512) != 0) {
                                i8 &= -1879048193;
                            }
                            if ((i7 & 4096) != 0) {
                                i19 &= -897;
                            }
                            int i37 = i8;
                            i22 = i19;
                            i23 = i37;
                            jM5212getUnspecified0d7_KjU = j4;
                            i20 = i2;
                            i21 = i3;
                            iM7832getClipgIe3tQ8 = i4;
                            fontWeight3 = fontWeight2;
                            fontFamily2 = fontFamily;
                            z2 = z;
                        }
                        composerStartRestartGroup.endDefaults();
                        int i38 = iM7832getClipgIe3tQ8;
                        if (ComposerKt.isTraceInProgress()) {
                            fontWeight4 = fontWeight3;
                        } else {
                            fontWeight4 = fontWeight3;
                            ComposerKt.traceEventStart(389445098, i23, i22, "com.composeunstyled.Text (Text.kt:59)");
                        }
                        int i39 = i23 >> 9;
                        int i40 = i23;
                        TextStyle textStyleM9922mergeThemedUwpzLow = m9922mergeThemedUwpzLow(textStyle2, i9, j5, jM5212getUnspecified0d7_KjU, fontWeight4, fontFamily2, jM8130getUnspecifiedXSAIIZE, jM7388getLetterSpacingXSAIIZE, composerStartRestartGroup, (i39 & 896) | ((i23 >> 6) & 126) | ((i40 >> 15) & 7168) | (57344 & i39) | ((i40 >> 12) & 458752) | (3670016 & (i40 << 6)) | ((i40 << 3) & 29360128), 0);
                        FontWeight fontWeight6 = fontWeight4;
                        composer2 = composerStartRestartGroup;
                        BasicTextKt.m1568BasicTextRWo7tUw(text, modifier2, textStyleM9922mergeThemedUwpzLow, (Function1<? super TextLayoutResult, Unit>) null, i38, false, i21, i20, (ColorProducer) null, (TextAutoSize) null, composer2, (i40 & 126) | ((i22 << 3) & 57344) | ((i22 << 12) & 3670016) | ((i22 << 18) & 29360128), 808);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j6 = jM8130getUnspecifiedXSAIIZE;
                        textStyle3 = textStyle2;
                        i24 = i21;
                        i25 = i20;
                        i26 = i38;
                        fontWeight5 = fontWeight6;
                        modifier3 = modifier2;
                        j7 = jM5212getUnspecified0d7_KjU;
                        long j10 = jM7388getLetterSpacingXSAIIZE;
                        z3 = z2;
                        fontFamily3 = fontFamily2;
                        i27 = i9;
                        j8 = j5;
                        j9 = j10;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        i25 = i2;
                        i24 = i3;
                        i26 = i4;
                        composer2 = composerStartRestartGroup;
                        j6 = jM8130getUnspecifiedXSAIIZE;
                        modifier3 = modifier2;
                        textStyle3 = textStyle2;
                        j7 = j4;
                        fontWeight5 = fontWeight2;
                        i27 = i9;
                        j8 = j5;
                        j9 = jM7388getLetterSpacingXSAIIZE;
                        fontFamily3 = fontFamily;
                        z3 = z;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TextKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextKt.Text_4CEPv18$lambda$0(text, modifier3, textStyle3, i27, j6, j8, j9, fontWeight5, j7, fontFamily3, z3, i25, i24, i26, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i15 |= 48;
                i17 = i16;
                if ((i6 & 384) == 0) {
                }
                int i332 = i15;
                i18 = i7 & 8192;
                if (i18 == 0) {
                }
                if ((i8 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i5 & 1) != 0) {
                        if (i11 != 0) {
                        }
                        if ((i7 & 4) != 0) {
                        }
                        if ((i7 & 8) == 0) {
                        }
                        if (i10 != 0) {
                        }
                        if ((i7 & 32) == 0) {
                        }
                        if ((i7 & 64) != 0) {
                        }
                        if ((i7 & 128) == 0) {
                        }
                        if (i13 == 0) {
                        }
                        if ((i7 & 512) == 0) {
                        }
                        if (i14 == 0) {
                        }
                        if (i17 == 0) {
                        }
                        int i342 = iM7787getUnspecifiede0LSkKk;
                        if ((i7 & 4096) == 0) {
                        }
                        if (i18 == 0) {
                        }
                        z2 = z4;
                        j5 = jM7383getFontSizeXSAIIZE;
                        i9 = i342;
                        composerStartRestartGroup.endDefaults();
                        int i382 = iM7832getClipgIe3tQ8;
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        int i392 = i23 >> 9;
                        int i402 = i23;
                        TextStyle textStyleM9922mergeThemedUwpzLow2 = m9922mergeThemedUwpzLow(textStyle2, i9, j5, jM5212getUnspecified0d7_KjU, fontWeight4, fontFamily2, jM8130getUnspecifiedXSAIIZE, jM7388getLetterSpacingXSAIIZE, composerStartRestartGroup, (i392 & 896) | ((i23 >> 6) & 126) | ((i402 >> 15) & 7168) | (57344 & i392) | ((i402 >> 12) & 458752) | (3670016 & (i402 << 6)) | ((i402 << 3) & 29360128), 0);
                        FontWeight fontWeight62 = fontWeight4;
                        composer2 = composerStartRestartGroup;
                        BasicTextKt.m1568BasicTextRWo7tUw(text, modifier2, textStyleM9922mergeThemedUwpzLow2, (Function1<? super TextLayoutResult, Unit>) null, i382, false, i21, i20, (ColorProducer) null, (TextAutoSize) null, composer2, (i402 & 126) | ((i22 << 3) & 57344) | ((i22 << 12) & 3670016) | ((i22 << 18) & 29360128), 808);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        j6 = jM8130getUnspecifiedXSAIIZE;
                        textStyle3 = textStyle2;
                        i24 = i21;
                        i25 = i20;
                        i26 = i382;
                        fontWeight5 = fontWeight62;
                        modifier3 = modifier2;
                        j7 = jM5212getUnspecified0d7_KjU;
                        long j102 = jM7388getLetterSpacingXSAIIZE;
                        z3 = z2;
                        fontFamily3 = fontFamily2;
                        i27 = i9;
                        j8 = j5;
                        j9 = j102;
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i13 = i12;
            if ((i5 & C.ENCODING_PCM_32BIT) == 0) {
            }
            i14 = i7 & 1024;
            if (i14 != 0) {
            }
            i16 = i7 & 2048;
            if (i16 == 0) {
            }
            i17 = i16;
            if ((i6 & 384) == 0) {
            }
            int i3322 = i15;
            i18 = i7 & 8192;
            if (i18 == 0) {
            }
            if ((i8 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i5 & 384) != 0) {
        }
        if ((i5 & 3072) != 0) {
        }
        i10 = i7 & 16;
        if (i10 == 0) {
        }
        if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
        }
        if ((i5 & 1572864) != 0) {
        }
        if ((i5 & 12582912) != 0) {
        }
        i12 = i7 & 256;
        if (i12 == 0) {
        }
        i13 = i12;
        if ((i5 & C.ENCODING_PCM_32BIT) == 0) {
        }
        i14 = i7 & 1024;
        if (i14 != 0) {
        }
        i16 = i7 & 2048;
        if (i16 == 0) {
        }
        i17 = i16;
        if ((i6 & 384) == 0) {
        }
        int i33222 = i15;
        i18 = i7 & 8192;
        if (i18 == 0) {
        }
        if ((i8 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /* JADX INFO: renamed from: Text-curKjrk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9921TextcurKjrk(final AnnotatedString text, Modifier modifier, TextStyle textStyle, int i, long j, long j2, FontWeight fontWeight, long j3, long j4, FontFamily fontFamily, boolean z, int i2, int i3, int i4, Composer composer, final int i5, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        TextStyle textStyle2;
        int i9;
        long jM7383getFontSizeXSAIIZE;
        int i10;
        long j5;
        FontWeight fontWeight2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iM7787getUnspecifiede0LSkKk;
        long jM7388getLetterSpacingXSAIIZE;
        long jM5212getUnspecified0d7_KjU;
        long jM8130getUnspecifiedXSAIIZE;
        FontFamily fontFamily2;
        boolean z2;
        int i19;
        int i20;
        int iM7832getClipgIe3tQ8;
        FontFamily fontFamily3;
        Composer composer2;
        final boolean z3;
        final int i21;
        final long j6;
        final FontFamily fontFamily4;
        final long j7;
        final TextStyle textStyle3;
        final int i22;
        final long j8;
        final int i23;
        final int i24;
        final FontWeight fontWeight3;
        final Modifier modifier3;
        final long j9;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i25;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(-973058382);
        if ((i7 & 1) != 0) {
            i8 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i8 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        int i26 = i7 & 2;
        if (i26 != 0) {
            i8 |= 48;
        } else {
            if ((i5 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i5 & 384) != 0) {
                if ((i7 & 4) == 0) {
                    textStyle2 = textStyle;
                    int i27 = composerStartRestartGroup.changed(textStyle2) ? 256 : 128;
                    i8 |= i27;
                } else {
                    textStyle2 = textStyle;
                }
                i8 |= i27;
            } else {
                textStyle2 = textStyle;
            }
            if ((i5 & 3072) != 0) {
                if ((i7 & 8) == 0) {
                    i9 = i;
                    if (composerStartRestartGroup.changed(i9)) {
                        i25 = 2048;
                    }
                    i8 |= i25;
                } else {
                    i9 = i;
                }
                i25 = 1024;
                i8 |= i25;
            } else {
                i9 = i;
            }
            if ((i5 & 24576) != 0) {
                jM7383getFontSizeXSAIIZE = j;
                i8 |= ((i7 & 16) == 0 && composerStartRestartGroup.changed(jM7383getFontSizeXSAIIZE)) ? 16384 : 8192;
            } else {
                jM7383getFontSizeXSAIIZE = j;
            }
            if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i7 & 32) == 0) {
                    i10 = i26;
                    j5 = j2;
                    int i28 = composerStartRestartGroup.changed(j5) ? 131072 : 65536;
                    i8 |= i28;
                } else {
                    i10 = i26;
                    j5 = j2;
                }
                i8 |= i28;
            } else {
                i10 = i26;
                j5 = j2;
            }
            if ((i5 & 1572864) != 0) {
                fontWeight2 = fontWeight;
                i8 |= ((i7 & 64) == 0 && composerStartRestartGroup.changed(fontWeight2)) ? 1048576 : 524288;
            } else {
                fontWeight2 = fontWeight;
            }
            i11 = i7 & 128;
            if (i11 == 0) {
                i8 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                i8 |= composerStartRestartGroup.changed(j3) ? 8388608 : 4194304;
            }
            i12 = i7 & 256;
            if (i12 == 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                i8 |= composerStartRestartGroup.changed(j4) ? 67108864 : 33554432;
            }
            if ((i5 & C.ENCODING_PCM_32BIT) == 0) {
                i8 |= ((i7 & 512) == 0 && composerStartRestartGroup.changed(fontFamily)) ? 536870912 : 268435456;
            }
            i13 = i7 & 1024;
            if (i13 == 0) {
                i14 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                i14 = i6 | (composerStartRestartGroup.changed(z) ? 4 : 2);
            } else {
                i14 = i6;
            }
            i15 = i7 & 2048;
            if (i15 != 0) {
                if ((i6 & 48) == 0) {
                    i16 = i15;
                    i14 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
                }
                if ((i6 & 384) == 0) {
                    i14 |= ((i7 & 4096) == 0 && composerStartRestartGroup.changed(i3)) ? 256 : 128;
                }
                int i29 = i14;
                i17 = i7 & 8192;
                if (i17 != 0) {
                    i18 = i29 | 3072;
                } else if ((i6 & 3072) == 0) {
                    i18 = i29 | (composerStartRestartGroup.changed(i4) ? 2048 : 1024);
                } else {
                    i18 = i29;
                }
                if ((i8 & 306783379) != 306783378 || (i18 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i5 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            ProvidableCompositionLocal<TextStyle> localTextStyle = UtilsKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = composerStartRestartGroup.consume(localTextStyle);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            i8 &= -897;
                            textStyle2 = (TextStyle) objConsume;
                        }
                        if ((i7 & 8) == 0) {
                            iM7787getUnspecifiede0LSkKk = TextAlign.INSTANCE.m7787getUnspecifiede0LSkKk();
                            i8 &= -7169;
                        } else {
                            iM7787getUnspecifiede0LSkKk = i9;
                        }
                        if ((i7 & 16) != 0) {
                            jM7383getFontSizeXSAIIZE = textStyle2.m7383getFontSizeXSAIIZE();
                            i8 &= -57345;
                        }
                        if ((i7 & 32) == 0) {
                            jM7388getLetterSpacingXSAIIZE = textStyle2.m7388getLetterSpacingXSAIIZE();
                            i8 &= -458753;
                        } else {
                            jM7388getLetterSpacingXSAIIZE = j5;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            fontWeight2 = textStyle2.getFontWeight();
                        }
                        jM5212getUnspecified0d7_KjU = i11 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j3;
                        jM8130getUnspecifiedXSAIIZE = i12 == 0 ? TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE() : j4;
                        if ((i7 & 512) == 0) {
                            fontFamily2 = textStyle2.getFontFamily();
                            i8 = (-1879048193) & i8;
                        } else {
                            fontFamily2 = fontFamily;
                        }
                        z2 = i13 == 0 ? false : z;
                        i19 = i16 == 0 ? 1 : i2;
                        if ((i7 & 4096) == 0) {
                            i20 = z2 ? 1 : Integer.MAX_VALUE;
                            i18 &= -897;
                        } else {
                            i20 = i3;
                        }
                        iM7832getClipgIe3tQ8 = i17 == 0 ? TextOverflow.INSTANCE.m7832getClipgIe3tQ8() : i4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i7 & 4) != 0) {
                            i8 &= -897;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                        }
                        if ((i7 & 512) != 0) {
                            i8 &= -1879048193;
                        }
                        if ((i7 & 4096) != 0) {
                            i18 &= -897;
                        }
                        jM5212getUnspecified0d7_KjU = j3;
                        jM8130getUnspecifiedXSAIIZE = j4;
                        fontFamily2 = fontFamily;
                        z2 = z;
                        i19 = i2;
                        iM7832getClipgIe3tQ8 = i4;
                        iM7787getUnspecifiede0LSkKk = i9;
                        jM7388getLetterSpacingXSAIIZE = j5;
                        i20 = i3;
                    }
                    composerStartRestartGroup.endDefaults();
                    int i30 = iM7787getUnspecifiede0LSkKk;
                    if (ComposerKt.isTraceInProgress()) {
                        fontFamily3 = fontFamily2;
                    } else {
                        fontFamily3 = fontFamily2;
                        ComposerKt.traceEventStart(-973058382, i8, i18, "com.composeunstyled.Text (Text.kt:123)");
                    }
                    int i31 = i8 >> 6;
                    int i32 = i18;
                    int i33 = i8 >> 12;
                    long j10 = jM7388getLetterSpacingXSAIIZE;
                    FontWeight fontWeight4 = fontWeight2;
                    long j11 = jM5212getUnspecified0d7_KjU;
                    long j12 = jM8130getUnspecifiedXSAIIZE;
                    TextStyle textStyleM9922mergeThemedUwpzLow = m9922mergeThemedUwpzLow(textStyle2, i30, jM7383getFontSizeXSAIIZE, j11, fontWeight4, fontFamily3, j12, j10, composerStartRestartGroup, (i33 & 458752) | (i33 & 7168) | (i31 & 1022) | (i31 & 57344) | (i31 & 3670016) | (29360128 & (i8 << 6)), 0);
                    FontFamily fontFamily5 = fontFamily3;
                    composer2 = composerStartRestartGroup;
                    BasicTextKt.m1566BasicTextCL7eQgs(text, modifier2, textStyleM9922mergeThemedUwpzLow, null, iM7832getClipgIe3tQ8, false, i20, i19, null, null, null, composer2, (i8 & 126) | ((i32 << 3) & 57344) | ((i32 << 12) & 3670016) | ((i32 << 18) & 29360128), 0, 1832);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z2;
                    i21 = i30;
                    j6 = j10;
                    fontFamily4 = fontFamily5;
                    j7 = jM7383getFontSizeXSAIIZE;
                    textStyle3 = textStyle2;
                    i22 = i19;
                    j8 = j11;
                    i23 = iM7832getClipgIe3tQ8;
                    i24 = i20;
                    fontWeight3 = fontWeight4;
                    modifier3 = modifier2;
                    j9 = j12;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z3 = z;
                    i22 = i2;
                    i24 = i3;
                    i23 = i4;
                    composer2 = composerStartRestartGroup;
                    i21 = i9;
                    j6 = j5;
                    j7 = jM7383getFontSizeXSAIIZE;
                    modifier3 = modifier2;
                    textStyle3 = textStyle2;
                    fontWeight3 = fontWeight2;
                    j8 = j3;
                    j9 = j4;
                    fontFamily4 = fontFamily;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TextKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextKt.Text_curKjrk$lambda$1(text, modifier3, textStyle3, i21, j7, j6, fontWeight3, j8, j9, fontFamily4, z3, i22, i24, i23, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i14 |= 48;
            i16 = i15;
            if ((i6 & 384) == 0) {
            }
            int i292 = i14;
            i17 = i7 & 8192;
            if (i17 != 0) {
            }
            if ((i8 & 306783379) != 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i5 & 1) != 0) {
                    if (i10 != 0) {
                    }
                    if ((i7 & 4) != 0) {
                    }
                    if ((i7 & 8) == 0) {
                    }
                    if ((i7 & 16) != 0) {
                    }
                    if ((i7 & 32) == 0) {
                    }
                    if ((i7 & 64) != 0) {
                    }
                    if (i11 == 0) {
                    }
                    if (i12 == 0) {
                    }
                    if ((i7 & 512) == 0) {
                    }
                    if (i13 == 0) {
                    }
                    if (i16 == 0) {
                    }
                    if ((i7 & 4096) == 0) {
                    }
                    if (i17 == 0) {
                    }
                    composerStartRestartGroup.endDefaults();
                    int i302 = iM7787getUnspecifiede0LSkKk;
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    int i312 = i8 >> 6;
                    int i322 = i18;
                    int i332 = i8 >> 12;
                    long j102 = jM7388getLetterSpacingXSAIIZE;
                    FontWeight fontWeight42 = fontWeight2;
                    long j112 = jM5212getUnspecified0d7_KjU;
                    long j122 = jM8130getUnspecifiedXSAIIZE;
                    TextStyle textStyleM9922mergeThemedUwpzLow2 = m9922mergeThemedUwpzLow(textStyle2, i302, jM7383getFontSizeXSAIIZE, j112, fontWeight42, fontFamily3, j122, j102, composerStartRestartGroup, (i332 & 458752) | (i332 & 7168) | (i312 & 1022) | (i312 & 57344) | (i312 & 3670016) | (29360128 & (i8 << 6)), 0);
                    FontFamily fontFamily52 = fontFamily3;
                    composer2 = composerStartRestartGroup;
                    BasicTextKt.m1566BasicTextCL7eQgs(text, modifier2, textStyleM9922mergeThemedUwpzLow2, null, iM7832getClipgIe3tQ8, false, i20, i19, null, null, null, composer2, (i8 & 126) | ((i322 << 3) & 57344) | ((i322 << 12) & 3670016) | ((i322 << 18) & 29360128), 0, 1832);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    z3 = z2;
                    i21 = i302;
                    j6 = j102;
                    fontFamily4 = fontFamily52;
                    j7 = jM7383getFontSizeXSAIIZE;
                    textStyle3 = textStyle2;
                    i22 = i19;
                    j8 = j112;
                    i23 = iM7832getClipgIe3tQ8;
                    i24 = i20;
                    fontWeight3 = fontWeight42;
                    modifier3 = modifier2;
                    j9 = j122;
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i5 & 384) != 0) {
        }
        if ((i5 & 3072) != 0) {
        }
        if ((i5 & 24576) != 0) {
        }
        if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
        }
        if ((i5 & 1572864) != 0) {
        }
        i11 = i7 & 128;
        if (i11 == 0) {
        }
        i12 = i7 & 256;
        if (i12 == 0) {
        }
        if ((i5 & C.ENCODING_PCM_32BIT) == 0) {
        }
        i13 = i7 & 1024;
        if (i13 == 0) {
        }
        i15 = i7 & 2048;
        if (i15 != 0) {
        }
        i16 = i15;
        if ((i6 & 384) == 0) {
        }
        int i2922 = i14;
        i17 = i7 & 8192;
        if (i17 != 0) {
        }
        if ((i8 & 306783379) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: renamed from: mergeThemed-UwpzLow, reason: not valid java name */
    public static final TextStyle m9922mergeThemedUwpzLow(TextStyle mergeThemed, int i, long j, long j2, FontWeight fontWeight, FontFamily fontFamily, long j3, long j4, Composer composer, int i2, int i3) {
        Object obj;
        char c;
        char c2;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(mergeThemed, "$this$mergeThemed");
        composer.startReplaceGroup(-1371911913);
        long jM5212getUnspecified0d7_KjU = (i3 & 4) != 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j2;
        long jM8130getUnspecifiedXSAIIZE = (i3 & 32) != 0 ? TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE() : j3;
        long jM8130getUnspecifiedXSAIIZE2 = (i3 & 64) != 0 ? TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE() : j4;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1371911913, i2, -1, "com.composeunstyled.mergeThemed (Text.kt:154)");
        }
        ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContentColor);
        ComposerKt.sourceInformationMarkerEnd(composer);
        long jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
        char c3 = 0;
        char c4 = 1;
        Iterator it = CollectionsKt.listOf((Object[]) new TextAlign[]{TextAlign.m7774boximpl(i), TextAlign.m7774boximpl(mergeThemed.m7393getTextAligne0LSkKk())}).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                c = c3;
                c2 = c4;
                next = null;
                break;
            }
            next = it.next();
            c = c3;
            c2 = c4;
            if (!TextAlign.m7777equalsimpl0(((TextAlign) next).getValue(), TextAlign.INSTANCE.m7787getUnspecifiede0LSkKk())) {
                break;
            }
            c3 = c;
            c4 = c2;
        }
        TextAlign textAlign = (TextAlign) next;
        int value = textAlign != null ? textAlign.getValue() : TextAlign.INSTANCE.m7787getUnspecifiede0LSkKk();
        TextUnit[] textUnitArr = new TextUnit[2];
        textUnitArr[c] = TextUnit.m8109boximpl(j);
        textUnitArr[c2] = TextUnit.m8109boximpl(mergeThemed.m7383getFontSizeXSAIIZE());
        Iterator it2 = CollectionsKt.listOf((Object[]) textUnitArr).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if ((TextUnit.m8117getRawTypeimpl(((TextUnit) next2).getPackedValue()) == 0 ? c2 : c) == 0) {
                break;
            }
        }
        TextUnit textUnit = (TextUnit) next2;
        long packedValue = textUnit != null ? textUnit.getPackedValue() : TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE();
        Color[] colorArr = new Color[3];
        colorArr[c] = Color.m5166boximpl(jM5212getUnspecified0d7_KjU);
        colorArr[c2] = Color.m5166boximpl(jM5186unboximpl);
        colorArr[2] = Color.m5166boximpl(mergeThemed.m7382getColor0d7_KjU());
        Iterator it3 = CollectionsKt.listOf((Object[]) colorArr).iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            if (((Color) next3).m5186unboximpl() != 16) {
                break;
            }
        }
        Color color = (Color) next3;
        long jM5186unboximpl2 = color != null ? color.m5186unboximpl() : Color.INSTANCE.m5212getUnspecified0d7_KjU();
        TextUnit[] textUnitArr2 = new TextUnit[2];
        textUnitArr2[c] = TextUnit.m8109boximpl(jM8130getUnspecifiedXSAIIZE);
        textUnitArr2[c2] = TextUnit.m8109boximpl(mergeThemed.m7391getLineHeightXSAIIZE());
        Iterator it4 = CollectionsKt.listOf((Object[]) textUnitArr2).iterator();
        while (true) {
            if (!it4.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it4.next();
            if ((TextUnit.m8117getRawTypeimpl(((TextUnit) next4).getPackedValue()) == 0 ? c2 : c) == 0) {
                break;
            }
        }
        TextUnit textUnit2 = (TextUnit) next4;
        long packedValue2 = textUnit2 != null ? textUnit2.getPackedValue() : TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE();
        TextUnit[] textUnitArr3 = new TextUnit[2];
        textUnitArr3[c] = TextUnit.m8109boximpl(jM8130getUnspecifiedXSAIIZE2);
        textUnitArr3[c2] = TextUnit.m8109boximpl(mergeThemed.m7388getLetterSpacingXSAIIZE());
        Iterator it5 = CollectionsKt.listOf((Object[]) textUnitArr3).iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next5 = it5.next();
            if ((TextUnit.m8117getRawTypeimpl(((TextUnit) next5).getPackedValue()) == 0 ? c2 : c) == 0) {
                obj = next5;
                break;
            }
        }
        TextUnit textUnit3 = (TextUnit) obj;
        TextStyle textStyleM7372mergedA7vx0o$default = TextStyle.m7372mergedA7vx0o$default(mergeThemed, jM5186unboximpl2, packedValue, fontWeight, null, null, fontFamily, null, textUnit3 != null ? textUnit3.getPackedValue() : TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE(), null, null, null, 0L, null, null, null, value, 0, packedValue2, null, null, 0, 0, null, null, 16613208, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return textStyleM7372mergedA7vx0o$default;
    }
}
