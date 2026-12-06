package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Lifecycle;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.Q;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes14.dex */
public final class C extends FrameLayout {
    public static final a o = new a(null);
    public static final int p = 8;
    public static final CoroutineContext q = com.moloco.sdk.internal.scheduling.b.a().getMain();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f9614a;
    public final boolean b;
    public final Q c;
    public final b d;
    public Function1<? super Boolean, Unit> e;
    public Function1<? super Boolean, Unit> f;
    public Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i, Unit> g;
    public Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l, Unit> h;
    public String i;
    public long j;
    public boolean k;
    public boolean l;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CoroutineScope f9615n;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CoroutineContext a() {
            return C.q;
        }

        public a() {
        }
    }

    public interface b {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f a(Lifecycle lifecycle);
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerView$onAttachedToWindow$2", f = "VastVideoPlayer.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9616a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f b;
        public final /* synthetic */ C c;

        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C f9617a;
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f b;

            public a(C c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar) {
                this.f9617a = c;
                this.b = fVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.b bVar, Continuation<? super Unit> continuation) {
                Function1<Boolean, Unit> onIsPlaying = this.f9617a.getOnIsPlaying();
                if (onIsPlaying != null) {
                    onIsPlaying.invoke(Boxing.boxBoolean(bVar.e()));
                }
                Function1<Boolean, Unit> onIsVisible = this.f9617a.getOnIsVisible();
                if (onIsVisible != null) {
                    onIsVisible.invoke(Boxing.boxBoolean(bVar.f()));
                }
                View viewR = this.b.R();
                if (viewR != null) {
                    viewR.setKeepScreenOn(bVar.d());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar, C c, Continuation<? super c> continuation) {
            super(2, continuation);
            this.b = fVar;
            this.c = c;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9616a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.b> stateFlowIsPlaying = this.b.isPlaying();
                a aVar = new a(this.c, this.b);
                this.f9616a = 1;
                if (stateFlowIsPlaying.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerView$onAttachedToWindow$3", f = "VastVideoPlayer.kt", i = {}, l = {TypedValues.AttributesType.TYPE_PIVOT_TARGET}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9618a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f b;
        public final /* synthetic */ C c;

        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C f9619a;

            public a(C c) {
                this.f9619a = c;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar, Continuation<? super Unit> continuation) {
                Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i, Unit> onProgressChanged = this.f9619a.getOnProgressChanged();
                if (onProgressChanged != null) {
                    onProgressChanged.invoke(iVar);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar, C c, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = fVar;
            this.c = c;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9618a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i> stateFlowP = this.b.p();
                a aVar = new a(this.c);
                this.f9618a = 1;
                if (stateFlowP.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerView$onAttachedToWindow$4", f = "VastVideoPlayer.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9620a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f b;
        public final /* synthetic */ C c;

        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C f9621a;

            public a(C c) {
                this.f9621a = c;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l lVar, Continuation<? super Unit> continuation) {
                Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l, Unit> onError = this.f9621a.getOnError();
                if (onError != null) {
                    onError.invoke(lVar);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar, C c, Continuation<? super e> continuation) {
            super(2, continuation);
            this.b = fVar;
            this.c = c;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9620a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowFilterNotNull = FlowKt.filterNotNull(this.b.f());
                a aVar = new a(this.c);
                this.f9620a = 1;
                if (flowFilterNotNull.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerView$onAttachedToWindow$6", f = "VastVideoPlayer.kt", i = {0, 1}, l = {339, FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS}, m = "invokeSuspend", n = {"view", "view"}, s = {"L$0", "L$0"})
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9622a;
        public int b;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.c = fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View viewR;
            View view;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                viewR = this.c.R();
                if (viewR == null) {
                    return Unit.INSTANCE;
                }
                viewR.setVisibility(4);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar = this.c;
                this.f9622a = viewR;
                this.b = 1;
                if (fVar.a(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                view = (View) this.f9622a;
                ResultKt.throwOnFailure(obj);
                view.setVisibility(4);
                view.setVisibility(0);
                return Unit.INSTANCE;
            }
            View view2 = (View) this.f9622a;
            ResultKt.throwOnFailure(obj);
            viewR = view2;
            viewR.setVisibility(0);
            this.f9622a = viewR;
            this.b = 2;
            if (DelayKt.delay(50L, this) != coroutine_suspended) {
                view = viewR;
                view.setVisibility(4);
                view.setVisibility(0);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    public /* synthetic */ C(Context context, Lifecycle lifecycle, boolean z, Q q2, b bVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lifecycle, z, q2, (i & 16) != 0 ? new i(context, z, q2) : bVar);
    }

    public static /* synthetic */ void getVideoPlayer$moloco_sdk_release$annotations() {
    }

    public final Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l, Unit> getOnError() {
        return this.h;
    }

    public final Function1<Boolean, Unit> getOnIsPlaying() {
        return this.e;
    }

    public final Function1<Boolean, Unit> getOnIsVisible() {
        return this.f;
    }

    public final Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i, Unit> getOnProgressChanged() {
        return this.g;
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f getVideoPlayer$moloco_sdk_release() {
        return this.m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVarA = this.d.a(this.f9614a);
        this.m = fVarA;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(q));
        this.f9615n = CoroutineScope;
        View viewR = fVarA.R();
        if (viewR != null) {
            addView(viewR, new ViewGroup.LayoutParams(-1, -1));
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new c(fVarA, this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new d(fVarA, this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new e(fVarA, this, null), 3, null);
        String str = this.i;
        if (str != null) {
            fVarA.a(str);
        }
        fVarA.seekTo(this.j);
        if (this.k) {
            fVarA.play();
        } else {
            fVarA.pause();
        }
        fVarA.b(this.l);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new f(fVarA, null), 3, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CoroutineScope coroutineScope = this.f9615n;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.f9615n = null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar = this.m;
        if (fVar != null) {
            fVar.destroy();
        }
        this.m = null;
        removeAllViews();
        Function1<? super Boolean, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final void setMute(boolean z) {
        this.l = z;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar = this.m;
        if (fVar != null) {
            fVar.b(z);
        }
    }

    public final void setOnError(Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l, Unit> function1) {
        this.h = function1;
    }

    public final void setOnIsPlaying(Function1<? super Boolean, Unit> function1) {
        this.e = function1;
    }

    public final void setOnIsVisible(Function1<? super Boolean, Unit> function1) {
        this.f = function1;
    }

    public final void setOnProgressChanged(Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i, Unit> function1) {
        this.g = function1;
    }

    public final void setPlay(boolean z) {
        this.k = z;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar = this.m;
        if (fVar != null) {
            if (z) {
                fVar.play();
            } else {
                fVar.pause();
            }
        }
    }

    public final void setUri(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.i = uri;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar = this.m;
        if (fVar != null) {
            fVar.a(uri);
            fVar.seekTo(this.j);
            if (this.k) {
                fVar.play();
            } else {
                fVar.pause();
            }
            fVar.b(this.l);
        }
    }

    public final void a(long j) {
        this.j = j;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f fVar = this.m;
        if (fVar != null) {
            fVar.seekTo(j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Context context, Lifecycle lifecycle, boolean z, Q viewVisibilityTracker, b videoPlayerFactory) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(viewVisibilityTracker, "viewVisibilityTracker");
        Intrinsics.checkNotNullParameter(videoPlayerFactory, "videoPlayerFactory");
        this.f9614a = lifecycle;
        this.b = z;
        this.c = viewVisibilityTracker;
        this.d = videoPlayerFactory;
        this.k = true;
    }
}
