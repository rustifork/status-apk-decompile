package com.inmobi.media;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.p9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4748p9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6633a;
    public final int b;
    public final int c;
    public long d;

    public C4748p9(View mToken, int i, int i2) {
        Intrinsics.checkNotNullParameter(mToken, "mToken");
        this.f6633a = mToken;
        this.b = i;
        this.c = i2;
        this.d = Long.MAX_VALUE;
    }
}
