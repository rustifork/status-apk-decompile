package com.mbridge.msdk.config.component.load.downloader.core;

/* JADX INFO: compiled from: ExecutorManager.java */
/* JADX INFO: loaded from: classes13.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f7089a;

    /* JADX INFO: compiled from: ExecutorManager.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f7090a = new i();
    }

    public static i b() {
        return b.f7090a;
    }

    public void a(int i) {
        this.f7089a = new com.mbridge.msdk.config.component.load.downloader.core.a(i);
    }

    private i() {
    }

    public j a() {
        if (this.f7089a == null) {
            this.f7089a = new com.mbridge.msdk.config.component.load.downloader.core.a(10);
        }
        return this.f7089a;
    }
}
