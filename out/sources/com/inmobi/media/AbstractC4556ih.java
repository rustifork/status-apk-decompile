package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: renamed from: com.inmobi.media.ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4556ih {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gh f6492a;
    public final InterfaceC4331ah b;
    public final C4612kg c;
    public volatile EnumC4359bh d;

    public AbstractC4556ih(Gh dao, InterfaceC4331ah interfaceC4331ah, C4612kg networkHandler) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(networkHandler, "networkHandler");
        this.f6492a = dao;
        this.b = interfaceC4331ah;
        this.c = networkHandler;
        this.d = EnumC4359bh.f6356a;
    }

    public static C4388ch a(Vg vg, Of of) {
        String str = "Ping executed: " + vg.f6230a + ", Status Code: " + of.c() + ", Error: " + of.e() + ", Retry Count: " + vg.g;
        return new C4388ch(vg, of.c(), of.e());
    }

    public abstract Object b(ContinuationImpl continuationImpl);

    public final boolean b() {
        return this.d == EnumC4359bh.b;
    }

    public abstract Object c(ContinuationImpl continuationImpl);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Vg vg, ContinuationImpl continuationImpl) {
        C4443eh c4443eh;
        if (continuationImpl instanceof C4443eh) {
            c4443eh = (C4443eh) continuationImpl;
            int i = c4443eh.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4443eh.d = i - Integer.MIN_VALUE;
            } else {
                c4443eh = new C4443eh(this, continuationImpl);
            }
        }
        Object objA = c4443eh.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4443eh.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!b()) {
                A6[] a6Arr = A6.f5759a;
                return new C4388ch(vg, -100, "Ping V2 is disabled from SDK config");
            }
            C4612kg c4612kg = this.c;
            c4443eh.f6414a = vg;
            c4443eh.d = 1;
            objA = c4612kg.a(vg, c4443eh);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vg = c4443eh.f6414a;
            ResultKt.throwOnFailure(objA);
        }
        return a(vg, (Of) objA);
    }

    public static AdConfig.PingsV2Config a() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        return ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getPingV2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f9, code lost:
    
        if (kotlin.Unit.INSTANCE != r3) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0040, code lost:
    
        if (r1 != r3) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CoroutineScope coroutineScope, int i, Function1 function1, ContinuationImpl continuationImpl) {
        C4472fh c4472fh;
        Semaphore semaphoreSemaphore$default;
        ArrayDeque arrayDeque;
        CoroutineScope coroutineScope2;
        C4472fh c4472fh2;
        Function1 function12;
        CoroutineScope coroutineScope3;
        Function1 function13;
        Vg vg;
        C4472fh c4472fh3;
        Object objA;
        Semaphore semaphore;
        ArrayDeque arrayDeque2;
        Vg vg2;
        if (continuationImpl instanceof C4472fh) {
            c4472fh = (C4472fh) continuationImpl;
            int i2 = c4472fh.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4472fh.h = i2 - Integer.MIN_VALUE;
            } else {
                c4472fh = new C4472fh(this, continuationImpl);
            }
        }
        Object obj = c4472fh.f;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4472fh.h;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            semaphoreSemaphore$default = SemaphoreKt.Semaphore$default(i, 0, 2, null);
            arrayDeque = new ArrayDeque();
            coroutineScope2 = coroutineScope;
            c4472fh2 = c4472fh;
            function12 = function1;
            if (!b()) {
            }
        } else if (i3 == 1) {
            arrayDeque2 = c4472fh.d;
            semaphore = c4472fh.c;
            Function1 function14 = c4472fh.b;
            CoroutineScope coroutineScope4 = c4472fh.f6434a;
            ResultKt.throwOnFailure(obj);
            coroutineScope3 = coroutineScope4;
            function13 = function14;
            vg2 = (Vg) obj;
            if (vg2 != null) {
            }
        } else if (i3 == 2) {
            vg = c4472fh.e;
            arrayDeque = c4472fh.d;
            semaphoreSemaphore$default = c4472fh.c;
            function13 = c4472fh.b;
            coroutineScope3 = c4472fh.f6434a;
            ResultKt.throwOnFailure(obj);
            Gh gh = this.f6492a;
            vg.getClass();
            Intrinsics.checkNotNullParameter("in_progress", "<set-?>");
            vg.l = "in_progress";
            c4472fh.f6434a = coroutineScope3;
            c4472fh.b = function13;
            c4472fh.c = semaphoreSemaphore$default;
            c4472fh.d = arrayDeque;
            c4472fh.e = vg;
            c4472fh.h = 3;
            c4472fh3 = c4472fh;
            objA = S9.a(gh.f5897a, "pings", Hh.a(vg), "id=?", new String[]{vg.b}, c4472fh3, 16);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            }
            if (!b()) {
            }
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vg = c4472fh.e;
            arrayDeque = c4472fh.d;
            semaphoreSemaphore$default = c4472fh.c;
            function13 = c4472fh.b;
            coroutineScope3 = c4472fh.f6434a;
            ResultKt.throwOnFailure(obj);
            c4472fh3 = c4472fh;
            function12 = function13;
            CoroutineScope coroutineScope5 = coroutineScope3;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope5, null, null, new C4500gh(this, vg, semaphoreSemaphore$default, null), 3, null);
            c4472fh2 = c4472fh3;
            coroutineScope2 = coroutineScope5;
            if (!b()) {
                c4472fh2.f6434a = coroutineScope2;
                c4472fh2.b = function12;
                c4472fh2.c = semaphoreSemaphore$default;
                c4472fh2.d = arrayDeque;
                c4472fh2.e = null;
                c4472fh2.h = 1;
                Object objA2 = a(arrayDeque, function12, c4472fh2);
                if (objA2 != coroutine_suspended) {
                    coroutineScope3 = coroutineScope2;
                    obj = objA2;
                    function13 = function12;
                    c4472fh = c4472fh2;
                    arrayDeque2 = arrayDeque;
                    semaphore = semaphoreSemaphore$default;
                    vg2 = (Vg) obj;
                    if (vg2 != null) {
                        return Unit.INSTANCE;
                    }
                    c4472fh.f6434a = coroutineScope3;
                    c4472fh.b = function13;
                    c4472fh.c = semaphore;
                    c4472fh.d = arrayDeque2;
                    c4472fh.e = vg2;
                    c4472fh.h = 2;
                    if (semaphore.acquire(c4472fh) != coroutine_suspended) {
                        semaphoreSemaphore$default = semaphore;
                        arrayDeque = arrayDeque2;
                        vg = vg2;
                        Gh gh2 = this.f6492a;
                        vg.getClass();
                        Intrinsics.checkNotNullParameter("in_progress", "<set-?>");
                        vg.l = "in_progress";
                        c4472fh.f6434a = coroutineScope3;
                        c4472fh.b = function13;
                        c4472fh.c = semaphoreSemaphore$default;
                        c4472fh.d = arrayDeque;
                        c4472fh.e = vg;
                        c4472fh.h = 3;
                        c4472fh3 = c4472fh;
                        objA = S9.a(gh2.f5897a, "pings", Hh.a(vg), "id=?", new String[]{vg.b}, c4472fh3, 16);
                        if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        }
                        if (!b()) {
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ArrayDeque arrayDeque, Function1 function1, ContinuationImpl continuationImpl) {
        C4529hh c4529hh;
        if (continuationImpl instanceof C4529hh) {
            c4529hh = (C4529hh) continuationImpl;
            int i = c4529hh.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4529hh.c = i - Integer.MIN_VALUE;
            } else {
                c4529hh = new C4529hh(continuationImpl);
            }
        }
        Object objInvoke = c4529hh.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4529hh.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            if (!arrayDeque.isEmpty()) {
                return arrayDeque.removeFirst();
            }
            c4529hh.f6472a = arrayDeque;
            c4529hh.c = 1;
            objInvoke = function1.invoke(c4529hh);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayDeque = c4529hh.f6472a;
            ResultKt.throwOnFailure(objInvoke);
        }
        List list = (List) objInvoke;
        if (list.isEmpty()) {
            return null;
        }
        arrayDeque.addAll(list);
        return arrayDeque.removeFirst();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Vg vg, ContinuationImpl continuationImpl) {
        C4416dh c4416dh;
        if (continuationImpl instanceof C4416dh) {
            c4416dh = (C4416dh) continuationImpl;
            int i = c4416dh.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4416dh.d = i - Integer.MIN_VALUE;
            } else {
                c4416dh = new C4416dh(this, continuationImpl);
            }
        }
        Object objB = c4416dh.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4416dh.d;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                c4416dh.f6397a = vg;
                c4416dh.d = 1;
                objB = b(vg, c4416dh);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vg = c4416dh.f6397a;
                ResultKt.throwOnFailure(objB);
            }
            return (C4388ch) objB;
        } catch (Throwable th) {
            String str = "Ping execution threw for " + vg.b + ": " + th.getMessage();
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(th));
            A6[] a6Arr = A6.f5759a;
            String message = th.getMessage();
            if (message == null) {
                message = "Ping exception occurred";
            }
            return new C4388ch(vg, -107, message);
        }
    }

    public final Object a(ContinuationImpl continuationImpl) {
        EnumC4359bh enumC4359bh = this.d;
        boolean zB = b();
        EnumC4359bh enumC4359bh2 = this.d;
        EnumC4359bh enumC4359bh3 = EnumC4359bh.f6356a;
        String str = "Received a new ping, checking state - " + enumC4359bh + ServerSentEventKt.SPACE + zB + ServerSentEventKt.SPACE + (enumC4359bh2 == enumC4359bh3);
        if (!a().getEnabled()) {
            return Unit.INSTANCE;
        }
        if (this.d == enumC4359bh3) {
            this.d = EnumC4359bh.b;
            Object objC = c(continuationImpl);
            return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
        }
        Object objB = b(continuationImpl);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }
}
