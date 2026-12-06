package com.posthog.android.replay.internal;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NextDrawListener.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0004"}, d2 = {"isAliveAndAttachedToWindow", "", "Landroid/view/View;", "isAlive", "posthog-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NextDrawListenerKt {
    public static final boolean isAliveAndAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return isAlive(view) && view.isAttachedToWindow();
    }

    public static final boolean isAlive(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        return viewTreeObserver != null && viewTreeObserver.isAlive();
    }
}
