package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.qk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4787qk {
    public static byte c;
    public static boolean d;
    public static byte f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f6664a = new AtomicBoolean(false);
    public static final AtomicLong b = new AtomicLong(-1);
    public static final ArrayList e = new ArrayList();
    public static volatile C4585ji g = new C4585ji(null, false);

    public static Long a() {
        long j = b.get();
        String str = "Provider ts from PUB INIT=" + j;
        if (j < 0) {
            return null;
        }
        return Long.valueOf(SystemClock.elapsedRealtime() - j);
    }

    public static final void b(final Context context, long j, final long j2, final Function1 function1) {
        final C4759pk c4759pkA = a(context);
        g = new C4585ji(c4759pkA.f6641a, c4759pkA.b);
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        AbstractC4364bm.a(new Runnable() { // from class: com.inmobi.media.qk$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4787qk.b(context, j2, jElapsedRealtime, c4759pkA, function1);
            }
        });
    }

    public static void a(Context context, long j, long j2, C4759pk c4759pk, Function1 function1) {
        String str;
        if (!d) {
            byte b2 = c;
            if (b2 == 1) {
                str = "PROVIDER";
            } else if (b2 == 2) {
                str = "PUBLISHER";
            } else {
                str = "NONE";
            }
            String str2 = "Provider settings read ignored; activeSource=" + str + ".";
            return;
        }
        AbstractC4815rk.a(j2, c4759pk.d);
        Short sh = c4759pk.d;
        if (sh != null && sh.shortValue() == 2424) {
            Short sh2 = c4759pk.d;
            Ta ta = Ta.f6183a;
            Ta.a(context, "PreInitCompleted", Long.valueOf(j2), sh2);
            d = false;
            return;
        }
        if (c4759pk.c) {
            Context context2 = AbstractC4674mk.f6581a;
            if (j > 0) {
                AbstractC4674mk.e.compareAndSet(0L, j);
            }
        }
        Context context3 = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC4674mk.f6581a = context.getApplicationContext();
        if (!AbstractC4674mk.c() && AbstractC4674mk.j != 1) {
            Short sh3 = c4759pk.d;
            if (sh3 != null) {
                Ta ta2 = Ta.f6183a;
                Ta.a(context, "PreInitCompleted", Long.valueOf(j2), sh3);
                d = false;
                return;
            }
            String str3 = c4759pk.f6641a;
            if (str3 == null) {
                Ta ta3 = Ta.f6183a;
                Ta.a(context, "PreInitCompleted", Long.valueOf(j2), (short) 2420);
                d = false;
                return;
            }
            d = false;
            c = (byte) 1;
            AtomicLong atomicLong = b;
            atomicLong.set(SystemClock.elapsedRealtime());
            String str4 = "Provider ts=" + atomicLong.get();
            function1.invoke(str3);
            return;
        }
        Ta ta4 = Ta.f6183a;
        Ta.a(context, "PreInitCompleted", Long.valueOf(j2), (short) 2421);
        d = false;
    }

    public static final void b(Context context, long j, long j2, C4759pk c4759pk, Function1 function1) {
        a(context, j, j2, c4759pk, function1);
    }

    public static C4759pk a(Context context) {
        String string;
        Short sh;
        try {
            boolean zA = AbstractC4900uk.a(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            ConcurrentHashMap concurrentHashMap = Db.b;
            boolean z = applicationContext.getSharedPreferences(Cb.a("sdk_pre_init_config"), 0).getBoolean("enabled", false);
            boolean zB = AbstractC4900uk.b(context);
            Context context2 = AbstractC4674mk.f6581a;
            Intrinsics.checkNotNullParameter(context, "context");
            Db dbA = Cb.a(context, "coppa_store");
            Intrinsics.checkNotNullParameter("im_accid", "key");
            String string2 = dbA.f5821a.getString("im_accid", null);
            if (string2 == null || (string = StringsKt.trim((CharSequence) string2).toString()) == null || string.length() <= 0) {
                string = null;
            }
            if (zA) {
                sh = (short) 2423;
            } else if (!z) {
                sh = (short) 2424;
            } else {
                sh = string == null ? (short) 2420 : null;
            }
            return new C4759pk(string, zA, zB, sh);
        } catch (Exception e2) {
            String str = "Provider full init failed to read settings: " + e2.getMessage();
            return new C4759pk(null, false, false, (short) 2422);
        }
    }

    public static boolean a(final Context appContext, final long j, final long j2, final Function1 startProviderInit) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(startProviderInit, "startProviderInit");
        if (c == 0 && !AbstractC4674mk.c() && AbstractC4674mk.j != 1) {
            d = true;
            Runnable runnable = new Runnable() { // from class: com.inmobi.media.qk$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4787qk.b(appContext, j2, j, startProviderInit);
                }
            };
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            AbstractC4674mk.h.submit(runnable);
            return true;
        }
        byte b2 = c;
        if (b2 == 1) {
            str = "PROVIDER";
        } else if (b2 == 2) {
            str = "PUBLISHER";
        } else {
            str = "NONE";
        }
        String str2 = "Provider full init skipped; reason=sdk_init_active activeSource=" + str + ".";
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        Ta ta = Ta.f6183a;
        Ta.a(appContext, "PreInitCompleted", Long.valueOf(jElapsedRealtime), (short) 2421);
        return false;
    }
}
