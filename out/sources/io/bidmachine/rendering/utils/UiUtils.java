package io.bidmachine.rendering.utils;

import io.bidmachine.rendering.utils.taskmanager.TaskManager;
import io.bidmachine.rendering.utils.taskmanager.UITaskManager;

/* JADX INFO: loaded from: classes5.dex */
public class UiUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TaskManager f11272a = new UITaskManager();

    public static void cancelOnUiThread(Runnable runnable) {
        f11272a.cancel(runnable);
    }

    public static void onUiThread(Runnable runnable) {
        f11272a.execute(runnable);
    }

    public static String toString(int visibility) {
        return visibility != 0 ? visibility != 4 ? visibility != 8 ? "unknown" : "GONE" : "INVISIBLE" : "VISIBLE";
    }

    public static void onUiThread(Runnable runnable, long delayMs) {
        f11272a.schedule(runnable, delayMs);
    }
}
