package io.bidmachine.rendering.internal.adform.video.player.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import io.bidmachine.rendering.model.Error;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class a extends io.bidmachine.rendering.internal.adform.video.player.a {
    private final Context l;
    private final MediaPlayer m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.adform.video.player.media.b f10928n;
    private float o = 1.0f;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.video.player.media.a$a, reason: collision with other inner class name */
    protected class C1811a implements io.bidmachine.rendering.internal.adform.video.player.media.c {
        protected C1811a() {
        }

        @Override // io.bidmachine.rendering.internal.adform.video.player.media.c
        public void a() {
            if (a.this.C()) {
                a.this.b(new Error("Surface Destroyed"));
            }
        }
    }

    protected class b implements MediaPlayer.OnCompletionListener {
        protected b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            a.this.I();
        }
    }

    protected class c implements MediaPlayer.OnErrorListener {
        protected c() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            a.this.a(new Error("MediaPlayer - onError (what - " + i + ", extra - " + i2 + ")"));
            return true;
        }
    }

    protected class d implements MediaPlayer.OnPreparedListener {
        protected d() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            mediaPlayer.seekTo(1);
            a.this.s();
        }
    }

    protected class e implements MediaPlayer.OnSeekCompleteListener {
        protected e() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            a aVar = a.this;
            aVar.b(aVar.o());
        }
    }

    public a(Context context) {
        this.l = context.getApplicationContext();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.m = mediaPlayer;
        mediaPlayer.setLooping(false);
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        mediaPlayer.setOnPreparedListener(new d());
        mediaPlayer.setOnErrorListener(new c());
        mediaPlayer.setOnSeekCompleteListener(new e());
        mediaPlayer.setOnCompletionListener(new b());
        io.bidmachine.rendering.internal.adform.video.player.media.b bVar = new io.bidmachine.rendering.internal.adform.video.player.media.b(context);
        this.f10928n = bVar;
        bVar.setListener(new C1811a());
        bVar.setMediaPlayer(mediaPlayer);
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    public float c() {
        return this.o;
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a, io.bidmachine.rendering.internal.adform.video.player.b
    public void destroy() {
        super.destroy();
        this.f10928n.a();
        this.m.reset();
        this.m.release();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected boolean e() {
        return this.m.isPlaying();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected boolean g() {
        return false;
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void h() {
        this.m.pause();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void i() {
        this.m.start();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void k() {
        this.m.prepareAsync();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.b
    public View l() {
        return this.f10928n;
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void m() {
        this.m.stop();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void y() {
        super.y();
        q();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void z() {
        super.z();
        r();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void c(float f) {
        this.o = f;
        super.c(f);
        b(f);
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void b(Uri uri) throws IOException {
        this.m.reset();
        this.m.setDataSource(this.l, uri);
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void a(float f) {
        this.m.setVolume(f, f);
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected long a() {
        return this.m.getCurrentPosition();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected long b() {
        return this.m.getDuration();
    }

    @Override // io.bidmachine.rendering.internal.adform.video.player.a
    protected void a(long j) {
        this.m.seekTo((int) j);
    }
}
