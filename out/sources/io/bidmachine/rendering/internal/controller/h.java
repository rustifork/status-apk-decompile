package io.bidmachine.rendering.internal.controller;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.appevents.AppEventsConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.iab.utils.ClickAreaFactory;
import io.bidmachine.iab.vast.tags.VastTagName;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.Repository;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.BrokenCreativeDetectorParams;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.model.MethodParams;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.NetworkRequest;
import io.bidmachine.rendering.utils.NetworkRequestBuilder;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.rendering.utils.VisibilityChanger;
import io.bidmachine.util.ProcessUrlResult;
import io.bidmachine.util.SystemComponent;
import io.bidmachine.util.Tag;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.taskmanager.TaskManager;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements io.bidmachine.rendering.internal.controller.e {
    public static final d u = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10966a;
    private final Tag b;
    private final io.bidmachine.rendering.internal.state.c c;
    private final io.bidmachine.rendering.internal.controller.f d;
    private final io.bidmachine.rendering.internal.animation.b e;
    private final Context f;
    private final Lazy g;
    private final Lazy h;
    private io.bidmachine.rendering.internal.controller.g i;
    private final io.bidmachine.rendering.internal.event.f j;
    private final io.bidmachine.rendering.internal.detector.brokencreative.b k;
    private final Lazy l;
    private final Lazy m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final TaskManager f10967n;
    private final Map o;
    private final List p;
    private final List q;
    private final List r;
    private final Lazy s;
    private final AtomicBoolean t;

    private abstract class b implements io.bidmachine.rendering.internal.adform.c {
        public b() {
        }

        @Override // io.bidmachine.rendering.internal.adform.c
        public void a(io.bidmachine.rendering.internal.adform.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            io.bidmachine.rendering.internal.k.b(h.this.b, "AdsElement (" + adForm + ") - onAdFormShown", new Object[0]);
        }

        @Override // io.bidmachine.rendering.internal.adform.c
        public void b(io.bidmachine.rendering.internal.adform.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            io.bidmachine.rendering.internal.k.b(h.this.b, "AdsElement (" + adForm + ") - onAdFormLoaded", new Object[0]);
            h.this.o.remove(adForm);
        }

        @Override // io.bidmachine.rendering.internal.adform.c
        public void c(io.bidmachine.rendering.internal.adform.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            io.bidmachine.rendering.internal.k.a(h.this.b, "AdsElement (" + adForm + ") - onAdFormFailToLoad - " + error, new Object[0]);
            h.this.o.remove(adForm);
        }

        @Override // io.bidmachine.rendering.internal.adform.c
        public void a(io.bidmachine.rendering.internal.adform.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            io.bidmachine.rendering.internal.k.a(h.this.b, "AdsElement (" + adForm + ") - onAdFormFailToShow - " + error, new Object[0]);
        }

        @Override // io.bidmachine.rendering.internal.adform.c
        public void b(io.bidmachine.rendering.internal.adform.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            io.bidmachine.rendering.internal.k.a(h.this.b, "AdsElement (" + adForm + ") - onAdFormExpired - " + error, new Object[0]);
        }
    }

    private final class c implements io.bidmachine.rendering.internal.detector.brokencreative.b {
        public c() {
        }

        @Override // io.bidmachine.rendering.internal.detector.brokencreative.b
        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            Intrinsics.checkNotNullParameter(brokenCreativeEvent, "brokenCreativeEvent");
            h.this.a(brokenCreativeEvent);
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    private final class f implements io.bidmachine.rendering.internal.event.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10970a;
        final /* synthetic */ h b;

        public static final class a implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f10971a;

            public a(Object obj) {
                this.f10971a = obj;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                ((io.bidmachine.rendering.internal.e) this.f10971a).a();
            }
        }

        public static final class b implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f10972a;

            public b(Object obj) {
                this.f10972a = obj;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                ((io.bidmachine.rendering.internal.e) this.f10972a).a();
            }
        }

        public static final class c implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f10973a;

            public c(Object obj) {
                this.f10973a = obj;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                ((io.bidmachine.rendering.internal.e) this.f10973a).a();
            }
        }

        public static final class d implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f10974a;

            public d(Object obj) {
                this.f10974a = obj;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                ((io.bidmachine.rendering.internal.e) this.f10974a).a();
            }
        }

        public static final class e extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10975a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ h g;
            final /* synthetic */ Integer h;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f10976a;
                final /* synthetic */ h b;
                final /* synthetic */ Integer c;

                public a(Object obj, h hVar, Integer num) {
                    this.f10976a = obj;
                    this.b = hVar;
                    this.c = num;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    VisibilityChanger visibilityChanger = (VisibilityChanger) this.f10976a;
                    this.b.a(visibilityChanger, false, this.c != null, (Runnable) new C1815f(visibilityChanger));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, h hVar2, Integer num) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = hVar2;
                this.h = num;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new e(this.b, this.c, this.d, this.e, this.f, continuation, this.g, this.h);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10975a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g, this.h));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$f, reason: collision with other inner class name */
        static final class C1815f implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ VisibilityChanger f10977a;

            C1815f(VisibilityChanger visibilityChanger) {
                this.f10977a = visibilityChanger;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                this.f10977a.setVisibility(false);
            }
        }

        public static final class g extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10978a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ boolean g;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f10979a;
                final /* synthetic */ boolean b;

                public a(Object obj, boolean z) {
                    this.f10979a = obj;
                    this.b = z;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((VisibilityChanger) this.f10979a).lockVisibility(this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, boolean z) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = z;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new g(this.b, this.c, this.d, this.e, this.f, continuation, this.g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10978a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$h, reason: collision with other inner class name */
        public static final class C1816h extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10980a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ Integer g;

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$h$a */
            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f10981a;
                final /* synthetic */ Integer b;

                public a(Object obj, Integer num) {
                    this.f10981a = obj;
                    this.b = num;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.m) this.f10981a).b(this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1816h(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, Integer num) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = num;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C1816h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C1816h(this.b, this.c, this.d, this.e, this.f, continuation, this.g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10980a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return Unit.INSTANCE;
            }
        }

        public static final class i implements io.bidmachine.rendering.internal.i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f10982a;
            final /* synthetic */ String b;

            public static final class a extends SuspendLambda implements Function2 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f10983a;
                final /* synthetic */ h b;
                final /* synthetic */ String c;
                final /* synthetic */ String d;
                final /* synthetic */ Class e;
                final /* synthetic */ String f;
                final /* synthetic */ ProcessUrlResult g;

                /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$i$a$a, reason: collision with other inner class name */
                public static final class C1817a implements io.bidmachine.rendering.internal.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ Object f10984a;
                    final /* synthetic */ ProcessUrlResult b;

                    public C1817a(Object obj, ProcessUrlResult processUrlResult) {
                        this.f10984a = obj;
                        this.b = processUrlResult;
                    }

                    @Override // io.bidmachine.util.SafeRunnable
                    public final void onRun() {
                        ((io.bidmachine.rendering.internal.u) this.f10984a).a(this.b.getSystemComponent());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, ProcessUrlResult processUrlResult) {
                    super(2, continuation);
                    this.b = hVar;
                    this.c = str;
                    this.d = str2;
                    this.e = cls;
                    this.f = str3;
                    this.g = processUrlResult;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new a(this.b, this.c, this.d, this.e, this.f, continuation, this.g);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f10983a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Object objB = this.b.b(this.c);
                    if (objB == null) {
                        this.b.a(this.d, this.c);
                    } else if (!this.e.isInstance(objB)) {
                        this.b.a(this.d, this.c, this.f);
                    } else if (this.e.isInstance(objB)) {
                        UiUtils.onUiThread(new C1817a(objB, this.g));
                    }
                    return Unit.INSTANCE;
                }
            }

            i(h hVar, String str) {
                this.f10982a = hVar;
                this.b = str;
            }

            @Override // io.bidmachine.util.SafeExecutable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onExecute(ProcessUrlResult input) {
                Intrinsics.checkNotNullParameter(input, "input");
                if (input.getIsSuccess()) {
                    h hVar = this.f10982a;
                    BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new a(hVar, this.b, "onClickResolved", io.bidmachine.rendering.internal.u.class, "TargetObject", null, input), 2, null);
                }
                io.bidmachine.rendering.internal.controller.g gVarN = this.f10982a.n();
                if (gVarN != null) {
                    gVarN.f();
                }
            }
        }

        public static final class j extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10985a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ long g;
            final /* synthetic */ long h;
            final /* synthetic */ float i;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f10986a;
                final /* synthetic */ long b;
                final /* synthetic */ long c;
                final /* synthetic */ float d;

                public a(Object obj, long j, long j2, float f) {
                    this.f10986a = obj;
                    this.b = j;
                    this.c = j2;
                    this.d = f;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.o) this.f10986a).a(this.b, this.c, this.d);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, long j, long j2, float f) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = j;
                this.h = j2;
                this.i = f;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new j(this.b, this.c, this.d, this.e, this.f, continuation, this.g, this.h, this.i);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10985a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g, this.h, this.i));
                }
                return Unit.INSTANCE;
            }
        }

        public static final class k extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10987a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f10988a;

                public a(Object obj) {
                    this.f10988a = obj;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.p) this.f10988a).j();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(h hVar, String str, String str2, Class cls, String str3, Continuation continuation) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new k(this.b, this.c, this.d, this.e, this.f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10987a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return Unit.INSTANCE;
            }
        }

        public static final class l extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10989a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ long g;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f10990a;
                final /* synthetic */ long b;

                public a(Object obj, long j) {
                    this.f10990a = obj;
                    this.b = j;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.r) this.f10990a).a(this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, long j) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = j;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new l(this.b, this.c, this.d, this.e, this.f, continuation, this.g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10989a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return Unit.INSTANCE;
            }
        }

        public static final class m extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10991a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ h g;
            final /* synthetic */ Integer h;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f10992a;
                final /* synthetic */ h b;
                final /* synthetic */ Integer c;

                public a(Object obj, h hVar, Integer num) {
                    this.f10992a = obj;
                    this.b = hVar;
                    this.c = num;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    VisibilityChanger visibilityChanger = (VisibilityChanger) this.f10992a;
                    this.b.a(visibilityChanger, true, this.c != null, (Runnable) new n(visibilityChanger));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, h hVar2, Integer num) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = hVar2;
                this.h = num;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new m(this.b, this.c, this.d, this.e, this.f, continuation, this.g, this.h);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10991a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g, this.h));
                }
                return Unit.INSTANCE;
            }
        }

        static final class n implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ VisibilityChanger f10993a;

            n(VisibilityChanger visibilityChanger) {
                this.f10993a = visibilityChanger;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                this.f10993a.setVisibility(true);
            }
        }

        public static final class o extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f10994a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ ClickAreaFactory g;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f10995a;
                final /* synthetic */ ClickAreaFactory b;

                public a(Object obj, ClickAreaFactory clickAreaFactory) {
                    this.f10995a = obj;
                    this.b = clickAreaFactory;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.b) this.f10995a).a(this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, ClickAreaFactory clickAreaFactory) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = clickAreaFactory;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new o(this.b, this.c, this.d, this.e, this.f, continuation, this.g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f10994a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return Unit.INSTANCE;
            }
        }

        public static final class p implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f10996a;

            public p(Object obj) {
                this.f10996a = obj;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                ((io.bidmachine.rendering.internal.s) this.f10996a).d();
            }
        }

        public static final class q implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f10997a;

            public q(Object obj) {
                this.f10997a = obj;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                ((io.bidmachine.rendering.internal.s) this.f10997a).d();
            }
        }

        public static final class r implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f10998a;

            public r(Object obj) {
                this.f10998a = obj;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                ((io.bidmachine.rendering.internal.s) this.f10998a).d();
            }
        }

        public static final class s implements io.bidmachine.rendering.internal.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f10999a;

            public s(Object obj) {
                this.f10999a = obj;
            }

            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                ((io.bidmachine.rendering.internal.s) this.f10999a).d();
            }
        }

        public static final class t extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11000a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ String g;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f11001a;
                final /* synthetic */ String b;

                public a(Object obj, String str) {
                    this.f11001a = obj;
                    this.b = str;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.t) this.f11001a).a(this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, String str4) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = str4;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((t) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new t(this.b, this.c, this.d, this.e, this.f, continuation, this.g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11000a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return Unit.INSTANCE;
            }
        }

        public static final class u extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11002a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f11003a;

                public a(Object obj) {
                    this.f11003a = obj;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((VisibilityChanger) this.f11003a).unlockVisibility();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public u(h hVar, String str, String str2, Class cls, String str3, Continuation continuation) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((u) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new u(this.b, this.c, this.d, this.e, this.f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11002a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return Unit.INSTANCE;
            }
        }

        public static final class v extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11004a;
            final /* synthetic */ h b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ Class e;
            final /* synthetic */ String f;
            final /* synthetic */ Integer g;

            public static final class a implements io.bidmachine.rendering.internal.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f11005a;
                final /* synthetic */ Integer b;

                public a(Object obj, Integer num) {
                    this.f11005a = obj;
                    this.b = num;
                }

                @Override // io.bidmachine.util.SafeRunnable
                public final void onRun() {
                    ((io.bidmachine.rendering.internal.m) this.f11005a).a(this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public v(h hVar, String str, String str2, Class cls, String str3, Continuation continuation, Integer num) {
                super(2, continuation);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = num;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((v) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new v(this.b, this.c, this.d, this.e, this.f, continuation, this.g);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11004a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return Unit.INSTANCE;
            }
        }

        public f(h hVar, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.b = hVar;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.f10970a = applicationContext;
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a() {
            h hVar = this.b;
            for (io.bidmachine.rendering.internal.b bVar : hVar.j()) {
                if (io.bidmachine.rendering.internal.e.class.isInstance(bVar)) {
                    UiUtils.onUiThread(new a(bVar));
                }
            }
            for (io.bidmachine.rendering.internal.b bVar2 : hVar.k()) {
                if (io.bidmachine.rendering.internal.e.class.isInstance(bVar2)) {
                    UiUtils.onUiThread(new b(bVar2));
                }
            }
            for (io.bidmachine.rendering.internal.l lVar : hVar.m()) {
                if (io.bidmachine.rendering.internal.e.class.isInstance(lVar)) {
                    UiUtils.onUiThread(new c(lVar));
                }
            }
            io.bidmachine.rendering.internal.u uVarL = hVar.l();
            if (io.bidmachine.rendering.internal.e.class.isInstance(uVarL)) {
                UiUtils.onUiThread(new d(uVarL));
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void b(String sourceName, String url) {
            Intrinsics.checkNotNullParameter(sourceName, "sourceName");
            Intrinsics.checkNotNullParameter(url, "url");
            d(sourceName, url);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void c(String sourceName, String url) {
            Intrinsics.checkNotNullParameter(sourceName, "sourceName");
            Intrinsics.checkNotNullParameter(url, "url");
            d(sourceName, url);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void d(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            new NetworkRequest.Builder(url, NetworkRequest.Method.Get).setUserAgent(Rendering.getUserAgent()).send();
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void b(String targetElementName) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new k(hVar, targetElementName, "repeat", io.bidmachine.rendering.internal.p.class, "Repeatable", null), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void c(String targetElementName, Integer num) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new C1816h(hVar, targetElementName, CampaignEx.JSON_NATIVE_VIDEO_MUTE, io.bidmachine.rendering.internal.m.class, "Mutable", null, num), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void b(String targetElementName, Integer num) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new m(hVar, targetElementName, "show", VisibilityChanger.class, "VisibilityChanger", null, hVar, num), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void c(String targetElementName) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new u(hVar, targetElementName, "unlockVisibility", VisibilityChanger.class, "VisibilityChanger", null), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void d() {
            h hVar = this.b;
            for (io.bidmachine.rendering.internal.b bVar : hVar.j()) {
                if (io.bidmachine.rendering.internal.s.class.isInstance(bVar)) {
                    UiUtils.onUiThread(new p(bVar));
                }
            }
            for (io.bidmachine.rendering.internal.b bVar2 : hVar.k()) {
                if (io.bidmachine.rendering.internal.s.class.isInstance(bVar2)) {
                    UiUtils.onUiThread(new q(bVar2));
                }
            }
            for (io.bidmachine.rendering.internal.l lVar : hVar.m()) {
                if (io.bidmachine.rendering.internal.s.class.isInstance(lVar)) {
                    UiUtils.onUiThread(new r(lVar));
                }
            }
            io.bidmachine.rendering.internal.u uVarL = hVar.l();
            if (io.bidmachine.rendering.internal.s.class.isInstance(uVarL)) {
                UiUtils.onUiThread(new s(uVarL));
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void b() {
            io.bidmachine.rendering.internal.controller.g gVarN = this.b.n();
            if (gVarN != null) {
                gVarN.b();
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void c() {
            io.bidmachine.rendering.internal.controller.g gVarN = this.b.n();
            if (gVarN != null) {
                gVarN.c();
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, Integer num) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new e(hVar, targetElementName, "hide", VisibilityChanger.class, "VisibilityChanger", null, hVar, num), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, long j2, long j3, float f) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new j(hVar, targetElementName, "progress", io.bidmachine.rendering.internal.o.class, VastTagName.PROGRESS, null, j2, j3, f), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void d(String targetElementName, Integer num) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new v(hVar, targetElementName, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, io.bidmachine.rendering.internal.m.class, "Mutable", null, num), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, long j2) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new l(hVar, targetElementName, "schedule", io.bidmachine.rendering.internal.r.class, AppEventsConstants.EVENT_NAME_SCHEDULE, null, j2), 2, null);
        }

        private final void d(String str, String str2) {
            io.bidmachine.rendering.internal.controller.g gVarN = this.b.n();
            if (gVarN != null) {
                gVarN.e();
            }
            UrlHandler.openUrl(this.f10970a, str2, new i(this.b, str));
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, String str) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new t(hVar, targetElementName, "start", io.bidmachine.rendering.internal.t.class, "Startable", null, str), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, boolean z) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new g(hVar, targetElementName, "lockVisibility", VisibilityChanger.class, "VisibilityChanger", null, z), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String targetElementName, ClickAreaFactory clickAreaFactory) {
            Intrinsics.checkNotNullParameter(targetElementName, "targetElementName");
            Intrinsics.checkNotNullParameter(clickAreaFactory, "clickAreaFactory");
            h hVar = this.b;
            BuildersKt__Builders_commonKt.launch$default(hVar.i(hVar), hVar.h(hVar).b(), null, new o(hVar, targetElementName, "simulateClick", io.bidmachine.rendering.internal.b.class, "AdElement", null, clickAreaFactory), 2, null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(PrivacySheetParams privacySheetParams) {
            Intrinsics.checkNotNullParameter(privacySheetParams, "privacySheetParams");
            io.bidmachine.rendering.internal.controller.g gVarN = this.b.n();
            if (gVarN != null) {
                gVarN.a(privacySheetParams);
            }
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String stateGroups) {
            Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
            this.b.p().a(stateGroups);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.bidmachine.rendering.internal.event.f
        public void a(String sourceName, EventType eventType, String str, List eventTaskParamsList, String url, Function1 callback) {
            Function1 function1;
            Intrinsics.checkNotNullParameter(sourceName, "sourceName");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(eventTaskParamsList, "eventTaskParamsList");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(callback, "callback");
            NetworkRequestBuilder networkRequestBuilder = Rendering.getNetworkRequestBuilder();
            if (networkRequestBuilder != 0) {
                function1 = callback;
                io.bidmachine.util.network.NetworkRequest<?> networkRequestCreateRequestPermissionRequest = networkRequestBuilder.createRequestPermissionRequest(sourceName, eventType, str, eventTaskParamsList, url, function1);
                if (networkRequestCreateRequestPermissionRequest != null) {
                    io.bidmachine.util.network.NetworkRequest.send$default(networkRequestCreateRequestPermissionRequest, null, 1, null);
                    return;
                }
            } else {
                function1 = callback;
            }
            io.bidmachine.rendering.internal.k.a(this.b.b, "Can't request PermissionRequest. NetworkRequestBuilder is null", new Object[0]);
            function1.invoke(null);
        }

        @Override // io.bidmachine.rendering.internal.event.f
        public void a(SystemComponent systemComponent) {
            io.bidmachine.rendering.internal.controller.g gVarN = this.b.n();
            if (gVarN != null) {
                gVarN.a(systemComponent);
            }
        }
    }

    private final class g extends io.bidmachine.rendering.internal.u {
        final /* synthetic */ h c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(h hVar, io.bidmachine.rendering.internal.event.b eventCallback) {
            super(eventCallback);
            Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
            this.c = hVar;
        }

        @Override // io.bidmachine.rendering.internal.u, io.bidmachine.rendering.internal.m
        public void a(Integer num) {
            n().a(num);
        }

        @Override // io.bidmachine.rendering.internal.u, io.bidmachine.rendering.internal.m
        public void b(Integer num) {
            n().b(num);
        }

        @Override // io.bidmachine.rendering.internal.u, io.bidmachine.rendering.internal.s
        public void d() {
            io.bidmachine.rendering.internal.controller.g gVarN = this.c.n();
            if (gVarN != null) {
                gVarN.d();
            }
        }

        @Override // io.bidmachine.rendering.internal.u
        public String o() {
            return n().g();
        }

        @Override // io.bidmachine.rendering.internal.u, io.bidmachine.rendering.internal.e
        public void a() {
            io.bidmachine.rendering.internal.controller.g gVarN = this.c.n();
            if (gVarN != null) {
                gVarN.a();
            }
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$h, reason: collision with other inner class name */
    static final class C1818h extends Lambda implements Function0 {
        C1818h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.adform.b invoke() {
            Context applicationContext = h.this.f;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return new io.bidmachine.rendering.internal.adform.b(applicationContext, h.this.o());
        }
    }

    static final class i extends Lambda implements Function0 {
        final /* synthetic */ AdPhaseParams b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(AdPhaseParams adPhaseParams) {
            super(0);
            this.b = adPhaseParams;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.c invoke() {
            Object obj = h.this.f10966a;
            Context applicationContext = h.this.f;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return new io.bidmachine.rendering.internal.c(obj, applicationContext, h.this.o(), this.b);
        }
    }

    static final class j extends Lambda implements Function0 {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            ViewGroup viewGroupC = h.this.e().c();
            if (viewGroupC != null) {
                return Integer.valueOf(viewGroupC.getId());
            }
            return null;
        }
    }

    static final class k extends Lambda implements Function0 {
        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            h hVar = h.this;
            return new g(hVar, hVar.a("system"));
        }
    }

    static final class l extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11010a;

        l(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return h.this.new l(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11010a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (h.this.q()) {
                h.this.r();
                h.this.s();
            }
            return Unit.INSTANCE;
        }
    }

    public static final class m implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11011a;

        public m(Object obj) {
            this.f11011a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.b) this.f11011a).m();
        }
    }

    public static final class n implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11012a;

        public n(Object obj) {
            this.f11012a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.b) this.f11012a).m();
        }
    }

    public static final class o implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11013a;

        public o(Object obj) {
            this.f11013a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.b) this.f11013a).m();
        }
    }

    public static final class p implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11014a;

        public p(Object obj) {
            this.f11014a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.b) this.f11014a).m();
        }
    }

    public static final class q implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11015a;

        public q(Object obj) {
            this.f11015a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.r) this.f11015a).pause();
        }
    }

    public static final class r implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11016a;

        public r(Object obj) {
            this.f11016a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.r) this.f11016a).pause();
        }
    }

    public static final class s implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11017a;

        public s(Object obj) {
            this.f11017a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.r) this.f11017a).pause();
        }
    }

    public static final class t implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11018a;

        public t(Object obj) {
            this.f11018a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.r) this.f11018a).pause();
        }
    }

    public static final class u implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11019a;

        public u(Object obj) {
            this.f11019a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.r) this.f11019a).k();
        }
    }

    public static final class v implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11020a;

        public v(Object obj) {
            this.f11020a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.r) this.f11020a).k();
        }
    }

    public static final class w implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11021a;

        public w(Object obj) {
            this.f11021a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.r) this.f11021a).k();
        }
    }

    public static final class x implements io.bidmachine.rendering.internal.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f11022a;

        public x(Object obj) {
            this.f11022a = obj;
        }

        @Override // io.bidmachine.util.SafeRunnable
        public final void onRun() {
            ((io.bidmachine.rendering.internal.r) this.f11022a).k();
        }
    }

    static final class y extends Lambda implements Function0 {

        static final class a extends Lambda implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f11024a = new a();

            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MediaFileCacheManager invoke() {
                Function0<MediaFileCacheManager> mediaFileCacheManagerProvider = Rendering.getMediaFileCacheManagerProvider();
                if (mediaFileCacheManagerProvider != null) {
                    return mediaFileCacheManagerProvider.invoke();
                }
                return null;
            }
        }

        y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.repository.a invoke() {
            a aVar = a.f11024a;
            h hVar = h.this;
            CoroutineScope coroutineScopeI = hVar.i(hVar);
            h hVar2 = h.this;
            return new io.bidmachine.rendering.internal.repository.a(aVar, coroutineScopeI, hVar2.h(hVar2));
        }
    }

    static final class z extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdPhaseParams f11025a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(AdPhaseParams adPhaseParams) {
            super(0);
            this.f11025a = adPhaseParams;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.groups.a invoke() {
            return new io.bidmachine.rendering.internal.groups.a(this.f11025a.getStateGroups());
        }
    }

    public h(Context context, AdPhaseParams adPhaseParams, Object assetsHolder, Tag tag, io.bidmachine.rendering.internal.state.c adState, io.bidmachine.rendering.internal.controller.f adPhaseControllerListener, io.bidmachine.rendering.internal.animation.b adAnimationController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adPhaseParams, "adPhaseParams");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(adState, "adState");
        Intrinsics.checkNotNullParameter(adPhaseControllerListener, "adPhaseControllerListener");
        Intrinsics.checkNotNullParameter(adAnimationController, "adAnimationController");
        this.f10966a = assetsHolder;
        this.b = tag;
        this.c = adState;
        this.d = adPhaseControllerListener;
        this.e = adAnimationController;
        this.f = context.getApplicationContext();
        this.g = LazyKt.lazy(new y());
        this.h = LazyKt.lazy(new i(adPhaseParams));
        this.j = new f(this, context);
        this.k = new c();
        this.l = LazyKt.lazy(new z(adPhaseParams));
        this.m = LazyKt.lazy(new k());
        this.f10967n = new CoroutineTaskManager(i(this).getCoroutineContext().plus(h(this).c()));
        this.o = new ConcurrentHashMap();
        this.p = new CopyOnWriteArrayList();
        this.q = new CopyOnWriteArrayList();
        this.r = new CopyOnWriteArrayList();
        this.s = LazyKt.lazy(new C1818h());
        this.t = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.rendering.internal.u l() {
        return (io.bidmachine.rendering.internal.u) this.m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Repository o() {
        return (Repository) this.g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.rendering.internal.groups.b p() {
        return (io.bidmachine.rendering.internal.groups.b) this.l.getValue();
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public void destroy() {
        io.bidmachine.rendering.internal.k.b(this.b, "AdPhase - destroy", new Object[0]);
        g();
        a(this.p);
        a(this.q);
        h();
        b(this.r);
        a(this, l(), (List) null, 2, (Object) null);
        a((io.bidmachine.rendering.internal.controller.g) null);
        this.c.destroy();
    }

    public final void h() {
        io.bidmachine.rendering.internal.k.b(this.b, "Destroy AdPhase", new Object[0]);
        this.e.a(e());
        final io.bidmachine.rendering.internal.c cVarE = e();
        UiUtils.onUiThread(new io.bidmachine.rendering.internal.j() { // from class: io.bidmachine.rendering.internal.controller.h$$ExternalSyntheticLambda2
            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                cVarE.a();
            }
        });
    }

    public final io.bidmachine.rendering.internal.adform.b i() {
        return (io.bidmachine.rendering.internal.adform.b) this.s.getValue();
    }

    public final List j() {
        return this.p;
    }

    public final List k() {
        return this.q;
    }

    public final List m() {
        return this.r;
    }

    public io.bidmachine.rendering.internal.controller.g n() {
        return this.i;
    }

    public final boolean q() {
        List<AdElementParams> adsList = e().b().getAdsList();
        if (adsList.isEmpty()) {
            a(new Error("AdPhase does not contain any ads part"));
            return false;
        }
        if (a()) {
            t();
            return false;
        }
        if (!this.c.b()) {
            return false;
        }
        this.p.addAll(a(adsList, new a()));
        if (!this.p.isEmpty()) {
            return true;
        }
        a(new Error("No supported ads found for the given parameters"));
        return false;
    }

    public final void r() {
        this.q.addAll(a(e().b().getControlsList(), new e()));
    }

    public final void s() {
        List<MethodParams> methodParamsList = e().b().getMethodParamsList();
        List list = this.r;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(methodParamsList, 10));
        for (MethodParams methodParams : methodParamsList) {
            arrayList.add(new io.bidmachine.rendering.internal.l(methodParams, a(methodParams.getName())));
        }
        list.addAll(arrayList);
    }

    public final void t() {
        if (this.c.a(true)) {
            this.d.a(this);
        }
    }

    public String toString() {
        return this.b.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope i(h hVar) {
        return hVar.c.r();
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public void c() {
        io.bidmachine.rendering.internal.k.b(this.b, "AdPhase - performShow", new Object[0]);
        for (io.bidmachine.rendering.internal.b bVar : j()) {
            if (io.bidmachine.rendering.internal.r.class.isInstance(bVar)) {
                UiUtils.onUiThread(new u(bVar));
            }
        }
        for (io.bidmachine.rendering.internal.b bVar2 : k()) {
            if (io.bidmachine.rendering.internal.r.class.isInstance(bVar2)) {
                UiUtils.onUiThread(new v(bVar2));
            }
        }
        for (io.bidmachine.rendering.internal.l lVar : m()) {
            if (io.bidmachine.rendering.internal.r.class.isInstance(lVar)) {
                UiUtils.onUiThread(new w(lVar));
            }
        }
        io.bidmachine.rendering.internal.u uVarL = l();
        if (io.bidmachine.rendering.internal.r.class.isInstance(uVarL)) {
            UiUtils.onUiThread(new x(uVarL));
        }
        if (this.c.h()) {
            d(false);
        }
        this.c.o();
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public void d() {
        io.bidmachine.rendering.internal.k.b(this.b, "AdPhase - onCollapsed", new Object[0]);
        l().n().i();
        for (io.bidmachine.rendering.internal.b bVar : j()) {
            if (io.bidmachine.rendering.internal.b.class.isInstance(bVar)) {
                UiUtils.onUiThread(new m(bVar));
            }
        }
        for (io.bidmachine.rendering.internal.b bVar2 : k()) {
            if (io.bidmachine.rendering.internal.b.class.isInstance(bVar2)) {
                UiUtils.onUiThread(new n(bVar2));
            }
        }
        for (io.bidmachine.rendering.internal.l lVar : m()) {
            if (io.bidmachine.rendering.internal.b.class.isInstance(lVar)) {
                UiUtils.onUiThread(new o(lVar));
            }
        }
        io.bidmachine.rendering.internal.u uVarL = l();
        if (io.bidmachine.rendering.internal.b.class.isInstance(uVarL)) {
            UiUtils.onUiThread(new p(uVarL));
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public io.bidmachine.rendering.internal.c e() {
        return (io.bidmachine.rendering.internal.c) this.h.getValue();
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public void f() {
        io.bidmachine.rendering.internal.k.b(this.b, "AdPhase - onExpanded", new Object[0]);
        l().n().f();
    }

    public final void g() {
        io.bidmachine.rendering.internal.k.b(this.b, "Cancel loading AdElements", new Object[0]);
        Iterator it = this.o.entrySet().iterator();
        while (it.hasNext()) {
            this.f10967n.cancel((Runnable) ((Map.Entry) it.next()).getValue());
        }
        this.o.clear();
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public void b() {
        io.bidmachine.rendering.internal.k.b(this.b, "AdPhase - load", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(i(this), h(this).c(), null, new l(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.rendering.internal.f h(h hVar) {
        return hVar.c.q();
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public void b(boolean z2) {
        io.bidmachine.rendering.internal.k.b(this.b, "AdPhase - performHide, isFinishing: " + z2, new Object[0]);
        for (io.bidmachine.rendering.internal.b bVar : j()) {
            if (io.bidmachine.rendering.internal.r.class.isInstance(bVar)) {
                UiUtils.onUiThread(new q(bVar));
            }
        }
        for (io.bidmachine.rendering.internal.b bVar2 : k()) {
            if (io.bidmachine.rendering.internal.r.class.isInstance(bVar2)) {
                UiUtils.onUiThread(new r(bVar2));
            }
        }
        for (io.bidmachine.rendering.internal.l lVar : m()) {
            if (io.bidmachine.rendering.internal.r.class.isInstance(lVar)) {
                UiUtils.onUiThread(new s(lVar));
            }
        }
        io.bidmachine.rendering.internal.u uVarL = l();
        if (io.bidmachine.rendering.internal.r.class.isInstance(uVarL)) {
            UiUtils.onUiThread(new t(uVarL));
        }
        c(z2);
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public boolean a() {
        return this.c.a();
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public void a(io.bidmachine.rendering.internal.controller.g gVar) {
        this.i = gVar;
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public boolean a(ViewGroup rootContainer, ViewGroup container) {
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(container, "container");
        return e().a(rootContainer, container, this.p, this.q);
    }

    private final class e extends b {
        public e() {
            super();
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, io.bidmachine.rendering.internal.adform.c
        public void b(io.bidmachine.rendering.internal.adform.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            super.b(adForm);
            if (!h.this.a(adForm, true)) {
                c(adForm, new Error("Failed to setup ad element (" + adForm + ')'));
            }
            if (h.this.o.isEmpty()) {
                h.this.t();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, io.bidmachine.rendering.internal.adform.c
        public void c(io.bidmachine.rendering.internal.adform.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            super.c(adForm, error);
            h hVar = h.this;
            hVar.a((io.bidmachine.rendering.internal.b) adForm, hVar.k());
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, io.bidmachine.rendering.internal.adform.c
        public void b(io.bidmachine.rendering.internal.adform.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            super.b(adForm, error);
            h hVar = h.this;
            hVar.a((io.bidmachine.rendering.internal.b) adForm, hVar.k());
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.e
    public void a(boolean z2) {
        boolean z3 = false;
        boolean z4 = z2 && this.c.f();
        if (!z2 && this.c.k()) {
            z3 = true;
        }
        if (z4) {
            io.bidmachine.rendering.internal.k.b(this.b, "AdPhase - onShown (isViewability - %s)", Boolean.valueOf(z2));
            d(true);
        }
        if (z4) {
            l().n().e();
        }
        if (z3) {
            l().n().n();
        }
    }

    private final class a extends b {
        public a() {
            super();
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, io.bidmachine.rendering.internal.adform.c
        public void a(io.bidmachine.rendering.internal.adform.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            super.a(adForm);
            h.this.e().a(adForm);
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, io.bidmachine.rendering.internal.adform.c
        public void b(io.bidmachine.rendering.internal.adform.a adForm) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            super.b(adForm);
            if (!h.a(h.this, adForm, false, 2, (Object) null)) {
                c(adForm, new Error("Failed to setup ad element (" + adForm + ')'));
            } else if (h.this.o.isEmpty()) {
                h.this.t();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, io.bidmachine.rendering.internal.adform.c
        public void c(io.bidmachine.rendering.internal.adform.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            super.c(adForm, error);
            h.this.a(error);
            h.this.e().a(adForm);
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b, io.bidmachine.rendering.internal.adform.c
        public void b(io.bidmachine.rendering.internal.adform.a adForm, Error error) {
            Intrinsics.checkNotNullParameter(adForm, "adForm");
            Intrinsics.checkNotNullParameter(error, "error");
            super.b(adForm, error);
            h.this.a(error);
            h.this.e().a(adForm);
        }
    }

    public final io.bidmachine.rendering.internal.event.b a(String sourceName) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        return new io.bidmachine.rendering.internal.event.c(sourceName, new io.bidmachine.rendering.internal.groups.c(p()), new io.bidmachine.rendering.internal.animation.c(this.e, new j()), new io.bidmachine.rendering.internal.event.a(this.j, sourceName), i(this), h(this), e().b().getEventTypeMap(sourceName));
    }

    public final void d(boolean z2) {
        if (this.t.compareAndSet(false, true)) {
            b(this.p, z2);
            b(this.q, z2);
        }
    }

    private final io.bidmachine.rendering.internal.detector.brokencreative.a a(AdElementParams adElementParams) {
        BrokenCreativeDetectorParams brokenCreativeDetectorParams = adElementParams.getBrokenCreativeDetectorParams();
        if (brokenCreativeDetectorParams != null) {
            return new io.bidmachine.rendering.internal.detector.brokencreative.a(e().b().getSequence(), adElementParams.getName(), brokenCreativeDetectorParams, this.k);
        }
        return null;
    }

    public final void b(List adElements, boolean z2) {
        Intrinsics.checkNotNullParameter(adElements, "adElements");
        io.bidmachine.rendering.internal.k.b(this.b, "Show AdElements, animated: " + z2, new Object[0]);
        Iterator it = adElements.iterator();
        while (it.hasNext()) {
            b((io.bidmachine.rendering.internal.b) it.next(), z2);
        }
    }

    public final void c(boolean z2) {
        if (this.t.compareAndSet(true, false)) {
            a(this.p, z2);
            a(this.q, z2);
        }
    }

    public final io.bidmachine.rendering.internal.adform.a a(AdElementParams elementParams, io.bidmachine.rendering.internal.adform.c adFormListener) {
        Intrinsics.checkNotNullParameter(elementParams, "elementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        io.bidmachine.rendering.internal.k.b(this.b, "Create AdElement - " + elementParams.getName(), new Object[0]);
        return i().a(this.f10966a, elementParams, adFormListener, a(elementParams.getName()), a(elementParams));
    }

    public final void a(io.bidmachine.rendering.internal.adform.a adForm, io.bidmachine.rendering.internal.adform.c adFormListener) {
        Intrinsics.checkNotNullParameter(adForm, "adForm");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        io.bidmachine.rendering.internal.k.b(this.b, "Load AdElement - " + adForm.g().getName(), new Object[0]);
        io.bidmachine.rendering.internal.controller.d dVar = new io.bidmachine.rendering.internal.controller.d(adForm);
        this.o.put(adForm, dVar);
        try {
            this.f10967n.execute(dVar);
        } catch (Throwable th) {
            adFormListener.c(adForm, Error.INSTANCE.create(th));
        }
    }

    public static /* synthetic */ boolean a(h hVar, io.bidmachine.rendering.internal.adform.a aVar, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return hVar.a(aVar, z2);
    }

    public final boolean a(io.bidmachine.rendering.internal.adform.a item, boolean z2) {
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zB = item.B();
        if (zB) {
            this.e.a(item, z2, AnimationEventType.Appear);
        }
        return zB;
    }

    public final void a(List adElements, boolean z2) {
        Intrinsics.checkNotNullParameter(adElements, "adElements");
        io.bidmachine.rendering.internal.k.b(this.b, "Hide AdElements, animated: " + z2, new Object[0]);
        Iterator it = adElements.iterator();
        while (it.hasNext()) {
            a((io.bidmachine.rendering.internal.b) it.next(), z2);
        }
    }

    public final void a(final io.bidmachine.rendering.internal.b adElement, boolean z2) {
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        io.bidmachine.rendering.internal.k.b(this.b, "Hide AdElement - " + adElement.g().getName() + ", animated: " + z2, new Object[0]);
        io.bidmachine.rendering.internal.j jVar = new io.bidmachine.rendering.internal.j() { // from class: io.bidmachine.rendering.internal.controller.h$$ExternalSyntheticLambda1
            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                h.a(adElement);
            }
        };
        if (z2) {
            io.bidmachine.rendering.internal.animation.b.a(this.e, adElement, AnimationEventType.Disappear, false, null, jVar, 12, null);
        } else {
            jVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(io.bidmachine.rendering.internal.b adElement) {
        Intrinsics.checkNotNullParameter(adElement, "$adElement");
        adElement.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(VisibilityChanger visibilityChanger, boolean z2, boolean z3, Runnable runnable) {
        if ((visibilityChanger instanceof io.bidmachine.rendering.internal.b) && this.c.c() && !this.c.j()) {
            this.e.b((io.bidmachine.rendering.internal.b) visibilityChanger, z2 ? AnimationEventType.Appear : AnimationEventType.Disappear, z3, z2 ? runnable : null, z2 ? null : runnable);
        } else {
            runnable.run();
        }
    }

    public final void b(final io.bidmachine.rendering.internal.b adElement, boolean z2) {
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        io.bidmachine.rendering.internal.k.b(this.b, "Show AdElement - " + adElement.g().getName() + ", animated: " + z2, new Object[0]);
        io.bidmachine.rendering.internal.j jVar = new io.bidmachine.rendering.internal.j() { // from class: io.bidmachine.rendering.internal.controller.h$$ExternalSyntheticLambda0
            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                h.b(adElement);
            }
        };
        if (z2) {
            io.bidmachine.rendering.internal.animation.b.a(this.e, adElement, AnimationEventType.Appear, false, jVar, null, 20, null);
        } else {
            jVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(io.bidmachine.rendering.internal.b adElement) {
        Intrinsics.checkNotNullParameter(adElement, "$adElement");
        adElement.c();
    }

    public final void a(final io.bidmachine.rendering.internal.b item, List list) {
        Intrinsics.checkNotNullParameter(item, "item");
        io.bidmachine.rendering.internal.k.b(this.b, "Destroy AdElement - " + item.g().getName(), new Object[0]);
        this.e.a(item);
        if (list != null) {
            list.remove(item);
        }
        UiUtils.onUiThread(new io.bidmachine.rendering.internal.j() { // from class: io.bidmachine.rendering.internal.controller.h$$ExternalSyntheticLambda4
            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                item.destroy();
            }
        });
    }

    public final void b(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        io.bidmachine.rendering.internal.k.b(this.b, "Destroy TargetObjects", new Object[0]);
        Iterator it = items.iterator();
        while (it.hasNext()) {
            a((io.bidmachine.rendering.internal.u) it.next(), items);
        }
        items.clear();
    }

    public final void a(List item) {
        Intrinsics.checkNotNullParameter(item, "item");
        io.bidmachine.rendering.internal.k.b(this.b, "Destroy AdElements", new Object[0]);
        Iterator it = item.iterator();
        while (it.hasNext()) {
            a((io.bidmachine.rendering.internal.b) it.next(), item);
        }
        item.clear();
    }

    public final Object b(String name) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(name, "name");
        if (StringsKt.isBlank(name)) {
            return null;
        }
        Iterator it = this.p.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt.equals(((io.bidmachine.rendering.internal.b) next).g().getName(), name, true)) {
                break;
            }
        }
        Object next3 = (io.bidmachine.rendering.internal.b) next;
        if (next3 == null) {
            Iterator it2 = this.q.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (StringsKt.equals(((io.bidmachine.rendering.internal.b) next2).g().getName(), name, true)) {
                    break;
                }
            }
            next3 = (io.bidmachine.rendering.internal.b) next2;
            if (next3 == null) {
                Iterator it3 = this.r.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    if (StringsKt.equals(((io.bidmachine.rendering.internal.l) next3).p().getName(), name, true)) {
                        break;
                    }
                }
            }
        }
        if (next3 != null) {
            return next3;
        }
        if (Intrinsics.areEqual(l().o(), name)) {
            return l();
        }
        return null;
    }

    public static /* synthetic */ void a(h hVar, io.bidmachine.rendering.internal.u uVar, List list, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list = null;
        }
        hVar.a(uVar, list);
    }

    public final void a(final io.bidmachine.rendering.internal.u item, List list) {
        Intrinsics.checkNotNullParameter(item, "item");
        io.bidmachine.rendering.internal.k.b(this.b, "Destroy TargetObject - " + item.o(), new Object[0]);
        if (list != null) {
            TypeIntrinsics.asMutableCollection(list).remove(item);
        }
        UiUtils.onUiThread(new io.bidmachine.rendering.internal.j() { // from class: io.bidmachine.rendering.internal.controller.h$$ExternalSyntheticLambda3
            @Override // io.bidmachine.util.SafeRunnable
            public final void onRun() {
                item.destroy();
            }
        });
    }

    public final void a(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.c.a(false)) {
            this.d.a(this, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(BrokenCreativeEvent brokenCreativeEvent) {
        io.bidmachine.rendering.internal.controller.g gVarN;
        if (this.c.j() || (gVarN = n()) == null) {
            return;
        }
        gVarN.a(brokenCreativeEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        io.bidmachine.rendering.internal.k.a(this.b, "EventTask - " + str + ", target object (" + str2 + ") not found", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3) {
        io.bidmachine.rendering.internal.k.a(this.b, "EventTask - " + str + ", target object (" + str2 + ") not " + str3, new Object[0]);
    }

    public final List a(List elementsParams, io.bidmachine.rendering.internal.adform.c adFormListener) {
        Intrinsics.checkNotNullParameter(elementsParams, "elementsParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elementsParams, 10));
        Iterator it = elementsParams.iterator();
        while (it.hasNext()) {
            arrayList.add(a((AdElementParams) it.next(), adFormListener));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a((io.bidmachine.rendering.internal.adform.a) it2.next(), adFormListener);
        }
        return arrayList;
    }
}
