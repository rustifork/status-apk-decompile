package com.inmobi.media;

import com.squareup.picasso.Callback;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4906v implements Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4960x f6760a;
    public final /* synthetic */ CancellableContinuationImpl b;

    public C4906v(C4960x c4960x, CancellableContinuationImpl cancellableContinuationImpl) {
        this.f6760a = c4960x;
        this.b = cancellableContinuationImpl;
    }

    @Override // com.squareup.picasso.Callback
    public final void onError(Exception exc) {
        Z9 z9 = this.f6760a.d;
        if (z9 != null) {
            z9.a("AdChoiceViewManager", "onError Called " + exc);
        }
        AbstractC4772q5.a(this.b, Boolean.FALSE);
    }

    @Override // com.squareup.picasso.Callback
    public final void onSuccess() {
        Z9 z9 = this.f6760a.d;
        if (z9 != null) {
            z9.a("AdChoiceViewManager", "onSuccess Called");
        }
        AbstractC4772q5.a(this.b, Boolean.TRUE);
    }
}
