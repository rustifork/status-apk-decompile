package com.reactnativeavoidsoftinput.listeners;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FocusedViewChangeListenerImpl.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0015\u001a\u00020\r2<\u0010\u0016\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\bH\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0005H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000RD\u0010\u0007\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/reactnativeavoidsoftinput/listeners/FocusedViewChangeListenerImpl;", "Lcom/reactnativeavoidsoftinput/listeners/FocusedViewChangeListener;", "<init>", "()V", "currentView", "Landroid/view/View;", "previousView", "onFocusListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "oldView", "newView", "", "mOnGlobalFocusChangeListener", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "currentFocusedView", "getCurrentFocusedView", "()Landroid/view/View;", "previousFocusedView", "getPreviousFocusedView", "setOnFocusListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "registerFocusedViewChangeListener", "rootView", "unregisterFocusedViewChangeListener", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FocusedViewChangeListenerImpl implements FocusedViewChangeListener {
    private View currentView;
    private final ViewTreeObserver.OnGlobalFocusChangeListener mOnGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: com.reactnativeavoidsoftinput.listeners.FocusedViewChangeListenerImpl$$ExternalSyntheticLambda0
        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
        public final void onGlobalFocusChanged(View view, View view2) {
            FocusedViewChangeListenerImpl.mOnGlobalFocusChangeListener$lambda$0(this.f$0, view, view2);
        }
    };
    private Function2<? super View, ? super View, Unit> onFocusListener;
    private View previousView;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mOnGlobalFocusChangeListener$lambda$0(FocusedViewChangeListenerImpl focusedViewChangeListenerImpl, View view, View view2) {
        focusedViewChangeListenerImpl.currentView = view2;
        focusedViewChangeListenerImpl.previousView = view;
        Function2<? super View, ? super View, Unit> function2 = focusedViewChangeListenerImpl.onFocusListener;
        if (function2 != null) {
            function2.invoke(view, view2);
        }
    }

    @Override // com.reactnativeavoidsoftinput.listeners.FocusedViewChangeListener
    /* JADX INFO: renamed from: getCurrentFocusedView, reason: from getter */
    public View getCurrentView() {
        return this.currentView;
    }

    @Override // com.reactnativeavoidsoftinput.listeners.FocusedViewChangeListener
    /* JADX INFO: renamed from: getPreviousFocusedView, reason: from getter */
    public View getPreviousView() {
        return this.previousView;
    }

    @Override // com.reactnativeavoidsoftinput.listeners.FocusedViewChangeListener
    public void setOnFocusListener(Function2<? super View, ? super View, Unit> listener) {
        this.onFocusListener = listener;
    }

    @Override // com.reactnativeavoidsoftinput.listeners.FocusedViewChangeListener
    public void registerFocusedViewChangeListener(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        rootView.getViewTreeObserver().addOnGlobalFocusChangeListener(this.mOnGlobalFocusChangeListener);
    }

    @Override // com.reactnativeavoidsoftinput.listeners.FocusedViewChangeListener
    public void unregisterFocusedViewChangeListener(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        rootView.getViewTreeObserver().removeOnGlobalFocusChangeListener(this.mOnGlobalFocusChangeListener);
    }
}
