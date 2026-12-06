package com.moloco.sdk.internal;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.moloco.sdk.R;
import com.moloco.sdk.internal.ortb.model.C5103a;
import com.moloco.sdk.internal.ortb.model.C5104b;
import com.moloco.sdk.internal.ortb.model.C5105c;
import com.moloco.sdk.internal.ortb.model.F;
import com.moloco.sdk.internal.ortb.model.G;
import com.moloco.sdk.internal.ortb.model.H;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.Q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: renamed from: com.moloco.sdk.internal.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5101d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f8649a = LazyKt.lazy(new Function0() { // from class: com.moloco.sdk.internal.d$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C5101d.b();
        }
    });
    public static final long b = Color.INSTANCE.m5213getWhite0d7_KjU();
    public static final long c = v.a();
    public static final int d = 30;
    public static final long e;
    public static final float f = 0.6f;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8650a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[com.moloco.sdk.internal.ortb.model.w.values().length];
            try {
                iArr[com.moloco.sdk.internal.ortb.model.w.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.moloco.sdk.internal.ortb.model.w.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.moloco.sdk.internal.ortb.model.w.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.moloco.sdk.internal.ortb.model.w.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.moloco.sdk.internal.ortb.model.w.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f8650a = iArr;
            int[] iArr2 = new int[H.values().length];
            try {
                iArr2[H.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[H.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[H.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$b */
    public static final class b implements Function2<Composer, Integer, Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F f8651a;
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.x b;
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.k c;

        public b(F f, com.moloco.sdk.internal.ortb.model.x xVar, com.moloco.sdk.internal.ortb.model.k kVar) {
            this.f8651a = f;
            this.b = xVar;
            this.c = kVar;
        }

        public final Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> a(Composer composer, int i) {
            Color colorE;
            composer.startReplaceableGroup(-1625076729);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1625076729, i, -1, "com.moloco.sdk.internal.determineSkipCloseBehaviorFromDec.<anonymous> (AggregatedOptions.kt:256)");
            }
            float fM7925constructorimpl = Dp.m7925constructorimpl(this.f8651a.getControlSize());
            long jM7947DpSizeYgX7TsA = DpKt.m7947DpSizeYgX7TsA(fM7925constructorimpl, fM7925constructorimpl);
            com.moloco.sdk.internal.ortb.model.x xVar = this.b;
            long jH = (xVar == null || (colorE = xVar.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String()) == null) ? this.f8651a.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String() : colorE.m5186unboximpl();
            Alignment alignmentA = C5101d.a(this.f8651a.getHorizontalAlignment(), this.f8651a.getVerticalAlignment());
            PaddingValues paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(this.f8651a.getPadding()));
            long sp = TextUnitKt.getSp(this.f8651a.getControlSize());
            TextUnitKt.m8132checkArithmeticR2X_6o(sp);
            long jPack = TextUnitKt.pack(TextUnit.m8117getRawTypeimpl(sp), TextUnit.m8119getValueimpl(sp) / 2);
            long jM8028timesGh9hcWk = DpSize.m8028timesGh9hcWk(jM7947DpSizeYgX7TsA, 0.4f);
            Color colorB = this.f8651a.getBackgroundColor();
            Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> function11A = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(alignmentA, paddingValuesM1161PaddingValues0680j_4, jH, jM7947DpSizeYgX7TsA, jPack, C5101d.b(jM8028timesGh9hcWk, colorB != null ? colorB.m5186unboximpl() : C5101d.b, jH, this.b, composer, 0), null, this.c, composer, 0, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return function11A;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit> invoke(Composer composer, Integer num) {
            return a(composer, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$c */
    public static final class c implements Function2<Composer, Integer, Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f8652a;
        public final /* synthetic */ F b;
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.k c;

        public c(boolean z, F f, com.moloco.sdk.internal.ortb.model.k kVar) {
            this.f8652a = z;
            this.b = f;
            this.c = kVar;
        }

        public final Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> a(Composer composer, int i) {
            Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> function11A;
            composer.startReplaceableGroup(1846302992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1846302992, i, -1, "com.moloco.sdk.internal.toCloseButton.<anonymous> (AggregatedOptions.kt:277)");
            }
            if (this.f8652a) {
                function11A = null;
            } else {
                float fM7925constructorimpl = Dp.m7925constructorimpl(this.b.getControlSize());
                long jM7947DpSizeYgX7TsA = DpKt.m7947DpSizeYgX7TsA(fM7925constructorimpl, fM7925constructorimpl);
                Alignment alignmentA = C5101d.a(this.b.getHorizontalAlignment(), this.b.getVerticalAlignment());
                PaddingValues paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(this.b.getPadding()));
                long jH = this.b.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String();
                long sp = TextUnitKt.getSp(this.b.getControlSize());
                TextUnitKt.m8132checkArithmeticR2X_6o(sp);
                long jPack = TextUnitKt.pack(TextUnit.m8117getRawTypeimpl(sp), TextUnit.m8119getValueimpl(sp) / 2);
                Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.moloco_close, composer, 0);
                long jM8028timesGh9hcWk = DpSize.m8028timesGh9hcWk(jM7947DpSizeYgX7TsA, 0.45f);
                Color colorB = this.b.getBackgroundColor();
                function11A = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.s.a(alignmentA, paddingValuesM1161PaddingValues0680j_4, jH, jM7947DpSizeYgX7TsA, jPack, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.s.a(painterPainterResource, jM8028timesGh9hcWk, null, colorB != null ? colorB.m5186unboximpl() : C5101d.b, composer, 0, 4), null, this.c, composer, 0, 64);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return function11A;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit> invoke(Composer composer, Integer num) {
            return a(composer, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$d, reason: collision with other inner class name */
    public static final class C1498d implements Function2<Composer, Integer, Function7<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function2<? super a.AbstractC1650a.c, ? super a.AbstractC1650a.c.EnumC1652a, ? extends Unit>, ? super Function1<? super Boolean, ? extends Unit>, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.B f8653a;

        public C1498d(com.moloco.sdk.internal.ortb.model.B b) {
            this.f8653a = b;
        }

        public final Function7<BoxScope, Boolean, Boolean, Function2<? super a.AbstractC1650a.c, ? super a.AbstractC1650a.c.EnumC1652a, Unit>, Function1<? super Boolean, Unit>, Composer, Integer, Unit> a(Composer composer, int i) {
            long jM7947DpSizeYgX7TsA;
            composer.startReplaceableGroup(1941247592);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1941247592, i, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:98)");
            }
            if (this.f8653a.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String().getControlSize() != null) {
                float fM7925constructorimpl = Dp.m7925constructorimpl(r1.getData());
                jM7947DpSizeYgX7TsA = DpKt.m7947DpSizeYgX7TsA(fM7925constructorimpl, fM7925constructorimpl);
            } else {
                jM7947DpSizeYgX7TsA = C5101d.e;
            }
            Alignment alignmentA = C5101d.a(this.f8653a.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String().getHorizontalAlignment(), this.f8653a.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String().getVerticalAlignment());
            PaddingValues paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(this.f8653a.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String().getPadding()));
            long jM8028timesGh9hcWk = DpSize.m8028timesGh9hcWk(jM7947DpSizeYgX7TsA, 0.6f);
            long jF = this.f8653a.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String().getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String();
            Color colorB = this.f8653a.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String().getBackgroundColor();
            Function7<BoxScope, Boolean, Boolean, Function2<? super a.AbstractC1650a.c, ? super a.AbstractC1650a.c.EnumC1652a, Unit>, Function1<? super Boolean, Unit>, Composer, Integer, Unit> function7A = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.a(jM7947DpSizeYgX7TsA, jM8028timesGh9hcWk, null, colorB != null ? colorB.m5186unboximpl() : C5101d.b, alignmentA, paddingValuesM1161PaddingValues0680j_4, jF, PainterResources_androidKt.painterResource(R.drawable.moloco_volume_off, composer, 0), PainterResources_androidKt.painterResource(R.drawable.moloco_volume_on, composer, 0), null, composer, 0, 516);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return function7A;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Function7<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function2<? super a.AbstractC1650a.c, ? super a.AbstractC1650a.c.EnumC1652a, ? extends Unit>, ? super Function1<? super Boolean, ? extends Unit>, ? super Composer, ? super Integer, ? extends Unit> invoke(Composer composer, Integer num) {
            return a(composer, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$e */
    public static final class e implements Function2<Composer, Integer, Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.B f8654a;

        public e(com.moloco.sdk.internal.ortb.model.B b) {
            this.f8654a = b;
        }

        public final Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> a(Composer composer, int i) {
            Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> function11A;
            Color colorE;
            composer.startReplaceableGroup(1588309742);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1588309742, i, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:113)");
            }
            F skip = this.f8654a.getSkip();
            if (skip == null) {
                function11A = null;
            } else {
                com.moloco.sdk.internal.ortb.model.B b = this.f8654a;
                float fM7925constructorimpl = Dp.m7925constructorimpl(skip.getControlSize());
                long jM7947DpSizeYgX7TsA = DpKt.m7947DpSizeYgX7TsA(fM7925constructorimpl, fM7925constructorimpl);
                com.moloco.sdk.internal.ortb.model.x inlineTextButton = b.getInlineTextButton();
                long jH = (inlineTextButton == null || (colorE = inlineTextButton.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String()) == null) ? skip.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String() : colorE.m5186unboximpl();
                Alignment alignmentA = C5101d.a(skip.getHorizontalAlignment(), skip.getVerticalAlignment());
                PaddingValues paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(skip.getPadding()));
                long sp = TextUnitKt.getSp(skip.getControlSize());
                TextUnitKt.m8132checkArithmeticR2X_6o(sp);
                long jPack = TextUnitKt.pack(TextUnit.m8117getRawTypeimpl(sp), TextUnit.m8119getValueimpl(sp) / 2);
                long jM8028timesGh9hcWk = DpSize.m8028timesGh9hcWk(jM7947DpSizeYgX7TsA, 0.4f);
                Color colorB = skip.getBackgroundColor();
                function11A = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(alignmentA, paddingValuesM1161PaddingValues0680j_4, jH, jM7947DpSizeYgX7TsA, jPack, C5101d.b(jM8028timesGh9hcWk, colorB != null ? colorB.m5186unboximpl() : C5101d.b, jH, b.getInlineTextButton(), composer, 0), null, b.getCountDownTimer(), composer, 0, 64);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return function11A;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit> invoke(Composer composer, Integer num) {
            return a(composer, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$f */
    public static final class f implements Function2<Composer, Integer, Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.B f8655a;

        public f(com.moloco.sdk.internal.ortb.model.B b) {
            this.f8655a = b;
        }

        public final Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> a(Composer composer, int i) {
            Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> function11A;
            composer.startReplaceableGroup(884446767);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(884446767, i, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:134)");
            }
            F skip = this.f8655a.getSkip();
            if (skip == null) {
                function11A = null;
            } else {
                com.moloco.sdk.internal.ortb.model.B b = this.f8655a;
                float fM7925constructorimpl = Dp.m7925constructorimpl(skip.getControlSize());
                long jM7947DpSizeYgX7TsA = DpKt.m7947DpSizeYgX7TsA(fM7925constructorimpl, fM7925constructorimpl);
                Alignment alignmentA = C5101d.a(skip.getHorizontalAlignment(), skip.getVerticalAlignment());
                PaddingValues paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(skip.getPadding()));
                long jH = skip.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String();
                long sp = TextUnitKt.getSp(skip.getControlSize());
                TextUnitKt.m8132checkArithmeticR2X_6o(sp);
                long jPack = TextUnitKt.pack(TextUnit.m8117getRawTypeimpl(sp), TextUnit.m8119getValueimpl(sp) / 2);
                Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.moloco_skip, composer, 0);
                long jM8028timesGh9hcWk = DpSize.m8028timesGh9hcWk(jM7947DpSizeYgX7TsA, 0.4f);
                Color colorB = skip.getBackgroundColor();
                function11A = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(alignmentA, paddingValuesM1161PaddingValues0680j_4, jH, jM7947DpSizeYgX7TsA, jPack, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(painterPainterResource, jM8028timesGh9hcWk, null, colorB != null ? colorB.m5186unboximpl() : C5101d.b, composer, 0, 4), null, b.getCountDownTimer(), composer, 0, 64);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return function11A;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit> invoke(Composer composer, Integer num) {
            return a(composer, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$g */
    public static final class g implements Function2<Composer, Integer, Function7<? super BoxScope, ? super Boolean, ? super StateFlow<? extends i.a>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f8656a;
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.B b;

        public g(boolean z, com.moloco.sdk.internal.ortb.model.B b) {
            this.f8656a = z;
            this.b = b;
        }

        public final Function7<BoxScope, Boolean, StateFlow<? extends i.a>, Function1<? super a.AbstractC1650a.c, Unit>, Function0<Unit>, Composer, Integer, Unit> a(Composer composer, int i) {
            Function7<BoxScope, Boolean, StateFlow<? extends i.a>, Function1<? super a.AbstractC1650a.c, Unit>, Function0<Unit>, Composer, Integer, Unit> function7A;
            Composer composer2;
            com.moloco.sdk.internal.ortb.model.i cta;
            composer.startReplaceableGroup(-874204308);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-874204308, i, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:152)");
            }
            if (this.f8656a || (cta = this.b.getCta()) == null) {
                function7A = null;
                composer2 = composer;
            } else {
                Alignment alignmentA = C5101d.a(cta.getHorizontalAlignment(), cta.getVerticalAlignment());
                PaddingValues paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(cta.getPadding()));
                String strL = cta.getText();
                long jD = cta.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String();
                Color colorB = cta.getBackgroundColor();
                composer2 = composer;
                function7A = v.a(alignmentA, paddingValuesM1161PaddingValues0680j_4, strL, jD, colorB != null ? colorB.m5186unboximpl() : v.a(), cta.getImageUrl(), composer2, 0, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2.endReplaceableGroup();
            return function7A;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Function7<? super BoxScope, ? super Boolean, ? super StateFlow<? extends i.a>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit> invoke(Composer composer, Integer num) {
            return a(composer, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$h */
    public static final class h implements Function2<Composer, Integer, Function5<? super BoxScope, ? super Boolean, ? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.B f8657a;

        public h(com.moloco.sdk.internal.ortb.model.B b) {
            this.f8657a = b;
        }

        public final Function5<BoxScope, Boolean, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i, Composer, Integer, Unit> a(Composer composer, int i) {
            Composer composer2;
            Function5<BoxScope, Boolean, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i, Composer, Integer, Unit> function5A;
            composer.startReplaceableGroup(1485642988);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1485642988, i, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:170)");
            }
            com.moloco.sdk.internal.ortb.model.C progressBar = this.f8657a.getProgressBar();
            if (progressBar == null) {
                function5A = null;
                composer2 = composer;
            } else {
                composer2 = composer;
                function5A = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.a(C5101d.a(progressBar.getHorizontalAlignment(), progressBar.getVerticalAlignment()), PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(progressBar.getPadding())), progressBar.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String(), composer2, 0, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2.endReplaceableGroup();
            return function5A;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Function5<? super BoxScope, ? super Boolean, ? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i, ? super Composer, ? super Integer, ? extends Unit> invoke(Composer composer, Integer num) {
            return a(composer, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$i */
    public static final class i implements Function2<Composer, Integer, Function6<? super BoxScope, ? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j, ? super Function0<? extends Unit>, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.ortb.model.B f8658a;

        public i(com.moloco.sdk.internal.ortb.model.B b) {
            this.f8658a = b;
        }

        public final Function6<BoxScope, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j, Function0<Unit>, Function0<Unit>, Composer, Integer, Unit> a(Composer composer, int i) {
            composer.startReplaceableGroup(1045477038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1045477038, i, -1, "com.moloco.sdk.internal.toVastOptions.<anonymous> (AggregatedOptions.kt:179)");
            }
            G vastPrivacyIcon = this.f8658a.getVastPrivacyIcon();
            composer.startReplaceableGroup(-1135677423);
            Function6<BoxScope, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j, Function0<Unit>, Function0<Unit>, Composer, Integer, Unit> function6A = vastPrivacyIcon == null ? null : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.j.a(C5101d.a(vastPrivacyIcon.getHorizontalAlignment(), vastPrivacyIcon.getVerticalAlignment()), PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(vastPrivacyIcon.getPadding())), composer, 0, 0);
            composer.endReplaceableGroup();
            if (function6A == null) {
                function6A = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.j.a(null, null, composer, 0, 3);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return function6A;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Function6<? super BoxScope, ? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j, ? super Function0<? extends Unit>, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit> invoke(Composer composer, Integer num) {
            return a(composer, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function3<Context, Flow<? extends Boolean>, Flow<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i>, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f8659a = new j();

        public j() {
            super(3, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.class, "defaultProgressBarView", "defaultProgressBarView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/VastProgressBarView;", 1);
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.w invoke(Context p0, Flow<Boolean> p1, Flow<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i> p2) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p2, "p2");
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.c(p0, p1, p2);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.d$k */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function2<Context, Flow<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j>, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f8660a = new k();

        public k() {
            super(2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.class, "defaultVastIconView", "defaultVastIconView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/LinearVastIconView;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k invoke(Context p0, Flow<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j> p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.a(p0, p1);
        }
    }

    static {
        float f2 = 30;
        e = DpKt.m7947DpSizeYgX7TsA(Dp.m7925constructorimpl(f2), Dp.m7925constructorimpl(f2));
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q b(long j2, long j3, long j4, com.moloco.sdk.internal.ortb.model.x xVar, Composer composer, int i2) {
        long jM7947DpSizeYgX7TsA;
        composer.startReplaceableGroup(129538364);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(129538364, i2, -1, "com.moloco.sdk.internal.defaultMolocoSkipAfterCountdownButtonPart (AggregatedOptions.kt:203)");
        }
        composer.startReplaceableGroup(-1579260747);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q qVarA = null;
        String lowerCase = null;
        if (xVar != null) {
            String strK = xVar.getTextPosition();
            if (strK != null) {
                lowerCase = strK.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            boolean z = !Intrinsics.areEqual(lowerCase, "right");
            Boolean boolM = xVar.getUseIcon();
            boolean zBooleanValue = boolM != null ? boolM.booleanValue() : true;
            String strI = xVar.getText();
            if (strI == null) {
                strI = "play store";
            }
            Color colorE = xVar.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String();
            long jM5186unboximpl = colorE != null ? colorE.m5186unboximpl() : j4;
            Color colorA = xVar.getBackgroundColor();
            long jM5186unboximpl2 = colorA != null ? colorA.m5186unboximpl() : j3;
            Integer numC = xVar.getFontSize();
            long sp = numC != null ? TextUnitKt.getSp(numC.intValue()) : TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE();
            if (xVar.getIconSize() != null) {
                float fM7925constructorimpl = Dp.m7925constructorimpl(r2.intValue());
                jM7947DpSizeYgX7TsA = DpKt.m7947DpSizeYgX7TsA(fM7925constructorimpl, fM7925constructorimpl);
            } else {
                jM7947DpSizeYgX7TsA = j2;
            }
            qVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(strI, null, jM7947DpSizeYgX7TsA, null, jM5186unboximpl2, z, zBooleanValue, jM5186unboximpl, sp, composer, 0, 10);
        }
        composer.endReplaceableGroup();
        if (qVarA == null) {
            qVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h.a(PainterResources_androidKt.painterResource(R.drawable.moloco_skip, composer, 0), j2, null, j3, composer, ((i2 << 3) & 112) | ((i2 << 6) & 7168), 4);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return qVarA;
    }

    public static final com.moloco.sdk.internal.ortb.model.B e() {
        return (com.moloco.sdk.internal.ortb.model.B) f8649a.getValue();
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i a(com.moloco.sdk.internal.ortb.model.B b2) {
        Intrinsics.checkNotNullParameter(b2, "<this>");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f fVarA = a(b2, false);
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i(a(b2, false, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) null, 2, (Object) null), fVarA, fVarA);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i a() {
        return a(e());
    }

    public static /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i a(com.moloco.sdk.internal.ortb.model.B b2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g(false, 0.0f, 0, 0, 15, null);
        }
        return a(b2, gVar);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i a(com.moloco.sdk.internal.ortb.model.B b2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g adaptiveBlurConfig) {
        Intrinsics.checkNotNullParameter(b2, "<this>");
        Intrinsics.checkNotNullParameter(adaptiveBlurConfig, "adaptiveBlurConfig");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f fVarA = a(b2, true);
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i(a(b2, true, adaptiveBlurConfig), fVarA, fVarA);
    }

    public static /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g(false, 0.0f, 0, 0, 15, null);
        }
        return a(gVar);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g adaptiveBlurConfig) {
        Intrinsics.checkNotNullParameter(adaptiveBlurConfig, "adaptiveBlurConfig");
        return a(e(), adaptiveBlurConfig);
    }

    public static /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y a(com.moloco.sdk.internal.ortb.model.B b2, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g(false, 0.0f, 0, 0, 15, null);
        }
        return a(b2, z, gVar);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y a(com.moloco.sdk.internal.ortb.model.B b2, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar) {
        com.moloco.sdk.internal.ortb.model.t tVarC;
        UInt uIntA;
        boolean zJ = b2.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String().getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String();
        Boolean bool = b2.getSkip() == null ? null : Boolean.TRUE;
        F skip = b2.getSkip();
        int data = 0;
        int iF = skip != null ? skip.getDelaySeconds() : 0;
        C5105c autoStore = b2.getAutoStore();
        boolean z2 = autoStore != null && autoStore.getEnabled() && b2.getAutoStore().getOnSkip();
        C5105c autoStore2 = b2.getAutoStore();
        boolean z3 = autoStore2 != null && autoStore2.getEnabled();
        int iF2 = b2.getClose().getDelaySeconds();
        com.moloco.sdk.internal.ortb.model.n dec = b2.getDec();
        if (dec != null && (tVarC = dec.getClose()) != null && (uIntA = tVarC.getDelaySeconds()) != null) {
            data = uIntA.getData();
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y(zJ, bool, iF, iF2, data, z2, z3, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.a(0L, new C1498d(b2), a(b2.getClose(), z, b2.getCountDownTimer()), new e(b2), new f(b2), new g(z, b2), p.a(b2.getIsAllAreaClickable()), new h(b2), new i(b2), (Function2) null, (Q) null, !z, 1537, (Object) null), b2.getAndroidInline(), b2.getAutoInline(), gVar);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f a(com.moloco.sdk.internal.ortb.model.B b2, boolean z) {
        com.moloco.sdk.internal.ortb.model.t tVarC;
        UInt uIntA;
        int iF = b2.getClose().getDelaySeconds();
        Function10 function10A = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b.a(0L, a(z, b2.getClose(), b2.getDec(), b2.getCountDownTimer(), b2.getInlineTextButton()), 1, null);
        com.moloco.sdk.internal.ortb.model.n dec = b2.getDec();
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f(iF, function10A, (dec == null || (tVarC = dec.getClose()) == null || (uIntA = tVarC.getDelaySeconds()) == null) ? 0 : uIntA.getData(), a(b2.getClose(), z, (com.moloco.sdk.internal.ortb.model.k) null, 2, (Object) null), b2.getAndroidInline(), b2.getAutoInline());
    }

    public static final Function2<Composer, Integer, Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit>> a(boolean z, F close, com.moloco.sdk.internal.ortb.model.n nVar, com.moloco.sdk.internal.ortb.model.k kVar, com.moloco.sdk.internal.ortb.model.x xVar) {
        Intrinsics.checkNotNullParameter(close, "close");
        if (nVar == null) {
            return a(close, z, kVar);
        }
        return new b(close, xVar, kVar);
    }

    public static final Function2<Composer, Integer, Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit>> a(F f2, boolean z, com.moloco.sdk.internal.ortb.model.k kVar) {
        return new c(z, f2, kVar);
    }

    public static /* synthetic */ Function2 a(F f2, boolean z, com.moloco.sdk.internal.ortb.model.k kVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            kVar = null;
        }
        return a(f2, z, kVar);
    }

    public static final Alignment a(com.moloco.sdk.internal.ortb.model.w horizontalAlignment, H verticalAlignment) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        H h2 = H.b;
        if (verticalAlignment == h2 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.b || horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.e)) {
            return Alignment.INSTANCE.getTopStart();
        }
        if (verticalAlignment == h2 && horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.c) {
            return Alignment.INSTANCE.getTopCenter();
        }
        if (verticalAlignment == h2 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.d || horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.f)) {
            return Alignment.INSTANCE.getTopEnd();
        }
        H h3 = H.c;
        if (verticalAlignment == h3 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.b || horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.e)) {
            return Alignment.INSTANCE.getCenterStart();
        }
        if (verticalAlignment == h3 && horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.c) {
            return Alignment.INSTANCE.getCenter();
        }
        if (verticalAlignment == h3 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.d || horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.f)) {
            return Alignment.INSTANCE.getCenterEnd();
        }
        H h4 = H.d;
        return (verticalAlignment == h4 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.b || horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.e)) ? Alignment.INSTANCE.getBottomStart() : (verticalAlignment == h4 && horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.c) ? Alignment.INSTANCE.getBottomCenter() : (verticalAlignment == h4 && (horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.d || horizontalAlignment == com.moloco.sdk.internal.ortb.model.w.f)) ? Alignment.INSTANCE.getBottomEnd() : Alignment.INSTANCE.getTopStart();
    }

    public static final View a(int i2, Integer num, com.moloco.sdk.internal.ortb.model.C c2, G g2, boolean z, boolean z2, final int i3, final int i4, final Integer num2, final Integer num3, final Integer num4, final Integer num5, final Integer num6, final Integer num7, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i adViewModel) {
        int dimensionPixelSize;
        Function3 function3;
        Function2 function2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adViewModel, "adViewModel");
        float f2 = context.getResources().getDisplayMetrics().density;
        final int i5 = (int) (i2 * f2);
        if (num != null) {
            dimensionPixelSize = (int) (num.intValue() * f2);
        } else {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.moloco_banner_mute_button_size);
        }
        final int i6 = dimensionPixelSize;
        Function3 function32 = new Function3() { // from class: com.moloco.sdk.internal.d$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C5101d.a(i3, i6, i4, i5, num2, (Context) obj, (Flow) obj2, (Flow) obj3);
            }
        };
        if (c2 != null) {
            function3 = new Function3() { // from class: com.moloco.sdk.internal.d$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C5101d.a(num3, num4, num5, (Context) obj, (Flow) obj2, (Flow) obj3);
                }
            };
        } else {
            function3 = j.f8659a;
        }
        if (g2 != null) {
            function2 = new Function2() { // from class: com.moloco.sdk.internal.d$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5101d.a(num6, num7, (Context) obj, (Flow) obj2);
                }
            };
        } else {
            function2 = k.f8660a;
        }
        return (View) com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.a((Lifecycle) null, ViewCompat.MEASURED_STATE_MASK, function32, function3, (Function3) null, function2, z ? null : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x.a((String) null, (String) null, (Integer) null, (Integer) null, 15, (Object) null), p.a(z2), (Q) null, !z, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r) null, (Function0) null, 3345, (Object) null).invoke(context, adViewModel);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n a(int i2, int i3, int i4, int i5, Integer num, Context ctx, Flow isPlayerPlaying, Flow muteFlow) {
        int color;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(isPlayerPlaying, "isPlayerPlaying");
        Intrinsics.checkNotNullParameter(muteFlow, "muteFlow");
        int i6 = R.drawable.moloco_volume_off;
        int i7 = R.drawable.moloco_volume_on;
        int iRoundToInt = MathKt.roundToInt(i3 * 0.6f);
        if (num != null) {
            color = num.intValue();
        } else {
            color = ContextCompat.getColor(ctx, R.color.moloco_button_background);
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n(ctx, isPlayerPlaying, muteFlow, i2, i6, i7, i3, iRoundToInt, i4, i5, color);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.w a(Integer num, Integer num2, Integer num3, Context ctx, Flow isP, Flow prog) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(isP, "isP");
        Intrinsics.checkNotNullParameter(prog, "prog");
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Intrinsics.checkNotNull(num2);
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.w(ctx, isP, prog, iIntValue, num2.intValue(), (int) ((num3 != null ? num3.intValue() : 0) * ctx.getResources().getDisplayMetrics().density));
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k a(Integer num, Integer num2, Context ctx, Flow flow) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNull(num);
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k(ctx, flow, num.intValue(), (int) ((num2 != null ? num2.intValue() : 0) * ctx.getResources().getDisplayMetrics().density));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final com.moloco.sdk.internal.ortb.model.B b() {
        long j2 = c;
        int iM15126constructorimpl = UInt.m15126constructorimpl(30);
        com.moloco.sdk.internal.ortb.model.w wVar = com.moloco.sdk.internal.ortb.model.w.d;
        H h2 = H.b;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Color color = null;
        F f2 = new F(5, 10, iM15126constructorimpl, wVar, h2, j2, color, 64, defaultConstructorMarker);
        com.moloco.sdk.internal.ortb.model.C c2 = new com.moloco.sdk.internal.ortb.model.C(0, com.moloco.sdk.internal.ortb.model.w.c, H.d, j2, null);
        Object[] objArr = 0 == true ? 1 : 0;
        return new com.moloco.sdk.internal.ortb.model.B(f2, f2, c2, new com.moloco.sdk.internal.ortb.model.A((boolean) objArr, 10, com.moloco.sdk.internal.ortb.model.w.b, h2, j2, (UInt) null, color, 96, defaultConstructorMarker), (com.moloco.sdk.internal.ortb.model.i) null, true, new C5105c(false, false, (String) null, 6, (DefaultConstructorMarker) null), (G) null, (com.moloco.sdk.internal.ortb.model.n) null, (com.moloco.sdk.internal.ortb.model.k) null, (C5103a) null, (C5104b) null, (com.moloco.sdk.internal.ortb.model.x) null, 7552, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i b(com.moloco.sdk.internal.ortb.model.B b2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g(false, 0.0f, 0, 0, 15, null);
        }
        return b(b2, gVar);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i b(com.moloco.sdk.internal.ortb.model.B b2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g adaptiveBlurConfig) {
        Intrinsics.checkNotNullParameter(b2, "<this>");
        Intrinsics.checkNotNullParameter(adaptiveBlurConfig, "adaptiveBlurConfig");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f fVarA = a(b2, true);
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i(b(b2, true, adaptiveBlurConfig), fVarA, fVarA);
    }

    public static /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g(false, 0.0f, 0, 0, 15, null);
        }
        return b(gVar);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g adaptiveBlurConfig) {
        Intrinsics.checkNotNullParameter(adaptiveBlurConfig, "adaptiveBlurConfig");
        return b(e(), adaptiveBlurConfig);
    }

    public static /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y b(com.moloco.sdk.internal.ortb.model.B b2, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g(false, 0.0f, 0, 0, 15, null);
        }
        return b(b2, z, gVar);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y b(com.moloco.sdk.internal.ortb.model.B b2, final boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar) {
        com.moloco.sdk.internal.ortb.model.t tVarC;
        UInt uIntA;
        com.moloco.sdk.internal.ortb.model.A mute = b2.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String();
        final com.moloco.sdk.internal.ortb.model.C progressBar = b2.getProgressBar();
        final G vastPrivacyIcon = b2.getVastPrivacyIcon();
        final boolean isAllAreaClickable = b2.getIsAllAreaClickable();
        final int iM5230toArgb8_81llA = ColorKt.m5230toArgb8_81llA(mute.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String());
        Color colorB = mute.getBackgroundColor();
        final Integer numValueOf = colorB != null ? Integer.valueOf(ColorKt.m5230toArgb8_81llA(colorB.m5186unboximpl())) : null;
        final int iB = b(mute.getHorizontalAlignment(), mute.getVerticalAlignment());
        final int iL = mute.getPadding();
        UInt uIntD = mute.getControlSize();
        final Integer numValueOf2 = uIntD != null ? Integer.valueOf(uIntD.getData()) : null;
        final Integer numValueOf3 = progressBar != null ? Integer.valueOf(ColorKt.m5230toArgb8_81llA(progressBar.getCom.facebook.react.uimanager.ViewProps.FOREGROUND_COLOR java.lang.String())) : null;
        final Integer numValueOf4 = progressBar != null ? Integer.valueOf(b(progressBar.getHorizontalAlignment(), progressBar.getVerticalAlignment())) : null;
        final Integer numValueOf5 = progressBar != null ? Integer.valueOf(progressBar.getPadding()) : null;
        final Integer numValueOf6 = vastPrivacyIcon != null ? Integer.valueOf(b(vastPrivacyIcon.getHorizontalAlignment(), vastPrivacyIcon.getVerticalAlignment())) : null;
        final Integer numValueOf7 = vastPrivacyIcon != null ? Integer.valueOf(vastPrivacyIcon.getPadding()) : null;
        boolean zJ = mute.getCom.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_MUTE java.lang.String();
        Boolean bool = b2.getSkip() == null ? null : Boolean.TRUE;
        F skip = b2.getSkip();
        int data = 0;
        int iF = skip != null ? skip.getDelaySeconds() : 0;
        C5105c autoStore = b2.getAutoStore();
        boolean z2 = autoStore != null && autoStore.getEnabled() && b2.getAutoStore().getOnSkip();
        C5105c autoStore2 = b2.getAutoStore();
        boolean z3 = autoStore2 != null && autoStore2.getEnabled();
        int iF2 = b2.getClose().getDelaySeconds();
        com.moloco.sdk.internal.ortb.model.n dec = b2.getDec();
        if (dec != null && (tVarC = dec.getClose()) != null && (uIntA = tVarC.getDelaySeconds()) != null) {
            data = uIntA.getData();
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y(zJ, bool, iF, iF2, data, z2, z3, new Function2() { // from class: com.moloco.sdk.internal.d$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C5101d.a(iL, numValueOf2, progressBar, vastPrivacyIcon, z, isAllAreaClickable, iM5230toArgb8_81llA, iB, numValueOf, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, (Context) obj, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i) obj2);
            }
        }, b2.getAndroidInline(), b2.getAutoInline(), gVar);
    }

    public static final int b(com.moloco.sdk.internal.ortb.model.w horizontalAlignment, H verticalAlignment) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        int i4 = a.f8650a[horizontalAlignment.ordinal()];
        if (i4 == 1 || i4 == 2) {
            i2 = GravityCompat.START;
        } else if (i4 == 3) {
            i2 = 1;
        } else {
            if (i4 != 4 && i4 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = GravityCompat.END;
        }
        int i5 = a.b[verticalAlignment.ordinal()];
        if (i5 == 1) {
            i3 = 48;
        } else if (i5 == 2) {
            i3 = 16;
        } else {
            if (i5 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = 80;
        }
        return i2 | i3;
    }
}
