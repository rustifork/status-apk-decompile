package com.inmobi.media;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes13.dex */
public final class Am extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bm f5771a;
    public final /* synthetic */ byte b;

    public Am(Bm bm, byte b) {
        this.f5771a = bm;
        this.b = b;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f5771a.b(this.b);
    }
}
