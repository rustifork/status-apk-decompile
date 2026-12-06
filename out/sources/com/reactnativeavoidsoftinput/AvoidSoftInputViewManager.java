package com.reactnativeavoidsoftinput;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import com.reactnativeavoidsoftinput.events.AvoidSoftInputAppliedOffsetChangedEvent;
import com.reactnativeavoidsoftinput.events.AvoidSoftInputHeightChangedEvent;
import com.reactnativeavoidsoftinput.events.AvoidSoftInputHiddenEvent;
import com.reactnativeavoidsoftinput.events.AvoidSoftInputShownEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvoidSoftInputViewManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@ReactModule(name = AvoidSoftInputView.NAME)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0014J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fH\u0014J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0017J\u001a\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017J\u0018\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH\u0017J\u0018\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001dH\u0017J\u0018\u0010 \u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u0010!\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001dH\u0017J\u0014\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020$0#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/reactnativeavoidsoftinput/AvoidSoftInputViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "Lcom/facebook/react/viewmanagers/AvoidSoftInputViewManagerInterface;", "Lcom/reactnativeavoidsoftinput/AvoidSoftInputView;", "<init>", "()V", "delegate", "Lcom/reactnativeavoidsoftinput/AvoidSoftInputViewManagerDelegate;", "getName", "", "getDelegate", "createViewInstance", "context", "Lcom/facebook/react/uimanager/ThemedReactContext;", "prepareToRecycleView", "Lcom/facebook/react/views/view/ReactViewGroup;", "reactContext", "view", "setAvoidOffset", "", "avoidOffset", "", "setEasing", "easing", "setEnabled", "enabled", "", "setHideAnimationDelay", "delay", "", "setHideAnimationDuration", TypedValues.TransitionType.S_DURATION, "setShowAnimationDelay", "setShowAnimationDuration", "getExportedCustomDirectEventTypeConstants", "", "", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvoidSoftInputViewManager extends ReactViewManager implements AvoidSoftInputViewManagerInterface<AvoidSoftInputView> {
    private final AvoidSoftInputViewManagerDelegate delegate = new AvoidSoftInputViewManagerDelegate(this);

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return AvoidSoftInputView.NAME;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public AvoidSoftInputViewManagerDelegate getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public AvoidSoftInputView createViewInstance(ThemedReactContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AvoidSoftInputView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ReactViewGroup prepareToRecycleView(ThemedReactContext reactContext, ReactViewGroup view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        ((AvoidSoftInputView) view).cleanup();
        super.prepareToRecycleView(reactContext, view);
        return view;
    }

    @Override // com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface
    @ReactProp(name = "avoidOffset")
    public void setAvoidOffset(AvoidSoftInputView view, float avoidOffset) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAvoidOffset(avoidOffset);
    }

    @Override // com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface
    @ReactProp(name = "easing")
    public void setEasing(AvoidSoftInputView view, String easing) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setEasing(easing);
    }

    @Override // com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface
    @ReactProp(defaultBoolean = true, name = "enabled")
    public void setEnabled(AvoidSoftInputView view, boolean enabled) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setIsEnabled(enabled);
    }

    @Override // com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface
    @ReactProp(name = "hideAnimationDelay")
    public void setHideAnimationDelay(AvoidSoftInputView view, int delay) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setHideAnimationDelay(Integer.valueOf(delay));
    }

    @Override // com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface
    @ReactProp(name = "hideAnimationDuration")
    public void setHideAnimationDuration(AvoidSoftInputView view, int duration) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setHideAnimationDuration(Integer.valueOf(duration));
    }

    @Override // com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface
    @ReactProp(name = "showAnimationDelay")
    public void setShowAnimationDelay(AvoidSoftInputView view, int delay) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setShowAnimationDelay(Integer.valueOf(delay));
    }

    @Override // com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface
    @ReactProp(name = "showAnimationDuration")
    public void setShowAnimationDuration(AvoidSoftInputView view, int duration) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setShowAnimationDuration(Integer.valueOf(duration));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapsKt.hashMapOf(TuplesKt.to(AvoidSoftInputAppliedOffsetChangedEvent.NAME, MapsKt.hashMapOf(TuplesKt.to("registrationName", AvoidSoftInputView.ON_SOFT_INPUT_APPLIED_OFFSET_CHANGE))), TuplesKt.to(AvoidSoftInputHeightChangedEvent.NAME, MapsKt.hashMapOf(TuplesKt.to("registrationName", AvoidSoftInputView.ON_SOFT_INPUT_HEIGHT_CHANGE))), TuplesKt.to(AvoidSoftInputHiddenEvent.NAME, MapsKt.hashMapOf(TuplesKt.to("registrationName", AvoidSoftInputView.ON_SOFT_INPUT_HIDDEN))), TuplesKt.to(AvoidSoftInputShownEvent.NAME, MapsKt.hashMapOf(TuplesKt.to("registrationName", AvoidSoftInputView.ON_SOFT_INPUT_SHOWN))));
    }
}
