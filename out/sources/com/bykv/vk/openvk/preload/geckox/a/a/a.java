package com.bykv.vk.openvk.preload.geckox.a.a;

/* JADX INFO: compiled from: CacheConfig.java */
/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f5275a;
    final c b;
    private final b c;

    /* synthetic */ a(C0207a c0207a, byte b) {
        this(c0207a);
    }

    private a(C0207a c0207a) {
        this.f5275a = c0207a.f5276a;
        this.c = c0207a.b;
        this.b = c0207a.c;
    }

    public final b a() {
        return this.c;
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheConfig.java */
    public static final class C0207a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5276a;
        private b b = b.f5277a;
        private c c;

        public final C0207a a() {
            this.f5276a = 20;
            return this;
        }

        public final C0207a a(b bVar) {
            if (bVar == null) {
                bVar = b.f5277a;
            }
            this.b = bVar;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }
    }
}
