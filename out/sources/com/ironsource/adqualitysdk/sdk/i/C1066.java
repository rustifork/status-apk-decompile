package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ṝ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1066 extends RelativeLayout {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1005 f3135;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ boolean f3136;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1066(C1005 c1005, Context context, boolean z) {
        super(context);
        this.f3135 = c1005;
        this.f3136 = z;
    }

    @Override // android.view.View
    public final int getVisibility() {
        if (this.f3136) {
            return 4;
        }
        return super.getVisibility();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C1005.m11157(this.f3135, motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
