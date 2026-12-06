package com.inmobi.media;

import android.content.Context;
import androidx.compose.material3.internal.CalendarModelKt;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: renamed from: com.inmobi.media.zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5036zk {
    public static String d;
    public static boolean e;
    public static long f;
    public static long k;
    public static long l;
    public static long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static long f6867n;
    public static final Db o;
    public static final C4344b2 p;
    public static final C4344b2 q;
    public static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(C5036zk.class, "sessionCnt", "getSessionCnt()I", 0)), Reflection.property1(new PropertyReference1Impl(C5036zk.class, "userRetention", "getUserRetention()I", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5036zk f6866a = new C5036zk();
    public static final String c = "zk";
    public static final List g = CollectionsKt.mutableListOf(0, 0, 0, 0);
    public static final AtomicBoolean h = new AtomicBoolean(false);
    public static final Channel i = ChannelKt.Channel$default(-1, null, null, 6, null);
    public static final AtomicBoolean j = new AtomicBoolean(false);

    static {
        int i2 = -1;
        Db dbA = null;
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Db.b;
            dbA = Cb.a(context, "session_pref_file");
        }
        o = dbA;
        int i3 = 12;
        p = new C4344b2(i2, new Function0() { // from class: com.inmobi.media.zk$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C5036zk.c());
            }
        }, i3);
        q = new C4344b2(i2, new Function0() { // from class: com.inmobi.media.zk$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C5036zk.d());
            }
        }, i3);
    }

    public static void a(boolean z) {
        if (Kk.a().getSessionEnabled()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            d = string;
            if (z) {
                String str = "Session tracking started. ID: " + string;
            }
            String TAG = c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        }
    }

    public static SignalsConfig.SessionConfig b() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        return ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getSession();
    }

    public static final int c() {
        f6866a.getClass();
        Db db = o;
        if (db == null) {
            return 0;
        }
        Intrinsics.checkNotNullParameter("cnt", "key");
        return db.f5821a.getInt("cnt", 0);
    }

    public static final int d() {
        f6866a.getClass();
        Db db = o;
        if (db == null) {
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter("u-ret", "key");
        return Integer.min((int) ((jCurrentTimeMillis - db.f5821a.getLong("u-ret", jCurrentTimeMillis)) / CalendarModelKt.MillisecondsIn24Hours), Integer.MAX_VALUE);
    }

    public static void e() {
        if (b().isForegroundBackgroundModelEnabled() && j.get() && m <= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f6867n = (jCurrentTimeMillis - l) + f6867n;
            m = jCurrentTimeMillis;
            String TAG = c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            String str = "Session backgrounded at " + jCurrentTimeMillis + ". Foreground duration so far: " + f6867n + "ms. Timeout: " + b().getTimeoutSeconds() + "s";
        }
    }

    public static void f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicBoolean atomicBoolean = j;
        if (!atomicBoolean.get()) {
            a(true);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            k = jCurrentTimeMillis2;
            l = jCurrentTimeMillis2;
            m = 0L;
            f6867n = 0L;
            Collections.fill(g, 0);
            atomicBoolean.set(true);
            i.mo14942trySendJP2dKIU(Unit.INSTANCE);
            g();
            String TAG = c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            return;
        }
        long j2 = m;
        if (j2 == 0) {
            return;
        }
        if (jCurrentTimeMillis - j2 < b().getTimeoutMillis()) {
            l = jCurrentTimeMillis;
            m = 0L;
            String TAG2 = c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            String str = "Session resumed. Foreground duration so far: " + f6867n + "ms";
            return;
        }
        a();
        a(true);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        k = jCurrentTimeMillis3;
        l = jCurrentTimeMillis3;
        m = 0L;
        f6867n = 0L;
        Collections.fill(g, 0);
        atomicBoolean.set(true);
        i.mo14942trySendJP2dKIU(Unit.INSTANCE);
        g();
        String TAG3 = c;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
    }

    public static void g() {
        if (b().getSigControlList().contains(5)) {
            Db db = o;
            if (db != null) {
                Intrinsics.checkNotNullParameter("cnt", "key");
                db.a("cnt", Integer.min(db.f5821a.getInt("cnt", 0) + 1, Integer.MAX_VALUE), false);
            }
            p.a();
        }
        if (b().getSigControlList().contains(6)) {
            Db db2 = o;
            if (db2 != null) {
                Intrinsics.checkNotNullParameter("u-ret", "key");
                if (!db2.f5821a.contains("u-ret")) {
                    db2.a("u-ret", System.currentTimeMillis(), false);
                }
            }
            q.a();
        }
    }

    public static void a() {
        j.set(false);
        String TAG = c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "Session expired after timeout. Foreground duration: " + f6867n + "ms";
    }

    public static void a(String adtype, Boolean bool) {
        Intrinsics.checkNotNullParameter(adtype, "adtype");
        if (Intrinsics.areEqual(adtype, "banner") && b().getSigControlList().contains(1)) {
            List list = g;
            list.set(0, Integer.valueOf(Integer.min(((Number) list.get(0)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (Intrinsics.areEqual(adtype, "int") && !Intrinsics.areEqual(bool, Boolean.TRUE) && b().getSigControlList().contains(2)) {
            List list2 = g;
            list2.set(1, Integer.valueOf(Integer.min(((Number) list2.get(1)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (Intrinsics.areEqual(adtype, "native") && b().getSigControlList().contains(4)) {
            List list3 = g;
            list3.set(3, Integer.valueOf(Integer.min(((Number) list3.get(3)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && b().getSigControlList().contains(3)) {
            List list4 = g;
            list4.set(2, Integer.valueOf(Integer.min(((Number) list4.get(2)).intValue() + 1, Integer.MAX_VALUE)));
        }
    }
}
