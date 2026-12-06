package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.nj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4701nj implements InterfaceC4594k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ej f6600a;

    public C4701nj(Ej ej) {
        this.f6600a = ej;
    }

    public final void a(Float f) {
        this.f6600a.h("window.mraidview.broadcastEvent('audioVolumeChange', " + f + ");");
    }
}
