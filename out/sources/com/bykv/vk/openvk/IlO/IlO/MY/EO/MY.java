package com.bykv.vk.openvk.IlO.IlO.MY.EO;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends com.bykv.vk.openvk.IlO.IlO.MY.EO.IlO {
    private volatile boolean Bc;
    private Surface Cc;
    private final IlO EO;
    private final MediaPlayer MY;
    private com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO tV;
    private final Object vCE;

    public MY() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.vCE = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.MY = mediaPlayer;
        }
        IlO(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.EO = new IlO(this);
        cl();
    }

    private void IlO(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable unused) {
                declaredField.setAccessible(false);
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void IlO(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.vCE) {
            try {
                if (!this.Bc && surfaceHolder != null && surfaceHolder.getSurface() != null && this.IlO) {
                    this.MY.setDisplay(surfaceHolder);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void IlO(Surface surface) {
        cL();
        this.Cc = surface;
        this.MY.setSurface(surface);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.MY my) throws Throwable {
        this.MY.setPlaybackParams(this.MY.getPlaybackParams().setSpeed(my.IlO()));
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public PlaybackParams Cc() throws IllegalStateException {
        return this.MY.getPlaybackParams();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void IlO(String str) throws Throwable {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.MY.setDataSource(uri.getPath());
        } else {
            this.MY.setDataSource(str);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void IlO(FileDescriptor fileDescriptor) throws Throwable {
        this.MY.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public synchronized void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        this.tV = com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(), eo);
        com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY.EO.IlO(eo);
        this.MY.setDataSource(this.tV);
    }

    private void zPa() {
        com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO ilO = this.tV;
        if (ilO != null) {
            try {
                ilO.close();
            } catch (Throwable unused) {
            }
            this.tV = null;
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void vCE() throws Throwable {
        this.MY.start();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void Bc() throws Throwable {
        this.MY.stop();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void lEW() throws Throwable {
        this.MY.pause();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void DmF() {
        MediaPlayer mediaPlayer = this.MY;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void MY(boolean z) throws Throwable {
        this.MY.setScreenOnWhilePlaying(z);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void IlO(long j, int i) throws Throwable {
        if (Build.VERSION.SDK_INT < 26) {
            this.MY.seekTo((int) j);
            return;
        }
        if (i == 0) {
            this.MY.seekTo((int) j, 0);
            return;
        }
        if (i == 1) {
            this.MY.seekTo((int) j, 1);
            return;
        }
        if (i == 2) {
            this.MY.seekTo((int) j, 2);
        } else if (i == 3) {
            this.MY.seekTo((int) j, 3);
        } else {
            this.MY.seekTo((int) j);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public long NV() {
        try {
            return this.MY.getCurrentPosition();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public long EV() {
        try {
            return this.MY.getDuration();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void rp() throws Throwable {
        synchronized (this.vCE) {
            if (!this.Bc) {
                this.MY.release();
                this.Bc = true;
                cL();
                zPa();
                IlO();
                cl();
            }
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void hp() throws Throwable {
        try {
            this.MY.reset();
        } catch (Throwable unused) {
        }
        zPa();
        IlO();
        cl();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void EO(boolean z) throws Throwable {
        this.MY.setLooping(z);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void tV(boolean z) throws Throwable {
        MediaPlayer mediaPlayer = this.MY;
        if (mediaPlayer == null) {
            return;
        }
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public int bWL() {
        MediaPlayer mediaPlayer = this.MY;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public int ea() {
        MediaPlayer mediaPlayer = this.MY;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    private void cl() {
        this.MY.setOnPreparedListener(this.EO);
        this.MY.setOnBufferingUpdateListener(this.EO);
        this.MY.setOnCompletionListener(this.EO);
        this.MY.setOnSeekCompleteListener(this.EO);
        this.MY.setOnVideoSizeChangedListener(this.EO);
        this.MY.setOnErrorListener(this.EO);
        this.MY.setOnInfoListener(this.EO);
    }

    private static class IlO implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        private final WeakReference<MY> IlO;

        public IlO(MY my) {
            this.IlO = new WeakReference<>(my);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                MY my = this.IlO.get();
                if (my != null) {
                    return my.MY(i, i2);
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                new Object[]{"onError: ", Integer.valueOf(i), Integer.valueOf(i2)};
                MY my = this.IlO.get();
                if (my != null) {
                    return my.IlO(i, i2);
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                MY my = this.IlO.get();
                if (my != null) {
                    my.IlO(i, i2, 1, 1);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                MY my = this.IlO.get();
                if (my != null) {
                    my.tV();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            try {
                MY my = this.IlO.get();
                if (my != null) {
                    my.IlO(i);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                MY my = this.IlO.get();
                if (my != null) {
                    my.EO();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                MY my = this.IlO.get();
                if (my != null) {
                    my.MY();
                }
            } catch (Throwable unused) {
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        cL();
    }

    private void cL() {
        try {
            Surface surface = this.Cc;
            if (surface != null) {
                surface.release();
                this.Cc = null;
            }
        } catch (Throwable unused) {
        }
    }
}
