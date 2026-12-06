package com.tiktok.appevents;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTAppEvent;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import io.ktor.http.ContentDisposition;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class TTAppEventLogger {
    public static final String NETWORK_IS_TURNED_OFF = "SDK can't send tracking events to server, it will be cached locally, and will be sent in batches only after startTracking";
    static final String SKIP_FLUSHING_BECAUSE_GLOBAL_CONFIG_IS_NOT_FETCHED = "Skip flushing because global config is not fetched";
    static final String SKIP_FLUSHING_BECAUSE_GLOBAL_SWITCH_IS_TURNED_OFF = "Skip flushing because global switch is turned off";
    static final String TAG = "com.tiktok.appevents.TTAppEventLogger";
    static final int THRESHOLD = 100;
    private static int TIME_BUFFER = 0;
    public static boolean autoTrackPaymentEnable = true;
    public static boolean autoTrackRetentionEnable = true;
    static int totalDumped;
    final TTAutoEventsManager autoEventsManager;
    int counter;
    final List<TTConst.AutoEvents> disabledEvents;
    Lifecycle lifecycle;
    final boolean lifecycleTrackEnable;
    static ScheduledExecutorService eventLoop = Executors.newSingleThreadScheduledExecutor(new TTThreadFactory());
    static ScheduledExecutorService timerService = Executors.newSingleThreadScheduledExecutor(new TTThreadFactory());
    static boolean metricsEnabled = true;
    private static final TTLifecycleListener mLifecycleListener = new TTLifecycleListener();
    int flushId = 0;
    ScheduledFuture<?> future = null;
    ScheduledFuture<?> timeFuture = null;
    private final Runnable batchFlush = new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda10
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.m13836lambda$new$0$comtiktokappeventsTTAppEventLogger();
        }
    };
    Handler uiThreadHandler = new Handler(Looper.getMainLooper());
    TTLogger logger = new TTLogger(TAG, TikTokBusinessSdk.getLogLevel());

    public enum FlushReason {
        THRESHOLD,
        TIMER,
        START_UP,
        FORCE_FLUSH,
        IDENTIFY,
        LOGOUT
    }

    /* JADX INFO: renamed from: lambda$new$0$com-tiktok-appevents-TTAppEventLogger, reason: not valid java name */
    /* synthetic */ void m13836lambda$new$0$comtiktokappeventsTTAppEventLogger() {
        m13835lambda$flushWithReason$6$comtiktokappeventsTTAppEventLogger(FlushReason.TIMER);
    }

    public static List<TTAppEvent> getSuccessfulEvents() {
        return TTRequest.getSuccessfullySentRequests();
    }

    public TTAppEventLogger(boolean lifecycleTrackEnable, List<TTConst.AutoEvents> disabledEvents, int flushTime, boolean monitorDisable) {
        this.lifecycleTrackEnable = lifecycleTrackEnable;
        this.disabledEvents = disabledEvents;
        TIME_BUFFER = flushTime;
        this.counter = flushTime;
        this.lifecycle = ProcessLifecycleOwner.get().getLifecycle();
        if (monitorDisable) {
            metricsEnabled = false;
        }
        final TTActivityLifecycleCallbacksListener tTActivityLifecycleCallbacksListener = new TTActivityLifecycleCallbacksListener(this);
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.lifecycle.addObserver(tTActivityLifecycleCallbacksListener);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TTAppEventLogger.this.lifecycle.addObserver(tTActivityLifecycleCallbacksListener);
                    }
                });
            }
            TikTokBusinessSdk.getApplicationContext().registerActivityLifecycleCallbacks(mLifecycleListener);
        } catch (Throwable unused) {
        }
        this.autoEventsManager = new TTAutoEventsManager(this);
    }

    public void initConfig(long initTimeMS, final TikTokBusinessSdk.TTInitCallback callback, final AtomicBoolean sdkInitialized) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initAppSessionId();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initInstallReferrer();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initUserAgent();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventsQueue.clearAll();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.lambda$initConfig$1(callback, sdkInitialized);
            }
        });
        addToQ(new TTAppEventLogger$$ExternalSyntheticLambda1());
        fetchGlobalConfig(0);
        monitorMetric("init_start", TTUtil.getMetaWithTS(Long.valueOf(initTimeMS)), null);
    }

    static /* synthetic */ void lambda$initConfig$1(TikTokBusinessSdk.TTInitCallback tTInitCallback, AtomicBoolean atomicBoolean) {
        try {
            if (!TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) && !TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
                atomicBoolean.set(true);
                if (tTInitCallback != null) {
                    tTInitCallback.success();
                    return;
                }
                return;
            }
            if (tTInitCallback != null) {
                tTInitCallback.fail(-2, TTConst.ERROR_MESSAGE_INVALID_ID);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    void persistEvents() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventStorage.persist(null);
            }
        });
    }

    public void trackPurchase(final List<TTPurchaseInfo> purchaseInfos) {
        if (!TikTokBusinessSdk.isSystemActivated()) {
            this.logger.info("Global switch is off, ignore track purchase", new Object[0]);
        } else {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m13837lambda$trackPurchase$3$comtiktokappeventsTTAppEventLogger(purchaseInfos);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$trackPurchase$3$com-tiktok-appevents-TTAppEventLogger, reason: not valid java name */
    /* synthetic */ void m13837lambda$trackPurchase$3$comtiktokappeventsTTAppEventLogger(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TTPurchaseInfo tTPurchaseInfo = (TTPurchaseInfo) it.next();
            JSONObject purchaseProps = TTInAppPurchaseManager.getPurchaseProps(tTPurchaseInfo);
            if (purchaseProps != null) {
                track(TTContentsEventConstants.ContentsEventName.EVENT_NAME_PURCHASE, purchaseProps, tTPurchaseInfo.getEventId());
            }
        }
    }

    void startScheduler() {
        int i = TIME_BUFFER;
        if (i != 0) {
            doStartScheduler(i, false);
        }
    }

    void restartScheduler() {
        int i = TIME_BUFFER;
        if (i != 0) {
            doStartScheduler(i, true);
        }
    }

    private void doStartScheduler(final int interval, boolean immediate) {
        try {
            if (this.future == null) {
                this.future = eventLoop.scheduleAtFixedRate(this.batchFlush, immediate ? 0L : interval, interval, TimeUnit.SECONDS);
            }
            if (this.timeFuture != null || TikTokBusinessSdk.nextTimeFlushListener == null) {
                return;
            }
            this.counter = interval;
            this.timeFuture = timerService.scheduleAtFixedRate(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m13833lambda$doStartScheduler$4$comtiktokappeventsTTAppEventLogger(interval);
                }
            }, 0L, 1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            TikTokBusinessSdk.setSdkGlobalSwitch(false);
        }
    }

    /* JADX INFO: renamed from: lambda$doStartScheduler$4$com-tiktok-appevents-TTAppEventLogger, reason: not valid java name */
    /* synthetic */ void m13833lambda$doStartScheduler$4$comtiktokappeventsTTAppEventLogger(int i) {
        TikTokBusinessSdk.nextTimeFlushListener.timeLeft(this.counter);
        if (this.counter == 0) {
            this.counter = i;
        }
        this.counter--;
    }

    void stopScheduler() {
        try {
            ScheduledFuture<?> scheduledFuture = this.future;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.future = null;
            }
            ScheduledFuture<?> scheduledFuture2 = this.timeFuture;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(false);
                this.timeFuture = null;
            }
        } catch (Throwable th) {
            this.logger.error(th, "stop scheduler exception", new Object[0]);
        }
    }

    public boolean identify(String externalId, String externalUserName, String phoneNumber, String email) {
        TTUserInfo tTUserInfo = TTUserInfo.sharedInstance;
        if (tTUserInfo.isIdentified()) {
            this.logger.warn("SDK is already identified, if you want to switch to anotheruser account, plz call TiktokBusinessSDK.logout() first and then identify", new Object[0]);
            return false;
        }
        tTUserInfo.setIdentified();
        if (!TextUtils.isEmpty(externalId)) {
            tTUserInfo.setExternalId(externalId);
        }
        if (!TextUtils.isEmpty(externalUserName)) {
            tTUserInfo.setExternalUserName(externalUserName);
        }
        if (!TextUtils.isEmpty(phoneNumber)) {
            tTUserInfo.setPhoneNumber(phoneNumber);
        }
        if (!TextUtils.isEmpty(email)) {
            tTUserInfo.setEmail(email);
        }
        trackEvent(TTAppEvent.TTAppEventType.identify, null, null, null);
        flushWithReason(FlushReason.IDENTIFY);
        return true;
    }

    public void logout() {
        TTUserInfo.reset(TikTokBusinessSdk.getApplicationContext(), true);
        flushWithReason(FlushReason.LOGOUT);
    }

    public void track(String event, JSONObject props) {
        trackEvent(TTAppEvent.TTAppEventType.track, event, props, null);
    }

    public void track(String event, JSONObject props, String eventId) {
        trackEvent(TTAppEvent.TTAppEventType.track, event, props, eventId);
    }

    private void trackEvent(final TTAppEvent.TTAppEventType type, final String event, JSONObject props, final String eventId) {
        if (!TikTokBusinessSdk.isSystemActivated() || TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            return;
        }
        if (props == null) {
            props = new JSONObject();
        }
        final JSONObject jSONObject = props;
        if (TikTokBusinessSdk.isEnableDebugMode().booleanValue()) {
            this.uiThreadHandler.post(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.2
                @Override // java.lang.Runnable
                public void run() {
                    TTAppEvent tTAppEvent = new TTAppEvent(type, event, jSONObject.toString(), eventId, TikTokBusinessSdk.getTTAppIds());
                    tTAppEvent.setScreenShot();
                    TTAppEventLogger.this.addToTask(tTAppEvent, null, null, null, null);
                }
            });
        } else {
            addToTask(null, type, event, jSONObject, eventId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addToTask(final TTAppEvent ttAppEvent, final TTAppEvent.TTAppEventType type, final String event, final JSONObject props, final String eventId) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m13832lambda$addToTask$5$comtiktokappeventsTTAppEventLogger(ttAppEvent, type, event, props, eventId);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$addToTask$5$com-tiktok-appevents-TTAppEventLogger, reason: not valid java name */
    /* synthetic */ void m13832lambda$addToTask$5$comtiktokappeventsTTAppEventLogger(TTAppEvent tTAppEvent, TTAppEvent.TTAppEventType tTAppEventType, String str, JSONObject jSONObject, String str2) {
        if (tTAppEvent == null) {
            TTAppEventsQueue.addEvent(new TTAppEvent(tTAppEventType, str, jSONObject.toString(), str2, TikTokBusinessSdk.getTTAppIds()));
        } else {
            TTAppEventsQueue.addEvent(tTAppEvent);
        }
        if (TTAppEventsQueue.size() > 100) {
            m13835lambda$flushWithReason$6$comtiktokappeventsTTAppEventLogger(FlushReason.THRESHOLD);
        }
    }

    public void forceFlush() {
        flushWithReason(FlushReason.FORCE_FLUSH);
    }

    public void flushWithReason(final FlushReason reason) {
        this.logger.debug(reason.name() + " triggered flush", new Object[0]);
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m13835lambda$flushWithReason$6$comtiktokappeventsTTAppEventLogger(reason);
            }
        });
    }

    private void activateSdk() {
        this.autoEventsManager.trackOnAppOpenEvents();
        startScheduler();
        m13835lambda$flushWithReason$6$comtiktokappeventsTTAppEventLogger(FlushReason.START_UP);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: flush, reason: merged with bridge method [inline-methods] */
    public void m13835lambda$flushWithReason$6$comtiktokappeventsTTAppEventLogger(FlushReason reason) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTUtil.checkThread(TAG);
        int size = 0;
        if (!TikTokBusinessSdk.isGlobalConfigFetched().booleanValue()) {
            this.logger.info(SKIP_FLUSHING_BECAUSE_GLOBAL_CONFIG_IS_NOT_FETCHED, new Object[0]);
            return;
        }
        if (!TikTokBusinessSdk.isSystemActivated()) {
            this.logger.info(SKIP_FLUSHING_BECAUSE_GLOBAL_SWITCH_IS_TURNED_OFF, new Object[0]);
            return;
        }
        try {
            if (TikTokBusinessSdk.getNetworkSwitch()) {
                this.logger.debug("Start flush, version %d reason is %s", Integer.valueOf(this.flushId), reason.name());
                TTAppEventPersist fromDisk = TTAppEventStorage.readFromDisk();
                fromDisk.addEvents(TTAppEventsQueue.exportAllEvents());
                size = fromDisk.getAppEvents().size();
                List<TTAppEvent> listReportAppEvent = TTRequest.reportAppEvent(TTRequestBuilder.getBasePayload(), fromDisk.getAppEvents());
                if (!listReportAppEvent.isEmpty()) {
                    this.logger.debug("Failed to send %d events, will save to disk", Integer.valueOf(listReportAppEvent.size()));
                    TTAppEventStorage.persist(listReportAppEvent);
                }
                this.logger.debug("END flush, version %d reason is %s", Integer.valueOf(this.flushId), reason.name());
                this.flushId++;
            } else {
                this.logger.info(NETWORK_IS_TURNED_OFF, new Object[0]);
                TTAppEventStorage.persist(null);
            }
        } catch (Exception e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
        }
        if (size != 0) {
            try {
                monitorMetric("flush", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("type", reason.name()).put("interval", TIME_BUFFER).put(ContentDisposition.Parameters.Size, size), null);
            } catch (Exception unused) {
            }
        }
        addToQ(new TTAppEventLogger$$ExternalSyntheticLambda1());
    }

    public void destroy() {
        TTAppEventsQueue.clearAll();
        stopScheduler();
    }

    private void addToQ(Runnable task) {
        try {
            eventLoop.execute(task);
        } catch (Throwable th) {
            onExecuteFailed(task, th);
        }
    }

    private void onExecuteFailed(Runnable runnable, Throwable e) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.logger.error(e, "Runnable execute error", new Object[0]);
        }
    }

    private void addToLater(Runnable task, int seconds) {
        try {
            eventLoop.schedule(task, seconds, TimeUnit.SECONDS);
        } catch (Throwable th) {
            onExecuteFailed(task, th);
        }
    }

    public void clearAll() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.clearAllImmediately();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllImmediately() {
        TTAppEventsQueue.clearAll();
        TTAppEventStorage.clearAll();
    }

    public void fetchGlobalConfig(int delaySeconds) {
        addToLater(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m13834lambda$fetchGlobalConfig$7$comtiktokappeventsTTAppEventLogger();
            }
        }, delaySeconds);
    }

    /* JADX INFO: renamed from: lambda$fetchGlobalConfig$7$com-tiktok-appevents-TTAppEventLogger, reason: not valid java name */
    /* synthetic */ void m13834lambda$fetchGlobalConfig$7$comtiktokappeventsTTAppEventLogger() {
        try {
            try {
                this.logger.info("Fetching global config....", new Object[0]);
                JSONObject businessSDKConfig = TTRequest.getBusinessSDKConfig();
                if (businessSDKConfig == null) {
                    this.logger.info("Opt out of initGlobalConfig because global config is null, api returns error", new Object[0]);
                    if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                        return;
                    }
                } else {
                    JSONObject jSONObject = (JSONObject) businessSDKConfig.get("business_sdk_config");
                    Boolean boolValueOf = Boolean.valueOf(jSONObject.getBoolean("enable_sdk"));
                    String string = jSONObject.getString("available_version");
                    String string2 = jSONObject.getString("domain");
                    boolean zOptBoolean = jSONObject.optBoolean("enable_debug_mode", false);
                    TikTokBusinessSdk.setSdkGlobalSwitch(boolValueOf);
                    this.logger.debug("enable_sdk=" + boolValueOf, new Object[0]);
                    if (!boolValueOf.booleanValue()) {
                        this.logger.info("Clear all events and stop timers because global switch is not turned on", new Object[0]);
                        clearAllImmediately();
                    }
                    if (zOptBoolean) {
                        TikTokBusinessSdk.enableDebugMode();
                    } else {
                        TikTokBusinessSdk.disableDebugMode();
                    }
                    TikTokBusinessSdk.setApiAvailableVersion(string);
                    TikTokBusinessSdk.setApiTrackDomain(string2);
                    this.logger.debug("available_version=" + string, new Object[0]);
                    TikTokBusinessSdk.setGlobalConfigFetched();
                    autoTrackRetentionEnable = jSONObject.optBoolean("auto_track_Retention_enable");
                    autoTrackPaymentEnable = jSONObject.optBoolean("auto_track_Payment_enable");
                    if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                        return;
                    }
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                activateSdk();
            } catch (JSONException e) {
                e.printStackTrace();
                this.logger.warn("Errors happened during initGlobalConfig because the structure of api result is not correct", new Object[0]);
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                    return;
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                activateSdk();
            } catch (Exception e2) {
                this.logger.warn("Errors occurred during initGlobalConfig because of " + e2.getMessage(), new Object[0]);
                e2.printStackTrace();
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                    return;
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                activateSdk();
            }
        } catch (Throwable th) {
            if (TikTokBusinessSdk.isSystemActivated() && !TikTokBusinessSdk.isActivatedLogicRun) {
                TikTokBusinessSdk.isActivatedLogicRun = true;
                activateSdk();
            }
            throw th;
        }
    }

    public void monitorMetric(final String name, final JSONObject meta, final JSONObject extra) {
        if (metricsEnabled) {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    TTAppEventLogger.lambda$monitorMetric$8(name, meta, extra);
                }
            });
        }
    }

    static /* synthetic */ void lambda$monitorMetric$8(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3 = TTRequestBuilder.getHealthMonitorBase();
        } catch (Exception unused) {
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("type", "metric");
            jSONObject4.put("name", str);
            if (jSONObject != null) {
                jSONObject4.put("meta", jSONObject);
            }
            if (jSONObject2 != null) {
                jSONObject4.put("extra", jSONObject2);
            }
            jSONObject3.put("monitor", jSONObject4);
        } catch (Exception unused2) {
        }
        TTCrashHandler.retryLater(jSONObject3);
    }

    public void fetchDeferredDeeplinkWithCompletion(final TikTokBusinessSdk.FetchDeferredDeeplinkCompletion callback) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.lambda$fetchDeferredDeeplinkWithCompletion$9(callback);
            }
        });
    }

    static /* synthetic */ void lambda$fetchDeferredDeeplinkWithCompletion$9(TikTokBusinessSdk.FetchDeferredDeeplinkCompletion fetchDeferredDeeplinkCompletion) {
        try {
            JSONObject jSONObject = new JSONObject(TTRequest.fetchDeferredDeeplinkWithCompletion());
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optJSONObject("data").optString("ddl");
            if (iOptInt != 0 || TextUtils.isEmpty(strOptString)) {
                fetchDeferredDeeplinkCompletion.completion("", new ErrorData(iOptInt, jSONObject.optString("message", "")));
            } else {
                fetchDeferredDeeplinkCompletion.completion(strOptString, null);
            }
        } catch (Throwable unused) {
            fetchDeferredDeeplinkCompletion.completion("", new ErrorData(-2, ErrorData.TT_DDL_MSG_HTTP_ERROR));
        }
    }

    void persistMonitor() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                TTCrashHandler.persistToFile();
            }
        });
    }
}
