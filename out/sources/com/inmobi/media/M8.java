package com.inmobi.media;

import com.inmobi.media.videoPlayer.model.HtmlVideoPlaybackState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class M8 extends AbstractC4451eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HtmlVideoPlaybackState f6024a;
    public final int b;

    public M8(HtmlVideoPlaybackState videoReadyEvent, int i) {
        Intrinsics.checkNotNullParameter(videoReadyEvent, "videoReadyEvent");
        this.f6024a = videoReadyEvent;
        this.b = i;
    }
}
