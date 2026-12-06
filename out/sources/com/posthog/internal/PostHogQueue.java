package com.posthog.internal;

import com.facebook.react.devsupport.StackTraceHelper;
import com.posthog.PostHogConfig;
import com.posthog.PostHogEncryption;
import com.posthog.vendor.uuid.TimeBasedEpochGenerator;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PostHogQueue.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0019\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020-H\u0002J\u001f\u0010/\u001a\u00020-2\u0006\u0010*\u001a\u00028\u00002\b\b\u0002\u00100\u001a\u00020 H\u0002¢\u0006\u0002\u00101J\u0015\u00102\u001a\u00020-2\u0006\u0010*\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020-2\u0006\u00100\u001a\u00020 H\u0002J\u0010\u00105\u001a\u00020 2\u0006\u00106\u001a\u00020\u0014H\u0002J\b\u00107\u001a\u00020 H\u0002J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020\r09H\u0002J\u0010\u0010:\u001a\u00020-2\u0006\u00100\u001a\u00020 H\u0002J\u0016\u0010;\u001a\u00020-2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020-0=H\u0002J\b\u0010>\u001a\u00020-H\u0002J\u001c\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020\r2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010BH\u0002J\b\u0010C\u001a\u00020-H\u0002J\b\u0010D\u001a\u00020-H\u0016J\b\u0010E\u001a\u00020 H\u0002J\b\u0010F\u001a\u00020-H\u0002J!\u0010G\u001a\u00020-2\u0006\u0010H\u001a\u00020 2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010JJ\b\u0010K\u001a\u00020-H\u0016J\b\u0010L\u001a\u00020-H\u0002J\u000e\u0010M\u001a\b\u0012\u0004\u0012\u00020\r09H\u0002J\b\u0010N\u001a\u00020-H\u0002J\b\u0010O\u001a\u00020-H\u0007J\b\u0010P\u001a\u00020-H\u0002J\b\u0010Q\u001a\u00020-H\u0016J\b\u0010R\u001a\u00020-H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0013\u0010&\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\r098AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010V\u001a\u00020\u00148AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010Y\u001a\u00020\u00148AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010X¨\u0006["}, d2 = {"Lcom/posthog/internal/PostHogQueue;", "Record", "Lcom/posthog/internal/PostHogQueueInterface;", "config", "Lcom/posthog/PostHogConfig;", "spec", "Lcom/posthog/internal/EndpointSpec;", "executor", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/posthog/PostHogConfig;Lcom/posthog/internal/EndpointSpec;Ljava/util/concurrent/ExecutorService;)V", "deque", "Lkotlin/collections/ArrayDeque;", "Ljava/io/File;", "dequeLock", "", "timerLock", "pausedUntil", "Ljava/util/Date;", "retryCount", "", "batchLimits", "Lcom/posthog/internal/BatchLimits;", "initialRetryDelaySeconds", "maxRetryDelaySeconds", "timer", "Ljava/util/Timer;", "timerTask", "Ljava/util/TimerTask;", "isFlushing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cachedRecordsLoaded", "", "dirCreated", "delay", "", "getDelay", "()J", "queueDirectory", "getQueueDirectory", "()Ljava/io/File;", "addRecordSync", "record", "(Ljava/lang/Object;)Z", "removeRecordSync", "", "ensureCachedRecordsLoaded", "flushRecordSync", StackTraceHelper.IS_FATAL_KEY, "(Ljava/lang/Object;Z)V", "add", "(Ljava/lang/Object;)V", "flushIfOverThreshold", "isAboveThreshold", "flushAt", "canFlushBatch", "takeFiles", "", "flushBatch", "executeWithRetry", "block", "Lkotlin/Function0;", "executeBatch", "deleteFileSafely", "file", "throwable", "", "batchRecords", "flush", "isConnected", "dropAllRecords", "calculateDelay", "retry", "retryAfterSeconds", "(ZLjava/lang/Integer;)V", "start", "loadCachedRecords", "loadQueueFilesFromDisk", "reloadFromDiskSync", "reloadFromDisk", "stopTimer", "stop", "clear", "dequeList", "getDequeList$posthog", "()Ljava/util/List;", "currentBatchCapForTesting", "getCurrentBatchCapForTesting$posthog", "()I", "currentFlushAtForTesting", "getCurrentFlushAtForTesting$posthog", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogQueue<Record> implements PostHogQueueInterface<Record> {
    private final BatchLimits batchLimits;
    private volatile boolean cachedRecordsLoaded;
    private final PostHogConfig config;
    private final ArrayDeque<File> deque;
    private final Object dequeLock;
    private boolean dirCreated;
    private final ExecutorService executor;
    private final int initialRetryDelaySeconds;
    private AtomicBoolean isFlushing;
    private final int maxRetryDelaySeconds;
    private Date pausedUntil;
    private int retryCount;
    private final EndpointSpec<Record> spec;
    private volatile Timer timer;
    private final Object timerLock;
    private volatile TimerTask timerTask;

    public PostHogQueue(PostHogConfig config, EndpointSpec<Record> spec, ExecutorService executor) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.config = config;
        this.spec = spec;
        this.executor = executor;
        this.deque = new ArrayDeque<>();
        this.dequeLock = new Object();
        this.timerLock = new Object();
        this.batchLimits = new BatchLimits(RangesKt.coerceAtLeast(spec.getInitialCap$posthog().invoke(config).intValue(), 1), RangesKt.coerceAtLeast(spec.getInitialFlushAt$posthog().invoke(config).intValue(), 1));
        this.initialRetryDelaySeconds = 1;
        this.maxRetryDelaySeconds = 30;
        this.isFlushing = new AtomicBoolean(false);
    }

    private final long getDelay() {
        return this.spec.getFlushIntervalSeconds$posthog().invoke(this.config).intValue() * 1000;
    }

    public final File getQueueDirectory() {
        String storagePrefix = this.spec.getStoragePrefix();
        if (storagePrefix != null) {
            return new File(storagePrefix, this.config.getApiKey());
        }
        return null;
    }

    private final boolean addRecordSync(Record record) {
        FileOutputStream fileOutputStream;
        String storagePrefix = this.spec.getStoragePrefix();
        if (storagePrefix == null) {
            return true;
        }
        File file = new File(storagePrefix, this.config.getApiKey());
        if (!this.dirCreated) {
            file.mkdirs();
            this.dirCreated = true;
        }
        UUID uuidInvoke = this.spec.getRecordUuid$posthog().invoke(record);
        if (uuidInvoke == null) {
            uuidInvoke = TimeBasedEpochGenerator.INSTANCE.generate();
        }
        File file2 = new File(file, uuidInvoke + ".event");
        synchronized (this.dequeLock) {
            this.deque.add(file2);
        }
        try {
            PostHogEncryption encryption = this.config.getEncryption();
            if (encryption == null || (fileOutputStream = encryption.encrypt(new FileOutputStream(file2))) == null) {
                fileOutputStream = new FileOutputStream(file2);
            }
            OutputStream outputStream = fileOutputStream;
            try {
                this.spec.getEncode$posthog().invoke(record, outputStream);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                this.config.getLogger().log("Queued " + this.spec.getDescribe$posthog().invoke(record) + ": " + file2.getName() + '.');
                return true;
            } finally {
            }
        } catch (Throwable th) {
            this.config.getLogger().log(this.spec.getDescribe$posthog().invoke(record) + ": " + file2.getName() + " failed to parse: " + th + '.');
            PostHogUtilsKt.deleteSafely(file2, this.config);
            return false;
        }
    }

    private final void removeRecordSync() {
        File fileRemoveFirst;
        if (this.deque.size() >= this.spec.getMaxQueueSize$posthog().invoke(this.config).intValue()) {
            try {
                synchronized (this.dequeLock) {
                    fileRemoveFirst = this.deque.removeFirst();
                    Unit unit = Unit.INSTANCE;
                }
                PostHogUtilsKt.deleteSafely(fileRemoveFirst, this.config);
                this.config.getLogger().log("Queue is full, the oldest " + this.spec.getRecordsLabel() + ' ' + fileRemoveFirst.getName() + " is dropped.");
            } catch (NoSuchElementException unused) {
            }
        }
    }

    private final void ensureCachedRecordsLoaded() {
        if (this.cachedRecordsLoaded) {
            return;
        }
        try {
            loadCachedRecords();
        } catch (Throwable th) {
            try {
                this.config.getLogger().log("Failed to load cached " + this.spec.getRecordsLabel() + ": " + th + '.');
            } finally {
                this.cachedRecordsLoaded = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void flushRecordSync$default(PostHogQueue postHogQueue, Object obj, boolean z, int i, Object obj2) throws Throwable {
        if ((i & 2) != 0) {
            z = false;
        }
        postHogQueue.flushRecordSync(obj, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flushRecordSync(Record record, boolean isFatal) throws Throwable {
        ensureCachedRecordsLoaded();
        removeRecordSync();
        if (addRecordSync(record)) {
            flushIfOverThreshold(isFatal);
        }
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void add(final Record record) {
        if (this.spec.isFatalRecord$posthog().invoke(record).booleanValue()) {
            PostHogUtilsKt.submitSyncSafely(this.executor, new Runnable() { // from class: com.posthog.internal.PostHogQueue$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.flushRecordSync(record, true);
                }
            });
        } else {
            PostHogUtilsKt.executeSafely(this.executor, new Runnable() { // from class: com.posthog.internal.PostHogQueue$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    PostHogQueue.flushRecordSync$default(this.f$0, record, false, 2, null);
                }
            });
        }
    }

    private final void flushIfOverThreshold(boolean isFatal) throws Throwable {
        if (isAboveThreshold(this.batchLimits.getFlushAt())) {
            flushBatch(isFatal);
        }
    }

    private final boolean isAboveThreshold(int flushAt) {
        if (this.deque.size() >= flushAt) {
            return true;
        }
        if (this.deque.size() <= 0) {
            return false;
        }
        this.config.getLogger().log("Cannot flush the Queue yet, below the threshold: " + flushAt);
        return false;
    }

    private final boolean canFlushBatch() {
        Date date = this.pausedUntil;
        if (date == null || !date.after(this.config.getDateProvider().currentDate())) {
            return true;
        }
        this.config.getLogger().log("Queue is paused until " + this.pausedUntil);
        return false;
    }

    private final List<File> takeFiles() {
        List<File> listTake;
        synchronized (this.dequeLock) {
            listTake = CollectionsKt.take(this.deque, this.batchLimits.getCap());
            Unit unit = Unit.INSTANCE;
        }
        return listTake;
    }

    private final void flushBatch(boolean isFatal) throws Throwable {
        if (!isFatal && !canFlushBatch()) {
            this.config.getLogger().log("Cannot flush the Queue.");
        } else if (this.isFlushing.getAndSet(true)) {
            this.config.getLogger().log("Queue is flushing.");
        } else {
            executeBatch();
        }
    }

    private final void executeWithRetry(Function0<Unit> block) throws Throwable {
        boolean z;
        Integer retryAfterSeconds = null;
        try {
            block.invoke();
            this.retryCount = 0;
            this.pausedUntil = null;
            calculateDelay(false, null);
        } catch (Throwable th) {
            try {
                this.config.getLogger().log("Flushing failed: " + th + '.');
                z = true;
                int i = this.retryCount + 1;
                this.retryCount = i;
                if (i > this.config.getMaxRetries()) {
                    this.config.getLogger().log("Max retries (" + this.config.getMaxRetries() + ") exceeded, dropping " + this.spec.getRecordsLabel() + '.');
                    this.retryCount = 0;
                    this.pausedUntil = null;
                    dropAllRecords();
                    z = false;
                } else {
                    try {
                        if (th instanceof PostHogApiError) {
                            retryAfterSeconds = th.getRetryAfterSeconds();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        calculateDelay(z, null);
                        this.isFlushing.set(false);
                        throw th;
                    }
                }
                calculateDelay(z, retryAfterSeconds);
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
        }
        this.isFlushing.set(false);
    }

    private final void executeBatch() throws Throwable {
        if (!isConnected()) {
            this.isFlushing.set(false);
        } else {
            executeWithRetry(new Function0() { // from class: com.posthog.internal.PostHogQueue$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PostHogQueue.executeBatch$lambda$8(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeBatch$lambda$8(PostHogQueue postHogQueue) throws IOException {
        postHogQueue.batchRecords();
        return Unit.INSTANCE;
    }

    static /* synthetic */ void deleteFileSafely$default(PostHogQueue postHogQueue, File file, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        postHogQueue.deleteFileSafely(file, th);
    }

    private final void deleteFileSafely(File file, Throwable throwable) {
        synchronized (this.dequeLock) {
            this.deque.remove(file);
        }
        PostHogUtilsKt.deleteSafely(file, this.config);
        this.config.getLogger().log("File: " + file.getName() + " failed to parse: " + throwable + '.');
    }

    private final void batchRecords() throws PostHogApiError, IOException {
        FileInputStream fileInputStream;
        InputStream inputStream;
        List<File> listTakeFiles = takeFiles();
        ArrayList arrayList = new ArrayList();
        for (File file : listTakeFiles) {
            try {
                PostHogEncryption encryption = this.config.getEncryption();
                if (encryption == null || (fileInputStream = encryption.decrypt(new FileInputStream(file))) == null) {
                    fileInputStream = new FileInputStream(file);
                }
                inputStream = fileInputStream;
            } catch (Throwable th) {
                deleteFileSafely(file, th);
            }
            try {
                Record recordInvoke = this.spec.getDecode$posthog().invoke(inputStream);
                if (recordInvoke != null) {
                    Boolean.valueOf(arrayList.add(recordInvoke));
                } else {
                    PostHogQueue<Record> postHogQueue = this;
                    deleteFileSafely$default(this, file, null, 2, null);
                    Unit unit = Unit.INSTANCE;
                }
                CloseableKt.closeFinally(inputStream, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStream, th2);
                    throw th3;
                }
            }
        }
        try {
            try {
                if (!arrayList.isEmpty()) {
                    this.config.getLogger().log("Flushing " + arrayList.size() + ' ' + this.spec.getRecordsLabel() + '.');
                    this.spec.getSend$posthog().invoke(arrayList);
                    this.config.getLogger().log("Flushed " + arrayList.size() + ' ' + this.spec.getRecordsLabel() + " successfully.");
                }
                synchronized (this.dequeLock) {
                    this.deque.removeAll(listTakeFiles);
                }
                Iterator<T> it = listTakeFiles.iterator();
                while (it.hasNext()) {
                    PostHogUtilsKt.deleteSafely((File) it.next(), this.config);
                }
            } catch (Throwable th4) {
                if (1 != 0) {
                    synchronized (this.dequeLock) {
                        this.deque.removeAll(listTakeFiles);
                        Iterator<T> it2 = listTakeFiles.iterator();
                        while (it2.hasNext()) {
                            PostHogUtilsKt.deleteSafely((File) it2.next(), this.config);
                        }
                    }
                }
                throw th4;
            }
        } catch (PostHogApiError e) {
            boolean zDeleteFilesIfAPIError = PostHogQueueKt.deleteFilesIfAPIError(e, this.batchLimits, arrayList.size(), this.config.getLogger(), this.spec.isRetriableStatusCode$posthog());
            if (!zDeleteFilesIfAPIError) {
                throw e;
            }
            if (zDeleteFilesIfAPIError) {
                synchronized (this.dequeLock) {
                    this.deque.removeAll(listTakeFiles);
                    Iterator<T> it3 = listTakeFiles.iterator();
                    while (it3.hasNext()) {
                        PostHogUtilsKt.deleteSafely((File) it3.next(), this.config);
                    }
                }
            }
        } catch (IOException e2) {
            if (PostHogUtilsKt.isNetworkingError(e2)) {
                this.config.getLogger().log("Flushing failed because of a network error, let's try again soon.");
            } else {
                this.config.getLogger().log("Flushing failed: " + e2);
            }
            throw e2;
        }
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void flush() {
        if (this.isFlushing.getAndSet(true)) {
            this.config.getLogger().log("Queue is flushing.");
        } else {
            PostHogUtilsKt.executeSafely(this.executor, new Runnable() { // from class: com.posthog.internal.PostHogQueue$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    PostHogQueue.flush$lambda$16(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flush$lambda$16(final PostHogQueue postHogQueue) throws Throwable {
        postHogQueue.ensureCachedRecordsLoaded();
        if (!postHogQueue.isConnected()) {
            postHogQueue.isFlushing.set(false);
            return;
        }
        if (!postHogQueue.canFlushBatch()) {
            postHogQueue.isFlushing.set(false);
        } else if (!postHogQueue.isAboveThreshold(1)) {
            postHogQueue.isFlushing.set(false);
        } else {
            postHogQueue.executeWithRetry(new Function0() { // from class: com.posthog.internal.PostHogQueue$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PostHogQueue.flush$lambda$16$lambda$15(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flush$lambda$16$lambda$15(PostHogQueue postHogQueue) throws IOException {
        while (!postHogQueue.deque.isEmpty()) {
            postHogQueue.batchRecords();
        }
        return Unit.INSTANCE;
    }

    private final boolean isConnected() {
        PostHogNetworkStatus networkStatus = this.config.getNetworkStatus();
        if (networkStatus == null || networkStatus.isConnected()) {
            return true;
        }
        this.config.getLogger().log("Network isn't connected.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dropAllRecords() {
        List list;
        synchronized (this.dequeLock) {
            list = CollectionsKt.toList(this.deque);
            this.deque.clear();
            Unit unit = Unit.INSTANCE;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PostHogUtilsKt.deleteSafely((File) it.next(), this.config);
        }
    }

    static /* synthetic */ void calculateDelay$default(PostHogQueue postHogQueue, boolean z, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        postHogQueue.calculateDelay(z, num);
    }

    private final void calculateDelay(boolean retry, Integer retryAfterSeconds) {
        int iMin;
        if (retry) {
            if (retryAfterSeconds != null && retryAfterSeconds.intValue() > 0) {
                iMin = retryAfterSeconds.intValue();
            } else {
                iMin = Math.min(this.initialRetryDelaySeconds * ((int) Math.pow(2.0d, this.retryCount - 1)), this.maxRetryDelaySeconds);
            }
            this.pausedUntil = this.config.getDateProvider().addSecondsToCurrentDate(iMin);
        }
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void start() {
        synchronized (this.timerLock) {
            stopTimer();
            Timer timer = new Timer(true);
            long delay = getDelay();
            long delay2 = getDelay();
            TimerTask timerTask = new TimerTask() { // from class: com.posthog.internal.PostHogQueue$start$lambda$20$$inlined$schedule$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (this.this$0.isFlushing.get()) {
                        this.this$0.config.getLogger().log("Queue is flushing.");
                    } else {
                        this.this$0.flush();
                    }
                }
            };
            timer.schedule(timerTask, delay, delay2);
            this.timerTask = timerTask;
            this.timer = timer;
            Unit unit = Unit.INSTANCE;
        }
        PostHogNetworkStatus networkStatus = this.config.getNetworkStatus();
        if (networkStatus != null) {
            networkStatus.register(new Function0() { // from class: com.posthog.internal.PostHogQueue$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PostHogQueue.start$lambda$21(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$21(PostHogQueue postHogQueue) {
        postHogQueue.config.getLogger().log("Network is available, flushing queued " + postHogQueue.spec.getRecordsLabel() + '.');
        postHogQueue.flush();
        return Unit.INSTANCE;
    }

    private final void loadCachedRecords() {
        List<File> listLoadQueueFilesFromDisk = loadQueueFilesFromDisk();
        if (listLoadQueueFilesFromDisk.isEmpty()) {
            return;
        }
        synchronized (this.dequeLock) {
            List list = CollectionsKt.toList(this.deque);
            this.deque.clear();
            this.deque.addAll(listLoadQueueFilesFromDisk);
            this.deque.addAll(list);
        }
        this.config.getLogger().log("Loaded " + listLoadQueueFilesFromDisk.size() + " cached " + this.spec.getRecordsLabel() + " from disk.");
    }

    private final List<File> loadQueueFilesFromDisk() {
        File queueDirectory = getQueueDirectory();
        if (queueDirectory == null) {
            return CollectionsKt.emptyList();
        }
        if (!PostHogUtilsKt.existsSafely(queueDirectory, this.config)) {
            return CollectionsKt.emptyList();
        }
        File[] fileArrListFiles = queueDirectory.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        List<File> mutableList = ArraysKt.toMutableList(fileArrListFiles);
        if (mutableList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (mutableList.size() > 1) {
            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.posthog.internal.PostHogQueue$loadQueueFilesFromDisk$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((File) t).lastModified()), Long.valueOf(((File) t2).lastModified()));
                }
            });
        }
        return mutableList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadFromDiskSync() {
        List<File> listLoadQueueFilesFromDisk = loadQueueFilesFromDisk();
        synchronized (this.dequeLock) {
            this.deque.clear();
            this.deque.addAll(listLoadQueueFilesFromDisk);
        }
        this.cachedRecordsLoaded = true;
    }

    public final void reloadFromDisk() {
        PostHogUtilsKt.submitSyncSafely(this.executor, new Runnable() { // from class: com.posthog.internal.PostHogQueue$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.reloadFromDiskSync();
            }
        });
    }

    private final void stopTimer() {
        TimerTask timerTask = this.timerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void stop() {
        synchronized (this.timerLock) {
            stopTimer();
            Unit unit = Unit.INSTANCE;
        }
        PostHogNetworkStatus networkStatus = this.config.getNetworkStatus();
        if (networkStatus != null) {
            networkStatus.unregister();
        }
    }

    @Override // com.posthog.internal.PostHogQueueInterface
    public void clear() {
        PostHogUtilsKt.executeSafely(this.executor, new Runnable() { // from class: com.posthog.internal.PostHogQueue$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.dropAllRecords();
            }
        });
    }

    public final List<File> getDequeList$posthog() {
        List<File> list;
        synchronized (this.dequeLock) {
            list = CollectionsKt.toList(this.deque);
            Unit unit = Unit.INSTANCE;
        }
        return list;
    }

    public final int getCurrentBatchCapForTesting$posthog() {
        return this.batchLimits.getCap();
    }

    public final int getCurrentFlushAtForTesting$posthog() {
        return this.batchLimits.getFlushAt();
    }
}
