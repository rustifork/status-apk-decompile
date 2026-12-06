package com.posthog.android.replay;

import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogReplayBufferDelegate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/posthog/android/replay/PostHogReplayBufferDelegate;", "", "isBuffering", "", "()Z", "onReplayBufferSnapshot", "", "replayQueue", "Lcom/posthog/android/replay/PostHogReplayQueue;", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogReplayBufferDelegate {
    boolean isBuffering();

    void onReplayBufferSnapshot(PostHogReplayQueue replayQueue);
}
