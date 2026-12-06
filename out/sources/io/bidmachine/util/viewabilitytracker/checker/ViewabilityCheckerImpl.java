package io.bidmachine.util.viewabilitytracker.checker;

import android.view.View;
import com.amazon.device.iap.internal.c.b;
import io.bidmachine.util.Error;
import io.bidmachine.util.log.LoggerInstance;
import io.bidmachine.util.log.TagLogger;
import io.bidmachine.util.viewabilitytracker.metric.Metric;
import io.bidmachine.util.viewabilitytracker.model.ViewabilityMeasurement;
import io.bidmachine.util.viewabilitytracker.model.ViewabilityRule;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: ViewabilityCheckerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0019H\u0007J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0019H\u0007J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0007J\b\u0010#\u001a\u00020\u001eH\u0007J\b\u0010$\u001a\u00020\u001eH\u0007J\b\u0010%\u001a\u00020\u001eH\u0007J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0007J\u0018\u0010)\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0007J\b\u0010+\u001a\u00020\u001eH\u0016J\b\u0010,\u001a\u00020\u001eH\u0007R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lio/bidmachine/util/viewabilitytracker/checker/ViewabilityCheckerImpl;", "Lio/bidmachine/util/viewabilitytracker/checker/ViewabilityChecker;", "viewabilityRule", "Lio/bidmachine/util/viewabilitytracker/model/ViewabilityRule;", "viewabilityCheckerListener", "Lio/bidmachine/util/viewabilitytracker/checker/ViewabilityCheckerListener;", "(Lio/bidmachine/util/viewabilitytracker/model/ViewabilityRule;Lio/bidmachine/util/viewabilitytracker/checker/ViewabilityCheckerListener;)V", "checkCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "getCheckCount$annotations", "()V", "getCheckCount", "()Ljava/util/concurrent/atomic/AtomicInteger;", "isStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isStarted$annotations", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "lock", "", "logger", "Lio/bidmachine/util/log/TagLogger;", "uiScope", "Lkotlinx/coroutines/CoroutineScope;", "weakView", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "check", "", "view", "destroy", "", "getView", "notifyCheckFailed", "error", "Lio/bidmachine/util/Error;", "notifyCheckSuccessful", "processCheckFail", b.au, "scheduleCheck", "delayMs", "", "start", "startCheck", "stop", "stopCheck", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ViewabilityCheckerImpl implements ViewabilityChecker {
    private final AtomicInteger checkCount;
    private final AtomicBoolean isStarted;
    private final Object lock;
    private final TagLogger logger;
    private final CoroutineScope uiScope;
    private final ViewabilityCheckerListener viewabilityCheckerListener;
    private final ViewabilityRule viewabilityRule;
    private WeakReference<View> weakView;

    public static /* synthetic */ void getCheckCount$annotations() {
    }

    public static /* synthetic */ void isStarted$annotations() {
    }

    public ViewabilityCheckerImpl(ViewabilityRule viewabilityRule, ViewabilityCheckerListener viewabilityCheckerListener) {
        Intrinsics.checkNotNullParameter(viewabilityRule, "viewabilityRule");
        Intrinsics.checkNotNullParameter(viewabilityCheckerListener, "viewabilityCheckerListener");
        this.viewabilityRule = viewabilityRule;
        this.viewabilityCheckerListener = viewabilityCheckerListener;
        this.logger = new TagLogger("ViewabilityChecker", null, 2, null);
        this.lock = new Object();
        this.isStarted = new AtomicBoolean(false);
        this.checkCount = new AtomicInteger(0);
        this.uiScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    }

    /* JADX INFO: renamed from: isStarted, reason: from getter */
    public final AtomicBoolean getIsStarted() {
        return this.isStarted;
    }

    public final AtomicInteger getCheckCount() {
        return this.checkCount;
    }

    @Override // io.bidmachine.util.viewabilitytracker.checker.ViewabilityChecker
    public void start(final View view, long delayMs) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.isStarted.compareAndSet(false, true)) {
            synchronized (this.lock) {
                LoggerInstance.d$default(this.logger, null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.checker.ViewabilityCheckerImpl$start$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Start tracking - " + view;
                    }
                }, 1, null);
                this.weakView = new WeakReference<>(view);
                startCheck(delayMs);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // io.bidmachine.util.viewabilitytracker.checker.ViewabilityChecker
    public void stop() {
        synchronized (this.lock) {
            this.isStarted.set(false);
            final View view = getView();
            if (view != null) {
                LoggerInstance.d$default(this.logger, null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.checker.ViewabilityCheckerImpl$stop$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Stop tracking - " + view;
                    }
                }, 1, null);
            }
            stopCheck();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // io.bidmachine.util.viewabilitytracker.checker.ViewabilityChecker
    public void destroy() {
        stop();
        WeakReference<View> weakReference = this.weakView;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.weakView = null;
    }

    public final View getView() {
        WeakReference<View> weakReference = this.weakView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final boolean check(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<T> it = this.viewabilityRule.getMetrics().iterator();
        while (it.hasNext()) {
            try {
                ViewabilityCheckerImpl viewabilityCheckerImpl = this;
            } catch (Throwable unused) {
            }
            if (!((Metric) it.next()).check(view)) {
                return false;
            }
            Unit unit = Unit.INSTANCE;
        }
        return true;
    }

    public final void startCheck(long delayMs) {
        reset();
        scheduleCheck(delayMs);
    }

    public final void stopCheck() {
        JobKt__JobKt.cancelChildren$default(this.uiScope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.viewabilitytracker.checker.ViewabilityCheckerImpl$scheduleCheck$1, reason: invalid class name */
    /* JADX INFO: compiled from: ViewabilityCheckerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.viewabilitytracker.checker.ViewabilityCheckerImpl$scheduleCheck$1", f = "ViewabilityCheckerImpl.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ ViewabilityCheckerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, ViewabilityCheckerImpl viewabilityCheckerImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.this$0 = viewabilityCheckerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$delayMs, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View view;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$delayMs;
                if (j > 0) {
                    this.label = 1;
                    if (DelayKt.delay(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            try {
                view = this.this$0.getView();
            } catch (Throwable unused) {
                this.this$0.processCheckFail();
            }
            if (view == null) {
                this.this$0.stopCheck();
                return Unit.INSTANCE;
            }
            if (this.this$0.check(view)) {
                ViewabilityMeasurement viewabilityMeasurement = this.this$0.viewabilityRule.getViewabilityMeasurement();
                if (this.this$0.getCheckCount().incrementAndGet() >= viewabilityMeasurement.getCount()) {
                    this.this$0.notifyCheckSuccessful();
                } else {
                    long intervalMs = viewabilityMeasurement.getIntervalMs();
                    if (intervalMs > 0) {
                        this.this$0.scheduleCheck(intervalMs);
                    } else {
                        Error error = new Error("Can't schedule check - intervalMs must be greater than 0");
                        LoggerInstance.e$default(this.this$0.logger, (Object) null, error, 1, (Object) null);
                        this.this$0.notifyCheckFailed(error);
                    }
                }
            } else {
                this.this$0.processCheckFail();
            }
            return Unit.INSTANCE;
        }
    }

    public final void scheduleCheck(long delayMs) {
        stopCheck();
        BuildersKt__Builders_commonKt.launch$default(this.uiScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(delayMs, this, null), 2, null);
    }

    public final void processCheckFail() {
        Long failureTimeoutMs = this.viewabilityRule.getViewabilityMeasurement().getFailureTimeoutMs();
        if (failureTimeoutMs != null && failureTimeoutMs.longValue() > 0) {
            startCheck(failureTimeoutMs.longValue());
            return;
        }
        Error error = new Error("Can't restart check - failureTimeoutMs must be greater than 0");
        LoggerInstance.e$default(this.logger, (Object) null, error, 1, (Object) null);
        notifyCheckFailed(error);
    }

    public final void notifyCheckSuccessful() {
        this.viewabilityCheckerListener.onCheckPassed(this, this.viewabilityRule.getActionEvent());
    }

    public final void notifyCheckFailed(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.viewabilityCheckerListener.onCheckFailed(this, this.viewabilityRule.getActionEvent(), error);
    }

    public final void reset() {
        this.checkCount.set(0);
    }
}
