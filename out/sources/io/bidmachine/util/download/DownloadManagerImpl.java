package io.bidmachine.util.download;

import android.content.Context;
import com.amazon.a.a.o.b;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.download.DownloadManagerImpl;
import io.bidmachine.util.file.FileUtilsKt;
import io.bidmachine.util.log.EmptyLoggerInstance;
import io.bidmachine.util.log.LoggerInstance;
import io.bidmachine.util.network.FileResponseProcessor;
import io.bidmachine.util.network.HeadersResponseProcessor;
import io.bidmachine.util.network.Method;
import io.bidmachine.util.network.NetworkError;
import io.bidmachine.util.network.NetworkRequest;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: DownloadManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u00020\u0001:\u0005;<=>?Bx\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012M\b\u0002\u0010\u0006\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\u0010J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0018\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0005H\u0002J-\u0010*\u001a\u00020\u00142\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010,H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\b-J\u0013\u0010.\u001a\u00020\u001aH\u0081@ø\u0001\u0001¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0005H\u0016J1\u00102\u001a\b\u0012\u0004\u0012\u000204032\u0006\u0010'\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010,H\u0096@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0001¢\u0006\u0004\b5\u00106JA\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000208030\u00192\u0006\u00109\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010,H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\b:R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dRS\u0010\u0006\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b\"\u0010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006@"}, d2 = {"Lio/bidmachine/util/download/DownloadManagerImpl;", "Lio/bidmachine/util/download/DownloadManager;", "context", "Landroid/content/Context;", "tempDir", "Ljava/io/File;", "contentFetcherBuilder", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "tempDownloadDir", "Lio/bidmachine/util/log/LoggerInstance;", "logger", "Lio/bidmachine/util/download/DownloadManagerImpl$ContentFetcher;", "dispatchers", "Lio/bidmachine/util/SdkDispatchers;", "(Landroid/content/Context;Ljava/io/File;Lkotlin/jvm/functions/Function3;Lio/bidmachine/util/SdkDispatchers;Lio/bidmachine/util/log/LoggerInstance;)V", "activeDownloads", "", "Lio/bidmachine/util/download/DownloadManagerImpl$DownloadKey;", "Lio/bidmachine/util/download/DownloadManager$DownloadTask;", "activeDownloadsLock", "", "applicationContext", "cleanupDeferred", "Lkotlinx/coroutines/Deferred;", "", "contentFetcher", "getContentFetcher", "()Lio/bidmachine/util/download/DownloadManagerImpl$ContentFetcher;", "contentFetcher$delegate", "Lkotlin/Lazy;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "scope$delegate", "cleanupNotCompletedDownloads", "createDownloadKey", "url", "", "outputFile", "download", "timeout", "Lkotlin/time/Duration;", "download-moChb0s", "ensureCleanupCompleted", "ensureCleanupCompleted$bidmachine_android_sdk_bd_3_7_1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveDownloadTask", "getHeadCallData", "Lkotlin/Result;", "Lio/bidmachine/util/download/DownloadManager$CallData;", "getHeadCallData-2Ivn440", "(Ljava/lang/String;Lkotlin/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runDownload", "Lio/bidmachine/util/download/DownloadManager$DownloadData;", "downloadKey", "runDownload-Q2Q30fc", "Companion", "ContentFetcher", "CoroutineNetworkRequestListener", "DownloadKey", "NetworkContentFetcher", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DownloadManagerImpl implements DownloadManager {
    private static final String TAG = "DownloadManager";
    private final Map<DownloadKey, DownloadManager.DownloadTask> activeDownloads;
    private final Object activeDownloadsLock;
    private final Context applicationContext;
    private final Deferred<Unit> cleanupDeferred;

    /* JADX INFO: renamed from: contentFetcher$delegate, reason: from kotlin metadata */
    private final Lazy contentFetcher;
    private final Function3<Context, File, LoggerInstance, ContentFetcher> contentFetcherBuilder;
    private final SdkDispatchers dispatchers;
    private final LoggerInstance logger;

    /* JADX INFO: renamed from: scope$delegate, reason: from kotlin metadata */
    private final Lazy scope;
    private final File tempDir;

    /* JADX INFO: compiled from: DownloadManagerImpl.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J;\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH¦@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH¦@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lio/bidmachine/util/download/DownloadManagerImpl$ContentFetcher;", "", b.au, "Lkotlin/Result;", "Lio/bidmachine/util/download/DownloadManager$DownloadData;", "url", "", "outputFile", "Ljava/io/File;", "timeout", "Lkotlin/time/Duration;", "get-WS52aQU", "(Ljava/lang/String;Ljava/io/File;Lkotlin/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "head", "Lio/bidmachine/util/download/DownloadManager$CallData;", "head-2Ivn440", "(Ljava/lang/String;Lkotlin/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface ContentFetcher {
        /* JADX INFO: renamed from: get-WS52aQU, reason: not valid java name */
        Object mo14760getWS52aQU(String str, File file, Duration duration, Continuation<? super Result<DownloadManager.DownloadData>> continuation);

        /* JADX INFO: renamed from: head-2Ivn440, reason: not valid java name */
        Object mo14761head2Ivn440(String str, Duration duration, Continuation<? super Result<DownloadManager.CallData>> continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DownloadManagerImpl(Context context, File tempDir, Function3<? super Context, ? super File, ? super LoggerInstance, ? extends ContentFetcher> contentFetcherBuilder, SdkDispatchers dispatchers, LoggerInstance logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        Intrinsics.checkNotNullParameter(contentFetcherBuilder, "contentFetcherBuilder");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.tempDir = tempDir;
        this.contentFetcherBuilder = contentFetcherBuilder;
        this.dispatchers = dispatchers;
        this.logger = logger;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
        this.scope = LazyKt.lazy(new Function0<CoroutineScope>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$scope$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CoroutineScope invoke() {
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.this$0.dispatchers.getIo()));
            }
        });
        this.contentFetcher = LazyKt.lazy(new Function0<ContentFetcher>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$contentFetcher$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final DownloadManagerImpl.ContentFetcher invoke() {
                return (DownloadManagerImpl.ContentFetcher) this.this$0.contentFetcherBuilder.invoke(this.this$0.applicationContext, this.this$0.tempDir, this.this$0.logger);
            }
        });
        this.activeDownloadsLock = new Object();
        this.activeDownloads = new LinkedHashMap();
        this.cleanupDeferred = cleanupNotCompletedDownloads();
    }

    public /* synthetic */ DownloadManagerImpl(Context context, File file, AnonymousClass1 anonymousClass1, SdkDispatchers sdkDispatchers, LoggerInstance loggerInstance, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, file, (i & 4) != 0 ? new Function3<Context, File, LoggerInstance, NetworkContentFetcher>() { // from class: io.bidmachine.util.download.DownloadManagerImpl.1
            @Override // kotlin.jvm.functions.Function3
            public final NetworkContentFetcher invoke(Context context2, File tempDownloadDir, LoggerInstance logger) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(tempDownloadDir, "tempDownloadDir");
                Intrinsics.checkNotNullParameter(logger, "logger");
                return new NetworkContentFetcher(context2, tempDownloadDir, logger);
            }
        } : anonymousClass1, (i & 8) != 0 ? SdkDispatchers.INSTANCE.getDefault() : sdkDispatchers, (i & 16) != 0 ? EmptyLoggerInstance.INSTANCE.getINSTANCE() : loggerInstance);
    }

    private final CoroutineScope getScope() {
        return (CoroutineScope) this.scope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentFetcher getContentFetcher() {
        return (ContentFetcher) this.contentFetcher.getValue();
    }

    /* JADX INFO: renamed from: io.bidmachine.util.download.DownloadManagerImpl$cleanupNotCompletedDownloads$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadManagerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.download.DownloadManagerImpl$cleanupNotCompletedDownloads$1", f = "DownloadManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C62431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C62431(Continuation<? super C62431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadManagerImpl.this.new C62431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C62431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final Ref.IntRef intRef = new Ref.IntRef();
            FileUtilsKt.deleteChildFiles(DownloadManagerImpl.this.tempDir, new Function1<File, Boolean>() { // from class: io.bidmachine.util.download.DownloadManagerImpl.cleanupNotCompletedDownloads.1.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(File it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    boolean zIsFile = it.isFile();
                    if (zIsFile) {
                        intRef.element++;
                    }
                    return Boolean.valueOf(zIsFile);
                }
            });
            DownloadManagerImpl.this.logger.d(DownloadManagerImpl.TAG, new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl.cleanupNotCompletedDownloads.1.2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Cleanup unused files completed, removed count: " + intRef.element;
                }
            });
            return Unit.INSTANCE;
        }
    }

    private final Deferred<Unit> cleanupNotCompletedDownloads() {
        return BuildersKt__Builders_commonKt.async$default(getScope(), this.dispatchers.getIo(), null, new C62431(null), 2, null);
    }

    public final Object ensureCleanupCompleted$bidmachine_android_sdk_bd_3_7_1(Continuation<? super Unit> continuation) {
        Object objAwait = this.cleanupDeferred.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.bidmachine.util.download.DownloadManager
    /* JADX INFO: renamed from: getHeadCallData-2Ivn440 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo14750getHeadCallData2Ivn440(String str, Duration duration, Continuation<? super Result<DownloadManager.CallData>> continuation) {
        DownloadManagerImpl$getHeadCallData$1 downloadManagerImpl$getHeadCallData$1;
        if (continuation instanceof DownloadManagerImpl$getHeadCallData$1) {
            downloadManagerImpl$getHeadCallData$1 = (DownloadManagerImpl$getHeadCallData$1) continuation;
            if ((downloadManagerImpl$getHeadCallData$1.label & Integer.MIN_VALUE) != 0) {
                downloadManagerImpl$getHeadCallData$1.label -= Integer.MIN_VALUE;
            } else {
                downloadManagerImpl$getHeadCallData$1 = new DownloadManagerImpl$getHeadCallData$1(this, continuation);
            }
        }
        Object objWithContext = downloadManagerImpl$getHeadCallData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = downloadManagerImpl$getHeadCallData$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = this.dispatchers.getIo();
            DownloadManagerImpl$getHeadCallData$2 downloadManagerImpl$getHeadCallData$2 = new DownloadManagerImpl$getHeadCallData$2(this, str, duration, null);
            downloadManagerImpl$getHeadCallData$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, downloadManagerImpl$getHeadCallData$2, downloadManagerImpl$getHeadCallData$1);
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

    @Override // io.bidmachine.util.download.DownloadManager
    public DownloadManager.DownloadTask getActiveDownloadTask(String url, File outputFile) {
        DownloadManager.DownloadTask downloadTask;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        synchronized (this.activeDownloadsLock) {
            downloadTask = this.activeDownloads.get(createDownloadKey(url, outputFile));
        }
        return downloadTask;
    }

    @Override // io.bidmachine.util.download.DownloadManager
    /* JADX INFO: renamed from: download-moChb0s */
    public DownloadManager.DownloadTask mo14749downloadmoChb0s(final String url, File outputFile, Duration timeout) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        synchronized (this.activeDownloadsLock) {
            DownloadKey downloadKeyCreateDownloadKey = createDownloadKey(url, outputFile);
            DownloadManager.DownloadTask downloadTask = this.activeDownloads.get(downloadKeyCreateDownloadKey);
            if (downloadTask != null) {
                this.logger.d(TAG, new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$download$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Active download detected: " + url;
                    }
                });
                return downloadTask;
            }
            DownloadManager.DownloadTask downloadTask2 = new DownloadManager.DownloadTask(url, m14759runDownloadQ2Q30fc(downloadKeyCreateDownloadKey, url, outputFile, timeout));
            this.activeDownloads.put(downloadKeyCreateDownloadKey, downloadTask2);
            return downloadTask2;
        }
    }

    /* JADX INFO: renamed from: runDownload-Q2Q30fc, reason: not valid java name */
    private final Deferred<Result<DownloadManager.DownloadData>> m14759runDownloadQ2Q30fc(DownloadKey downloadKey, String url, File outputFile, Duration timeout) {
        return BuildersKt__Builders_commonKt.async$default(getScope(), null, null, new DownloadManagerImpl$runDownload$1(this, url, outputFile, timeout, downloadKey, null), 3, null);
    }

    private final DownloadKey createDownloadKey(String url, File outputFile) {
        String path = outputFile.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "outputFile.path");
        return new DownloadKey(url, path);
    }

    /* JADX INFO: compiled from: DownloadManagerImpl.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ;\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lio/bidmachine/util/download/DownloadManagerImpl$NetworkContentFetcher;", "Lio/bidmachine/util/download/DownloadManagerImpl$ContentFetcher;", "context", "Landroid/content/Context;", "tempDownloadDir", "Ljava/io/File;", "logger", "Lio/bidmachine/util/log/LoggerInstance;", "(Landroid/content/Context;Ljava/io/File;Lio/bidmachine/util/log/LoggerInstance;)V", "applicationContext", b.au, "Lkotlin/Result;", "Lio/bidmachine/util/download/DownloadManager$DownloadData;", "url", "", "outputFile", "timeout", "Lkotlin/time/Duration;", "get-WS52aQU", "(Ljava/lang/String;Ljava/io/File;Lkotlin/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "head", "Lio/bidmachine/util/download/DownloadManager$CallData;", "head-2Ivn440", "(Ljava/lang/String;Lkotlin/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class NetworkContentFetcher implements ContentFetcher {
        private final Context applicationContext;
        private final LoggerInstance logger;
        private final File tempDownloadDir;

        public NetworkContentFetcher(Context context, File tempDownloadDir, LoggerInstance logger) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tempDownloadDir, "tempDownloadDir");
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.tempDownloadDir = tempDownloadDir;
            this.logger = logger;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.applicationContext = applicationContext;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        @Override // io.bidmachine.util.download.DownloadManagerImpl.ContentFetcher
        /* JADX INFO: renamed from: get-WS52aQU */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object mo14760getWS52aQU(final String str, File file, Duration duration, Continuation<? super Result<DownloadManager.DownloadData>> continuation) {
            DownloadManagerImpl$NetworkContentFetcher$get$1 downloadManagerImpl$NetworkContentFetcher$get$1;
            if (continuation instanceof DownloadManagerImpl$NetworkContentFetcher$get$1) {
                downloadManagerImpl$NetworkContentFetcher$get$1 = (DownloadManagerImpl$NetworkContentFetcher$get$1) continuation;
                if ((downloadManagerImpl$NetworkContentFetcher$get$1.label & Integer.MIN_VALUE) != 0) {
                    downloadManagerImpl$NetworkContentFetcher$get$1.label -= Integer.MIN_VALUE;
                } else {
                    downloadManagerImpl$NetworkContentFetcher$get$1 = new DownloadManagerImpl$NetworkContentFetcher$get$1(this, continuation);
                }
            }
            Object result = downloadManagerImpl$NetworkContentFetcher$get$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = downloadManagerImpl$NetworkContentFetcher$get$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(result);
                downloadManagerImpl$NetworkContentFetcher$get$1.L$0 = this;
                downloadManagerImpl$NetworkContentFetcher$get$1.L$1 = str;
                downloadManagerImpl$NetworkContentFetcher$get$1.L$2 = file;
                downloadManagerImpl$NetworkContentFetcher$get$1.L$3 = duration;
                downloadManagerImpl$NetworkContentFetcher$get$1.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(downloadManagerImpl$NetworkContentFetcher$get$1), 1);
                cancellableContinuationImpl.initCancellability();
                CoroutineNetworkRequestListener coroutineNetworkRequestListener = new CoroutineNetworkRequestListener(cancellableContinuationImpl, new Function2<NetworkRequest<File>, File, Result<? extends DownloadManager.DownloadData>>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$listener$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Result<? extends DownloadManager.DownloadData> invoke(NetworkRequest<File> networkRequest, File file2) {
                        return Result.m15023boximpl(m14762invokegIAlus(networkRequest, file2));
                    }

                    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                    public final Object m14762invokegIAlus(NetworkRequest<File> networkRequest, File file2) {
                        LoggerInstance loggerInstance = this.this$0.logger;
                        final String str2 = str;
                        loggerInstance.d("DownloadManager", new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$listener$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final String invoke() {
                                return "Download success: " + str2;
                            }
                        });
                        Duration executionTime = networkRequest != null ? networkRequest.getExecutionTime() : null;
                        if (file2 != null && executionTime != null) {
                            Result.Companion companion = Result.INSTANCE;
                            return Result.m15024constructorimpl(new DownloadManager.DownloadData(executionTime.getRawValue(), file2, null));
                        }
                        Result.Companion companion2 = Result.INSTANCE;
                        return Result.m15024constructorimpl(null);
                    }
                }, new Function2<NetworkRequest<File>, NetworkError, Result<? extends DownloadManager.DownloadData>>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$listener$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Result<? extends DownloadManager.DownloadData> invoke(NetworkRequest<File> networkRequest, NetworkError networkError) {
                        return Result.m15023boximpl(m14763invokegIAlus(networkRequest, networkError));
                    }

                    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                    public final Object m14763invokegIAlus(NetworkRequest<File> networkRequest, final NetworkError networkError) {
                        Intrinsics.checkNotNullParameter(networkError, "networkError");
                        LoggerInstance loggerInstance = this.this$0.logger;
                        final String str2 = str;
                        loggerInstance.w("DownloadManager", new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$listener$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final String invoke() {
                                return "Download failed (" + networkError.getThrowable().getMessage() + "): " + str2;
                            }
                        });
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m15024constructorimpl(ResultKt.createFailure(networkError.getThrowable()));
                    }
                });
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder(str, Method.Get).setResponseProcessor(new FileResponseProcessor(this.applicationContext, file, this.tempDownloadDir)).setListener(coroutineNetworkRequestListener).setTimeoutMs(duration != null ? Boxing.boxLong(Duration.m16402getInWholeMillisecondsimpl(duration.getRawValue())) : null).build();
                coroutineNetworkRequestListener.setRequest(networkRequestBuild);
                this.logger.d(DownloadManagerImpl.TAG, new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Starting download " + str;
                    }
                });
                NetworkRequest.send$default(networkRequestBuild, null, 1, null);
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(downloadManagerImpl$NetworkContentFetcher$get$1);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(result);
            }
            return ((Result) result).getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        @Override // io.bidmachine.util.download.DownloadManagerImpl.ContentFetcher
        /* JADX INFO: renamed from: head-2Ivn440 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object mo14761head2Ivn440(String str, Duration duration, Continuation<? super Result<DownloadManager.CallData>> continuation) {
            DownloadManagerImpl$NetworkContentFetcher$head$1 downloadManagerImpl$NetworkContentFetcher$head$1;
            if (continuation instanceof DownloadManagerImpl$NetworkContentFetcher$head$1) {
                downloadManagerImpl$NetworkContentFetcher$head$1 = (DownloadManagerImpl$NetworkContentFetcher$head$1) continuation;
                if ((downloadManagerImpl$NetworkContentFetcher$head$1.label & Integer.MIN_VALUE) != 0) {
                    downloadManagerImpl$NetworkContentFetcher$head$1.label -= Integer.MIN_VALUE;
                } else {
                    downloadManagerImpl$NetworkContentFetcher$head$1 = new DownloadManagerImpl$NetworkContentFetcher$head$1(this, continuation);
                }
            }
            Object result = downloadManagerImpl$NetworkContentFetcher$head$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = downloadManagerImpl$NetworkContentFetcher$head$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(result);
                downloadManagerImpl$NetworkContentFetcher$head$1.L$0 = str;
                downloadManagerImpl$NetworkContentFetcher$head$1.L$1 = duration;
                downloadManagerImpl$NetworkContentFetcher$head$1.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(downloadManagerImpl$NetworkContentFetcher$head$1), 1);
                cancellableContinuationImpl.initCancellability();
                CoroutineNetworkRequestListener coroutineNetworkRequestListener = new CoroutineNetworkRequestListener(cancellableContinuationImpl, new Function2<NetworkRequest<Map<String, ? extends List<? extends String>>>, Map<String, ? extends List<? extends String>>, Result<? extends DownloadManager.CallData>>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Result<? extends DownloadManager.CallData> invoke(NetworkRequest<Map<String, ? extends List<? extends String>>> networkRequest, Map<String, ? extends List<? extends String>> map) {
                        return Result.m15023boximpl(m14764invokegIAlus(networkRequest, map));
                    }

                    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                    public final Object m14764invokegIAlus(NetworkRequest<Map<String, List<String>>> networkRequest, Map<String, ? extends List<String>> map) {
                        long duration2;
                        Duration executionTime;
                        Result.Companion companion = Result.INSTANCE;
                        if (networkRequest == null || (executionTime = networkRequest.getExecutionTime()) == null) {
                            Duration.Companion companion2 = Duration.INSTANCE;
                            duration2 = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
                        } else {
                            duration2 = executionTime.getRawValue();
                        }
                        if (map == null) {
                            map = MapsKt.emptyMap();
                        }
                        return Result.m15024constructorimpl(new DownloadManager.CallData(duration2, map, null));
                    }
                }, new Function2<NetworkRequest<Map<String, ? extends List<? extends String>>>, NetworkError, Result<? extends DownloadManager.CallData>>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Result<? extends DownloadManager.CallData> invoke(NetworkRequest<Map<String, ? extends List<? extends String>>> networkRequest, NetworkError networkError) {
                        return Result.m15023boximpl(m14765invokegIAlus(networkRequest, networkError));
                    }

                    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                    public final Object m14765invokegIAlus(NetworkRequest<Map<String, List<String>>> networkRequest, NetworkError networkError) {
                        Intrinsics.checkNotNullParameter(networkError, "networkError");
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m15024constructorimpl(ResultKt.createFailure(networkError.getThrowable()));
                    }
                });
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder(str, Method.Head).setResponseProcessor(new HeadersResponseProcessor()).setListener(coroutineNetworkRequestListener).setTimeoutMs(duration != null ? Boxing.boxLong(Duration.m16402getInWholeMillisecondsimpl(duration.getRawValue())) : null).build();
                coroutineNetworkRequestListener.setRequest(networkRequestBuild);
                NetworkRequest.send$default(networkRequestBuild, null, 1, null);
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(downloadManagerImpl$NetworkContentFetcher$head$1);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(result);
            }
            return ((Result) result).getValue();
        }
    }

    /* JADX INFO: compiled from: DownloadManagerImpl.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0095\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012@\u0010\u0006\u001a<\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00028\u00010\u0007\u0012>\u0010\r\u001a:\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0017\u0010\u0017\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0018R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000RF\u0010\r\u001a:\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014RH\u0010\u0006\u001a<\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lio/bidmachine/util/download/DownloadManagerImpl$CoroutineNetworkRequestListener;", "T", "R", "Lio/bidmachine/util/network/NetworkRequest$Listener;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "successBuilder", "Lkotlin/Function2;", "Lio/bidmachine/util/network/NetworkRequest;", "Lkotlin/ParameterName;", "name", "request", "response", "errorBuilder", "Lio/bidmachine/util/network/NetworkError;", "networkError", "(Lkotlinx/coroutines/CancellableContinuation;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "getRequest", "()Lio/bidmachine/util/network/NetworkRequest;", "setRequest", "(Lio/bidmachine/util/network/NetworkRequest;)V", "onError", "", "onSuccess", "(Ljava/lang/Object;)V", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class CoroutineNetworkRequestListener<T, R> implements NetworkRequest.Listener<T> {
        private final CancellableContinuation<R> continuation;
        private final Function2<NetworkRequest<T>, NetworkError, R> errorBuilder;
        private NetworkRequest<T> request;
        private final Function2<NetworkRequest<T>, T, R> successBuilder;

        /* JADX WARN: Multi-variable type inference failed */
        public CoroutineNetworkRequestListener(CancellableContinuation<? super R> continuation, Function2<? super NetworkRequest<T>, ? super T, ? extends R> successBuilder, Function2<? super NetworkRequest<T>, ? super NetworkError, ? extends R> errorBuilder) {
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            Intrinsics.checkNotNullParameter(successBuilder, "successBuilder");
            Intrinsics.checkNotNullParameter(errorBuilder, "errorBuilder");
            this.continuation = continuation;
            this.successBuilder = successBuilder;
            this.errorBuilder = errorBuilder;
        }

        public final NetworkRequest<T> getRequest() {
            return this.request;
        }

        public final void setRequest(NetworkRequest<T> networkRequest) {
            this.request = networkRequest;
        }

        @Override // io.bidmachine.util.network.NetworkRequest.Listener
        public void onSuccess(T response) {
            if (this.continuation.isActive()) {
                CancellableContinuation<R> cancellableContinuation = this.continuation;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m15024constructorimpl(this.successBuilder.invoke(this.request, response)));
            }
        }

        @Override // io.bidmachine.util.network.NetworkRequest.Listener
        public void onError(NetworkError networkError) {
            Intrinsics.checkNotNullParameter(networkError, "networkError");
            if (this.continuation.isActive()) {
                CancellableContinuation<R> cancellableContinuation = this.continuation;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m15024constructorimpl(this.errorBuilder.invoke(this.request, networkError)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DownloadManagerImpl.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/bidmachine/util/download/DownloadManagerImpl$DownloadKey;", "", "url", "", "outputFilePath", "(Ljava/lang/String;Ljava/lang/String;)V", "getOutputFilePath", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final /* data */ class DownloadKey {
        private final String outputFilePath;
        private final String url;

        public static /* synthetic */ DownloadKey copy$default(DownloadKey downloadKey, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = downloadKey.url;
            }
            if ((i & 2) != 0) {
                str2 = downloadKey.outputFilePath;
            }
            return downloadKey.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOutputFilePath() {
            return this.outputFilePath;
        }

        public final DownloadKey copy(String url, String outputFilePath) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(outputFilePath, "outputFilePath");
            return new DownloadKey(url, outputFilePath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadKey)) {
                return false;
            }
            DownloadKey downloadKey = (DownloadKey) other;
            return Intrinsics.areEqual(this.url, downloadKey.url) && Intrinsics.areEqual(this.outputFilePath, downloadKey.outputFilePath);
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.outputFilePath.hashCode();
        }

        public String toString() {
            return "DownloadKey(url=" + this.url + ", outputFilePath=" + this.outputFilePath + ')';
        }

        public DownloadKey(String url, String outputFilePath) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(outputFilePath, "outputFilePath");
            this.url = url;
            this.outputFilePath = outputFilePath;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getOutputFilePath() {
            return this.outputFilePath;
        }
    }
}
