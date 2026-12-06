package com.inmobi.media.videoPlayer.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.a.a.h.a;
import com.inmobi.media.P8;
import io.bidmachine.unified.UnifiedMediationParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019¨\u0006\""}, d2 = {"Lcom/inmobi/media/videoPlayer/model/HtmlVideoPlaybackState;", "", "<init>", "()V", TypedValues.TransitionType.S_DURATION, "", "getDuration", "()F", "setDuration", "(F)V", a.b, "getTime", "setTime", "latency", "", "getLatency", "()Ljava/lang/Long;", "setLatency", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", UnifiedMediationParams.KEY_VIDEO_URL, "", "getVideoUrl", "()Ljava/lang/String;", "setVideoUrl", "(Ljava/lang/String;)V", "isMuted", "", "()Z", "setMuted", "(Z)V", "state", "getState", "setState", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HtmlVideoPlaybackState {
    private float duration;
    private boolean isMuted;
    private Long latency;
    private String state;
    private float time;
    private String videoUrl;

    public HtmlVideoPlaybackState() {
        P8[] p8Arr = P8.f6091a;
        this.state = "loading";
    }

    public final float getDuration() {
        return this.duration;
    }

    public final Long getLatency() {
        return this.latency;
    }

    public final String getState() {
        return this.state;
    }

    public final float getTime() {
        return this.time;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    /* JADX INFO: renamed from: isMuted, reason: from getter */
    public final boolean getIsMuted() {
        return this.isMuted;
    }

    public final void setDuration(float f) {
        this.duration = f;
    }

    public final void setLatency(Long l) {
        this.latency = l;
    }

    public final void setMuted(boolean z) {
        this.isMuted = z;
    }

    public final void setState(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.state = str;
    }

    public final void setTime(float f) {
        this.time = f;
    }

    public final void setVideoUrl(String str) {
        this.videoUrl = str;
    }
}
