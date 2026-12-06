package expo.modules.updates.statemachine;

import expo.modules.updates.events.IUpdatesEventManager;
import expo.modules.updates.logging.UpdatesLogger;
import expo.modules.updates.procedures.StateMachineProcedure;
import expo.modules.updates.procedures.StateMachineSerialExecutorQueue;
import expo.modules.updates.statemachine.UpdatesStateEvent;
import java.util.Date;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UpdatesStateMachine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006!"}, d2 = {"Lexpo/modules/updates/statemachine/UpdatesStateMachine;", "", "logger", "Lexpo/modules/updates/logging/UpdatesLogger;", "eventManager", "Lexpo/modules/updates/events/IUpdatesEventManager;", "validUpdatesStateValues", "", "Lexpo/modules/updates/statemachine/UpdatesStateValue;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lexpo/modules/updates/logging/UpdatesLogger;Lexpo/modules/updates/events/IUpdatesEventManager;Ljava/util/Set;Lkotlinx/coroutines/CoroutineScope;)V", "serialExecutorQueue", "Lexpo/modules/updates/procedures/StateMachineSerialExecutorQueue;", "queueExecution", "", "stateMachineProcedure", "Lexpo/modules/updates/procedures/StateMachineProcedure;", "state", "value", "Lexpo/modules/updates/statemachine/UpdatesStateContext;", "context", "getContext", "()Lexpo/modules/updates/statemachine/UpdatesStateContext;", "resetAndIncrementRestartCount", "processEvent", "event", "Lexpo/modules/updates/statemachine/UpdatesStateEvent;", "transition", "", "sendContextToJS", "Companion", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdatesStateMachine {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<UpdatesStateValue, Set<UpdatesStateEventType>> updatesStateAllowedEvents = MapsKt.mapOf(TuplesKt.to(UpdatesStateValue.Idle, SetsKt.setOf((Object[]) new UpdatesStateEventType[]{UpdatesStateEventType.StartStartup, UpdatesStateEventType.EndStartup, UpdatesStateEventType.Check, UpdatesStateEventType.Download, UpdatesStateEventType.Restart})), TuplesKt.to(UpdatesStateValue.Checking, SetsKt.setOf((Object[]) new UpdatesStateEventType[]{UpdatesStateEventType.CheckCompleteAvailable, UpdatesStateEventType.CheckCompleteUnavailable, UpdatesStateEventType.CheckError})), TuplesKt.to(UpdatesStateValue.Downloading, SetsKt.setOf((Object[]) new UpdatesStateEventType[]{UpdatesStateEventType.DownloadComplete, UpdatesStateEventType.DownloadError, UpdatesStateEventType.DownloadProgress})), TuplesKt.to(UpdatesStateValue.Restarting, SetsKt.emptySet()));
    private static final Map<UpdatesStateEventType, UpdatesStateValue> updatesStateTransitions = MapsKt.mapOf(TuplesKt.to(UpdatesStateEventType.StartStartup, UpdatesStateValue.Idle), TuplesKt.to(UpdatesStateEventType.EndStartup, UpdatesStateValue.Idle), TuplesKt.to(UpdatesStateEventType.Check, UpdatesStateValue.Checking), TuplesKt.to(UpdatesStateEventType.CheckCompleteAvailable, UpdatesStateValue.Idle), TuplesKt.to(UpdatesStateEventType.CheckCompleteUnavailable, UpdatesStateValue.Idle), TuplesKt.to(UpdatesStateEventType.CheckError, UpdatesStateValue.Idle), TuplesKt.to(UpdatesStateEventType.Download, UpdatesStateValue.Downloading), TuplesKt.to(UpdatesStateEventType.DownloadProgress, UpdatesStateValue.Downloading), TuplesKt.to(UpdatesStateEventType.DownloadComplete, UpdatesStateValue.Idle), TuplesKt.to(UpdatesStateEventType.DownloadError, UpdatesStateValue.Idle), TuplesKt.to(UpdatesStateEventType.Restart, UpdatesStateValue.Restarting));
    private UpdatesStateContext context;
    private final IUpdatesEventManager eventManager;
    private final UpdatesLogger logger;
    private final StateMachineSerialExecutorQueue serialExecutorQueue;
    private UpdatesStateValue state;
    private final Set<UpdatesStateValue> validUpdatesStateValues;

    /* JADX WARN: Multi-variable type inference failed */
    public UpdatesStateMachine(UpdatesLogger logger, IUpdatesEventManager eventManager, Set<? extends UpdatesStateValue> validUpdatesStateValues, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(validUpdatesStateValues, "validUpdatesStateValues");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.logger = logger;
        this.eventManager = eventManager;
        this.validUpdatesStateValues = validUpdatesStateValues;
        this.serialExecutorQueue = new StateMachineSerialExecutorQueue(logger, new StateMachineProcedure.StateMachineProcedureContext() { // from class: expo.modules.updates.statemachine.UpdatesStateMachine$serialExecutorQueue$1
            @Override // expo.modules.updates.procedures.StateMachineProcedure.StateMachineProcedureContext
            public void processStateEvent(UpdatesStateEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.this$0.processEvent(event);
            }

            @Override // expo.modules.updates.procedures.StateMachineProcedure.StateMachineProcedureContext
            @Deprecated(message = "Avoid needing to access current state to know how to transition to next state")
            public UpdatesStateValue getCurrentState() {
                return this.this$0.state;
            }

            @Override // expo.modules.updates.procedures.StateMachineProcedure.StateMachineProcedureContext
            public void resetStateAfterRestart() {
                this.this$0.resetAndIncrementRestartCount();
            }
        }, scope);
        this.state = UpdatesStateValue.Idle;
        this.context = new UpdatesStateContext(false, false, false, false, false, false, 0, null, null, null, null, null, 0.0d, null, 16383, null);
    }

    public /* synthetic */ UpdatesStateMachine(UpdatesLogger updatesLogger, IUpdatesEventManager iUpdatesEventManager, Set set, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(updatesLogger, iUpdatesEventManager, set, (i & 8) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()) : coroutineScope);
    }

    public final void queueExecution(StateMachineProcedure stateMachineProcedure) {
        Intrinsics.checkNotNullParameter(stateMachineProcedure, "stateMachineProcedure");
        this.serialExecutorQueue.queueExecution(stateMachineProcedure);
    }

    public final UpdatesStateContext getContext() {
        return this.context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetAndIncrementRestartCount() {
        this.state = UpdatesStateValue.Idle;
        UpdatesStateContext updatesStateContextResetCopyWithIncrementedRestartCountAndSequenceNumber = this.context.resetCopyWithIncrementedRestartCountAndSequenceNumber();
        this.context = updatesStateContextResetCopyWithIncrementedRestartCountAndSequenceNumber;
        UpdatesLogger.info$default(this.logger, "Updates state change: reset, context = " + updatesStateContextResetCopyWithIncrementedRestartCountAndSequenceNumber.getJson(), null, 2, null);
        sendContextToJS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processEvent(UpdatesStateEvent event) {
        if (transition(event)) {
            this.context = INSTANCE.reduceContext(this.context, event);
            UpdatesLogger.info$default(this.logger, "Updates state change: " + event.getType() + ", context = " + this.context.getJson(), null, 2, null);
            sendContextToJS();
        }
    }

    private final boolean transition(UpdatesStateEvent event) {
        Set<UpdatesStateEventType> setEmptySet = updatesStateAllowedEvents.get(this.state);
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        if (!setEmptySet.contains(event.getType())) {
            return false;
        }
        UpdatesStateValue updatesStateValue = updatesStateTransitions.get(event.getType());
        if (updatesStateValue == null) {
            updatesStateValue = UpdatesStateValue.Idle;
        }
        if (!this.validUpdatesStateValues.contains(updatesStateValue)) {
            return false;
        }
        this.state = updatesStateValue;
        return true;
    }

    public final void sendContextToJS() {
        this.eventManager.sendStateMachineContextEvent(this.context);
    }

    /* JADX INFO: compiled from: UpdatesStateMachine.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0012"}, d2 = {"Lexpo/modules/updates/statemachine/UpdatesStateMachine$Companion;", "", "<init>", "()V", "updatesStateAllowedEvents", "", "Lexpo/modules/updates/statemachine/UpdatesStateValue;", "", "Lexpo/modules/updates/statemachine/UpdatesStateEventType;", "getUpdatesStateAllowedEvents", "()Ljava/util/Map;", "updatesStateTransitions", "getUpdatesStateTransitions", "reduceContext", "Lexpo/modules/updates/statemachine/UpdatesStateContext;", "context", "event", "Lexpo/modules/updates/statemachine/UpdatesStateEvent;", "expo-updates_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<UpdatesStateValue, Set<UpdatesStateEventType>> getUpdatesStateAllowedEvents() {
            return UpdatesStateMachine.updatesStateAllowedEvents;
        }

        public final Map<UpdatesStateEventType, UpdatesStateValue> getUpdatesStateTransitions() {
            return UpdatesStateMachine.updatesStateTransitions;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final UpdatesStateContext reduceContext(UpdatesStateContext context, UpdatesStateEvent event) {
            if (event instanceof UpdatesStateEvent.StartStartup) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : true, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.EndStartup) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.Check) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : true, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.CheckCompleteUnavailable) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : new Date());
            }
            if (event instanceof UpdatesStateEvent.CheckCompleteWithRollback) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : true, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : new UpdatesStateContextRollback(((UpdatesStateEvent.CheckCompleteWithRollback) event).getCommitTime()), (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : new Date());
            }
            if (event instanceof UpdatesStateEvent.CheckCompleteWithUpdate) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : true, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : ((UpdatesStateEvent.CheckCompleteWithUpdate) event).getManifest(), (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : new Date());
            }
            if (event instanceof UpdatesStateEvent.CheckError) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : ((UpdatesStateEvent.CheckError) event).getError(), (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : new Date());
            }
            if (event instanceof UpdatesStateEvent.Download) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : true, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.DownloadProgress) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : ((UpdatesStateEvent.DownloadProgress) event).getProgress(), (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.DownloadComplete) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : true, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 1.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.DownloadCompleteWithRollback) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : true, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.DownloadCompleteWithUpdate) {
                UpdatesStateEvent.DownloadCompleteWithUpdate downloadCompleteWithUpdate = (UpdatesStateEvent.DownloadCompleteWithUpdate) event;
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : true, (16382 & 4) != 0 ? context.isUpdatePending : true, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : downloadCompleteWithUpdate.getManifest(), (16382 & 512) != 0 ? context.downloadedManifest : downloadCompleteWithUpdate.getManifest(), (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.DownloadError) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : false, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : ((UpdatesStateEvent.DownloadError) event).getError(), (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            if (event instanceof UpdatesStateEvent.Restart) {
                return context.copyAndIncrementSequenceNumber((16382 & 1) != 0 ? context.isStartupProcedureRunning : false, (16382 & 2) != 0 ? context.isUpdateAvailable : false, (16382 & 4) != 0 ? context.isUpdatePending : false, (16382 & 8) != 0 ? context.isChecking : false, (16382 & 16) != 0 ? context.isDownloading : false, (16382 & 32) != 0 ? context.downloadProgress : 0.0d, (16382 & 64) != 0 ? context.isRestarting : true, (16382 & 128) != 0 ? context.restartCount : 0, (16382 & 256) != 0 ? context.latestManifest : null, (16382 & 512) != 0 ? context.downloadedManifest : null, (16382 & 1024) != 0 ? context.rollback : null, (16382 & 2048) != 0 ? context.checkError : null, (16382 & 4096) != 0 ? context.downloadError : null, (16382 & 8192) != 0 ? context.lastCheckForUpdateTime : null);
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
