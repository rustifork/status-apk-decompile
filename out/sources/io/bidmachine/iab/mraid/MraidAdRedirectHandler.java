package io.bidmachine.iab.mraid;

import android.graphics.Point;
import android.graphics.PointF;
import android.view.MotionEvent;
import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.iab.utils.ClickAreaFactory;
import io.bidmachine.iab.utils.ClickPointGenerator;
import io.bidmachine.iab.utils.ClickPointGeneratorKt;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.model.ClickArea;
import io.bidmachine.rendering.model.ScriptConfig;
import io.bidmachine.util.SdkDispatchers;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 =2\u00020\u0001:\u0001=BI\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u001aJ#\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R\"\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u00108\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010404038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006>"}, d2 = {"Lio/bidmachine/iab/mraid/MraidAdRedirectHandler;", "", "Lkotlin/Function0;", "Lio/bidmachine/iab/mraid/MraidWebViewController;", "controllerProvider", "", "Lio/bidmachine/rendering/model/ScriptConfig;", "scriptConfigsProvider", "Ljava/lang/Runnable;", "onOpenProductLink", "Lkotlinx/coroutines/CoroutineDispatcher;", "mainDispatcher", "ioDispatcher", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/Runnable;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;)V", "controller", "", "width", "height", "Lio/bidmachine/rendering/model/ClickArea;", "clickArea", "", "a", "(Lio/bidmachine/iab/mraid/MraidWebViewController;IILio/bidmachine/rendering/model/ClickArea;)V", "Landroid/graphics/PointF;", "point", "(Landroid/graphics/PointF;IILio/bidmachine/iab/mraid/MraidWebViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Point;", "p", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Point;Lio/bidmachine/iab/mraid/MraidWebViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "()V", "Lio/bidmachine/iab/utils/ClickAreaFactory;", "clickAreaFactory", "handle", "(Lio/bidmachine/iab/utils/ClickAreaFactory;)V", "Lkotlin/jvm/functions/Function0;", "c", "Ljava/lang/Runnable;", "d", "Lkotlinx/coroutines/CoroutineDispatcher;", "e", "Lkotlinx/coroutines/CoroutineScope;", "f", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lio/bidmachine/iab/utils/ClickPointGenerator;", "g", "Lio/bidmachine/iab/utils/ClickPointGenerator;", "clickPointGenerator", "Ljava/util/concurrent/atomic/AtomicReference;", "Lio/bidmachine/iab/mraid/MraidAdRedirectHandler$Companion$a;", "kotlin.jvm.PlatformType", "h", "Ljava/util/concurrent/atomic/AtomicReference;", "state", "Lkotlinx/coroutines/Job;", "i", "Lkotlinx/coroutines/Job;", "currentJob", "Companion", "bidmachine-android-sdk_bb_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MraidAdRedirectHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function0 controllerProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 scriptConfigsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Runnable onOpenProductLink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineDispatcher mainDispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final CoroutineDispatcher ioDispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ClickPointGenerator clickPointGenerator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AtomicReference state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Job currentJob;

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10595a;
        final /* synthetic */ ClickArea c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ MraidWebViewController f;

        /* JADX INFO: renamed from: io.bidmachine.iab.mraid.MraidAdRedirectHandler$a$a, reason: collision with other inner class name */
        static final class C1800a extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ClickPointGenerator.Distribution f10596a;
            final /* synthetic */ PointF b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1800a(ClickPointGenerator.Distribution distribution, PointF pointF) {
                super(0);
                this.f10596a = distribution;
                this.b = pointF;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "SimulateClick: distribution=" + this.f10596a + ", normalized=(" + this.b.x + ", " + this.b.y + ')';
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ClickArea clickArea, int i, int i2, MraidWebViewController mraidWebViewController, Continuation continuation) {
            super(2, continuation);
            this.c = clickArea;
            this.d = i;
            this.e = i2;
            this.f = mraidWebViewController;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MraidAdRedirectHandler.this.new a(this.c, this.d, this.e, this.f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            a aVar;
            PointF pointFGenerate;
            MraidAdRedirectHandler mraidAdRedirectHandler;
            int i;
            int i2;
            MraidWebViewController mraidWebViewController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.f10595a;
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    aVar = this;
                }
            } catch (Exception unused) {
            }
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                aVar = this;
                MraidAdRedirectHandler.this.state.set(Companion.a.Idle);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            try {
                ClickPointGenerator.Distribution distribution = MraidClickKt.hasClcScript((List) MraidAdRedirectHandler.this.scriptConfigsProvider.invoke()) ? ClickPointGenerator.Distribution.Uniform.INSTANCE : ClickPointGenerator.Distribution.Legacy.INSTANCE;
                pointFGenerate = MraidAdRedirectHandler.this.clickPointGenerator.generate(this.c, distribution);
                MraidLog.d("MraidAdRedirectHandler", new C1800a(distribution, pointFGenerate));
                mraidAdRedirectHandler = MraidAdRedirectHandler.this;
                i = this.d;
                i2 = this.e;
                mraidWebViewController = this.f;
                this.f10595a = 1;
                aVar = this;
            } catch (Throwable th3) {
                th = th3;
                aVar = this;
            }
            try {
                if (mraidAdRedirectHandler.a(pointFGenerate, i, i2, mraidWebViewController, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception unused2) {
            } catch (Throwable th4) {
                th = th4;
                th = th;
                MraidAdRedirectHandler.this.state.set(Companion.a.Idle);
                throw th;
            }
            MraidAdRedirectHandler.this.state.set(Companion.a.Idle);
            return Unit.INSTANCE;
        }
    }

    static final class b extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10597a;
        int b;
        final /* synthetic */ PointF c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ MraidAdRedirectHandler f;
        final /* synthetic */ MraidWebViewController g;

        static final class a extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Point f10598a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Point point, int i, int i2) {
                super(0);
                this.f10598a = point;
                this.b = i;
                this.c = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "SimulateClick: absolute=(" + this.f10598a.x + ", " + this.f10598a.y + "), view=" + this.b + 'x' + this.c;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(PointF pointF, int i, int i2, MraidAdRedirectHandler mraidAdRedirectHandler, MraidWebViewController mraidWebViewController, Continuation continuation) {
            super(2, continuation);
            this.c = pointF;
            this.d = i;
            this.e = i2;
            this.f = mraidAdRedirectHandler;
            this.g = mraidWebViewController;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.c, this.d, this.e, this.f, this.g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(150, r10) != r0) goto L27;
         */
        /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Point point;
            MraidAdRedirectHandler mraidAdRedirectHandler;
            MraidWebViewController mraidWebViewController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Point pointRelativeToView = ClickPointGeneratorKt.relativeToView(this.c, this.d, this.e);
                MraidLog.d("MraidAdRedirectHandler", new a(pointRelativeToView, this.d, this.e));
                MraidAdRedirectHandler mraidAdRedirectHandler2 = this.f;
                MraidWebViewController mraidWebViewController2 = this.g;
                this.f10597a = pointRelativeToView;
                this.b = 1;
                if (mraidAdRedirectHandler2.a(pointRelativeToView, mraidWebViewController2, this) != coroutine_suspended) {
                    point = pointRelativeToView;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                point = (Point) this.f10597a;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    point = (Point) this.f10597a;
                    ResultKt.throwOnFailure(obj);
                    mraidAdRedirectHandler = this.f;
                    mraidWebViewController = this.g;
                    this.f10597a = null;
                    this.b = 3;
                    if (mraidAdRedirectHandler.b(point, mraidWebViewController, this) != coroutine_suspended) {
                        this.b = 4;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f.onOpenProductLink.run();
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                this.b = 4;
            }
            this.f10597a = point;
            this.b = 2;
            if (DelayKt.delay(150L, this) != coroutine_suspended) {
                mraidAdRedirectHandler = this.f;
                mraidWebViewController = this.g;
                this.f10597a = null;
                this.b = 3;
                if (mraidAdRedirectHandler.b(point, mraidWebViewController, this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
    }

    static final class c extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10599a;
        final /* synthetic */ MraidWebViewController b;
        final /* synthetic */ Point c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MraidWebViewController mraidWebViewController, Point point, Continuation continuation) {
            super(2, continuation);
            this.b = mraidWebViewController;
            this.c = point;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new c(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10599a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MraidWebView mraidWebView = this.b.getMraidWebView();
            Point point = this.c;
            Integer[] numArr = {Boxing.boxInt(0), Boxing.boxInt(1)};
            for (int i = 0; i < 2; i++) {
                MotionEvent motionEventObtainMotionEvent = Utils.obtainMotionEvent(numArr[i].intValue(), point);
                mraidWebView.dispatchTouchEvent(motionEventObtainMotionEvent);
                motionEventObtainMotionEvent.recycle();
            }
            return Unit.INSTANCE;
        }
    }

    static final class d extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10600a;
        final /* synthetic */ MraidWebViewController b;
        final /* synthetic */ Point c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(MraidWebViewController mraidWebViewController, Point point, Continuation continuation) {
            super(2, continuation);
            this.b = mraidWebViewController;
            this.c = point;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new d(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10600a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.b.applyClick(this.c);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MraidAdRedirectHandler(Function0<? extends MraidWebViewController> controllerProvider, Function0<? extends List<ScriptConfig>> scriptConfigsProvider, Runnable onOpenProductLink) {
        this(controllerProvider, scriptConfigsProvider, onOpenProductLink, null, null, 24, null);
        Intrinsics.checkNotNullParameter(controllerProvider, "controllerProvider");
        Intrinsics.checkNotNullParameter(scriptConfigsProvider, "scriptConfigsProvider");
        Intrinsics.checkNotNullParameter(onOpenProductLink, "onOpenProductLink");
    }

    private final void a(MraidWebViewController controller, int width, int height, ClickArea clickArea) {
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.m(this.state, Companion.a.Idle, Companion.a.Processing)) {
            this.currentJob = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, this.ioDispatcher, null, new a(clickArea, width, height, controller, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object b(Point point, MraidWebViewController mraidWebViewController, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new d(mraidWebViewController, point, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void complete() {
        Job job = this.currentJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.currentJob = null;
    }

    public final void handle(ClickAreaFactory clickAreaFactory) {
        Intrinsics.checkNotNullParameter(clickAreaFactory, "clickAreaFactory");
        MraidWebViewController mraidWebViewController = (MraidWebViewController) this.controllerProvider.invoke();
        a(mraidWebViewController, mraidWebViewController.getMraidWebView().getMeasuredWidth(), mraidWebViewController.getMraidWebView().getMeasuredHeight(), clickAreaFactory.build());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MraidAdRedirectHandler(Function0<? extends MraidWebViewController> controllerProvider, Function0<? extends List<ScriptConfig>> scriptConfigsProvider, Runnable onOpenProductLink, CoroutineDispatcher mainDispatcher) {
        this(controllerProvider, scriptConfigsProvider, onOpenProductLink, mainDispatcher, null, 16, null);
        Intrinsics.checkNotNullParameter(controllerProvider, "controllerProvider");
        Intrinsics.checkNotNullParameter(scriptConfigsProvider, "scriptConfigsProvider");
        Intrinsics.checkNotNullParameter(onOpenProductLink, "onOpenProductLink");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
    }

    public MraidAdRedirectHandler(Function0<? extends MraidWebViewController> controllerProvider, Function0<? extends List<ScriptConfig>> scriptConfigsProvider, Runnable onOpenProductLink, CoroutineDispatcher mainDispatcher, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(controllerProvider, "controllerProvider");
        Intrinsics.checkNotNullParameter(scriptConfigsProvider, "scriptConfigsProvider");
        Intrinsics.checkNotNullParameter(onOpenProductLink, "onOpenProductLink");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.controllerProvider = controllerProvider;
        this.scriptConfigsProvider = scriptConfigsProvider;
        this.onOpenProductLink = onOpenProductLink;
        this.mainDispatcher = mainDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(mainDispatcher));
        this.clickPointGenerator = new ClickPointGenerator();
        this.state = new AtomicReference(Companion.a.Idle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(PointF pointF, int i, int i2, MraidWebViewController mraidWebViewController, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.ioDispatcher, new b(pointF, i, i2, this, mraidWebViewController, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(Point point, MraidWebViewController mraidWebViewController, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new c(mraidWebViewController, point, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public /* synthetic */ MraidAdRedirectHandler(Function0 function0, Function0 function02, Runnable runnable, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function02, runnable, (i & 8) != 0 ? SdkDispatchers.INSTANCE.getDefault().getMain() : coroutineDispatcher, (i & 16) != 0 ? SdkDispatchers.INSTANCE.getDefault().getIo() : coroutineDispatcher2);
    }
}
