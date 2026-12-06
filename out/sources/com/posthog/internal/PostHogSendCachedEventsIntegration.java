package com.posthog.internal;

import com.facebook.cache.disk.DefaultDiskStorage;
import com.google.gson.reflect.TypeToken;
import com.posthog.PostHogConfig;
import com.posthog.PostHogEncryption;
import com.posthog.PostHogEvent;
import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.internal.QueueFile;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PostHogSendCachedEventsIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0002J\"\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/posthog/internal/PostHogSendCachedEventsIntegration;", "Lcom/posthog/PostHogIntegration;", "config", "Lcom/posthog/PostHogConfig;", "api", "Lcom/posthog/internal/PostHogApi;", "executor", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/posthog/PostHogConfig;Lcom/posthog/internal/PostHogApi;Ljava/util/concurrent/ExecutorService;)V", "install", "", "postHog", "Lcom/posthog/PostHogInterface;", "flushLegacyEvents", "removeFileSafely", "iterator", "", "", "throwable", "", "uninstall", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogSendCachedEventsIntegration implements PostHogIntegration {
    private static final Companion Companion = new Companion(null);
    private static volatile boolean integrationInstalled;
    private final PostHogApi api;
    private final PostHogConfig config;
    private final ExecutorService executor;

    public PostHogSendCachedEventsIntegration(PostHogConfig config, PostHogApi api, ExecutorService executor) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.config = config;
        this.api = api;
        this.executor = executor;
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        PostHogIntegration.DefaultImpls.onRemoteConfig(this);
    }

    /* JADX INFO: compiled from: PostHogSendCachedEventsIntegration.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/posthog/internal/PostHogSendCachedEventsIntegration$Companion;", "", "<init>", "()V", "integrationInstalled", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void install(PostHogInterface postHog) {
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        if (integrationInstalled) {
            return;
        }
        integrationInstalled = true;
        PostHogUtilsKt.executeSafely(this.executor, new Runnable() { // from class: com.posthog.internal.PostHogSendCachedEventsIntegration$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                PostHogSendCachedEventsIntegration.install$lambda$0(this.f$0);
            }
        });
        this.executor.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void install$lambda$0(PostHogSendCachedEventsIntegration postHogSendCachedEventsIntegration) throws IOException {
        PostHogNetworkStatus networkStatus = postHogSendCachedEventsIntegration.config.getNetworkStatus();
        if (networkStatus != null && !networkStatus.isConnected()) {
            postHogSendCachedEventsIntegration.config.getLogger().log("Network isn't connected.");
        } else {
            postHogSendCachedEventsIntegration.flushLegacyEvents();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0100 A[EDGE_INSN: B:150:0x0100->B:49:0x0100 BREAK  A[LOOP:1: B:12:0x0063->B:151:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[LOOP:1: B:12:0x0063->B:151:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[ADDED_TO_REGION, Catch: all -> 0x019b, REMOVE, SYNTHETIC, TRY_LEAVE, TryCatch #16 {all -> 0x019b, blocks: (B:9:0x004a, B:11:0x0050, B:12:0x0063, B:14:0x0069, B:47:0x00f4, B:46:0x00f1, B:49:0x0100, B:60:0x0138, B:58:0x0118, B:61:0x013b, B:88:0x018c, B:86:0x016c, B:89:0x018f, B:90:0x0194, B:55:0x0113, B:83:0x0167), top: B:128:0x004a, inners: #18, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087 A[Catch: all -> 0x00f0, TryCatch #11 {all -> 0x00f0, blocks: (B:15:0x006f, B:17:0x0077, B:20:0x0091, B:34:0x00e0, B:19:0x0087), top: B:124:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0163 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void flushLegacyEvents() throws PostHogApiError, IOException {
        QueueFile queueFileBuild;
        boolean z;
        Throwable th;
        PostHogEncryption encryption;
        int i;
        String legacyStoragePrefix = this.config.getLegacyStoragePrefix();
        if (legacyStoragePrefix != null) {
            File file = new File(new File(legacyStoragePrefix), this.config.getApiKey() + DefaultDiskStorage.FileType.TEMP);
            if (PostHogUtilsKt.existsSafely(file, this.config)) {
                QueueFile queueFile = null;
                try {
                    try {
                        int i2 = 1;
                        queueFileBuild = new QueueFile.Builder(file).forceLegacy(true).build();
                        while (!queueFileBuild.isEmpty()) {
                            try {
                                ArrayList arrayList = new ArrayList();
                                Iterator<byte[]> it = queueFileBuild.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                int i3 = 0;
                                while (it.hasNext()) {
                                    byte[] next = it.next();
                                    try {
                                        encryption = this.config.getEncryption();
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (encryption != null) {
                                        Intrinsics.checkNotNull(next);
                                        ByteArrayInputStream byteArrayInputStream = encryption.decrypt(new ByteArrayInputStream(next));
                                        if (byteArrayInputStream == null) {
                                            Intrinsics.checkNotNull(next);
                                            byteArrayInputStream = new ByteArrayInputStream(next);
                                        }
                                        InputStream inputStream = byteArrayInputStream;
                                        try {
                                            PostHogSerializer serializer = this.config.getSerializer();
                                            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                                            PostHogEvent postHogEvent = (PostHogEvent) serializer.getGson().fromJson(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new TypeToken<PostHogEvent>() { // from class: com.posthog.internal.PostHogSendCachedEventsIntegration$flushLegacyEvents$lambda$4$lambda$3$$inlined$deserialize$1
                                            }.getType());
                                            if (postHogEvent != null) {
                                                arrayList.add(postHogEvent);
                                                i = i3 + 1;
                                                try {
                                                    Integer.valueOf(i3);
                                                    i3 = i;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    Throwable th4 = th;
                                                    try {
                                                        throw th4;
                                                    } catch (Throwable th5) {
                                                        try {
                                                            CloseableKt.closeFinally(inputStream, th4);
                                                            throw th5;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            i3 = i;
                                                            removeFileSafely(it, th);
                                                            if (arrayList.size() < this.config.getMaxBatchSize()) {
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                PostHogSendCachedEventsIntegration postHogSendCachedEventsIntegration = this;
                                                removeFileSafely$default(this, it, null, 2, null);
                                                Unit unit = Unit.INSTANCE;
                                            }
                                            CloseableKt.closeFinally(inputStream, null);
                                            if (arrayList.size() < this.config.getMaxBatchSize()) {
                                                break;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            i = i3;
                                        }
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    try {
                                        try {
                                            this.api.batch(arrayList);
                                            if (i3 > 0 && 1 <= i3) {
                                                int i4 = 1;
                                                while (true) {
                                                    try {
                                                        queueFileBuild.remove();
                                                    } catch (NoSuchElementException unused) {
                                                        PostHogUtilsKt.deleteSafely(file, this.config);
                                                    } catch (Throwable th8) {
                                                        this.config.getLogger().log("Error deleting file: " + th8 + '.');
                                                    }
                                                    if (i4 != i3) {
                                                        i4++;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            z = true;
                                            if (!z || i3 <= 0 || 1 > i3) {
                                                throw th;
                                            }
                                            while (true) {
                                                try {
                                                    queueFileBuild.remove();
                                                } catch (NoSuchElementException unused2) {
                                                    PostHogUtilsKt.deleteSafely(file, this.config);
                                                    throw th;
                                                } catch (Throwable th10) {
                                                    this.config.getLogger().log("Error deleting file: " + th10 + '.');
                                                }
                                                if (i2 == i3) {
                                                    throw th;
                                                }
                                                i2++;
                                            }
                                        }
                                    } catch (PostHogApiError e) {
                                        z = e.getStatusCode() >= 400;
                                        try {
                                            throw e;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            th = th;
                                            if (z) {
                                            }
                                        }
                                    } catch (IOException e2) {
                                        boolean z2 = !PostHogUtilsKt.isNetworkingError(e2);
                                        try {
                                            throw e2;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            z = z2;
                                            th = th;
                                            if (z) {
                                                throw th;
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                queueFile = queueFileBuild;
                                try {
                                    this.config.getLogger().log("Flushing legacy events failed: " + th + '.');
                                    if (queueFile == null) {
                                        return;
                                    } else {
                                        queueFile.close();
                                    }
                                } catch (Throwable th14) {
                                    if (queueFile != null) {
                                        try {
                                            queueFile.close();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    throw th14;
                                }
                            }
                        }
                    } catch (Throwable unused4) {
                        return;
                    }
                } catch (Throwable th15) {
                    th = th15;
                }
                if (queueFileBuild != null) {
                    queueFileBuild.close();
                }
            }
        }
    }

    static /* synthetic */ void removeFileSafely$default(PostHogSendCachedEventsIntegration postHogSendCachedEventsIntegration, Iterator it, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        postHogSendCachedEventsIntegration.removeFileSafely(it, th);
    }

    private final void removeFileSafely(Iterator<byte[]> iterator, Throwable throwable) {
        this.config.getLogger().log("Event failed to parse: " + throwable + '.');
        iterator.remove();
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        integrationInstalled = false;
    }
}
