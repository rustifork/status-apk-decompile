package com.reactnativeavoidsoftinput;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.annotations.ReactModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvoidSoftInputModule.kt */
/* JADX INFO: loaded from: classes14.dex */
@ReactModule(name = "AvoidSoftInput")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\tH\u0016J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0014H\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016J\b\u0010#\u001a\u00020\u000bH\u0016J\b\u0010$\u001a\u00020\u000bH\u0016J\b\u0010%\u001a\u00020\u000bH\u0016J\b\u0010&\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/reactnativeavoidsoftinput/AvoidSoftInputModule;", "Lcom/reactnativeavoidsoftinput/NativeAvoidSoftInputModuleSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "moduleImpl", "Lcom/reactnativeavoidsoftinput/AvoidSoftInputModuleImpl;", "getName", "", "initialize", "", "invalidate", "setShouldMimicIOSBehavior", "shouldMimic", "", "setEnabled", "isEnabled", "setAvoidOffset", "avoidOffset", "", "setEasing", "easing", "setHideAnimationDelay", "delay", "(Ljava/lang/Double;)V", "setHideAnimationDuration", TypedValues.TransitionType.S_DURATION, "setShowAnimationDelay", "setShowAnimationDuration", "addListener", "eventName", "removeListeners", "count", "setAdjustNothing", "setAdjustPan", "setAdjustResize", "setAdjustUnspecified", "setDefaultAppSoftInputMode", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvoidSoftInputModule extends NativeAvoidSoftInputModuleSpec {
    private AvoidSoftInputModuleImpl moduleImpl;

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void addListener(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void removeListeners(double count) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvoidSoftInputModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.moduleImpl = new AvoidSoftInputModuleImpl(reactContext);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AvoidSoftInput";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        this.moduleImpl.onInitialize();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.moduleImpl.onInvalidate();
        super.invalidate();
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setShouldMimicIOSBehavior(boolean shouldMimic) {
        this.moduleImpl.setShouldMimicIOSBehavior(shouldMimic);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setEnabled(boolean isEnabled) {
        this.moduleImpl.setEnabled(isEnabled);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setAvoidOffset(double avoidOffset) {
        this.moduleImpl.setAvoidOffset((float) avoidOffset);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setEasing(String easing) {
        Intrinsics.checkNotNullParameter(easing, "easing");
        this.moduleImpl.setEasing(easing);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setHideAnimationDelay(Double delay) {
        this.moduleImpl.setHideAnimationDelay(delay != null ? Integer.valueOf((int) delay.doubleValue()) : null);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setHideAnimationDuration(Double duration) {
        this.moduleImpl.setHideAnimationDuration(duration != null ? Integer.valueOf((int) duration.doubleValue()) : null);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setShowAnimationDelay(Double delay) {
        this.moduleImpl.setShowAnimationDelay(delay != null ? Integer.valueOf((int) delay.doubleValue()) : null);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setShowAnimationDuration(Double duration) {
        this.moduleImpl.setShowAnimationDuration(duration != null ? Integer.valueOf((int) duration.doubleValue()) : null);
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setAdjustNothing() {
        this.moduleImpl.setAdjustNothing();
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setAdjustPan() {
        this.moduleImpl.setAdjustPan();
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setAdjustResize() {
        this.moduleImpl.setAdjustResize();
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setAdjustUnspecified() {
        this.moduleImpl.setAdjustUnspecified();
    }

    @Override // com.reactnativeavoidsoftinput.NativeAvoidSoftInputModuleSpec
    public void setDefaultAppSoftInputMode() {
        this.moduleImpl.setDefaultAppSoftInputMode();
    }
}
