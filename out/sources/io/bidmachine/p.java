package io.bidmachine;

import io.bidmachine.utils.task.BackgroundTaskManager;
import io.bidmachine.utils.task.TaskManager;

/* JADX INFO: loaded from: classes4.dex */
abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile TaskManager f10898a;

    public static TaskManager a() {
        TaskManager backgroundTaskManager;
        TaskManager taskManager = f10898a;
        if (taskManager != null) {
            return taskManager;
        }
        synchronized (p.class) {
            backgroundTaskManager = f10898a;
            if (backgroundTaskManager == null) {
                backgroundTaskManager = new BackgroundTaskManager();
                f10898a = backgroundTaskManager;
            }
        }
        return backgroundTaskManager;
    }
}
