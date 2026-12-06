package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ḷ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1056 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1005 f3117;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ ViewOnLayoutChangeListenerC1074 f3118;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1059 f3119;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f3120;

    public C1056(C1005 c1005, ViewGroup viewGroup, C1059 c1059, ViewOnLayoutChangeListenerC1074 viewOnLayoutChangeListenerC1074) {
        this.f3117 = c1005;
        this.f3120 = viewGroup;
        this.f3119 = c1059;
        this.f3118 = viewOnLayoutChangeListenerC1074;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1005 c1005 = this.f3117;
        ViewGroup viewGroup = this.f3120;
        C1059 c1059 = this.f3119;
        c1005.getClass();
        View.OnTouchListener onTouchListenerM11098 = AbstractC0937.m11098(viewGroup);
        if (!(onTouchListenerM11098 instanceof ViewOnTouchListenerC1244)) {
            viewGroup.setOnTouchListener(new ViewOnTouchListenerC1244(onTouchListenerM11098, c1059));
        }
        for (int i = 0; i < this.f3120.getChildCount(); i++) {
            View childAt = this.f3120.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                C1005 c10052 = this.f3117;
                ViewOnLayoutChangeListenerC1074 viewOnLayoutChangeListenerC1074 = this.f3118;
                c10052.getClass();
                new Handler(Looper.getMainLooper()).post(new C1056(c10052, (ViewGroup) childAt, new C1059(c10052), viewOnLayoutChangeListenerC1074));
            } else {
                C1005 c10053 = this.f3117;
                C1059 c10592 = this.f3119;
                c10053.getClass();
                View.OnTouchListener onTouchListenerM110982 = AbstractC0937.m11098(childAt);
                if (!(onTouchListenerM110982 instanceof ViewOnTouchListenerC1244)) {
                    childAt.setOnTouchListener(new ViewOnTouchListenerC1244(onTouchListenerM110982, c10592));
                }
            }
        }
        this.f3120.removeOnLayoutChangeListener(this.f3118);
        this.f3120.addOnLayoutChangeListener(this.f3118);
    }
}
