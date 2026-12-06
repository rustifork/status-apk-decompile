package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
public final class c {

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$RewardedCountDownTimer$1$1", f = "RewardedCountDownTimer.kt", i = {0, 1}, l = {90, 98}, m = "invokeSuspend", n = {"currentSeconds", "currentSeconds"}, s = {"I$0", "I$0"})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9415a;
        public int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ Animatable<Float, AnimationVector1D> e;
        public final /* synthetic */ Function0<Unit> f;
        public final /* synthetic */ MutableState<Integer> g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, Animatable<Float, AnimationVector1D> animatable, Function0<Unit> function0, MutableState<Integer> mutableState, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = i;
            this.d = i2;
            this.e = animatable;
            this.f = function0;
            this.g = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.c, this.d, this.e, this.f, this.g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
        
            if (r15.snapTo(r2, r14) == r0) goto L29;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00a6 A[PHI: r11
          0x00a6: PHI (r11v4 com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$a) = 
          (r11v1 com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$a)
          (r11v9 com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$a)
         binds: [B:41:0x00a4, B:32:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            a aVar;
            Throwable th;
            a aVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            try {
                try {
                } catch (CancellationException unused) {
                    aVar = this;
                    c.a(aVar.g, i);
                    if (aVar.c == 0) {
                    }
                    return Unit.INSTANCE;
                }
            } catch (CancellationException unused2) {
                c.a(aVar.g, i);
                if (aVar.c == 0) {
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iB = c.b(this.g);
                i = this.c;
                float fA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.a.a(i, this.d);
                if (i < iB) {
                    try {
                        int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(iB - i, 0) * 1000, 0);
                        Animatable<Float, AnimationVector1D> animatable = this.e;
                        Float fBoxFloat = Boxing.boxFloat(fA);
                        TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(iCoerceAtLeast, 0, EasingKt.getLinearEasing(), 2, null);
                        this.f9415a = i;
                        this.b = 1;
                        aVar = this;
                        if (Animatable.animateTo$default(animatable, fBoxFloat, tweenSpecTween$default, null, null, aVar, 12, null) == coroutine_suspended) {
                        }
                        c.a(aVar.g, i);
                        if (aVar.c == 0) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = this;
                        th = th;
                        c.a(aVar2.g, i);
                        if (aVar2.c == 0) {
                        }
                    }
                } else {
                    aVar = this;
                    Animatable<Float, AnimationVector1D> animatable2 = aVar.e;
                    Float fBoxFloat2 = Boxing.boxFloat(fA);
                    aVar.f9415a = i;
                    aVar.b = 2;
                }
                return coroutine_suspended;
            }
            try {
                if (i == 1) {
                    i = this.f9415a;
                    ResultKt.throwOnFailure(obj);
                    aVar = this;
                    c.a(aVar.g, i);
                    if (aVar.c == 0) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.f9415a;
                    ResultKt.throwOnFailure(obj);
                    aVar = this;
                    Unit unit = Unit.INSTANCE;
                    c.a(aVar.g, i);
                    if (aVar.c == 0) {
                        aVar.f.invoke();
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                aVar2 = this;
                c.a(aVar2.g, i);
                if (aVar2.c == 0) {
                    throw th;
                }
                aVar2.f.invoke();
                throw th;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$RewardedCountDownTimer$2$1", f = "RewardedCountDownTimer.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9416a;
        public final /* synthetic */ Animatable<Float, AnimationVector1D> b;
        public final /* synthetic */ MutableState<Boolean> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Animatable<Float, AnimationVector1D> animatable, MutableState<Boolean> mutableState, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = animatable;
            this.c = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9416a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!c.a(this.c)) {
                    Animatable<Float, AnimationVector1D> animatable = this.b;
                    this.f9416a = 1;
                    if (animatable.stop(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$c, reason: collision with other inner class name */
    public static final class C1597c implements DisposableEffectResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LifecycleOwner f9417a;
        public final /* synthetic */ LifecycleEventObserver b;

        public C1597c(LifecycleOwner lifecycleOwner, LifecycleEventObserver lifecycleEventObserver) {
            this.f9417a = lifecycleOwner;
            this.b = lifecycleEventObserver;
        }

        @Override // androidx.compose.runtime.DisposableEffectResult
        public void dispose() {
            this.f9417a.getLifecycle().removeObserver(this.b);
        }
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9418a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9418a = iArr;
        }
    }

    public static final Unit a(long j, long j2, Modifier modifier, float f, float f2, Function0 function0, LifecycleOwner lifecycleOwner, int i, int i2, int i3, int i4, Composer composer, int i5) {
        a(j, j2, modifier, f, f2, function0, lifecycleOwner, i, i2, composer, i3 | 1, i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final long j, final long j2, Modifier modifier, float f, float f2, final Function0<Unit> onTimerFinish, LifecycleOwner lifecycleOwner, final int i, final int i2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        float fM7925constructorimpl;
        int i7;
        LifecycleOwner lifecycleOwner2;
        float f3;
        Modifier modifier3;
        int i8;
        float f4;
        float f5;
        boolean zChanged;
        Object objRememberedValue;
        boolean zChanged2;
        Object objRememberedValue2;
        MutableState mutableState;
        Object objRememberedValue3;
        Composer.Companion companion;
        LifecycleOwner lifecycleOwner3;
        MutableState mutableState2;
        Animatable animatable;
        UInt uIntM15120boximpl;
        boolean zChanged3;
        Object objRememberedValue4;
        float f6;
        final float f7;
        UInt uInt;
        Continuation continuation;
        final Animatable animatable2;
        final LifecycleOwner lifecycleOwner4;
        final MutableState mutableState3;
        boolean zChanged4;
        Object objRememberedValue5;
        boolean zChanged5;
        Object objRememberedValue6;
        final String str;
        boolean zChanged6;
        Object objRememberedValue7;
        boolean zChanged7;
        Object objRememberedValue8;
        Modifier modifier4;
        Object obj;
        float f8;
        final String str2;
        boolean zChanged8;
        Object objRememberedValue9;
        Composer composer2;
        final Modifier modifier5;
        final float f9;
        final LifecycleOwner lifecycleOwner5;
        final float f10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onTimerFinish, "onTimerFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(-562864551);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(j2) ? 32 : 16;
        }
        int i9 = i4 & 4;
        if (i9 != 0) {
            i5 |= 384;
        } else {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 == 0) {
                i5 |= 3072;
            } else {
                if ((i3 & 3072) == 0) {
                    fM7925constructorimpl = f;
                    i5 |= composerStartRestartGroup.changed(fM7925constructorimpl) ? 2048 : 1024;
                }
                i7 = i4 & 16;
                if (i7 == 0) {
                    if ((i3 & 24576) == 0) {
                        i5 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
                    }
                    if ((i4 & 32) == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i5 |= composerStartRestartGroup.changed(onTimerFinish) ? 131072 : 65536;
                    }
                    if ((i3 & 1572864) == 0) {
                        i5 |= ((i4 & 64) == 0 && composerStartRestartGroup.changed(lifecycleOwner)) ? 1048576 : 524288;
                    }
                    if ((i4 & 128) == 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        i5 |= composerStartRestartGroup.changed(i) ? 8388608 : 4194304;
                    }
                    if ((i4 & 256) == 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        i5 |= composerStartRestartGroup.changed(i2) ? 67108864 : 33554432;
                    }
                    int i10 = i5;
                    if ((38347923 & i5) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                fM7925constructorimpl = Dp.m7925constructorimpl(7);
                            }
                            float fM7925constructorimpl2 = i7 == 0 ? Dp.m7925constructorimpl(30) : f2;
                            if ((i4 & 64) == 0) {
                                lifecycleOwner2 = (LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                                f3 = fM7925constructorimpl2;
                                modifier3 = modifier2;
                                i8 = i10 & (-3670017);
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    f4 = f3;
                                    f5 = fM7925constructorimpl;
                                } else {
                                    f4 = f3;
                                    f5 = fM7925constructorimpl;
                                    ComposerKt.traceEventStart(-562864551, i8, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimer (RewardedCountDownTimer.kt:66)");
                                }
                                composerStartRestartGroup.startReplaceableGroup(1215960328);
                                zChanged = composerStartRestartGroup.changed(lifecycleOwner2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                                    objRememberedValue = mutableStateMutableStateOf$default;
                                }
                                MutableState mutableState4 = (MutableState) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                                int i11 = i8;
                                Object[] objArr = new Object[0];
                                composerStartRestartGroup.startReplaceableGroup(1215963943);
                                zChanged2 = composerStartRestartGroup.changed(i2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return c.a(i2);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                mutableState = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.startReplaceableGroup(1215966697);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                companion = Composer.INSTANCE;
                                lifecycleOwner3 = lifecycleOwner2;
                                if (objRememberedValue3 != companion.getEmpty()) {
                                    mutableState2 = mutableState4;
                                    objRememberedValue3 = AnimatableKt.Animatable$default(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.a.a(i2, i), 0.0f, 2, null);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                } else {
                                    mutableState2 = mutableState4;
                                }
                                animatable = (Animatable) objRememberedValue3;
                                composerStartRestartGroup.endReplaceableGroup();
                                uIntM15120boximpl = UInt.m15120boximpl(i2);
                                composerStartRestartGroup.startReplaceableGroup(1215977122);
                                zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(i2) | composerStartRestartGroup.changed(i) | composerStartRestartGroup.changed(animatable) | composerStartRestartGroup.changed(onTimerFinish);
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3 || objRememberedValue4 == companion.getEmpty()) {
                                    f6 = f4;
                                    f7 = f5;
                                    uInt = uIntM15120boximpl;
                                    continuation = null;
                                    animatable2 = animatable;
                                    lifecycleOwner4 = lifecycleOwner3;
                                    a aVar = new a(i2, i, animatable2, onTimerFinish, mutableState, null);
                                    composerStartRestartGroup.updateRememberedValue(aVar);
                                    objRememberedValue4 = aVar;
                                } else {
                                    f6 = f4;
                                    f7 = f5;
                                    uInt = uIntM15120boximpl;
                                    animatable2 = animatable;
                                    lifecycleOwner4 = lifecycleOwner3;
                                    continuation = null;
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                EffectsKt.LaunchedEffect(uInt, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, (i11 >> 24) & 14);
                                Boolean boolValueOf = Boolean.valueOf(a((MutableState<Boolean>) mutableState2));
                                composerStartRestartGroup.startReplaceableGroup(1216010844);
                                mutableState3 = mutableState2;
                                zChanged4 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(animatable2);
                                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged4 || objRememberedValue5 == companion.getEmpty()) {
                                    objRememberedValue5 = new b(animatable2, mutableState3, continuation);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(1216015257);
                                zChanged5 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(animatable2) | composerStartRestartGroup.changed(lifecycleOwner4);
                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged5 || objRememberedValue6 == companion.getEmpty()) {
                                    objRememberedValue6 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return c.a(lifecycleOwner4, animatable2, mutableState3, (DisposableEffectScope) obj2);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                EffectsKt.DisposableEffect(lifecycleOwner4, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue6, composerStartRestartGroup, (i11 >> 18) & 14);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                Modifier modifierM592backgroundbw27NRU = BackgroundKt.m592backgroundbw27NRU(ClipKt.clip(SizeKt.m1220size3ABfNKs(modifier3, f6), RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(Dp.m7925constructorimpl(20))), Color.m5175copywmQWz5c$default(Color.INSTANCE.m5213getWhite0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
                                composerStartRestartGroup.startReplaceableGroup(1216045352);
                                str = "timer_container";
                                zChanged6 = composerStartRestartGroup.changed("timer_container");
                                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged6 || objRememberedValue7 == companion.getEmpty()) {
                                    objRememberedValue7 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return c.a(str, (SemanticsPropertyReceiver) obj2);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM592backgroundbw27NRU, false, (Function1) objRememberedValue7, 1, continuation);
                                composerStartRestartGroup.startReplaceableGroup(733328855);
                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                                ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifierSemantics$default);
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.useNode();
                                } else {
                                    composerStartRestartGroup.createNode(constructor);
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
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null);
                                composerStartRestartGroup.startReplaceableGroup(1205651458);
                                zChanged7 = composerStartRestartGroup.changed(j) | composerStartRestartGroup.changed(f7) | composerStartRestartGroup.changed(animatable2) | composerStartRestartGroup.changed(j2);
                                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged7 || objRememberedValue8 == companion.getEmpty()) {
                                    modifier4 = modifier3;
                                    final Animatable animatable3 = animatable2;
                                    obj = null;
                                    Function1 function1 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return c.a(j, f7, animatable3, j2, (DrawScope) obj2);
                                        }
                                    };
                                    f8 = f7;
                                    composerStartRestartGroup.updateRememberedValue(function1);
                                    objRememberedValue8 = function1;
                                } else {
                                    modifier4 = modifier3;
                                    f8 = f7;
                                    obj = null;
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) objRememberedValue8, composerStartRestartGroup, 6);
                                String strM15094m = UByte$$ExternalSyntheticBackport0.m15094m(i2, 10);
                                TextStyle button = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getButton();
                                long jD = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d();
                                int iM7781getCentere0LSkKk = TextAlign.INSTANCE.m7781getCentere0LSkKk();
                                composerStartRestartGroup.startReplaceableGroup(1205686792);
                                str2 = "countdown_timer_text";
                                zChanged8 = composerStartRestartGroup.changed("countdown_timer_text");
                                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged8 || objRememberedValue9 == companion.getEmpty()) {
                                    objRememberedValue9 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return c.b(str2, (SemanticsPropertyReceiver) obj2);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                float f11 = f6;
                                LifecycleOwner lifecycleOwner6 = lifecycleOwner4;
                                TextKt.m2504TextfLXpl1I(strM15094m, SemanticsModifierKt.semantics$default(companion3, false, (Function1) objRememberedValue9, 1, obj), j2, jD, null, null, null, 0L, null, TextAlign.m7774boximpl(iM7781getCentere0LSkKk), 0L, 0, false, 1, null, button, composerStartRestartGroup, ((i11 << 3) & 896) | 3072, 3072, 24048);
                                composer2 = composerStartRestartGroup;
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier5 = modifier4;
                                f9 = f8;
                                lifecycleOwner5 = lifecycleOwner6;
                                f10 = f11;
                            } else {
                                lifecycleOwner2 = lifecycleOwner;
                                f3 = fM7925constructorimpl2;
                                modifier3 = modifier2;
                                i8 = i10;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                composerStartRestartGroup.startReplaceableGroup(1215960328);
                                zChanged = composerStartRestartGroup.changed(lifecycleOwner2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                                    objRememberedValue = mutableStateMutableStateOf$default2;
                                    MutableState mutableState42 = (MutableState) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                    int i112 = i8;
                                    Object[] objArr2 = new Object[0];
                                    composerStartRestartGroup.startReplaceableGroup(1215963943);
                                    zChanged2 = composerStartRestartGroup.changed(i2);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged2) {
                                        objRememberedValue2 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return c.a(i2);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                        composerStartRestartGroup.endReplaceableGroup();
                                        mutableState = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.startReplaceableGroup(1215966697);
                                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                        companion = Composer.INSTANCE;
                                        lifecycleOwner3 = lifecycleOwner2;
                                        if (objRememberedValue3 != companion.getEmpty()) {
                                        }
                                        animatable = (Animatable) objRememberedValue3;
                                        composerStartRestartGroup.endReplaceableGroup();
                                        uIntM15120boximpl = UInt.m15120boximpl(i2);
                                        composerStartRestartGroup.startReplaceableGroup(1215977122);
                                        zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(i2) | composerStartRestartGroup.changed(i) | composerStartRestartGroup.changed(animatable) | composerStartRestartGroup.changed(onTimerFinish);
                                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                        if (zChanged3) {
                                            f6 = f4;
                                            f7 = f5;
                                            uInt = uIntM15120boximpl;
                                            continuation = null;
                                            animatable2 = animatable;
                                            lifecycleOwner4 = lifecycleOwner3;
                                            a aVar2 = new a(i2, i, animatable2, onTimerFinish, mutableState, null);
                                            composerStartRestartGroup.updateRememberedValue(aVar2);
                                            objRememberedValue4 = aVar2;
                                            composerStartRestartGroup.endReplaceableGroup();
                                            EffectsKt.LaunchedEffect(uInt, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, (i112 >> 24) & 14);
                                            Boolean boolValueOf2 = Boolean.valueOf(a((MutableState<Boolean>) mutableState2));
                                            composerStartRestartGroup.startReplaceableGroup(1216010844);
                                            mutableState3 = mutableState2;
                                            zChanged4 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(animatable2);
                                            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                            if (!zChanged4) {
                                                objRememberedValue5 = new b(animatable2, mutableState3, continuation);
                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                                composerStartRestartGroup.endReplaceableGroup();
                                                EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composerStartRestartGroup, 0);
                                                composerStartRestartGroup.startReplaceableGroup(1216015257);
                                                zChanged5 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(animatable2) | composerStartRestartGroup.changed(lifecycleOwner4);
                                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                                if (!zChanged5) {
                                                    objRememberedValue6 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj2) {
                                                            return c.a(lifecycleOwner4, animatable2, mutableState3, (DisposableEffectScope) obj2);
                                                        }
                                                    };
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                                    composerStartRestartGroup.endReplaceableGroup();
                                                    EffectsKt.DisposableEffect(lifecycleOwner4, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue6, composerStartRestartGroup, (i112 >> 18) & 14);
                                                    Alignment center2 = Alignment.INSTANCE.getCenter();
                                                    Modifier modifierM592backgroundbw27NRU2 = BackgroundKt.m592backgroundbw27NRU(ClipKt.clip(SizeKt.m1220size3ABfNKs(modifier3, f6), RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(Dp.m7925constructorimpl(20))), Color.m5175copywmQWz5c$default(Color.INSTANCE.m5213getWhite0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
                                                    composerStartRestartGroup.startReplaceableGroup(1216045352);
                                                    str = "timer_container";
                                                    zChanged6 = composerStartRestartGroup.changed("timer_container");
                                                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                                    if (!zChanged6) {
                                                        objRememberedValue7 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda2
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj2) {
                                                                return c.a(str, (SemanticsPropertyReceiver) obj2);
                                                            }
                                                        };
                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                                        composerStartRestartGroup.endReplaceableGroup();
                                                        Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierM592backgroundbw27NRU2, false, (Function1) objRememberedValue7, 1, continuation);
                                                        composerStartRestartGroup.startReplaceableGroup(733328855);
                                                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                                                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                                        Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                                        LayoutDirection layoutDirection2 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                                                        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                                                        ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                                                        Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
                                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf2 = LayoutKt.materializerOf(modifierSemantics$default2);
                                                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                                        }
                                                        composerStartRestartGroup.startReusableNode();
                                                        if (composerStartRestartGroup.getInserting()) {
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
                                                        Modifier.Companion companion32 = Modifier.INSTANCE;
                                                        Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion32, 0.0f, 1, null);
                                                        composerStartRestartGroup.startReplaceableGroup(1205651458);
                                                        zChanged7 = composerStartRestartGroup.changed(j) | composerStartRestartGroup.changed(f7) | composerStartRestartGroup.changed(animatable2) | composerStartRestartGroup.changed(j2);
                                                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                                        if (zChanged7) {
                                                            modifier4 = modifier3;
                                                            final Animatable animatable32 = animatable2;
                                                            obj = null;
                                                            Function1 function12 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda3
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj2) {
                                                                    return c.a(j, f7, animatable32, j2, (DrawScope) obj2);
                                                                }
                                                            };
                                                            f8 = f7;
                                                            composerStartRestartGroup.updateRememberedValue(function12);
                                                            objRememberedValue8 = function12;
                                                            composerStartRestartGroup.endReplaceableGroup();
                                                            CanvasKt.Canvas(modifierFillMaxSize$default2, (Function1) objRememberedValue8, composerStartRestartGroup, 6);
                                                            String strM15094m2 = UByte$$ExternalSyntheticBackport0.m15094m(i2, 10);
                                                            TextStyle button2 = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getButton();
                                                            long jD2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d();
                                                            int iM7781getCentere0LSkKk2 = TextAlign.INSTANCE.m7781getCentere0LSkKk();
                                                            composerStartRestartGroup.startReplaceableGroup(1205686792);
                                                            str2 = "countdown_timer_text";
                                                            zChanged8 = composerStartRestartGroup.changed("countdown_timer_text");
                                                            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                                                            if (!zChanged8) {
                                                                objRememberedValue9 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda4
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj2) {
                                                                        return c.b(str2, (SemanticsPropertyReceiver) obj2);
                                                                    }
                                                                };
                                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                                                                composerStartRestartGroup.endReplaceableGroup();
                                                                float f112 = f6;
                                                                LifecycleOwner lifecycleOwner62 = lifecycleOwner4;
                                                                TextKt.m2504TextfLXpl1I(strM15094m2, SemanticsModifierKt.semantics$default(companion32, false, (Function1) objRememberedValue9, 1, obj), j2, jD2, null, null, null, 0L, null, TextAlign.m7774boximpl(iM7781getCentere0LSkKk2), 0L, 0, false, 1, null, button2, composerStartRestartGroup, ((i112 << 3) & 896) | 3072, 3072, 24048);
                                                                composer2 = composerStartRestartGroup;
                                                                composer2.endReplaceableGroup();
                                                                composer2.endReplaceableGroup();
                                                                composer2.endNode();
                                                                composer2.endReplaceableGroup();
                                                                composer2.endReplaceableGroup();
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                }
                                                                modifier5 = modifier4;
                                                                f9 = f8;
                                                                lifecycleOwner5 = lifecycleOwner62;
                                                                f10 = f112;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i4 & 64) != 0) {
                                lifecycleOwner2 = lifecycleOwner;
                                modifier3 = modifier2;
                                i8 = i10 & (-3670017);
                                f3 = f2;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                composerStartRestartGroup.startReplaceableGroup(1215960328);
                                zChanged = composerStartRestartGroup.changed(lifecycleOwner2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                }
                            } else {
                                f3 = f2;
                                lifecycleOwner2 = lifecycleOwner;
                                modifier3 = modifier2;
                                i8 = i10;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                composerStartRestartGroup.startReplaceableGroup(1215960328);
                                zChanged = composerStartRestartGroup.changed(lifecycleOwner2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                }
                            }
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        f10 = f2;
                        lifecycleOwner5 = lifecycleOwner;
                        composer2 = composerStartRestartGroup;
                        f9 = fM7925constructorimpl;
                        modifier5 = modifier2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return c.a(j, j2, modifier5, f9, f10, onTimerFinish, lifecycleOwner5, i, i2, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i5 |= 24576;
                if ((i4 & 32) == 0) {
                }
                if ((i3 & 1572864) == 0) {
                }
                if ((i4 & 128) == 0) {
                }
                if ((i4 & 256) == 0) {
                }
                int i102 = i5;
                if ((38347923 & i5) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0) {
                        if (i9 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 == 0) {
                        }
                        if ((i4 & 64) == 0) {
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            fM7925constructorimpl = f;
            i7 = i4 & 16;
            if (i7 == 0) {
            }
            if ((i4 & 32) == 0) {
            }
            if ((i3 & 1572864) == 0) {
            }
            if ((i4 & 128) == 0) {
            }
            if ((i4 & 256) == 0) {
            }
            int i1022 = i5;
            if ((38347923 & i5) == 38347922) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 == 0) {
        }
        fM7925constructorimpl = f;
        i7 = i4 & 16;
        if (i7 == 0) {
        }
        if ((i4 & 32) == 0) {
        }
        if ((i3 & 1572864) == 0) {
        }
        if ((i4 & 128) == 0) {
        }
        if ((i4 & 256) == 0) {
        }
        int i10222 = i5;
        if ((38347923 & i5) == 38347922) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit b(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.setTestTag(semantics, str);
        return Unit.INSTANCE;
    }

    public static final int b(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void a(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final void a(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final MutableState a(int i) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(i), null, 2, null);
    }

    public static final DisposableEffectResult a(LifecycleOwner lifecycleOwner, final Animatable animatable, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                c.a(animatable, mutableState, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new C1597c(lifecycleOwner, lifecycleEventObserver);
    }

    public static final void a(Animatable animatable, MutableState mutableState, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = d.f9418a[event.ordinal()];
        if (i == 1) {
            a((MutableState<Boolean>) mutableState, false);
        } else if (i == 2 && ((Number) animatable.getValue()).floatValue() > 0.0f) {
            a((MutableState<Boolean>) mutableState, true);
        }
    }

    public static final Unit a(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.setTestTag(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit a(long j, float f, Animatable animatable, long j2, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(Size.m5001getWidthimpl(Canvas.mo5755getSizeNHjbRc()), Size.m4998getHeightimpl(Canvas.mo5755getSizeNHjbRc()));
        float f2 = Canvas.mo755toPx0680j_4(f);
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        DrawScope.m5734drawArcyD3GUKo$default(Canvas, j, 360.0f, 360.0f, false, 0L, jSize, 0.0f, new Stroke(f2, 0.0f, companion.m5547getRoundKaPHkGw(), 0, null, 26, null), null, 0, 848, null);
        if (((Number) animatable.getValue()).floatValue() > 0.0f) {
            DrawScope.m5734drawArcyD3GUKo$default(Canvas, j2, 270.0f, RangesKt.coerceAtLeast(((Number) animatable.getValue()).floatValue(), 0.0f) * (-360.0f), false, 0L, androidx.compose.ui.geometry.SizeKt.Size(Size.m5001getWidthimpl(Canvas.mo5755getSizeNHjbRc()), Size.m4998getHeightimpl(Canvas.mo5755getSizeNHjbRc())), 0.0f, new Stroke(Canvas.mo755toPx0680j_4(f), 0.0f, companion.m5547getRoundKaPHkGw(), 0, null, 26, null), null, 0, 848, null);
        }
        return Unit.INSTANCE;
    }

    public static final boolean a(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }
}
