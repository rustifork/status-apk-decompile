package com.inmobi.media;

import android.view.Surface;

/* JADX INFO: renamed from: com.inmobi.media.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4747p8 implements InterfaceC4901ul {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6632a;

    public C4747p8(C4803r8 c4803r8) {
        this.f6632a = c4803r8;
    }

    @Override // com.inmobi.media.InterfaceC4901ul
    public final void a() {
        this.f6632a.e();
    }

    @Override // com.inmobi.media.InterfaceC4901ul
    public final void b() {
        this.f6632a.d();
    }

    @Override // com.inmobi.media.InterfaceC4901ul
    public final void c() {
        Surface surface;
        C4803r8 c4803r8 = this.f6632a;
        if (c4803r8.o != null) {
            U8 u8 = c4803r8.z;
            if (u8.g || (surface = u8.e) == null) {
                return;
            }
            u8.g = true;
            u8.b.setVideoSurface(surface);
        }
    }
}
