package com.posthog.android.replay.internal;

import com.posthog.PostHogIntegration;
import com.posthog.PostHogInterface;
import com.posthog.android.PostHogAndroidConfig;
import com.posthog.internal.PostHogRemoteConfig;
import com.posthog.internal.PostHogUtilsKt;
import com.posthog.internal.replay.RRPluginEvent;
import com.posthog.internal.replay.RRUtilsKt;
import com.posthogreactnativeplugin.PosthogReactNativePluginModule;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogLogCatIntegration.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\r\u0010\u0011\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u0012J\b\u0010\u0013\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/posthog/android/replay/internal/PostHogLogCatIntegration;", "Lcom/posthog/PostHogIntegration;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "<init>", "(Lcom/posthog/android/PostHogAndroidConfig;)V", "logcatInProgress", "", "logcatThread", "Ljava/lang/Thread;", "isSessionReplayActive", "()Z", "postHog", "Lcom/posthog/PostHogInterface;", "install", "", "onRemoteConfig", "isInstalled", "isInstalled$posthog_android_release", "uninstall", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogLogCatIntegration implements PostHogIntegration {
    private static final Companion Companion = new Companion(null);
    private static volatile boolean integrationInstalled;
    private final PostHogAndroidConfig config;
    private volatile boolean logcatInProgress;
    private Thread logcatThread;
    private PostHogInterface postHog;

    public PostHogLogCatIntegration(PostHogAndroidConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    private final boolean isSessionReplayActive() {
        PostHogInterface postHogInterface = this.postHog;
        if (postHogInterface != null) {
            return postHogInterface.isSessionReplayActive();
        }
        return false;
    }

    /* JADX INFO: compiled from: PostHogLogCatIntegration.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/posthog/android/replay/internal/PostHogLogCatIntegration$Companion;", "", "<init>", "()V", "integrationInstalled", "", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void install(final PostHogInterface postHog) {
        Intrinsics.checkNotNullParameter(postHog, "postHog");
        this.postHog = postHog;
        if (integrationInstalled) {
            return;
        }
        PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
        boolean consoleLogRecordingEnabled = remoteConfigHolder != null ? remoteConfigHolder.getConsoleLogRecordingEnabled() : true;
        if (this.config.getSessionReplayConfig().getCaptureLogcat() && consoleLogRecordingEnabled) {
            integrationInstalled = true;
            final List listMutableListOf = CollectionsKt.mutableListOf("logcat", "-v", "threadtime", "*:E");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd HH:mm:ss.mmm", Locale.ROOT);
            listMutableListOf.add("-T");
            String str = simpleDateFormat.format(Long.valueOf(this.config.getDateProvider().currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            listMutableListOf.add(str);
            this.logcatInProgress = false;
            Thread thread = this.logcatThread;
            if (thread != null) {
                PostHogUtilsKt.interruptSafely(thread);
            }
            Thread thread2 = new Thread(new Runnable() { // from class: com.posthog.android.replay.internal.PostHogLogCatIntegration$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PostHogLogCatIntegration.install$lambda$1(listMutableListOf, this, postHog);
                }
            });
            this.logcatThread = thread2;
            thread2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void install$lambda$1(List list, PostHogLogCatIntegration postHogLogCatIntegration, PostHogInterface postHogInterface) {
        String str;
        LogLine logLine;
        String string;
        Date time;
        String string2;
        Process process = null;
        try {
            Process processExec = Runtime.getRuntime().exec((String[]) list.toArray(new String[0]));
            try {
                InputStream inputStream = processExec.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader bufferedReader2 = bufferedReader;
                    postHogLogCatIntegration.logcatInProgress = true;
                    String line = null;
                    do {
                        try {
                            line = bufferedReader2.readLine();
                            if (postHogLogCatIntegration.isSessionReplayActive() && (str = line) != null && str.length() != 0 && !StringsKt.contains$default((CharSequence) line, (CharSequence) PosthogReactNativePluginModule.POSTHOG_TAG, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) line, (CharSequence) "StrictMode", false, 2, (Object) null) && (logLine = new LogcatParser().parse(line)) != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("level", logLine.level.toString());
                                String str2 = logLine.tag;
                                String str3 = "";
                                if (str2 == null || (string = StringsKt.trim((CharSequence) str2).toString()) == null) {
                                    string = "";
                                }
                                String str4 = logLine.text;
                                if (str4 != null && (string2 = StringsKt.trim((CharSequence) str4).toString()) != null) {
                                    str3 = string2;
                                }
                                linkedHashMap.put("payload", CollectionsKt.listOf(string + ": " + str3));
                                GregorianCalendar gregorianCalendar = logLine.time;
                                RRUtilsKt.capture(CollectionsKt.listOf(new RRPluginEvent("rrweb/console@1", linkedHashMap, (gregorianCalendar == null || (time = gregorianCalendar.getTime()) == null) ? postHogLogCatIntegration.config.getDateProvider().currentTimeMillis() : time.getTime())), postHogInterface);
                            }
                        } catch (Throwable unused) {
                        }
                        if (line == null) {
                            break;
                        }
                    } while (postHogLogCatIntegration.logcatInProgress);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedReader, null);
                    if (processExec != null) {
                        processExec.destroy();
                    }
                } finally {
                }
            } catch (Throwable unused2) {
                process = processExec;
                if (process != null) {
                    process.destroy();
                }
            }
        } catch (Throwable unused3) {
        }
    }

    @Override // com.posthog.PostHogIntegration
    public void onRemoteConfig() {
        PostHogRemoteConfig remoteConfigHolder = this.config.getRemoteConfigHolder();
        if (remoteConfigHolder != null ? remoteConfigHolder.getConsoleLogRecordingEnabled() : true) {
            PostHogInterface postHogInterface = this.postHog;
            if (postHogInterface != null) {
                install(postHogInterface);
                return;
            }
            return;
        }
        uninstall();
    }

    public final boolean isInstalled$posthog_android_release() {
        return integrationInstalled;
    }

    @Override // com.posthog.PostHogIntegration
    public void uninstall() {
        integrationInstalled = false;
        this.logcatInProgress = false;
        Thread thread = this.logcatThread;
        if (thread != null) {
            PostHogUtilsKt.interruptSafely(thread);
        }
    }
}
