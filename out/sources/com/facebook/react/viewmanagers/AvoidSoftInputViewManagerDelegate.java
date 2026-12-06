package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.AvoidSoftInputViewManagerInterface;

/* JADX INFO: loaded from: classes10.dex */
public class AvoidSoftInputViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & AvoidSoftInputViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public AvoidSoftInputViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "hideAnimationDuration":
                ((AvoidSoftInputViewManagerInterface) this.mViewManager).setHideAnimationDuration(t, obj == null ? 220 : ((Double) obj).intValue());
                break;
            case "enabled":
                ((AvoidSoftInputViewManagerInterface) this.mViewManager).setEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "easing":
                ((AvoidSoftInputViewManagerInterface) this.mViewManager).setEasing(t, (String) obj);
                break;
            case "showAnimationDuration":
                ((AvoidSoftInputViewManagerInterface) this.mViewManager).setShowAnimationDuration(t, obj == null ? 660 : ((Double) obj).intValue());
                break;
            case "hideAnimationDelay":
                ((AvoidSoftInputViewManagerInterface) this.mViewManager).setHideAnimationDelay(t, obj == null ? 300 : ((Double) obj).intValue());
                break;
            case "showAnimationDelay":
                ((AvoidSoftInputViewManagerInterface) this.mViewManager).setShowAnimationDelay(t, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "avoidOffset":
                ((AvoidSoftInputViewManagerInterface) this.mViewManager).setAvoidOffset(t, obj == null ? 0.0f : ((Double) obj).floatValue());
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }
}
