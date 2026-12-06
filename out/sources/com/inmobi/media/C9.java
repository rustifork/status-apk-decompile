package com.inmobi.media;

import android.view.ViewTreeObserver;
import com.inmobi.ads.InMobiAudio;

/* JADX INFO: loaded from: classes13.dex */
public final class C9 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InMobiAudio f5803a;

    public C9(InMobiAudio inMobiAudio) {
        this.f5803a = inMobiAudio;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        try {
            this.f5803a.f = AbstractC4487g4.b(r0.getMeasuredWidth() / AbstractC4601k6.b());
            this.f5803a.g = AbstractC4487g4.b(r0.getMeasuredHeight() / AbstractC4601k6.b());
            if (InMobiAudio.access$hasValidSize(this.f5803a)) {
                this.f5803a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        } catch (Exception e) {
            Kc.a((byte) 1, "InMobiAudio", "InMobiAudio$1.onGlobalLayout() handler threw unexpected error");
            String str = "InMobiAudio$1.onGlobalLayout() handler threw unexpected error: " + e.getMessage();
        }
    }
}
