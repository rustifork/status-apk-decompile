package io.bidmachine.media3.exoplayer.source.preload;

import io.bidmachine.media3.common.MediaItem;

/* JADX INFO: loaded from: classes4.dex */
public interface PreloadManagerListener {
    default void onCompleted(MediaItem mediaItem) {
    }

    default void onError(PreloadException preloadException) {
    }
}
