package io.bidmachine.util.visibilitytracking;

import android.view.View;
import android.view.ViewTreeObserver;
import io.bidmachine.util.ViewUtilsKt;
import io.bidmachine.util.log.LoggerInstance;
import io.bidmachine.util.log.TagLogger;
import io.bidmachine.util.viewabilitytracker.metric.Metric;
import io.bidmachine.util.viewabilitytracker.metric.ViewabilityGeometryMetric;
import io.bidmachine.util.viewabilitytracker.metric.ViewabilityLifecycleMetric;
import io.bidmachine.util.viewabilitytracker.metric.ViewabilityOverlapMetric;
import io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: compiled from: VisibilityTrackerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0018H\u0002J\b\u0010\"\u001a\u00020#H\u0016J\n\u0010$\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010%\u001a\u00020 H\u0016J\b\u0010&\u001a\u00020#H\u0002J\b\u0010'\u001a\u00020#H\u0002J\b\u0010(\u001a\u00020#H\u0002J\u0010\u0010)\u001a\u00020#2\u0006\u0010!\u001a\u00020\u0018H\u0016J\b\u0010*\u001a\u00020#H\u0016J\b\u0010+\u001a\u00020#H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lio/bidmachine/util/visibilitytracking/VisibilityTrackerImpl;", "Lio/bidmachine/util/visibilitytracking/VisibilityTracker;", "visibilityParams", "Lio/bidmachine/util/visibilitytracking/VisibilityParams;", "visibilityTrackerListener", "Lio/bidmachine/util/visibilitytracking/VisibilityTrackerListener;", "(Lio/bidmachine/util/visibilitytracking/VisibilityParams;Lio/bidmachine/util/visibilitytracking/VisibilityTrackerListener;)V", "isCheckerScheduled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isStarted", "isViewOnScreen", "lock", "", "logger", "Lio/bidmachine/util/log/TagLogger;", "metricList", "", "Lio/bidmachine/util/viewabilitytracker/metric/Metric;", "onPreDrawListener", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "uiScope", "Lkotlinx/coroutines/CoroutineScope;", "weakView", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "getWeakView$annotations", "()V", "getWeakView", "()Ljava/lang/ref/WeakReference;", "setWeakView", "(Ljava/lang/ref/WeakReference;)V", "check", "", "view", "destroy", "", "getView", "isOnScreen", "notifyViewOnScreen", "notifyViewOutOfScreen", "processOnPreDraw", "start", "stop", "stopCheck", "Companion", "ViewPreDrawListener", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VisibilityTrackerImpl implements VisibilityTracker {
    private static final long CHECK_DELAY = 100;
    private final AtomicBoolean isCheckerScheduled;
    private final AtomicBoolean isStarted;
    private final AtomicBoolean isViewOnScreen;
    private final Object lock;
    private final TagLogger logger;
    private final Collection<Metric> metricList;
    private final ViewTreeObserver.OnPreDrawListener onPreDrawListener;
    private final CoroutineScope uiScope;
    private final VisibilityTrackerListener visibilityTrackerListener;
    private WeakReference<View> weakView;

    public static /* synthetic */ void getWeakView$annotations() {
    }

    public VisibilityTrackerImpl(VisibilityParams visibilityParams, VisibilityTrackerListener visibilityTrackerListener) {
        Intrinsics.checkNotNullParameter(visibilityParams, "visibilityParams");
        Intrinsics.checkNotNullParameter(visibilityTrackerListener, "visibilityTrackerListener");
        this.visibilityTrackerListener = visibilityTrackerListener;
        this.logger = new TagLogger("VisibilityTracker", null, 2, null);
        this.lock = new Object();
        this.onPreDrawListener = new ViewPreDrawListener();
        this.isStarted = new AtomicBoolean(false);
        this.isCheckerScheduled = new AtomicBoolean(false);
        this.isViewOnScreen = new AtomicBoolean(false);
        this.uiScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        ArrayList arrayList = new ArrayList();
        Float fValueOf = Float.valueOf(1.0f);
        arrayList.add(new ViewabilityGeometryMetric(true, fValueOf, fValueOf, fValueOf));
        if (!visibilityParams.getIsIgnoreWindowFocus()) {
            arrayList.add(new ViewabilityLifecycleMetric(CollectionsKt.listOf(ViewabilityLifecycleMetric.State.HAS_WINDOW_FOCUS)));
        }
        arrayList.add(new ViewabilityVisibilityMetric(ViewabilityVisibilityMetric.Scope.PARENT_VIEW, visibilityParams.getMinVisiblePercentage()));
        if (!visibilityParams.getIsIgnoreOverlap()) {
            arrayList.add(new ViewabilityOverlapMetric(ViewabilityOverlapMetric.Scope.VIEW_SIBLINGS, visibilityParams.getMinVisiblePercentage()));
        }
        this.metricList = arrayList;
    }

    public final WeakReference<View> getWeakView() {
        return this.weakView;
    }

    public final void setWeakView(WeakReference<View> weakReference) {
        this.weakView = weakReference;
    }

    @Override // io.bidmachine.util.visibilitytracking.VisibilityTracker
    public boolean isOnScreen() {
        return this.isViewOnScreen.get();
    }

    @Override // io.bidmachine.util.visibilitytracking.VisibilityTracker
    public void start(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.isStarted.compareAndSet(false, true)) {
            synchronized (this.lock) {
                LoggerInstance.d$default(this.logger, null, new Function0<String>() { // from class: io.bidmachine.util.visibilitytracking.VisibilityTrackerImpl$start$1$1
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
                ViewUtilsKt.addOnPreDrawListenerSafely(view, this.onPreDrawListener);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // io.bidmachine.util.visibilitytracking.VisibilityTracker
    public void stop() {
        synchronized (this.lock) {
            this.isStarted.set(false);
            final View view = getView();
            if (view != null) {
                LoggerInstance.d$default(this.logger, null, new Function0<String>() { // from class: io.bidmachine.util.visibilitytracking.VisibilityTrackerImpl$stop$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Stop tracking - " + view;
                    }
                }, 1, null);
                ViewUtilsKt.removeOnPreDrawListenerSafely(view, this.onPreDrawListener);
            }
            stopCheck();
            this.isCheckerScheduled.set(false);
            this.isViewOnScreen.set(false);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // io.bidmachine.util.visibilitytracking.VisibilityTracker
    public void destroy() {
        stop();
        WeakReference<View> weakReference = this.weakView;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.weakView = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getView() {
        WeakReference<View> weakReference = this.weakView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean check(View view) {
        Iterator<T> it = this.metricList.iterator();
        while (it.hasNext()) {
            try {
                VisibilityTrackerImpl visibilityTrackerImpl = this;
            } catch (Throwable unused) {
            }
            if (!((Metric) it.next()).check(view)) {
                return false;
            }
            Unit unit = Unit.INSTANCE;
        }
        return true;
    }

    private final void stopCheck() {
        JobKt__JobKt.cancelChildren$default(this.uiScope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processOnPreDraw() {
        View view = getView();
        if (view != null) {
            ViewUtilsKt.removeOnPreDrawListenerSafely(view, this.onPreDrawListener);
        }
        if (!this.isStarted.get() || this.isCheckerScheduled.compareAndSet(false, true)) {
            stopCheck();
            BuildersKt__Builders_commonKt.launch$default(this.uiScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.visibilitytracking.VisibilityTrackerImpl$processOnPreDraw$1, reason: invalid class name */
    /* JADX INFO: compiled from: VisibilityTrackerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.visibilitytracking.VisibilityTrackerImpl$processOnPreDraw$1", f = "VisibilityTrackerImpl.kt", i = {0}, l = {141}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = VisibilityTrackerImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:17:0x004d, B:19:0x0053, B:21:0x0059, B:23:0x005f, B:25:0x0066, B:24:0x0063), top: B:30:0x004d }] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:17:0x004d, B:19:0x0053, B:21:0x0059, B:23:0x005f, B:25:0x0066, B:24:0x0063), top: B:30:0x004d }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0048 -> B:16:0x004b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                if (!VisibilityTrackerImpl.this.isStarted.get()) {
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            VisibilityTrackerImpl visibilityTrackerImpl = VisibilityTrackerImpl.this;
            View view = visibilityTrackerImpl.getView();
            if (view == null) {
                if (visibilityTrackerImpl.check(view)) {
                    visibilityTrackerImpl.notifyViewOnScreen();
                } else {
                    visibilityTrackerImpl.notifyViewOutOfScreen();
                }
                Unit unit = Unit.INSTANCE;
                if (!VisibilityTrackerImpl.this.isStarted.get() && VisibilityTrackerImpl.this.isCheckerScheduled.get()) {
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (DelayKt.delay(100L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    VisibilityTrackerImpl visibilityTrackerImpl2 = VisibilityTrackerImpl.this;
                    View view2 = visibilityTrackerImpl2.getView();
                    if (view2 == null) {
                        visibilityTrackerImpl2.stop();
                        return Unit.INSTANCE;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyViewOnScreen() {
        if (this.isViewOnScreen.compareAndSet(false, true)) {
            this.visibilityTrackerListener.onViewOnScreen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyViewOutOfScreen() {
        if (this.isViewOnScreen.compareAndSet(true, false)) {
            this.visibilityTrackerListener.onViewOutOfScreen();
        }
    }

    /* JADX INFO: compiled from: VisibilityTrackerImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lio/bidmachine/util/visibilitytracking/VisibilityTrackerImpl$ViewPreDrawListener;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "(Lio/bidmachine/util/visibilitytracking/VisibilityTrackerImpl;)V", "onPreDraw", "", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private final class ViewPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        public ViewPreDrawListener() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            VisibilityTrackerImpl.this.processOnPreDraw();
            return true;
        }
    }
}
