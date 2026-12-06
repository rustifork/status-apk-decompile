package com.revenuecat.purchases.react.ui;

import android.view.View;
import com.facebook.react.uimanager.ThemedReactContext;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.react.ui.views.WrappedPaywallComposeView;
import com.revenuecat.purchases.ui.revenuecatui.CustomVariableValue;
import com.revenuecat.purchases.ui.revenuecatui.fonts.CustomFontProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaywallViewManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0016J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J$\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¨\u0006\u001d"}, d2 = {"Lcom/revenuecat/purchases/react/ui/PaywallViewManager;", "Lcom/revenuecat/purchases/react/ui/BasePaywallViewManager;", "Lcom/revenuecat/purchases/react/ui/views/WrappedPaywallComposeView;", "<init>", "()V", "getName", "", "createViewInstance", "themedReactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "createShadowNodeInstance", "Lcom/revenuecat/purchases/react/ui/PaywallViewShadowNode;", "setOfferingId", "", "view", "offeringId", "presentedOfferingContext", "Lcom/revenuecat/purchases/PresentedOfferingContext;", "setFontFamily", "customFontProvider", "Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomFontProvider;", "setDisplayDismissButton", "display", "", "setCustomVariables", "customVariables", "", "Lcom/revenuecat/purchases/ui/revenuecatui/CustomVariableValue;", "Companion", "react-native-purchases-ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaywallViewManager extends BasePaywallViewManager<WrappedPaywallComposeView> {
    public static final String REACT_CLASS = "Paywall";

    @Override // com.revenuecat.purchases.react.ui.BasePaywallViewManager
    public /* bridge */ /* synthetic */ void setCustomVariables(View view, Map map) {
        setCustomVariables((WrappedPaywallComposeView) view, (Map<String, ? extends CustomVariableValue>) map);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public WrappedPaywallComposeView createViewInstance(ThemedReactContext themedReactContext) {
        Intrinsics.checkNotNullParameter(themedReactContext, "themedReactContext");
        WrappedPaywallComposeView wrappedPaywallComposeView = new WrappedPaywallComposeView(themedReactContext);
        WrappedPaywallComposeView wrappedPaywallComposeView2 = wrappedPaywallComposeView;
        wrappedPaywallComposeView.setPaywallListener(createPaywallListenerWrapper$react_native_purchases_ui_release(themedReactContext, wrappedPaywallComposeView2));
        wrappedPaywallComposeView.setDismissHandler(getDismissHandler$react_native_purchases_ui_release(themedReactContext, wrappedPaywallComposeView2));
        return wrappedPaywallComposeView;
    }

    @Override // com.facebook.react.uimanager.SimpleViewManager, com.facebook.react.uimanager.ViewManager
    public PaywallViewShadowNode createShadowNodeInstance() {
        return new PaywallViewShadowNode();
    }

    @Override // com.revenuecat.purchases.react.ui.BasePaywallViewManager
    public void setOfferingId(WrappedPaywallComposeView view, String offeringId, PresentedOfferingContext presentedOfferingContext) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOfferingId(offeringId, presentedOfferingContext);
    }

    @Override // com.revenuecat.purchases.react.ui.BasePaywallViewManager
    public void setFontFamily(WrappedPaywallComposeView view, CustomFontProvider customFontProvider) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(customFontProvider, "customFontProvider");
        view.setFontProvider(customFontProvider);
    }

    @Override // com.revenuecat.purchases.react.ui.BasePaywallViewManager
    public void setDisplayDismissButton(WrappedPaywallComposeView view, boolean display) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDisplayDismissButton(display);
    }

    public void setCustomVariables(WrappedPaywallComposeView view, Map<String, ? extends CustomVariableValue> customVariables) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(customVariables, "customVariables");
        view.setCustomVariables(customVariables);
    }
}
