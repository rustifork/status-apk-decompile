package io.bidmachine.iab.utils;

import io.bidmachine.iab.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class CommonLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f10673a = new Logger("CommonLog");

    public static boolean canSendDLog() {
        return f10673a.canSendDLog();
    }

    public static boolean canSendELog() {
        return f10673a.canSendELog();
    }

    public static boolean canSendWLog() {
        return f10673a.canSendWLog();
    }

    public static void d(String subTag, String message, Object... args) {
        f10673a.d(subTag, message, args);
    }

    public static void e(String subTag, String message, Object... args) {
        f10673a.e(subTag, message, args);
    }

    public static void setLoggingLevel(Logger.LogLevel logLevel) {
        f10673a.setLoggingLevel(logLevel);
    }

    public static void e(String subTag, Throwable throwable) {
        f10673a.e(subTag, throwable);
    }
}
