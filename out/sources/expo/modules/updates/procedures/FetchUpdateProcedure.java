package expo.modules.updates.procedures;

import android.content.Context;
import com.sun.jna.Callback;
import expo.modules.updates.IUpdatesController;
import expo.modules.updates.UpdatesConfiguration;
import expo.modules.updates.db.DatabaseHolder;
import expo.modules.updates.db.UpdatesDatabase;
import expo.modules.updates.db.entity.UpdateEntity;
import expo.modules.updates.loader.FileDownloader;
import expo.modules.updates.loader.Loader;
import expo.modules.updates.loader.ProcessSuccessLoaderResult;
import expo.modules.updates.loader.RemoteLoader;
import expo.modules.updates.loader.UpdateDirective;
import expo.modules.updates.loader.UpdateResponse;
import expo.modules.updates.loader.UpdateResponsePart;
import expo.modules.updates.logging.UpdatesLogger;
import expo.modules.updates.manifest.ResponseHeaderData;
import expo.modules.updates.manifest.Update;
import expo.modules.updates.procedures.StateMachineProcedure;
import expo.modules.updates.selectionpolicy.SelectionPolicy;
import expo.modules.updates.statemachine.UpdatesStateEvent;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchUpdateProcedure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lexpo/modules/updates/procedures/FetchUpdateProcedure;", "Lexpo/modules/updates/procedures/StateMachineProcedure;", "context", "Landroid/content/Context;", "updatesConfiguration", "Lexpo/modules/updates/UpdatesConfiguration;", "logger", "Lexpo/modules/updates/logging/UpdatesLogger;", "databaseHolder", "Lexpo/modules/updates/db/DatabaseHolder;", "updatesDirectory", "Ljava/io/File;", "fileDownloader", "Lexpo/modules/updates/loader/FileDownloader;", "selectionPolicy", "Lexpo/modules/updates/selectionpolicy/SelectionPolicy;", "launchedUpdate", "Lexpo/modules/updates/db/entity/UpdateEntity;", Callback.METHOD_NAME, "Lkotlin/Function1;", "Lexpo/modules/updates/IUpdatesController$FetchUpdateResult;", "", "<init>", "(Landroid/content/Context;Lexpo/modules/updates/UpdatesConfiguration;Lexpo/modules/updates/logging/UpdatesLogger;Lexpo/modules/updates/db/DatabaseHolder;Ljava/io/File;Lexpo/modules/updates/loader/FileDownloader;Lexpo/modules/updates/selectionpolicy/SelectionPolicy;Lexpo/modules/updates/db/entity/UpdateEntity;Lkotlin/jvm/functions/Function1;)V", "loggerTimerLabel", "", "getLoggerTimerLabel", "()Ljava/lang/String;", "run", "procedureContext", "Lexpo/modules/updates/procedures/StateMachineProcedure$ProcedureContext;", "(Lexpo/modules/updates/procedures/StateMachineProcedure$ProcedureContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startRemoteLoader", "Lexpo/modules/updates/loader/Loader$LoaderResult;", "database", "Lexpo/modules/updates/db/UpdatesDatabase;", "(Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/procedures/StateMachineProcedure$ProcedureContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processSuccessLoaderResult", "loaderResult", "(Lexpo/modules/updates/loader/Loader$LoaderResult;Lexpo/modules/updates/procedures/StateMachineProcedure$ProcedureContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FetchUpdateProcedure extends StateMachineProcedure {
    private final Function1<IUpdatesController.FetchUpdateResult, Unit> callback;
    private final Context context;
    private final DatabaseHolder databaseHolder;
    private final FileDownloader fileDownloader;
    private final UpdateEntity launchedUpdate;
    private final UpdatesLogger logger;
    private final String loggerTimerLabel;
    private final SelectionPolicy selectionPolicy;
    private final UpdatesConfiguration updatesConfiguration;
    private final File updatesDirectory;

    /* JADX INFO: renamed from: expo.modules.updates.procedures.FetchUpdateProcedure$processSuccessLoaderResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: FetchUpdateProcedure.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.procedures.FetchUpdateProcedure", f = "FetchUpdateProcedure.kt", i = {0}, l = {97}, m = "processSuccessLoaderResult", n = {"procedureContext"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchUpdateProcedure.this.processSuccessLoaderResult(null, null, this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.procedures.FetchUpdateProcedure$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FetchUpdateProcedure.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.procedures.FetchUpdateProcedure", f = "FetchUpdateProcedure.kt", i = {0, 1}, l = {37, 38}, m = "run", n = {"procedureContext", "procedureContext"}, s = {"L$0", "L$0"})
    static final class C60821 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C60821(Continuation<? super C60821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchUpdateProcedure.this.run(null, this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.procedures.FetchUpdateProcedure$startRemoteLoader$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FetchUpdateProcedure.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.updates.procedures.FetchUpdateProcedure", f = "FetchUpdateProcedure.kt", i = {}, l = {66}, m = "startRemoteLoader", n = {}, s = {})
    static final class C60831 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C60831(Continuation<? super C60831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchUpdateProcedure.this.startRemoteLoader(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FetchUpdateProcedure(Context context, UpdatesConfiguration updatesConfiguration, UpdatesLogger logger, DatabaseHolder databaseHolder, File updatesDirectory, FileDownloader fileDownloader, SelectionPolicy selectionPolicy, UpdateEntity updateEntity, Function1<? super IUpdatesController.FetchUpdateResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(databaseHolder, "databaseHolder");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.context = context;
        this.updatesConfiguration = updatesConfiguration;
        this.logger = logger;
        this.databaseHolder = databaseHolder;
        this.updatesDirectory = updatesDirectory;
        this.fileDownloader = fileDownloader;
        this.selectionPolicy = selectionPolicy;
        this.launchedUpdate = updateEntity;
        this.callback = callback;
        this.loggerTimerLabel = "timer-fetch-update";
    }

    @Override // expo.modules.updates.procedures.StateMachineProcedure
    public String getLoggerTimerLabel() {
        return this.loggerTimerLabel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (processSuccessLoaderResult((expo.modules.updates.loader.Loader.LoaderResult) r10, r9, r0) == r2) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // expo.modules.updates.procedures.StateMachineProcedure
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object run(StateMachineProcedure.ProcedureContext procedureContext, Continuation<? super Unit> continuation) {
        C60821 c60821;
        if (continuation instanceof C60821) {
            c60821 = (C60821) continuation;
            if ((c60821.label & Integer.MIN_VALUE) != 0) {
                c60821.label -= Integer.MIN_VALUE;
            } else {
                c60821 = new C60821(continuation);
            }
        }
        Object objStartRemoteLoader = c60821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c60821.label;
        try {
            try {
            } catch (Exception e) {
                UpdatesLogger.error$default(this.logger, "Failed to download new update", e, null, 4, null);
                procedureContext.processStateEvent(new UpdatesStateEvent.DownloadError("Failed to download new update: " + e.getMessage()));
                this.callback.invoke(new IUpdatesController.FetchUpdateResult.ErrorResult(e));
            }
            if (i == 0) {
                ResultKt.throwOnFailure(objStartRemoteLoader);
                procedureContext.processStateEvent(new UpdatesStateEvent.Download());
                UpdatesDatabase database = this.databaseHolder.getDatabase();
                c60821.L$0 = procedureContext;
                c60821.label = 1;
                objStartRemoteLoader = startRemoteLoader(database, procedureContext, c60821);
                if (objStartRemoteLoader == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                procedureContext = (StateMachineProcedure.ProcedureContext) c60821.L$0;
                ResultKt.throwOnFailure(objStartRemoteLoader);
                procedureContext.onComplete();
                return Unit.INSTANCE;
            }
            procedureContext = (StateMachineProcedure.ProcedureContext) c60821.L$0;
            ResultKt.throwOnFailure(objStartRemoteLoader);
            c60821.L$0 = procedureContext;
            c60821.label = 2;
        } catch (Throwable th) {
            procedureContext.onComplete();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startRemoteLoader(UpdatesDatabase updatesDatabase, final StateMachineProcedure.ProcedureContext procedureContext, Continuation<? super Loader.LoaderResult> continuation) {
        C60831 c60831;
        if (continuation instanceof C60831) {
            c60831 = (C60831) continuation;
            if ((c60831.label & Integer.MIN_VALUE) != 0) {
                c60831.label -= Integer.MIN_VALUE;
            } else {
                c60831 = new C60831(continuation);
            }
        }
        Object objLoad = c60831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c60831.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objLoad);
                RemoteLoader remoteLoader = new RemoteLoader(this.context, this.updatesConfiguration, this.logger, updatesDatabase, this.fileDownloader, this.updatesDirectory, this.launchedUpdate);
                remoteLoader.setAssetLoadProgressBlock$expo_updates_release(new Function1() { // from class: expo.modules.updates.procedures.FetchUpdateProcedure$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FetchUpdateProcedure.startRemoteLoader$lambda$0(procedureContext, ((Double) obj).doubleValue());
                    }
                });
                Function1<? super UpdateResponse, Loader.OnUpdateResponseLoadedResult> function1 = new Function1() { // from class: expo.modules.updates.procedures.FetchUpdateProcedure$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FetchUpdateProcedure.startRemoteLoader$lambda$1(this.f$0, (UpdateResponse) obj);
                    }
                };
                c60831.label = 1;
                objLoad = remoteLoader.load(function1, c60831);
                if (objLoad == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLoad);
            }
            return (Loader.LoaderResult) objLoad;
        } catch (CancellationException e) {
            UpdatesLogger.info$default(this.logger, "Remote loader cancelled during fetch update procedure", null, 2, null);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startRemoteLoader$lambda$0(StateMachineProcedure.ProcedureContext procedureContext, double d) {
        procedureContext.processStateEvent(new UpdatesStateEvent.DownloadProgress(d));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Loader.OnUpdateResponseLoadedResult startRemoteLoader$lambda$1(FetchUpdateProcedure fetchUpdateProcedure, UpdateResponse updateResponse) {
        Update update;
        Intrinsics.checkNotNullParameter(updateResponse, "updateResponse");
        UpdateResponsePart.DirectiveUpdateResponsePart directiveUpdateResponsePart = updateResponse.getDirectiveUpdateResponsePart();
        UpdateDirective updateDirective = directiveUpdateResponsePart != null ? directiveUpdateResponsePart.getUpdateDirective() : null;
        if (updateDirective != null) {
            if ((updateDirective instanceof UpdateDirective.RollBackToEmbeddedUpdateDirective) || (updateDirective instanceof UpdateDirective.NoUpdateAvailableUpdateDirective)) {
                return new Loader.OnUpdateResponseLoadedResult(false);
            }
            throw new NoWhenBranchMatchedException();
        }
        UpdateResponsePart.ManifestUpdateResponsePart manifestUpdateResponsePart = updateResponse.getManifestUpdateResponsePart();
        if (manifestUpdateResponsePart == null || (update = manifestUpdateResponsePart.getUpdate()) == null) {
            return new Loader.OnUpdateResponseLoadedResult(false);
        }
        SelectionPolicy selectionPolicy = fetchUpdateProcedure.selectionPolicy;
        UpdateEntity updateEntity = update.getUpdateEntity();
        UpdateEntity updateEntity2 = fetchUpdateProcedure.launchedUpdate;
        ResponseHeaderData responseHeaderData = updateResponse.getResponseHeaderData();
        return new Loader.OnUpdateResponseLoadedResult(selectionPolicy.shouldLoadNewUpdate(updateEntity, updateEntity2, responseHeaderData != null ? responseHeaderData.getManifestFilters() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processSuccessLoaderResult(Loader.LoaderResult loaderResult, StateMachineProcedure.ProcedureContext procedureContext, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object objProcessSuccessLoaderResult = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objProcessSuccessLoaderResult);
            RemoteLoader.Companion companion = RemoteLoader.INSTANCE;
            Context context = this.context;
            UpdatesConfiguration updatesConfiguration = this.updatesConfiguration;
            UpdatesLogger updatesLogger = this.logger;
            UpdatesDatabase database = this.databaseHolder.getDatabase();
            SelectionPolicy selectionPolicy = this.selectionPolicy;
            File file = this.updatesDirectory;
            UpdateEntity updateEntity = this.launchedUpdate;
            anonymousClass12.L$0 = procedureContext;
            anonymousClass12.label = 1;
            objProcessSuccessLoaderResult = companion.processSuccessLoaderResult(context, updatesConfiguration, updatesLogger, database, selectionPolicy, file, updateEntity, loaderResult, anonymousClass12);
            if (objProcessSuccessLoaderResult == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            procedureContext = (StateMachineProcedure.ProcedureContext) anonymousClass12.L$0;
            ResultKt.throwOnFailure(objProcessSuccessLoaderResult);
        }
        ProcessSuccessLoaderResult processSuccessLoaderResult = (ProcessSuccessLoaderResult) objProcessSuccessLoaderResult;
        UpdateEntity availableUpdate = processSuccessLoaderResult.getAvailableUpdate();
        if (processSuccessLoaderResult.getDidRollBackToEmbedded()) {
            procedureContext.processStateEvent(new UpdatesStateEvent.DownloadCompleteWithRollback());
            this.callback.invoke(new IUpdatesController.FetchUpdateResult.RollBackToEmbedded());
        } else if (availableUpdate == null) {
            procedureContext.processStateEvent(new UpdatesStateEvent.DownloadComplete());
            this.callback.invoke(new IUpdatesController.FetchUpdateResult.Failure());
        } else {
            procedureContext.processStateEvent(new UpdatesStateEvent.DownloadCompleteWithUpdate(availableUpdate.getManifest()));
            this.callback.invoke(new IUpdatesController.FetchUpdateResult.Success(availableUpdate));
        }
        return Unit.INSTANCE;
    }
}
