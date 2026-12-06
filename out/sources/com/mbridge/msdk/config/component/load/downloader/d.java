package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: compiled from: MBDownloadConfig.java */
/* JADX INFO: loaded from: classes13.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f7097a;
    private long b;
    private long c;
    private long d;
    private int e;
    private int f;
    private int g;

    /* JADX INFO: compiled from: MBDownloadConfig.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f7098a;
        private long b;
        private long c;
        private long d;
        private int e;
        private int f;
        private int g;

        public b() {
            this(null);
        }

        public b(d dVar) {
            this.f7098a = 20000L;
            this.b = 10L;
            this.c = 20000L;
            this.d = 20000L;
            this.e = 64;
            this.f = 20;
            this.g = 10;
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(dVar)) {
                this.c = dVar.c();
                this.f7098a = dVar.a();
                this.e = dVar.f();
                this.d = dVar.d();
                this.f = dVar.g();
                this.b = dVar.b();
                this.g = dVar.e();
            }
        }

        public d a() {
            return new d(this);
        }

        public b a(int i) {
            this.g = i;
            return this;
        }
    }

    public long a() {
        return this.f7097a;
    }

    public long b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    private d(b bVar) {
        this.f7097a = bVar.f7098a;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.b = bVar.b;
        this.g = bVar.g;
    }
}
