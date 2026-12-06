package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.RootConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.d9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4408d9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6393a;

    public static String a() {
        boolean zBooleanValue;
        Boolean bool = AbstractC4700ni.b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "user_info_store");
                Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                AbstractC4700ni.b = Boolean.valueOf(dbA.f5821a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC4700ni.b;
            zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        }
        if (zBooleanValue) {
            Intrinsics.checkNotNullExpressionValue("d9", "TAG");
            return null;
        }
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(RootConfig.class, "clazz");
        J4 j42 = AbstractC5020z4.f6856a;
        if (CollectionsKt.contains(((RootConfig) j42.a(RootConfig.class)).getIPAddrTPSupport(), AbstractC4702nk.b)) {
            Intrinsics.checkNotNullExpressionValue("d9", "TAG");
            String str = "getting " + f6393a;
            return f6393a;
        }
        Intrinsics.checkNotNullExpressionValue("d9", "TAG");
        Intrinsics.checkNotNullParameter(RootConfig.class, "clazz");
        String str2 = "TP not supported for IP address rootConfig.ipAddrTPSupport=" + ((RootConfig) j42.a(RootConfig.class)).getIPAddrTPSupport() + " SdkInfo.tpName=" + AbstractC4702nk.b;
        return null;
    }

    static {
        a(AbstractC4521ha.a());
        Intrinsics.checkNotNullExpressionValue("d9", "TAG");
        String str = "init " + AbstractC4521ha.a();
    }

    public static void a(String str) {
        boolean zBooleanValue;
        Boolean bool = AbstractC4700ni.b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "user_info_store");
                Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                AbstractC4700ni.b = Boolean.valueOf(dbA.f5821a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC4700ni.b;
            zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        }
        if (!zBooleanValue) {
            f6393a = str;
            AbstractC4521ha.a(str);
        } else {
            f6393a = null;
            AbstractC4521ha.a(null);
        }
    }
}
