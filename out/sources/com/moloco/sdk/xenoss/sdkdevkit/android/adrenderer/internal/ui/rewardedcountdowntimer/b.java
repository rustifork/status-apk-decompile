package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
public final class b {

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$RewardedCountDownTimerCustom$1$1", f = "RewardedCountDownTimerCustom.kt", i = {0, 1}, l = {96, 104}, m = "invokeSuspend", n = {"currentSeconds", "currentSeconds"}, s = {"I$0", "I$0"})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9411a;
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
          0x00a6: PHI (r11v4 com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$a) = 
          (r11v1 com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$a)
          (r11v9 com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$a)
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
                    b.a(aVar.g, i);
                    if (aVar.c == 0) {
                    }
                    return Unit.INSTANCE;
                }
            } catch (CancellationException unused2) {
                b.a(aVar.g, i);
                if (aVar.c == 0) {
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iC = b.c(this.g);
                i = this.c;
                float fA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.a.a(i, this.d);
                if (i < iC) {
                    try {
                        int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(iC - i, 0) * 1000, 0);
                        Animatable<Float, AnimationVector1D> animatable = this.e;
                        Float fBoxFloat = Boxing.boxFloat(fA);
                        TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(iCoerceAtLeast, 0, EasingKt.getLinearEasing(), 2, null);
                        this.f9411a = i;
                        this.b = 1;
                        aVar = this;
                        if (Animatable.animateTo$default(animatable, fBoxFloat, tweenSpecTween$default, null, null, aVar, 12, null) == coroutine_suspended) {
                        }
                        b.a(aVar.g, i);
                        if (aVar.c == 0) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = this;
                        th = th;
                        b.a(aVar2.g, i);
                        if (aVar2.c == 0) {
                        }
                    }
                } else {
                    aVar = this;
                    Animatable<Float, AnimationVector1D> animatable2 = aVar.e;
                    Float fBoxFloat2 = Boxing.boxFloat(fA);
                    aVar.f9411a = i;
                    aVar.b = 2;
                }
                return coroutine_suspended;
            }
            try {
                if (i == 1) {
                    i = this.f9411a;
                    ResultKt.throwOnFailure(obj);
                    aVar = this;
                    b.a(aVar.g, i);
                    if (aVar.c == 0) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.f9411a;
                    ResultKt.throwOnFailure(obj);
                    aVar = this;
                    Unit unit = Unit.INSTANCE;
                    b.a(aVar.g, i);
                    if (aVar.c == 0) {
                        aVar.f.invoke();
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                aVar2 = this;
                b.a(aVar2.g, i);
                if (aVar2.c == 0) {
                    throw th;
                }
                aVar2.f.invoke();
                throw th;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$b, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$RewardedCountDownTimerCustom$2$1", f = "RewardedCountDownTimerCustom.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    public static final class C1596b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9412a;
        public final /* synthetic */ Animatable<Float, AnimationVector1D> b;
        public final /* synthetic */ MutableState<Boolean> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1596b(Animatable<Float, AnimationVector1D> animatable, MutableState<Boolean> mutableState, Continuation<? super C1596b> continuation) {
            super(2, continuation);
            this.b = animatable;
            this.c = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C1596b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1596b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9412a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!b.b(this.c)) {
                    Animatable<Float, AnimationVector1D> animatable = this.b;
                    this.f9412a = 1;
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

    public static final class c implements DisposableEffectResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LifecycleOwner f9413a;
        public final /* synthetic */ LifecycleEventObserver b;

        public c(LifecycleOwner lifecycleOwner, LifecycleEventObserver lifecycleEventObserver) {
            this.f9413a = lifecycleOwner;
            this.b = lifecycleEventObserver;
        }

        @Override // androidx.compose.runtime.DisposableEffectResult
        public void dispose() {
            this.f9413a.getLifecycle().removeObserver(this.b);
        }
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9414a;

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
            f9414a = iArr;
        }
    }

    public static final Unit a(long j, long j2, Modifier modifier, float f, float f2, Function0 function0, String str, LifecycleOwner lifecycleOwner, int i, int i2, int i3, int i4, Composer composer, int i5) {
        a(j, j2, modifier, f, f2, function0, str, lifecycleOwner, i, i2, composer, i3 | 1, i4);
        return Unit.INSTANCE;
    }

    public static final int c(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final long j, final long j2, Modifier modifier, float f, float f2, final Function0<Unit> onTimerFinish, final String customTimerString, LifecycleOwner lifecycleOwner, final int i, final int i2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        float f3;
        int i7;
        final float fM7925constructorimpl;
        Modifier modifier3;
        float f4;
        float f5;
        int i8;
        final LifecycleOwner lifecycleOwner2;
        Object objRememberedValue;
        Composer.Companion companion;
        MutableState mutableState;
        boolean zChanged;
        Object objMutableStateOf$default;
        MutableState mutableState2;
        boolean zChanged2;
        Object objRememberedValue2;
        MutableState mutableState3;
        Object objRememberedValue3;
        float f6;
        Animatable animatable;
        boolean zChanged3;
        int i9;
        Object aVar;
        final MutableState mutableState4;
        MutableState mutableState5;
        int i10;
        final Animatable animatable2;
        boolean zChanged4;
        Object objRememberedValue4;
        boolean zChanged5;
        Object objRememberedValue5;
        final MutableState mutableState6;
        final String str;
        boolean zChanged6;
        Object objRememberedValue6;
        final Animatable animatable3;
        final float f7;
        float f8;
        Composer composer2;
        boolean zChanged7;
        Object objRememberedValue7;
        final String str2;
        boolean zChanged8;
        Object objRememberedValue8;
        boolean zChanged9;
        Object objRememberedValue9;
        float f9;
        float f10;
        final Modifier modifier4;
        final LifecycleOwner lifecycleOwner3;
        final float f11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onTimerFinish, "onTimerFinish");
        Intrinsics.checkNotNullParameter(customTimerString, "customTimerString");
        Composer composerStartRestartGroup = composer.startRestartGroup(1415937460);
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
        int i11 = i4 & 4;
        if (i11 != 0) {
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
                    f3 = f;
                    i5 |= composerStartRestartGroup.changed(f3) ? 2048 : 1024;
                }
                i7 = i4 & 16;
                if (i7 == 0) {
                    if ((i3 & 24576) == 0) {
                        fM7925constructorimpl = f2;
                        i5 |= composerStartRestartGroup.changed(fM7925constructorimpl) ? 16384 : 8192;
                    }
                    if ((i4 & 32) == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i5 |= composerStartRestartGroup.changed(onTimerFinish) ? 131072 : 65536;
                    }
                    if ((i4 & 64) == 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        i5 |= composerStartRestartGroup.changed(customTimerString) ? 1048576 : 524288;
                    }
                    if ((i3 & 12582912) == 0) {
                        i5 |= ((i4 & 128) == 0 && composerStartRestartGroup.changed(lifecycleOwner)) ? 8388608 : 4194304;
                    }
                    if ((i4 & 256) == 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        i5 |= composerStartRestartGroup.changed(i) ? 67108864 : 33554432;
                    }
                    if ((i4 & 512) == 0) {
                        i5 |= C.ENCODING_PCM_32BIT;
                    } else if ((i3 & C.ENCODING_PCM_32BIT) == 0) {
                        i5 |= composerStartRestartGroup.changed(i2) ? 536870912 : 268435456;
                    }
                    if ((306783379 & i5) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            Modifier modifier5 = i11 == 0 ? Modifier.INSTANCE : modifier2;
                            float fM7925constructorimpl2 = i6 == 0 ? Dp.m7925constructorimpl(5) : f3;
                            if (i7 != 0) {
                                fM7925constructorimpl = Dp.m7925constructorimpl(30);
                            }
                            if ((i4 & 128) == 0) {
                                modifier3 = modifier5;
                                f4 = fM7925constructorimpl2;
                                f5 = fM7925constructorimpl;
                                i8 = i5 & (-29360129);
                                lifecycleOwner2 = (LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                            } else {
                                modifier3 = modifier5;
                                f4 = fM7925constructorimpl2;
                                f5 = fM7925constructorimpl;
                                i8 = i5;
                                lifecycleOwner2 = lifecycleOwner;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i4 & 128) != 0) {
                                i5 &= -29360129;
                            }
                            lifecycleOwner2 = lifecycleOwner;
                            f5 = fM7925constructorimpl;
                            i8 = i5;
                            f4 = f3;
                            modifier3 = modifier2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1415937460, i8, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustom (RewardedCountDownTimerCustom.kt:72)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(-1077278555);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue == companion.getEmpty()) {
                            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m8088boximpl(IntSize.INSTANCE.m8101getZeroYbymL2g()), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableState = (MutableState) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(-1077276327);
                        zChanged = composerStartRestartGroup.changed(lifecycleOwner2);
                        Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue10 == companion.getEmpty()) {
                            objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                        } else {
                            objMutableStateOf$default = objRememberedValue10;
                        }
                        mutableState2 = (MutableState) objMutableStateOf$default;
                        composerStartRestartGroup.endReplaceableGroup();
                        Object[] objArr = new Object[0];
                        composerStartRestartGroup.startReplaceableGroup(-1077272712);
                        zChanged2 = composerStartRestartGroup.changed(i2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue2 == companion.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return b.a(i2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableState3 = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1077269958);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 != companion.getEmpty()) {
                            f6 = f4;
                            Animatable animatableAnimatable$default = AnimatableKt.Animatable$default(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.a.a(i2, i), 0.0f, 2, null);
                            composerStartRestartGroup.updateRememberedValue(animatableAnimatable$default);
                            objRememberedValue3 = animatableAnimatable$default;
                        } else {
                            f6 = f4;
                        }
                        animatable = (Animatable) objRememberedValue3;
                        composerStartRestartGroup.endReplaceableGroup();
                        UInt uIntM15120boximpl = UInt.m15120boximpl(i2);
                        composerStartRestartGroup.startReplaceableGroup(-1077264621);
                        zChanged3 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(i2) | composerStartRestartGroup.changed(i) | composerStartRestartGroup.changed(animatable) | composerStartRestartGroup.changed(onTimerFinish);
                        Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3 || objRememberedValue11 == companion.getEmpty()) {
                            i9 = i8;
                            mutableState4 = mutableState2;
                            mutableState5 = mutableState;
                            i10 = i2;
                            aVar = new a(i10, i, animatable, onTimerFinish, mutableState3, null);
                            animatable2 = animatable;
                            composerStartRestartGroup.updateRememberedValue(aVar);
                        } else {
                            int i12 = i8;
                            aVar = objRememberedValue11;
                            i9 = i12;
                            mutableState5 = mutableState;
                            i10 = i2;
                            animatable2 = animatable;
                            mutableState4 = mutableState2;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        EffectsKt.LaunchedEffect(uIntM15120boximpl, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) aVar, composerStartRestartGroup, (i9 >> 27) & 14);
                        Boolean boolValueOf = Boolean.valueOf(b(mutableState4));
                        composerStartRestartGroup.startReplaceableGroup(-1077230899);
                        zChanged4 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(animatable2);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged4 || objRememberedValue4 == companion.getEmpty()) {
                            objRememberedValue4 = new C1596b(animatable2, mutableState4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1077226486);
                        zChanged5 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(animatable2) | composerStartRestartGroup.changed(lifecycleOwner2);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged5 || objRememberedValue5 == companion.getEmpty()) {
                            objRememberedValue5 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return b.a(lifecycleOwner2, animatable2, mutableState4, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        EffectsKt.DisposableEffect(lifecycleOwner2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue5, composerStartRestartGroup, (i9 >> 21) & 14);
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        Alignment.Vertical centerVertically = companion2.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM1027spacedBy0680j_4 = Arrangement.INSTANCE.m1027spacedBy0680j_4(Dp.m7925constructorimpl(8));
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1027spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                        LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                        ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion3.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf = LayoutKt.materializerOf(modifier3);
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
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, density, companion3.getSetDensity());
                        Updater.m4502setimpl(composerM4495constructorimpl, layoutDirection, companion3.getSetLayoutDirection());
                        Updater.m4502setimpl(composerM4495constructorimpl, viewConfiguration, companion3.getSetViewConfiguration());
                        composerStartRestartGroup.enableReusing();
                        function3MaterializerOf.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        composerStartRestartGroup.startReplaceableGroup(-678309503);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        mutableState6 = mutableState5;
                        String strA = com.moloco.sdk.internal.utils.b.a(customTimerString, i10);
                        long jD = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d();
                        int iM7786getStarte0LSkKk = TextAlign.INSTANCE.m7786getStarte0LSkKk();
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        composerStartRestartGroup.startReplaceableGroup(-447505287);
                        str = "custom_countdown_timer_text";
                        zChanged6 = composerStartRestartGroup.changed("custom_countdown_timer_text");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged6 || objRememberedValue6 == companion.getEmpty()) {
                            objRememberedValue6 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return b.a(str, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(companion4, false, (Function1) objRememberedValue6, 1, null);
                        TextAlign textAlignM7774boximpl = TextAlign.m7774boximpl(iM7786getStarte0LSkKk);
                        int i13 = ((i9 << 3) & 896) | 3072;
                        animatable3 = animatable2;
                        f7 = f6;
                        LifecycleOwner lifecycleOwner4 = lifecycleOwner2;
                        f8 = f5;
                        TextKt.m2504TextfLXpl1I(strA, modifierSemantics$default, j2, jD, null, null, null, 0L, null, textAlignM7774boximpl, 0L, 0, false, 2, null, null, composerStartRestartGroup, i13, 3072, 56816);
                        composer2 = composerStartRestartGroup;
                        Alignment center = companion2.getCenter();
                        Modifier modifierM1168padding3ABfNKs = PaddingKt.m1168padding3ABfNKs(SizeKt.m1220size3ABfNKs(companion4, f8), Dp.m7925constructorimpl(2));
                        composer2.startReplaceableGroup(-447492116);
                        zChanged7 = composer2.changed(mutableState6);
                        objRememberedValue7 = composer2.rememberedValue();
                        if (!zChanged7 || objRememberedValue7 == companion.getEmpty()) {
                            objRememberedValue7 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return b.a(mutableState6, (IntSize) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue7);
                        }
                        composer2.endReplaceableGroup();
                        Modifier modifierM592backgroundbw27NRU = BackgroundKt.m592backgroundbw27NRU(OnRemeasuredModifierKt.onSizeChanged(modifierM1168padding3ABfNKs, (Function1) objRememberedValue7), Color.m5175copywmQWz5c$default(Color.INSTANCE.m5213getWhite0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
                        composer2.startReplaceableGroup(-447486932);
                        str2 = "custom_timer_container";
                        zChanged8 = composer2.changed("custom_timer_container");
                        objRememberedValue8 = composer2.rememberedValue();
                        if (!zChanged8 || objRememberedValue8 == companion.getEmpty()) {
                            objRememberedValue8 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return b.b(str2, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue8);
                        }
                        composer2.endReplaceableGroup();
                        Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierM592backgroundbw27NRU, false, (Function1) objRememberedValue8, 1, null);
                        composer2.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composer2, 6);
                        composer2.startReplaceableGroup(-1323940314);
                        Density density2 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                        LayoutDirection layoutDirection2 = (LayoutDirection) composer2.consume(CompositionLocalsKt.getLocalLayoutDirection());
                        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composer2.consume(CompositionLocalsKt.getLocalViewConfiguration());
                        Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf2 = LayoutKt.materializerOf(modifierSemantics$default2);
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.useNode();
                        } else {
                            composer2.createNode(constructor2);
                        }
                        composer2.disableReusing();
                        Composer composerM4495constructorimpl2 = Updater.m4495constructorimpl(composer2);
                        Updater.m4502setimpl(composerM4495constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl2, density2, companion3.getSetDensity());
                        Updater.m4502setimpl(composerM4495constructorimpl2, layoutDirection2, companion3.getSetLayoutDirection());
                        Updater.m4502setimpl(composerM4495constructorimpl2, viewConfiguration2, companion3.getSetViewConfiguration());
                        composer2.enableReusing();
                        function3MaterializerOf2.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        composer2.startReplaceableGroup(-2137368960);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion4, 0.0f, 1, null);
                        composer2.startReplaceableGroup(-1178257690);
                        zChanged9 = composer2.changed(j) | composer2.changed(mutableState6) | composer2.changed(f7) | composer2.changed(animatable3) | composer2.changed(j2);
                        objRememberedValue9 = composer2.rememberedValue();
                        if (!zChanged9 || objRememberedValue9 == companion.getEmpty()) {
                            f9 = f8;
                            Function1 function1 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return b.a(j, f7, animatable3, j2, mutableState6, (DrawScope) obj);
                                }
                            };
                            f10 = f7;
                            composer2.updateRememberedValue(function1);
                            objRememberedValue9 = function1;
                        } else {
                            f9 = f8;
                            f10 = f7;
                        }
                        composer2.endReplaceableGroup();
                        CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) objRememberedValue9, composer2, 6);
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        fM7925constructorimpl = f9;
                        modifier4 = modifier3;
                        lifecycleOwner3 = lifecycleOwner4;
                        f11 = f10;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        composer2 = composerStartRestartGroup;
                        f11 = f3;
                        modifier4 = modifier2;
                        lifecycleOwner3 = lifecycleOwner;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return b.a(j, j2, modifier4, f11, fM7925constructorimpl, onTimerFinish, customTimerString, lifecycleOwner3, i, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i5 |= 24576;
                fM7925constructorimpl = f2;
                if ((i4 & 32) == 0) {
                }
                if ((i4 & 64) == 0) {
                }
                if ((i3 & 12582912) == 0) {
                }
                if ((i4 & 256) == 0) {
                }
                if ((i4 & 512) == 0) {
                }
                if ((306783379 & i5) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0) {
                        if (i11 == 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i7 != 0) {
                        }
                        if ((i4 & 128) == 0) {
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        composerStartRestartGroup.startReplaceableGroup(-1077278555);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue == companion.getEmpty()) {
                        }
                        mutableState = (MutableState) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(-1077276327);
                        zChanged = composerStartRestartGroup.changed(lifecycleOwner2);
                        Object objRememberedValue102 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                            mutableState2 = (MutableState) objMutableStateOf$default;
                            composerStartRestartGroup.endReplaceableGroup();
                            Object[] objArr2 = new Object[0];
                            composerStartRestartGroup.startReplaceableGroup(-1077272712);
                            zChanged2 = composerStartRestartGroup.changed(i2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return b.a(i2);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                composerStartRestartGroup.endReplaceableGroup();
                                mutableState3 = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.startReplaceableGroup(-1077269958);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 != companion.getEmpty()) {
                                }
                                animatable = (Animatable) objRememberedValue3;
                                composerStartRestartGroup.endReplaceableGroup();
                                UInt uIntM15120boximpl2 = UInt.m15120boximpl(i2);
                                composerStartRestartGroup.startReplaceableGroup(-1077264621);
                                zChanged3 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(i2) | composerStartRestartGroup.changed(i) | composerStartRestartGroup.changed(animatable) | composerStartRestartGroup.changed(onTimerFinish);
                                Object objRememberedValue112 = composerStartRestartGroup.rememberedValue();
                                if (zChanged3) {
                                    i9 = i8;
                                    mutableState4 = mutableState2;
                                    mutableState5 = mutableState;
                                    i10 = i2;
                                    aVar = new a(i10, i, animatable, onTimerFinish, mutableState3, null);
                                    animatable2 = animatable;
                                    composerStartRestartGroup.updateRememberedValue(aVar);
                                    composerStartRestartGroup.endReplaceableGroup();
                                    EffectsKt.LaunchedEffect(uIntM15120boximpl2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) aVar, composerStartRestartGroup, (i9 >> 27) & 14);
                                    Boolean boolValueOf2 = Boolean.valueOf(b(mutableState4));
                                    composerStartRestartGroup.startReplaceableGroup(-1077230899);
                                    zChanged4 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(animatable2);
                                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged4) {
                                        objRememberedValue4 = new C1596b(animatable2, mutableState4, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                        composerStartRestartGroup.endReplaceableGroup();
                                        EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, 0);
                                        composerStartRestartGroup.startReplaceableGroup(-1077226486);
                                        zChanged5 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(animatable2) | composerStartRestartGroup.changed(lifecycleOwner2);
                                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                        if (!zChanged5) {
                                            objRememberedValue5 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return b.a(lifecycleOwner2, animatable2, mutableState4, (DisposableEffectScope) obj);
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                            composerStartRestartGroup.endReplaceableGroup();
                                            EffectsKt.DisposableEffect(lifecycleOwner2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue5, composerStartRestartGroup, (i9 >> 21) & 14);
                                            Alignment.Companion companion22 = Alignment.INSTANCE;
                                            Alignment.Vertical centerVertically2 = companion22.getCenterVertically();
                                            Arrangement.HorizontalOrVertical horizontalOrVerticalM1027spacedBy0680j_42 = Arrangement.INSTANCE.m1027spacedBy0680j_4(Dp.m7925constructorimpl(8));
                                            composerStartRestartGroup.startReplaceableGroup(693286680);
                                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1027spacedBy0680j_42, centerVertically2, composerStartRestartGroup, 54);
                                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                            Density density3 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                                            LayoutDirection layoutDirection3 = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
                                            ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
                                            ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor3 = companion32.getConstructor();
                                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf3 = LayoutKt.materializerOf(modifier3);
                                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                            }
                                            composerStartRestartGroup.startReusableNode();
                                            if (composerStartRestartGroup.getInserting()) {
                                            }
                                            composerStartRestartGroup.disableReusing();
                                            Composer composerM4495constructorimpl3 = Updater.m4495constructorimpl(composerStartRestartGroup);
                                            Updater.m4502setimpl(composerM4495constructorimpl3, measurePolicyRowMeasurePolicy2, companion32.getSetMeasurePolicy());
                                            Updater.m4502setimpl(composerM4495constructorimpl3, density3, companion32.getSetDensity());
                                            Updater.m4502setimpl(composerM4495constructorimpl3, layoutDirection3, companion32.getSetLayoutDirection());
                                            Updater.m4502setimpl(composerM4495constructorimpl3, viewConfiguration3, companion32.getSetViewConfiguration());
                                            composerStartRestartGroup.enableReusing();
                                            function3MaterializerOf3.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                                            composerStartRestartGroup.startReplaceableGroup(-678309503);
                                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                            mutableState6 = mutableState5;
                                            String strA2 = com.moloco.sdk.internal.utils.b.a(customTimerString, i10);
                                            long jD2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d();
                                            int iM7786getStarte0LSkKk2 = TextAlign.INSTANCE.m7786getStarte0LSkKk();
                                            Modifier.Companion companion42 = Modifier.INSTANCE;
                                            composerStartRestartGroup.startReplaceableGroup(-447505287);
                                            str = "custom_countdown_timer_text";
                                            zChanged6 = composerStartRestartGroup.changed("custom_countdown_timer_text");
                                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                            if (!zChanged6) {
                                                objRememberedValue6 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return b.a(str, (SemanticsPropertyReceiver) obj);
                                                    }
                                                };
                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                                composerStartRestartGroup.endReplaceableGroup();
                                                Modifier modifierSemantics$default3 = SemanticsModifierKt.semantics$default(companion42, false, (Function1) objRememberedValue6, 1, null);
                                                TextAlign textAlignM7774boximpl2 = TextAlign.m7774boximpl(iM7786getStarte0LSkKk2);
                                                int i132 = ((i9 << 3) & 896) | 3072;
                                                animatable3 = animatable2;
                                                f7 = f6;
                                                LifecycleOwner lifecycleOwner42 = lifecycleOwner2;
                                                f8 = f5;
                                                TextKt.m2504TextfLXpl1I(strA2, modifierSemantics$default3, j2, jD2, null, null, null, 0L, null, textAlignM7774boximpl2, 0L, 0, false, 2, null, null, composerStartRestartGroup, i132, 3072, 56816);
                                                composer2 = composerStartRestartGroup;
                                                Alignment center2 = companion22.getCenter();
                                                Modifier modifierM1168padding3ABfNKs2 = PaddingKt.m1168padding3ABfNKs(SizeKt.m1220size3ABfNKs(companion42, f8), Dp.m7925constructorimpl(2));
                                                composer2.startReplaceableGroup(-447492116);
                                                zChanged7 = composer2.changed(mutableState6);
                                                objRememberedValue7 = composer2.rememberedValue();
                                                if (!zChanged7) {
                                                    objRememberedValue7 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda3
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return b.a(mutableState6, (IntSize) obj);
                                                        }
                                                    };
                                                    composer2.updateRememberedValue(objRememberedValue7);
                                                    composer2.endReplaceableGroup();
                                                    Modifier modifierM592backgroundbw27NRU2 = BackgroundKt.m592backgroundbw27NRU(OnRemeasuredModifierKt.onSizeChanged(modifierM1168padding3ABfNKs2, (Function1) objRememberedValue7), Color.m5175copywmQWz5c$default(Color.INSTANCE.m5213getWhite0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
                                                    composer2.startReplaceableGroup(-447486932);
                                                    str2 = "custom_timer_container";
                                                    zChanged8 = composer2.changed("custom_timer_container");
                                                    objRememberedValue8 = composer2.rememberedValue();
                                                    if (!zChanged8) {
                                                        objRememberedValue8 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda4
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return b.b(str2, (SemanticsPropertyReceiver) obj);
                                                            }
                                                        };
                                                        composer2.updateRememberedValue(objRememberedValue8);
                                                        composer2.endReplaceableGroup();
                                                        Modifier modifierSemantics$default22 = SemanticsModifierKt.semantics$default(modifierM592backgroundbw27NRU2, false, (Function1) objRememberedValue8, 1, null);
                                                        composer2.startReplaceableGroup(733328855);
                                                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composer2, 6);
                                                        composer2.startReplaceableGroup(-1323940314);
                                                        Density density22 = (Density) composer2.consume(CompositionLocalsKt.getLocalDensity());
                                                        LayoutDirection layoutDirection22 = (LayoutDirection) composer2.consume(CompositionLocalsKt.getLocalLayoutDirection());
                                                        ViewConfiguration viewConfiguration22 = (ViewConfiguration) composer2.consume(CompositionLocalsKt.getLocalViewConfiguration());
                                                        Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3MaterializerOf22 = LayoutKt.materializerOf(modifierSemantics$default22);
                                                        if (!(composer2.getApplier() instanceof Applier)) {
                                                        }
                                                        composer2.startReusableNode();
                                                        if (composer2.getInserting()) {
                                                        }
                                                        composer2.disableReusing();
                                                        Composer composerM4495constructorimpl22 = Updater.m4495constructorimpl(composer2);
                                                        Updater.m4502setimpl(composerM4495constructorimpl22, measurePolicyRememberBoxMeasurePolicy2, companion32.getSetMeasurePolicy());
                                                        Updater.m4502setimpl(composerM4495constructorimpl22, density22, companion32.getSetDensity());
                                                        Updater.m4502setimpl(composerM4495constructorimpl22, layoutDirection22, companion32.getSetLayoutDirection());
                                                        Updater.m4502setimpl(composerM4495constructorimpl22, viewConfiguration22, companion32.getSetViewConfiguration());
                                                        composer2.enableReusing();
                                                        function3MaterializerOf22.invoke(SkippableUpdater.m4465boximpl(SkippableUpdater.m4466constructorimpl(composer2)), composer2, 0);
                                                        composer2.startReplaceableGroup(2058660585);
                                                        composer2.startReplaceableGroup(-2137368960);
                                                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                                        Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion42, 0.0f, 1, null);
                                                        composer2.startReplaceableGroup(-1178257690);
                                                        zChanged9 = composer2.changed(j) | composer2.changed(mutableState6) | composer2.changed(f7) | composer2.changed(animatable3) | composer2.changed(j2);
                                                        objRememberedValue9 = composer2.rememberedValue();
                                                        if (zChanged9) {
                                                            f9 = f8;
                                                            Function1 function12 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda5
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return b.a(j, f7, animatable3, j2, mutableState6, (DrawScope) obj);
                                                                }
                                                            };
                                                            f10 = f7;
                                                            composer2.updateRememberedValue(function12);
                                                            objRememberedValue9 = function12;
                                                            composer2.endReplaceableGroup();
                                                            CanvasKt.Canvas(modifierFillMaxSize$default2, (Function1) objRememberedValue9, composer2, 6);
                                                            composer2.endReplaceableGroup();
                                                            composer2.endReplaceableGroup();
                                                            composer2.endNode();
                                                            composer2.endReplaceableGroup();
                                                            composer2.endReplaceableGroup();
                                                            composer2.endReplaceableGroup();
                                                            composer2.endReplaceableGroup();
                                                            composer2.endNode();
                                                            composer2.endReplaceableGroup();
                                                            composer2.endReplaceableGroup();
                                                            if (ComposerKt.isTraceInProgress()) {
                                                            }
                                                            fM7925constructorimpl = f9;
                                                            modifier4 = modifier3;
                                                            lifecycleOwner3 = lifecycleOwner42;
                                                            f11 = f10;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            f3 = f;
            i7 = i4 & 16;
            if (i7 == 0) {
            }
            fM7925constructorimpl = f2;
            if ((i4 & 32) == 0) {
            }
            if ((i4 & 64) == 0) {
            }
            if ((i3 & 12582912) == 0) {
            }
            if ((i4 & 256) == 0) {
            }
            if ((i4 & 512) == 0) {
            }
            if ((306783379 & i5) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 == 0) {
        }
        f3 = f;
        i7 = i4 & 16;
        if (i7 == 0) {
        }
        fM7925constructorimpl = f2;
        if ((i4 & 32) == 0) {
        }
        if ((i4 & 64) == 0) {
        }
        if ((i3 & 12582912) == 0) {
        }
        if ((i4 & 256) == 0) {
        }
        if ((i4 & 512) == 0) {
        }
        if ((306783379 & i5) == 306783378) {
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

    public static final boolean b(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void a(MutableState<IntSize> mutableState, long j) {
        mutableState.setValue(IntSize.m8088boximpl(j));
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
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                b.a(animatable, mutableState, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new c(lifecycleOwner, lifecycleEventObserver);
    }

    public static final void a(Animatable animatable, MutableState mutableState, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = d.f9414a[event.ordinal()];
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

    public static final Unit a(MutableState mutableState, IntSize intSize) {
        a((MutableState<IntSize>) mutableState, intSize.m8100unboximpl());
        return Unit.INSTANCE;
    }

    public static final Unit a(long j, float f, Animatable animatable, long j2, MutableState mutableState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(IntSize.m8096getWidthimpl(a((MutableState<IntSize>) mutableState)), IntSize.m8095getHeightimpl(a((MutableState<IntSize>) mutableState)));
        float f2 = Canvas.mo755toPx0680j_4(f);
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        DrawScope.m5734drawArcyD3GUKo$default(Canvas, j, 360.0f, 360.0f, false, 0L, jSize, 0.0f, new Stroke(f2, 0.0f, companion.m5547getRoundKaPHkGw(), 0, null, 26, null), null, 0, 848, null);
        if (((Number) animatable.getValue()).floatValue() > 0.0f) {
            DrawScope.m5734drawArcyD3GUKo$default(Canvas, j2, 270.0f, RangesKt.coerceAtLeast(((Number) animatable.getValue()).floatValue(), 0.0f) * (-360.0f), false, 0L, androidx.compose.ui.geometry.SizeKt.Size(IntSize.m8096getWidthimpl(a((MutableState<IntSize>) mutableState)), IntSize.m8095getHeightimpl(a((MutableState<IntSize>) mutableState))), 0.0f, new Stroke(Canvas.mo755toPx0680j_4(f), 0.0f, companion.m5547getRoundKaPHkGw(), 0, null, 26, null), null, 0, 848, null);
        }
        return Unit.INSTANCE;
    }

    public static final long a(MutableState<IntSize> mutableState) {
        return mutableState.getValue().m8100unboximpl();
    }
}
