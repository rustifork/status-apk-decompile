package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import com.moloco.sdk.R;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class z {

    public static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f9432a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Function0<Unit> c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ String f;
        public final /* synthetic */ long g;
        public final /* synthetic */ long h;
        public final /* synthetic */ long i;
        public final /* synthetic */ Painter j;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.z$a$a, reason: collision with other inner class name */
        public static final class C1601a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ long f9433a;
            public final /* synthetic */ Painter b;
            public final /* synthetic */ String c;
            public final /* synthetic */ long d;

            public C1601a(long j, Painter painter, String str, long j2) {
                this.f9433a = j;
                this.b = painter;
                this.c = str;
                this.d = j2;
            }

            public final void a(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(367056260, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.TextIconButton.<anonymous>.<anonymous>.<anonymous> (TextIconButton.kt:75)");
                }
                IconKt.m2351Iconww6aTOc(this.b, this.c, SizeKt.m1221size6HolHcs(Modifier.INSTANCE, this.f9433a), this.d, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                a(composer, num.intValue());
                return Unit.INSTANCE;
            }
        }

        public static final class b implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f9434a;
            public final /* synthetic */ long b;
            public final /* synthetic */ long c;

            public b(String str, long j, long j2) {
                this.f9434a = str;
                this.b = j;
                this.c = j2;
            }

            public final void a(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-618324232, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.TextIconButton.<anonymous>.<anonymous>.<anonymous> (TextIconButton.kt:67)");
                }
                TextKt.m2504TextfLXpl1I(this.f9434a, OffsetKt.m1123offsetVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7925constructorimpl(-1), 1, null), this.b, this.c, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 48, 0, 65520);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                a(composer, num.intValue());
                return Unit.INSTANCE;
            }
        }

        public a(float f, String str, Function0<Unit> function0, boolean z, boolean z2, String str2, long j, long j2, long j3, Painter painter) {
            this.f9432a = f;
            this.b = str;
            this.c = function0;
            this.d = z;
            this.e = z2;
            this.f = str2;
            this.g = j;
            this.h = j2;
            this.i = j3;
            this.j = painter;
        }

        public final void a(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1541935208, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.TextIconButton.<anonymous> (TextIconButton.kt:52)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM1169paddingVpY3zN4 = PaddingKt.m1169paddingVpY3zN4(SizeKt.m1208heightInVpY3zN4$default(companion, this.f9432a, 0.0f, 2, null), Dp.m7925constructorimpl(10), Dp.m7925constructorimpl(6));
            Indication indicationM2531rememberRipple9IZ8Weo = RippleKt.m2531rememberRipple9IZ8Weo(true, 0.0f, 0L, composer, 6, 6);
            composer.startReplaceableGroup(1151230561);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            Modifier modifierM630clickableO2vRcR0$default = ClickableKt.m630clickableO2vRcR0$default(modifierM1169paddingVpY3zN4, (MutableInteractionSource) objRememberedValue, indicationM2531rememberRipple9IZ8Weo, false, this.b, Role.m7093boximpl(Role.INSTANCE.m7100getButtono7Vup1c()), this.c, 4, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            boolean z = this.d;
            boolean z2 = this.e;
            String str = this.f;
            long j = this.g;
            long j2 = this.h;
            long j3 = this.i;
            Painter painter = this.j;
            String str2 = this.b;
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composer, 54);
            composer.startReplaceableGroup(-1323940314);
            Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composer.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifierM630clickableO2vRcR0$default);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            composer.disableReusing();
            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer);
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, density, companion2.getSetDensity());
            Updater.m4502setimpl(composerM4495constructorimpl, layoutDirection, companion2.getSetLayoutDirection());
            Updater.m4502setimpl(composerM4495constructorimpl, viewConfiguration, companion2.getSetViewConfiguration());
            composer.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            composer.startReplaceableGroup(-678309503);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer, -618324232, true, new b(str, j, j2));
            ComposableLambda composableLambda2 = ComposableLambdaKt.composableLambda(composer, 367056260, true, new C1601a(j3, painter, str2, j));
            if (z) {
                composer.startReplaceableGroup(774006835);
                composableLambda.invoke(composer, 6);
                if (z2) {
                    SpacerKt.Spacer(SizeKt.m1225width3ABfNKs(companion, Dp.m7925constructorimpl(4)), composer, 6);
                    composableLambda2.invoke(composer, 6);
                }
                composer.endReplaceableGroup();
            } else {
                composer.startReplaceableGroup(774193331);
                composer.startReplaceableGroup(717711159);
                if (z2) {
                    composableLambda2.invoke(composer, 6);
                    SpacerKt.Spacer(SizeKt.m1225width3ABfNKs(companion, Dp.m7925constructorimpl(4)), composer, 6);
                }
                composer.endReplaceableGroup();
                composableLambda.invoke(composer, 6);
                composer.endReplaceableGroup();
            }
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            a(composer, num.intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit a(int i, Composer composer, int i2) {
        a(composer, i | 1);
        return Unit.INSTANCE;
    }

    public static final Unit a(String str, Painter painter, String str2, long j, Shape shape, long j2, long j3, long j4, boolean z, boolean z2, long j5, Function0 function0, int i, int i2, int i3, Composer composer, int i4) {
        a(str, painter, str2, j, shape, j2, j3, j4, z, z2, j5, function0, composer, i | 1, i2, i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final String text, Painter painter, final String str, final long j, final Shape backgroundShape, final long j2, final long j3, final long j4, boolean z, boolean z2, long j5, final Function0<Unit> onClick, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        String str2;
        long j6;
        long j7;
        long j8;
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        Painter painterPainterResource;
        boolean z4;
        int i10;
        Composer composer2;
        boolean z5;
        long jM8130getUnspecifiedXSAIIZE;
        Painter painter2;
        final Painter painter3;
        Composer composer3;
        final boolean z6;
        final long j9;
        final boolean z7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(backgroundShape, "backgroundShape");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2051575724);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && composerStartRestartGroup.changed(painter)) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                str2 = str;
                i4 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
            }
            if ((i3 & 8) == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    j6 = j;
                    i4 |= composerStartRestartGroup.changed(j6) ? 2048 : 1024;
                }
                if ((i3 & 16) != 0) {
                    i4 |= 24576;
                } else if ((i & 24576) == 0) {
                    i4 |= composerStartRestartGroup.changed(backgroundShape) ? 16384 : 8192;
                }
                if ((i3 & 32) != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i4 |= composerStartRestartGroup.changed(j2) ? 131072 : 65536;
                }
                if ((i3 & 64) != 0) {
                    i4 |= 1572864;
                    j7 = j3;
                } else {
                    j7 = j3;
                    if ((i & 1572864) == 0) {
                        i4 |= composerStartRestartGroup.changed(j7) ? 1048576 : 524288;
                    }
                }
                if ((i3 & 128) != 0) {
                    i4 |= 12582912;
                    j8 = j4;
                } else {
                    j8 = j4;
                    if ((i & 12582912) == 0) {
                        i4 |= composerStartRestartGroup.changed(j8) ? 8388608 : 4194304;
                    }
                }
                i5 = i3 & 256;
                if (i5 != 0) {
                    i4 |= 100663296;
                    z3 = z;
                } else {
                    z3 = z;
                    if ((i & 100663296) == 0) {
                        i4 |= composerStartRestartGroup.changed(z3) ? 67108864 : 33554432;
                    }
                }
                i6 = i3 & 512;
                if (i6 != 0) {
                    i4 |= C.ENCODING_PCM_32BIT;
                } else if ((i & C.ENCODING_PCM_32BIT) == 0) {
                    i4 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
                }
                i7 = i3 & 1024;
                if (i7 != 0) {
                    i9 = i2 | 6;
                    i8 = i7;
                } else {
                    i8 = i7;
                    if ((i2 & 6) == 0) {
                        i9 = i2 | (composerStartRestartGroup.changed(j5) ? 4 : 2);
                    } else {
                        i9 = i2;
                    }
                }
                if ((i3 & 2048) == 0) {
                    if ((i2 & 48) == 0) {
                        i9 |= composerStartRestartGroup.changed(onClick) ? 32 : 16;
                    }
                    int i11 = i9;
                    if ((i4 & 306783379) != 306783378 && (i11 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        painter3 = painter;
                        z6 = z2;
                        j9 = j5;
                        composer3 = composerStartRestartGroup;
                        z7 = z3;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if ((i3 & 2) == 0) {
                                painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.double_arrow_24, composerStartRestartGroup, 0);
                                i4 &= -113;
                            } else {
                                painterPainterResource = painter;
                            }
                            if (i5 != 0) {
                                z3 = true;
                            }
                            boolean z8 = i6 == 0 ? true : z2;
                            if (i8 == 0) {
                                int i12 = i4;
                                z4 = z8;
                                i10 = i12;
                                composer2 = composerStartRestartGroup;
                                z5 = z3;
                                jM8130getUnspecifiedXSAIIZE = TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE();
                                composer2.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    painter2 = painterPainterResource;
                                } else {
                                    painter2 = painterPainterResource;
                                    ComposerKt.traceEventStart(-2051575724, i10, i11, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.TextIconButton (TextIconButton.kt:48)");
                                }
                                Painter painter4 = painter2;
                                Composer composer4 = composer2;
                                a aVar = new a(((Dp) ComparisonsKt.maxOf(Dp.m7923boximpl(DpSize.m8021getHeightD9Ej5fM(j7)), Dp.m7923boximpl(DpSize.m8021getHeightD9Ej5fM(j6)))).m7939unboximpl(), str2, onClick, z5, z4, text, j8, jM8130getUnspecifiedXSAIIZE, j6, painter4);
                                boolean z9 = z5;
                                boolean z10 = z4;
                                long j10 = jM8130getUnspecifiedXSAIIZE;
                                ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer4, -1541935208, true, aVar);
                                int i13 = i10 >> 9;
                                SurfaceKt.m2441SurfaceFjzlyU(null, backgroundShape, j2, 0L, null, 0.0f, composableLambda, composer4, (i13 & 112) | 1572864 | (i13 & 896), 57);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                painter3 = painter4;
                                composer3 = composer4;
                                z6 = z10;
                                j9 = j10;
                                z7 = z9;
                            } else {
                                int i14 = i4;
                                z4 = z8;
                                i10 = i14;
                                composer2 = composerStartRestartGroup;
                                z5 = z3;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                            }
                            painterPainterResource = painter;
                            composer2 = composerStartRestartGroup;
                            i10 = i4;
                            z5 = z3;
                            z4 = z2;
                        }
                        jM8130getUnspecifiedXSAIIZE = j5;
                        composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        Painter painter42 = painter2;
                        Composer composer42 = composer2;
                        a aVar2 = new a(((Dp) ComparisonsKt.maxOf(Dp.m7923boximpl(DpSize.m8021getHeightD9Ej5fM(j7)), Dp.m7923boximpl(DpSize.m8021getHeightD9Ej5fM(j6)))).m7939unboximpl(), str2, onClick, z5, z4, text, j8, jM8130getUnspecifiedXSAIIZE, j6, painter42);
                        boolean z92 = z5;
                        boolean z102 = z4;
                        long j102 = jM8130getUnspecifiedXSAIIZE;
                        ComposableLambda composableLambda2 = ComposableLambdaKt.composableLambda(composer42, -1541935208, true, aVar2);
                        int i132 = i10 >> 9;
                        SurfaceKt.m2441SurfaceFjzlyU(null, backgroundShape, j2, 0L, null, 0.0f, composableLambda2, composer42, (i132 & 112) | 1572864 | (i132 & 896), 57);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        painter3 = painter42;
                        composer3 = composer42;
                        z6 = z102;
                        j9 = j102;
                        z7 = z92;
                    }
                    scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.z$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return z.a(text, painter3, str, j, backgroundShape, j2, j3, j4, z7, z6, j9, onClick, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i9 |= 48;
                int i112 = i9;
                if ((i4 & 306783379) != 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if ((i3 & 2) == 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i8 == 0) {
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            j6 = j;
            if ((i3 & 16) != 0) {
            }
            if ((i3 & 32) != 0) {
            }
            if ((i3 & 64) != 0) {
            }
            if ((i3 & 128) != 0) {
            }
            i5 = i3 & 256;
            if (i5 != 0) {
            }
            i6 = i3 & 512;
            if (i6 != 0) {
            }
            i7 = i3 & 1024;
            if (i7 != 0) {
            }
            if ((i3 & 2048) == 0) {
            }
            int i1122 = i9;
            if ((i4 & 306783379) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        str2 = str;
        if ((i3 & 8) == 0) {
        }
        j6 = j;
        if ((i3 & 16) != 0) {
        }
        if ((i3 & 32) != 0) {
        }
        if ((i3 & 64) != 0) {
        }
        if ((i3 & 128) != 0) {
        }
        i5 = i3 & 256;
        if (i5 != 0) {
        }
        i6 = i3 & 512;
        if (i6 != 0) {
        }
        i7 = i3 & 1024;
        if (i7 != 0) {
        }
        if ((i3 & 2048) == 0) {
        }
        int i11222 = i9;
        if ((i4 & 306783379) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final void a(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-863217207);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-863217207, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.TextIconButtonPreview (TextIconButton.kt:105)");
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.d.a(false, o.f9404a.a(), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.z$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return z.a(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
