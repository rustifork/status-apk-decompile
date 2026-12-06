package com.reactnativeavoidsoftinput;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvoidSoftInputViewDelegate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, d2 = {"Lcom/reactnativeavoidsoftinput/AvoidSoftInputViewManagerDelegate;", "Lcom/facebook/react/uimanager/BaseViewManagerDelegate;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Lcom/reactnativeavoidsoftinput/AvoidSoftInputViewManager;", "viewManager", "<init>", "(Lcom/reactnativeavoidsoftinput/AvoidSoftInputViewManager;)V", "setProperty", "", "view", "propName", "", "value", "", "receiveCommand", "commandName", "args", "Lcom/facebook/react/bridge/ReadableArray;", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvoidSoftInputViewManagerDelegate extends BaseViewManagerDelegate<ReactViewGroup, AvoidSoftInputViewManager> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvoidSoftInputViewManagerDelegate(AvoidSoftInputViewManager viewManager) {
        super(viewManager);
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty, reason: merged with bridge method [inline-methods] */
    public void kotlinCompat$setProperty(ReactViewGroup view, String propName, Object value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(propName, "propName");
        switch (propName.hashCode()) {
            case -1909630954:
                if (propName.equals("hideAnimationDuration")) {
                    Double d = (Double) value;
                    ((AvoidSoftInputViewManager) this.mViewManager).setHideAnimationDuration((AvoidSoftInputView) view, d != null ? (int) d.doubleValue() : 220);
                    return;
                }
                break;
            case -1609594047:
                if (propName.equals("enabled")) {
                    Boolean bool = (Boolean) value;
                    ((AvoidSoftInputViewManager) this.mViewManager).setEnabled((AvoidSoftInputView) view, bool != null ? bool.booleanValue() : true);
                    return;
                }
                break;
            case -1310311125:
                if (propName.equals("easing")) {
                    ((AvoidSoftInputViewManager) this.mViewManager).setEasing((AvoidSoftInputView) view, (String) value);
                    return;
                }
                break;
            case -642635845:
                if (propName.equals("showAnimationDuration")) {
                    Double d2 = (Double) value;
                    ((AvoidSoftInputViewManager) this.mViewManager).setShowAnimationDuration((AvoidSoftInputView) view, d2 != null ? (int) d2.doubleValue() : 660);
                    return;
                }
                break;
            case -302150079:
                if (propName.equals("hideAnimationDelay")) {
                    Double d3 = (Double) value;
                    ((AvoidSoftInputViewManager) this.mViewManager).setHideAnimationDelay((AvoidSoftInputView) view, d3 != null ? (int) d3.doubleValue() : 300);
                    return;
                }
                break;
            case 306866364:
                if (propName.equals("showAnimationDelay")) {
                    Double d4 = (Double) value;
                    ((AvoidSoftInputViewManager) this.mViewManager).setShowAnimationDelay((AvoidSoftInputView) view, d4 != null ? (int) d4.doubleValue() : 0);
                    return;
                }
                break;
            case 538238568:
                if (propName.equals("avoidOffset")) {
                    Double d5 = (Double) value;
                    ((AvoidSoftInputViewManager) this.mViewManager).setAvoidOffset((AvoidSoftInputView) view, d5 != null ? (float) d5.doubleValue() : 0.0f);
                    return;
                }
                break;
        }
        super.kotlinCompat$setProperty(view, propName, value);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: receiveCommand, reason: merged with bridge method [inline-methods] */
    public void kotlinCompat$receiveCommand(ReactViewGroup view, String commandName, ReadableArray args) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(commandName, "commandName");
        Intrinsics.checkNotNullParameter(args, "args");
        super.kotlinCompat$receiveCommand(view, commandName, args);
    }
}
