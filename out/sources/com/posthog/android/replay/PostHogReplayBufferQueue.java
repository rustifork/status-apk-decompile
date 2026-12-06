package com.posthog.android.replay;

import com.google.gson.reflect.TypeToken;
import com.posthog.PostHogConfig;
import com.posthog.PostHogEncryption;
import com.posthog.PostHogEvent;
import com.posthog.internal.PostHogQueue;
import com.posthog.internal.PostHogQueueInterface;
import com.posthog.internal.PostHogSerializer;
import com.posthog.vendor.uuid.TimeBasedEpochGenerator;
import io.ktor.http.ContentDisposition;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogReplayBufferQueue.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010\u001b\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dJ\u0006\u0010\u001e\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/posthog/android/replay/PostHogReplayBufferQueue;", "", "config", "Lcom/posthog/PostHogConfig;", "bufferDir", "Ljava/io/File;", "<init>", "(Lcom/posthog/PostHogConfig;Ljava/io/File;)V", "items", "", "", "itemsLock", "depth", "", "getDepth", "()I", "bufferDurationMs", "", "getBufferDurationMs", "()Ljava/lang/Long;", "setup", "", "deleteDirectorySafely", "dir", "add", "event", "Lcom/posthog/PostHogEvent;", "migrateAllTo", "targetQueue", "Lcom/posthog/internal/PostHogQueueInterface;", "clear", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogReplayBufferQueue {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final File bufferDir;
    private final PostHogConfig config;
    private final List<String> items;
    private final Object itemsLock;

    public PostHogReplayBufferQueue(PostHogConfig config, File bufferDir) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bufferDir, "bufferDir");
        this.config = config;
        this.bufferDir = bufferDir;
        this.items = new ArrayList();
        this.itemsLock = new Object();
        setup();
    }

    public final int getDepth() {
        int size;
        synchronized (this.itemsLock) {
            size = this.items.size();
        }
        return size;
    }

    public final Long getBufferDurationMs() {
        Long lValueOf;
        String str;
        Companion companion;
        Long lTimestampFromUUIDv7$posthog_android_release;
        synchronized (this.itemsLock) {
            String str2 = (String) CollectionsKt.firstOrNull((List) this.items);
            lValueOf = null;
            if (str2 != null && (str = (String) CollectionsKt.lastOrNull((List) this.items)) != null && (lTimestampFromUUIDv7$posthog_android_release = (companion = INSTANCE).timestampFromUUIDv7$posthog_android_release(str2)) != null) {
                long jLongValue = lTimestampFromUUIDv7$posthog_android_release.longValue();
                Long lTimestampFromUUIDv7$posthog_android_release2 = companion.timestampFromUUIDv7$posthog_android_release(str);
                if (lTimestampFromUUIDv7$posthog_android_release2 != null) {
                    lValueOf = Long.valueOf(Math.max(lTimestampFromUUIDv7$posthog_android_release2.longValue() - jLongValue, 0L));
                }
            }
        }
        return lValueOf;
    }

    private final void setup() {
        deleteDirectorySafely(this.bufferDir);
        try {
            this.bufferDir.mkdirs();
        } catch (Throwable th) {
            this.config.getLogger().log("Error trying to create replay buffer folder: " + th);
        }
        synchronized (this.itemsLock) {
            this.items.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void deleteDirectorySafely(File dir) {
        try {
            if (dir.exists()) {
                FilesKt.deleteRecursively(dir);
            }
        } catch (Throwable th) {
            this.config.getLogger().log("Error deleting replay buffer directory: " + th);
        }
    }

    public final void add(PostHogEvent event) {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String str = TimeBasedEpochGenerator.INSTANCE.generate() + ".event";
            File file = new File(this.bufferDir, str);
            PostHogEncryption encryption = this.config.getEncryption();
            if (encryption == null || (fileOutputStream = encryption.encrypt(new FileOutputStream(file))) == null) {
                fileOutputStream = new FileOutputStream(file);
            }
            OutputStream outputStream = fileOutputStream;
            try {
                PostHogSerializer serializer = this.config.getSerializer();
                Writer outputStreamWriter = new OutputStreamWriter(outputStream, Charsets.UTF_8);
                BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
                serializer.getGson().toJson(event, new TypeToken<PostHogEvent>() { // from class: com.posthog.android.replay.PostHogReplayBufferQueue$add$lambda$3$$inlined$serialize$1
                }.getType(), bufferedWriter);
                bufferedWriter.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                synchronized (this.itemsLock) {
                    this.items.add(str);
                }
            } finally {
            }
        } catch (Throwable th) {
            this.config.getLogger().log("Could not write replay buffer file: " + th);
        }
    }

    public final int migrateAllTo(PostHogQueueInterface<PostHogEvent> targetQueue) {
        List<String> list;
        Intrinsics.checkNotNullParameter(targetQueue, "targetQueue");
        int i = 0;
        if (!(targetQueue instanceof PostHogQueue)) {
            this.config.getLogger().log("Replay buffer migration skipped: target queue is not PostHogQueue");
            return 0;
        }
        PostHogQueue postHogQueue = (PostHogQueue) targetQueue;
        File queueDirectory = postHogQueue.getQueueDirectory();
        if (queueDirectory == null) {
            this.config.getLogger().log("Replay queue has no disk directory configured. Skipping buffer migration.");
            return 0;
        }
        synchronized (this.itemsLock) {
            list = CollectionsKt.toList(this.items);
            this.items.clear();
        }
        try {
            queueDirectory.mkdirs();
        } catch (Throwable th) {
            this.config.getLogger().log("Error creating replay target queue directory: " + th);
        }
        for (String str : list) {
            File file = new File(this.bufferDir, str);
            if (file.exists()) {
                File file2 = new File(queueDirectory, str);
                try {
                    if (file2.exists()) {
                        file.delete();
                    } else if (file.renameTo(file2)) {
                        int i2 = i + 1;
                        try {
                            Integer.valueOf(i);
                            i = i2;
                        } catch (Throwable th2) {
                            th = th2;
                            i = i2;
                            this.config.getLogger().log("Failed to migrate replay buffer item " + str + ": " + th);
                            Unit unit = Unit.INSTANCE;
                        }
                    } else {
                        this.config.getLogger().log("Failed to move replay buffer item " + str);
                        Unit unit2 = Unit.INSTANCE;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        postHogQueue.reloadFromDisk();
        return i;
    }

    public final void clear() {
        setup();
    }

    /* JADX INFO: compiled from: PostHogReplayBufferQueue.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/posthog/android/replay/PostHogReplayBufferQueue$Companion;", "", "<init>", "()V", "timestampFromUUIDv7", "", ContentDisposition.Parameters.FileName, "", "timestampFromUUIDv7$posthog_android_release", "(Ljava/lang/String;)Ljava/lang/Long;", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Long timestampFromUUIDv7$posthog_android_release(String filename) {
            Intrinsics.checkNotNullParameter(filename, "filename");
            try {
                return Long.valueOf(UUID.fromString(StringsKt.removeSuffix(filename, (CharSequence) ".event")).getMostSignificantBits() >>> 16);
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
