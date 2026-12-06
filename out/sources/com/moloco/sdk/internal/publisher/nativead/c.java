package com.moloco.sdk.internal.publisher.nativead;

import android.content.Context;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.login.LoginLogger;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.internal.ortb.model.D;
import com.moloco.sdk.internal.publisher.C5111a;
import com.moloco.sdk.internal.publisher.nativead.model.b;
import com.moloco.sdk.internal.publisher.p;
import com.moloco.sdk.internal.publisher.z;
import com.moloco.sdk.internal.scheduling.DispatcherProvider;
import com.moloco.sdk.internal.services.I;
import com.moloco.sdk.internal.t;
import com.moloco.sdk.internal.u;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: loaded from: classes14.dex */
public final class c {
    public static final a k = new a(null);
    public static final int l = 8;
    public static final String m = "NativeAdLoader";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8842a;
    public final String b;
    public final p c;
    public final com.moloco.sdk.internal.publisher.nativead.parser.a d;
    public final C5111a e;
    public final MetricsRecorder f;
    public final I g;
    public final AdFormatType h;
    public final TimerEvent i;
    public final DispatcherProvider j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b {
        public static final int d = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C5107e f8843a;
        public final com.moloco.sdk.internal.publisher.nativead.model.b b;
        public final com.moloco.sdk.internal.publisher.nativead.model.d c;

        public b(C5107e bid, com.moloco.sdk.internal.publisher.nativead.model.b ortbResponse, com.moloco.sdk.internal.publisher.nativead.model.d preparedAssets) {
            Intrinsics.checkNotNullParameter(bid, "bid");
            Intrinsics.checkNotNullParameter(ortbResponse, "ortbResponse");
            Intrinsics.checkNotNullParameter(preparedAssets, "preparedAssets");
            this.f8843a = bid;
            this.b = ortbResponse;
            this.c = preparedAssets;
        }

        public final C5107e a() {
            return this.f8843a;
        }

        public final com.moloco.sdk.internal.publisher.nativead.model.b b() {
            return this.b;
        }

        public final com.moloco.sdk.internal.publisher.nativead.model.d c() {
            return this.c;
        }

        public final C5107e d() {
            return this.f8843a;
        }

        public final com.moloco.sdk.internal.publisher.nativead.model.b e() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f8843a, bVar.f8843a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c);
        }

        public final com.moloco.sdk.internal.publisher.nativead.model.d f() {
            return this.c;
        }

        public int hashCode() {
            return (((this.f8843a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "LoadedNativeAd(bid=" + this.f8843a + ", ortbResponse=" + this.b + ", preparedAssets=" + this.c + ')';
        }

        public final b a(C5107e bid, com.moloco.sdk.internal.publisher.nativead.model.b ortbResponse, com.moloco.sdk.internal.publisher.nativead.model.d preparedAssets) {
            Intrinsics.checkNotNullParameter(bid, "bid");
            Intrinsics.checkNotNullParameter(ortbResponse, "ortbResponse");
            Intrinsics.checkNotNullParameter(preparedAssets, "preparedAssets");
            return new b(bid, ortbResponse, preparedAssets);
        }

        public static /* synthetic */ b a(b bVar, C5107e c5107e, com.moloco.sdk.internal.publisher.nativead.model.b bVar2, com.moloco.sdk.internal.publisher.nativead.model.d dVar, int i, Object obj) {
            if ((i & 1) != 0) {
                c5107e = bVar.f8843a;
            }
            if ((i & 2) != 0) {
                bVar2 = bVar.b;
            }
            if ((i & 4) != 0) {
                dVar = bVar.c;
            }
            return bVar.a(c5107e, bVar2, dVar);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.c$c, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0}, l = {242}, m = "fetchAssets-8Mi8wO0", n = {"this", "adType", "nativeAdPrepareTime"}, s = {"L$0", "L$1", "L$2"})
    public static final class C1517c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8844a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public C1517c(Continuation<? super C1517c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return c.this.a((com.moloco.sdk.internal.publisher.nativead.model.b) null, 0L, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$fireAdLoadFailedEventOnUiThread$2", f = "NativeAdLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8845a;
        public final /* synthetic */ z b;
        public final /* synthetic */ t c;
        public final /* synthetic */ D d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(z zVar, t tVar, D d, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = zVar;
            this.c = tVar;
            this.d = d;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f8845a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.b.a(this.c, this.d);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0, 1, 2}, l = {192, 205, LossReason.LOSS_REASON_CREATIVE_FILTERED_NOT_ALLOWED_IN_DEAL_VALUE}, m = "handleAssetsFetching-yxL6bBk", n = {"this", "sdkEvents", "adLoadTracker", "timeoutError", "error"}, s = {"L$0", "L$1", "L$2", "L$0", "L$0"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8846a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            Object objA = c.this.a((D) null, (com.moloco.sdk.internal.publisher.nativead.model.b) null, (z) null, 0L, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$handleAssetsFetching$result$1", f = "NativeAdLoader.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super x<com.moloco.sdk.internal.publisher.nativead.model.d, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8847a;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.model.b c;
        public final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.moloco.sdk.internal.publisher.nativead.model.b bVar, long j, Continuation<? super f> continuation) {
            super(2, continuation);
            this.c = bVar;
            this.d = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super x<com.moloco.sdk.internal.publisher.nativead.model.d, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new f(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8847a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            c cVar = c.this;
            com.moloco.sdk.internal.publisher.nativead.model.b bVar = this.c;
            long j = this.d;
            this.f8847a = 1;
            Object objA = cVar.a(bVar, j, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0, 1}, l = {143, 159}, m = "handleBidParsing-BWLJW6A", n = {"this", "acmLoadTimerEvent", "adLoadTracker", "it"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8848a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            Object objA = c.this.a((String) null, (TimerEvent) null, (z) null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0}, l = {175}, m = "handleOrtbParsing-BWLJW6A", n = {"result"}, s = {"L$0"})
    public static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8849a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            Object objA = c.this.a((String) null, (D) null, (z) null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {}, l = {99}, m = "load-BWLJW6A", n = {}, s = {})
    public static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f8850a;
        public int c;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f8850a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objB = c.this.b(null, null, null, this);
            return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Result.m15023boximpl(objB);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$load$2", f = "NativeAdLoader.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {111, 119, 126, 132}, m = "invokeSuspend", n = {"adLoadStartTimeMs", BidResponsed.KEY_BID_ID, "adLoadStartTimeMs", BidResponsed.KEY_BID_ID, "adLoadStartTimeMs", BidResponsed.KEY_BID_ID, "ortbResponse"}, s = {"J$0", "L$0", "J$0", "L$0", "J$0", "L$0", "L$1"})
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends b>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f8851a;
        public Object b;
        public Object c;
        public int d;
        public final /* synthetic */ TimerEvent f;
        public final /* synthetic */ String g;
        public final /* synthetic */ z h;

        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$load$2$1", f = "NativeAdLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f8852a;
            public final /* synthetic */ z b;
            public final /* synthetic */ c c;
            public final /* synthetic */ C5107e d;
            public final /* synthetic */ long e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(z zVar, c cVar, C5107e c5107e, long j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = zVar;
                this.c = cVar;
                this.d = c5107e;
                this.e = j;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, this.d, this.e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f8852a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.b.a(MolocoAdKt.createAdInfo(this.c.b, Boxing.boxFloat(this.d.getPrice()), this.d.getCrid()), this.e, this.d.getExt().getSdkEvents());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(TimerEvent timerEvent, String str, z zVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f = timerEvent;
            this.g = str;
            this.h = zVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<b>> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new j(this.f, this.g, this.h, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0157  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objA;
            long j;
            C5107e c5107e;
            long j2;
            Object objA2;
            long j3;
            Throwable thM15027exceptionOrNullimpl;
            Object objA3;
            com.moloco.sdk.internal.publisher.nativead.model.b bVar;
            Throwable thM15027exceptionOrNullimpl2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.d;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long jA = c.this.g.a();
                this.f.startTimer();
                c.this.f.recordTimerEvent(c.this.i);
                MetricsRecorder metricsRecorder = c.this.f;
                CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.k.c());
                String strC = com.moloco.sdk.internal.client_metrics_data.d.c.c();
                String lowerCase = c.this.h.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                metricsRecorder.recordCountEvent(countEvent.withTag(strC, lowerCase));
                c cVar = c.this;
                String str = this.g;
                TimerEvent timerEvent = this.f;
                z zVar = this.h;
                this.f8851a = jA;
                this.d = 1;
                objA = cVar.a(str, timerEvent, zVar, this);
                if (objA != coroutine_suspended) {
                    j = jA;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    j2 = this.f8851a;
                    c5107e = (C5107e) this.b;
                    ResultKt.throwOnFailure(obj);
                    c cVar2 = c.this;
                    String adm = c5107e.getAdm();
                    D sdkEvents = c5107e.getExt().getSdkEvents();
                    z zVar2 = this.h;
                    this.b = c5107e;
                    this.f8851a = j2;
                    this.d = 3;
                    objA2 = cVar2.a(adm, sdkEvents, zVar2, this);
                    if (objA2 != coroutine_suspended) {
                        j3 = j2;
                        thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA2);
                        if (thM15027exceptionOrNullimpl == null) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (com.moloco.sdk.internal.publisher.nativead.model.b) this.c;
                    c5107e = (C5107e) this.b;
                    ResultKt.throwOnFailure(obj);
                    objA3 = ((Result) obj).getValue();
                    thM15027exceptionOrNullimpl2 = Result.m15027exceptionOrNullimpl(objA3);
                    if (thM15027exceptionOrNullimpl2 != null) {
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m15023boximpl(Result.m15024constructorimpl(new b(c5107e, bVar, (com.moloco.sdk.internal.publisher.nativead.model.d) objA3)));
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m15023boximpl(Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl2)));
                }
                long j4 = this.f8851a;
                c5107e = (C5107e) this.b;
                ResultKt.throwOnFailure(obj);
                objA2 = ((Result) obj).getValue();
                j3 = j4;
                thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA2);
                if (thM15027exceptionOrNullimpl == null) {
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m15023boximpl(Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl)));
                }
                com.moloco.sdk.internal.publisher.nativead.model.b bVar2 = (com.moloco.sdk.internal.publisher.nativead.model.b) objA2;
                c cVar3 = c.this;
                D sdkEvents2 = c5107e.getExt().getSdkEvents();
                z zVar3 = this.h;
                this.b = c5107e;
                this.c = bVar2;
                this.d = 4;
                objA3 = cVar3.a(sdkEvents2, bVar2, zVar3, j3, this);
                if (objA3 != coroutine_suspended) {
                    bVar = bVar2;
                    thM15027exceptionOrNullimpl2 = Result.m15027exceptionOrNullimpl(objA3);
                    if (thM15027exceptionOrNullimpl2 != null) {
                    }
                }
                return coroutine_suspended;
            }
            long j5 = this.f8851a;
            ResultKt.throwOnFailure(obj);
            objA = ((Result) obj).getValue();
            j = j5;
            Throwable thM15027exceptionOrNullimpl3 = Result.m15027exceptionOrNullimpl(objA);
            if (thM15027exceptionOrNullimpl3 != null) {
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m15023boximpl(Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl3)));
            }
            C5107e c5107e2 = (C5107e) objA;
            CoroutineContext main = c.this.j.getMain();
            a aVar = new a(this.h, c.this, c5107e2, j, null);
            this.b = c5107e2;
            this.f8851a = j;
            this.d = 2;
            if (BuildersKt.withContext(main, aVar, this) != coroutine_suspended) {
                c5107e = c5107e2;
                j2 = j;
                c cVar22 = c.this;
                String adm2 = c5107e.getAdm();
                D sdkEvents3 = c5107e.getExt().getSdkEvents();
                z zVar22 = this.h;
                this.b = c5107e;
                this.f8851a = j2;
                this.d = 3;
                objA2 = cVar22.a(adm2, sdkEvents3, zVar22, this);
                if (objA2 != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {}, l = {289}, m = "prepareAssets-8Mi8wO0", n = {}, s = {})
    public static final class k extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f8853a;
        public int c;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f8853a = obj;
            this.c |= Integer.MIN_VALUE;
            return c.this.a((List<? extends b.a>) null, 0L, this);
        }
    }

    public c(Context context, String adUnitId, p bidLoader, com.moloco.sdk.internal.publisher.nativead.parser.a ortbResponseParser, C5111a createLoadTimeoutManager, MetricsRecorder metricsRecorder, I timeProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bidLoader, "bidLoader");
        Intrinsics.checkNotNullParameter(ortbResponseParser, "ortbResponseParser");
        Intrinsics.checkNotNullParameter(createLoadTimeoutManager, "createLoadTimeoutManager");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.f8842a = context;
        this.b = adUnitId;
        this.c = bidLoader;
        this.d = ortbResponseParser;
        this.e = createLoadTimeoutManager;
        this.f = metricsRecorder;
        this.g = timeProvider;
        AdFormatType adFormatType = AdFormatType.NATIVE;
        this.h = adFormatType;
        TimerEvent timerEventStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.q.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.c.c();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.i = timerEventStartTimerEvent.withTag(strC, lowerCase);
        this.j = com.moloco.sdk.internal.scheduling.b.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, TimerEvent timerEvent, z zVar, Continuation<? super Result<b>> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.c = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        }
        Object objWithContext = iVar.f8850a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineContext coroutineContext = this.j.getDefault();
            j jVar = new j(timerEvent, str, zVar, null);
            iVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineContext, jVar, iVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, TimerEvent timerEvent, z zVar, Continuation<? super Result<C5107e>> continuation) {
        g gVar;
        c cVar;
        x xVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.f = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object objA = gVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.f;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            p pVar = this.c;
            String str2 = this.b;
            gVar.f8848a = this;
            gVar.b = timerEvent;
            gVar.c = zVar;
            gVar.f = 1;
            objA = pVar.a(str2, str, gVar);
            if (objA != coroutine_suspended) {
                cVar = this;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xVar = (x) gVar.f8848a;
            ResultKt.throwOnFailure(objA);
            Result.Companion companion = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(new Exception(((t) ((x.a) xVar).a()).toString())));
        }
        zVar = (z) gVar.c;
        timerEvent = (TimerEvent) gVar.b;
        cVar = (c) gVar.f8848a;
        ResultKt.throwOnFailure(objA);
        x xVar2 = (x) objA;
        if (xVar2 instanceof x.a) {
            MetricsRecorder metricsRecorder = cVar.f;
            TimerEvent timerEventWithTag = timerEvent.withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.b;
            String strC = dVar.c();
            MolocoAdError.ErrorType errorType = MolocoAdError.ErrorType.AD_BID_PARSE_ERROR;
            TimerEvent timerEventWithTag2 = timerEventWithTag.withTag(strC, String.valueOf(errorType.getErrorCode()));
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.c;
            String strC2 = dVar2.c();
            String strName = cVar.h.name();
            Locale locale = Locale.ROOT;
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            metricsRecorder.recordTimerEvent(timerEventWithTag2.withTag(strC2, lowerCase));
            MetricsRecorder metricsRecorder2 = cVar.f;
            CountEvent countEventWithTag = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.m.c()).withTag(dVar.c(), String.valueOf(errorType.getErrorCode()));
            String strC3 = dVar2.c();
            String lowerCase2 = cVar.h.name().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            metricsRecorder2.recordCountEvent(countEventWithTag.withTag(strC3, lowerCase2));
            t tVar = (t) ((x.a) xVar2).a();
            gVar.f8848a = xVar2;
            gVar.b = null;
            gVar.c = null;
            gVar.f = 2;
            if (cVar.a(zVar, tVar, (D) null, gVar) != coroutine_suspended) {
                xVar = xVar2;
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(new Exception(((t) ((x.a) xVar).a()).toString())));
            }
            return coroutine_suspended;
        }
        if (!(xVar2 instanceof x.b)) {
            throw new NoWhenBranchMatchedException();
        }
        Result.Companion companion3 = Result.INSTANCE;
        return Result.m15024constructorimpl(((x.b) xVar2).a());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, D d2, z zVar, Continuation<? super Result<com.moloco.sdk.internal.publisher.nativead.model.b>> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.e = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.e;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = hVar.f8849a;
            ResultKt.throwOnFailure(obj);
            return obj2;
        }
        ResultKt.throwOnFailure(obj);
        Object objA = this.d.a(str);
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA);
        if (thM15027exceptionOrNullimpl != null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, m, "handleOrtbParsing", thM15027exceptionOrNullimpl, false, 8, null);
            t tVarA = u.a(this.b, MolocoAdError.ErrorType.AD_LOAD_FAILED, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.f9187a, null, 8, null);
            hVar.f8849a = objA;
            hVar.b = objA;
            hVar.e = 1;
            if (a(zVar, tVarA, d2, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(D d2, com.moloco.sdk.internal.publisher.nativead.model.b bVar, z zVar, long j2, Continuation<? super Result<com.moloco.sdk.internal.publisher.nativead.model.d>> continuation) {
        e eVar;
        D d3;
        z zVar2;
        c cVar;
        t tVar;
        t tVar2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.f = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        e eVar2 = eVar;
        Object objM16548withTimeoutOrNullKLykuaI = eVar2.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar2.f;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
            long jA = this.e.a();
            MolocoLogger.info$default(MolocoLogger.INSTANCE, m, "Native ad load startTimestampMs=" + j2 + ", remainingTimeoutMs=" + Duration.m16402getInWholeMillisecondsimpl(jA), null, false, 12, null);
            f fVar = new f(bVar, jA, null);
            eVar2.f8846a = this;
            d3 = d2;
            eVar2.b = d3;
            zVar2 = zVar;
            eVar2.c = zVar2;
            eVar2.f = 1;
            objM16548withTimeoutOrNullKLykuaI = TimeoutKt.m16548withTimeoutOrNullKLykuaI(jA, fVar, eVar2);
            if (objM16548withTimeoutOrNullKLykuaI != coroutine_suspended) {
                cVar = this;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                tVar2 = (t) eVar2.f8846a;
                ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
                Result.Companion companion = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(new Exception(tVar2.toString())));
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = (t) eVar2.f8846a;
            ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(new Exception(tVar.toString())));
        }
        z zVar3 = (z) eVar2.c;
        D d4 = (D) eVar2.b;
        cVar = (c) eVar2.f8846a;
        ResultKt.throwOnFailure(objM16548withTimeoutOrNullKLykuaI);
        zVar2 = zVar3;
        d3 = d4;
        x xVar = (x) objM16548withTimeoutOrNullKLykuaI;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, m, "Handling native ad load result: " + xVar, null, false, 12, null);
        if (xVar == null) {
            MolocoLogger.warn$default(molocoLogger, m, "Native ad load timeout", null, false, 12, null);
            t tVarA = u.a(cVar.b, MolocoAdError.ErrorType.AD_LOAD_TIMEOUT_ERROR, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.d, null, 8, null);
            eVar2.f8846a = tVarA;
            eVar2.b = null;
            eVar2.c = null;
            eVar2.f = 2;
            if (cVar.a(zVar2, tVarA, d3, eVar2) != coroutine_suspended) {
                tVar2 = tVarA;
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(new Exception(tVar2.toString())));
            }
        } else if (xVar instanceof x.a) {
            t tVarA2 = u.a(cVar.b, MolocoAdError.ErrorType.AD_LOAD_FAILED, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((x.a) xVar).a(), null, 8, null);
            eVar2.f8846a = tVarA2;
            eVar2.b = null;
            eVar2.c = null;
            eVar2.f = 3;
            if (cVar.a(zVar2, tVarA2, d3, eVar2) != coroutine_suspended) {
                tVar = tVarA2;
                Result.Companion companion22 = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(new Exception(tVar.toString())));
            }
        } else {
            if (xVar instanceof x.b) {
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m15024constructorimpl(((x.b) xVar).a());
            }
            throw new NoWhenBranchMatchedException();
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(com.moloco.sdk.internal.publisher.nativead.model.b bVar, long j2, Continuation<? super x<com.moloco.sdk.internal.publisher.nativead.model.d, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c>> continuation) {
        C1517c c1517c;
        c cVar;
        String str;
        TimerEvent timerEvent;
        if (continuation instanceof C1517c) {
            c1517c = (C1517c) continuation;
            int i2 = c1517c.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1517c.f = i2 - Integer.MIN_VALUE;
            } else {
                c1517c = new C1517c(continuation);
            }
        }
        Object obj = c1517c.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c1517c.f;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            long duration = DurationKt.toDuration(RangesKt.coerceAtLeast(Duration.m16402getInWholeMillisecondsimpl(j2) - (this.g.a() - this.g.a()), 0L), DurationUnit.MILLISECONDS);
            List<b.a> listA = bVar.a();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listA) {
                if (obj2 instanceof b.a.d) {
                    arrayList.add(obj2);
                }
            }
            String str2 = !arrayList.isEmpty() ? "video" : "image";
            TimerEvent timerEventStartTimerEvent = this.f.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.k.c());
            MetricsRecorder metricsRecorder = this.f;
            CountEvent countEvent = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.f8642n.c());
            String strC = com.moloco.sdk.internal.client_metrics_data.d.c.c();
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            metricsRecorder.recordCountEvent(countEvent.withTag(strC, lowerCase));
            List<b.a> listA2 = bVar.a();
            c1517c.f8844a = this;
            c1517c.b = str2;
            c1517c.c = timerEventStartTimerEvent;
            c1517c.f = 1;
            Object objA = a(listA2, duration, c1517c);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            cVar = this;
            str = str2;
            obj = objA;
            timerEvent = timerEventStartTimerEvent;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            timerEvent = (TimerEvent) c1517c.c;
            str = (String) c1517c.b;
            cVar = (c) c1517c.f8844a;
            ResultKt.throwOnFailure(obj);
        }
        x xVar = (x) obj;
        if (xVar instanceof x.a) {
            x.a aVar = (x.a) xVar;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, m, "NativeAd load failed: " + ((com.moloco.sdk.internal.publisher.nativead.parser.b) aVar.a()).b(), null, false, 12, null);
            MetricsRecorder metricsRecorder2 = cVar.f;
            CountEvent countEvent2 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.o.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.d;
            CountEvent countEventWithTag = countEvent2.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.c;
            String strC2 = dVar2.c();
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            CountEvent countEventWithTag2 = countEventWithTag.withTag(strC2, lowerCase2);
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.b;
            metricsRecorder2.recordCountEvent(countEventWithTag2.withTag(dVar3.c(), ((com.moloco.sdk.internal.publisher.nativead.parser.b) aVar.a()).b().a()).withTag("asset_id", String.valueOf(((com.moloco.sdk.internal.publisher.nativead.parser.b) aVar.a()).a())));
            MetricsRecorder metricsRecorder3 = cVar.f;
            TimerEvent timerEventWithTag = timerEvent.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            String strC3 = dVar2.c();
            String lowerCase3 = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            metricsRecorder3.recordTimerEvent(timerEventWithTag.withTag(strC3, lowerCase3).withTag(dVar3.c(), ((com.moloco.sdk.internal.publisher.nativead.parser.b) aVar.a()).b().a()).withTag("asset_id", String.valueOf(((com.moloco.sdk.internal.publisher.nativead.parser.b) aVar.a()).a())));
            return new x.a(((com.moloco.sdk.internal.publisher.nativead.parser.b) aVar.a()).b());
        }
        if (xVar instanceof x.b) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, m, "NativeAd load successfully parsed and loaded all assets", null, false, 12, null);
            MetricsRecorder metricsRecorder4 = cVar.f;
            CountEvent countEvent3 = new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.o.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.d;
            CountEvent countEventWithTag3 = countEvent3.withTag(dVar4.c(), "success");
            com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.c;
            String strC4 = dVar5.c();
            Locale locale2 = Locale.ROOT;
            String lowerCase4 = str.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            metricsRecorder4.recordCountEvent(countEventWithTag3.withTag(strC4, lowerCase4));
            MetricsRecorder metricsRecorder5 = cVar.f;
            TimerEvent timerEventWithTag2 = timerEvent.withTag(dVar4.c(), "success");
            String strC5 = dVar5.c();
            String lowerCase5 = str.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            metricsRecorder5.recordTimerEvent(timerEventWithTag2.withTag(strC5, lowerCase5));
            return new x.b(((x.b) xVar).a());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List<? extends b.a> list, long j2, Continuation<? super x<com.moloco.sdk.internal.publisher.nativead.model.d, com.moloco.sdk.internal.publisher.nativead.parser.b>> continuation) {
        k kVar;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.c = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        }
        Object objA = kVar.f8853a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            Context context = this.f8842a;
            kVar.c = 1;
            objA = com.moloco.sdk.internal.publisher.nativead.parser.c.a(context, list, j2, kVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        x xVar = (x) objA;
        if (xVar instanceof x.b) {
            return new x.b(((x.b) xVar).a());
        }
        if (xVar instanceof x.a) {
            x.a aVar = (x.a) xVar;
            MolocoLogger.error$default(MolocoLogger.INSTANCE, m, "NativeAd prepareAssets failed", (Throwable) aVar.a(), false, 8, null);
            return new x.a(aVar.a());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Object a(z zVar, t tVar, D d2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.j.getMain(), new d(zVar, tVar, d2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
