package com.reactnativeavoidsoftinput;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactViewGroup;
import com.reactnativeavoidsoftinput.events.AvoidSoftInputAppliedOffsetChangedEvent;
import com.reactnativeavoidsoftinput.events.AvoidSoftInputHeightChangedEvent;
import com.reactnativeavoidsoftinput.events.AvoidSoftInputHiddenEvent;
import com.reactnativeavoidsoftinput.events.AvoidSoftInputShownEvent;
import com.reactnativeavoidsoftinput.listeners.SoftInputListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvoidSoftInputView.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0015\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\u001eJ\u0015\u0010!\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\u001eJ\u0015\u0010\"\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\u001eJ\u0018\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001dH\u0016J\u0018\u0010&\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001dH\u0016J \u0010'\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001aH\u0016J\u0010\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u001dH\u0002J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u001dH\u0002J\u0010\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u001dH\u0002J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u001dH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u00060"}, d2 = {"Lcom/reactnativeavoidsoftinput/AvoidSoftInputView;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Lcom/reactnativeavoidsoftinput/listeners/SoftInputListener;", "reactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "<init>", "(Lcom/facebook/react/uimanager/ThemedReactContext;)V", "managerInstance", "Lcom/reactnativeavoidsoftinput/AvoidSoftInputManager;", "manager", "getManager", "()Lcom/reactnativeavoidsoftinput/AvoidSoftInputManager;", "getEventDispatcher", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "onAttachedToWindow", "", "onDetachedFromWindow", "cleanup", "setAvoidOffset", "avoidOffset", "", "setEasing", "easing", "", "setIsEnabled", "enabled", "", "setHideAnimationDelay", "delay", "", "(Ljava/lang/Integer;)V", "setHideAnimationDuration", TypedValues.TransitionType.S_DURATION, "setShowAnimationDelay", "setShowAnimationDuration", AvoidSoftInputView.ON_SOFT_INPUT_SHOWN, "from", "to", AvoidSoftInputView.ON_SOFT_INPUT_HIDDEN, AvoidSoftInputView.ON_SOFT_INPUT_HEIGHT_CHANGE, "isOrientationChanged", "sendAppliedOffsetChangedEvent", "offset", "sendHeightChangedEvent", "height", "sendHiddenEvent", "sendShownEvent", "Companion", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvoidSoftInputView extends ReactViewGroup implements SoftInputListener {
    public static final String NAME = "AvoidSoftInputView";
    public static final String ON_SOFT_INPUT_APPLIED_OFFSET_CHANGE = "onSoftInputAppliedOffsetChange";
    public static final String ON_SOFT_INPUT_HEIGHT_CHANGE = "onSoftInputHeightChange";
    public static final String ON_SOFT_INPUT_HIDDEN = "onSoftInputHidden";
    public static final String ON_SOFT_INPUT_SHOWN = "onSoftInputShown";
    private AvoidSoftInputManager managerInstance;
    private final ThemedReactContext reactContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvoidSoftInputView(ThemedReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
    }

    private final AvoidSoftInputManager getManager() {
        synchronized (this) {
            AvoidSoftInputManager avoidSoftInputManager = this.managerInstance;
            if (avoidSoftInputManager != null) {
                return avoidSoftInputManager;
            }
            AvoidSoftInputManager avoidSoftInputManager2 = new AvoidSoftInputManager(this.reactContext.getReactApplicationContext());
            avoidSoftInputManager2.setIsEnabled(true);
            avoidSoftInputManager2.setRootView(this);
            avoidSoftInputManager2.setOnOffsetChangedListener(new Function1() { // from class: com.reactnativeavoidsoftinput.AvoidSoftInputView$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AvoidSoftInputView._get_manager_$lambda$2$lambda$1$lambda$0(this.f$0, ((Integer) obj).intValue());
                }
            });
            avoidSoftInputManager2.setOnSoftInputEventsListener(this);
            this.managerInstance = avoidSoftInputManager2;
            return avoidSoftInputManager2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_manager_$lambda$2$lambda$1$lambda$0(AvoidSoftInputView avoidSoftInputView, int i) {
        avoidSoftInputView.sendAppliedOffsetChangedEvent(i);
        return Unit.INSTANCE;
    }

    private final EventDispatcher getEventDispatcher() {
        return AvoidSoftInputUtilsKt.getEventDispatcher(this.reactContext, this);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getManager().initializeHandlers();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cleanup();
    }

    public final void cleanup() {
        getManager().cleanupHandlers();
        this.managerInstance = null;
    }

    public final void setAvoidOffset(float avoidOffset) {
        getManager().setAvoidOffset(avoidOffset);
    }

    public final void setEasing(String easing) {
        getManager().setEasing(easing);
    }

    public final void setIsEnabled(boolean enabled) {
        getManager().setIsEnabled(enabled);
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

    private final void sendAppliedOffsetChangedEvent(int offset) {
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(new AvoidSoftInputAppliedOffsetChangedEvent(AvoidSoftInputUtilsKt.getSurfaceId(this.reactContext), getId(), offset));
        }
    }

    private final void sendHeightChangedEvent(int height) {
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(new AvoidSoftInputHeightChangedEvent(AvoidSoftInputUtilsKt.getSurfaceId(this.reactContext), getId(), height));
        }
    }

    private final void sendHiddenEvent(int height) {
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(new AvoidSoftInputHiddenEvent(AvoidSoftInputUtilsKt.getSurfaceId(this.reactContext), getId(), height));
        }
    }

    private final void sendShownEvent(int height) {
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(new AvoidSoftInputShownEvent(AvoidSoftInputUtilsKt.getSurfaceId(this.reactContext), getId(), height));
        }
    }
}
