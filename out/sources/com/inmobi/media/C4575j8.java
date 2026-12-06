package com.inmobi.media;

import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import com.google.common.collect.ImmutableList;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: com.inmobi.media.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4575j8 implements Player.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6505a;

    public C4575j8(C4803r8 c4803r8) {
        this.f6505a = c4803r8;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsLoadingChanged(boolean z) {
        super.onIsLoadingChanged(z);
        if (z) {
            this.f6505a.m.setVisibility(0);
        } else {
            this.f6505a.m.setVisibility(8);
        }
        if (this.f6505a.f6679n.getPlaybackState() == 3 && this.f6505a.f6679n.getBufferedPercentage() == 100) {
            this.f6505a.a(A8.f5761a);
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i) {
        super.onPlaybackStateChanged(i);
        if (i == 4) {
            Y9 y9 = this.f6505a.b;
            if (y9 != null) {
                ((Z9) y9).b("HtmlMediaPlayer", "Playback ended");
            }
            V6 v6 = this.f6505a.x;
            if (v6.g != 2) {
                v6.g = 2;
                BuildersKt__Builders_commonKt.launch$default(v6.b, Dispatchers.getMain().getImmediate(), null, new R6(v6, v6.f6224a.getDuration(), null), 2, null);
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Y9 y9 = this.f6505a.b;
        if (y9 != null) {
            ((Z9) y9).a("HtmlMediaPlayer", "Playback error: " + error.getErrorCodeName(), error);
        }
        this.f6505a.j.set(Kh.g);
        C4803r8 c4803r8 = this.f6505a;
        int i = error.errorCode;
        String errorCodeName = error.getErrorCodeName();
        Intrinsics.checkNotNullExpressionValue(errorCodeName, "getErrorCodeName(...)");
        c4803r8.a(new O8(errorCodeName));
        this.f6505a.g();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTracksChanged(Tracks tracks) {
        Tracks.Group next;
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        ImmutableList<Tracks.Group> groups = tracks.getGroups();
        Intrinsics.checkNotNullExpressionValue(groups, "getGroups(...)");
        Iterator<Tracks.Group> it = groups.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getType() == 2) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Tracks.Group group = next;
        if (group != null) {
            C4803r8 c4803r8 = this.f6505a;
            int i = group.getMediaTrackGroup().length;
            for (int i2 = 0; i2 < i; i2++) {
                Format format = group.getMediaTrackGroup().getFormat(i2);
                Intrinsics.checkNotNullExpressionValue(format, "getFormat(...)");
                Y9 y9 = c4803r8.b;
                if (y9 != null) {
                    Z9 z9 = (Z9) y9;
                    z9.b("HtmlMediaPlayer", "Metadata loaded: " + format.width + VastAttributes.HORIZONTAL_POSITION + format.height + ", " + format.sampleMimeType);
                }
                c4803r8.a(N8.f6050a);
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVideoSizeChanged(VideoSize videoSize) {
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Y9 y9 = this.f6505a.b;
        if (y9 != null) {
            Z9 z9 = (Z9) y9;
            z9.b("HtmlMediaPlayer", "onVideoSizeChanged: width=" + videoSize.width + ", height=" + videoSize.height + ", ratio=" + videoSize.pixelWidthHeightRatio);
        }
        C4803r8 c4803r8 = this.f6505a;
        int i = videoSize.width;
        c4803r8.getClass();
        this.f6505a.getClass();
        this.f6505a.z.d.a(videoSize.width, videoSize.height);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVolumeChanged(float f) {
        super.onVolumeChanged(f);
        if (f == 0.0f || f == 1.0f) {
            return;
        }
        C4803r8 c4803r8 = this.f6505a;
        boolean z = c4803r8.y.e;
        c4803r8.a(new C4593jq());
    }
}
