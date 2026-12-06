package com.superwall.sdk.store.transactions.notifications;

import android.content.Context;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.superwall.sdk.dependencies.DeviceHelperFactory;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.models.paywall.LocalNotification;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;
import com.superwall.sdk.store.transactions.notifications.NotificationScheduler;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NotificationScheduler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.superwall.sdk.store.transactions.notifications.NotificationScheduler$Companion$scheduleNotifications$1", f = "NotificationScheduler.kt", i = {0}, l = {55}, m = "invokeSuspend", n = {"notification"}, s = {"L$4"})
final class NotificationScheduler$Companion$scheduleNotifications$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $cancelExisting;
    final /* synthetic */ Context $context;
    final /* synthetic */ DeviceHelperFactory $factory;
    final /* synthetic */ List<LocalNotification> $notifications;
    final /* synthetic */ WorkManager $workManager;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationScheduler$Companion$scheduleNotifications$1(List<LocalNotification> list, boolean z, Context context, DeviceHelperFactory deviceHelperFactory, WorkManager workManager, Continuation<? super NotificationScheduler$Companion$scheduleNotifications$1> continuation) {
        super(2, continuation);
        this.$notifications = list;
        this.$cancelExisting = z;
        this.$context = context;
        this.$factory = deviceHelperFactory;
        this.$workManager = workManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationScheduler$Companion$scheduleNotifications$1(this.$notifications, this.$cancelExisting, this.$context, this.$factory, this.$workManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NotificationScheduler$Companion$scheduleNotifications$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((java.lang.Boolean) r9).booleanValue() == false) goto L20;
     */
    /* JADX WARN: Path cross not found for [B:20:0x0086, B:9:0x004a], limit reached: 35 */
    /* JADX WARN: Path cross not found for [B:9:0x004a, B:20:0x0086], limit reached: 35 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x017e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0058 -> B:20:0x0086). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x007a -> B:17:0x007d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        DeviceHelperFactory deviceHelperFactory;
        WorkManager workManager;
        Context context;
        Iterator it;
        boolean z;
        LocalNotification localNotification;
        Object objExistsWithTag;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<LocalNotification> list = this.$notifications;
            boolean z2 = this.$cancelExisting;
            Context context2 = this.$context;
            deviceHelperFactory = this.$factory;
            workManager = this.$workManager;
            context = context2;
            it = list.iterator();
            z = z2;
            if (!it.hasNext()) {
                localNotification = (LocalNotification) it.next();
                if (z) {
                    NotificationScheduler.INSTANCE.cancelNotificationById(localNotification.getId(), context);
                    Pair[] pairArr = {TuplesKt.to("id", localNotification.getId()), TuplesKt.to("title", localNotification.getTitle()), TuplesKt.to("body", localNotification.getBody()), TuplesKt.to("subtitle", localNotification.getSubtitle())};
                    Data.Builder builder = new Data.Builder();
                    for (int i2 = 0; i2 < 4; i2++) {
                        Pair pair = pairArr[i2];
                        builder.put((String) pair.getFirst(), pair.getSecond());
                    }
                    Data dataBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(dataBuild, "dataBuilder.build()");
                    long delay = localNotification.getDelay();
                    if (deviceHelperFactory.makeIsSandbox()) {
                        delay = (delay / ((long) 24)) / ((long) 60);
                    }
                    if (delay <= 0) {
                        Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.paywallView, "Notification delay isn't greater than 0 milliseconds. Notifications will not be scheduled.", null, null, 24, null);
                    } else {
                        OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder(NotificationWorker.class).setInitialDelay(delay, TimeUnit.MILLISECONDS).setInputData(dataBuild).addTag(SuperwallPaywallActivity.NOTIFICATION_CHANNEL_ID).addTag(localNotification.getId()).build();
                        if (z) {
                            NotificationScheduler.INSTANCE.cancelNotificationById(localNotification.getId(), context);
                        }
                        workManager.enqueue(oneTimeWorkRequestBuild);
                        Logger.debug$default(Logger.INSTANCE, LogLevel.debug, LogScope.paywallView, "Scheduled notification with tag: " + localNotification.getId() + ", delay: " + delay + "ms", null, null, 24, null);
                    }
                    if (!it.hasNext()) {
                        return Unit.INSTANCE;
                    }
                } else {
                    NotificationScheduler.Companion companion = NotificationScheduler.INSTANCE;
                    String id = localNotification.getId();
                    this.L$0 = context;
                    this.L$1 = deviceHelperFactory;
                    this.L$2 = workManager;
                    this.L$3 = it;
                    this.L$4 = localNotification;
                    this.Z$0 = z;
                    this.label = 1;
                    objExistsWithTag = companion.existsWithTag(context, id, this);
                    if (objExistsWithTag == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.Z$0;
            localNotification = (LocalNotification) this.L$4;
            it = (Iterator) this.L$3;
            workManager = (WorkManager) this.L$2;
            deviceHelperFactory = (DeviceHelperFactory) this.L$1;
            context = (Context) this.L$0;
            ResultKt.throwOnFailure(obj);
            objExistsWithTag = obj;
        }
    }
}
