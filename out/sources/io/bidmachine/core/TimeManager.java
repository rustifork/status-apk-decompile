package io.bidmachine.core;

import io.bidmachine.util.time.SystemTimeManagerInstance;
import io.bidmachine.util.time.TimeManagerInstance;

/* JADX INFO: loaded from: classes4.dex */
public final class TimeManager {
    private static TimeManagerInstance instance = new SystemTimeManagerInstance();

    public static long currentTimeMillis() {
        return instance.currentTimeMillis();
    }

    public static String getTimezoneId() {
        return instance.getTimeZoneId();
    }
}
