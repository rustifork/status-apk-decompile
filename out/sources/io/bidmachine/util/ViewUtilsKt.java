package io.bidmachine.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import com.facebook.react.uimanager.ViewProps;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0004\u001a*\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b\u001a\u001e\u0010\f\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a(\u0010\u0011\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a\u0015\u0010\u0014\u001a\u00020\u0002*\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a\u0012\u0010\u0016\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\r\u001a\u0012\u0010\u0018\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002\u001a5\u0010\u0019\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\u001bH\u0086\bø\u0001\u0001\u001a\f\u0010\u001e\u001a\u0004\u0018\u00010\u001f*\u00020\u0002\u001a\f\u0010 \u001a\u0004\u0018\u00010\u0002*\u00020\u0002\u001a)\u0010!\u001a\u0004\u0018\u0001H\"\"\b\b\u0000\u0010\"*\u00020\u0002*\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\"0$¢\u0006\u0002\u0010%\u001a\f\u0010&\u001a\u0004\u0018\u00010'*\u00020\u0002\u001a\n\u0010(\u001a\u00020\b*\u00020\u0002\u001a\u0014\u0010)\u001a\u0004\u0018\u00010**\u00020+2\u0006\u0010,\u001a\u00020\b\u001a\n\u0010-\u001a\u00020.*\u00020\u0002\u001a\n\u0010/\u001a\u000200*\u00020+\u001a\u0010\u00101\u001a\b\u0012\u0004\u0012\u00020*02*\u00020+\u001a\n\u00103\u001a\u00020\b*\u00020\u0002\u001a\u000e\u00104\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0007\u001a\n\u00105\u001a\u00020\u0012*\u00020\u0002\u001a\n\u00106\u001a\u00020\u0012*\u00020\u0002\u001a\n\u00107\u001a\u00020\u0012*\u00020\u0002\u001a\u0012\u00108\u001a\u000200*\u0002092\u0006\u0010:\u001a\u00020;\u001a\u0011\u0010<\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¢\u0006\u0002\u0010=\u001a\u0012\u0010>\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010>\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001b\u0010?\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\u0010@\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010A\u001a\u0016\u0010B\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010C\u001a\u00020\bH\u0007\u001a\u000e\u0010D\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0007\u001a)\u0010E\u001a\u00020\u0001*\u00020F2\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u00010\u001b¢\u0006\u0002\bHH\u0086\bø\u0001\u0001\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u009920\u0001¨\u0006I"}, d2 = {"addOnPreDrawListenerSafely", "", "Landroid/view/View;", "onPreDrawListener", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Landroid/view/ViewTreeObserver;", "addPadding", "leftPx", "", "topPx", "rightPx", "bottomPx", "addSingleViewSafely", "Landroid/view/ViewGroup;", "view", "layoutParams", "Landroid/view/ViewGroup$LayoutParams;", "addViewSafely", "", FirebaseAnalytics.Param.INDEX, "awaitLayout", "(Landroid/view/View;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "belongTo", "parent", "contains", "doOnLayout", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "findActivity", "Landroid/app/Activity;", "findContentOrRootView", "findViewByClassName", "T", "viewClass", "Ljava/lang/Class;", "(Landroid/view/ViewGroup;Ljava/lang/Class;)Landroid/view/View;", "findWindow", "Landroid/view/Window;", "getHeightDp", "getLineText", "", "Landroid/text/Layout;", "line", "getLocationInWindow", "Landroid/graphics/Rect;", "getMaxLineWidth", "", "getTextList", "", "getWidthDp", "hideViewSafely", "isContentView", "isViewTransparent", "isViewVisible", "measureText", "Landroid/graphics/Paint;", "text", "", "removeFromParent", "(Landroid/view/View;)Lkotlin/Unit;", "removeOnPreDrawListenerSafely", "setBackgroundColorSafely", "color", "(Landroid/view/View;Ljava/lang/Integer;)V", "setInsetsChanger", "typeInsets", "showViewSafely", "withSaveAndRestore", "Landroid/graphics/Canvas;", "block", "Lkotlin/ExtensionFunctionType;", "bidmachine-android-sdk_bd_3_7_1"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ViewUtilsKt {
    public static final boolean belongTo(View view, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object parent2 = view.getParent();
        if (parent2 instanceof ViewGroup) {
            return Intrinsics.areEqual(parent2, parent) || belongTo((View) parent2, parent);
        }
        return false;
    }

    public static final void showViewSafely(final View view) {
        if (view == null) {
            return;
        }
        UiUtils.onUiThread(new SafeRunnable() { // from class: io.bidmachine.util.ViewUtilsKt.showViewSafely.1
            @Override // io.bidmachine.util.SafeRunnable
            public void onRun() {
                view.setVisibility(0);
            }
        });
    }

    public static final void hideViewSafely(final View view) {
        if (view == null) {
            return;
        }
        UiUtils.onUiThread(new SafeRunnable() { // from class: io.bidmachine.util.ViewUtilsKt.hideViewSafely.1
            @Override // io.bidmachine.util.SafeRunnable
            public void onRun() {
                view.setVisibility(8);
            }
        });
    }

    public static final Unit removeFromParent(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        viewGroup.removeView(view);
        return Unit.INSTANCE;
    }

    public static final boolean isViewVisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return ViewUtils.isViewVisible(view.getVisibility());
    }

    public static final Rect getLocationInWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return new Rect(iArr[0], iArr[1], view.getWidth() + iArr[0], view.getHeight() + iArr[1]);
    }

    public static final boolean isViewTransparent(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getAlpha() == 0.0f;
    }

    public static /* synthetic */ void setInsetsChanger$default(View view, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout();
        }
        setInsetsChanger(view, i);
    }

    public static final void setInsetsChanger(View view, final int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: io.bidmachine.util.ViewUtilsKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return ViewUtilsKt.setInsetsChanger$lambda$3(i, view2, windowInsets);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets setInsetsChanger$lambda$3(int i, View selfView, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(selfView, "selfView");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(i);
        Intrinsics.checkNotNullExpressionValue(insets, "windowInsets.getInsets(typeInsets)");
        selfView.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsets;
    }

    public static /* synthetic */ boolean addViewSafely$default(ViewGroup viewGroup, View view, int i, ViewGroup.LayoutParams layoutParams, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        if ((i2 & 4) != 0) {
            layoutParams = null;
        }
        return addViewSafely(viewGroup, view, i, layoutParams);
    }

    public static final boolean addViewSafely(ViewGroup viewGroup, View view, int i, ViewGroup.LayoutParams layoutParams) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            removeFromParent(view);
            if (layoutParams != null) {
                viewGroup.addView(view, i, layoutParams);
            } else {
                viewGroup.addView(view, i);
            }
            bool = true;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.areEqual((Object) bool, (Object) true);
    }

    public static /* synthetic */ void addSingleViewSafely$default(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams, int i, Object obj) {
        if ((i & 2) != 0) {
            layoutParams = null;
        }
        addSingleViewSafely(viewGroup, view, layoutParams);
    }

    public static final void addSingleViewSafely(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            viewGroup.removeAllViews();
            Unit unit = Unit.INSTANCE;
        } catch (Throwable unused) {
        }
        addViewSafely$default(viewGroup, view, 0, layoutParams, 2, null);
    }

    public static final <T extends View> T findViewByClassName(ViewGroup viewGroup, Class<T> viewClass) {
        T t;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(viewClass, "viewClass");
        try {
            if (Intrinsics.areEqual(viewGroup.getClass(), viewClass)) {
                return viewGroup;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof ViewGroup) && (t = (T) findViewByClassName((ViewGroup) childAt, viewClass)) != null) {
                    return t;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean isContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getId() == 16908290;
    }

    public static final View findContentOrRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (isContentView(view)) {
            return view;
        }
        ViewParent parent = view.getParent();
        View view2 = null;
        while (parent instanceof View) {
            view2 = (View) parent;
            if (isContentView(view2)) {
                return view2;
            }
            parent = view2.getParent();
        }
        return view2;
    }

    public static final Activity findActivity(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        View viewFindContentOrRootView = findContentOrRootView(view);
        Context context = viewFindContentOrRootView != null ? viewFindContentOrRootView.getContext() : null;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return UtilsKt.findActivity$default((ContextWrapper) context, 0, 1, null);
        }
        return null;
    }

    public static final Window findWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Activity activityFindActivity = findActivity(view);
        if (activityFindActivity != null) {
            return activityFindActivity.getWindow();
        }
        return null;
    }

    public static final void doOnLayout(View view, Function1<? super View, Unit> action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (view.isLaidOut() && !view.isLayoutRequested()) {
            action.invoke(view);
        } else {
            view.addOnLayoutChangeListener(new AnonymousClass1(action));
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.ViewUtilsKt$doOnLayout$1, reason: invalid class name */
    /* JADX INFO: compiled from: ViewUtils.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JP\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¨\u0006\u000f"}, d2 = {"io/bidmachine/util/ViewUtilsKt$doOnLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "onLayoutChange", "", "view", "Landroid/view/View;", "left", "", "top", "right", ViewProps.BOTTOM, "oldLeft", "oldTop", "oldRight", "oldBottom", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 176)
    public static final class AnonymousClass1 implements View.OnLayoutChangeListener {
        final /* synthetic */ Function1<View, Unit> $action;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super View, Unit> function1) {
            this.$action = function1;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.removeOnLayoutChangeListener(this);
            this.$action.invoke(view);
        }
    }

    public static final void addPadding(View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setPadding(view.getPaddingLeft() + i, view.getPaddingTop() + i2, view.getPaddingRight() + i3, view.getPaddingBottom() + i4);
    }

    public static final void addOnPreDrawListenerSafely(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onPreDrawListener, "onPreDrawListener");
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            addOnPreDrawListenerSafely(viewTreeObserver, onPreDrawListener);
        }
    }

    public static final void addOnPreDrawListenerSafely(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        Intrinsics.checkNotNullParameter(viewTreeObserver, "<this>");
        Intrinsics.checkNotNullParameter(onPreDrawListener, "onPreDrawListener");
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        }
    }

    public static final void removeOnPreDrawListenerSafely(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onPreDrawListener, "onPreDrawListener");
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            removeOnPreDrawListenerSafely(viewTreeObserver, onPreDrawListener);
        }
    }

    public static final void removeOnPreDrawListenerSafely(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        Intrinsics.checkNotNullParameter(viewTreeObserver, "<this>");
        Intrinsics.checkNotNullParameter(onPreDrawListener, "onPreDrawListener");
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        }
    }

    public static final int getWidthDp(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return UtilsKt.pxToDp(context, view.getWidth());
    }

    public static final int getHeightDp(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return UtilsKt.pxToDp(context, view.getHeight());
    }

    public static final boolean contains(ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getParent() == viewGroup;
    }

    public static final float measureText(Paint paint, CharSequence text) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        return paint.measureText(text, 0, text.length());
    }

    public static final String getLineText(Layout layout, int i) {
        Intrinsics.checkNotNullParameter(layout, "<this>");
        if (i < 0 || i >= layout.getLineCount()) {
            return null;
        }
        CharSequence text = layout.getText();
        Intrinsics.checkNotNullExpressionValue(text, "text");
        return text.subSequence(layout.getLineStart(i), layout.getLineEnd(i)).toString();
    }

    public static final List<String> getTextList(Layout layout) {
        String string;
        Intrinsics.checkNotNullParameter(layout, "<this>");
        ArrayList arrayList = new ArrayList();
        int lineCount = layout.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            String lineText = getLineText(layout, i);
            if (lineText != null && (string = StringsKt.trim((CharSequence) lineText).toString()) != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    public static final float getMaxLineWidth(Layout layout) {
        Intrinsics.checkNotNullParameter(layout, "<this>");
        int lineCount = layout.getLineCount();
        float f = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            float lineWidth = layout.getLineWidth(i);
            if (lineWidth > f) {
                f = lineWidth;
            }
        }
        return f;
    }

    public static final void withSaveAndRestore(Canvas canvas, Function1<? super Canvas, Unit> block) {
        Intrinsics.checkNotNullParameter(canvas, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        int iSave = canvas.save();
        try {
            block.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void setBackgroundColorSafely(View view, Integer num) {
        if (view == null || num == null) {
            return;
        }
        try {
            view.setBackgroundColor(num.intValue());
            Unit unit = Unit.INSTANCE;
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [io.bidmachine.util.ViewUtilsKt$awaitLayout$2$listener$1] */
    public static final Object awaitLayout(final View view, Continuation<? super View> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        if (view.isLaidOut() && !view.isLayoutRequested()) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl2.resumeWith(Result.m15024constructorimpl(view));
        } else {
            final ?? r2 = new View.OnLayoutChangeListener() { // from class: io.bidmachine.util.ViewUtilsKt$awaitLayout$2$listener$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    view.removeOnLayoutChangeListener(this);
                    CancellableContinuation<View> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m15024constructorimpl(view2));
                }
            };
            cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: io.bidmachine.util.ViewUtilsKt$awaitLayout$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    view.removeOnLayoutChangeListener(r2);
                }
            });
            view.addOnLayoutChangeListener((View.OnLayoutChangeListener) r2);
            if (!view.isLaidOut() && !view.isLayoutRequested()) {
                view.requestLayout();
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
