package com.inmobi.media;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

/* JADX INFO: renamed from: com.inmobi.media.nb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC4693nb implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f6593a;
    public final Y9 b;
    public int c;
    public int d;
    public final CompletableDeferred e;

    public ViewTreeObserverOnGlobalLayoutListenerC4693nb(FrameLayout view, Y9 y9) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f6593a = view;
        this.b = y9;
        this.e = CompletableDeferredKt.CompletableDeferred(Unit.INSTANCE);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        try {
            Y9 y9 = this.b;
            if (y9 != null) {
                String str = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((Z9) y9).a(str, "close called");
            }
            this.c = AbstractC4487g4.b(this.f6593a.getWidth() / AbstractC4601k6.b());
            this.d = AbstractC4487g4.b(this.f6593a.getHeight() / AbstractC4601k6.b());
            this.f6593a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4665mb(this, null), 3, null);
        } catch (Exception e) {
            Y9 y92 = this.b;
            if (y92 != null) {
                String str2 = AbstractC4918vb.f6770a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y92).b(str2, "SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); " + e.getMessage());
            }
        }
    }
}
