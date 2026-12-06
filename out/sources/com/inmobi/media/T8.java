package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class T8 implements InterfaceC4872tl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U8 f6181a;

    public T8(U8 u8) {
        this.f6181a = u8;
    }

    @Override // com.inmobi.media.InterfaceC4872tl
    public final void a(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Surface surface2 = new Surface(surface);
        U8 u8 = this.f6181a;
        Surface surface3 = u8.e;
        if (surface3 != null) {
            surface3.release();
        }
        u8.e = surface2;
        InterfaceC4901ul interfaceC4901ul = this.f6181a.f;
        if (interfaceC4901ul != null) {
            interfaceC4901ul.c();
        }
    }

    @Override // com.inmobi.media.InterfaceC4872tl
    public final void a() {
        this.f6181a.b.clearVideoSurface();
        this.f6181a.b.setVideoSurface(null);
        Surface surface = this.f6181a.e;
        if (surface != null) {
            surface.release();
        }
        this.f6181a.e = null;
    }
}
