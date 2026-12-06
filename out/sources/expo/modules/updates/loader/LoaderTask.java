package expo.modules.updates.loader;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.common.util.UriUtil;
import com.revenuecat.purchases.hybridcommon.ui.HybridPurchaseLogicBridge;
import com.sun.jna.Callback;
import expo.modules.updates.UpdatesConfiguration;
import expo.modules.updates.UpdatesUtils;
import expo.modules.updates.db.DatabaseHolder;
import expo.modules.updates.db.Reaper;
import expo.modules.updates.db.UpdatesDatabase;
import expo.modules.updates.db.entity.AssetEntity;
import expo.modules.updates.db.entity.UpdateEntity;
import expo.modules.updates.launcher.DatabaseLauncher;
import expo.modules.updates.launcher.Launcher;
import expo.modules.updates.loader.Loader;
import expo.modules.updates.loader.RemoteLoader;
import expo.modules.updates.loader.UpdateDirective;
import expo.modules.updates.loader.UpdateResponsePart;
import expo.modules.updates.logging.UpdatesErrorCode;
import expo.modules.updates.logging.UpdatesLogger;
import expo.modules.updates.manifest.EmbeddedManifestUtils;
import expo.modules.updates.manifest.EmbeddedUpdate;
import expo.modules.updates.manifest.ManifestMetadata;
import expo.modules.updates.manifest.ResponseHeaderData;
import expo.modules.updates.manifest.Update;
import expo.modules.updates.selectionpolicy.SelectionPolicy;
import java.io.File;
import java.util.Date;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoaderTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 52\u00020\u0001:\u000512345BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010#\u001a\u00020$H\u0086@¢\u0006\u0002\u0010%J\u000e\u0010&\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u0018\u0010'\u001a\u00020$2\u000e\u0010(\u001a\n\u0018\u00010)j\u0004\u0018\u0001`*H\u0002J\b\u0010+\u001a\u00020$H\u0002J\b\u0010,\u001a\u00020$H\u0002J\b\u0010-\u001a\u00020$H\u0002J\u000e\u0010.\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u000e\u0010/\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\b\u00100\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lexpo/modules/updates/loader/LoaderTask;", "", "context", "Landroid/content/Context;", "configuration", "Lexpo/modules/updates/UpdatesConfiguration;", "databaseHolder", "Lexpo/modules/updates/db/DatabaseHolder;", "directory", "Ljava/io/File;", "fileDownloader", "Lexpo/modules/updates/loader/FileDownloader;", "selectionPolicy", "Lexpo/modules/updates/selectionpolicy/SelectionPolicy;", "logger", "Lexpo/modules/updates/logging/UpdatesLogger;", Callback.METHOD_NAME, "Lexpo/modules/updates/loader/LoaderTask$LoaderTaskCallback;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/content/Context;Lexpo/modules/updates/UpdatesConfiguration;Lexpo/modules/updates/db/DatabaseHolder;Ljava/io/File;Lexpo/modules/updates/loader/FileDownloader;Lexpo/modules/updates/selectionpolicy/SelectionPolicy;Lexpo/modules/updates/logging/UpdatesLogger;Lexpo/modules/updates/loader/LoaderTask$LoaderTaskCallback;Lkotlinx/coroutines/CoroutineScope;)V", "value", "", "isRunning", "()Z", "isReadyToLaunch", "timeoutFinished", "hasLaunched", "isUpToDate", "handlerThread", "Landroid/os/HandlerThread;", "candidateLauncher", "Lexpo/modules/updates/launcher/Launcher;", "finalizedLauncher", "start", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchRemoteUpdate", "finish", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "maybeFinish", "stopTimer", "timeout", "launchFallbackUpdateFromDisk", "launchRemoteUpdateInBackground", "runReaper", "RemoteUpdateStatus", "RemoteCheckResultNotAvailableReason", "RemoteCheckResult", "LoaderTaskCallback", "Companion", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoaderTask {
    private static final String TAG = "LoaderTask";
    private final LoaderTaskCallback callback;
    private Launcher candidateLauncher;
    private final UpdatesConfiguration configuration;
    private final Context context;
    private final DatabaseHolder databaseHolder;
    private final File directory;
    private final FileDownloader fileDownloader;
    private Launcher finalizedLauncher;
    private final HandlerThread handlerThread;
    private boolean hasLaunched;
    private boolean isReadyToLaunch;
    private boolean isRunning;
    private boolean isUpToDate;
    private final UpdatesLogger logger;
    private final CoroutineScope scope;
    private final SelectionPolicy selectionPolicy;
    private boolean timeoutFinished;

    /* JADX INFO: compiled from: LoaderTask.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J(\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J*\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\u0010!\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H&¨\u0006\""}, d2 = {"Lexpo/modules/updates/loader/LoaderTask$LoaderTaskCallback;", "", "onFailure", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSuccess", "launcher", "Lexpo/modules/updates/launcher/Launcher;", "isUpToDate", "", "onFinishedAllLoading", "onCachedUpdateLoaded", "update", "Lexpo/modules/updates/db/entity/UpdateEntity;", "onRemoteUpdateManifestResponseUpdateLoaded", "Lexpo/modules/updates/manifest/Update;", "onRemoteCheckForUpdateStarted", "onRemoteCheckForUpdateFinished", "result", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult;", "onRemoteUpdateLoadStarted", "onRemoteUpdateAssetLoaded", UriUtil.LOCAL_ASSET_SCHEME, "Lexpo/modules/updates/db/entity/AssetEntity;", "successfulAssetCount", "", "failedAssetCount", "totalAssetCount", "onRemoteUpdateFinished", "status", "Lexpo/modules/updates/loader/LoaderTask$RemoteUpdateStatus;", "exception", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface LoaderTaskCallback {

        /* JADX INFO: compiled from: LoaderTask.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onRemoteCheckForUpdateFinished(LoaderTaskCallback loaderTaskCallback, RemoteCheckResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            public static void onRemoteCheckForUpdateStarted(LoaderTaskCallback loaderTaskCallback) {
            }

            public static void onRemoteUpdateAssetLoaded(LoaderTaskCallback loaderTaskCallback, AssetEntity asset, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(asset, "asset");
            }

            public static void onRemoteUpdateLoadStarted(LoaderTaskCallback loaderTaskCallback) {
            }
        }

        boolean onCachedUpdateLoaded(UpdateEntity update);

        void onFailure(Exception e);

        void onFinishedAllLoading();

        void onRemoteCheckForUpdateFinished(RemoteCheckResult result);

        void onRemoteCheckForUpdateStarted();

        void onRemoteUpdateAssetLoaded(AssetEntity asset, int successfulAssetCount, int failedAssetCount, int totalAssetCount);

        void onRemoteUpdateFinished(RemoteUpdateStatus status, UpdateEntity update, Exception exception);

        void onRemoteUpdateLoadStarted();

        void onRemoteUpdateManifestResponseUpdateLoaded(Update update);

        void onSuccess(Launcher launcher, boolean isUpToDate);
    }

    /* JADX INFO: renamed from: expo.modules.updates.loader.LoaderTask$launchFallbackUpdateFromDisk$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoaderTask.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.loader.LoaderTask", f = "LoaderTask.kt", i = {0, 0, 0, 1, 1}, l = {289, 299, 305, 307, 310}, m = "launchFallbackUpdateFromDisk", n = {"database", "launcher", "embeddedUpdate", "database", "launcher"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoaderTask.this.launchFallbackUpdateFromDisk(this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.loader.LoaderTask$launchRemoteUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoaderTask.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.loader.LoaderTask", f = "LoaderTask.kt", i = {}, l = {205}, m = "launchRemoteUpdate", n = {}, s = {})
    static final class C60781 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C60781(Continuation<? super C60781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoaderTask.this.launchRemoteUpdate(this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.loader.LoaderTask$launchRemoteUpdateInBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoaderTask.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.loader.LoaderTask", f = "LoaderTask.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {327, 374, 388}, m = "launchRemoteUpdateInBackground", n = {"database", "progressJob", "database", "progressJob", "progressJob", "availableUpdate", "newLauncher"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C60791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C60791(Continuation<? super C60791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoaderTask.this.launchRemoteUpdateInBackground(this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.loader.LoaderTask$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoaderTask.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.loader.LoaderTask", f = "LoaderTask.kt", i = {0, 1, 2, 3}, l = {170, 177, 184, 197}, m = "start", n = {"shouldCheckForUpdate", "shouldCheckForUpdate", "shouldCheckForUpdate", "e"}, s = {"Z$0", "Z$0", "Z$0", "L$0"})
    static final class C60801 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C60801(Continuation<? super C60801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoaderTask.this.start(this);
        }
    }

    public LoaderTask(Context context, UpdatesConfiguration configuration, DatabaseHolder databaseHolder, File directory, FileDownloader fileDownloader, SelectionPolicy selectionPolicy, UpdatesLogger logger, LoaderTaskCallback callback, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(databaseHolder, "databaseHolder");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.configuration = configuration;
        this.databaseHolder = databaseHolder;
        this.directory = directory;
        this.fileDownloader = fileDownloader;
        this.selectionPolicy = selectionPolicy;
        this.logger = logger;
        this.callback = callback;
        this.scope = scope;
        this.handlerThread = new HandlerThread("expo-updates-timer");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LoaderTask.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/updates/loader/LoaderTask$RemoteUpdateStatus;", "", "<init>", "(Ljava/lang/String;I)V", HybridPurchaseLogicBridge.RESULT_ERROR, "NO_UPDATE_AVAILABLE", "UPDATE_AVAILABLE", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RemoteUpdateStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RemoteUpdateStatus[] $VALUES;
        public static final RemoteUpdateStatus ERROR = new RemoteUpdateStatus(HybridPurchaseLogicBridge.RESULT_ERROR, 0);
        public static final RemoteUpdateStatus NO_UPDATE_AVAILABLE = new RemoteUpdateStatus("NO_UPDATE_AVAILABLE", 1);
        public static final RemoteUpdateStatus UPDATE_AVAILABLE = new RemoteUpdateStatus("UPDATE_AVAILABLE", 2);

        private static final /* synthetic */ RemoteUpdateStatus[] $values() {
            return new RemoteUpdateStatus[]{ERROR, NO_UPDATE_AVAILABLE, UPDATE_AVAILABLE};
        }

        public static EnumEntries<RemoteUpdateStatus> getEntries() {
            return $ENTRIES;
        }

        private RemoteUpdateStatus(String str, int i) {
        }

        static {
            RemoteUpdateStatus[] remoteUpdateStatusArr$values = $values();
            $VALUES = remoteUpdateStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(remoteUpdateStatusArr$values);
        }

        public static RemoteUpdateStatus valueOf(String str) {
            return (RemoteUpdateStatus) Enum.valueOf(RemoteUpdateStatus.class, str);
        }

        public static RemoteUpdateStatus[] values() {
            return (RemoteUpdateStatus[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LoaderTask.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResultNotAvailableReason;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NO_UPDATE_AVAILABLE_ON_SERVER", "UPDATE_REJECTED_BY_SELECTION_POLICY", "UPDATE_PREVIOUSLY_FAILED", "ROLLBACK_REJECTED_BY_SELECTION_POLICY", "ROLLBACK_NO_EMBEDDED", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RemoteCheckResultNotAvailableReason {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RemoteCheckResultNotAvailableReason[] $VALUES;
        private final String value;
        public static final RemoteCheckResultNotAvailableReason NO_UPDATE_AVAILABLE_ON_SERVER = new RemoteCheckResultNotAvailableReason("NO_UPDATE_AVAILABLE_ON_SERVER", 0, "noUpdateAvailableOnServer");
        public static final RemoteCheckResultNotAvailableReason UPDATE_REJECTED_BY_SELECTION_POLICY = new RemoteCheckResultNotAvailableReason("UPDATE_REJECTED_BY_SELECTION_POLICY", 1, "updateRejectedBySelectionPolicy");
        public static final RemoteCheckResultNotAvailableReason UPDATE_PREVIOUSLY_FAILED = new RemoteCheckResultNotAvailableReason("UPDATE_PREVIOUSLY_FAILED", 2, "updatePreviouslyFailed");
        public static final RemoteCheckResultNotAvailableReason ROLLBACK_REJECTED_BY_SELECTION_POLICY = new RemoteCheckResultNotAvailableReason("ROLLBACK_REJECTED_BY_SELECTION_POLICY", 3, "rollbackRejectedBySelectionPolicy");
        public static final RemoteCheckResultNotAvailableReason ROLLBACK_NO_EMBEDDED = new RemoteCheckResultNotAvailableReason("ROLLBACK_NO_EMBEDDED", 4, "rollbackNoEmbeddedConfiguration");

        private static final /* synthetic */ RemoteCheckResultNotAvailableReason[] $values() {
            return new RemoteCheckResultNotAvailableReason[]{NO_UPDATE_AVAILABLE_ON_SERVER, UPDATE_REJECTED_BY_SELECTION_POLICY, UPDATE_PREVIOUSLY_FAILED, ROLLBACK_REJECTED_BY_SELECTION_POLICY, ROLLBACK_NO_EMBEDDED};
        }

        public static EnumEntries<RemoteCheckResultNotAvailableReason> getEntries() {
            return $ENTRIES;
        }

        private RemoteCheckResultNotAvailableReason(String str, int i, String str2) {
            this.value = str2;
        }

        public final String getValue() {
            return this.value;
        }

        static {
            RemoteCheckResultNotAvailableReason[] remoteCheckResultNotAvailableReasonArr$values = $values();
            $VALUES = remoteCheckResultNotAvailableReasonArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(remoteCheckResultNotAvailableReasonArr$values);
        }

        public static RemoteCheckResultNotAvailableReason valueOf(String str) {
            return (RemoteCheckResultNotAvailableReason) Enum.valueOf(RemoteCheckResultNotAvailableReason.class, str);
        }

        public static RemoteCheckResultNotAvailableReason[] values() {
            return (RemoteCheckResultNotAvailableReason[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: LoaderTask.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult;", "", "status", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$Status;", "<init>", "(Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$Status;)V", "Status", "NoUpdateAvailable", "UpdateAvailable", "RollBackToEmbedded", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$NoUpdateAvailable;", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$RollBackToEmbedded;", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$UpdateAvailable;", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class RemoteCheckResult {
        private final Status status;

        public /* synthetic */ RemoteCheckResult(Status status, DefaultConstructorMarker defaultConstructorMarker) {
            this(status);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: LoaderTask.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NO_UPDATE_AVAILABLE", "UPDATE_AVAILABLE", "ROLL_BACK_TO_EMBEDDED", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static final class Status {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Status[] $VALUES;
            public static final Status NO_UPDATE_AVAILABLE = new Status("NO_UPDATE_AVAILABLE", 0);
            public static final Status UPDATE_AVAILABLE = new Status("UPDATE_AVAILABLE", 1);
            public static final Status ROLL_BACK_TO_EMBEDDED = new Status("ROLL_BACK_TO_EMBEDDED", 2);

            private static final /* synthetic */ Status[] $values() {
                return new Status[]{NO_UPDATE_AVAILABLE, UPDATE_AVAILABLE, ROLL_BACK_TO_EMBEDDED};
            }

            public static EnumEntries<Status> getEntries() {
                return $ENTRIES;
            }

            private Status(String str, int i) {
            }

            static {
                Status[] statusArr$values = $values();
                $VALUES = statusArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
            }

            public static Status valueOf(String str) {
                return (Status) Enum.valueOf(Status.class, str);
            }

            public static Status[] values() {
                return (Status[]) $VALUES.clone();
            }
        }

        private RemoteCheckResult(Status status) {
            this.status = status;
        }

        /* JADX INFO: compiled from: LoaderTask.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$NoUpdateAvailable;", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult;", "reason", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResultNotAvailableReason;", "<init>", "(Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResultNotAvailableReason;)V", "getReason", "()Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResultNotAvailableReason;", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NoUpdateAvailable extends RemoteCheckResult {
            private final RemoteCheckResultNotAvailableReason reason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NoUpdateAvailable(RemoteCheckResultNotAvailableReason reason) {
                super(Status.NO_UPDATE_AVAILABLE, null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final RemoteCheckResultNotAvailableReason getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: compiled from: LoaderTask.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$UpdateAvailable;", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult;", "manifest", "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "getManifest", "()Lorg/json/JSONObject;", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class UpdateAvailable extends RemoteCheckResult {
            private final JSONObject manifest;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateAvailable(JSONObject manifest) {
                super(Status.UPDATE_AVAILABLE, null);
                Intrinsics.checkNotNullParameter(manifest, "manifest");
                this.manifest = manifest;
            }

            public final JSONObject getManifest() {
                return this.manifest;
            }
        }

        /* JADX INFO: compiled from: LoaderTask.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult$RollBackToEmbedded;", "Lexpo/modules/updates/loader/LoaderTask$RemoteCheckResult;", "commitTime", "Ljava/util/Date;", "<init>", "(Ljava/util/Date;)V", "getCommitTime", "()Ljava/util/Date;", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class RollBackToEmbedded extends RemoteCheckResult {
            private final Date commitTime;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RollBackToEmbedded(Date commitTime) {
                super(Status.ROLL_BACK_TO_EMBEDDED, null);
                Intrinsics.checkNotNullParameter(commitTime, "commitTime");
                this.commitTime = commitTime;
            }

            public final Date getCommitTime() {
                return this.commitTime;
            }
        }
    }

    /* JADX INFO: renamed from: isRunning, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r12v0, types: [expo.modules.updates.loader.LoaderTask] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object start(Continuation<? super Unit> continuation) {
        C60801 c60801;
        Exception exc;
        if (continuation instanceof C60801) {
            c60801 = (C60801) continuation;
            if ((c60801.label & Integer.MIN_VALUE) != 0) {
                c60801.label -= Integer.MIN_VALUE;
            } else {
                c60801 = new C60801(continuation);
            }
        }
        Object obj = c60801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c60801.label;
        try {
        } catch (Exception e) {
            e = e;
            if (r2 == 0) {
                finish(e);
                this.isRunning = false;
                this.callback.onFinishedAllLoading();
                this.logger.error("Failed to launch embedded or launchable update", e, UpdatesErrorCode.UpdateFailedToLoad);
                return Unit.INSTANCE;
            }
            c60801.L$0 = e;
            c60801.label = 4;
            if (launchRemoteUpdate(c60801) != coroutine_suspended) {
                exc = e;
                e = exc;
                this.logger.error("Failed to launch embedded or launchable update", e, UpdatesErrorCode.UpdateFailedToLoad);
                return Unit.INSTANCE;
            }
        }
        if (r2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.isRunning = true;
            boolean zShouldCheckForUpdateOnLaunch = UpdatesUtils.INSTANCE.shouldCheckForUpdateOnLaunch(this.configuration, this.logger, this.context);
            int launchWaitMs = this.configuration.getLaunchWaitMs();
            if (launchWaitMs > 0 && zShouldCheckForUpdateOnLaunch) {
                this.handlerThread.start();
                Boxing.boxBoolean(new Handler(this.handlerThread.getLooper()).postDelayed(new Runnable() { // from class: expo.modules.updates.loader.LoaderTask$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.timeout();
                    }
                }, launchWaitMs));
            } else {
                this.timeoutFinished = true;
            }
            c60801.Z$0 = zShouldCheckForUpdateOnLaunch;
            c60801.label = 1;
            r2 = zShouldCheckForUpdateOnLaunch;
            if (launchFallbackUpdateFromDisk(c60801) == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (r2 != 1) {
            if (r2 == 2 || r2 == 3) {
                boolean z = c60801.Z$0;
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (r2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            exc = (Exception) c60801.L$0;
            ResultKt.throwOnFailure(obj);
            e = exc;
            this.logger.error("Failed to launch embedded or launchable update", e, UpdatesErrorCode.UpdateFailedToLoad);
            return Unit.INSTANCE;
        }
        boolean z2 = c60801.Z$0;
        ResultKt.throwOnFailure(obj);
        r2 = z2;
        Launcher launcher = this.candidateLauncher;
        Intrinsics.checkNotNull(launcher);
        if (launcher.getLaunchedUpdate() != null) {
            LoaderTaskCallback loaderTaskCallback = this.callback;
            Launcher launcher2 = this.candidateLauncher;
            Intrinsics.checkNotNull(launcher2);
            UpdateEntity launchedUpdate = launcher2.getLaunchedUpdate();
            Intrinsics.checkNotNull(launchedUpdate);
            if (!loaderTaskCallback.onCachedUpdateLoaded(launchedUpdate)) {
                stopTimer();
                this.candidateLauncher = null;
                c60801.Z$0 = r2;
                c60801.label = 2;
                if (launchRemoteUpdate(c60801) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
        synchronized (this) {
            this.isReadyToLaunch = true;
            maybeFinish();
            Unit unit = Unit.INSTANCE;
        }
        if (r2 != 0) {
            c60801.Z$0 = r2;
            c60801.label = 3;
            if (launchRemoteUpdate(c60801) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            this.isRunning = false;
            runReaper();
            this.callback.onFinishedAllLoading();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object launchRemoteUpdate(Continuation<? super Unit> continuation) {
        C60781 c60781;
        if (continuation instanceof C60781) {
            c60781 = (C60781) continuation;
            if ((c60781.label & Integer.MIN_VALUE) != 0) {
                c60781.label -= Integer.MIN_VALUE;
            } else {
                c60781 = new C60781(continuation);
            }
        }
        Object obj = c60781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c60781.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c60781.label = 1;
                if (launchRemoteUpdateInBackground(c60781) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            synchronized (this) {
                this.isReadyToLaunch = true;
                Unit unit = Unit.INSTANCE;
            }
            finish(null);
            this.isRunning = false;
            runReaper();
            this.callback.onFinishedAllLoading();
        } catch (Exception e) {
            finish(e);
            this.isRunning = false;
            runReaper();
            this.callback.onFinishedAllLoading();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f A[Catch: all -> 0x004f, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:11:0x0014, B:14:0x001e, B:20:0x003b, B:22:0x003f, B:24:0x0044, B:15:0x002b, B:17:0x002f, B:19:0x0038), top: B:30:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[Catch: all -> 0x004f, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:11:0x0014, B:14:0x001e, B:20:0x003b, B:22:0x003f, B:24:0x0044, B:15:0x002b, B:17:0x002f, B:19:0x0038), top: B:30:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:11:0x0014, B:14:0x001e, B:20:0x003b, B:22:0x003f, B:24:0x0044, B:15:0x002b, B:17:0x002f, B:19:0x0038), top: B:30:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final synchronized void finish(Exception e) {
        if (this.hasLaunched) {
            return;
        }
        this.hasLaunched = true;
        Launcher launcher = this.candidateLauncher;
        this.finalizedLauncher = launcher;
        if (!this.isReadyToLaunch || launcher == null) {
            this.callback.onFailure(e != null ? new Exception("LoaderTask encountered an unexpected error and could not launch an update.") : e);
            if (!this.timeoutFinished) {
                stopTimer();
            }
            if (e != null) {
                this.logger.error("Unexpected error encountered while loading this app", e, UpdatesErrorCode.Unknown);
            }
            return;
        }
        Intrinsics.checkNotNull(launcher);
        if (launcher.getLaunchedUpdate() == null) {
            this.callback.onFailure(e != null ? new Exception("LoaderTask encountered an unexpected error and could not launch an update.") : e);
            if (!this.timeoutFinished) {
            }
            if (e != null) {
            }
            return;
        } else {
            LoaderTaskCallback loaderTaskCallback = this.callback;
            Launcher launcher2 = this.finalizedLauncher;
            Intrinsics.checkNotNull(launcher2);
            loaderTaskCallback.onSuccess(launcher2, this.isUpToDate);
            if (!this.timeoutFinished) {
            }
            if (e != null) {
            }
            return;
        }
    }

    private final synchronized void maybeFinish() {
        if (this.isReadyToLaunch && this.timeoutFinished) {
            finish(null);
        }
    }

    private final synchronized void stopTimer() {
        this.timeoutFinished = true;
        this.handlerThread.quitSafely();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void timeout() {
        if (!this.timeoutFinished) {
            this.timeoutFinished = true;
            maybeFinish();
        }
        stopTimer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0118, code lost:
    
        if (r4.launch(r5, r2) != r3) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x012b, code lost:
    
        if (r5.launch(r15, r2) == r3) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (r11.launch(r0, r2) == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object launchFallbackUpdateFromDisk(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        UpdateEntity updateEntity;
        UpdatesDatabase updatesDatabase;
        DatabaseLauncher databaseLauncher;
        DatabaseLauncher databaseLauncher2;
        UpdatesDatabase updatesDatabase2;
        EmbeddedLoader embeddedLoader;
        Function1<? super UpdateResponse, Loader.OnUpdateResponseLoadedResult> function1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UpdatesDatabase database = this.databaseHolder.getDatabase();
            DatabaseLauncher databaseLauncher3 = new DatabaseLauncher(this.context, this.configuration, this.directory, this.fileDownloader, this.selectionPolicy, this.logger, this.scope, false, 128, null);
            this.candidateLauncher = databaseLauncher3;
            if (this.configuration.getHasEmbeddedUpdate()) {
                EmbeddedUpdate embeddedUpdate = EmbeddedManifestUtils.INSTANCE.getEmbeddedUpdate(this.context, this.configuration);
                Intrinsics.checkNotNull(embeddedUpdate);
                updateEntity = embeddedUpdate.getUpdateEntity();
                anonymousClass1.L$0 = database;
                anonymousClass1.L$1 = databaseLauncher3;
                anonymousClass1.L$2 = updateEntity;
                anonymousClass1.label = 1;
                Object launchableUpdate = databaseLauncher3.getLaunchableUpdate(database, anonymousClass1);
                if (launchableUpdate != coroutine_suspended) {
                    updatesDatabase = database;
                    obj = launchableUpdate;
                    databaseLauncher = databaseLauncher3;
                    if (!this.selectionPolicy.shouldLoadNewUpdate(updateEntity, (UpdateEntity) obj, ManifestMetadata.INSTANCE.getManifestFilters(updatesDatabase, this.configuration))) {
                    }
                }
            } else {
                anonymousClass1.label = 5;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            updateEntity = (UpdateEntity) anonymousClass1.L$2;
            databaseLauncher = (DatabaseLauncher) anonymousClass1.L$1;
            UpdatesDatabase updatesDatabase3 = (UpdatesDatabase) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            updatesDatabase = updatesDatabase3;
            if (!this.selectionPolicy.shouldLoadNewUpdate(updateEntity, (UpdateEntity) obj, ManifestMetadata.INSTANCE.getManifestFilters(updatesDatabase, this.configuration))) {
                try {
                    embeddedLoader = new EmbeddedLoader(this.context, this.configuration, this.logger, updatesDatabase, this.directory);
                    function1 = new Function1() { // from class: expo.modules.updates.loader.LoaderTask$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LoaderTask.launchFallbackUpdateFromDisk$lambda$3((UpdateResponse) obj2);
                        }
                    };
                    anonymousClass1.L$0 = updatesDatabase;
                    anonymousClass1.L$1 = databaseLauncher;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                } catch (Exception e) {
                    e = e;
                    databaseLauncher2 = databaseLauncher;
                    updatesDatabase2 = updatesDatabase;
                    this.logger.error("Unexpected error copying embedded update", e, UpdatesErrorCode.Unknown);
                }
                if (embeddedLoader.load(function1, anonymousClass1) != coroutine_suspended) {
                    databaseLauncher2 = databaseLauncher;
                    updatesDatabase2 = updatesDatabase;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 3;
                }
            } else {
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 4;
            }
            return coroutine_suspended;
        }
        if (i != 2) {
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i == 4) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        databaseLauncher2 = (DatabaseLauncher) anonymousClass1.L$1;
        updatesDatabase2 = (UpdatesDatabase) anonymousClass1.L$0;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Exception e2) {
            e = e2;
            this.logger.error("Unexpected error copying embedded update", e, UpdatesErrorCode.Unknown);
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Loader.OnUpdateResponseLoadedResult launchFallbackUpdateFromDisk$lambda$3(UpdateResponse updateResponse) {
        Intrinsics.checkNotNullParameter(updateResponse, "<unused var>");
        return new Loader.OnUpdateResponseLoadedResult(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01e1 A[Catch: all -> 0x0201, TryCatch #13 {all -> 0x0201, blocks: (B:70:0x014f, B:75:0x015c, B:77:0x015f, B:78:0x0167, B:82:0x0175, B:83:0x0176, B:85:0x0178, B:86:0x0188, B:64:0x010f, B:66:0x013e, B:123:0x01db, B:125:0x01e1, B:129:0x0200, B:128:0x01f0), top: B:134:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f0 A[Catch: all -> 0x0201, TryCatch #13 {all -> 0x0201, blocks: (B:70:0x014f, B:75:0x015c, B:77:0x015f, B:78:0x0167, B:82:0x0175, B:83:0x0176, B:85:0x0178, B:86:0x0188, B:64:0x010f, B:66:0x013e, B:123:0x01db, B:125:0x01e1, B:129:0x0200, B:128:0x01f0), top: B:134:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r0v44, types: [expo.modules.updates.loader.LoaderTask$LoaderTaskCallback] */
    /* JADX WARN: Type inference failed for: r0v46, types: [expo.modules.updates.loader.LoaderTask$LoaderTaskCallback] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v27, types: [expo.modules.updates.db.entity.UpdateEntity, java.lang.Exception, java.lang.Object, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object launchRemoteUpdateInBackground(Continuation<? super Unit> continuation) throws Throwable {
        C60791 c60791;
        UpdateEntity updateEntity;
        Job job;
        String message;
        UpdatesDatabase updatesDatabase;
        Job jobLaunch$default;
        UpdatesDatabase updatesDatabase2;
        Job job2;
        Job job3;
        Loader.LoaderResult loaderResult;
        RemoteLoader.Companion companion;
        Context context;
        UpdatesConfiguration updatesConfiguration;
        UpdatesLogger updatesLogger;
        SelectionPolicy selectionPolicy;
        File file;
        UpdateEntity launchedUpdate;
        UpdatesDatabase updatesDatabase3;
        Job job4;
        UpdateEntity availableUpdate;
        DatabaseLauncher databaseLauncher;
        UpdateEntity updateEntity2;
        DatabaseLauncher databaseLauncher2;
        ?? r14;
        if (continuation instanceof C60791) {
            c60791 = (C60791) continuation;
            if ((c60791.label & Integer.MIN_VALUE) != 0) {
                c60791.label -= Integer.MIN_VALUE;
            } else {
                c60791 = new C60791(continuation);
            }
        }
        C60791 c607912 = c60791;
        Object objLoad = c607912.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c607912.label;
        ?? r142 = 2;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (i == 0) {
                                                        ResultKt.throwOnFailure(objLoad);
                                                        UpdatesDatabase database = this.databaseHolder.getDatabase();
                                                        this.callback.onRemoteCheckForUpdateStarted();
                                                        Context context2 = this.context;
                                                        UpdatesConfiguration updatesConfiguration2 = this.configuration;
                                                        UpdatesLogger updatesLogger2 = this.logger;
                                                        FileDownloader fileDownloader = this.fileDownloader;
                                                        File file2 = this.directory;
                                                        Launcher launcher = this.candidateLauncher;
                                                        RemoteLoader remoteLoader = new RemoteLoader(context2, updatesConfiguration2, updatesLogger2, database, fileDownloader, file2, launcher != null ? launcher.getLaunchedUpdate() : null);
                                                        updatesDatabase = database;
                                                        jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new LoaderTask$launchRemoteUpdateInBackground$progressJob$1(remoteLoader, this, null), 3, null);
                                                        Function1<? super UpdateResponse, Loader.OnUpdateResponseLoadedResult> function1 = new Function1() { // from class: expo.modules.updates.loader.LoaderTask$$ExternalSyntheticLambda0
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return LoaderTask.launchRemoteUpdateInBackground$lambda$4(this.f$0, (UpdateResponse) obj);
                                                            }
                                                        };
                                                        c607912.L$0 = updatesDatabase;
                                                        c607912.L$1 = jobLaunch$default;
                                                        c607912.label = 1;
                                                        objLoad = remoteLoader.load(function1, c607912);
                                                        if (objLoad != coroutine_suspended) {
                                                        }
                                                        return coroutine_suspended;
                                                    }
                                                    if (i != 1) {
                                                        if (i != 2) {
                                                            if (i != 3) {
                                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            databaseLauncher2 = (DatabaseLauncher) c607912.L$2;
                                                            updateEntity2 = (UpdateEntity) c607912.L$1;
                                                            job4 = (Job) c607912.L$0;
                                                            try {
                                                                ResultKt.throwOnFailure(objLoad);
                                                                r14 = 0;
                                                                synchronized (this) {
                                                                    if (!this.hasLaunched) {
                                                                        this.candidateLauncher = databaseLauncher2;
                                                                        this.isUpToDate = true;
                                                                    }
                                                                    Unit unit = Unit.INSTANCE;
                                                                }
                                                                if (updateEntity2 == null) {
                                                                    this.callback.onRemoteUpdateFinished(RemoteUpdateStatus.NO_UPDATE_AVAILABLE, r14, r14);
                                                                } else {
                                                                    this.callback.onRemoteUpdateFinished(RemoteUpdateStatus.UPDATE_AVAILABLE, updateEntity2, r14);
                                                                }
                                                                Job.DefaultImpls.cancel$default(job4, (CancellationException) r14, 1, (Object) r14);
                                                                return Unit.INSTANCE;
                                                            } catch (Exception e) {
                                                                e = e;
                                                                updateEntity = null;
                                                                this.callback.onRemoteUpdateFinished(RemoteUpdateStatus.ERROR, updateEntity, e);
                                                                this.logger.error("Loaded new update but it failed to launch", e, UpdatesErrorCode.UpdateFailedToLoad);
                                                                throw e;
                                                            }
                                                        }
                                                        job4 = (Job) c607912.L$1;
                                                        updatesDatabase3 = (UpdatesDatabase) c607912.L$0;
                                                        ResultKt.throwOnFailure(objLoad);
                                                        updateEntity = null;
                                                        try {
                                                            availableUpdate = ((ProcessSuccessLoaderResult) objLoad).getAvailableUpdate();
                                                            databaseLauncher = new DatabaseLauncher(this.context, this.configuration, this.directory, this.fileDownloader, this.selectionPolicy, this.logger, this.scope, false, 128, null);
                                                            try {
                                                                c607912.L$0 = job4;
                                                                c607912.L$1 = availableUpdate;
                                                                c607912.L$2 = databaseLauncher;
                                                                c607912.label = 3;
                                                                if (databaseLauncher.launch(updatesDatabase3, c607912) != coroutine_suspended) {
                                                                    updateEntity2 = availableUpdate;
                                                                    databaseLauncher2 = databaseLauncher;
                                                                    r14 = updateEntity;
                                                                    synchronized (this) {
                                                                    }
                                                                }
                                                                return coroutine_suspended;
                                                            } catch (Exception e2) {
                                                                e = e2;
                                                                this.callback.onRemoteUpdateFinished(RemoteUpdateStatus.ERROR, updateEntity, e);
                                                                this.logger.error("Loaded new update but it failed to launch", e, UpdatesErrorCode.UpdateFailedToLoad);
                                                                throw e;
                                                            }
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            message = e.getMessage();
                                                            if (message == null || !StringsKt.contains$default((CharSequence) message, (CharSequence) "Loaded new update but it failed to launch", false, 2, (Object) updateEntity)) {
                                                                this.callback.onRemoteUpdateFinished(RemoteUpdateStatus.ERROR, updateEntity, e);
                                                                this.logger.error("Failed to download remote update", e, UpdatesErrorCode.UpdateFailedToLoad);
                                                            }
                                                            throw e;
                                                        }
                                                    }
                                                    jobLaunch$default = (Job) c607912.L$1;
                                                    updatesDatabase = (UpdatesDatabase) c607912.L$0;
                                                    ResultKt.throwOnFailure(objLoad);
                                                    objLoad = companion.processSuccessLoaderResult(context, updatesConfiguration, updatesLogger, updatesDatabase2, selectionPolicy, file, launchedUpdate, loaderResult, c607912);
                                                    if (objLoad != coroutine_suspended) {
                                                        updatesDatabase3 = updatesDatabase2;
                                                        job4 = job3;
                                                        availableUpdate = ((ProcessSuccessLoaderResult) objLoad).getAvailableUpdate();
                                                        databaseLauncher = new DatabaseLauncher(this.context, this.configuration, this.directory, this.fileDownloader, this.selectionPolicy, this.logger, this.scope, false, 128, null);
                                                        c607912.L$0 = job4;
                                                        c607912.L$1 = availableUpdate;
                                                        c607912.L$2 = databaseLauncher;
                                                        c607912.label = 3;
                                                        if (databaseLauncher.launch(updatesDatabase3, c607912) != coroutine_suspended) {
                                                        }
                                                    }
                                                    return coroutine_suspended;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    message = e.getMessage();
                                                    if (message == null) {
                                                    }
                                                    throw e;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    job = job3;
                                                    Job.DefaultImpls.cancel$default(job, (CancellationException) r142, 1, (Object) r142);
                                                    throw th;
                                                }
                                                Launcher launcher2 = this.candidateLauncher;
                                                if (launcher2 != null) {
                                                    try {
                                                        launchedUpdate = launcher2.getLaunchedUpdate();
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        updateEntity = null;
                                                        message = e.getMessage();
                                                        if (message == null) {
                                                            this.callback.onRemoteUpdateFinished(RemoteUpdateStatus.ERROR, updateEntity, e);
                                                            this.logger.error("Failed to download remote update", e, UpdatesErrorCode.UpdateFailedToLoad);
                                                        }
                                                        throw e;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        job = job2;
                                                        r142 = 0;
                                                        Job.DefaultImpls.cancel$default(job, (CancellationException) r142, 1, (Object) r142);
                                                        throw th;
                                                    }
                                                } else {
                                                    launchedUpdate = null;
                                                }
                                                c607912.L$0 = updatesDatabase2;
                                                c607912.L$1 = job2;
                                                c607912.label = 2;
                                                job3 = job2;
                                                r142 = 0;
                                                updateEntity = null;
                                                updateEntity = null;
                                            } catch (Exception e6) {
                                                e = e6;
                                                job3 = job2;
                                                updateEntity = null;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                job3 = job2;
                                                r142 = 0;
                                            }
                                            file = this.directory;
                                        } catch (Exception e7) {
                                            e = e7;
                                            job3 = job2;
                                            updateEntity = null;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            job3 = job2;
                                            r142 = 0;
                                        }
                                        selectionPolicy = this.selectionPolicy;
                                    } catch (Exception e8) {
                                        e = e8;
                                        job3 = job2;
                                        updateEntity = null;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        job3 = job2;
                                        r142 = 0;
                                    }
                                    updatesLogger = this.logger;
                                } catch (Exception e9) {
                                    e = e9;
                                    job3 = job2;
                                    updateEntity = null;
                                } catch (Throwable th6) {
                                    th = th6;
                                    job3 = job2;
                                    r142 = 0;
                                }
                                updatesConfiguration = this.configuration;
                            } catch (Exception e10) {
                                e = e10;
                                job3 = job2;
                                updateEntity = null;
                            } catch (Throwable th7) {
                                th = th7;
                                job3 = job2;
                                r142 = 0;
                            }
                            context = this.context;
                        } catch (Exception e11) {
                            e = e11;
                            job3 = job2;
                            updateEntity = null;
                        } catch (Throwable th8) {
                            th = th8;
                            job3 = job2;
                            r142 = 0;
                        }
                        loaderResult = (Loader.LoaderResult) objLoad;
                        companion = RemoteLoader.INSTANCE;
                    } catch (Exception e12) {
                        e = e12;
                        job3 = job2;
                        updateEntity = null;
                    } catch (Throwable th9) {
                        th = th9;
                        job3 = job2;
                        r142 = 0;
                    }
                    updatesDatabase2 = updatesDatabase;
                    job2 = jobLaunch$default;
                } catch (Exception e13) {
                    e = e13;
                    updateEntity = null;
                }
            } catch (Throwable th10) {
                th = th10;
                r142 = 0;
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Loader.OnUpdateResponseLoadedResult launchRemoteUpdateInBackground$lambda$4(LoaderTask loaderTask, UpdateResponse updateResponse) {
        Intrinsics.checkNotNullParameter(updateResponse, "updateResponse");
        UpdateResponsePart.DirectiveUpdateResponsePart directiveUpdateResponsePart = updateResponse.getDirectiveUpdateResponsePart();
        UpdateDirective updateDirective = directiveUpdateResponsePart != null ? directiveUpdateResponsePart.getUpdateDirective() : null;
        if (updateDirective != null) {
            if (updateDirective instanceof UpdateDirective.RollBackToEmbeddedUpdateDirective) {
                loaderTask.isUpToDate = true;
                loaderTask.callback.onRemoteCheckForUpdateFinished(new RemoteCheckResult.RollBackToEmbedded(((UpdateDirective.RollBackToEmbeddedUpdateDirective) updateDirective).getCommitTime()));
                return new Loader.OnUpdateResponseLoadedResult(false);
            }
            if (!(updateDirective instanceof UpdateDirective.NoUpdateAvailableUpdateDirective)) {
                throw new NoWhenBranchMatchedException();
            }
            loaderTask.isUpToDate = true;
            loaderTask.callback.onRemoteCheckForUpdateFinished(new RemoteCheckResult.NoUpdateAvailable(RemoteCheckResultNotAvailableReason.NO_UPDATE_AVAILABLE_ON_SERVER));
            return new Loader.OnUpdateResponseLoadedResult(false);
        }
        UpdateResponsePart.ManifestUpdateResponsePart manifestUpdateResponsePart = updateResponse.getManifestUpdateResponsePart();
        Update update = manifestUpdateResponsePart != null ? manifestUpdateResponsePart.getUpdate() : null;
        if (update == null) {
            loaderTask.isUpToDate = true;
            loaderTask.callback.onRemoteCheckForUpdateFinished(new RemoteCheckResult.NoUpdateAvailable(RemoteCheckResultNotAvailableReason.NO_UPDATE_AVAILABLE_ON_SERVER));
            return new Loader.OnUpdateResponseLoadedResult(false);
        }
        SelectionPolicy selectionPolicy = loaderTask.selectionPolicy;
        UpdateEntity updateEntity = update.getUpdateEntity();
        Launcher launcher = loaderTask.candidateLauncher;
        UpdateEntity launchedUpdate = launcher != null ? launcher.getLaunchedUpdate() : null;
        ResponseHeaderData responseHeaderData = updateResponse.getResponseHeaderData();
        if (selectionPolicy.shouldLoadNewUpdate(updateEntity, launchedUpdate, responseHeaderData != null ? responseHeaderData.getManifestFilters() : null)) {
            loaderTask.isUpToDate = false;
            loaderTask.callback.onRemoteUpdateManifestResponseUpdateLoaded(update);
            loaderTask.callback.onRemoteCheckForUpdateFinished(new RemoteCheckResult.UpdateAvailable(update.getManifest().getRawJson()));
            loaderTask.callback.onRemoteUpdateLoadStarted();
            return new Loader.OnUpdateResponseLoadedResult(true);
        }
        loaderTask.isUpToDate = true;
        loaderTask.callback.onRemoteCheckForUpdateFinished(new RemoteCheckResult.NoUpdateAvailable(RemoteCheckResultNotAvailableReason.UPDATE_REJECTED_BY_SELECTION_POLICY));
        return new Loader.OnUpdateResponseLoadedResult(false);
    }

    private final void runReaper() {
        synchronized (this) {
            Launcher launcher = this.finalizedLauncher;
            UpdateEntity launchedUpdate = launcher != null ? launcher.getLaunchedUpdate() : null;
            if (launchedUpdate != null) {
                Reaper.reapUnusedUpdates(this.configuration, this.databaseHolder.getDatabase(), this.directory, launchedUpdate, this.selectionPolicy);
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
