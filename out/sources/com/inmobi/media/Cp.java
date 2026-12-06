package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Cp implements InterfaceC4872tl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dp f5813a;

    public Cp(Dp dp) {
        this.f5813a = dp;
    }

    @Override // com.inmobi.media.InterfaceC4872tl
    public final void a(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Surface surface2 = new Surface(surface);
        Dp dp = this.f5813a;
        dp.g = surface2;
        MediaPlayer mediaPlayer = dp.b;
        Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
        try {
            mediaPlayer.setSurface(surface2);
        } catch (IllegalStateException unused) {
        }
        this.f5813a.a();
        InterfaceC4901ul interfaceC4901ul = this.f5813a.h;
        if (interfaceC4901ul != null) {
            interfaceC4901ul.c();
        }
    }

    @Override // com.inmobi.media.InterfaceC4872tl
    public final void a() {
        Surface surface = this.f5813a.g;
        if (surface != null) {
            surface.release();
        }
        Dp dp = this.f5813a;
        dp.g = null;
        MediaPlayer mediaPlayer = dp.b;
        Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
        try {
            mediaPlayer.setSurface(null);
        } catch (IllegalStateException unused) {
        }
        this.f5813a.a();
    }
}
