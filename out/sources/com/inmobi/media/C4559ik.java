package com.inmobi.media;

import android.os.Bundle;
import androidx.browser.customtabs.EngagementSignalsCallback;

/* JADX INFO: renamed from: com.inmobi.media.ik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4559ik implements EngagementSignalsCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4713o3 f6495a;
    public final C4742p3 b;
    public final C4770q3 c;

    public C4559ik(C4713o3 c4713o3, C4742p3 c4742p3, C4770q3 c4770q3) {
        this.f6495a = c4713o3;
        this.b = c4742p3;
        this.c = c4770q3;
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onGreatestScrollPercentageIncreased(int i, Bundle bundle) {
        try {
            this.b.a(i);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onSessionEnded(boolean z, Bundle bundle) {
        try {
            this.c.a(z);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onVerticalScrollEvent(boolean z, Bundle bundle) {
        try {
            C4798r3 c4798r3 = this.f6495a.f6609a;
            if (c4798r3.j) {
                return;
            }
            c4798r3.j = true;
            C4758pj c4758pj = (C4758pj) c4798r3.k.get();
            if (c4758pj != null) {
                Ej.h1.getClass();
                c4758pj.a(C4615kj.a("IN_NATIVE_BROWSER", "onScroll"));
            }
        } catch (Exception unused) {
        }
    }
}
