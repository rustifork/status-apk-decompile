package io.bidmachine.internal;

import android.content.Context;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.download.DownloadManagerImpl;
import io.bidmachine.util.file.StorageSpaceMonitor;
import io.bidmachine.utils.log.UtilsLoggerInstance;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.bidmachine.internal.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6212g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6212g f10803a = new C6212g();
    private static final AtomicBoolean b = new AtomicBoolean(false);
    private static final Lazy c = LazyKt.lazy(b.f10805a);
    private static final Object d = new Object();
    private static volatile MediaFileCacheManager e;

    /* JADX INFO: renamed from: io.bidmachine.internal.g$a */
    public static final class a implements StorageSpaceMonitor.Listener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaFileCacheManager f10804a;

        a(MediaFileCacheManager mediaFileCacheManager) {
            this.f10804a = mediaFileCacheManager;
        }

        @Override // io.bidmachine.util.file.StorageSpaceMonitor.Listener
        public void onLowSpace(StorageSpaceMonitor.StorageSpaceStat storageSpaceStat) {
            Intrinsics.checkNotNullParameter(storageSpaceStat, "storageSpaceStat");
            this.f10804a.onLowDiskSpace();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.g$b */
    static final class b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10805a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StorageSpaceMonitor invoke() {
            return new StorageSpaceMonitor(0.0d, null, 0L, null, 15, null);
        }
    }

    private C6212g() {
    }

    private final StorageSpaceMonitor a() {
        return (StorageSpaceMonitor) c.getValue();
    }

    public final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (b.compareAndSet(false, true)) {
            a().addListener(new a(a(context)));
            a().start();
        }
    }

    public final void c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a(context).onSessionStarted();
    }

    public static final MediaFileCacheManager a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MediaFileCacheManager mediaFileCacheManager = e;
        if (mediaFileCacheManager != null) {
            return mediaFileCacheManager;
        }
        synchronized (d) {
            MediaFileCacheManager mediaFileCacheManager2 = e;
            if (mediaFileCacheManager2 != null) {
                return mediaFileCacheManager2;
            }
            File file = new File(context.getNoBackupFilesDir(), "bm/renderer/cache");
            File file2 = new File(context.getCacheDir(), "bm/renderer/temp");
            UtilsLoggerInstance utilsLoggerInstance = new UtilsLoggerInstance();
            SdkDispatchers sdkDispatchers = SdkDispatchers.INSTANCE.getDefault();
            MediaFileCacheManager mediaFileCacheManager3 = new MediaFileCacheManager(file, new DownloadManagerImpl(context, file2, null, sdkDispatchers, utilsLoggerInstance, 4, null), f10803a.a(), sdkDispatchers, utilsLoggerInstance);
            e = mediaFileCacheManager3;
            return mediaFileCacheManager3;
        }
    }

    public final void a(Context context, MediaFileCacheManager.Configuration configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        a(context).configure(configuration);
    }
}
