package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Zg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg f6313a = new Zg();
    public static final Lazy b = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Zg$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Zg.c();
        }
    });
    public static final Lazy c = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Zg$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Zg.b();
        }
    });
    public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Zg$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Zg.a();
        }
    });
    public static final AtomicBoolean e = new AtomicBoolean(false);
    public static final AtomicBoolean f = new AtomicBoolean(true);

    public static final Q5 a() {
        return new Q5((Gh) b.getValue());
    }

    public static final C4691n9 b() {
        return new C4691n9((Gh) b.getValue());
    }

    public static final Gh c() {
        return new Gh(T9.b());
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e4, code lost:
    
        if (r8 != r1) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        Xg xg;
        Object objC;
        C4442eg c4442eg;
        Object objC2;
        if (continuationImpl instanceof Xg) {
            xg = (Xg) continuationImpl;
            int i = xg.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xg.c = i - Integer.MIN_VALUE;
            } else {
                xg = new Xg(this, continuationImpl);
            }
        }
        Object obj = xg.f6268a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = xg.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
            AdConfig.PingsV2Config pingV2 = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getPingV2();
            if (!pingV2.getEnabled()) {
                return Unit.INSTANCE;
            }
            if (!e.compareAndSet(false, true)) {
                return Unit.INSTANCE;
            }
            Gh gh = (Gh) b.getValue();
            xg.c = 1;
            if (a(gh, pingV2, xg) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Q5 q5 = (Q5) d.getValue();
            xg.c = 3;
            c4442eg = q5.d;
            c4442eg.getClass();
            EnumC4359bh enumC4359bh = EnumC4359bh.b;
            if (c4442eg.d != EnumC4359bh.f6356a) {
                c4442eg.d = enumC4359bh;
                objC2 = c4442eg.c(xg);
                if (objC2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objC2 = Unit.INSTANCE;
                }
            } else {
                objC2 = Unit.INSTANCE;
            }
            if (objC2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objC2 = Unit.INSTANCE;
            }
        }
        C4691n9 c4691n9 = (C4691n9) c.getValue();
        xg.c = 2;
        P7 p7 = c4691n9.d;
        p7.getClass();
        EnumC4359bh enumC4359bh2 = EnumC4359bh.b;
        if (p7.d == EnumC4359bh.f6356a) {
            p7.d = enumC4359bh2;
            objC = p7.c(xg);
            if (objC != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objC = Unit.INSTANCE;
            }
        } else {
            objC = Unit.INSTANCE;
        }
        if (objC != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objC = Unit.INSTANCE;
        }
        if (objC != coroutine_suspended) {
            Q5 q52 = (Q5) d.getValue();
            xg.c = 3;
            c4442eg = q52.d;
            c4442eg.getClass();
            EnumC4359bh enumC4359bh3 = EnumC4359bh.b;
            if (c4442eg.d != EnumC4359bh.f6356a) {
            }
            if (objC2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        if (r7 == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) {
        Yg yg;
        Object objI;
        Object objH;
        if (continuationImpl instanceof Yg) {
            yg = (Yg) continuationImpl;
            int i = yg.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yg.c = i - Integer.MIN_VALUE;
            } else {
                yg = new Yg(this, continuationImpl);
            }
        }
        Object obj = yg.f6294a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = yg.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!e.compareAndSet(true, false)) {
                return Unit.INSTANCE;
            }
            C4691n9 c4691n9 = (C4691n9) c.getValue();
            yg.c = 1;
            P7 p7 = c4691n9.d;
            p7.getClass();
            EnumC4359bh enumC4359bh = EnumC4359bh.f6356a;
            if (p7.d == EnumC4359bh.b) {
                p7.d = enumC4359bh;
                objI = p7.i(yg);
                if (objI != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objI = Unit.INSTANCE;
                }
            } else {
                objI = Unit.INSTANCE;
            }
            if (objI != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objI = Unit.INSTANCE;
            }
            if (objI != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Q5 q5 = (Q5) d.getValue();
        yg.c = 2;
        q5.getClass();
        Intrinsics.checkNotNullExpressionValue("Q5", "TAG");
        C4442eg c4442eg = q5.d;
        c4442eg.getClass();
        EnumC4359bh enumC4359bh2 = EnumC4359bh.f6356a;
        if (c4442eg.d == EnumC4359bh.b) {
            c4442eg.d = enumC4359bh2;
            objH = c4442eg.h(yg);
            if (objH != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objH = Unit.INSTANCE;
            }
        } else {
            objH = Unit.INSTANCE;
        }
        if (objH != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objH = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
    
        if (r13 == r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Gh gh, AdConfig.PingsV2Config pingsV2Config, ContinuationImpl continuationImpl) {
        Wg wg;
        if (continuationImpl instanceof Wg) {
            wg = (Wg) continuationImpl;
            int i = wg.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wg.e = i - Integer.MIN_VALUE;
            } else {
                wg = new Wg(this, continuationImpl);
            }
        }
        Wg wg2 = wg;
        Object objA = wg2.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = wg2.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (f.compareAndSet(true, false)) {
                wg2.f6251a = gh;
                wg2.b = pingsV2Config;
                wg2.e = 1;
                Object objA2 = gh.f5897a.a("UPDATE pings SET status=\"idle\" WHERE status=\"in_progress\"", wg2);
                if (objA2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA2 = Unit.INSTANCE;
                }
                if (objA2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            for (Pair pair : (Iterable) objA) {
                String str = (String) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue();
                String str2 = "Deleted expired " + str + " priority ping";
                C4587jk c4587jk = AbstractC4868th.f6732a;
                AbstractC4868th.a("PingFailed", MapsKt.mutableMapOf(TuplesKt.to("trigger", str + "_" + iIntValue), TuplesKt.to("errorCode", Boxing.boxShort((short) 2370))));
            }
            return Unit.INSTANCE;
        }
        pingsV2Config = wg2.b;
        gh = wg2.f6251a;
        ResultKt.throwOnFailure(objA);
        Gh gh2 = gh;
        long normal = ((long) pingsV2Config.getExpiry().getNormal()) * 1000;
        long high = 1000 * ((long) pingsV2Config.getExpiry().getHigh());
        wg2.f6251a = null;
        wg2.b = null;
        wg2.e = 2;
        objA = gh2.a(normal, high, wg2);
    }
}
