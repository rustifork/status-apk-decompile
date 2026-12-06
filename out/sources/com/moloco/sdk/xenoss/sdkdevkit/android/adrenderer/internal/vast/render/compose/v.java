package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
public final class v {

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastProgressBarKt$VastProgressBar$1$1", f = "VastProgressBar.kt", i = {}, l = {65, 67, 75}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9696a;
        public final /* synthetic */ Animatable<Float, AnimationVector1D> b;
        public final /* synthetic */ float c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Animatable<Float, AnimationVector1D> animatable, float f, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = animatable;
            this.c = f;
            this.d = z;
            this.e = iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.b, this.c, this.d, this.e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
        
            if (androidx.compose.animation.core.Animatable.animateTo$default(r5, r6, r7, null, null, r13, 12, null) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
        
            if (r14.stop(r13) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9696a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable<Float, AnimationVector1D> animatable = this.b;
                Float fBoxFloat = Boxing.boxFloat(this.c);
                this.f9696a = 1;
                if (animatable.snapTo(fBoxFloat, this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.d && (this.e instanceof i.c)) {
                Animatable<Float, AnimationVector1D> animatable2 = this.b;
                Float fBoxFloat2 = Boxing.boxFloat(1.0f);
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(v.d(this.e), 0, EasingKt.getLinearEasing(), 2, null);
                this.f9696a = 2;
            } else {
                Animatable<Float, AnimationVector1D> animatable3 = this.b;
                this.f9696a = 3;
            }
            return coroutine_suspended;
        }
    }

    public static final Unit a(int i, Composer composer, int i2) {
        a(composer, i | 1);
        return Unit.INSTANCE;
    }

    public static final float c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar) {
        if (iVar instanceof i.a) {
            return 100.0f;
        }
        if (iVar instanceof i.c) {
            if (((i.c) iVar).d() == 0) {
                return 0.0f;
            }
            return (float) (r4.c() / r4.d());
        }
        if ((iVar instanceof i.d) || Intrinsics.areEqual(iVar, i.b.b)) {
            return 0.0f;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar) {
        if (!(iVar instanceof i.a)) {
            if (iVar instanceof i.c) {
                i.c cVar = (i.c) iVar;
                if (cVar.d() != 0) {
                    return RangesKt.coerceAtLeast((int) (cVar.d() - cVar.c()), 0);
                }
            } else if (!(iVar instanceof i.d) && !Intrinsics.areEqual(iVar, i.b.b)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return 0;
    }

    public static final Unit a(boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar, Modifier modifier, long j, int i, int i2, Composer composer, int i3) {
        a(z, iVar, modifier, j, composer, i | 1, i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar, Modifier modifier, long j, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        long jM2259getPrimary0d7_KjU;
        float f;
        float fM7925constructorimpl;
        Object objRememberedValue;
        Composer.Companion companion;
        float fMax;
        Object objRememberedValue2;
        Animatable animatable;
        boolean zChanged;
        Object aVar;
        float f2;
        final Animatable animatable2;
        int i4;
        final float f3;
        final long j2;
        boolean zChanged2;
        Object objRememberedValue3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i progress = iVar;
        Intrinsics.checkNotNullParameter(progress, "progress");
        Composer composerStartRestartGroup = composer.startRestartGroup(632891183);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(progress) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    jM2259getPrimary0d7_KjU = j;
                    int i6 = composerStartRestartGroup.changed(jM2259getPrimary0d7_KjU) ? 2048 : 1024;
                    i3 |= i6;
                } else {
                    jM2259getPrimary0d7_KjU = j;
                }
                i3 |= i6;
            } else {
                jM2259getPrimary0d7_KjU = j;
            }
            if ((i3 & 1171) != 1170 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j2 = jM2259getPrimary0d7_KjU;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    int i7 = i3;
                    Modifier modifier4 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    f = 4;
                    fM7925constructorimpl = Dp.m7925constructorimpl(f);
                    Object[] objArr = new Object[0];
                    composerStartRestartGroup.startReplaceableGroup(-1652684781);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    long j3 = jM2259getPrimary0d7_KjU;
                    MutableState mutableState = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    fMax = Math.max(c(progress), a((MutableState<Float>) mutableState));
                    composerStartRestartGroup.startReplaceableGroup(-1652680550);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == companion.getEmpty()) {
                    }
                    animatable = (Animatable) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    a((MutableState<Float>) mutableState, ((Number) animatable.getValue()).floatValue());
                    Boolean boolValueOf = Boolean.valueOf(z);
                    composerStartRestartGroup.startReplaceableGroup(-1652675684);
                    zChanged = composerStartRestartGroup.changed(animatable) | composerStartRestartGroup.changed(fMax) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(progress);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        f2 = f;
                        animatable2 = animatable;
                        i4 = 0;
                        f3 = fM7925constructorimpl;
                        aVar = new a(animatable2, fMax, z, progress, null);
                        progress = progress;
                        composerStartRestartGroup.updateRememberedValue(aVar);
                        composerStartRestartGroup.endReplaceableGroup();
                        EffectsKt.LaunchedEffect(progress, boolValueOf, (Function2) aVar, composerStartRestartGroup, ((i7 >> 3) & 14) | ((i7 << 3) & 112));
                        Modifier modifierM1206height3ABfNKs = SizeKt.m1206height3ABfNKs(modifier4, Dp.m7925constructorimpl(f2));
                        composerStartRestartGroup.startReplaceableGroup(-1652659568);
                        j2 = j3;
                        zChanged2 = composerStartRestartGroup.changed(animatable2) | composerStartRestartGroup.changed(f3) | composerStartRestartGroup.changed(j2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue3 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return v.a(animatable2, f3, j2, (DrawScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            composerStartRestartGroup.endReplaceableGroup();
                            BoxKt.Box(DrawModifierKt.drawBehind(modifierM1206height3ABfNKs, (Function1) objRememberedValue3), composerStartRestartGroup, i4);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            modifier3 = modifier4;
                        }
                    }
                } else {
                    if (i5 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 8) != 0) {
                        jM2259getPrimary0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, MaterialTheme.$stable).m2259getPrimary0d7_KjU();
                        i3 &= -7169;
                    }
                    int i72 = i3;
                    Modifier modifier42 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(632891183, i72, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastProgressBar (VastProgressBar.kt:52)");
                    }
                    f = 4;
                    fM7925constructorimpl = Dp.m7925constructorimpl(f);
                    Object[] objArr2 = new Object[0];
                    composerStartRestartGroup.startReplaceableGroup(-1652684781);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return v.a();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    long j32 = jM2259getPrimary0d7_KjU;
                    MutableState mutableState2 = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    fMax = Math.max(c(progress), a((MutableState<Float>) mutableState2));
                    composerStartRestartGroup.startReplaceableGroup(-1652680550);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = AnimatableKt.Animatable$default(fMax, 0.0f, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    animatable = (Animatable) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    a((MutableState<Float>) mutableState2, ((Number) animatable.getValue()).floatValue());
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    composerStartRestartGroup.startReplaceableGroup(-1652675684);
                    zChanged = composerStartRestartGroup.changed(animatable) | composerStartRestartGroup.changed(fMax) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(progress);
                    Object objRememberedValue42 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue42 == companion.getEmpty()) {
                        f2 = f;
                        animatable2 = animatable;
                        i4 = 0;
                        f3 = fM7925constructorimpl;
                        aVar = new a(animatable2, fMax, z, progress, null);
                        progress = progress;
                        composerStartRestartGroup.updateRememberedValue(aVar);
                    } else {
                        f2 = f;
                        aVar = objRememberedValue42;
                        f3 = fM7925constructorimpl;
                        animatable2 = animatable;
                        i4 = 0;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    EffectsKt.LaunchedEffect(progress, boolValueOf2, (Function2) aVar, composerStartRestartGroup, ((i72 >> 3) & 14) | ((i72 << 3) & 112));
                    Modifier modifierM1206height3ABfNKs2 = SizeKt.m1206height3ABfNKs(modifier42, Dp.m7925constructorimpl(f2));
                    composerStartRestartGroup.startReplaceableGroup(-1652659568);
                    j2 = j32;
                    zChanged2 = composerStartRestartGroup.changed(animatable2) | composerStartRestartGroup.changed(f3) | composerStartRestartGroup.changed(j2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return v.a(animatable2, f3, j2, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    BoxKt.Box(DrawModifierKt.drawBehind(modifierM1206height3ABfNKs2, (Function1) objRememberedValue3), composerStartRestartGroup, i4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier42;
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return v.a(z, progress, modifier3, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i & 3072) != 0) {
        }
        if ((i3 & 1171) != 1170) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i5 != 0) {
                }
                if ((i2 & 8) != 0) {
                }
                int i722 = i3;
                Modifier modifier422 = modifier2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                f = 4;
                fM7925constructorimpl = Dp.m7925constructorimpl(f);
                Object[] objArr22 = new Object[0];
                composerStartRestartGroup.startReplaceableGroup(-1652684781);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                }
                composerStartRestartGroup.endReplaceableGroup();
                long j322 = jM2259getPrimary0d7_KjU;
                MutableState mutableState22 = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr22, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                fMax = Math.max(c(progress), a((MutableState<Float>) mutableState22));
                composerStartRestartGroup.startReplaceableGroup(-1652680550);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                }
                animatable = (Animatable) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                a((MutableState<Float>) mutableState22, ((Number) animatable.getValue()).floatValue());
                Boolean boolValueOf22 = Boolean.valueOf(z);
                composerStartRestartGroup.startReplaceableGroup(-1652675684);
                zChanged = composerStartRestartGroup.changed(animatable) | composerStartRestartGroup.changed(fMax) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(progress);
                Object objRememberedValue422 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final void a(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final MutableState a() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
    }

    public static final Unit a(Animatable animatable, float f, long j, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        DrawScope.m5751drawRoundRectuAw5IA$default(drawBehind, j, 0L, androidx.compose.ui.geometry.SizeKt.Size(((Number) animatable.getValue()).floatValue() * Size.m5001getWidthimpl(drawBehind.mo5755getSizeNHjbRc()), Size.m4998getHeightimpl(drawBehind.mo5755getSizeNHjbRc())), CornerRadiusKt.CornerRadius(f, f), null, 0.0f, null, 0, 242, null);
        return Unit.INSTANCE;
    }

    public static final void a(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1397199635);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1397199635, i, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.Preview (VastProgressBar.kt:120)");
            }
            MaterialThemeKt.MaterialTheme(null, null, null, f.f9640a.a(), composerStartRestartGroup, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return v.a(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float a(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }
}
