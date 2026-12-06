package com.inmobi.media;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Im {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ej f5946a;

    public Im(Ej mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.f5946a = mListener;
    }

    public final void a(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.f5946a.a(event.getX(), event.getY());
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f5946a.b(event.getX(), event.getY());
        }
    }
}
