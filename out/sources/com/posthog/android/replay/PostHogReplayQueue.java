package com.posthog.android.replay;

import com.posthog.PostHogConfig;
import com.posthog.PostHogEvent;
import com.posthog.internal.PostHogQueueInterface;
import com.posthog.internal.PostHogUtilsKt;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogReplayQueue.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0002H\u0016J\b\u0010#\u001a\u00020!H\u0016J\b\u0010$\u001a\u00020!H\u0016J\b\u0010%\u001a\u00020!H\u0016J\b\u0010&\u001a\u00020!H\u0016J\r\u0010'\u001a\u00020!H\u0000¢\u0006\u0002\b(J\r\u0010)\u001a\u00020!H\u0000¢\u0006\u0002\b*R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d¨\u0006+"}, d2 = {"Lcom/posthog/android/replay/PostHogReplayQueue;", "Lcom/posthog/internal/PostHogQueueInterface;", "Lcom/posthog/PostHogEvent;", "config", "Lcom/posthog/PostHogConfig;", "innerQueue", "replayStoragePrefix", "", "executor", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/posthog/PostHogConfig;Lcom/posthog/internal/PostHogQueueInterface;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V", "replayDir", "Ljava/io/File;", "bufferQueue", "Lcom/posthog/android/replay/PostHogReplayBufferQueue;", "bufferDelegate", "Lcom/posthog/android/replay/PostHogReplayBufferDelegate;", "getBufferDelegate$posthog_android_release", "()Lcom/posthog/android/replay/PostHogReplayBufferDelegate;", "setBufferDelegate$posthog_android_release", "(Lcom/posthog/android/replay/PostHogReplayBufferDelegate;)V", "bufferDurationMs", "", "getBufferDurationMs$posthog_android_release", "()Ljava/lang/Long;", "bufferDepth", "", "getBufferDepth$posthog_android_release", "()I", "depth", "getDepth$posthog_android_release", "add", "", "event", "flush", "start", "stop", "clear", "migrateBufferToQueue", "migrateBufferToQueue$posthog_android_release", "clearBuffer", "clearBuffer$posthog_android_release", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogReplayQueue implements PostHogQueueInterface<PostHogEvent> {
    private PostHogReplayBufferDelegate bufferDelegate;
    private final PostHogReplayBufferQueue bufferQueue;
    private final PostHogConfig config;
    private final ExecutorService executor;
    private final PostHogQueueInterface<PostHogEvent> innerQueue;
    private final File replayDir;

    public PostHogReplayQueue(PostHogConfig config, PostHogQueueInterface<PostHogEvent> innerQueue, String str, ExecutorService executor) {
        File file;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(innerQueue, "innerQueue");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.config = config;
        this.innerQueue = innerQueue;
        this.executor = executor;
        this.replayDir = str != null ? new File(str, config.getApiKey()) : null;
        if (str != null) {
            file = new File(str + "-buffer", config.getApiKey());
        } else {
            file = new File(System.getProperty("java.io.tmpdir"), "posthog-replay-buffer/" + config.getApiKey());
        }
        this.bufferQueue = new PostHogReplayBufferQueue(config, file);
    }

    /* JADX INFO: renamed from: getBufferDelegate$posthog_android_release, reason: from getter */
    public final PostHogReplayBufferDelegate getBufferDelegate() {
        return this.bufferDelegate;
    }

    public final void setBufferDelegate$posthog_android_release(PostHogReplayBufferDelegate postHogReplayBufferDelegate) {
        this.bufferDelegate = postHogReplayBufferDelegate;
    }

    public final Long getBufferDurationMs$posthog_android_release() {
        return this.bufferQueue.getBufferDurationMs();
    }

    public final int getBufferDepth$posthog_android_release() {
        return this.bufferQueue.getDepth();
    }

    public final int getDepth$posthog_android_release() {
        File[] fileArrListFiles;
        File file = this.replayDir;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return 0;
        }
        return fileArrListFiles.length;
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void add(final PostHogEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PostHogReplayBufferDelegate postHogReplayBufferDelegate = this.bufferDelegate;
        if (postHogReplayBufferDelegate == null || !postHogReplayBufferDelegate.isBuffering()) {
            this.innerQueue.add(event);
        } else {
            PostHogUtilsKt.executeSafely(this.executor, new Runnable() { // from class: com.posthog.android.replay.PostHogReplayQueue$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PostHogReplayQueue.add$lambda$1(this.f$0, event);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void add$lambda$1(PostHogReplayQueue postHogReplayQueue, PostHogEvent postHogEvent) {
        PostHogReplayBufferDelegate postHogReplayBufferDelegate = postHogReplayQueue.bufferDelegate;
        if (postHogReplayBufferDelegate != null && postHogReplayBufferDelegate.isBuffering()) {
            postHogReplayQueue.bufferQueue.add(postHogEvent);
            postHogReplayQueue.config.getLogger().log("Buffered replay event '" + postHogEvent.getEvent() + "'. Buffer depth: " + postHogReplayQueue.bufferQueue.getDepth());
            PostHogReplayBufferDelegate postHogReplayBufferDelegate2 = postHogReplayQueue.bufferDelegate;
            if (postHogReplayBufferDelegate2 != null) {
                postHogReplayBufferDelegate2.onReplayBufferSnapshot(postHogReplayQueue);
                return;
            }
            return;
        }
        postHogReplayQueue.innerQueue.add(postHogEvent);
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void flush() {
        PostHogReplayBufferDelegate postHogReplayBufferDelegate = this.bufferDelegate;
        if (postHogReplayBufferDelegate != null && postHogReplayBufferDelegate.isBuffering()) {
            this.config.getLogger().log("Replay queue flush suppressed — still buffering");
        } else {
            this.innerQueue.flush();
        }
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void start() {
        this.innerQueue.start();
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void stop() {
        this.innerQueue.stop();
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void clear() {
        this.innerQueue.clear();
        clearBuffer$posthog_android_release();
    }

    public final void migrateBufferToQueue$posthog_android_release() {
        int depth = this.bufferQueue.getDepth();
        if (depth == 0) {
            this.config.getLogger().log("No buffered replay events to migrate");
        } else {
            this.config.getLogger().log("Migrated " + this.bufferQueue.migrateAllTo(this.innerQueue) + '/' + depth + " buffered replay events to replay queue.");
        }
    }

    public final void clearBuffer$posthog_android_release() {
        PostHogUtilsKt.submitSyncSafely(this.executor, new Runnable() { // from class: com.posthog.android.replay.PostHogReplayQueue$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PostHogReplayQueue.clearBuffer$lambda$2(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearBuffer$lambda$2(PostHogReplayQueue postHogReplayQueue) {
        postHogReplayQueue.bufferQueue.clear();
        postHogReplayQueue.config.getLogger().log("Replay buffer cleared");
    }
}
