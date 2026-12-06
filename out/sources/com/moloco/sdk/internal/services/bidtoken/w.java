package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.I;
import com.moloco.sdk.internal.x;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class w implements v {
    public static final a e = new a(null);
    public static final int f = 8;
    public static final String g = "ServerBidTokenCache";
    public static final long h = 15;
    public static final long i = 2;
    public final com.moloco.sdk.internal.bidtoken.b b;
    public final I c;
    public k d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenCacheImpl", f = "ServerBidTokenCache.kt", i = {0}, l = {62}, m = "tokenStatus", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8981a;
        public /* synthetic */ Object b;
        public int d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return w.this.a(this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenCacheImpl", f = "ServerBidTokenCache.kt", i = {0, 0, 1, 1, 1}, l = {95, 98}, m = "updateCache", n = {"this", "bidTokenComponents", "this", "bidTokenComponents", "newToken"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8982a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return w.this.a(null, this);
        }
    }

    public w(com.moloco.sdk.internal.bidtoken.b bidTokenParser, I timeProviderService) {
        Intrinsics.checkNotNullParameter(bidTokenParser, "bidTokenParser");
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        this.b = bidTokenParser;
        this.c = timeProviderService;
        this.d = new k("", "", e.a());
    }

    public static /* synthetic */ void d() {
    }

    public final void a(k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.d = kVar;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.v
    public void b() {
        this.d = new k("", "", e.a());
    }

    public final k c() {
        return this.d;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.v
    public k a() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.bidtoken.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(Continuation<? super B> continuation) {
        b bVar;
        w wVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objA = bVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.d;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (a().d().length() == 0) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, g, "[Thread: " + Thread.currentThread().getName() + "] cached bidToken is empty, needs refresh", null, false, 12, null);
                return B.f8943a;
            }
            com.moloco.sdk.internal.bidtoken.b bVar2 = this.b;
            String strD = a().d();
            bVar.f8981a = this;
            bVar.d = 1;
            objA = bVar2.a(strD, bVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            wVar = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar = (w) bVar.f8981a;
            ResultKt.throwOnFailure(objA);
        }
        com.moloco.sdk.internal.x xVar = (com.moloco.sdk.internal.x) objA;
        if (xVar instanceof x.a) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, g, "[Thread: " + Thread.currentThread().getName() + "] Failed to parse cached token for expiration, needs refresh", null, false, 12, null);
            return B.f8943a;
        }
        if (xVar instanceof x.b) {
            com.moloco.sdk.internal.bidtoken.a aVar = (com.moloco.sdk.internal.bidtoken.a) ((x.b) xVar).a();
            long jA = wVar.c.a();
            if (x.a(aVar, jA)) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, g, "[Thread: " + Thread.currentThread().getName() + "] Bid token expired, needs refresh", null, false, 12, null);
                return B.f8943a;
            }
            if (x.b(aVar, jA)) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, g, "[Thread: " + Thread.currentThread().getName() + "] Bid token is near expiry. It will expire soon", null, false, 12, null);
                return B.b;
            }
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, g, "[Thread: " + Thread.currentThread().getName() + "] Bid token has not expired", null, false, 12, null);
            MolocoLogger.info$default(molocoLogger, g, "[Thread: " + Thread.currentThread().getName() + "] Bid token doesn't need refresh", null, false, 12, null);
            return B.c;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.bidtoken.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(k kVar, Continuation<? super Unit> continuation) {
        c cVar;
        w wVar;
        k kVar2;
        com.moloco.sdk.internal.bidtoken.a aVar;
        w wVar2;
        com.moloco.sdk.internal.x xVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objA = cVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.f;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            a("[Thread: " + Thread.currentThread().getName() + "] Acquired lock, checking for new token expiry");
            if (Intrinsics.areEqual(this.d.d(), "")) {
                this.d = kVar;
                a("[Thread: " + Thread.currentThread().getName() + "] Updated cache with new bidToken as existing token was empty");
                return Unit.INSTANCE;
            }
            com.moloco.sdk.internal.bidtoken.b bVar = this.b;
            String strD = kVar.d();
            cVar.f8982a = this;
            cVar.b = kVar;
            cVar.f = 1;
            objA = bVar.a(strD, cVar);
            if (objA != coroutine_suspended) {
                wVar = this;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (com.moloco.sdk.internal.bidtoken.a) cVar.c;
            kVar2 = (k) cVar.b;
            wVar2 = (w) cVar.f8982a;
            ResultKt.throwOnFailure(objA);
            xVar = (com.moloco.sdk.internal.x) objA;
            if (!(xVar instanceof x.b)) {
                if (aVar.a() > ((com.moloco.sdk.internal.bidtoken.a) ((x.b) xVar).a()).a()) {
                    wVar2.d = kVar2;
                    wVar2.a("[Thread: " + Thread.currentThread().getName() + "] Updated cache with new bidToken");
                } else {
                    wVar2.a("[Thread: " + Thread.currentThread().getName() + "] New token's expiration is not greater than the existing token's expiration. Cache not updated.");
                }
            } else {
                wVar2.d = kVar2;
                wVar2.a("[Thread: " + Thread.currentThread().getName() + "] Current token parsing failed. Updated cache with new bidToken");
            }
            return Unit.INSTANCE;
        }
        kVar = (k) cVar.b;
        wVar = (w) cVar.f8982a;
        ResultKt.throwOnFailure(objA);
        com.moloco.sdk.internal.x xVar2 = (com.moloco.sdk.internal.x) objA;
        if (xVar2 instanceof x.b) {
            com.moloco.sdk.internal.bidtoken.a aVar2 = (com.moloco.sdk.internal.bidtoken.a) ((x.b) xVar2).a();
            com.moloco.sdk.internal.bidtoken.b bVar2 = wVar.b;
            String strD2 = wVar.d.d();
            cVar.f8982a = wVar;
            cVar.b = kVar;
            cVar.c = aVar2;
            cVar.f = 2;
            Object objA2 = bVar2.a(strD2, cVar);
            if (objA2 != coroutine_suspended) {
                kVar2 = kVar;
                aVar = aVar2;
                objA = objA2;
                wVar2 = wVar;
                xVar = (com.moloco.sdk.internal.x) objA;
                if (!(xVar instanceof x.b)) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        wVar.a("[Thread: " + Thread.currentThread().getName() + "] New token parsing failed. Cache not updated.");
        return Unit.INSTANCE;
    }

    public final void a(String str) {
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, g, "[Thread: " + Thread.currentThread().getName() + "][sbt] " + str, false, 4, null);
    }
}
