package com.inmobi.media;

import android.widget.FrameLayout;
import androidx.media3.exoplayer.ExoPlayer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.t8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4859t8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5 f6724a;
    public final C8 b;
    public final ExoPlayer c;
    public final Y9 d;
    public InterfaceC4872tl e;
    public C4407d8 f;

    public C4859t8(I5 textureView, C8 parentView, ExoPlayer mediaPlayer, Y9 y9) {
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        this.f6724a = textureView;
        this.b = parentView;
        this.c = mediaPlayer;
        this.d = y9;
    }

    public final void a(int i, int i2) {
        Y9 y9 = this.d;
        if (y9 != null) {
            ((Z9) y9).a("HtmlPlayerTextureManager", "Video Size Changed: " + i + " x " + i2);
        }
        int i3 = this.c.getVideoSize().width;
        int i4 = this.c.getVideoSize().height;
        if (i4 == 0) {
            this.f6724a.setAspectRatio(1.0f);
        } else {
            this.f6724a.setAspectRatio(i3 / i4);
        }
    }

    public final void a(InterfaceC4872tl surfaceTextureListener) {
        Intrinsics.checkNotNullParameter(surfaceTextureListener, "surfaceTextureListener");
        this.e = surfaceTextureListener;
        this.f6724a.setOnPositionChangeListener(this.f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.b.addView(this.f6724a, layoutParams);
        int i = this.c.getVideoSize().width;
        int i2 = this.c.getVideoSize().height;
        if (i2 == 0) {
            this.f6724a.setAspectRatio(1.0f);
        } else {
            this.f6724a.setAspectRatio(i / i2);
        }
        this.f6724a.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC4831s8(this));
    }
}
