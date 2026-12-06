package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4770q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4798r3 f6650a;

    public C4770q3(C4798r3 c4798r3) {
        this.f6650a = c4798r3;
    }

    public final void a(boolean z) {
        C4758pj c4758pj;
        if (z && (c4758pj = (C4758pj) this.f6650a.k.get()) != null) {
            Ej.h1.getClass();
            c4758pj.a(C4615kj.a("IN_NATIVE_BROWSER", "onInteraction"));
        }
        C4758pj c4758pj2 = (C4758pj) this.f6650a.k.get();
        if (c4758pj2 != null) {
            Ej.h1.getClass();
            c4758pj2.a(C4615kj.a("IN_NATIVE_BROWSER", "onClose"));
        }
        String str = "Session ended: didUserInteract=" + z;
    }
}
