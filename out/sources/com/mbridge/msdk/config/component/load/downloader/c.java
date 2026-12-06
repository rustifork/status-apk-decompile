package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: compiled from: DownloadResponse.java */
/* JADX INFO: loaded from: classes13.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f7073a;
    private boolean b;
    private boolean c;

    public a a() {
        return this.f7073a;
    }

    public boolean b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public void a(a aVar) {
        this.f7073a = aVar;
        b(false);
    }

    public void b(boolean z) {
        this.c = z;
    }

    public void a(Exception exc) {
        a(new a(exc));
    }

    public void a(boolean z) {
        this.b = z;
    }
}
