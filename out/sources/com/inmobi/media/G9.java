package com.inmobi.media;

import android.view.ViewTreeObserver;
import com.inmobi.ads.InMobiBanner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class G9 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InMobiBanner f5890a;

    public G9(InMobiBanner inMobiBanner) {
        this.f5890a = inMobiBanner;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Z9 z9;
        try {
            if (!this.f5890a.c()) {
                InMobiBanner.access$captureStandardBannerSize(this.f5890a, AbstractC4487g4.b(r0.getMeasuredWidth() / AbstractC4601k6.b()), AbstractC4487g4.b(this.f5890a.getMeasuredHeight() / AbstractC4601k6.b()));
            }
            if (this.f5890a.c()) {
                this.f5890a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        } catch (Exception e) {
            A2 mAdManager = this.f5890a.getMAdManager();
            if (mAdManager == null || (z9 = mAdManager.f) == null) {
                return;
            }
            String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            z9.a(strAccess$getTAG$cp, "InMobiBanner$1.onGlobalLayout() handler threw unexpected error: ", e);
        }
    }
}
