package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.android.billingclient.api.BillingClient;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.pi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4757pi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6639a;
    public static Fi b;
    public static int c;
    public static final Lazy d = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.pi$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(AbstractC4757pi.c());
        }
    });

    public static void a() {
        Db dbA;
        Context context = AbstractC4674mk.f6581a;
        String string = null;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Db.b;
            dbA = Cb.a(context, "purchase_store");
        } else {
            dbA = null;
        }
        if (dbA != null) {
            Intrinsics.checkNotNullParameter("purchase_pref", "key");
            string = dbA.f5821a.getString("purchase_pref", null);
        }
        if (string != null) {
            String str = "Fetched data from preference: " + string;
            f6639a = string;
        }
    }

    public static void b() {
        try {
            Context context = AbstractC4674mk.f6581a;
            if (context == null) {
                return;
            }
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
            if (((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getPurchases().getInapp()) {
                a();
                if (a(context)) {
                    c = 1;
                    Fi fi = new Fi();
                    b = fi;
                    fi.a(context, new Function1() { // from class: com.inmobi.media.pi$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AbstractC4757pi.a((C4785qi) obj);
                        }
                    });
                }
            }
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            String str = "Failed to fetch In App Purchases count with unexpected error: " + e.getMessage();
        }
    }

    public static final boolean c() {
        boolean z = false;
        try {
            Class.forName(InAppPurchaseConstants.CLASSNAME_BILLING_CLIENT);
            z = true;
        } catch (ClassNotFoundException e) {
            String str = "Class Not Found: " + e.getMessage();
        } catch (Exception e2) {
            String str2 = "Caught an unhandled exception: " + e2.getMessage();
        }
        String str3 = "Billing client Dependency available:" + z;
        return z;
    }

    public static final Unit a(C4785qi c4785qi) throws JSONException {
        Db dbA;
        c = 2;
        if (c4785qi == null) {
            Fi fi = b;
            if (fi != null) {
                fi.f5873a = null;
                BillingClient billingClient = fi.b;
                if (billingClient != null) {
                    billingClient.endConnection();
                }
            }
            b = null;
            return Unit.INSTANCE;
        }
        String str = "Fetched NIP from Purchase Tracker: " + c4785qi;
        JSONObject jSONObject = new JSONObject();
        int i = c4785qi.f6662a;
        if (i > 0) {
            jSONObject.put("p", i);
        }
        int i2 = c4785qi.b;
        if (i2 > 0) {
            jSONObject.put("s", i2);
        }
        String nipMapJSON = jSONObject.length() == 0 ? null : jSONObject.toString();
        if (nipMapJSON != null) {
            f6639a = nipMapJSON;
            Intrinsics.checkNotNullParameter(nipMapJSON, "nipMapJSON");
            Intrinsics.checkNotNullParameter(nipMapJSON, "nipMapJSON");
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                dbA = Cb.a(context, "purchase_store");
            } else {
                dbA = null;
            }
            if (dbA != null) {
                ConcurrentHashMap concurrentHashMap2 = Db.b;
                dbA.a("purchase_pref", nipMapJSON, false);
            }
        }
        Fi fi2 = b;
        if (fi2 != null) {
            fi2.f5873a = null;
            BillingClient billingClient2 = fi2.b;
            if (billingClient2 != null) {
                billingClient2.endConnection();
            }
        }
        b = null;
        return Unit.INSTANCE;
    }

    public static boolean a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Y5.f6284a.getClass();
        if (!Y5.x()) {
            return false;
        }
        if (!((Boolean) d.getValue()).booleanValue()) {
            AbstractC4979xi.a(C4813ri.f6689a);
            return false;
        }
        if (!b(context)) {
            return false;
        }
        int i = c;
        if (i != 1 && i != 2) {
            return true;
        }
        AbstractC4979xi.a(new C4869ti(i != 1 ? i != 2 ? (short) 0 : (short) 2232 : (short) 2231));
        return false;
    }

    public static boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
            boolean zContains = CollectionsKt.contains(((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getPurchases().getVersionList(), string);
            if (!zContains) {
                AbstractC4979xi.a(new C4925vi(string));
            }
            return zContains;
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            String str = "Failed to fetch Billing Client version from meta data: " + e.getMessage();
            return false;
        }
    }
}
