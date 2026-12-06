package io.bidmachine.iab.vast;

import io.bidmachine.iab.utils.LogListener;
import io.bidmachine.iab.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class VastLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f10689a = new Logger("VastLog");

    public static void addLogListener(LogListener logListener) {
        f10689a.addLogListener(logListener);
    }

    public static boolean canSendDLog() {
        return f10689a.canSendDLog();
    }

    public static boolean canSendELog() {
        return f10689a.canSendELog();
    }

    public static boolean canSendWLog() {
        return f10689a.canSendWLog();
    }

    public static void d(String subTag, String message, Object... args) {
        f10689a.d(subTag, message, args);
    }

    public static void e(String subTag, String message, Object... args) {
        f10689a.e(subTag, message, args);
    }

    public static boolean removeLogListener(LogListener logListener) {
        return f10689a.removeLogListener(logListener);
    }

    public static void setLoggingLevel(Logger.LogLevel logLevel) {
        f10689a.setLoggingLevel(logLevel);
    }

    public static void e(String subTag, Throwable throwable) {
        f10689a.e(subTag, throwable);
    }
}
