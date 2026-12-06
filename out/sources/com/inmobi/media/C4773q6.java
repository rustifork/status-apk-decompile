package com.inmobi.media;

import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.q6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4773q6 extends Iq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout.LayoutParams f6651a;

    public C4773q6(RelativeLayout.LayoutParams layoutParams) {
        this.f6651a = layoutParams;
    }

    @Override // com.inmobi.media.Iq
    public final void a(Hg orientation, Kq finalInsets) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(finalInsets, "finalInsets");
        AbstractC4487g4.a(finalInsets, this.f6651a, orientation);
    }
}
