package app.notifee.core.event;

import app.notifee.core.interfaces.MethodCallResult;
import app.notifee.core.model.NotificationModel;

/* JADX INFO: loaded from: classes8.dex */
public class ForegroundServiceEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationModel f4250a;
    public MethodCallResult<Void> b;
    public boolean c = false;

    public ForegroundServiceEvent(NotificationModel notificationModel, MethodCallResult<Void> methodCallResult) {
        this.f4250a = notificationModel;
        this.b = methodCallResult;
    }

    public NotificationModel getNotification() {
        return this.f4250a;
    }

    public void setCompletionResult() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.onComplete(null, null);
    }
}
