package com.revenuecat.purchases.ui.revenuecatui.components.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.MediaController;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.sun.jna.Callback;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0002EFB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\b\u0010%\u001a\u00020\u0014H\u0002J\b\u0010&\u001a\u00020\bH\u0016J\b\u0010'\u001a\u00020\bH\u0016J\b\u0010(\u001a\u00020\bH\u0016J\b\u0010)\u001a\u00020\u001bH\u0016J\b\u0010*\u001a\u00020\u001bH\u0016J\b\u0010+\u001a\u00020\u001bH\u0016J\b\u0010,\u001a\u00020\u001bH\u0016J\u0006\u0010-\u001a\u00020.J\b\u0010/\u001a\u00020\bH\u0016J\b\u00100\u001a\u00020\u0014H\u0014J\b\u00101\u001a\u00020\u0014H\u0016J\b\u00102\u001a\u00020\u0014H\u0002J\u0006\u00103\u001a\u00020\u0014J\u0010\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u001bH\u0002J\u0010\u00106\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u001bH\u0016J\u000e\u00108\u001a\u00020\u00142\u0006\u00109\u001a\u00020\bJ\u000e\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\bJ\u0016\u0010<\u001a\u00020\u00142\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013J\u000e\u0010>\u001a\u00020\u00142\u0006\u0010?\u001a\u00020.J\u000e\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u001dJ\u000e\u0010B\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!J\b\u0010C\u001a\u00020\u0014H\u0016J\u0006\u0010D\u001a\u00020\u0014R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView;", "Landroid/widget/FrameLayout;", "Landroid/widget/MediaController$MediaPlayerControl;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "showControls", "", "muteAudio", "(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)V", "autoStart", "controller", "Landroid/widget/MediaController;", "firstFrameRendered", "layoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "looping", "onReadyCallback", "Lkotlin/Function0;", "", "player", "Landroid/media/MediaPlayer;", "prepared", "released", "resumePlayWhenReady", "resumePosMs", "", "scaleType", "Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;", "texture", "Landroid/view/TextureView;", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "videoHeight", "videoWidth", "viewTreeObserverListening", "applySizing", "canPause", "canSeekBackward", "canSeekForward", "getAudioSessionId", "getBufferPercentage", "getCurrentPosition", "getDuration", "getPlaybackState", "Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;", "isPlaying", "onDetachedFromWindow", CampaignEx.JSON_NATIVE_VIDEO_PAUSE, "prepareIfNeeded", "release", "safeSeekTo", ViewProps.POSITION, "seekTo", "pos", "setAutoStart", "enabled", "setLooping", "loop", "setOnReadyCallback", Callback.METHOD_NAME, "setPlaybackState", "state", "setScaleType", "type", "setVideoURI", "start", "startIfNeeded", "PlaybackState", "ScaleType", "revenuecatui_defaultsBc8Release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TextureVideoView extends FrameLayout implements MediaController.MediaPlayerControl {
    private boolean autoStart;
    private MediaController controller;
    private boolean firstFrameRendered;
    private final ViewTreeObserver.OnGlobalLayoutListener layoutListener;
    private boolean looping;
    private final boolean muteAudio;
    private Function0<Unit> onReadyCallback;
    private final MediaPlayer player;
    private boolean prepared;
    private boolean released;
    private boolean resumePlayWhenReady;
    private int resumePosMs;
    private ScaleType scaleType;
    private final boolean showControls;
    private final TextureView texture;
    private Uri uri;
    private int videoHeight;
    private int videoWidth;
    private boolean viewTreeObserverListening;

    /* JADX INFO: compiled from: VideoView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$ScaleType;", "", "(Ljava/lang/String;I)V", "FIT", "FILL", "revenuecatui_defaultsBc8Release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum ScaleType {
        FIT,
        FILL
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextureVideoView(Context context, boolean z, boolean z2) {
        this(context, null, z, z2, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 0;
    }

    public /* synthetic */ TextureVideoView(Context context, AttributeSet attributeSet, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, z, z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureVideoView(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showControls = z;
        this.muteAudio = z2;
        TextureView textureView = new TextureView(context);
        this.texture = textureView;
        this.player = new MediaPlayer();
        this.autoStart = true;
        this.scaleType = ScaleType.FIT;
        this.layoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f$0.applySizing();
            }
        };
        setClipToPadding(true);
        setClipChildren(true);
        addView(textureView, new FrameLayout.LayoutParams(-1, -1, 17));
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture st, int w, int h) throws IOException {
                Intrinsics.checkNotNullParameter(st, "st");
                if (TextureVideoView.this.released) {
                    return;
                }
                TextureVideoView.this.player.setSurface(new Surface(st));
                if (!TextureVideoView.this.viewTreeObserverListening) {
                    TextureVideoView.this.getViewTreeObserver().addOnGlobalLayoutListener(TextureVideoView.this.layoutListener);
                    TextureVideoView.this.viewTreeObserverListening = true;
                }
                if (!TextureVideoView.this.prepared) {
                    TextureVideoView.this.prepareIfNeeded();
                    return;
                }
                TextureVideoView textureVideoView = TextureVideoView.this;
                textureVideoView.safeSeekTo(textureVideoView.resumePosMs);
                if (TextureVideoView.this.resumePlayWhenReady) {
                    TextureVideoView.this.start();
                }
                TextureVideoView.this.applySizing();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture st, int w, int h) {
                Intrinsics.checkNotNullParameter(st, "st");
                TextureVideoView.this.applySizing();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture st) {
                Intrinsics.checkNotNullParameter(st, "st");
                if (TextureVideoView.this.released) {
                    return true;
                }
                TextureVideoView textureVideoView = TextureVideoView.this;
                textureVideoView.resumePlayWhenReady = textureVideoView.isPlaying();
                TextureVideoView textureVideoView2 = TextureVideoView.this;
                textureVideoView2.resumePosMs = textureVideoView2.getCurrentPosition();
                if (TextureVideoView.this.prepared) {
                    final TextureVideoView textureVideoView3 = TextureVideoView.this;
                    VideoViewKt.safely$default(new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$1$onSurfaceTextureDestroyed$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            textureVideoView3.player.pause();
                        }
                    }, null, 2, null);
                }
                TextureVideoView.this.player.setSurface(null);
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture st) {
                Intrinsics.checkNotNullParameter(st, "st");
                if (TextureVideoView.this.firstFrameRendered || !TextureVideoView.this.prepared) {
                    return;
                }
                TextureVideoView.this.firstFrameRendered = true;
                Function0 function0 = TextureVideoView.this.onReadyCallback;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        MediaController mediaController = new MediaController(context);
        mediaController.setMediaPlayer(this);
        if (z) {
            mediaController.setAnchorView(this);
            mediaController.setEnabled(true);
        }
        this.controller = mediaController;
        setOnClickListener(new View.OnClickListener() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextureVideoView._init_$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(TextureVideoView textureVideoView, View view) {
        MediaController mediaController;
        if (!textureVideoView.showControls || (mediaController = textureVideoView.controller) == null) {
            return;
        }
        mediaController.show();
    }

    /* JADX INFO: compiled from: VideoView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/revenuecat/purchases/ui/revenuecatui/components/video/TextureVideoView$PlaybackState;", "", "positionMs", "", "playWhenReady", "", "(IZ)V", "getPlayWhenReady", "()Z", "getPositionMs", "()I", "revenuecatui_defaultsBc8Release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class PlaybackState {
        public static final int $stable = 0;
        private final boolean playWhenReady;
        private final int positionMs;

        public PlaybackState(int i, boolean z) {
            this.positionMs = i;
            this.playWhenReady = z;
        }

        public final boolean getPlayWhenReady() {
            return this.playWhenReady;
        }

        public final int getPositionMs() {
            return this.positionMs;
        }
    }

    public final PlaybackState getPlaybackState() {
        int currentPosition;
        boolean zIsPlaying;
        if (this.prepared) {
            try {
                currentPosition = this.player.getCurrentPosition();
            } catch (Throwable unused) {
                currentPosition = this.resumePosMs;
            }
        } else {
            currentPosition = this.resumePosMs;
        }
        if (this.prepared) {
            try {
                zIsPlaying = this.player.isPlaying();
            } catch (Throwable unused2) {
                zIsPlaying = false;
            }
        } else {
            zIsPlaying = this.resumePlayWhenReady;
        }
        return new PlaybackState(currentPosition, zIsPlaying);
    }

    public final void setPlaybackState(PlaybackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.resumePosMs = state.getPositionMs();
        this.resumePlayWhenReady = state.getPlayWhenReady();
        if (this.prepared) {
            safeSeekTo(this.resumePosMs);
            if (this.resumePlayWhenReady) {
                start();
            } else {
                pause();
            }
        }
    }

    public final void setVideoURI(Uri uri) throws IOException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.prepared = false;
        this.firstFrameRendered = false;
        if (this.resumePosMs == 0) {
            this.resumePlayWhenReady = this.autoStart;
        }
        if (!this.texture.isAvailable() || this.released) {
            return;
        }
        prepareIfNeeded();
    }

    public final void setScaleType(ScaleType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.scaleType = type;
        applySizing();
    }

    public final void setLooping(boolean loop) {
        this.looping = loop;
        if (this.released) {
            return;
        }
        this.player.setLooping(loop);
    }

    public final void setAutoStart(boolean enabled) {
        this.autoStart = enabled;
    }

    public final void setOnReadyCallback(Function0<Unit> callback) {
        this.onReadyCallback = callback;
        if (!this.firstFrameRendered || callback == null) {
            return;
        }
        callback.invoke();
    }

    public final void release() {
        if (this.released) {
            return;
        }
        MediaController mediaController = this.controller;
        if (mediaController != null) {
            mediaController.hide();
        }
        VideoViewKt.safely$default(new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView.release.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextureVideoView.this.player.stop();
            }
        }, null, 2, null);
        VideoViewKt.safely$default(new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView.release.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextureVideoView.this.player.reset();
            }
        }, null, 2, null);
        this.player.release();
        this.released = true;
        if (this.viewTreeObserverListening) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.layoutListener);
            this.viewTreeObserverListening = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareIfNeeded() throws IOException {
        Unit unit;
        if (this.released) {
            return;
        }
        Uri uri = this.uri;
        if (uri != null) {
            this.prepared = false;
            this.player.reset();
            this.player.setDataSource(getContext(), uri);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            return;
        }
        this.player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$$ExternalSyntheticLambda2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                TextureVideoView.prepareIfNeeded$lambda$4(this.f$0, mediaPlayer);
            }
        });
        this.player.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$$ExternalSyntheticLambda3
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                TextureVideoView.prepareIfNeeded$lambda$5(this.f$0, mediaPlayer, i, i2);
            }
        });
        try {
            this.player.prepareAsync();
        } catch (IllegalStateException e) {
            if (!this.released) {
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareIfNeeded$lambda$4(TextureVideoView textureVideoView, final MediaPlayer mediaPlayer) {
        MediaController mediaController;
        if (textureVideoView.released) {
            return;
        }
        textureVideoView.prepared = true;
        textureVideoView.videoWidth = mediaPlayer.getVideoWidth();
        textureVideoView.videoHeight = mediaPlayer.getVideoHeight();
        mediaPlayer.setLooping(textureVideoView.looping);
        if (textureVideoView.muteAudio) {
            VideoViewKt.safely(new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$prepareIfNeeded$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    mediaPlayer.setVolume(0.0f, 0.0f);
                }
            }, new Function1<Exception, String>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView$prepareIfNeeded$2$2
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return "Could not mute audio: " + e.getMessage();
                }
            });
        }
        textureVideoView.applySizing();
        int i = textureVideoView.resumePosMs;
        if (i > 0) {
            textureVideoView.safeSeekTo(i);
        } else if (i == 0) {
            textureVideoView.safeSeekTo(1);
        }
        if (textureVideoView.autoStart || textureVideoView.resumePlayWhenReady) {
            textureVideoView.start();
        }
        if (!textureVideoView.showControls || (mediaController = textureVideoView.controller) == null) {
            return;
        }
        mediaController.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareIfNeeded$lambda$5(TextureVideoView textureVideoView, MediaPlayer mediaPlayer, int i, int i2) {
        if (textureVideoView.released) {
            return;
        }
        textureVideoView.videoWidth = i;
        textureVideoView.videoHeight = i2;
        textureVideoView.applySizing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applySizing() {
        if (this.released || getWidth() == 0 || getHeight() == 0 || this.videoWidth == 0 || this.videoHeight == 0) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f = width;
        float f2 = height;
        float f3 = f / f2;
        float f4 = this.videoWidth / this.videoHeight;
        ViewGroup.LayoutParams layoutParams = this.texture.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (this.scaleType == ScaleType.FIT) {
            if (f4 > f3) {
                layoutParams2.width = width;
                layoutParams2.height = (int) (f / f4);
            } else {
                layoutParams2.height = height;
                layoutParams2.width = (int) (f2 * f4);
            }
        } else if (f4 > f3) {
            layoutParams2.height = height;
            layoutParams2.width = (int) (f2 * f4);
        } else {
            layoutParams2.width = width;
            layoutParams2.height = (int) (f / f4);
        }
        layoutParams2.gravity = 17;
        this.texture.setLayoutParams(layoutParams2);
        this.texture.setVisibility(0);
        this.texture.setAlpha(1.0f);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void safeSeekTo(final int position) {
        VideoViewKt.safely$default(new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView.safeSeekTo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (!TextureVideoView.this.prepared || position <= 0) {
                    return;
                }
                TextureVideoView.this.player.seekTo(position);
            }
        }, null, 2, null);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        if (!this.prepared || this.released) {
            return;
        }
        VideoViewKt.safely$default(new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView.start.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextureVideoView.this.player.start();
            }
        }, null, 2, null);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        if (!this.prepared || this.released) {
            return;
        }
        VideoViewKt.safely$default(new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.video.TextureVideoView.pause.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextureVideoView.this.player.pause();
            }
        }, null, 2, null);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (!this.prepared || this.released) {
            return 0;
        }
        return this.player.getDuration();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return (!this.prepared || this.released) ? this.resumePosMs : this.player.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int pos) {
        this.resumePosMs = pos;
        safeSeekTo(pos);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.prepared && !this.released && this.player.isPlaying();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return this.player.getAudioSessionId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    public final void startIfNeeded() {
        if (!this.prepared || this.released || this.player.isPlaying() || !this.autoStart) {
            return;
        }
        start();
    }
}
