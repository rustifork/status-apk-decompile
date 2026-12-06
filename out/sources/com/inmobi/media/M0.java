package com.inmobi.media;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes13.dex */
public final class M0 implements Wh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N0 f6019a;
    public final /* synthetic */ Q2 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ C4730oj d;

    public M0(N0 n0, Q2 q2, boolean z, C4730oj c4730oj) {
        this.f6019a = n0;
        this.b = q2;
        this.c = z;
        this.d = c4730oj;
    }

    @Override // com.inmobi.media.Wh
    public final void a(Object obj) {
        this.f6019a.a((Bitmap) obj, this.b, this.c, this.d);
    }

    @Override // com.inmobi.media.Wh
    public final void onError(Exception exc) {
        this.f6019a.a(exc, this.b);
    }
}
