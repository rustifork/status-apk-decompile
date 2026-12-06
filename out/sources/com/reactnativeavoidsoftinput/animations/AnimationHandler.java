package com.reactnativeavoidsoftinput.animations;

import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.reactnativeavoidsoftinput.AvoidSoftInputModuleImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AnimationHandler.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&J.\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&J(\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH&J(\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH&J&\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&J.\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH&J\u0017\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010 J\u0017\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010 J-\u0010#\u001a\u00020\u00032#\u0010$\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u0003\u0018\u00010%H&J\u0017\u0010(\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010 J\u0017\u0010)\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010 J\b\u0010*\u001a\u00020\u0003H&¨\u0006+"}, d2 = {"Lcom/reactnativeavoidsoftinput/animations/AnimationHandler;", "", "decreaseOffsetInRootView", "", "from", "", "to", "rootView", "Landroid/view/View;", "increaseOffsetInRootView", "removeOffsetInRootView", "onOffsetAnimationEnd", "Lkotlin/Function0;", "addOffsetInRootView", "focusedView", "decreaseOffsetInScrollView", "scrollView", "Landroid/widget/ScrollView;", "increaseOffsetInScrollView", "currentFocusedView", "removeOffsetInScrollView", "initialScrollValue", "addOffsetInScrollView", AvoidSoftInputModuleImpl.SOFT_INPUT_HEIGHT_KEY, "setAvoidOffset", "offset", "", "setEasing", "easing", "", "setHideAnimationDelay", "delay", "(Ljava/lang/Integer;)V", "setHideAnimationDuration", TypedValues.TransitionType.S_DURATION, "setOnOffsetChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "setShowAnimationDelay", "setShowAnimationDuration", "clearOffsets", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AnimationHandler {
    void addOffsetInRootView(int to, View rootView, View focusedView, Function0<Unit> onOffsetAnimationEnd);

    void addOffsetInScrollView(int softInputHeight, ScrollView scrollView, View currentFocusedView, Function0<Unit> onOffsetAnimationEnd);

    void clearOffsets();

    void decreaseOffsetInRootView(int from, int to, View rootView);

    void decreaseOffsetInScrollView(int from, int to, ScrollView scrollView, View focusedView);

    void increaseOffsetInRootView(int from, int to, View rootView);

    void increaseOffsetInScrollView(int from, int to, ScrollView scrollView, View currentFocusedView);

    void removeOffsetInRootView(View rootView, Function0<Unit> onOffsetAnimationEnd);

    void removeOffsetInScrollView(ScrollView scrollView, int initialScrollValue, Function0<Unit> onOffsetAnimationEnd);

    void setAvoidOffset(float offset);

    void setEasing(String easing);

    void setHideAnimationDelay(Integer delay);

    void setHideAnimationDuration(Integer duration);

    void setOnOffsetChangedListener(Function1<? super Integer, Unit> listener);

    void setShowAnimationDelay(Integer delay);

    void setShowAnimationDuration(Integer duration);
}
