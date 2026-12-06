package com.revenuecat.purchases.react.ui;

import android.content.Context;
import android.view.View;
import androidx.core.view.ViewGroupKt;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ThemedReactContext;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.react.ui.PaywallFooterViewManager;
import com.revenuecat.purchases.react.ui.events.OnMeasureEvent;
import com.revenuecat.purchases.react.ui.views.WrappedPaywallFooterComposeView;
import com.revenuecat.purchases.ui.revenuecatui.CustomVariableValue;
import com.revenuecat.purchases.ui.revenuecatui.fonts.CustomFontProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PaywallFooterViewManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0014J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J$\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¨\u0006\u001a"}, d2 = {"Lcom/revenuecat/purchases/react/ui/PaywallFooterViewManager;", "Lcom/revenuecat/purchases/react/ui/BasePaywallViewManager;", "Lcom/revenuecat/purchases/react/ui/views/WrappedPaywallFooterComposeView;", "<init>", "()V", "getName", "", "createViewInstance", "themedReactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "setOfferingId", "", "view", "offeringId", "presentedOfferingContext", "Lcom/revenuecat/purchases/PresentedOfferingContext;", "setFontFamily", "customFontProvider", "Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomFontProvider;", "setDisplayDismissButton", "display", "", "setCustomVariables", "customVariables", "", "Lcom/revenuecat/purchases/ui/revenuecatui/CustomVariableValue;", "react-native-purchases-ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaywallFooterViewManager extends BasePaywallViewManager<WrappedPaywallFooterComposeView> {
    public void setCustomVariables(WrappedPaywallFooterComposeView view, Map<String, ? extends CustomVariableValue> customVariables) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(customVariables, "customVariables");
    }

    @Override // com.revenuecat.purchases.react.ui.BasePaywallViewManager
    public void setDisplayDismissButton(WrappedPaywallFooterComposeView view, boolean display) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.revenuecat.purchases.react.ui.BasePaywallViewManager
    public /* bridge */ /* synthetic */ void setCustomVariables(View view, Map map) {
        setCustomVariables((WrappedPaywallFooterComposeView) view, (Map<String, ? extends CustomVariableValue>) map);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCPaywallFooterView";
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.react.ui.PaywallFooterViewManager$createViewInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaywallFooterViewManager.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"com/revenuecat/purchases/react/ui/PaywallFooterViewManager$createViewInstance$1", "Lcom/revenuecat/purchases/react/ui/views/WrappedPaywallFooterComposeView;", "requestLayout", "", "measureAndLayout", "Ljava/lang/Runnable;", "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "react-native-purchases-ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends WrappedPaywallFooterComposeView {
        private final Runnable measureAndLayout;
        final /* synthetic */ PaywallFooterViewManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThemedReactContext themedReactContext, PaywallFooterViewManager paywallFooterViewManager) {
            super(themedReactContext);
            this.this$0 = paywallFooterViewManager;
            this.measureAndLayout = new Runnable() { // from class: com.revenuecat.purchases.react.ui.PaywallFooterViewManager$createViewInstance$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PaywallFooterViewManager.AnonymousClass1.measureAndLayout$lambda$0(this.f$0);
                }
            };
        }

        @Override // android.view.View, android.view.ViewParent
        public void requestLayout() {
            super.requestLayout();
            post(this.measureAndLayout);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void measureAndLayout$lambda$0(AnonymousClass1 anonymousClass1) {
            if (anonymousClass1.isAttachedToWindow()) {
                anonymousClass1.measure(View.MeasureSpec.makeMeasureSpec(anonymousClass1.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(anonymousClass1.getHeight(), 1073741824));
                anonymousClass1.layout(anonymousClass1.getLeft(), anonymousClass1.getTop(), anonymousClass1.getRight(), anonymousClass1.getBottom());
            }
        }

        @Override // com.revenuecat.purchases.react.ui.views.ComposeViewWrapper, android.widget.FrameLayout, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            ReactApplicationContext reactApplicationContext;
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            if (getIsAttached()) {
                int iCoerceAtLeast = 0;
                int iCoerceAtLeast2 = 0;
                for (View view : ViewGroupKt.getChildren(this)) {
                    view.measure(widthMeasureSpec, 0);
                    iCoerceAtLeast = RangesKt.coerceAtLeast(iCoerceAtLeast, view.getMeasuredWidth());
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, view.getMeasuredHeight());
                }
                int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceAtLeast, getSuggestedMinimumWidth());
                int iCoerceAtLeast4 = RangesKt.coerceAtLeast(iCoerceAtLeast2, getSuggestedMinimumHeight());
                setMeasuredDimension(iCoerceAtLeast3, iCoerceAtLeast4);
                OnMeasureEvent onMeasureEvent = new OnMeasureEvent(ViewExtensionsKt.getSurfaceId(this), getId(), (int) (iCoerceAtLeast4 / getContext().getResources().getDisplayMetrics().density));
                Context context = getContext();
                ThemedReactContext themedReactContext = context instanceof ThemedReactContext ? (ThemedReactContext) context : null;
                if (themedReactContext == null || (reactApplicationContext = themedReactContext.getReactApplicationContext()) == null) {
                    return;
                }
                this.this$0.emitEvent(reactApplicationContext, getId(), onMeasureEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public WrappedPaywallFooterComposeView createViewInstance(ThemedReactContext themedReactContext) {
        Intrinsics.checkNotNullParameter(themedReactContext, "themedReactContext");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(themedReactContext, this);
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        anonymousClass1.setPaywallListener(createPaywallListenerWrapper$react_native_purchases_ui_release(themedReactContext, anonymousClass12));
        anonymousClass1.setDismissHandler(getDismissHandler$react_native_purchases_ui_release(themedReactContext, anonymousClass12));
        return anonymousClass1;
    }

    @Override // com.revenuecat.purchases.react.ui.BasePaywallViewManager
    public void setOfferingId(WrappedPaywallFooterComposeView view, String offeringId, PresentedOfferingContext presentedOfferingContext) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOfferingId(offeringId, presentedOfferingContext);
    }

    @Override // com.revenuecat.purchases.react.ui.BasePaywallViewManager
    public void setFontFamily(WrappedPaywallFooterComposeView view, CustomFontProvider customFontProvider) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(customFontProvider, "customFontProvider");
        view.setFontProvider(customFontProvider);
    }
}
