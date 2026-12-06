package com.reactnativeavoidsoftinput;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.internal.NativeProtocol;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.reactnativeavoidsoftinput.listeners.SoftInputListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvoidSoftInputModuleImpl.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0015\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001eJ\u0015\u0010!\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001eJ\u0015\u0010\"\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001eJ\u0006\u0010#\u001a\u00020\u000fJ\u0006\u0010$\u001a\u00020\u000fJ\u0006\u0010%\u001a\u00020\u000fJ\u0006\u0010&\u001a\u00020\u000fJ\u0006\u0010'\u001a\u00020\u000fJ\u0010\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\bH\u0002J\u0018\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0016J\u0018\u0010-\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0016J \u0010.\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0013H\u0016J\u001a\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u001b2\b\u00102\u001a\u0004\u0018\u000103H\u0002J\u0010\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\bH\u0002J\u0010\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\bH\u0002J\u0010\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\bH\u0002J\u0010\u00109\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\bH\u0002J\b\u0010:\u001a\u00020\u000fH\u0016J\b\u0010;\u001a\u00020\u000fH\u0016J\b\u0010<\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006>"}, d2 = {"Lcom/reactnativeavoidsoftinput/AvoidSoftInputModuleImpl;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/reactnativeavoidsoftinput/listeners/SoftInputListener;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "defaultSoftInputMode", "", "managerInstance", "Lcom/reactnativeavoidsoftinput/AvoidSoftInputManager;", "manager", "getManager", "()Lcom/reactnativeavoidsoftinput/AvoidSoftInputManager;", "onInitialize", "", "onInvalidate", "setShouldMimicIOSBehavior", "shouldMimic", "", "setEnabled", "isEnabled", "setAvoidOffset", "avoidOffset", "", "setEasing", "easing", "", "setHideAnimationDelay", "delay", "(Ljava/lang/Integer;)V", "setHideAnimationDuration", TypedValues.TransitionType.S_DURATION, "setShowAnimationDelay", "setShowAnimationDuration", "setAdjustNothing", "setAdjustPan", "setAdjustResize", "setAdjustUnspecified", "setDefaultAppSoftInputMode", "setSoftInputMode", "mode", AvoidSoftInputView.ON_SOFT_INPUT_SHOWN, "from", "to", AvoidSoftInputView.ON_SOFT_INPUT_HIDDEN, AvoidSoftInputView.ON_SOFT_INPUT_HEIGHT_CHANGE, "isOrientationChanged", "sendEvent", "eventName", NativeProtocol.WEB_DIALOG_PARAMS, "Lcom/facebook/react/bridge/WritableMap;", "sendAppliedOffsetChangedEvent", "offset", "sendHeightChangedEvent", "height", "sendHiddenEvent", "sendShownEvent", "onHostResume", "onHostPause", "onHostDestroy", "Companion", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvoidSoftInputModuleImpl implements LifecycleEventListener, SoftInputListener {
    public static final String NAME = "AvoidSoftInput";
    public static final String SOFT_INPUT_APPLIED_OFFSET_CHANGED = "softInputAppliedOffsetChanged";
    public static final String SOFT_INPUT_APPLIED_OFFSET_KEY = "appliedOffset";
    public static final String SOFT_INPUT_HEIGHT_CHANGED = "softInputHeightChanged";
    public static final String SOFT_INPUT_HEIGHT_KEY = "softInputHeight";
    public static final String SOFT_INPUT_HIDDEN = "softInputHidden";
    public static final String SOFT_INPUT_SHOWN = "softInputShown";
    private int defaultSoftInputMode;
    private AvoidSoftInputManager managerInstance;
    private final ReactApplicationContext reactContext;

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    public AvoidSoftInputModuleImpl(ReactApplicationContext reactContext) {
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        Activity currentActivity = reactContext.getCurrentActivity();
        this.defaultSoftInputMode = (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? 0 : attributes.softInputMode;
    }

    private final AvoidSoftInputManager getManager() {
        synchronized (this) {
            AvoidSoftInputManager avoidSoftInputManager = this.managerInstance;
            if (avoidSoftInputManager != null) {
                return avoidSoftInputManager;
            }
            AvoidSoftInputManager avoidSoftInputManager2 = new AvoidSoftInputManager(this.reactContext);
            avoidSoftInputManager2.setIsEnabled(false);
            avoidSoftInputManager2.setRootView((View) AvoidSoftInputUtilsKt.getReactRootView(this.reactContext));
            avoidSoftInputManager2.setOnOffsetChangedListener(new Function1() { // from class: com.reactnativeavoidsoftinput.AvoidSoftInputModuleImpl$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AvoidSoftInputModuleImpl._get_manager_$lambda$2$lambda$1$lambda$0(this.f$0, ((Integer) obj).intValue());
                }
            });
            avoidSoftInputManager2.setOnSoftInputEventsListener(this);
            this.managerInstance = avoidSoftInputManager2;
            return avoidSoftInputManager2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_manager_$lambda$2$lambda$1$lambda$0(AvoidSoftInputModuleImpl avoidSoftInputModuleImpl, int i) {
        avoidSoftInputModuleImpl.sendAppliedOffsetChangedEvent(i);
        return Unit.INSTANCE;
    }

    public final void onInitialize() {
        Window window;
        WindowManager.LayoutParams attributes;
        Activity currentActivity = this.reactContext.getCurrentActivity();
        this.defaultSoftInputMode = (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? 0 : attributes.softInputMode;
        this.reactContext.addLifecycleEventListener(this);
    }

    public final void onInvalidate() {
        if (this.managerInstance != null) {
            getManager().cleanupHandlers();
            this.managerInstance = null;
        }
    }

    public final void setShouldMimicIOSBehavior(boolean shouldMimic) {
        getManager().setShouldMimicIOSBehavior(shouldMimic);
    }

    public final void setEnabled(boolean isEnabled) {
        getManager().setIsEnabled(isEnabled);
    }

    public final void setAvoidOffset(float avoidOffset) {
        getManager().setAvoidOffset(avoidOffset);
    }

    public final void setEasing(String easing) {
        Intrinsics.checkNotNullParameter(easing, "easing");
        getManager().setEasing(easing);
    }

    public final void setHideAnimationDelay(Integer delay) {
        getManager().setHideAnimationDelay(delay);
    }

    public final void setHideAnimationDuration(Integer duration) {
        getManager().setHideAnimationDuration(duration);
    }

    public final void setShowAnimationDelay(Integer delay) {
        getManager().setShowAnimationDelay(delay);
    }

    public final void setShowAnimationDuration(Integer duration) {
        getManager().setShowAnimationDuration(duration);
    }

    public final void setAdjustNothing() {
        setSoftInputMode(48);
    }

    public final void setAdjustPan() {
        setSoftInputMode(32);
    }

    public final void setAdjustResize() {
        setSoftInputMode(16);
    }

    public final void setAdjustUnspecified() {
        setSoftInputMode(0);
    }

    public final void setDefaultAppSoftInputMode() {
        setSoftInputMode(this.defaultSoftInputMode);
    }

    private final void setSoftInputMode(final int mode) {
        final Activity currentActivity = this.reactContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.reactnativeavoidsoftinput.AvoidSoftInputModuleImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AvoidSoftInputModuleImpl.setSoftInputMode$lambda$3(currentActivity, mode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSoftInputMode$lambda$3(Activity activity, int i) {
        activity.getWindow().setSoftInputMode(i);
    }

    @Override // com.reactnativeavoidsoftinput.listeners.SoftInputListener
    public void onSoftInputShown(int from, int to) {
        sendShownEvent(AvoidSoftInputUtilsKt.convertFromPixelToDIP(to));
    }

    @Override // com.reactnativeavoidsoftinput.listeners.SoftInputListener
    public void onSoftInputHidden(int from, int to) {
        sendHiddenEvent(AvoidSoftInputUtilsKt.convertFromPixelToDIP(0));
    }

    @Override // com.reactnativeavoidsoftinput.listeners.SoftInputListener
    public void onSoftInputHeightChange(int from, int to, boolean isOrientationChanged) {
        sendHeightChangedEvent(AvoidSoftInputUtilsKt.convertFromPixelToDIP(to));
    }

    private final void sendEvent(String eventName, WritableMap params) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, params);
    }

    private final void sendAppliedOffsetChangedEvent(int offset) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(SOFT_INPUT_APPLIED_OFFSET_KEY, offset);
        Unit unit = Unit.INSTANCE;
        sendEvent(SOFT_INPUT_APPLIED_OFFSET_CHANGED, writableMapCreateMap);
    }

    private final void sendHeightChangedEvent(int height) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(SOFT_INPUT_HEIGHT_KEY, height);
        Unit unit = Unit.INSTANCE;
        sendEvent(SOFT_INPUT_HEIGHT_CHANGED, writableMapCreateMap);
    }

    private final void sendHiddenEvent(int height) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(SOFT_INPUT_HEIGHT_KEY, height);
        Unit unit = Unit.INSTANCE;
        sendEvent(SOFT_INPUT_HIDDEN, writableMapCreateMap);
    }

    private final void sendShownEvent(int height) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(SOFT_INPUT_HEIGHT_KEY, height);
        Unit unit = Unit.INSTANCE;
        sendEvent(SOFT_INPUT_SHOWN, writableMapCreateMap);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        getManager().initializeHandlers();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        onInvalidate();
    }
}
