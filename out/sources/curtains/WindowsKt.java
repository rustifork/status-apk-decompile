package curtains;

import android.content.res.Resources;
import android.view.FrameMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewSpyInternalKt;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import curtains.internal.CurrentFrameMetricsListener;
import curtains.internal.HandlersKt;
import curtains.internal.NextDrawListener;
import curtains.internal.WindowCallbackWrapper;
import curtains.internal.WindowListeners;
import curtains.internal.WindowSpy;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Windows.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010%\u001a\u00020&*\u00020\t2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020&0'\u001a\u0018\u0010(\u001a\u00020&*\u00020\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020&0)\u001a(\u0010*\u001a\u00020&*\u00020\t2\u0006\u0010+\u001a\u00020,2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020&0'H\u0007\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b\"\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\t*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000b\"\u0015\u0010\u0019\u001a\u00020\u001a*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0015\u0010\u001d\u001a\u00020\u001e*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0019\u0010!\u001a\u0004\u0018\u00010\"*\u0004\u0018\u00010\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006."}, d2 = {"tooltipString", "", "getTooltipString", "()Ljava/lang/String;", "tooltipString$delegate", "Lkotlin/Lazy;", "keyEventInterceptors", "", "Lcurtains/KeyEventInterceptor;", "Landroid/view/Window;", "getKeyEventInterceptors", "(Landroid/view/Window;)Ljava/util/List;", "onContentChangedListeners", "Lcurtains/OnContentChangedListener;", "getOnContentChangedListeners", "onWindowFocusChangedListeners", "Lcurtains/OnWindowFocusChangedListener;", "getOnWindowFocusChangedListeners", "phoneWindow", "Landroid/view/View;", "getPhoneWindow", "(Landroid/view/View;)Landroid/view/Window;", "touchEventInterceptors", "Lcurtains/TouchEventInterceptor;", "getTouchEventInterceptors", "windowAttachCount", "", "getWindowAttachCount", "(Landroid/view/View;)I", "windowType", "Lcurtains/WindowType;", "getWindowType", "(Landroid/view/View;)Lcurtains/WindowType;", "wrappedCallback", "Landroid/view/Window$Callback;", "getWrappedCallback", "(Landroid/view/Window$Callback;)Landroid/view/Window$Callback;", "onDecorViewReady", "", "Lkotlin/Function1;", "onNextDraw", "Lkotlin/Function0;", "onNextFrameMetrics", "frameTimeNanos", "", "Landroid/view/FrameMetrics;", "curtains_release"}, k = 2, mv = {1, 4, 1})
public final class WindowsKt {
    private static final Lazy tooltipString$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<String>() { // from class: curtains.WindowsKt$tooltipString$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            try {
                return Resources.getSystem().getString(Resources.getSystem().getIdentifier("tooltip_popup_title", TypedValues.Custom.S_STRING, "android"));
            } catch (Resources.NotFoundException unused) {
                return "Tooltip";
            }
        }
    });

    private static final String getTooltipString() {
        return (String) tooltipString$delegate.getValue();
    }

    public static final Window getPhoneWindow(View phoneWindow) {
        Intrinsics.checkNotNullParameter(phoneWindow, "$this$phoneWindow");
        WindowSpy windowSpy = WindowSpy.INSTANCE;
        View rootView = phoneWindow.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        return windowSpy.pullWindow(rootView);
    }

    public static final WindowType getWindowType(View windowType) {
        Intrinsics.checkNotNullParameter(windowType, "$this$windowType");
        View rootView = windowType.getRootView();
        if (Intrinsics.areEqual(rootView.getClass().getName(), "androidx.compose.ui.window.PopupLayout")) {
            return WindowType.POPUP_WINDOW;
        }
        WindowSpy windowSpy = WindowSpy.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        if (windowSpy.attachedToPhoneWindow(rootView)) {
            return WindowType.PHONE_WINDOW;
        }
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams)) {
            layoutParams = null;
        }
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        if (layoutParams2 == null) {
            return WindowType.UNKNOWN;
        }
        CharSequence title = layoutParams2.getTitle();
        if (Intrinsics.areEqual(title, "Toast")) {
            return WindowType.TOAST;
        }
        if (!Intrinsics.areEqual(title, getTooltipString()) && !Intrinsics.areEqual(title, "TooltipPopup")) {
            Intrinsics.checkNotNullExpressionValue(title, "title");
            return StringsKt.startsWith$default(title, (CharSequence) "PopupWindow:", false, 2, (Object) null) ? WindowType.POPUP_WINDOW : WindowType.UNKNOWN;
        }
        return WindowType.TOOLTIP;
    }

    public static final List<TouchEventInterceptor> getTouchEventInterceptors(Window touchEventInterceptors) {
        Intrinsics.checkNotNullParameter(touchEventInterceptors, "$this$touchEventInterceptors");
        return WindowCallbackWrapper.INSTANCE.getListeners(touchEventInterceptors).getTouchEventInterceptors();
    }

    public static final List<KeyEventInterceptor> getKeyEventInterceptors(Window keyEventInterceptors) {
        Intrinsics.checkNotNullParameter(keyEventInterceptors, "$this$keyEventInterceptors");
        return WindowCallbackWrapper.INSTANCE.getListeners(keyEventInterceptors).getKeyEventInterceptors();
    }

    public static final List<OnContentChangedListener> getOnContentChangedListeners(Window onContentChangedListeners) {
        Intrinsics.checkNotNullParameter(onContentChangedListeners, "$this$onContentChangedListeners");
        return WindowCallbackWrapper.INSTANCE.getListeners(onContentChangedListeners).getOnContentChangedListeners();
    }

    public static final List<OnWindowFocusChangedListener> getOnWindowFocusChangedListeners(Window onWindowFocusChangedListeners) {
        Intrinsics.checkNotNullParameter(onWindowFocusChangedListeners, "$this$onWindowFocusChangedListeners");
        return WindowCallbackWrapper.INSTANCE.getListeners(onWindowFocusChangedListeners).getOnWindowFocusChangedListeners();
    }

    public static final void onDecorViewReady(final Window onDecorViewReady, final Function1<? super View, Unit> onDecorViewReady2) {
        Intrinsics.checkNotNullParameter(onDecorViewReady, "$this$onDecorViewReady");
        Intrinsics.checkNotNullParameter(onDecorViewReady2, "onDecorViewReady");
        View viewPeekDecorView = onDecorViewReady.peekDecorView();
        if (viewPeekDecorView != null) {
            onDecorViewReady2.invoke(viewPeekDecorView);
        } else {
            final WindowListeners listeners = WindowCallbackWrapper.INSTANCE.getListeners(onDecorViewReady);
            listeners.getOnContentChangedListeners().add(new OnContentChangedListener() { // from class: curtains.WindowsKt$onDecorViewReady$$inlined$run$lambda$1
                @Override // curtains.OnContentChangedListener
                public void onContentChanged() {
                    listeners.getOnContentChangedListeners().remove(this);
                    Function1 function1 = onDecorViewReady2;
                    View viewPeekDecorView2 = onDecorViewReady.peekDecorView();
                    Intrinsics.checkNotNullExpressionValue(viewPeekDecorView2, "peekDecorView()");
                    function1.invoke(viewPeekDecorView2);
                }
            });
        }
    }

    public static final void onNextDraw(Window onNextDraw, final Function0<Unit> onNextDraw2) {
        Intrinsics.checkNotNullParameter(onNextDraw, "$this$onNextDraw");
        Intrinsics.checkNotNullParameter(onNextDraw2, "onNextDraw");
        onDecorViewReady(onNextDraw, new Function1<View, Unit>() { // from class: curtains.WindowsKt.onNextDraw.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(View decorView) {
                Intrinsics.checkNotNullParameter(decorView, "decorView");
                NextDrawListener.INSTANCE.onNextDraw(decorView, onNextDraw2);
            }
        });
    }

    public static final void onNextFrameMetrics(Window onNextFrameMetrics, long j, Function1<? super FrameMetrics, Unit> onNextFrameMetrics2) {
        Intrinsics.checkNotNullParameter(onNextFrameMetrics, "$this$onNextFrameMetrics");
        Intrinsics.checkNotNullParameter(onNextFrameMetrics2, "onNextFrameMetrics");
        onNextFrameMetrics.addOnFrameMetricsAvailableListener(new CurrentFrameMetricsListener(j, onNextFrameMetrics2), HandlersKt.getFrameMetricsHandler());
    }

    public static final int getWindowAttachCount(View windowAttachCount) {
        Intrinsics.checkNotNullParameter(windowAttachCount, "$this$windowAttachCount");
        return ViewSpyInternalKt.windowAttachCount(windowAttachCount);
    }

    public static final Window.Callback getWrappedCallback(Window.Callback callback) {
        return WindowCallbackWrapper.INSTANCE.unwrap(callback);
    }
}
