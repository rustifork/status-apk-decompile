package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.u8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4887u8 implements InterfaceC4542i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4942w8 f6745a;

    public C4887u8(C4942w8 c4942w8) {
        this.f6745a = c4942w8;
    }

    @Override // com.inmobi.media.InterfaceC4542i2
    public final void a() {
        this.f6745a.a();
    }

    @Override // com.inmobi.media.InterfaceC4542i2
    public final void b() {
        C4942w8 c4942w8 = this.f6745a;
        c4942w8.b.setVolume(1.0f);
        AbstractC4772q5.a(c4942w8.c, c4942w8.f6790a, new C4626l2(1.0f, false));
        c4942w8.e = false;
    }
}
