package com.posthog.logs;

import app.notifee.core.event.LogEvent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.posthog.internal.errortracking.ThrowableCoercer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLogger.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B7\b\u0000\u0012,\u0010\u0002\u001a(\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00052\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006J&\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006J&\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006J&\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006J&\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006J&\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006J&\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006R4\u0010\u0002\u001a(\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/posthog/logs/PostHogLogger;", "", "capture", "Lkotlin/Function3;", "", "Lcom/posthog/logs/PostHogLogSeverity;", "", "", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "log", "message", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "attributes", "trace", "debug", LogEvent.LEVEL_INFO, LogEvent.LEVEL_WARN, "error", ThrowableCoercer.EXCEPTION_LEVEL_FATAL, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogLogger {
    private final Function3<String, PostHogLogSeverity, Map<String, ? extends Object>, Unit> capture;

    /* JADX WARN: Multi-variable type inference failed */
    public PostHogLogger(Function3<? super String, ? super PostHogLogSeverity, ? super Map<String, ? extends Object>, Unit> capture) {
        Intrinsics.checkNotNullParameter(capture, "capture");
        this.capture = capture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void log$default(PostHogLogger postHogLogger, String str, PostHogLogSeverity postHogLogSeverity, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            postHogLogSeverity = PostHogLogSeverity.INFO;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        postHogLogger.log(str, postHogLogSeverity, map);
    }

    public final void log(String message, PostHogLogSeverity severity, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.capture.invoke(message, severity, attributes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trace$default(PostHogLogger postHogLogger, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        postHogLogger.trace(str, map);
    }

    public final void trace(String message, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(message, PostHogLogSeverity.TRACE, attributes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void debug$default(PostHogLogger postHogLogger, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        postHogLogger.debug(str, map);
    }

    public final void debug(String message, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(message, PostHogLogSeverity.DEBUG, attributes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void info$default(PostHogLogger postHogLogger, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        postHogLogger.info(str, map);
    }

    public final void info(String message, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(message, PostHogLogSeverity.INFO, attributes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void warn$default(PostHogLogger postHogLogger, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        postHogLogger.warn(str, map);
    }

    public final void warn(String message, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(message, PostHogLogSeverity.WARN, attributes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void error$default(PostHogLogger postHogLogger, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        postHogLogger.error(str, map);
    }

    public final void error(String message, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(message, PostHogLogSeverity.ERROR, attributes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fatal$default(PostHogLogger postHogLogger, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        postHogLogger.fatal(str, map);
    }

    public final void fatal(String message, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        log(message, PostHogLogSeverity.FATAL, attributes);
    }
}
