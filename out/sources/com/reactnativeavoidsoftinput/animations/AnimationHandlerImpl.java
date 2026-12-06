package com.reactnativeavoidsoftinput.animations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.PixelUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.reactnativeavoidsoftinput.AvoidSoftInputModuleImpl;
import com.reactnativeavoidsoftinput.AvoidSoftInputUtilsKt;
import com.reactnativeavoidsoftinput.animations.AnimationInterpolator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationHandlerImpl.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 L2\u00020\u0001:\u0002KLB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0005H\u0002J \u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020!H\u0002J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u0005H\u0002J(\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.H\u0002J \u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0016J \u00102\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0016J\u001e\u00103\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001a05H\u0016J.\u00106\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\u0006\u00107\u001a\u00020!2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001a05H\u0016J(\u00108\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&2\u0006\u00107\u001a\u00020!H\u0016J(\u00109\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020!H\u0016J&\u0010:\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010;\u001a\u00020\u000f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001a05H\u0016J.\u0010<\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020!2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001a05H\u0016J\u0010\u0010=\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0005H\u0016J\u0012\u0010>\u001a\u00020\u001a2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0017\u0010A\u001a\u00020\u001a2\b\u0010B\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010CJ\u0017\u0010D\u001a\u00020\u001a2\b\u0010E\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010CJ-\u0010F\u001a\u00020\u001a2#\u0010G\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0016H\u0016J\u0017\u0010H\u001a\u00020\u001a2\b\u0010B\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010CJ\u0017\u0010I\u001a\u00020\u001a2\b\u0010E\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010CJ\b\u0010J\u001a\u00020\u001aH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/reactnativeavoidsoftinput/animations/AnimationHandlerImpl;", "Lcom/reactnativeavoidsoftinput/animations/AnimationHandler;", "<init>", "()V", "avoidOffset", "", "animationInterpolator", "Lcom/reactnativeavoidsoftinput/animations/AnimationInterpolator;", "bottomOffset", "hideAnimationDelay", "", "hideAnimationDuration", "hideValueAnimator", "Landroid/animation/ValueAnimator;", "initialScrollViewBottomPadding", "", "isHideAnimationCancelled", "", "isHideAnimationRunning", "isShowAnimationCancelled", "isShowAnimationRunning", "onOffsetChangedListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "offset", "", "showAnimationDelay", "showAnimationDuration", "showValueAnimator", "onOffsetChanged", "onRootViewAnimationUpdate", "rootView", "Landroid/view/View;", "animatedOffset", "getScrollToOffset", AvoidSoftInputModuleImpl.SOFT_INPUT_HEIGHT_KEY, "scrollView", "Landroid/widget/ScrollView;", "currentFocusedView", "onScrollViewAnimationUpdate", "runAnimator", "isShowAnimation", "animationStart", "animationEnd", "onAnimatorEventListener", "Lcom/reactnativeavoidsoftinput/animations/AnimationHandlerImpl$OnAnimatorEventListener;", "decreaseOffsetInRootView", "from", "to", "increaseOffsetInRootView", "removeOffsetInRootView", "onOffsetAnimationEnd", "Lkotlin/Function0;", "addOffsetInRootView", "focusedView", "decreaseOffsetInScrollView", "increaseOffsetInScrollView", "removeOffsetInScrollView", "initialScrollValue", "addOffsetInScrollView", "setAvoidOffset", "setEasing", "easing", "", "setHideAnimationDelay", "delay", "(Ljava/lang/Integer;)V", "setHideAnimationDuration", TypedValues.TransitionType.S_DURATION, "setOnOffsetChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setShowAnimationDelay", "setShowAnimationDuration", "clearOffsets", "OnAnimatorEventListener", "Companion", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnimationHandlerImpl implements AnimationHandler {
    private static final long DECREASE_PADDING_DURATION_IN_MS = 220;
    private static final long INCREASE_PADDING_DURATION_IN_MS = 660;
    private float avoidOffset;
    private float bottomOffset;
    private long hideAnimationDelay;
    private ValueAnimator hideValueAnimator;
    private int initialScrollViewBottomPadding;
    private boolean isHideAnimationCancelled;
    private boolean isHideAnimationRunning;
    private boolean isShowAnimationCancelled;
    private boolean isShowAnimationRunning;
    private Function1<? super Integer, Unit> onOffsetChangedListener;
    private long showAnimationDelay;
    private ValueAnimator showValueAnimator;
    private AnimationInterpolator animationInterpolator = new AnimationInterpolator();
    private long hideAnimationDuration = DECREASE_PADDING_DURATION_IN_MS;
    private long showAnimationDuration = INCREASE_PADDING_DURATION_IN_MS;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AnimationHandlerImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\bb\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/reactnativeavoidsoftinput/animations/AnimationHandlerImpl$OnAnimatorEventListener;", "", "onBeforeStart", "", "onCancel", "onEnd", "onUpdate", "animatedValue", "", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    interface OnAnimatorEventListener {

        /* JADX INFO: compiled from: AnimationHandlerImpl.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onBeforeStart(OnAnimatorEventListener onAnimatorEventListener) {
            }

            public static void onCancel(OnAnimatorEventListener onAnimatorEventListener) {
            }

            public static void onEnd(OnAnimatorEventListener onAnimatorEventListener) {
            }

            public static void onUpdate(OnAnimatorEventListener onAnimatorEventListener, float f) {
            }
        }

        void onBeforeStart();

        void onCancel();

        void onEnd();

        void onUpdate(float animatedValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOffsetChanged(int offset) {
        Function1<? super Integer, Unit> function1 = this.onOffsetChangedListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(offset));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRootViewAnimationUpdate(View rootView, float animatedOffset) {
        onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) animatedOffset));
        rootView.setTranslationY(-animatedOffset);
    }

    private final int getScrollToOffset(int softInputHeight, ScrollView scrollView, View currentFocusedView) {
        int[] iArr = new int[2];
        scrollView.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        currentFocusedView.getLocationOnScreen(iArr2);
        return Math.min(Math.max(softInputHeight - AvoidSoftInputUtilsKt.getViewDistanceToBottomEdge(currentFocusedView), 0), Math.max(iArr2[1] - iArr[1], 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onScrollViewAnimationUpdate(ScrollView scrollView, float animatedOffset) {
        int i = (int) animatedOffset;
        onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP(i));
        scrollView.setPadding(scrollView.getPaddingLeft(), scrollView.getPaddingTop(), scrollView.getPaddingRight(), this.initialScrollViewBottomPadding + i);
    }

    private final void runAnimator(final boolean isShowAnimation, final float animationStart, final float animationEnd, final OnAnimatorEventListener onAnimatorEventListener) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AnimationHandlerImpl.runAnimator$lambda$3(this.f$0, isShowAnimation, onAnimatorEventListener, animationStart, animationEnd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runAnimator$lambda$3(final AnimationHandlerImpl animationHandlerImpl, final boolean z, final OnAnimatorEventListener onAnimatorEventListener, float f, float f2) {
        animationHandlerImpl.isHideAnimationCancelled = z;
        animationHandlerImpl.isShowAnimationCancelled = !z;
        if (z) {
            ValueAnimator valueAnimator = animationHandlerImpl.hideValueAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        } else {
            ValueAnimator valueAnimator2 = animationHandlerImpl.showValueAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
        }
        onAnimatorEventListener.onBeforeStart();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(z ? animationHandlerImpl.showAnimationDuration : animationHandlerImpl.hideAnimationDuration);
        valueAnimatorOfFloat.setStartDelay(z ? animationHandlerImpl.showAnimationDelay : animationHandlerImpl.hideAnimationDelay);
        valueAnimatorOfFloat.setInterpolator(animationHandlerImpl.animationInterpolator);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl$runAnimator$1$animator$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (z) {
                    animationHandlerImpl.isShowAnimationRunning = false;
                    animationHandlerImpl.showValueAnimator = null;
                    if (animationHandlerImpl.isShowAnimationCancelled) {
                        onAnimatorEventListener.onCancel();
                        return;
                    } else {
                        onAnimatorEventListener.onEnd();
                        return;
                    }
                }
                animationHandlerImpl.isHideAnimationRunning = false;
                animationHandlerImpl.hideValueAnimator = null;
                if (animationHandlerImpl.isHideAnimationCancelled) {
                    onAnimatorEventListener.onCancel();
                } else {
                    onAnimatorEventListener.onEnd();
                }
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                AnimationHandlerImpl.runAnimator$lambda$3$lambda$2$lambda$1(onAnimatorEventListener, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.start();
        if (z) {
            animationHandlerImpl.showValueAnimator = valueAnimatorOfFloat;
        } else {
            animationHandlerImpl.hideValueAnimator = valueAnimatorOfFloat;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runAnimator$lambda$3$lambda$2$lambda$1(OnAnimatorEventListener onAnimatorEventListener, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        onAnimatorEventListener.onUpdate(((Float) animatedValue).floatValue());
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void decreaseOffsetInRootView(int from, int to, final View rootView) {
        final float f;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.isHideAnimationRunning = true;
        float f2 = to - from;
        if (this.isShowAnimationRunning) {
            f = this.bottomOffset;
        } else {
            f = f2 + this.bottomOffset;
        }
        runAnimator(false, this.bottomOffset, f, new OnAnimatorEventListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.decreaseOffsetInRootView.1
            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onBeforeStart() {
                OnAnimatorEventListener.DefaultImpls.onBeforeStart(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onCancel() {
                OnAnimatorEventListener.DefaultImpls.onCancel(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onEnd() {
                AnimationHandlerImpl.this.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) f));
                AnimationHandlerImpl.this.bottomOffset = f;
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onUpdate(float animatedValue) {
                AnimationHandlerImpl.this.onRootViewAnimationUpdate(rootView, animatedValue);
            }
        });
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void increaseOffsetInRootView(int from, int to, final View rootView) {
        final float f;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.isShowAnimationRunning = true;
        float f2 = to - from;
        if (this.isHideAnimationRunning) {
            f = this.bottomOffset;
        } else {
            f = f2 + this.bottomOffset;
        }
        runAnimator(true, this.bottomOffset, f, new OnAnimatorEventListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.increaseOffsetInRootView.1
            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onBeforeStart() {
                OnAnimatorEventListener.DefaultImpls.onBeforeStart(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onCancel() {
                OnAnimatorEventListener.DefaultImpls.onCancel(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onEnd() {
                AnimationHandlerImpl.this.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) f));
                AnimationHandlerImpl.this.bottomOffset = f;
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onUpdate(float animatedValue) {
                AnimationHandlerImpl.this.onRootViewAnimationUpdate(rootView, animatedValue);
            }
        });
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void removeOffsetInRootView(final View rootView, final Function0<Unit> onOffsetAnimationEnd) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(onOffsetAnimationEnd, "onOffsetAnimationEnd");
        this.isHideAnimationRunning = true;
        runAnimator(false, this.bottomOffset, 0.0f, new OnAnimatorEventListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.removeOffsetInRootView.1
            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onCancel() {
                OnAnimatorEventListener.DefaultImpls.onCancel(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onBeforeStart() {
                AnimationHandlerImpl animationHandlerImpl = AnimationHandlerImpl.this;
                animationHandlerImpl.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) animationHandlerImpl.bottomOffset));
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onEnd() {
                AnimationHandlerImpl.this.onOffsetChanged(0);
                AnimationHandlerImpl.this.bottomOffset = 0.0f;
                onOffsetAnimationEnd.invoke();
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onUpdate(float animatedValue) {
                AnimationHandlerImpl.this.onRootViewAnimationUpdate(rootView, animatedValue);
            }
        });
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void addOffsetInRootView(int to, final View rootView, View focusedView, final Function0<Unit> onOffsetAnimationEnd) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(focusedView, "focusedView");
        Intrinsics.checkNotNullParameter(onOffsetAnimationEnd, "onOffsetAnimationEnd");
        this.isShowAnimationRunning = true;
        float fMax = Math.max(to - AvoidSoftInputUtilsKt.getViewDistanceToBottomEdge(focusedView), 0) + this.avoidOffset;
        this.bottomOffset = fMax;
        if (fMax <= 0.0f) {
            return;
        }
        runAnimator(true, 0.0f, fMax, new OnAnimatorEventListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.addOffsetInRootView.1
            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onCancel() {
                OnAnimatorEventListener.DefaultImpls.onCancel(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onBeforeStart() {
                AnimationHandlerImpl.this.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP(0));
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onEnd() {
                AnimationHandlerImpl animationHandlerImpl = AnimationHandlerImpl.this;
                animationHandlerImpl.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) animationHandlerImpl.bottomOffset));
                onOffsetAnimationEnd.invoke();
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onUpdate(float animatedValue) {
                AnimationHandlerImpl.this.onRootViewAnimationUpdate(rootView, animatedValue);
            }
        });
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void decreaseOffsetInScrollView(int from, int to, final ScrollView scrollView, View focusedView) {
        final float f;
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(focusedView, "focusedView");
        this.isHideAnimationRunning = true;
        float f2 = to - from;
        if (this.isShowAnimationRunning) {
            f = this.bottomOffset;
        } else {
            f = f2 + this.bottomOffset;
        }
        final int scrollToOffset = getScrollToOffset(to, scrollView, focusedView);
        runAnimator(false, this.bottomOffset, f, new OnAnimatorEventListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.decreaseOffsetInScrollView.1
            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onBeforeStart() {
                OnAnimatorEventListener.DefaultImpls.onBeforeStart(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onCancel() {
                OnAnimatorEventListener.DefaultImpls.onCancel(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onEnd() {
                AnimationHandlerImpl.this.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) f));
                ScrollView scrollView2 = scrollView;
                scrollView2.smoothScrollTo(0, scrollView2.getScrollY() + scrollToOffset);
                AnimationHandlerImpl.this.bottomOffset = f;
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onUpdate(float animatedValue) {
                AnimationHandlerImpl.this.onScrollViewAnimationUpdate(scrollView, animatedValue);
            }
        });
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void increaseOffsetInScrollView(int from, int to, final ScrollView scrollView, View currentFocusedView) {
        final float f;
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(currentFocusedView, "currentFocusedView");
        this.isShowAnimationRunning = true;
        float f2 = to - from;
        if (this.isHideAnimationRunning) {
            f = this.bottomOffset;
        } else {
            f = f2 + this.bottomOffset;
        }
        final int scrollToOffset = getScrollToOffset(to, scrollView, currentFocusedView);
        runAnimator(true, this.bottomOffset, f, new OnAnimatorEventListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.increaseOffsetInScrollView.1
            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onBeforeStart() {
                OnAnimatorEventListener.DefaultImpls.onBeforeStart(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onCancel() {
                OnAnimatorEventListener.DefaultImpls.onCancel(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onEnd() {
                AnimationHandlerImpl.this.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) f));
                ScrollView scrollView2 = scrollView;
                scrollView2.smoothScrollTo(0, scrollView2.getScrollY() + scrollToOffset);
                AnimationHandlerImpl.this.bottomOffset = f;
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onUpdate(float animatedValue) {
                AnimationHandlerImpl.this.onScrollViewAnimationUpdate(scrollView, animatedValue);
            }
        });
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void removeOffsetInScrollView(final ScrollView scrollView, final int initialScrollValue, final Function0<Unit> onOffsetAnimationEnd) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(onOffsetAnimationEnd, "onOffsetAnimationEnd");
        this.isHideAnimationRunning = true;
        runAnimator(false, this.bottomOffset, 0.0f, new OnAnimatorEventListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.removeOffsetInScrollView.1
            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onBeforeStart() {
                AnimationHandlerImpl animationHandlerImpl = AnimationHandlerImpl.this;
                animationHandlerImpl.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) animationHandlerImpl.bottomOffset));
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onCancel() {
                AnimationHandlerImpl.this.onScrollViewAnimationUpdate(scrollView, 0.0f);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onEnd() {
                AnimationHandlerImpl.this.onOffsetChanged(0);
                AnimationHandlerImpl.this.initialScrollViewBottomPadding = 0;
                AnimationHandlerImpl.this.bottomOffset = 0.0f;
                scrollView.smoothScrollTo(0, initialScrollValue);
                onOffsetAnimationEnd.invoke();
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onUpdate(float animatedValue) {
                AnimationHandlerImpl.this.onScrollViewAnimationUpdate(scrollView, animatedValue);
            }
        });
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void addOffsetInScrollView(int softInputHeight, final ScrollView scrollView, View currentFocusedView, final Function0<Unit> onOffsetAnimationEnd) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(currentFocusedView, "currentFocusedView");
        Intrinsics.checkNotNullParameter(onOffsetAnimationEnd, "onOffsetAnimationEnd");
        this.isShowAnimationRunning = true;
        this.bottomOffset = Math.max(softInputHeight - AvoidSoftInputUtilsKt.getViewDistanceToBottomEdge(scrollView), 0) + this.avoidOffset;
        final int scrollToOffset = getScrollToOffset(softInputHeight, scrollView, currentFocusedView);
        float f = this.bottomOffset;
        if (f <= 0.0f) {
            return;
        }
        runAnimator(true, 0.0f, f, new OnAnimatorEventListener() { // from class: com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.addOffsetInScrollView.1
            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onCancel() {
                OnAnimatorEventListener.DefaultImpls.onCancel(this);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onBeforeStart() {
                AnimationHandlerImpl.this.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP(0));
                AnimationHandlerImpl.this.initialScrollViewBottomPadding = scrollView.getPaddingBottom();
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onEnd() {
                AnimationHandlerImpl animationHandlerImpl = AnimationHandlerImpl.this;
                animationHandlerImpl.onOffsetChanged(AvoidSoftInputUtilsKt.convertFromPixelToDIP((int) animationHandlerImpl.bottomOffset));
                onOffsetAnimationEnd.invoke();
                ScrollView scrollView2 = scrollView;
                scrollView2.smoothScrollTo(0, scrollView2.getScrollY() + scrollToOffset);
            }

            @Override // com.reactnativeavoidsoftinput.animations.AnimationHandlerImpl.OnAnimatorEventListener
            public void onUpdate(float animatedValue) {
                AnimationHandlerImpl.this.onScrollViewAnimationUpdate(scrollView, animatedValue);
            }
        });
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void setAvoidOffset(float offset) {
        this.avoidOffset = PixelUtil.toPixelFromDIP(offset);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setEasing(String easing) {
        AnimationInterpolator.Companion.MODE mode;
        AnimationInterpolator animationInterpolator = this.animationInterpolator;
        if (easing != null) {
            int iHashCode = easing.hashCode();
            if (iHashCode != -1965087616) {
                if (iHashCode != -1310316109) {
                    if (iHashCode == 1330629787 && easing.equals("easeInOut")) {
                        mode = AnimationInterpolator.Companion.MODE.EASE_IN_OUT;
                    }
                } else if (easing.equals("easeIn")) {
                    mode = AnimationInterpolator.Companion.MODE.EASE_IN;
                }
            } else if (easing.equals("easeOut")) {
                mode = AnimationInterpolator.Companion.MODE.EASE_OUT;
            }
        } else {
            mode = AnimationInterpolator.Companion.MODE.LINEAR;
        }
        animationInterpolator.setMode(mode);
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void setHideAnimationDelay(Integer delay) {
        this.hideAnimationDelay = delay != null ? delay.intValue() : 0L;
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void setHideAnimationDuration(Integer duration) {
        this.hideAnimationDuration = duration != null ? duration.intValue() : DECREASE_PADDING_DURATION_IN_MS;
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void setOnOffsetChangedListener(Function1<? super Integer, Unit> listener) {
        this.onOffsetChangedListener = listener;
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void setShowAnimationDelay(Integer delay) {
        this.showAnimationDelay = delay != null ? delay.intValue() : 0L;
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void setShowAnimationDuration(Integer duration) {
        this.showAnimationDuration = duration != null ? duration.intValue() : INCREASE_PADDING_DURATION_IN_MS;
    }

    @Override // com.reactnativeavoidsoftinput.animations.AnimationHandler
    public void clearOffsets() {
        this.bottomOffset = 0.0f;
        this.initialScrollViewBottomPadding = 0;
    }
}
