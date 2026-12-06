package io.bidmachine.util.cache;

import android.os.SystemClock;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import io.bidmachine.util.MimeTypes;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.file.FileUtilsKt;
import io.bidmachine.util.file.StorageSpaceMonitor;
import io.bidmachine.util.log.EmptyLoggerInstance;
import io.bidmachine.util.log.LoggerInstance;
import io.ktor.http.ContentDisposition;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: MediaFileCacheManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 Z2\u00020\u0001:\tYZ[\\]^_`aB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJa\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\u0006\u0010#\u001a\u00020$25\b\u0002\u0010%\u001a/\b\u0001\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010&H\u0082@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020,2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@ø\u0001\u0002¢\u0006\u0002\u00100J\u000e\u00101\u001a\u00020,2\u0006\u0010\u000f\u001a\u00020\u0010J*\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\u0006\u00103\u001a\u00020\u0013H\u0086@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b4\u00105J0\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001307H\u0086@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b4\u00108J0\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001307H\u0082@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b:\u00108J\u001b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020\u0003H\u0086@ø\u0001\u0002¢\u0006\u0002\u0010>J\u001b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u00103\u001a\u00020\u0013H\u0086@ø\u0001\u0002¢\u0006\u0002\u00105J\u0017\u0010?\u001a\u0004\u0018\u00010\u00032\u0006\u0010@\u001a\u00020\u0013H\u0001¢\u0006\u0002\bAJ\u0016\u0010B\u001a\u00020,2\u0006\u0010=\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u0001J\u0010\u0010D\u001a\u00020E2\u0006\u0010=\u001a\u00020\u0003H\u0002J\u0011\u0010F\u001a\u00020,H\u0082@ø\u0001\u0002¢\u0006\u0002\u0010GJ\u0006\u0010H\u001a\u00020,J\u0006\u0010I\u001a\u00020,J'\u0010J\u001a\u00020K2\u0006\u0010\u000f\u001a\u00020\u00102\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001307H\u0082@ø\u0001\u0002¢\u0006\u0002\u0010LJ\b\u0010M\u001a\u00020,H\u0002J\u0016\u0010N\u001a\u00020,2\u0006\u0010=\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u0001J\u000e\u0010O\u001a\u00020,2\u0006\u0010C\u001a\u00020\u0001JP\u0010P\u001a\u0002HQ\"\u0004\b\u0000\u0010Q2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u000e2'\u0010U\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u0002HQ0+\u0012\u0006\u0012\u0004\u0018\u00010\u00010&¢\u0006\u0002\bVH\u0082@ø\u0001\u0002¢\u0006\u0002\u0010WJ\f\u0010X\u001a\u00020E*\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006b"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager;", "", "cacheDir", "Ljava/io/File;", "downloadManager", "Lio/bidmachine/util/download/DownloadManager;", "storageSpaceMonitor", "Lio/bidmachine/util/file/StorageSpaceMonitor;", "dispatchers", "Lio/bidmachine/util/SdkDispatchers;", "logger", "Lio/bidmachine/util/log/LoggerInstance;", "(Ljava/io/File;Lio/bidmachine/util/download/DownloadManager;Lio/bidmachine/util/file/StorageSpaceMonitor;Lio/bidmachine/util/SdkDispatchers;Lio/bidmachine/util/log/LoggerInstance;)V", "cleanupMutex", "Lkotlinx/coroutines/sync/Mutex;", "configuration", "Lio/bidmachine/util/cache/MediaFileCacheManager$Configuration;", "mediaFileHolderMap", "", "", "", "mediaFileHolderMapLock", "mediaFileMetadataManager", "Lio/bidmachine/util/cache/MediaFileMetadataManager;", "getMediaFileMetadataManager", "()Lio/bidmachine/util/cache/MediaFileMetadataManager;", "mediaFileMetadataManager$delegate", "Lkotlin/Lazy;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "scope$delegate", "awaitDownloadTask", "Lkotlin/Result;", "downloadTask", "Lio/bidmachine/util/download/DownloadManager$DownloadTask;", "postAction", "Lkotlin/Function2;", "Lio/bidmachine/util/download/DownloadManager$DownloadData;", "Lkotlin/ParameterName;", "name", "downloadData", "Lkotlin/coroutines/Continuation;", "", "awaitDownloadTask-0E7RQCE", "(Lio/bidmachine/util/download/DownloadManager$DownloadTask;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanup", "(Lio/bidmachine/util/cache/MediaFileCacheManager$Configuration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "configure", "getMediaFile", "mediaUrl", "getMediaFile-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaUrlList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaFileInternal", "getMediaFileInternal-gIAlu-s", "getMediaFileMetadata", "Lio/bidmachine/util/cache/MediaFileMetadata;", "mediaFile", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResourceCacheFile", "url", "getResourceCacheFile$bidmachine_android_sdk_bd_3_7_1", "holdMediaFile", "holder", "isMediaFileInUse", "", "onCachingStart", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onLowDiskSpace", "onSessionStarted", "pickRemoteMediaFile", "Lio/bidmachine/util/cache/MediaFileCacheManager$RemoteMediaFileInfo;", "(Lio/bidmachine/util/cache/MediaFileCacheManager$Configuration;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "printHolderStat", "unholdMediaFile", "unholdMediaFiles", "withContextAndLock", "T", "context", "Lkotlin/coroutines/CoroutineContext;", "mutex", "block", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/sync/Mutex;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isMediaFile", "CleanConfiguration", "Companion", "Configuration", "ConnectionConfiguration", "DownloadPolicy", "EvictionPolicy", "PolicyConfiguration", "PolicyLimit", "RemoteMediaFileInfo", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MediaFileCacheManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MediaFileCacheManager";
    private static final Configuration defaultConfiguration;
    private final File cacheDir;
    private final Mutex cleanupMutex;
    private volatile Configuration configuration;
    private final SdkDispatchers dispatchers;
    private final DownloadManager downloadManager;
    private final LoggerInstance logger;
    private final Map<String, Set<Object>> mediaFileHolderMap;
    private final Object mediaFileHolderMapLock;

    /* JADX INFO: renamed from: mediaFileMetadataManager$delegate, reason: from kotlin metadata */
    private final Lazy mediaFileMetadataManager;

    /* JADX INFO: renamed from: scope$delegate, reason: from kotlin metadata */
    private final Lazy scope;
    private final StorageSpaceMonitor storageSpaceMonitor;

    public MediaFileCacheManager(File cacheDir, DownloadManager downloadManager, StorageSpaceMonitor storageSpaceMonitor, SdkDispatchers dispatchers, LoggerInstance logger) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        Intrinsics.checkNotNullParameter(storageSpaceMonitor, "storageSpaceMonitor");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.cacheDir = cacheDir;
        this.downloadManager = downloadManager;
        this.storageSpaceMonitor = storageSpaceMonitor;
        this.dispatchers = dispatchers;
        this.logger = logger;
        this.scope = LazyKt.lazy(new Function0<CoroutineScope>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$scope$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CoroutineScope invoke() {
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.this$0.dispatchers.getIo()));
            }
        });
        this.configuration = defaultConfiguration;
        this.mediaFileMetadataManager = LazyKt.lazy(new Function0<MediaFileMetadataManager>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$mediaFileMetadataManager$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MediaFileMetadataManager invoke() {
                return new MediaFileMetadataManager(this.this$0.dispatchers, this.this$0.logger);
            }
        });
        this.cleanupMutex = MutexKt.Mutex$default(false, 1, null);
        this.mediaFileHolderMapLock = new Object();
        this.mediaFileHolderMap = new LinkedHashMap();
    }

    public /* synthetic */ MediaFileCacheManager(File file, DownloadManager downloadManager, StorageSpaceMonitor storageSpaceMonitor, SdkDispatchers sdkDispatchers, LoggerInstance loggerInstance, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, downloadManager, storageSpaceMonitor, (i & 8) != 0 ? SdkDispatchers.INSTANCE.getDefault() : sdkDispatchers, (i & 16) != 0 ? EmptyLoggerInstance.INSTANCE.getINSTANCE() : loggerInstance);
    }

    private final CoroutineScope getScope() {
        return (CoroutineScope) this.scope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaFileMetadataManager getMediaFileMetadataManager() {
        return (MediaFileMetadataManager) this.mediaFileMetadataManager.getValue();
    }

    public final void configure(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
    }

    public final void onSessionStarted() {
        Configuration configuration = this.configuration;
        if (configuration.getCleanConfiguration().getTriggerOnStartup()) {
            this.logger.d(TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.onSessionStarted.1
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Cleanup is triggered by new session event";
                }
            });
            BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new C62342(configuration, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$onSessionStarted$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$onSessionStarted$2", f = "MediaFileCacheManager.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    static final class C62342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Configuration $configuration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C62342(Configuration configuration, Continuation<? super C62342> continuation) {
            super(2, continuation);
            this.$configuration = configuration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaFileCacheManager.this.new C62342(this.$configuration, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C62342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (MediaFileCacheManager.this.cleanup(this.$configuration, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onCachingStart(Continuation<? super Unit> continuation) {
        Configuration configuration = this.configuration;
        if (configuration.getCleanConfiguration().getTriggerOnCaching()) {
            this.logger.d(TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.onCachingStart.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Cleanup is triggered by cache started event";
                }
            });
            Object objCleanup = cleanup(configuration, continuation);
            return objCleanup == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCleanup : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void onLowDiskSpace() {
        Configuration configuration = this.configuration;
        if (configuration.getCleanConfiguration().getTriggerOnDiskIssue()) {
            this.logger.d(TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.onLowDiskSpace.1
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Cleanup is triggered by low disk space event";
                }
            });
            BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new C62322(configuration, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$onLowDiskSpace$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$onLowDiskSpace$2", f = "MediaFileCacheManager.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    static final class C62322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Configuration $configuration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C62322(Configuration configuration, Continuation<? super C62322> continuation) {
            super(2, continuation);
            this.$configuration = configuration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaFileCacheManager.this.new C62322(this.$configuration, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C62322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (MediaFileCacheManager.this.cleanup(this.$configuration, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void holdMediaFile(final File mediaFile, final Object holder) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.logger.d(TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.holdMediaFile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Hold media file " + mediaFile.getName() + ", holder: " + holder;
            }
        });
        synchronized (this.mediaFileHolderMapLock) {
            LinkedHashSet linkedHashSet = this.mediaFileHolderMap.get(mediaFile.getPath());
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                Map<String, Set<Object>> map = this.mediaFileHolderMap;
                String path = mediaFile.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "mediaFile.path");
                map.put(path, linkedHashSet);
            }
            linkedHashSet.add(holder);
        }
        printHolderStat();
    }

    public final void unholdMediaFile(final File mediaFile, final Object holder) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.logger.d(TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.unholdMediaFile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Unhold media file " + mediaFile.getName() + ", holder: " + holder;
            }
        });
        synchronized (this.mediaFileHolderMapLock) {
            Set<Object> set = this.mediaFileHolderMap.get(mediaFile.getPath());
            if (set != null) {
                set.remove(holder);
            }
            if (set != null && set.isEmpty()) {
                this.mediaFileHolderMap.remove(mediaFile.getPath());
            }
            Unit unit = Unit.INSTANCE;
        }
        printHolderStat();
    }

    public final void unholdMediaFiles(final Object holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.logger.d(TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.unholdMediaFiles.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Unhold holder's media files, holder: " + holder;
            }
        });
        synchronized (this.mediaFileHolderMapLock) {
            for (String str : CollectionsKt.toList(this.mediaFileHolderMap.keySet())) {
                Set<Object> set = this.mediaFileHolderMap.get(str);
                if (set != null) {
                    set.remove(holder);
                }
                if (set != null && set.isEmpty()) {
                    this.mediaFileHolderMap.remove(str);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        printHolderStat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMediaFileInUse(File mediaFile) {
        boolean z;
        synchronized (this.mediaFileHolderMapLock) {
            z = this.mediaFileHolderMap.get(mediaFile.getPath()) != null;
        }
        return z;
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/bidmachine/util/cache/MediaFileMetadata;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$2", f = "MediaFileCacheManager.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    static final class C62292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MediaFileMetadata>, Object> {
        final /* synthetic */ File $mediaFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C62292(File file, Continuation<? super C62292> continuation) {
            super(2, continuation);
            this.$mediaFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaFileCacheManager.this.new C62292(this.$mediaFile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MediaFileMetadata> continuation) {
            return ((C62292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object mediaFileMetadata = MediaFileCacheManager.this.getMediaFileMetadataManager().getMediaFileMetadata(this.$mediaFile, this);
            return mediaFileMetadata == coroutine_suspended ? coroutine_suspended : mediaFileMetadata;
        }
    }

    public final Object getMediaFileMetadata(File file, Continuation<? super MediaFileMetadata> continuation) {
        return BuildersKt.withContext(this.dispatchers.getIo(), new C62292(file, null), continuation);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$4, reason: invalid class name */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/bidmachine/util/cache/MediaFileMetadata;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileMetadata$4", f = "MediaFileCacheManager.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MediaFileMetadata>, Object> {
        final /* synthetic */ String $mediaUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$mediaUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaFileCacheManager.this.new AnonymousClass4(this.$mediaUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MediaFileMetadata> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MediaFileCacheManager mediaFileCacheManager = MediaFileCacheManager.this;
            File resourceCacheFile$bidmachine_android_sdk_bd_3_7_1 = mediaFileCacheManager.getResourceCacheFile$bidmachine_android_sdk_bd_3_7_1(this.$mediaUrl);
            if (resourceCacheFile$bidmachine_android_sdk_bd_3_7_1 == null) {
                return null;
            }
            this.label = 1;
            Object mediaFileMetadata = mediaFileCacheManager.getMediaFileMetadata(resourceCacheFile$bidmachine_android_sdk_bd_3_7_1, this);
            return mediaFileMetadata == coroutine_suspended ? coroutine_suspended : mediaFileMetadata;
        }
    }

    public final Object getMediaFileMetadata(String str, Continuation<? super MediaFileMetadata> continuation) {
        return BuildersKt.withContext(this.dispatchers.getIo(), new AnonymousClass4(str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX INFO: renamed from: getMediaFile-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14733getMediaFilegIAlus(String str, Continuation<? super Result<? extends File>> continuation) {
        MediaFileCacheManager$getMediaFile$1 mediaFileCacheManager$getMediaFile$1;
        if (continuation instanceof MediaFileCacheManager$getMediaFile$1) {
            mediaFileCacheManager$getMediaFile$1 = (MediaFileCacheManager$getMediaFile$1) continuation;
            if ((mediaFileCacheManager$getMediaFile$1.label & Integer.MIN_VALUE) != 0) {
                mediaFileCacheManager$getMediaFile$1.label -= Integer.MIN_VALUE;
            } else {
                mediaFileCacheManager$getMediaFile$1 = new MediaFileCacheManager$getMediaFile$1(this, continuation);
            }
        }
        Object objWithContext = mediaFileCacheManager$getMediaFile$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mediaFileCacheManager$getMediaFile$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = this.dispatchers.getIo();
            MediaFileCacheManager$getMediaFile$2 mediaFileCacheManager$getMediaFile$2 = new MediaFileCacheManager$getMediaFile$2(this, str, null);
            mediaFileCacheManager$getMediaFile$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, mediaFileCacheManager$getMediaFile$2, mediaFileCacheManager$getMediaFile$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX INFO: renamed from: getMediaFile-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14734getMediaFilegIAlus(List<String> list, Continuation<? super Result<? extends File>> continuation) {
        MediaFileCacheManager$getMediaFile$3 mediaFileCacheManager$getMediaFile$3;
        if (continuation instanceof MediaFileCacheManager$getMediaFile$3) {
            mediaFileCacheManager$getMediaFile$3 = (MediaFileCacheManager$getMediaFile$3) continuation;
            if ((mediaFileCacheManager$getMediaFile$3.label & Integer.MIN_VALUE) != 0) {
                mediaFileCacheManager$getMediaFile$3.label -= Integer.MIN_VALUE;
            } else {
                mediaFileCacheManager$getMediaFile$3 = new MediaFileCacheManager$getMediaFile$3(this, continuation);
            }
        }
        Object objWithContext = mediaFileCacheManager$getMediaFile$3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mediaFileCacheManager$getMediaFile$3.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = this.dispatchers.getIo();
            MediaFileCacheManager$getMediaFile$4 mediaFileCacheManager$getMediaFile$4 = new MediaFileCacheManager$getMediaFile$4(this, list, null);
            mediaFileCacheManager$getMediaFile$3.label = 1;
            objWithContext = BuildersKt.withContext(io2, mediaFileCacheManager$getMediaFile$4, mediaFileCacheManager$getMediaFile$3);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX INFO: renamed from: getMediaFileInternal-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14732getMediaFileInternalgIAlus(List<String> list, Continuation<? super Result<? extends File>> continuation) {
        MediaFileCacheManager$getMediaFileInternal$1 mediaFileCacheManager$getMediaFileInternal$1;
        if (continuation instanceof MediaFileCacheManager$getMediaFileInternal$1) {
            mediaFileCacheManager$getMediaFileInternal$1 = (MediaFileCacheManager$getMediaFileInternal$1) continuation;
            if ((mediaFileCacheManager$getMediaFileInternal$1.label & Integer.MIN_VALUE) != 0) {
                mediaFileCacheManager$getMediaFileInternal$1.label -= Integer.MIN_VALUE;
            } else {
                mediaFileCacheManager$getMediaFileInternal$1 = new MediaFileCacheManager$getMediaFileInternal$1(this, continuation);
            }
        }
        Object objWithContext = mediaFileCacheManager$getMediaFileInternal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mediaFileCacheManager$getMediaFileInternal$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = this.dispatchers.getIo();
            MediaFileCacheManager$getMediaFileInternal$2 mediaFileCacheManager$getMediaFileInternal$2 = new MediaFileCacheManager$getMediaFileInternal$2(list, this, null);
            mediaFileCacheManager$getMediaFileInternal$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, mediaFileCacheManager$getMediaFileInternal$2, mediaFileCacheManager$getMediaFileInternal$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX INFO: renamed from: awaitDownloadTask-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14730awaitDownloadTask0E7RQCE(DownloadManager.DownloadTask downloadTask, Function2<? super DownloadManager.DownloadData, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Result<? extends File>> continuation) {
        MediaFileCacheManager$awaitDownloadTask$1 mediaFileCacheManager$awaitDownloadTask$1;
        String str;
        DownloadManager.DownloadData downloadData;
        DownloadManager.DownloadData downloadData2;
        if (continuation instanceof MediaFileCacheManager$awaitDownloadTask$1) {
            mediaFileCacheManager$awaitDownloadTask$1 = (MediaFileCacheManager$awaitDownloadTask$1) continuation;
            if ((mediaFileCacheManager$awaitDownloadTask$1.label & Integer.MIN_VALUE) != 0) {
                mediaFileCacheManager$awaitDownloadTask$1.label -= Integer.MIN_VALUE;
            } else {
                mediaFileCacheManager$awaitDownloadTask$1 = new MediaFileCacheManager$awaitDownloadTask$1(this, continuation);
            }
        }
        Object obj = mediaFileCacheManager$awaitDownloadTask$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mediaFileCacheManager$awaitDownloadTask$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String url = downloadTask.getUrl();
            Deferred<Result<DownloadManager.DownloadData>> deferred = downloadTask.getDeferred();
            mediaFileCacheManager$awaitDownloadTask$1.L$0 = function2;
            mediaFileCacheManager$awaitDownloadTask$1.L$1 = url;
            mediaFileCacheManager$awaitDownloadTask$1.label = 1;
            Object objAwait = deferred.await(mediaFileCacheManager$awaitDownloadTask$1);
            if (objAwait != coroutine_suspended) {
                obj = objAwait;
                str = url;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            downloadData2 = (DownloadManager.DownloadData) mediaFileCacheManager$awaitDownloadTask$1.L$0;
            ResultKt.throwOnFailure(obj);
            downloadData = downloadData2;
            Result.Companion companion = Result.INSTANCE;
            return Result.m15024constructorimpl(downloadData.getOutput());
        }
        str = (String) mediaFileCacheManager$awaitDownloadTask$1.L$1;
        function2 = (Function2) mediaFileCacheManager$awaitDownloadTask$1.L$0;
        ResultKt.throwOnFailure(obj);
        Object value = ((Result) obj).getValue();
        if (Result.m15030isFailureimpl(value)) {
            Result.Companion companion2 = Result.INSTANCE;
            Exception excM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(value);
            if (excM15027exceptionOrNullimpl == null) {
                excM15027exceptionOrNullimpl = new Exception("Unknown error while download " + str);
            }
            return Result.m15024constructorimpl(ResultKt.createFailure(excM15027exceptionOrNullimpl));
        }
        if (Result.m15030isFailureimpl(value)) {
            value = null;
        }
        downloadData = (DownloadManager.DownloadData) value;
        if (downloadData == null || !downloadData.getOutput().exists()) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(new Exception("Download task (" + str + ") completed, but file not found")));
        }
        if (function2 != null) {
            mediaFileCacheManager$awaitDownloadTask$1.L$0 = downloadData;
            mediaFileCacheManager$awaitDownloadTask$1.L$1 = null;
            mediaFileCacheManager$awaitDownloadTask$1.label = 2;
            if (function2.invoke(downloadData, mediaFileCacheManager$awaitDownloadTask$1) != coroutine_suspended) {
                downloadData2 = downloadData;
                downloadData = downloadData2;
            }
            return coroutine_suspended;
        }
        Result.Companion companion4 = Result.INSTANCE;
        return Result.m15024constructorimpl(downloadData.getOutput());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: awaitDownloadTask-0E7RQCE$default, reason: not valid java name */
    static /* synthetic */ Object m14731awaitDownloadTask0E7RQCE$default(MediaFileCacheManager mediaFileCacheManager, DownloadManager.DownloadTask downloadTask, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        return mediaFileCacheManager.m14730awaitDownloadTask0E7RQCE(downloadTask, function2, continuation);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/bidmachine/util/cache/MediaFileCacheManager$RemoteMediaFileInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2", f = "MediaFileCacheManager.kt", i = {0, 0}, l = {303}, m = "invokeSuspend", n = {"downloadPolicy", "startTime"}, s = {"L$0", "J$0"})
    static final class C62352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RemoteMediaFileInfo>, Object> {
        final /* synthetic */ Configuration $configuration;
        final /* synthetic */ List<String> $mediaUrlList;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C62352(Configuration configuration, List<String> list, Continuation<? super C62352> continuation) {
            super(2, continuation);
            this.$configuration = configuration;
            this.$mediaUrlList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C62352 c62352 = MediaFileCacheManager.this.new C62352(this.$configuration, this.$mediaUrlList, continuation);
            c62352.L$0 = obj;
            return c62352;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RemoteMediaFileInfo> continuation) {
            return ((C62352) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objAwaitAll;
            DownloadPolicy downloadPolicy;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                LoggerInstance loggerInstance = MediaFileCacheManager.this.logger;
                final List<String> list = this.$mediaUrlList;
                loggerInstance.d(MediaFileCacheManager.TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.pickRemoteMediaFile.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Start picking best file from:\n" + CollectionsKt.joinToString$default(list, "\n", null, null, 0, null, null, 62, null);
                    }
                });
                DownloadPolicy downloadPolicy2 = this.$configuration.getPolicyConfiguration().getDownloadPolicy();
                long headRequestTimeout = this.$configuration.getConnectionConfiguration().getHeadRequestTimeout();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<String> list2 = this.$mediaUrlList;
                MediaFileCacheManager mediaFileCacheManager = MediaFileCacheManager.this;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(mediaFileCacheManager, (String) it.next(), headRequestTimeout, null), 3, null));
                    arrayList = arrayList2;
                    headRequestTimeout = headRequestTimeout;
                    mediaFileCacheManager = mediaFileCacheManager;
                }
                this.L$0 = downloadPolicy2;
                this.J$0 = jElapsedRealtime;
                this.label = 1;
                objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                downloadPolicy = downloadPolicy2;
                j = jElapsedRealtime;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                downloadPolicy = (DownloadPolicy) this.L$0;
                ResultKt.throwOnFailure(obj);
                objAwaitAll = obj;
            }
            List<String> list3 = this.$mediaUrlList;
            ArrayList arrayList3 = new ArrayList();
            int i2 = 0;
            for (Object obj2 : (Iterable) objAwaitAll) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Object value = ((Result) obj2).getValue();
                RemoteMediaFileInfo remoteMediaFileInfo = null;
                if (Result.m15030isFailureimpl(value)) {
                    value = null;
                }
                DownloadManager.CallData callData = (DownloadManager.CallData) value;
                if (callData != null) {
                    String str = list3.get(i2);
                    long jM14754getExecutionTimeUwyO8pc = callData.m14754getExecutionTimeUwyO8pc();
                    String strContentType = callData.contentType();
                    if (strContentType == null) {
                        strContentType = "";
                    }
                    String str2 = strContentType;
                    Long lContentLength = callData.contentLength();
                    remoteMediaFileInfo = new RemoteMediaFileInfo(str, jM14754getExecutionTimeUwyO8pc, str2, lContentLength != null ? lContentLength.longValue() : Long.MAX_VALUE, 0.0d, 16, null);
                }
                if (remoteMediaFileInfo != null) {
                    arrayList3.add(remoteMediaFileInfo);
                }
                i2 = i3;
            }
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(RemoteMediaFileInfo.m14737copyWPwdCS8$default((RemoteMediaFileInfo) it2.next(), null, 0L, null, 0L, downloadPolicy.getMaxPingTimeMs().scoreInverted(Duration.m16402getInWholeMillisecondsimpl(r8.m14740getPingTimeUwyO8pc())) + downloadPolicy.getMaxFileSizeBytes().scoreInverted(r8.getSize()), 15, null));
            }
            final ArrayList arrayList6 = arrayList5;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
            if (arrayList6.isEmpty()) {
                String str3 = (String) CollectionsKt.first((List) this.$mediaUrlList);
                Duration.Companion companion = Duration.INSTANCE;
                return new RemoteMediaFileInfo(str3, DurationKt.toDuration(jElapsedRealtime2, DurationUnit.MILLISECONDS), null, 0L, 0.0d, 28, null);
            }
            ArrayList arrayList7 = arrayList6;
            Iterator it3 = arrayList7.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it3.next();
            if (it3.hasNext()) {
                double score = ((RemoteMediaFileInfo) next).getScore();
                do {
                    Object next2 = it3.next();
                    double score2 = ((RemoteMediaFileInfo) next2).getScore();
                    if (Double.compare(score, score2) < 0) {
                        next = next2;
                        score = score2;
                    }
                } while (it3.hasNext());
            }
            RemoteMediaFileInfo remoteMediaFileInfo2 = (RemoteMediaFileInfo) next;
            MediaFileCacheManager.this.logger.d(MediaFileCacheManager.TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.pickRemoteMediaFile.2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Download and score stat:\n" + CollectionsKt.joinToString$default(arrayList6, "\n", null, null, 0, null, null, 62, null);
                }
            });
            if (remoteMediaFileInfo2.getScore() > 1.0E-4d) {
                return remoteMediaFileInfo2;
            }
            Iterator it4 = arrayList7.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next3 = it4.next();
            if (it4.hasNext()) {
                long size = ((RemoteMediaFileInfo) next3).getSize();
                do {
                    Object next4 = it4.next();
                    long size2 = ((RemoteMediaFileInfo) next4).getSize();
                    if (size > size2) {
                        next3 = next4;
                        size = size2;
                    }
                } while (it4.hasNext());
            }
            return (RemoteMediaFileInfo) next3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object pickRemoteMediaFile(Configuration configuration, List<String> list, Continuation<? super RemoteMediaFileInfo> continuation) {
        return BuildersKt.withContext(this.dispatchers.getIo(), new C62352(configuration, list, null), continuation);
    }

    public final File getResourceCacheFile$bidmachine_android_sdk_bd_3_7_1(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return FileUtilsKt.createFileByUrl(this.cacheDir, url);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$cleanup$2, reason: invalid class name */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$cleanup$2", f = "MediaFileCacheManager.kt", i = {0, 0, 0, 0}, l = {369}, m = "invokeSuspend", n = {"evictionPolicy", "removedFilesCount", "$this$forEach$iv", "mediaFile"}, s = {"L$0", "L$1", "L$2", "L$4"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Configuration $configuration;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ MediaFileCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Configuration configuration, MediaFileCacheManager mediaFileCacheManager, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$configuration = configuration;
            this.this$0 = mediaFileCacheManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$configuration, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0149  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0151  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x01db  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0124 -> B:60:0x01d3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0142 -> B:49:0x0145). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EvictionPolicy evictionPolicy;
            final Ref.IntRef intRef;
            MediaFileCacheManager mediaFileCacheManager;
            EvictionPolicy evictionPolicy2;
            int i;
            Ref.IntRef intRef2;
            int length;
            File[] fileArr;
            Object obj2;
            int i2;
            int i3;
            double d;
            double dScoreInverted;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            int i5 = 1;
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$configuration.getPolicyConfiguration().getEvictionPolicyList().isEmpty()) {
                    this.this$0.logger.d(MediaFileCacheManager.TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.cleanup.2.1
                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Cleanup is skipped due to empty eviction policy list";
                        }
                    });
                    return Unit.INSTANCE;
                }
                final StorageSpaceMonitor.StorageSpaceStat storageSpaceStat = this.this$0.storageSpaceMonitor.getStorageSpaceStat();
                Object next = null;
                if (storageSpaceStat != null) {
                    double usedStorageSpaceInPercent = storageSpaceStat.getUsedStorageSpaceInPercent();
                    Iterator<T> it = this.$configuration.getPolicyConfiguration().getEvictionPolicyList().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next2 = it.next();
                        EvictionPolicy evictionPolicy3 = (EvictionPolicy) next2;
                        if (evictionPolicy3.getMinDiskAppliedPercent() <= usedStorageSpaceInPercent && usedStorageSpaceInPercent < evictionPolicy3.getMaxDiskAppliedPercent()) {
                            next = next2;
                            break;
                        }
                    }
                    evictionPolicy = (EvictionPolicy) next;
                } else {
                    Iterator<T> it2 = this.$configuration.getPolicyConfiguration().getEvictionPolicyList().iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            double minDiskAppliedPercent = ((EvictionPolicy) next).getMinDiskAppliedPercent();
                            do {
                                Object next3 = it2.next();
                                double minDiskAppliedPercent2 = ((EvictionPolicy) next3).getMinDiskAppliedPercent();
                                if (Double.compare(minDiskAppliedPercent, minDiskAppliedPercent2) < 0) {
                                    next = next3;
                                    minDiskAppliedPercent = minDiskAppliedPercent2;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    evictionPolicy = (EvictionPolicy) next;
                }
                if (evictionPolicy == null) {
                    this.this$0.logger.d(MediaFileCacheManager.TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.cleanup.2.2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            StringBuilder sb = new StringBuilder("Cleanup is skipped due not existing eviction policy (free space ");
                            StorageSpaceMonitor.StorageSpaceStat storageSpaceStat2 = storageSpaceStat;
                            return sb.append(storageSpaceStat2 != null ? Double.valueOf(storageSpaceStat2.getAvailableStorageSpaceInPercent()) : null).append("%)").toString();
                        }
                    });
                    return Unit.INSTANCE;
                }
                intRef = new Ref.IntRef();
                File file = this.this$0.cacheDir;
                final MediaFileCacheManager mediaFileCacheManager2 = this.this$0;
                File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$cleanup$2$$ExternalSyntheticLambda0
                    @Override // java.io.FileFilter
                    public final boolean accept(File file2) {
                        return MediaFileCacheManager.AnonymousClass2.invokeSuspend$lambda$2(mediaFileCacheManager2, file2);
                    }
                });
                if (fileArrListFiles != null) {
                    mediaFileCacheManager = this.this$0;
                    evictionPolicy2 = evictionPolicy;
                    i = 0;
                    intRef2 = intRef;
                    length = fileArrListFiles.length;
                    fileArr = fileArrListFiles;
                    if (i >= length) {
                    }
                }
                this.this$0.logger.d(MediaFileCacheManager.TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.cleanup.2.5
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Cleanup is finished, total removed count: " + intRef.element;
                    }
                });
                this.this$0.getMediaFileMetadataManager().resetMemoryCache();
                return Unit.INSTANCE;
            }
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = this.I$1;
            i = this.I$0;
            final File mediaFile = (File) this.L$4;
            mediaFileCacheManager = (MediaFileCacheManager) this.L$3;
            fileArr = (File[]) this.L$2;
            intRef2 = (Ref.IntRef) this.L$1;
            evictionPolicy2 = (EvictionPolicy) this.L$0;
            ResultKt.throwOnFailure(obj);
            Object mediaFileMetadata = obj;
            MediaFileMetadata mediaFileMetadata2 = (MediaFileMetadata) mediaFileMetadata;
            if (mediaFileMetadata2 != null) {
                obj2 = coroutine_suspended;
                i2 = i5;
                i3 = i;
            } else {
                double dScoreInverted2 = evictionPolicy2.getMaxTtlMs().scoreInverted(System.currentTimeMillis() - mediaFileMetadata2.getLastUsedTime().getTime());
                i2 = i5;
                i3 = i;
                double dScore = evictionPolicy2.getMinFrequency().score(mediaFileMetadata2.getUsageFrequency());
                obj2 = coroutine_suspended;
                if (MimeTypes.INSTANCE.isVideo(mediaFileMetadata2.getMimeType())) {
                    d = dScore;
                    dScoreInverted = evictionPolicy2.getMaxVideoSizeBytes().scoreInverted(mediaFileMetadata2.getSizeBytes());
                } else {
                    d = dScore;
                    dScoreInverted = evictionPolicy2.getMaxImageSizeBytes().scoreInverted(mediaFileMetadata2.getSizeBytes());
                }
                if (dScoreInverted2 + d + dScoreInverted < evictionPolicy2.getScore()) {
                    intRef2.element++;
                    MediaFileMetadataManager mediaFileMetadataManager = mediaFileCacheManager.getMediaFileMetadataManager();
                    Intrinsics.checkNotNullExpressionValue(mediaFile, "mediaFile");
                    mediaFileMetadataManager.deleteMediaFileMetadata(mediaFile);
                    FileUtilsKt.deleteFile(mediaFile);
                    mediaFileCacheManager.logger.d(MediaFileCacheManager.TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$cleanup$2$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Remove from cache: " + mediaFile.getName();
                        }
                    });
                }
            }
            i = i3;
            i++;
            i5 = i2;
            coroutine_suspended = obj2;
            if (i >= length) {
                mediaFile = fileArr[i];
                Intrinsics.checkNotNullExpressionValue(mediaFile, "mediaFile");
                if (mediaFileCacheManager.isMediaFileInUse(mediaFile)) {
                    obj2 = coroutine_suspended;
                    i2 = i5;
                    i++;
                    i5 = i2;
                    coroutine_suspended = obj2;
                    if (i >= length) {
                        intRef = intRef2;
                        this.this$0.logger.d(MediaFileCacheManager.TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.cleanup.2.5
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final String invoke() {
                                return "Cleanup is finished, total removed count: " + intRef.element;
                            }
                        });
                        this.this$0.getMediaFileMetadataManager().resetMemoryCache();
                        return Unit.INSTANCE;
                    }
                } else {
                    MediaFileMetadataManager mediaFileMetadataManager2 = mediaFileCacheManager.getMediaFileMetadataManager();
                    this.L$0 = evictionPolicy2;
                    this.L$1 = intRef2;
                    this.L$2 = fileArr;
                    this.L$3 = mediaFileCacheManager;
                    this.L$4 = mediaFile;
                    this.I$0 = i;
                    this.I$1 = length;
                    this.label = i5;
                    mediaFileMetadata = mediaFileMetadataManager2.getMediaFileMetadata(mediaFile, this);
                    if (mediaFileMetadata == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    MediaFileMetadata mediaFileMetadata22 = (MediaFileMetadata) mediaFileMetadata;
                    if (mediaFileMetadata22 != null) {
                    }
                    i = i3;
                    i++;
                    i5 = i2;
                    coroutine_suspended = obj2;
                    if (i >= length) {
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$2(MediaFileCacheManager mediaFileCacheManager, File file) {
            Intrinsics.checkNotNullExpressionValue(file, "file");
            return mediaFileCacheManager.isMediaFile(file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cleanup(Configuration configuration, Continuation<? super Unit> continuation) {
        Object objWithContextAndLock = withContextAndLock(this.dispatchers.getIo(), this.cleanupMutex, new AnonymousClass2(configuration, this, null), continuation);
        return objWithContextAndLock == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContextAndLock : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMediaFile(File file) {
        return StringsKt.isBlank(FilesKt.getExtension(file));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$withContextAndLock$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$withContextAndLock$2", f = "MediaFileCacheManager.kt", i = {0, 0, 1}, l = {601, 402}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C62392<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super T>, Object> $block;
        final /* synthetic */ Mutex $mutex;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C62392(Mutex mutex, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super C62392> continuation) {
            super(2, continuation);
            this.$mutex = mutex;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C62392 c62392 = new C62392(this.$mutex, this.$block, continuation);
            c62392.L$0 = obj;
            return c62392;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C62392) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Mutex mutex;
            Function2<CoroutineScope, Continuation<? super T>, Object> function2;
            Mutex mutex2;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = (CoroutineScope) this.L$0;
                    mutex = this.$mutex;
                    function2 = this.$block;
                    this.L$0 = coroutineScope;
                    this.L$1 = mutex;
                    this.L$2 = function2;
                    this.label = 1;
                    if (mutex.lock(null, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        mutex2.unlock(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                function2 = (Function2) this.L$2;
                Mutex mutex3 = (Mutex) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                this.L$0 = mutex;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                Object objInvoke = function2.invoke(coroutineScope, this);
                if (objInvoke != coroutine_suspended) {
                    mutex2 = mutex;
                    obj = objInvoke;
                    mutex2.unlock(null);
                    return obj;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                mutex2 = mutex;
                th = th3;
                mutex2.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object withContextAndLock(CoroutineContext coroutineContext, Mutex mutex, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return BuildersKt.withContext(coroutineContext, new C62392(mutex, function2, null), continuation);
    }

    private final void printHolderStat() {
        this.logger.d(TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager.printHolderStat.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("Holder stat:");
                Object obj = MediaFileCacheManager.this.mediaFileHolderMapLock;
                MediaFileCacheManager mediaFileCacheManager = MediaFileCacheManager.this;
                synchronized (obj) {
                    if (mediaFileCacheManager.mediaFileHolderMap.isEmpty()) {
                        sb.append("\n No active holds");
                    } else {
                        for (Map.Entry entry : mediaFileCacheManager.mediaFileHolderMap.entrySet()) {
                            sb.append("\nFile: " + ((String) entry.getKey()) + "\nHolders: [" + CollectionsKt.joinToString$default((Iterable) entry.getValue(), ", ", null, null, 0, null, null, 62, null) + AbstractJsonLexerKt.END_LIST);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
                return string;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\nø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0016\u001a\u00020\u0005HÆ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$RemoteMediaFileInfo;", "", "url", "", "pingTime", "Lkotlin/time/Duration;", "contentType", ContentDisposition.Parameters.Size, "", "score", "", "(Ljava/lang/String;JLjava/lang/String;JDLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getContentType", "()Ljava/lang/String;", "getPingTime-UwyO8pc", "()J", "J", "getScore", "()D", "getSize", "getUrl", "component1", "component2", "component2-UwyO8pc", "component3", "component4", "component5", "copy", "copy-WPwdCS8", "(Ljava/lang/String;JLjava/lang/String;JD)Lio/bidmachine/util/cache/MediaFileCacheManager$RemoteMediaFileInfo;", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final /* data */ class RemoteMediaFileInfo {
        private final String contentType;
        private final long pingTime;
        private final double score;
        private final long size;
        private final String url;

        public /* synthetic */ RemoteMediaFileInfo(String str, long j, String str2, long j2, double d, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, str2, j2, d);
        }

        /* JADX INFO: renamed from: copy-WPwdCS8$default, reason: not valid java name */
        public static /* synthetic */ RemoteMediaFileInfo m14737copyWPwdCS8$default(RemoteMediaFileInfo remoteMediaFileInfo, String str, long j, String str2, long j2, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = remoteMediaFileInfo.url;
            }
            if ((i & 2) != 0) {
                j = remoteMediaFileInfo.pingTime;
            }
            if ((i & 4) != 0) {
                str2 = remoteMediaFileInfo.contentType;
            }
            if ((i & 8) != 0) {
                j2 = remoteMediaFileInfo.size;
            }
            if ((i & 16) != 0) {
                d = remoteMediaFileInfo.score;
            }
            String str3 = str2;
            return remoteMediaFileInfo.m14739copyWPwdCS8(str, j, str3, j2, d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name and from getter */
        public final long getPingTime() {
            return this.pingTime;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getScore() {
            return this.score;
        }

        /* JADX INFO: renamed from: copy-WPwdCS8, reason: not valid java name */
        public final RemoteMediaFileInfo m14739copyWPwdCS8(String url, long pingTime, String contentType, long size, double score) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new RemoteMediaFileInfo(url, pingTime, contentType, size, score, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemoteMediaFileInfo)) {
                return false;
            }
            RemoteMediaFileInfo remoteMediaFileInfo = (RemoteMediaFileInfo) other;
            return Intrinsics.areEqual(this.url, remoteMediaFileInfo.url) && Duration.m16396equalsimpl0(this.pingTime, remoteMediaFileInfo.pingTime) && Intrinsics.areEqual(this.contentType, remoteMediaFileInfo.contentType) && this.size == remoteMediaFileInfo.size && Double.compare(this.score, remoteMediaFileInfo.score) == 0;
        }

        public int hashCode() {
            return (((((((this.url.hashCode() * 31) + Duration.m16412hashCodeimpl(this.pingTime)) * 31) + this.contentType.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + Double.hashCode(this.score);
        }

        public String toString() {
            return "RemoteMediaFileInfo(url=" + this.url + ", pingTime=" + ((Object) Duration.m16431toStringimpl(this.pingTime)) + ", contentType=" + this.contentType + ", size=" + this.size + ", score=" + this.score + ')';
        }

        private RemoteMediaFileInfo(String str, long j, String str2, long j2, double d) {
            this.url = str;
            this.pingTime = j;
            this.contentType = str2;
            this.size = j2;
            this.score = d;
        }

        public final String getUrl() {
            return this.url;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ RemoteMediaFileInfo(String str, long j, String str2, long j2, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                Duration.Companion companion = Duration.INSTANCE;
                j = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
            }
            this(str, j, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? Long.MAX_VALUE : j2, (i & 16) != 0 ? 0.0d : d, null);
        }

        /* JADX INFO: renamed from: getPingTime-UwyO8pc, reason: not valid java name */
        public final long m14740getPingTimeUwyO8pc() {
            return this.pingTime;
        }

        public final String getContentType() {
            return this.contentType;
        }

        public final long getSize() {
            return this.size;
        }

        public final double getScore() {
            return this.score;
        }
    }

    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$Configuration;", "", "cleanConfiguration", "Lio/bidmachine/util/cache/MediaFileCacheManager$CleanConfiguration;", "connectionConfiguration", "Lio/bidmachine/util/cache/MediaFileCacheManager$ConnectionConfiguration;", "policyConfiguration", "Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyConfiguration;", "(Lio/bidmachine/util/cache/MediaFileCacheManager$CleanConfiguration;Lio/bidmachine/util/cache/MediaFileCacheManager$ConnectionConfiguration;Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyConfiguration;)V", "getCleanConfiguration", "()Lio/bidmachine/util/cache/MediaFileCacheManager$CleanConfiguration;", "getConnectionConfiguration", "()Lio/bidmachine/util/cache/MediaFileCacheManager$ConnectionConfiguration;", "getPolicyConfiguration", "()Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyConfiguration;", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Configuration {
        private final CleanConfiguration cleanConfiguration;
        private final ConnectionConfiguration connectionConfiguration;
        private final PolicyConfiguration policyConfiguration;

        public Configuration(CleanConfiguration cleanConfiguration, ConnectionConfiguration connectionConfiguration, PolicyConfiguration policyConfiguration) {
            Intrinsics.checkNotNullParameter(cleanConfiguration, "cleanConfiguration");
            Intrinsics.checkNotNullParameter(connectionConfiguration, "connectionConfiguration");
            Intrinsics.checkNotNullParameter(policyConfiguration, "policyConfiguration");
            this.cleanConfiguration = cleanConfiguration;
            this.connectionConfiguration = connectionConfiguration;
            this.policyConfiguration = policyConfiguration;
        }

        public final CleanConfiguration getCleanConfiguration() {
            return this.cleanConfiguration;
        }

        public final ConnectionConfiguration getConnectionConfiguration() {
            return this.connectionConfiguration;
        }

        public final PolicyConfiguration getPolicyConfiguration() {
            return this.policyConfiguration;
        }
    }

    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$CleanConfiguration;", "", "triggerOnStartup", "", "triggerOnCaching", "triggerOnDiskIssue", "(ZZZ)V", "getTriggerOnCaching", "()Z", "getTriggerOnDiskIssue", "getTriggerOnStartup", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CleanConfiguration {
        private final boolean triggerOnCaching;
        private final boolean triggerOnDiskIssue;
        private final boolean triggerOnStartup;

        public CleanConfiguration(boolean z, boolean z2, boolean z3) {
            this.triggerOnStartup = z;
            this.triggerOnCaching = z2;
            this.triggerOnDiskIssue = z3;
        }

        public final boolean getTriggerOnStartup() {
            return this.triggerOnStartup;
        }

        public final boolean getTriggerOnCaching() {
            return this.triggerOnCaching;
        }

        public final boolean getTriggerOnDiskIssue() {
            return this.triggerOnDiskIssue;
        }
    }

    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0018\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$ConnectionConfiguration;", "", "headRequestTimeout", "Lkotlin/time/Duration;", "downloadRequestTimeout", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDownloadRequestTimeout-UwyO8pc", "()J", "J", "getHeadRequestTimeout-UwyO8pc", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ConnectionConfiguration {
        private final long downloadRequestTimeout;
        private final long headRequestTimeout;

        public /* synthetic */ ConnectionConfiguration(long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2);
        }

        private ConnectionConfiguration(long j, long j2) {
            this.headRequestTimeout = j;
            this.downloadRequestTimeout = j2;
        }

        /* JADX INFO: renamed from: getHeadRequestTimeout-UwyO8pc, reason: not valid java name and from getter */
        public final long getHeadRequestTimeout() {
            return this.headRequestTimeout;
        }

        /* JADX INFO: renamed from: getDownloadRequestTimeout-UwyO8pc, reason: not valid java name and from getter */
        public final long getDownloadRequestTimeout() {
            return this.downloadRequestTimeout;
        }
    }

    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyConfiguration;", "", "downloadPolicy", "Lio/bidmachine/util/cache/MediaFileCacheManager$DownloadPolicy;", "evictionPolicyList", "", "Lio/bidmachine/util/cache/MediaFileCacheManager$EvictionPolicy;", "(Lio/bidmachine/util/cache/MediaFileCacheManager$DownloadPolicy;Ljava/util/List;)V", "getDownloadPolicy", "()Lio/bidmachine/util/cache/MediaFileCacheManager$DownloadPolicy;", "getEvictionPolicyList", "()Ljava/util/List;", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PolicyConfiguration {
        private final DownloadPolicy downloadPolicy;
        private final List<EvictionPolicy> evictionPolicyList;

        public PolicyConfiguration(DownloadPolicy downloadPolicy, List<EvictionPolicy> evictionPolicyList) {
            Intrinsics.checkNotNullParameter(downloadPolicy, "downloadPolicy");
            Intrinsics.checkNotNullParameter(evictionPolicyList, "evictionPolicyList");
            this.downloadPolicy = downloadPolicy;
            this.evictionPolicyList = evictionPolicyList;
        }

        public final DownloadPolicy getDownloadPolicy() {
            return this.downloadPolicy;
        }

        public final List<EvictionPolicy> getEvictionPolicyList() {
            return this.evictionPolicyList;
        }
    }

    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$DownloadPolicy;", "", "maxPingTimeMs", "Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;", "maxFileSizeBytes", "(Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;)V", "getMaxFileSizeBytes", "()Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;", "getMaxPingTimeMs", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class DownloadPolicy {
        private final PolicyLimit maxFileSizeBytes;
        private final PolicyLimit maxPingTimeMs;

        public DownloadPolicy(PolicyLimit maxPingTimeMs, PolicyLimit maxFileSizeBytes) {
            Intrinsics.checkNotNullParameter(maxPingTimeMs, "maxPingTimeMs");
            Intrinsics.checkNotNullParameter(maxFileSizeBytes, "maxFileSizeBytes");
            this.maxPingTimeMs = maxPingTimeMs;
            this.maxFileSizeBytes = maxFileSizeBytes;
        }

        public final PolicyLimit getMaxPingTimeMs() {
            return this.maxPingTimeMs;
        }

        public final PolicyLimit getMaxFileSizeBytes() {
            return this.maxFileSizeBytes;
        }
    }

    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\u0015"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$EvictionPolicy;", "", "score", "", "minDiskAppliedPercent", "maxDiskAppliedPercent", "maxTtlMs", "Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;", "minFrequency", "maxImageSizeBytes", "maxVideoSizeBytes", "(DDDLio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;)V", "getMaxDiskAppliedPercent", "()D", "getMaxImageSizeBytes", "()Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;", "getMaxTtlMs", "getMaxVideoSizeBytes", "getMinDiskAppliedPercent", "getMinFrequency", "getScore", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class EvictionPolicy {
        private final double maxDiskAppliedPercent;
        private final PolicyLimit maxImageSizeBytes;
        private final PolicyLimit maxTtlMs;
        private final PolicyLimit maxVideoSizeBytes;
        private final double minDiskAppliedPercent;
        private final PolicyLimit minFrequency;
        private final double score;

        public EvictionPolicy(double d, double d2, double d3, PolicyLimit maxTtlMs, PolicyLimit minFrequency, PolicyLimit maxImageSizeBytes, PolicyLimit maxVideoSizeBytes) {
            Intrinsics.checkNotNullParameter(maxTtlMs, "maxTtlMs");
            Intrinsics.checkNotNullParameter(minFrequency, "minFrequency");
            Intrinsics.checkNotNullParameter(maxImageSizeBytes, "maxImageSizeBytes");
            Intrinsics.checkNotNullParameter(maxVideoSizeBytes, "maxVideoSizeBytes");
            this.score = d;
            this.minDiskAppliedPercent = d2;
            this.maxDiskAppliedPercent = d3;
            this.maxTtlMs = maxTtlMs;
            this.minFrequency = minFrequency;
            this.maxImageSizeBytes = maxImageSizeBytes;
            this.maxVideoSizeBytes = maxVideoSizeBytes;
        }

        public final double getScore() {
            return this.score;
        }

        public final double getMinDiskAppliedPercent() {
            return this.minDiskAppliedPercent;
        }

        public final double getMaxDiskAppliedPercent() {
            return this.maxDiskAppliedPercent;
        }

        public final PolicyLimit getMaxTtlMs() {
            return this.maxTtlMs;
        }

        public final PolicyLimit getMinFrequency() {
            return this.minFrequency;
        }

        public final PolicyLimit getMaxImageSizeBytes() {
            return this.maxImageSizeBytes;
        }

        public final PolicyLimit getMaxVideoSizeBytes() {
            return this.maxVideoSizeBytes;
        }
    }

    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$PolicyLimit;", "", "threshold", "", "weight", "", "(JD)V", "getThreshold", "()J", "getWeight", "()D", "score", "input", "scoreInverted", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PolicyLimit {
        private final long threshold;
        private final double weight;

        public PolicyLimit(long j, double d) {
            this.threshold = j;
            this.weight = d;
        }

        public final long getThreshold() {
            return this.threshold;
        }

        public final double getWeight() {
            return this.weight;
        }

        public final double score(double input) {
            long j = this.threshold;
            if (j == 0) {
                return 0.0d;
            }
            return this.weight * RangesKt.coerceIn(input / j, 0.0d, 1.0d);
        }

        public final double scoreInverted(double input) {
            long j = this.threshold;
            if (j == 0) {
                return 0.0d;
            }
            return this.weight * RangesKt.coerceIn(((double) 1) - (input / j), 0.0d, 1.0d);
        }
    }

    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/bidmachine/util/cache/MediaFileCacheManager$Companion;", "", "()V", "TAG", "", "defaultConfiguration", "Lio/bidmachine/util/cache/MediaFileCacheManager$Configuration;", "getDefaultConfiguration", "()Lio/bidmachine/util/cache/MediaFileCacheManager$Configuration;", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Configuration getDefaultConfiguration() {
            return MediaFileCacheManager.defaultConfiguration;
        }
    }

    static {
        CleanConfiguration cleanConfiguration = new CleanConfiguration(true, true, true);
        Duration.Companion companion = Duration.INSTANCE;
        long duration = DurationKt.toDuration(10, DurationUnit.SECONDS);
        Duration.Companion companion2 = Duration.INSTANCE;
        ConnectionConfiguration connectionConfiguration = new ConnectionConfiguration(duration, DurationKt.toDuration(10, DurationUnit.MINUTES), null);
        DownloadPolicy downloadPolicy = new DownloadPolicy(new PolicyLimit(500L, 0.8d), new PolicyLimit(5242880L, 0.4d));
        Duration.Companion companion3 = Duration.INSTANCE;
        defaultConfiguration = new Configuration(cleanConfiguration, connectionConfiguration, new PolicyConfiguration(downloadPolicy, CollectionsKt.listOf(new EvictionPolicy(0.1d, 0.0d, 1.0d, new PolicyLimit(Duration.m16402getInWholeMillisecondsimpl(DurationKt.toDuration(3, DurationUnit.DAYS)), 1.0d), new PolicyLimit(0L, 0.0d), new PolicyLimit(0L, 0.0d), new PolicyLimit(0L, 0.0d)))));
    }
}
