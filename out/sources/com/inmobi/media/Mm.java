package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Mm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C4989y1 f6037a;

    public static void a() {
        try {
            c();
            b();
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue("Mm", "TAG");
            String str = "SDK encountered an unexpected error while initializing the UID helper component; " + e.getMessage();
        }
    }

    public static void b() {
        String str;
        try {
            C4989y1 c4989y1 = f6037a;
            if (c4989y1 == null || (str = c4989y1.b) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("Mm", "TAG");
            Kc.a((byte) 2, "Mm", "Publisher device Id is " + str);
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue("Mm", "TAG");
            String str2 = "SDK encountered an unexpected error attempting to print the publisher test ID; " + e.getMessage();
        }
    }

    public static void c() {
        Context context;
        boolean z;
        boolean zBooleanValue;
        C4989y1 c4989y1;
        try {
            context = AbstractC4674mk.f6581a;
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue("Mm", "TAG");
            String str = "SDK encountered unexpected error in setting the advertising ID; " + e.getMessage();
        }
        if (context != null) {
            C4989y1 c4989y12 = new C4989y1();
            try {
                Reflection.getOrCreateKotlinClass(AdvertisingIdClient.class).getSimpleName();
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                    Intrinsics.checkNotNullExpressionValue(advertisingIdInfo, "getAdvertisingIdInfo(...)");
                    c4989y12.b = advertisingIdInfo.getId();
                    c4989y12.a(advertisingIdInfo.isLimitAdTrackingEnabled());
                    f6037a = c4989y12;
                    Boolean bool = AbstractC4700ni.b;
                    if (bool == null) {
                        Context context2 = AbstractC4674mk.f6581a;
                        z = false;
                        if (context2 != null) {
                            ConcurrentHashMap concurrentHashMap = Db.b;
                            Db dbA = Cb.a(context2, "user_info_store");
                            Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                            AbstractC4700ni.b = Boolean.valueOf(dbA.f5821a.getBoolean("user_age_restricted", false));
                        }
                        Boolean bool2 = AbstractC4700ni.b;
                        if (bool2 != null) {
                            zBooleanValue = bool2.booleanValue();
                        }
                        if (z || (c4989y1 = f6037a) == null) {
                            return;
                        }
                        c4989y1.b = null;
                        return;
                        Intrinsics.checkNotNullExpressionValue("Mm", "TAG");
                        String str2 = "SDK encountered unexpected error in setting the advertising ID; " + e.getMessage();
                    }
                    zBooleanValue = bool.booleanValue();
                    z = zBooleanValue;
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    Intrinsics.checkNotNullExpressionValue("Mm", "TAG");
                    String str3 = "SDK encountered unexpected error in trying to set the advertising ID " + th.getMessage();
                    return;
                }
            } catch (NoClassDefFoundError unused) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue("Mm", "TAG");
            String str22 = "SDK encountered unexpected error in setting the advertising ID; " + e.getMessage();
        }
    }

    public static final void d() {
        c();
    }

    public static void a(boolean z) {
        C4989y1 c4989y1 = f6037a;
        if (c4989y1 == null) {
            return;
        }
        if (z) {
            c4989y1.b = null;
        } else if (c4989y1.b == null) {
            Runnable runnable = new Runnable() { // from class: com.inmobi.media.Mm$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Mm.d();
                }
            };
            Context context = AbstractC4674mk.f6581a;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            AbstractC4674mk.h.submit(runnable);
        }
    }
}
