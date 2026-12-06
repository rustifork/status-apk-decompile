package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ButtonColors;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.MaterialThemeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5156j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5157k;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5158l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5162p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C5163q;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f9409a = ColorKt.Color$default(71, 118, 238, 0, 8, null);
    public static final long b = Color.INSTANCE.m5213getWhite0d7_KjU();

    public static final class a implements Function3<RowScope, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f9410a;
        public final /* synthetic */ Integer b;
        public final /* synthetic */ long c;

        public a(String str, Integer num, long j) {
            this.f9410a = str;
            this.b = num;
            this.c = j;
        }

        public final void a(RowScope Button, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-469621531, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.RotatingGradientButton.<anonymous> (DEC.kt:230)");
            }
            String str = this.f9410a;
            if (str == null) {
                str = "";
            }
            Integer num = this.b;
            TextUnit textUnitM8109boximpl = num != null ? TextUnit.m8109boximpl(TextUnitKt.getSp(num.intValue())) : null;
            composer.startReplaceableGroup(-1245056940);
            long jM7383getFontSizeXSAIIZE = textUnitM8109boximpl == null ? MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getButton().m7383getFontSizeXSAIIZE() : textUnitM8109boximpl.getPackedValue();
            composer.endReplaceableGroup();
            TextKt.m2504TextfLXpl1I(str, null, this.c, jM7383getFontSizeXSAIIZE, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7833getEllipsisgIe3tQ8(), false, 1, null, null, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 3120, 55250);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            a(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit a(Modifier modifier, String str, Function0 function0, C5163q c5163q, int i, int i2, Composer composer, int i3) {
        a(modifier, str, function0, c5163q, composer, i | 1, i2);
        return Unit.INSTANCE;
    }

    public static final Unit a(int i, Composer composer, int i2) {
        a(composer, i | 1);
        return Unit.INSTANCE;
    }

    public static final Unit a(String str, Function0 function0, Integer num, Integer num2, List list, boolean z, long j, long j2, int i, boolean z2, int i2, int i3, Composer composer, int i4) {
        a(str, function0, num, num2, list, z, j, j2, i, z2, composer, i2 | 1, i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05e1  */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.k] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(Modifier modifier, final String str, final Function0<Unit> onClick, final C5163q decRenderingData, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        float fM7925constructorimpl;
        Modifier.Companion companion;
        int i4;
        Modifier modifierBackground$default;
        float fM7925constructorimpl2;
        ?? r8;
        RoundedCornerShape roundedCornerShapeM1533RoundedCornerShape0680j_4;
        Modifier.Companion companion2;
        int i5;
        int i6;
        Modifier modifier3;
        List<String> listD;
        int i7;
        float fM7925constructorimpl3;
        ?? J;
        Modifier.Companion companion3;
        C5158l c5158lG;
        float fM7925constructorimpl4;
        C5158l c5158lG2;
        String strK;
        ?? I;
        final Modifier modifier4;
        Integer numC;
        String strH;
        String strM;
        Integer numN;
        String strF;
        String strH2;
        Integer numC2;
        List<String> listD2;
        List listListOf;
        Integer numF;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(decRenderingData, "decRenderingData");
        Composer composerStartRestartGroup = composer.startRestartGroup(-264197625);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(onClick) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(decRenderingData) ? 2048 : 1024;
        }
        int i9 = i3;
        if ((i9 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i8 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-264197625, i9, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.DEC (DEC.kt:58)");
            }
            Modifier modifierM632clickableXHw0xAI$default = ClickableKt.m632clickableXHw0xAI$default(SizeKt.fillMaxSize$default(modifier5, 0.0f, 1, null), false, null, null, onClick, 7, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifierM632clickableXHw0xAI$default);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerStartRestartGroup.disableReusing();
            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, density, companion5.getSetDensity());
            Updater.m4502setimpl(composerM4495constructorimpl, layoutDirection, companion5.getSetLayoutDirection());
            Updater.m4502setimpl(composerM4495constructorimpl, viewConfiguration, companion5.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-2137368960);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier.Companion companion6 = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion6, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Horizontal centerHorizontally = companion4.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection2 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf2 = LayoutKt.materializerOf(modifierFillMaxSize$default);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerStartRestartGroup.disableReusing();
            Composer composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
            Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl2, density2, companion5.getSetDensity());
            Updater.m4502setimpl(composerM4495constructorimpl2, layoutDirection2, companion5.getSetLayoutDirection());
            Updater.m4502setimpl(composerM4495constructorimpl2, viewConfiguration2, companion5.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf2.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-1163856341);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            C5156j c5156jF = decRenderingData.f();
            if (c5156jF != null && (numF = c5156jF.f()) != null) {
                fM7925constructorimpl = Dp.m7925constructorimpl(numF.intValue());
            } else {
                fM7925constructorimpl = Dp.m7925constructorimpl(128);
            }
            C5156j c5156jF2 = decRenderingData.f();
            String strD = c5156jF2 != null ? c5156jF2.d() : null;
            C5156j c5156jF3 = decRenderingData.f();
            C5157k c5157kE = c5156jF3 != null ? c5156jF3.e() : null;
            float fM7925constructorimpl5 = Dp.m7925constructorimpl(28);
            Modifier modifierZIndex = ZIndexModifierKt.zIndex(SizeKt.m1220size3ABfNKs(companion6, fM7925constructorimpl), 1.0f);
            if (c5157kE == null || (listD2 = c5157kE.d()) == null) {
                companion = companion6;
                i4 = 2;
            } else {
                if (listD2.isEmpty()) {
                    i4 = 2;
                    listListOf = null;
                } else {
                    i4 = 2;
                    listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5166boximpl(ColorKt.Color(android.graphics.Color.parseColor((String) CollectionsKt.first((List) listD2)))), Color.m5166boximpl(ColorKt.Color(android.graphics.Color.parseColor((String) CollectionsKt.last((List) listD2))))});
                }
                if (listListOf != null) {
                    Brush.Companion companion7 = Brush.INSTANCE;
                    Offset.Companion companion8 = Offset.INSTANCE;
                    modifierBackground$default = BackgroundKt.background$default(companion6, Brush.Companion.m5126linearGradientmHitzGk$default(companion7, listListOf, companion8.m4948getZeroF1C5BW0(), companion8.m4946getInfiniteF1C5BW0(), 0, 8, (Object) null), RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(fM7925constructorimpl5), 0.0f, 4, null);
                    companion = companion6;
                    if (modifierBackground$default == null) {
                    }
                    if (modifierBackground$default == null) {
                    }
                    Modifier modifierThen = modifierZIndex.then(modifierBackground$default);
                    if (c5157kE != null && (numC2 = c5157kE.c()) != null) {
                        fM7925constructorimpl2 = Dp.m7925constructorimpl(numC2.intValue());
                    } else {
                        fM7925constructorimpl2 = Dp.m7925constructorimpl(4);
                    }
                    Modifier modifierM1168padding3ABfNKs = PaddingKt.m1168padding3ABfNKs(modifierThen, fM7925constructorimpl2);
                    if ((c5157kE == null ? c5157kE.d() : null) == null) {
                        roundedCornerShapeM1533RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(fM7925constructorimpl5);
                        r8 = 0;
                    } else {
                        r8 = 0;
                        roundedCornerShapeM1533RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(Dp.m7925constructorimpl(0));
                    }
                    Modifier modifierClip = ClipKt.clip(modifierM1168padding3ABfNKs, roundedCornerShapeM1533RoundedCornerShape0680j_4);
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), r8, composerStartRestartGroup, r8);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    Density density3 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    LayoutDirection layoutDirection3 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                    ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                    Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf3 = LayoutKt.materializerOf(modifierClip);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (!composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerStartRestartGroup.disableReusing();
                    Composer composerM4495constructorimpl3 = Updater.m4495constructorimpl(composerStartRestartGroup);
                    Updater.m4502setimpl(composerM4495constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion5.getSetMeasurePolicy());
                    Updater.m4502setimpl(composerM4495constructorimpl3, density3, companion5.getSetDensity());
                    Updater.m4502setimpl(composerM4495constructorimpl3, layoutDirection3, companion5.getSetLayoutDirection());
                    Updater.m4502setimpl(composerM4495constructorimpl3, viewConfiguration3, companion5.getSetViewConfiguration());
                    composerStartRestartGroup.enableReusing();
                    function3MaterializerOf3.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    composerStartRestartGroup.startReplaceableGroup(-2137368960);
                    k.a(strD, ContentScale.INSTANCE.getCrop(), SizeKt.m1220size3ABfNKs(companion, fM7925constructorimpl), composerStartRestartGroup, 48);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(1049067275);
                    if (str == null) {
                        SpacerKt.Spacer(SizeKt.m1206height3ABfNKs(companion, Dp.m7925constructorimpl(12)), composerStartRestartGroup, 6);
                        long jM5213getWhite0d7_KjU = Color.INSTANCE.m5213getWhite0d7_KjU();
                        Integer numE = decRenderingData.e();
                        TextUnit textUnitM8109boximpl = numE != null ? TextUnit.m8109boximpl(TextUnitKt.getSp(numE.intValue())) : null;
                        composerStartRestartGroup.startReplaceableGroup(1049073645);
                        long jM7383getFontSizeXSAIIZE = textUnitM8109boximpl == null ? MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getButton().m7383getFontSizeXSAIIZE() : textUnitM8109boximpl.getPackedValue();
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = modifier5;
                        i6 = i9;
                        i5 = i4;
                        companion2 = companion;
                        listD = null;
                        TextKt.m2504TextfLXpl1I(str, null, jM5213getWhite0d7_KjU, jM7383getFontSizeXSAIIZE, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7833getEllipsisgIe3tQ8(), false, 2, null, null, composerStartRestartGroup, ((i9 >> 3) & 14) | 196992, 3120, 55250);
                        composerStartRestartGroup = composerStartRestartGroup;
                    } else {
                        companion2 = companion;
                        i5 = i4;
                        i6 = i9;
                        modifier3 = modifier5;
                        listD = null;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (decRenderingData.h() == null) {
                        fM7925constructorimpl3 = Dp.m7925constructorimpl(r0.i());
                        i7 = 12;
                    } else {
                        i7 = 12;
                        fM7925constructorimpl3 = Dp.m7925constructorimpl(12);
                    }
                    C5162p c5162pH = decRenderingData.h();
                    long jM5214getYellow0d7_KjU = (c5162pH != null || (strH2 = c5162pH.h()) == null) ? Color.INSTANCE.m5214getYellow0d7_KjU() : ColorKt.Color(android.graphics.Color.parseColor(strH2));
                    C5162p c5162pH2 = decRenderingData.h();
                    long jM5206getGray0d7_KjU = (c5162pH2 != null || (strF = c5162pH2.f()) == null) ? Color.INSTANCE.m5206getGray0d7_KjU() : ColorKt.Color(android.graphics.Color.parseColor(strF));
                    C5162p c5162pH3 = decRenderingData.h();
                    int iG = c5162pH3 == null ? c5162pH3.g() : 9;
                    C5162p c5162pH4 = decRenderingData.h();
                    J = c5162pH4 == null ? c5162pH4.j() : listD;
                    composerStartRestartGroup.startReplaceableGroup(1049096610);
                    if (J != 0) {
                        companion3 = companion2;
                    } else {
                        float fFloatValue = J.floatValue();
                        companion3 = companion2;
                        SpacerKt.Spacer(SizeKt.m1206height3ABfNKs(companion3, Dp.m7925constructorimpl(i7)), composerStartRestartGroup, 6);
                        x.a(fFloatValue, 5, fM7925constructorimpl3, jM5214getYellow0d7_KjU, jM5206getGray0d7_KjU, iG, null, composerStartRestartGroup, 48, 64);
                        Unit unit = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    c5158lG = decRenderingData.g();
                    if (c5158lG == null && (numN = c5158lG.n()) != null) {
                        fM7925constructorimpl4 = Dp.m7925constructorimpl(numN.intValue());
                    } else {
                        fM7925constructorimpl4 = Dp.m7925constructorimpl(8);
                    }
                    SpacerKt.Spacer(SizeKt.m1206height3ABfNKs(companion3, fM7925constructorimpl4), composerStartRestartGroup, 0);
                    c5158lG2 = decRenderingData.g();
                    if (c5158lG2 != null || (strK = c5158lG2.k()) == null) {
                        strK = "GET";
                    }
                    C5158l c5158lG3 = decRenderingData.g();
                    ?? J2 = c5158lG3 == null ? c5158lG3.j() : listD;
                    C5158l c5158lG4 = decRenderingData.g();
                    ?? L = c5158lG4 == null ? c5158lG4.l() : listD;
                    C5158l c5158lG5 = decRenderingData.g();
                    I = c5158lG5 == null ? c5158lG5.i() : listD;
                    C5158l c5158lG6 = decRenderingData.g();
                    long jColor = (c5158lG6 != null || (strM = c5158lG6.m()) == null) ? b : ColorKt.Color(android.graphics.Color.parseColor(strM));
                    C5158l c5158lG7 = decRenderingData.g();
                    long jColor2 = (c5158lG7 != null || (strH = c5158lG7.h()) == null) ? f9409a : ColorKt.Color(android.graphics.Color.parseColor(strH));
                    if (I != 0) {
                        listD = I.d();
                    }
                    a(strK, onClick, J2, L, listD, I == 0, jColor, jColor2, (I != 0 || (numC = I.c()) == null) ? i5 : numC.intValue(), false, composerStartRestartGroup, (i6 >> 3) & 112, 512);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier4 = modifier3;
                } else {
                    companion = companion6;
                }
                modifierBackground$default = companion;
                if (modifierBackground$default == null) {
                }
                Modifier modifierThen2 = modifierZIndex.then(modifierBackground$default);
                if (c5157kE != null) {
                    fM7925constructorimpl2 = Dp.m7925constructorimpl(4);
                    Modifier modifierM1168padding3ABfNKs2 = PaddingKt.m1168padding3ABfNKs(modifierThen2, fM7925constructorimpl2);
                    if ((c5157kE == null ? c5157kE.d() : null) == null) {
                    }
                    Modifier modifierClip2 = ClipKt.clip(modifierM1168padding3ABfNKs2, roundedCornerShapeM1533RoundedCornerShape0680j_4);
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy22 = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), r8, composerStartRestartGroup, r8);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    Density density32 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    LayoutDirection layoutDirection32 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                    ViewConfiguration viewConfiguration32 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                    Function0<ComposeUiNode> constructor32 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf32 = LayoutKt.materializerOf(modifierClip2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (!composerStartRestartGroup.getInserting()) {
                    }
                    composerStartRestartGroup.disableReusing();
                    Composer composerM4495constructorimpl32 = Updater.m4495constructorimpl(composerStartRestartGroup);
                    Updater.m4502setimpl(composerM4495constructorimpl32, measurePolicyRememberBoxMeasurePolicy22, companion5.getSetMeasurePolicy());
                    Updater.m4502setimpl(composerM4495constructorimpl32, density32, companion5.getSetDensity());
                    Updater.m4502setimpl(composerM4495constructorimpl32, layoutDirection32, companion5.getSetLayoutDirection());
                    Updater.m4502setimpl(composerM4495constructorimpl32, viewConfiguration32, companion5.getSetViewConfiguration());
                    composerStartRestartGroup.enableReusing();
                    function3MaterializerOf32.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    composerStartRestartGroup.startReplaceableGroup(-2137368960);
                    k.a(strD, ContentScale.INSTANCE.getCrop(), SizeKt.m1220size3ABfNKs(companion, fM7925constructorimpl), composerStartRestartGroup, 48);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(1049067275);
                    if (str == null) {
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (decRenderingData.h() == null) {
                    }
                    C5162p c5162pH5 = decRenderingData.h();
                    if (c5162pH5 != null) {
                        long jM5214getYellow0d7_KjU2 = (c5162pH5 != null || (strH2 = c5162pH5.h()) == null) ? Color.INSTANCE.m5214getYellow0d7_KjU() : ColorKt.Color(android.graphics.Color.parseColor(strH2));
                        C5162p c5162pH22 = decRenderingData.h();
                        if (c5162pH22 != null) {
                            long jM5206getGray0d7_KjU2 = (c5162pH22 != null || (strF = c5162pH22.f()) == null) ? Color.INSTANCE.m5206getGray0d7_KjU() : ColorKt.Color(android.graphics.Color.parseColor(strF));
                            C5162p c5162pH32 = decRenderingData.h();
                            int iG2 = c5162pH32 == null ? c5162pH32.g() : 9;
                            C5162p c5162pH42 = decRenderingData.h();
                            if (c5162pH42 == null) {
                            }
                            composerStartRestartGroup.startReplaceableGroup(1049096610);
                            if (J != 0) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            c5158lG = decRenderingData.g();
                            if (c5158lG == null) {
                                fM7925constructorimpl4 = Dp.m7925constructorimpl(8);
                                SpacerKt.Spacer(SizeKt.m1206height3ABfNKs(companion3, fM7925constructorimpl4), composerStartRestartGroup, 0);
                                c5158lG2 = decRenderingData.g();
                                if (c5158lG2 != null) {
                                    strK = "GET";
                                    C5158l c5158lG32 = decRenderingData.g();
                                    if (c5158lG32 == null) {
                                    }
                                    C5158l c5158lG42 = decRenderingData.g();
                                    if (c5158lG42 == null) {
                                    }
                                    C5158l c5158lG52 = decRenderingData.g();
                                    if (c5158lG52 == null) {
                                    }
                                    C5158l c5158lG62 = decRenderingData.g();
                                    if (c5158lG62 != null) {
                                        long jColor3 = (c5158lG62 != null || (strM = c5158lG62.m()) == null) ? b : ColorKt.Color(android.graphics.Color.parseColor(strM));
                                        C5158l c5158lG72 = decRenderingData.g();
                                        if (c5158lG72 != null) {
                                            if (I != 0) {
                                            }
                                            if (I != 0) {
                                                a(strK, onClick, J2, L, listD, I == 0, jColor3, jColor2, (I != 0 || (numC = I.c()) == null) ? i5 : numC.intValue(), false, composerStartRestartGroup, (i6 >> 3) & 112, 512);
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endNode();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endNode();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.endReplaceableGroup();
                                                if (ComposerKt.isTraceInProgress()) {
                                                }
                                                modifier4 = modifier3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            modifierBackground$default = companion;
            Modifier modifierThen22 = modifierZIndex.then(modifierBackground$default);
            if (c5157kE != null) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.a(modifier4, str, onClick, decRenderingData, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final String str, final Function0<Unit> onClick, final Integer num, final Integer num2, final List<String> list, final boolean z, final long j, final long j2, final int i, boolean z2, Composer composer, final int i2, final int i3) {
        int i4;
        long j3;
        int i5;
        boolean z3;
        State stateAnimateFloat;
        List listListOf;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1721864917);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(onClick) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(num) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(num2) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(list) ? 16384 : 8192;
        }
        if ((i3 & 32) != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 1048576 : 524288;
        }
        if ((i3 & 128) == 0) {
            if ((i2 & 12582912) == 0) {
                j3 = j2;
                i4 |= composerStartRestartGroup.changed(j3) ? 8388608 : 4194304;
            }
            if ((i3 & 256) == 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                i4 |= composerStartRestartGroup.changed(i) ? 67108864 : 33554432;
            }
            i5 = i3 & 512;
            if (i5 == 0) {
                i4 |= C.ENCODING_PCM_32BIT;
            } else if ((i2 & C.ENCODING_PCM_32BIT) == 0) {
                i4 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
            }
            if ((i4 & 306783379) != 306783378 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                z3 = z2;
            } else {
                z3 = i5 == 0 ? false : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1721864917, i4, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.RotatingGradientButton (DEC.kt:176)");
                }
                if (!z3) {
                    composerStartRestartGroup.startReplaceableGroup(-1672286657);
                    stateAnimateFloat = InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition(composerStartRestartGroup, 0), 0.0f, 360.0f, AnimationSpecKt.m487infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(4000, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Restart, 0L, 4, null), composerStartRestartGroup, InfiniteTransition.$stable | 432 | (InfiniteRepeatableSpec.$stable << 9));
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-1671934187);
                    composerStartRestartGroup.startReplaceableGroup(2024277948);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    stateAnimateFloat = (MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                double radians = Math.toRadians(a(stateAnimateFloat));
                long jOffset = OffsetKt.Offset(((float) Math.cos(radians)) * 300.0f, ((float) Math.sin(radians)) * 300.0f);
                double d = radians + 3.141592653589793d;
                long jOffset2 = OffsetKt.Offset(((float) Math.cos(d)) * 300.0f, ((float) Math.sin(d)) * 300.0f);
                if (list == null && !list.isEmpty()) {
                    listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5166boximpl(ColorKt.Color(android.graphics.Color.parseColor((String) CollectionsKt.first((List) list)))), Color.m5166boximpl(ColorKt.Color(android.graphics.Color.parseColor((String) CollectionsKt.last((List) list))))});
                } else {
                    long j4 = f9409a;
                    listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5166boximpl(j4), Color.m5166boximpl(j4)});
                }
                Brush brushM5126linearGradientmHitzGk$default = Brush.Companion.m5126linearGradientmHitzGk$default(Brush.INSTANCE, listListOf, jOffset, jOffset2, 0, 8, (Object) null);
                RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                ButtonColors buttonColorsM2225buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2225buttonColorsro_MJ88(j3, j, 0L, 0L, composerStartRestartGroup, ((i4 >> 21) & 14) | ((i4 >> 15) & 112) | (ButtonDefaults.$stable << 12), 12);
                BorderStroke borderStroke = !z ? new BorderStroke(Dp.m7925constructorimpl(i), brushM5126linearGradientmHitzGk$default, null) : null;
                if (num != null || (modifierM1222sizeVpY3zN4 = SizeKt.m1222sizeVpY3zN4(Modifier.INSTANCE, Dp.m7925constructorimpl(num.intValue()), Dp.m7925constructorimpl(num.intValue() * 0.33f))) == null) {
                    Modifier modifierM1222sizeVpY3zN4 = Modifier.INSTANCE;
                }
                ButtonKt.Button(onClick, modifierM1222sizeVpY3zN4, false, null, null, circleShape, borderStroke, buttonColorsM2225buttonColorsro_MJ88, null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -469621531, true, new a(str, num2, j)), composerStartRestartGroup, ((i4 >> 3) & 14) | C.ENCODING_PCM_32BIT, 284);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                final boolean z4 = z3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return r.a(str, onClick, num, num2, list, z, j, j2, i, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 12582912;
        j3 = j2;
        if ((i3 & 256) == 0) {
        }
        i5 = i3 & 512;
        if (i5 == 0) {
        }
        if ((i4 & 306783379) != 306783378) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            if (!z3) {
            }
            double radians2 = Math.toRadians(a(stateAnimateFloat));
            long jOffset3 = OffsetKt.Offset(((float) Math.cos(radians2)) * 300.0f, ((float) Math.sin(radians2)) * 300.0f);
            double d2 = radians2 + 3.141592653589793d;
            long jOffset22 = OffsetKt.Offset(((float) Math.cos(d2)) * 300.0f, ((float) Math.sin(d2)) * 300.0f);
            if (list == null) {
                long j42 = f9409a;
                listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5166boximpl(j42), Color.m5166boximpl(j42)});
                Brush brushM5126linearGradientmHitzGk$default2 = Brush.Companion.m5126linearGradientmHitzGk$default(Brush.INSTANCE, listListOf, jOffset3, jOffset22, 0, 8, (Object) null);
                RoundedCornerShape circleShape2 = RoundedCornerShapeKt.getCircleShape();
                ButtonColors buttonColorsM2225buttonColorsro_MJ882 = ButtonDefaults.INSTANCE.m2225buttonColorsro_MJ88(j3, j, 0L, 0L, composerStartRestartGroup, ((i4 >> 21) & 14) | ((i4 >> 15) & 112) | (ButtonDefaults.$stable << 12), 12);
                if (!z) {
                }
                if (num != null) {
                    Modifier modifierM1222sizeVpY3zN42 = Modifier.INSTANCE;
                    ButtonKt.Button(onClick, modifierM1222sizeVpY3zN42, false, null, null, circleShape2, borderStroke, buttonColorsM2225buttonColorsro_MJ882, null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -469621531, true, new a(str, num2, j)), composerStartRestartGroup, ((i4 >> 3) & 14) | C.ENCODING_PCM_32BIT, 284);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final void a(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-227963495);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-227963495, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.DECPreview (DEC.kt:246)");
            }
            MaterialThemeKt.MaterialTheme(null, null, null, m.f9400a.a(), composerStartRestartGroup, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return r.a(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float a(State<Float> state) {
        return state.getValue().floatValue();
    }
}
