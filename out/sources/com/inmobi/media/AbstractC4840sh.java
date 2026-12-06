package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.sh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4840sh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gh f6711a;
    public final ConcurrentHashMap b;
    public final C4612kg c;

    public AbstractC4840sh(Gh dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.f6711a = dao;
        this.b = new ConcurrentHashMap();
        this.c = new C4612kg(a());
    }

    public static void a(Vg vg, short s) {
        Ij ij = vg.k;
        if (ij != null) {
            new Oj(ij).a(vg.g, vg.e, s);
            return;
        }
        C4587jk c4587jk = AbstractC4868th.f6732a;
        AbstractC4868th.a("PingFailed", MapsKt.mutableMapOf(TuplesKt.to("trigger", vg.e + "_" + vg.g), TuplesKt.to("errorCode", Short.valueOf(s))));
    }

    public static void b(C4388ch c4388ch, InterfaceC4728oh interfaceC4728oh) {
        Intrinsics.checkNotNullExpressionValue(com.mbridge.msdk.foundation.entity.b.JSON_KEY_SH, "getSimpleName(...)");
        String str = "Ping resolved successfully: " + c4388ch.f6375a.f6230a + ", Status Code: " + c4388ch.b + ", Timestamp: " + c4388ch.d + ", Listener: " + interfaceC4728oh;
        if (interfaceC4728oh == null) {
            a(c4388ch.f6375a);
        } else {
            ((C4699nh) interfaceC4728oh).a(c4388ch.f6375a, c4388ch.b, c4388ch.d);
        }
    }

    public static void a(Vg vg) {
        Ij ij = vg.k;
        if (ij != null) {
            new Oj(ij).a(vg.g, System.currentTimeMillis() - vg.i, vg.e);
            return;
        }
        C4587jk c4587jk = AbstractC4868th.f6732a;
        AbstractC4868th.a("PingSuccess", MapsKt.mutableMapOf(TuplesKt.to("trigger", vg.e + "_" + vg.g), TuplesKt.to("retryCount", Integer.valueOf(vg.g))));
    }

    public static AdConfig.PingsV2Config a() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        return ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getPingV2();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Vg vg, ContinuationImpl continuationImpl) {
        C4812rh c4812rh;
        if (continuationImpl instanceof C4812rh) {
            c4812rh = (C4812rh) continuationImpl;
            int i = c4812rh.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4812rh.c = i - Integer.MIN_VALUE;
            } else {
                c4812rh = new C4812rh(this, continuationImpl);
            }
        }
        Object objB = c4812rh.f6688a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4812rh.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            Gh gh = this.f6711a;
            int maxEntries = a().getMaxEntries();
            c4812rh.c = 1;
            objB = gh.b(vg, maxEntries, c4812rh);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        AbstractC4325ab abstractC4325ab = (AbstractC4325ab) objB;
        if (abstractC4325ab instanceof Xa) {
            return EnumC4756ph.f6638a;
        }
        if (abstractC4325ab instanceof Ya) {
            Ya ya = (Ya) abstractC4325ab;
            a(ya.b, (short) (Intrinsics.areEqual(ya.f6289a.e, "high") ? 2259 : 2260));
            return EnumC4756ph.f6638a;
        }
        if (abstractC4325ab instanceof Wa) {
            a(((Wa) abstractC4325ab).f6246a, (short) 2371);
            return EnumC4756ph.c;
        }
        if (abstractC4325ab instanceof Za) {
            C4587jk c4587jk = AbstractC4868th.f6732a;
            AbstractC4868th.a("PingDBMaxLimitReached", new LinkedHashMap());
            return EnumC4756ph.b;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void a(int i, String str, short s, Vg ping, long j, InterfaceC4728oh interfaceC4728oh) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        Intrinsics.checkNotNullExpressionValue(com.mbridge.msdk.foundation.entity.b.JSON_KEY_SH, "getSimpleName(...)");
        String str2 = "Ping resolution failed: " + ping.f6230a + ", Status Code: " + i + ", Error: " + str;
        Intrinsics.checkNotNullExpressionValue(com.mbridge.msdk.foundation.entity.b.JSON_KEY_SH, "getSimpleName(...)");
        String str3 = "Listener: " + interfaceC4728oh + ", Retry Count: " + ping.g + ", Timestamp: " + j;
        if (interfaceC4728oh != null) {
            ((C4699nh) interfaceC4728oh).a(ping, i, str, ping.g, j, s);
        } else {
            a(ping, s);
        }
    }

    public static void a(C4388ch pingResult, InterfaceC4728oh interfaceC4728oh) {
        String str;
        Intrinsics.checkNotNullParameter(pingResult, "pingResult");
        if (AbstractC4584jh.a(pingResult)) {
            b(pingResult, interfaceC4728oh);
            return;
        }
        String str2 = "Ping failed without persistence: " + pingResult.f6375a.f6230a + ", Status Code: " + pingResult.b + ", Error: " + pingResult.c;
        int i = pingResult.b;
        C5022z6 c5022z6 = B6.b;
        if (i == 178) {
            str = "Redirect URL is malformed";
        } else {
            str = pingResult.c;
        }
        a(i, str, i == 178 ? (short) 2258 : (short) i, pingResult.f6375a, pingResult.d, interfaceC4728oh);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C4388ch c4388ch, InterfaceC4728oh interfaceC4728oh, ContinuationImpl continuationImpl) {
        C4784qh c4784qh;
        int maxRetries;
        Pair pair;
        Vg vg;
        Vg vg2;
        InterfaceC4728oh interfaceC4728oh2;
        C4388ch c4388ch2 = c4388ch;
        InterfaceC4728oh interfaceC4728oh3 = interfaceC4728oh;
        if (continuationImpl instanceof C4784qh) {
            c4784qh = (C4784qh) continuationImpl;
            int i = c4784qh.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4784qh.f = i - Integer.MIN_VALUE;
            } else {
                c4784qh = new C4784qh(this, continuationImpl);
            }
        }
        C4784qh c4784qh2 = c4784qh;
        Object obj = c4784qh2.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4784qh2.f;
        if (i2 != 0) {
            if (i2 == 1) {
                InterfaceC4728oh interfaceC4728oh4 = c4784qh2.b;
                C4388ch c4388ch3 = c4784qh2.f6661a;
                ResultKt.throwOnFailure(obj);
                interfaceC4728oh2 = interfaceC4728oh4;
                c4388ch2 = c4388ch3;
                a(c4388ch2.b, "Redirect URL is malformed", (short) 2258, c4388ch2.f6375a, c4388ch2.d, interfaceC4728oh2);
                return Unit.INSTANCE;
            }
            if (i2 == 2) {
                Vg vg3 = c4784qh2.c;
                interfaceC4728oh3 = c4784qh2.b;
                C4388ch c4388ch4 = c4784qh2.f6661a;
                ResultKt.throwOnFailure(obj);
                vg2 = vg3;
                c4388ch2 = c4388ch4;
                InterfaceC4728oh interfaceC4728oh5 = interfaceC4728oh3;
                int i3 = c4388ch2.b;
                a(i3, c4388ch2.c, (short) i3, vg2, c4388ch2.d, interfaceC4728oh5);
                return Unit.INSTANCE;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Vg vg4 = c4784qh2.c;
            interfaceC4728oh3 = c4784qh2.b;
            C4388ch c4388ch5 = c4784qh2.f6661a;
            ResultKt.throwOnFailure(obj);
            vg = vg4;
            c4388ch2 = c4388ch5;
            InterfaceC4728oh interfaceC4728oh6 = interfaceC4728oh3;
            int i4 = c4388ch2.b;
            a(i4, c4388ch2.c, (short) i4, vg, c4388ch2.d, interfaceC4728oh6);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        String str = "Ping failed: " + c4388ch2.f6375a.f6230a + ", Status Code: " + c4388ch2.b + ", Error: " + c4388ch2.c;
        int i5 = c4388ch2.b;
        C5022z6 c5022z6 = B6.b;
        if (i5 == 178) {
            String str2 = "Removing ping due to malformed redirect: " + c4388ch2.f6375a.f6230a;
            Gh gh = this.f6711a;
            Vg vg5 = c4388ch2.f6375a;
            c4784qh2.f6661a = c4388ch2;
            c4784qh2.b = interfaceC4728oh3;
            c4784qh2.f = 1;
            Object objA = gh.f5897a.a("pings", "id=?", new String[]{vg5.b}, c4784qh2);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objA = Unit.INSTANCE;
            }
            if (objA != coroutine_suspended) {
                interfaceC4728oh2 = interfaceC4728oh3;
                a(c4388ch2.b, "Redirect URL is malformed", (short) 2258, c4388ch2.f6375a, c4388ch2.d, interfaceC4728oh2);
                return Unit.INSTANCE;
            }
        } else {
            Vg vg6 = c4388ch2.f6375a;
            int i6 = vg6.g + 1;
            if (Intrinsics.areEqual(vg6.e, "high")) {
                maxRetries = a().getRetryConfig().getHigh().getMaxRetries();
            } else {
                maxRetries = a().getRetryConfig().getNormal().getMaxRetries();
            }
            if (i6 > maxRetries) {
                Gh gh2 = this.f6711a;
                c4784qh2.f6661a = c4388ch2;
                c4784qh2.b = interfaceC4728oh3;
                c4784qh2.c = vg6;
                c4784qh2.f = 2;
                Object objA2 = gh2.f5897a.a("pings", "id=?", new String[]{vg6.b}, c4784qh2);
                if (objA2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA2 = Unit.INSTANCE;
                }
                if (objA2 != coroutine_suspended) {
                    vg2 = vg6;
                    InterfaceC4728oh interfaceC4728oh52 = interfaceC4728oh3;
                    int i32 = c4388ch2.b;
                    a(i32, c4388ch2.c, (short) i32, vg2, c4388ch2.d, interfaceC4728oh52);
                    return Unit.INSTANCE;
                }
            } else {
                if (Intrinsics.areEqual(vg6.e, "high")) {
                    pair = new Pair(Boxing.boxLong(a().getRetryConfig().getHigh().getRetryInterval()), Boxing.boxDouble(a().getRetryConfig().getHigh().getFactor()));
                } else {
                    pair = new Pair(Boxing.boxLong(a().getRetryConfig().getNormal().getRetryInterval()), Boxing.boxDouble(a().getRetryConfig().getNormal().getFactor()));
                }
                Long lBoxLong = Boxing.boxLong(System.currentTimeMillis() + ((long) (Math.pow(((Number) pair.component2()).doubleValue(), i6) * ((Number) pair.component1()).longValue() * 1000)));
                String url = vg6.f6230a;
                String id = vg6.b;
                Map headers = vg6.c;
                boolean z = vg6.d;
                String priority = vg6.e;
                boolean z2 = vg6.f;
                String ownerId = vg6.h;
                long j = vg6.i;
                Ij ij = vg6.k;
                String status = vg6.l;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(priority, "priority");
                Intrinsics.checkNotNullParameter(ownerId, "ownerId");
                Intrinsics.checkNotNullParameter(status, "status");
                Vg vg7 = new Vg(url, id, headers, z, priority, z2, i6, ownerId, j, lBoxLong, ij, status);
                Intrinsics.checkNotNullParameter("failed", "<set-?>");
                vg7.l = "failed";
                Gh gh3 = this.f6711a;
                c4784qh2.f6661a = c4388ch2;
                c4784qh2.b = interfaceC4728oh3;
                c4784qh2.c = vg6;
                c4784qh2.f = 3;
                Object objA3 = S9.a(gh3.f5897a, "pings", Hh.a(vg7), "id=?", new String[]{id}, c4784qh2, 16);
                if (objA3 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA3 = Unit.INSTANCE;
                }
                if (objA3 != coroutine_suspended) {
                    vg = vg6;
                    InterfaceC4728oh interfaceC4728oh62 = interfaceC4728oh3;
                    int i42 = c4388ch2.b;
                    a(i42, c4388ch2.c, (short) i42, vg, c4388ch2.d, interfaceC4728oh62);
                    return Unit.INSTANCE;
                }
            }
        }
        return coroutine_suspended;
    }
}
