package io.bidmachine.rendering.internal.adform.video.player.media;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.widget.FrameLayout;
import io.bidmachine.rendering.internal.adform.video.player.e;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.view.a f10934a;
    private c b;
    private MediaPlayer c;
    private Surface d;

    private final class a implements MediaPlayer.OnVideoSizeChangedListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            b.this.setVideoAspectRatio(i / i2);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.video.player.media.b$b, reason: collision with other inner class name */
    private final class C1812b implements e {
        public C1812b() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
            b bVar = b.this;
            Surface surface = new Surface(surfaceTexture);
            b.this.a(surface);
            bVar.d = surface;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
            c listener = b.this.getListener();
            if (listener == null) {
                return false;
            }
            listener.a();
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        io.bidmachine.rendering.internal.view.a aVar = new io.bidmachine.rendering.internal.view.a(context);
        aVar.setSurfaceTextureListener(new C1812b());
        this.f10934a = aVar;
        addView(aVar, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    public final c getListener() {
        return this.b;
    }

    public final void setListener(c cVar) {
        this.b = cVar;
    }

    public final void setMediaPlayer(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            setVideoAspectRatio(mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight());
            mediaPlayer.setOnVideoSizeChangedListener(new a());
        } else {
            mediaPlayer = null;
        }
        this.c = mediaPlayer;
    }

    public final void setVideoAspectRatio(float f) {
        this.f10934a.setVideoAspectRatio(f);
    }

    private final void b() {
        Surface surface = this.d;
        if (surface != null) {
            surface.release();
        }
        this.d = null;
    }

    public final void a() {
        a(null);
        b();
        this.c = null;
        this.f10934a.setSurfaceTextureListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit a(Surface surface) {
        try {
            MediaPlayer mediaPlayer = this.c;
            if (mediaPlayer == null) {
                return null;
            }
            mediaPlayer.setSurface(surface);
            return Unit.INSTANCE;
        } catch (Throwable unused) {
            return null;
        }
    }
}
