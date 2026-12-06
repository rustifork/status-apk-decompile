package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.view.ViewCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import com.moloco.sdk.R;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.Q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.C5167a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.C5168b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.z;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes14.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f9805a = "AdWebViewRenderer";
    public static final float b = Dp.m7925constructorimpl(12);

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$b, reason: collision with other inner class name */
    public static final class C1644b implements Function2<Composer, Integer, Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<? extends Unit>, ? super Function1<? super a.AbstractC1650a.c, ? extends Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<? extends Unit>, ? super Composer, ? super Integer, ? extends Unit>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1644b f9807a = new C1644b();

        public final Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> a(Composer composer, int i) {
            composer.startReplaceableGroup(-349315014);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-349315014, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.defaultAdWebViewRenderer.<anonymous> (AdWebViewRenderer.kt:158)");
            }
            Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> function11A = s.a(null, null, 0L, 0L, 0L, null, null, null, composer, 0, 255);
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

    public static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WebView f9808a;
        public final /* synthetic */ MutableStateFlow<Boolean> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ Function1<a.AbstractC1650a.c, Unit> d;
        public final /* synthetic */ Function0<Unit> e;
        public final /* synthetic */ Function0<Unit> f;
        public final /* synthetic */ long g;
        public final /* synthetic */ Function2<Composer, Integer, Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit>> h;
        public final /* synthetic */ z i;
        public final /* synthetic */ Dp j;
        public final /* synthetic */ boolean k;

        public static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ WebView f9809a;
            public final /* synthetic */ MutableStateFlow<Boolean> b;
            public final /* synthetic */ int c;
            public final /* synthetic */ Function1<a.AbstractC1650a.c, Unit> d;
            public final /* synthetic */ Function0<Unit> e;
            public final /* synthetic */ Function0<Unit> f;
            public final /* synthetic */ long g;
            public final /* synthetic */ Function2<Composer, Integer, Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit>> h;
            public final /* synthetic */ z i;
            public final /* synthetic */ Dp j;
            public final /* synthetic */ boolean k;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$c$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.AdWebViewRendererKt$defaultAdWebViewRenderer$2$1$1$1$1$1", f = "AdWebViewRenderer.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
            public static final class C1645a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f9810a;
                public final /* synthetic */ MutableState<Boolean> b;
                public final /* synthetic */ MutableStateFlow<Boolean> c;

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$c$a$a$a, reason: collision with other inner class name */
                public static final class C1646a<T> implements FlowCollector {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ MutableStateFlow<Boolean> f9811a;

                    public C1646a(MutableStateFlow<Boolean> mutableStateFlow) {
                        this.f9811a = mutableStateFlow;
                    }

                    public final Object a(boolean z, Continuation<? super Unit> continuation) {
                        this.f9811a.setValue(Boxing.boxBoolean(z));
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return a(((Boolean) obj).booleanValue(), continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1645a(MutableState<Boolean> mutableState, MutableStateFlow<Boolean> mutableStateFlow, Continuation<? super C1645a> continuation) {
                    super(2, continuation);
                    this.b = mutableState;
                    this.c = mutableStateFlow;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C1645a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1645a(this.b, this.c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.f9810a;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        final MutableState<Boolean> mutableState = this.b;
                        Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$c$a$a$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(b.c.a.C1645a.a(mutableState));
                            }
                        });
                        C1646a c1646a = new C1646a(this.c);
                        this.f9810a = 1;
                        if (flowSnapshotFlow.collect(c1646a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                public static final boolean a(MutableState mutableState) {
                    return ((Boolean) mutableState.getValue()).booleanValue();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(WebView webView, MutableStateFlow<Boolean> mutableStateFlow, int i, Function1<? super a.AbstractC1650a.c, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, long j, Function2<? super Composer, ? super Integer, ? extends Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit>> function2, z zVar, Dp dp, boolean z) {
                this.f9809a = webView;
                this.b = mutableStateFlow;
                this.c = i;
                this.d = function1;
                this.e = function0;
                this.f = function02;
                this.g = j;
                this.h = function2;
                this.i = zVar;
                this.j = dp;
                this.k = z;
            }

            public final void a(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-101529568, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.defaultAdWebViewRenderer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdWebViewRenderer.kt:165)");
                }
                composer.startReplaceableGroup(1335704684);
                Object objRememberedValue = composer.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = a.h.f9081a.k();
                    composer.updateRememberedValue(objRememberedValue);
                }
                Q q = (Q) objRememberedValue;
                composer.endReplaceableGroup();
                composer.startReplaceableGroup(1335709510);
                boolean zChanged = composer.changed(this.f9809a);
                WebView webView = this.f9809a;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = q.a(webView);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Flow flow = (Flow) objRememberedValue2;
                composer.endReplaceableGroup();
                composer.startReplaceableGroup(1335714159);
                MutableStateFlow<Boolean> mutableStateFlow = this.b;
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(mutableStateFlow.getValue(), null, 2, null);
                    composer.updateRememberedValue(objRememberedValue3);
                }
                MutableState mutableState = (MutableState) objRememberedValue3;
                composer.endReplaceableGroup();
                Unit unit = Unit.INSTANCE;
                composer.startReplaceableGroup(1335717996);
                boolean zChanged2 = composer.changed(mutableState) | composer.changed(this.b);
                MutableStateFlow<Boolean> mutableStateFlow2 = this.b;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new C1645a(mutableState, mutableStateFlow2, null);
                    composer.updateRememberedValue(objRememberedValue4);
                }
                composer.endReplaceableGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composer, 6);
                b.a(this.f9809a, this.c, mutableState, this.d, this.e, this.f, null, this.g, this.h.invoke(composer, 0), this.i, this.j.m7939unboximpl(), this.k, flow, composer, 384, 0, 64);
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

        /* JADX WARN: Multi-variable type inference failed */
        public c(WebView webView, MutableStateFlow<Boolean> mutableStateFlow, int i, Function1<? super a.AbstractC1650a.c, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, long j, Function2<? super Composer, ? super Integer, ? extends Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit>> function2, z zVar, Dp dp, boolean z) {
            this.f9808a = webView;
            this.b = mutableStateFlow;
            this.c = i;
            this.d = function1;
            this.e = function0;
            this.f = function02;
            this.g = j;
            this.h = function2;
            this.i = zVar;
            this.j = dp;
            this.k = z;
        }

        public final void a(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(553564605, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.defaultAdWebViewRenderer.<anonymous>.<anonymous>.<anonymous> (AdWebViewRenderer.kt:164)");
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.d.a(false, ComposableLambdaKt.composableLambda(composer, -101529568, true, new a(this.f9808a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k)), composer, 48, 1);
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

    public static final Unit a(WebView webView, int i, MutableState mutableState, Function1 function1, Function0 function0, Function0 function02, Modifier modifier, long j, Function11 function11, z zVar, float f, boolean z, Flow flow, int i2, int i3, int i4, Composer composer, int i5) {
        a(webView, i, mutableState, function1, function0, function02, modifier, j, function11, zVar, f, z, flow, composer, i2 | 1, i3, i4);
        return Unit.INSTANCE;
    }

    public static final void c(MutableStateFlow<Boolean> mutableStateFlow, Function0<Unit> function0) {
        if (mutableStateFlow.getValue().booleanValue()) {
            function0.invoke();
        }
    }

    public static final Unit d(MutableStateFlow mutableStateFlow, Function0 function0) {
        c(mutableStateFlow, function0);
        return Unit.INSTANCE;
    }

    public static final Unit e(MutableStateFlow mutableStateFlow, Function0 function0) {
        c(mutableStateFlow, function0);
        return Unit.INSTANCE;
    }

    public static final Unit a(Activity activity, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i iVar, WebView webView, int i, Function1 function1, Function0 function0, Function10 function10, z zVar, Function11 function11, Function11 function112, Function0 function02, int i2, int i3, Composer composer, int i4) {
        a(activity, iVar, webView, i, function1, function0, function10, zVar, function11, function112, function02, composer, i2 | 1, i3);
        return Unit.INSTANCE;
    }

    public static final Unit b(MutableStateFlow mutableStateFlow, Function0 function0) {
        a((MutableStateFlow<Boolean>) mutableStateFlow, (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public static final Unit a(Activity activity, WebView webView, int i, Function1 function1, Function0 function0, Function10 function10, z zVar, Function0 function02, int i2, Composer composer, int i3) {
        a(activity, webView, i, function1, function0, function10, zVar, function02, composer, i2 | 1);
        return Unit.INSTANCE;
    }

    public static final float a() {
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final WebView webView, final int i, final MutableState<Boolean> mutableState, Function1<? super a.AbstractC1650a.c, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function02, Modifier modifier, long j, Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function11, final z zVar, final float f, final boolean z, Flow<Boolean> flow, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function112;
        int i8;
        int i9;
        int i10;
        Flow<Boolean> flow2;
        Modifier modifier3;
        int i11;
        int i12;
        Flow<Boolean> flow3;
        int i13;
        long j2;
        Modifier.Companion companion;
        BoxScopeInstance boxScopeInstance;
        final Function1<? super a.AbstractC1650a.c, Unit> function12;
        Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function113;
        Flow<Boolean> flow4;
        final Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function114;
        Composer composer2;
        final Modifier modifier4;
        final Flow<Boolean> flow5;
        final long j3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1361070397);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(webView) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i2 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(mutableState) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changed(function1) ? 2048 : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else {
            if ((i2 & 24576) == 0) {
                i5 |= composerStartRestartGroup.changed(function0) ? 16384 : 8192;
            }
            if ((i4 & 32) == 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i5 |= composerStartRestartGroup.changed(function02) ? 131072 : 65536;
            }
            i6 = i4 & 64;
            if (i6 == 0) {
                i5 |= 1572864;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i2 & 1572864) == 0) {
                    i5 |= composerStartRestartGroup.changed(modifier2) ? 1048576 : 524288;
                }
            }
            i7 = i4 & 128;
            if (i7 == 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                i5 |= composerStartRestartGroup.changed(j) ? 8388608 : 4194304;
            }
            if ((i2 & 100663296) != 0) {
                if ((i4 & 256) == 0) {
                    function112 = function11;
                    int i14 = composerStartRestartGroup.changed(function112) ? 67108864 : 33554432;
                    i5 |= i14;
                } else {
                    function112 = function11;
                }
                i5 |= i14;
            } else {
                function112 = function11;
            }
            if ((i4 & 512) == 0) {
                i5 |= C.ENCODING_PCM_32BIT;
            } else {
                if ((i2 & C.ENCODING_PCM_32BIT) == 0) {
                    i5 |= composerStartRestartGroup.changed(zVar) ? 536870912 : 268435456;
                }
                i8 = i5;
                if ((i4 & 1024) != 0) {
                    i9 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    i9 = i3 | (composerStartRestartGroup.changed(f) ? 4 : 2);
                } else {
                    i9 = i3;
                }
                if ((i4 & 2048) != 0) {
                    i9 |= 48;
                } else {
                    if ((i3 & 48) == 0) {
                        i9 |= composerStartRestartGroup.changed(z) ? 32 : 16;
                    }
                    i10 = i4 & 4096;
                    if (i10 != 0) {
                        if ((i3 & 384) == 0) {
                            flow2 = flow;
                            i9 |= composerStartRestartGroup.changed(flow2) ? 256 : 128;
                        }
                        if ((i8 & 306783379) == 306783378 && (i9 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            function12 = function1;
                            modifier4 = modifier2;
                            composer2 = composerStartRestartGroup;
                            function114 = function112;
                            flow5 = flow2;
                            j3 = j;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i4 & 256) != 0) {
                                    i8 &= -234881025;
                                }
                                flow3 = flow2;
                                modifier3 = modifier2;
                                i12 = i9;
                                i13 = i8;
                                j2 = j;
                            } else {
                                modifier3 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                                long jM5202getBlack0d7_KjU = i7 == 0 ? Color.INSTANCE.m5202getBlack0d7_KjU() : j;
                                if ((i4 & 256) == 0) {
                                    i11 = i10;
                                    i12 = i9;
                                    Function11<BoxScope, Boolean, Boolean, Function0<Unit>, Function1<? super a.AbstractC1650a.c, Unit>, Boolean, UInt, UInt, Function0<Unit>, Composer, Integer, Unit> function11A = s.a(null, null, 0L, 0L, 0L, null, null, null, composerStartRestartGroup, 0, 255);
                                    composerStartRestartGroup = composerStartRestartGroup;
                                    i8 &= -234881025;
                                    function112 = function11A;
                                } else {
                                    i11 = i10;
                                    i12 = i9;
                                }
                                if (i11 == 0) {
                                    i13 = i8;
                                    j2 = jM5202getBlack0d7_KjU;
                                    flow3 = null;
                                } else {
                                    flow3 = flow2;
                                    i13 = i8;
                                    j2 = jM5202getBlack0d7_KjU;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1361070397, i13, i12, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.AdWebViewRenderDisplay (AdWebViewRenderer.kt:84)");
                            }
                            int i15 = i13;
                            Modifier modifier5 = modifier3;
                            Modifier modifierM593backgroundbw27NRU$default = BackgroundKt.m593backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j2, null, 2, null);
                            long j4 = j2;
                            composerStartRestartGroup.startReplaceableGroup(733328855);
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion3.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifierM593backgroundbw27NRU$default);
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
                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m4502setimpl(composerM4495constructorimpl, density, companion3.getSetDensity());
                            Updater.m4502setimpl(composerM4495constructorimpl, layoutDirection, companion3.getSetLayoutDirection());
                            Updater.m4502setimpl(composerM4495constructorimpl, viewConfiguration, companion3.getSetViewConfiguration());
                            composerStartRestartGroup.enableReusing();
                            function3MaterializerOf.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            composerStartRestartGroup.startReplaceableGroup(-2137368960);
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            Modifier.Companion companion4 = Modifier.INSTANCE;
                            Composer composer3 = composerStartRestartGroup;
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a.a(webView, SizeKt.fillMaxSize$default(companion4, 0.0f, 1, null), zVar, composer3, (i15 & 14) | 48 | ((i15 >> 21) & 896), 0);
                            composer3.startReplaceableGroup(-1422935541);
                            if (function112 != null) {
                                function12 = function1;
                                boxScopeInstance = boxScopeInstance2;
                                companion = companion4;
                                function113 = function112;
                                flow4 = flow3;
                            } else {
                                composer3.startReplaceableGroup(1485624565);
                                boolean zChanged = composer3.changed(i);
                                Object objRememberedValue = composer3.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new m(UInt.m15120boximpl(UInt.m15126constructorimpl(RangesKt.coerceAtLeast(i, 0))));
                                    composer3.updateRememberedValue(objRememberedValue);
                                }
                                m mVar = (m) objRememberedValue;
                                composer3.endReplaceableGroup();
                                boolean zBooleanValue = mutableState.getValue().booleanValue();
                                composer3.startReplaceableGroup(1485637484);
                                boolean zChanged2 = composer3.changed(mutableState) | composer3.changed(function02);
                                Object objRememberedValue2 = composer3.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return b.a(mutableState, function02);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                }
                                composer3.endReplaceableGroup();
                                int i16 = i12 << 21;
                                Flow<Boolean> flow6 = flow3;
                                companion = companion4;
                                Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function115 = function112;
                                w.a(boxScopeInstance2, mVar, true, zBooleanValue, (Function0) objRememberedValue2, function0, function1, function115, z, flow6, composer3, (i16 & 1879048192) | ((i15 << 3) & 458752) | 390 | ((i15 << 9) & 3670016) | (234881024 & i16), 0);
                                boxScopeInstance = boxScopeInstance2;
                                function12 = function1;
                                function113 = function115;
                                flow4 = flow6;
                                Unit unit = Unit.INSTANCE;
                            }
                            composer3.endReplaceableGroup();
                            C5167a.c(PaddingKt.m1168padding3ABfNKs(boxScopeInstance.align(companion, companion2.getBottomStart()), f), null, null, null, composer3, 0, 14).invoke(boxScopeInstance, function12, composer3, Integer.valueOf(((i15 >> 6) & 112) | 6));
                            composer3.endReplaceableGroup();
                            composer3.endReplaceableGroup();
                            composer3.endNode();
                            composer3.endReplaceableGroup();
                            composer3.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function114 = function113;
                            composer2 = composer3;
                            modifier4 = modifier5;
                            flow5 = flow4;
                            j3 = j4;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return b.a(webView, i, mutableState, function12, function0, function02, modifier4, j3, function114, zVar, f, z, flow5, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i9 |= 384;
                    flow2 = flow;
                    if ((i8 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i6 == 0) {
                            }
                            if (i7 == 0) {
                            }
                            if ((i4 & 256) == 0) {
                            }
                            if (i11 == 0) {
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            int i152 = i13;
                            Modifier modifier52 = modifier3;
                            Modifier modifierM593backgroundbw27NRU$default2 = BackgroundKt.m593backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j2, null, 2, null);
                            long j42 = j2;
                            composerStartRestartGroup.startReplaceableGroup(733328855);
                            Alignment.Companion companion22 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion22.getTopStart(), false, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                            LayoutDirection layoutDirection2 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                            ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor2 = companion32.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf2 = LayoutKt.materializerOf(modifierM593backgroundbw27NRU$default2);
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (!composerStartRestartGroup.getInserting()) {
                            }
                            composerStartRestartGroup.disableReusing();
                            Composer composerM4495constructorimpl2 = Updater.m4495constructorimpl(composerStartRestartGroup);
                            Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion32.getSetMeasurePolicy());
                            Updater.m4502setimpl(composerM4495constructorimpl2, density2, companion32.getSetDensity());
                            Updater.m4502setimpl(composerM4495constructorimpl2, layoutDirection2, companion32.getSetLayoutDirection());
                            Updater.m4502setimpl(composerM4495constructorimpl2, viewConfiguration2, companion32.getSetViewConfiguration());
                            composerStartRestartGroup.enableReusing();
                            function3MaterializerOf2.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            composerStartRestartGroup.startReplaceableGroup(-2137368960);
                            BoxScopeInstance boxScopeInstance22 = BoxScopeInstance.INSTANCE;
                            Modifier.Companion companion42 = Modifier.INSTANCE;
                            Composer composer32 = composerStartRestartGroup;
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a.a(webView, SizeKt.fillMaxSize$default(companion42, 0.0f, 1, null), zVar, composer32, (i152 & 14) | 48 | ((i152 >> 21) & 896), 0);
                            composer32.startReplaceableGroup(-1422935541);
                            if (function112 != null) {
                            }
                            composer32.endReplaceableGroup();
                            C5167a.c(PaddingKt.m1168padding3ABfNKs(boxScopeInstance.align(companion, companion22.getBottomStart()), f), null, null, null, composer32, 0, 14).invoke(boxScopeInstance, function12, composer32, Integer.valueOf(((i152 >> 6) & 112) | 6));
                            composer32.endReplaceableGroup();
                            composer32.endReplaceableGroup();
                            composer32.endNode();
                            composer32.endReplaceableGroup();
                            composer32.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            function114 = function113;
                            composer2 = composer32;
                            modifier4 = modifier52;
                            flow5 = flow4;
                            j3 = j42;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i10 = i4 & 4096;
                if (i10 != 0) {
                }
                flow2 = flow;
                if ((i8 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            i8 = i5;
            if ((i4 & 1024) != 0) {
            }
            if ((i4 & 2048) != 0) {
            }
            i10 = i4 & 4096;
            if (i10 != 0) {
            }
            flow2 = flow;
            if ((i8 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        if ((i4 & 32) == 0) {
        }
        i6 = i4 & 64;
        if (i6 == 0) {
        }
        i7 = i4 & 128;
        if (i7 == 0) {
        }
        if ((i2 & 100663296) != 0) {
        }
        if ((i4 & 512) == 0) {
        }
        i8 = i5;
        if ((i4 & 1024) != 0) {
        }
        if ((i4 & 2048) != 0) {
        }
        i10 = i4 & 4096;
        if (i10 != 0) {
        }
        flow2 = flow;
        if ((i8 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final class a implements Function3<i.a, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function10<Context, WebView, Integer, MutableStateFlow<Boolean>, Function1<? super a.AbstractC1650a.c, Unit>, Function0<Unit>, Function0<Unit>, z, Dp, Boolean, View> f9806a;
        public final /* synthetic */ WebView b;
        public final /* synthetic */ int c;
        public final /* synthetic */ MutableStateFlow<Boolean> d;
        public final /* synthetic */ Function1<a.AbstractC1650a.c, Unit> e;
        public final /* synthetic */ Function0<Unit> f;
        public final /* synthetic */ Function0<Unit> g;
        public final /* synthetic */ z h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function10<? super Context, ? super WebView, ? super Integer, ? super MutableStateFlow<Boolean>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Function0<Unit>, ? super Function0<Unit>, ? super z, ? super Dp, ? super Boolean, ? extends View> function10, WebView webView, int i, MutableStateFlow<Boolean> mutableStateFlow, Function1<? super a.AbstractC1650a.c, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, z zVar) {
            this.f9806a = function10;
            this.b = webView;
            this.c = i;
            this.d = mutableStateFlow;
            this.e = function1;
            this.f = function0;
            this.g = function02;
            this.h = zVar;
        }

        public final void a(i.a aVar, Composer composer, int i) {
            int i2;
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(aVar) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-448887432, i2, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.MraidAdContainerScreen.<anonymous>.<anonymous> (AdWebViewRenderer.kt:271)");
            }
            if (aVar instanceof i.a.C1618a) {
                composer.startReplaceableGroup(1828522999);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.c) {
                composer.startReplaceableGroup(1828585495);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.b) {
                composer.startReplaceableGroup(-1880673267);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.a(((i.a.b) aVar).d(), null, null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 3504, 0);
                composer.endReplaceableGroup();
            } else if (aVar instanceof i.a.d) {
                composer.startReplaceableGroup(-1880663763);
                composer.startReplaceableGroup(-1880662328);
                boolean zChanged = composer.changed(this.f9806a) | composer.changed(this.b) | composer.changed(this.c) | composer.changed(this.d) | composer.changed(this.e) | composer.changed(this.f) | composer.changed(this.g) | composer.changed(this.h);
                final Function10<Context, WebView, Integer, MutableStateFlow<Boolean>, Function1<? super a.AbstractC1650a.c, Unit>, Function0<Unit>, Function0<Unit>, z, Dp, Boolean, View> function10 = this.f9806a;
                final WebView webView = this.b;
                final int i3 = this.c;
                final MutableStateFlow<Boolean> mutableStateFlow = this.d;
                final Function1<a.AbstractC1650a.c, Unit> function1 = this.e;
                final z zVar = this.h;
                final Function0<Unit> function0 = this.f;
                final Function0<Unit> function02 = this.g;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function1 function12 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$a$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return b.a.a(function10, webView, i3, mutableStateFlow, function1, zVar, function0, function02, (Context) obj);
                        }
                    };
                    composer.updateRememberedValue(function12);
                    objRememberedValue = function12;
                }
                composer.endReplaceableGroup();
                AndroidView_androidKt.AndroidView((Function1) objRememberedValue, null, null, composer, 0, 6);
                composer.endReplaceableGroup();
            } else {
                if (aVar != null) {
                    composer.startReplaceableGroup(-1880678788);
                    composer.endReplaceableGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceableGroup(1829836035);
                composer.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(i.a aVar, Composer composer, Integer num) {
            a(aVar, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public static final View a(Function10 function10, WebView webView, int i, final MutableStateFlow mutableStateFlow, Function1 function1, z zVar, final Function0 function0, final Function0 function02, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (View) function10.invoke(context, webView, Integer.valueOf(i), mutableStateFlow, function1, new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$a$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return b.a.a(mutableStateFlow, function0);
                }
            }, new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$a$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return b.a.a(function02);
                }
            }, zVar, Dp.m7923boximpl(b.a()), Boolean.TRUE);
        }

        public static final Unit a(MutableStateFlow mutableStateFlow, Function0 function0) {
            b.a((MutableStateFlow<Boolean>) mutableStateFlow, (Function0<Unit>) function0);
            return Unit.INSTANCE;
        }

        public static final Unit a(Function0 function0) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, b.f9805a, "Skip button shown callback triggered in MraidAdContainerScreen", null, false, 12, null);
            function0.invoke();
            return Unit.INSTANCE;
        }
    }

    public static final Unit a(MutableState mutableState, Function0 function0) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, f9805a, "Countdown finished - skip button is now available", null, false, 12, null);
        mutableState.setValue(Boolean.TRUE);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Function10 a(long j, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Color.INSTANCE.m5202getBlack0d7_KjU();
        }
        if ((i & 2) != 0) {
            function2 = C1644b.f9807a;
        }
        return a(j, (Function2<? super Composer, ? super Integer, ? extends Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit>>) function2);
    }

    public static final Function10<Context, WebView, Integer, MutableStateFlow<Boolean>, Function1<? super a.AbstractC1650a.c, Unit>, Function0<Unit>, Function0<Unit>, z, Dp, Boolean, View> a(final long j, final Function2<? super Composer, ? super Integer, ? extends Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit>> adCloseCountdownButton) {
        Intrinsics.checkNotNullParameter(adCloseCountdownButton, "adCloseCountdownButton");
        return new Function10() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function10
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
                return b.a(j, adCloseCountdownButton, (Context) obj, (WebView) obj2, ((Integer) obj3).intValue(), (MutableStateFlow) obj4, (Function1) obj5, (Function0) obj6, (Function0) obj7, (z) obj8, (Dp) obj9, ((Boolean) obj10).booleanValue());
            }
        };
    }

    public static final ComposeView a(long j, Function2 function2, Context context, WebView webView, int i, MutableStateFlow canClose, Function1 onButtonRendered, Function0 onClose, Function0 onCloseOrSkipButtonShown, z zVar, Dp dp, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(canClose, "canClose");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onCloseOrSkipButtonShown, "onCloseOrSkipButtonShown");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setId(R.id.moloco_fullscreen_ad_view_id);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(553564605, true, new c(webView, canClose, i, onButtonRendered, onClose, onCloseOrSkipButtonShown, j, function2, zVar, dp, z)));
        return composeView;
    }

    public static /* synthetic */ Function10 a(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ViewCompat.MEASURED_STATE_MASK;
        }
        return a(i);
    }

    public static final Function10<Context, WebView, Integer, MutableStateFlow<Boolean>, Function1<? super a.AbstractC1650a.c, Unit>, Function0<Unit>, Function0<Unit>, z, Dp, Boolean, View> a(final int i) {
        return new Function10() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function10
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
                return b.a(i, (Context) obj, (WebView) obj2, ((Integer) obj3).intValue(), (MutableStateFlow) obj4, (Function1) obj5, (Function0) obj6, (Function0) obj7, (z) obj8, (Dp) obj9, ((Boolean) obj10).booleanValue());
            }
        };
    }

    public static final FrameLayout a(int i, Context context, WebView webView, int i2, MutableStateFlow canClose, Function1 onButtonRendered, Function0 function0, Function0 function02, z zVar, Dp dp, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(canClose, "canClose");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        Intrinsics.checkNotNullParameter(function0, "<unused var>");
        Intrinsics.checkNotNullParameter(function02, "<unused var>");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.moloco_fullscreen_ad_view_id);
        frameLayout.setBackgroundColor(i);
        frameLayout.addView(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a.a(context, webView, zVar), new FrameLayout.LayoutParams(-1, -1));
        int iM7939unboximpl = (int) (dp.m7939unboximpl() * context.getResources().getDisplayMetrics().density);
        C5168b c5168bA = C5167a.a(context, (String) null, (r) null, onButtonRendered, 6, (Object) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388691);
        layoutParams.setMarginStart(iM7939unboximpl);
        layoutParams.bottomMargin = iM7939unboximpl;
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(c5168bA, layoutParams);
        return frameLayout;
    }

    public static final void a(final Activity activity, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.i adViewModel, final WebView webView, final int i, final Function1<? super a.AbstractC1650a.c, Unit> onButtonRendered, Function0<Unit> onClose, final Function10<? super Context, ? super WebView, ? super Integer, ? super MutableStateFlow<Boolean>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Function0<Unit>, ? super Function0<Unit>, ? super z, ? super Dp, ? super Boolean, ? extends View> adWebViewRenderer, final z zVar, final Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function11, final Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function112, final Function0<Unit> onCloseOrSkipButtonShown, Composer composer, final int i2, final int i3) {
        int i4;
        z zVar2;
        Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function113;
        int i5;
        final Function0<Unit> function0;
        Composer composer2;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(adViewModel, "adViewModel");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(adWebViewRenderer, "adWebViewRenderer");
        Intrinsics.checkNotNullParameter(onCloseOrSkipButtonShown, "onCloseOrSkipButtonShown");
        Composer composerStartRestartGroup = composer.startRestartGroup(772404782);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(activity) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(adViewModel) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(webView) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(onButtonRendered) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerStartRestartGroup.changed(onClose) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerStartRestartGroup.changed(adWebViewRenderer) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            zVar2 = zVar;
            i4 |= composerStartRestartGroup.changed(zVar2) ? 8388608 : 4194304;
        } else {
            zVar2 = zVar;
        }
        if ((100663296 & i2) == 0) {
            function113 = function11;
            i4 |= composerStartRestartGroup.changed(function113) ? 67108864 : 33554432;
        } else {
            function113 = function11;
        }
        if ((i2 & C.ENCODING_PCM_32BIT) == 0) {
            i4 |= composerStartRestartGroup.changed(function112) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (composerStartRestartGroup.changed(onCloseOrSkipButtonShown) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function0 = onClose;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(772404782, i4, i5, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.MraidAdContainerScreen (AdWebViewRenderer.kt:253)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(BackgroundKt.m593backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m5202getBlack0d7_KjU(), null, 2, null), "MraidAdContainerScreen");
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifierTestTag);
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
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, density, companion.getSetDensity());
            Updater.m4502setimpl(composerM4495constructorimpl, layoutDirection, companion.getSetLayoutDirection());
            Updater.m4502setimpl(composerM4495constructorimpl, viewConfiguration, companion.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-2137368960);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(1204620122);
            boolean zChanged = composerStartRestartGroup.changed(i);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = StateFlowKt.MutableStateFlow(Boolean.valueOf(i == 0));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableStateFlow mutableStateFlow = (MutableStateFlow) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState(adViewModel.k(), null, composerStartRestartGroup, 0, 1);
            i.a aVarA = a((State<? extends i.a>) stateCollectAsState);
            z zVar3 = zVar2;
            int i6 = i4;
            a aVar = new a(adWebViewRenderer, webView, i, mutableStateFlow, onButtonRendered, onClose, onCloseOrSkipButtonShown, zVar3);
            function0 = onClose;
            CrossfadeKt.Crossfade(aVarA, null, null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -448887432, true, aVar), composerStartRestartGroup, 3072, 6);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e.a(boxScopeInstance, adViewModel, a((State<? extends i.a>) stateCollectAsState), function112, function113, (Function11<? super BoxScope, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Boolean, ? super UInt, ? super UInt, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit>) null, composerStartRestartGroup, (i6 & 112) | 6 | ((i6 >> 18) & 7168) | ((i6 >> 12) & 57344), 16);
            composer2 = composerStartRestartGroup;
            composer2.startReplaceableGroup(1204685583);
            boolean zChanged2 = composer2.changed(mutableStateFlow) | composer2.changed(function0);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return b.b(mutableStateFlow, function0);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            composer2.endReplaceableGroup();
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composer2, 0, 1);
            v.a(activity, composer2, i6 & 14);
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function02 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b.a(activity, adViewModel, webView, i, onButtonRendered, function02, adWebViewRenderer, zVar, function11, function112, onCloseOrSkipButtonShown, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void a(MutableStateFlow<Boolean> mutableStateFlow, Function0<Unit> function0) {
        if (mutableStateFlow.getValue().booleanValue()) {
            function0.invoke();
        }
    }

    public static final void a(final Activity activity, final WebView webView, final int i, final Function1<? super a.AbstractC1650a.c, Unit> onButtonRendered, final Function0<Unit> onClose, final Function10<? super Context, ? super WebView, ? super Integer, ? super MutableStateFlow<Boolean>, ? super Function1<? super a.AbstractC1650a.c, Unit>, ? super Function0<Unit>, ? super Function0<Unit>, ? super z, ? super Dp, ? super Boolean, ? extends View> adWebViewRenderer, final z zVar, final Function0<Unit> onCloseOrSkipButtonShown, Composer composer, final int i2) {
        int i3;
        final Function0<Unit> function0;
        Composer composer2;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(adWebViewRenderer, "adWebViewRenderer");
        Intrinsics.checkNotNullParameter(onCloseOrSkipButtonShown, "onCloseOrSkipButtonShown");
        Composer composerStartRestartGroup = composer.startRestartGroup(-204806360);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(activity) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(webView) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(onButtonRendered) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(onClose) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(adWebViewRenderer) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(zVar) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(onCloseOrSkipButtonShown) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if ((4793491 & i4) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-204806360, i4, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.StaticAdWebViewScreen (AdWebViewRenderer.kt:328)");
            }
            Modifier modifierM593backgroundbw27NRU$default = BackgroundKt.m593backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m5202getBlack0d7_KjU(), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifierM593backgroundbw27NRU$default);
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
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, density, companion.getSetDensity());
            Updater.m4502setimpl(composerM4495constructorimpl, layoutDirection, companion.getSetLayoutDirection());
            Updater.m4502setimpl(composerM4495constructorimpl, viewConfiguration, companion.getSetViewConfiguration());
            composerStartRestartGroup.enableReusing();
            function3MaterializerOf.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-2137368960);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(1609987203);
            boolean zChanged = composerStartRestartGroup.changed(i);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = StateFlowKt.MutableStateFlow(Boolean.valueOf(i == 0));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableStateFlow mutableStateFlow = (MutableStateFlow) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1609994792);
            boolean zChanged2 = composerStartRestartGroup.changed(adWebViewRenderer) | composerStartRestartGroup.changed(webView) | composerStartRestartGroup.changed(i) | composerStartRestartGroup.changed(mutableStateFlow) | composerStartRestartGroup.changed(onButtonRendered) | composerStartRestartGroup.changed(onClose) | composerStartRestartGroup.changed(onCloseOrSkipButtonShown) | composerStartRestartGroup.changed(zVar);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return b.a(adWebViewRenderer, webView, i, mutableStateFlow, onButtonRendered, onCloseOrSkipButtonShown, zVar, onClose, (Context) obj);
                    }
                };
                mutableStateFlow = mutableStateFlow;
                function0 = onClose;
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue2 = function1;
            } else {
                function0 = onClose;
            }
            composerStartRestartGroup.endReplaceableGroup();
            composer2 = composerStartRestartGroup;
            AndroidView_androidKt.AndroidView((Function1) objRememberedValue2, null, null, composer2, 0, 6);
            composer2.startReplaceableGroup(1610008760);
            boolean zChanged3 = composer2.changed(mutableStateFlow) | composer2.changed(function0);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return b.e(mutableStateFlow, function0);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            composer2.endReplaceableGroup();
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue3, composer2, 0, 1);
            v.a(activity, composer2, i4 & 14);
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b.a(activity, webView, i, onButtonRendered, onClose, adWebViewRenderer, zVar, onCloseOrSkipButtonShown, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final View a(Function10 function10, WebView webView, int i, final MutableStateFlow mutableStateFlow, Function1 function1, Function0 function0, z zVar, final Function0 function02, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (View) function10.invoke(it, webView, Integer.valueOf(i), mutableStateFlow, function1, new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.d(mutableStateFlow, function02);
            }
        }, function0, zVar, Dp.m7923boximpl(b), Boolean.FALSE);
    }

    public static final i.a a(State<? extends i.a> state) {
        return state.getValue();
    }
}
