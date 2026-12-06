package com.reactnativeavoidsoftinput.animations;

import android.animation.TimeInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationInterpolator.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/reactnativeavoidsoftinput/animations/AnimationInterpolator;", "Landroid/animation/TimeInterpolator;", "<init>", "()V", "linearInterpolator", "Landroid/view/animation/LinearInterpolator;", "pathInterpolator", "Landroid/view/animation/PathInterpolator;", "mode", "Lcom/reactnativeavoidsoftinput/animations/AnimationInterpolator$Companion$MODE;", "getMode", "()Lcom/reactnativeavoidsoftinput/animations/AnimationInterpolator$Companion$MODE;", "setMode", "(Lcom/reactnativeavoidsoftinput/animations/AnimationInterpolator$Companion$MODE;)V", "getInterpolation", "", "input", "Companion", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnimationInterpolator implements TimeInterpolator {
    private final LinearInterpolator linearInterpolator = new LinearInterpolator();
    private final PathInterpolator pathInterpolator = new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f);
    private Companion.MODE mode = Companion.MODE.LINEAR;

    /* JADX INFO: compiled from: AnimationInterpolator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Companion.MODE.values().length];
            try {
                iArr[Companion.MODE.EASE_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Companion.MODE.EASE_IN_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Companion.MODE.EASE_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Companion.MODE getMode() {
        return this.mode;
    }

    public final void setMode(Companion.MODE mode) {
        Intrinsics.checkNotNullParameter(mode, "<set-?>");
        this.mode = mode;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float input) {
        float f;
        float interpolation;
        int i = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
        if (i == 1) {
            return this.pathInterpolator.getInterpolation(input);
        }
        if (i != 2) {
            if (i == 3) {
                f = 1;
                interpolation = this.pathInterpolator.getInterpolation(f - input);
            } else {
                return this.linearInterpolator.getInterpolation(input);
            }
        } else {
            if (input < 0.5d) {
                float f2 = 2;
                return this.pathInterpolator.getInterpolation(input * f2) / f2;
            }
            f = 1;
            float f3 = 2;
            interpolation = this.pathInterpolator.getInterpolation((f - input) * f3) / f3;
        }
        return f - interpolation;
    }
}
