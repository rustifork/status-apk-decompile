package com.inmobi.media;

import android.content.Context;
import android.util.Log;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.core.content.ContextCompat;
import com.facebook.hermes.intl.Constants;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.iab.omid.library.inmobi.Omid;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okhttp3.OkHttpClient;
import okio.BufferedSource;

/* JADX INFO: renamed from: com.inmobi.media.kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4619kn {
    public static boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4619kn f6536a = new C4619kn();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final C4478fn d = new C4478fn();

    public static boolean a() {
        int i;
        try {
            Reflection.getOrCreateKotlinClass(OkHttpClient.class).getSimpleName();
            i = 0;
        } catch (NoClassDefFoundError e) {
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: com.squareup.okhttp3:okhttp (OkHttpClient)", e);
            i = 1;
        }
        try {
            Reflection.getOrCreateKotlinClass(BufferedSource.class).getSimpleName();
        } catch (NoClassDefFoundError e2) {
            i++;
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: com.squareup.okio:okio (BufferedSource)", e2);
        }
        try {
            Reflection.getOrCreateKotlinClass(CoroutineScope.class).getSimpleName();
        } catch (NoClassDefFoundError e3) {
            i++;
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: org.jetbrains.kotlinx:kotlinx-coroutines-android (CoroutineScope)", e3);
        }
        try {
            Reflection.getOrCreateKotlinClass(Dispatchers.class).getSimpleName();
        } catch (NoClassDefFoundError e4) {
            i++;
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: org.jetbrains.kotlinx:kotlinx-coroutines-android (Dispatchers)", e4);
        }
        try {
            Reflection.getOrCreateKotlinClass(AdvertisingIdClient.class).getSimpleName();
        } catch (NoClassDefFoundError e5) {
            i++;
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: com.google.android.gms:play-services-ads-identifier (AdvertisingIdClient)", e5);
        }
        try {
            Reflection.getOrCreateKotlinClass(ContextCompat.class).getSimpleName();
        } catch (NoClassDefFoundError e6) {
            i++;
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: androidx.core:core-ktx (ContextCompat)", e6);
        }
        try {
            Reflection.getOrCreateKotlinClass(EnumEntries.class).getSimpleName();
        } catch (NoClassDefFoundError e7) {
            i++;
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: Kotlin stdlib (EnumEntries) - upgrade Kotlin version", e7);
        }
        try {
            Reflection.getOrCreateKotlinClass(CustomTabsClient.class).getSimpleName();
        } catch (NoClassDefFoundError e8) {
            i++;
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: androidx.browser:browser (CustomTabsClient)", e8);
        }
        try {
            Reflection.getOrCreateKotlinClass(Omid.class).getSimpleName();
        } catch (NoClassDefFoundError e9) {
            i++;
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Missing required dependency: com.iab.omid.library.inmobi:omsdk-android (Omid)", e9);
        }
        if (i > 0) {
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Total no missing dependencies = " + i);
        }
        return i > 0;
    }

    public static boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentHashMap concurrentHashMap = Db.b;
        Db dbA = Cb.a(context, "sdk_version_store");
        Intrinsics.checkNotNullParameter("sdk_version", "key");
        if (dbA.f5821a.getString("sdk_version", null) == null) {
            return true;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Db dbA2 = Cb.a(context, "sdk_version_store");
        Intrinsics.checkNotNullParameter("sdk_version", "key");
        return !Intrinsics.areEqual(dbA2.f5821a.getString("sdk_version", null), "11.4.0");
    }

    public static void c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "TAG");
            AbstractC4886u7.a(context);
            Intrinsics.checkNotNullParameter(context, "context");
            ConcurrentHashMap concurrentHashMap = Db.b;
            Db.a(Cb.a(context, "sdk_version_store"), "db_deletion_failed", true);
            Context context2 = AbstractC4674mk.f6581a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            AbstractC4674mk.a(applicationContext);
        } catch (Exception e) {
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Error while cleaning SDK state for account id difference", e);
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
    }

    public static void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (b(context)) {
                AbstractC4886u7.a(context);
                Intrinsics.checkNotNullParameter(context, "context");
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db.a(Cb.a(context, "sdk_version_store"), "db_deletion_failed", true);
                Context context2 = AbstractC4674mk.f6581a;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                AbstractC4674mk.a(applicationContext);
            }
        } catch (Exception e) {
            Log.d(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "Error in cleaning cache directory", e);
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b6, code lost:
    
        if (r9.b(r0) == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ContinuationImpl continuationImpl) {
        C4506gn c4506gn;
        if (continuationImpl instanceof C4506gn) {
            c4506gn = (C4506gn) continuationImpl;
            int i = c4506gn.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4506gn.b = i - Integer.MIN_VALUE;
            } else {
                c4506gn = new C4506gn(continuationImpl);
            }
        }
        Object obj = c4506gn.f6456a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4506gn.b;
        try {
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "TAG");
            String str = "Encountered unexpected error in stopping SDK components; " + e.getMessage();
            Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "TAG");
            Kc.a((byte) 1, Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "SDK encountered unexpected error while stopping internal components");
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!c.compareAndSet(true, false)) {
                Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "TAG");
                return Unit.INSTANCE;
            }
            C4589jm.f.set(false);
            M6 m6 = C4589jm.g;
            if (m6 != null) {
                m6.f.set(false);
                m6.g.set(true);
                Job job = m6.j;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                m6.j = null;
                m6.i = null;
            }
            C4589jm.g = null;
            C4589jm.j = null;
            ((C4974xd) AbstractC4674mk.f.getValue()).a(C4589jm.i);
            Oi oi = Kk.f5990a;
            c4506gn.b = 1;
            Object objA = AbstractC4487g4.a(Kk.f5990a, new Jk(null), c4506gn);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objA = Unit.INSTANCE;
            }
            if (objA == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            V5 v5 = Ba.c;
            if (v5 != null) {
                Iterator it = v5.c.iterator();
                while (it.hasNext()) {
                    ((U5) it.next()).b();
                }
            }
            Kb kb = Ba.d;
            M6 m62 = kb.b;
            if (m62 != null) {
                m62.f.set(false);
                m62.g.set(true);
                Job job2 = m62.j;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                m62.j = null;
                m62.i = null;
            }
            kb.b = null;
            ((C4974xd) AbstractC4674mk.f.getValue()).a(kb.d);
            Yl.a();
            AbstractC5029zd.f6860a.compareAndSet(true, false);
            Ml.g.setValue(Boolean.FALSE);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        AbstractC4531hj.c.set(false);
        ((C4974xd) AbstractC4674mk.f.getValue()).a(AbstractC4531hj.f);
        AbstractC4531hj.b = null;
        Zg zg = Zg.f6313a;
        c4506gn.b = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b6, code lost:
    
        if (r11.a(r0) != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) {
        C4535hn c4535hn;
        if (continuationImpl instanceof C4535hn) {
            c4535hn = (C4535hn) continuationImpl;
            int i = c4535hn.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4535hn.c = i - Integer.MIN_VALUE;
            } else {
                c4535hn = new C4535hn(this, continuationImpl);
            }
        }
        Object obj = c4535hn.f6478a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4535hn.c;
        try {
        } catch (Exception e) {
            c.set(false);
            Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "TAG");
            String str = "Encountered unexpected error in starting SDK components: " + e.getMessage();
            Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "TAG");
            Kc.a((byte) 2, Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "SDK encountered unexpected error while starting internal components");
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!c.compareAndSet(false, true)) {
                Intrinsics.checkNotNullExpressionValue(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, "TAG");
                return Unit.INSTANCE;
            }
            Mm.a();
            AppSetIdInfo appSetIdInfo = V1.f6219a;
            X3 x3 = X3.f6258a;
            X3.f();
            c4535hn.c = 1;
            if (C4589jm.b(c4535hn) == coroutine_suspended) {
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
                Ba.c();
                HashMap map = new HashMap();
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("SessionStarted", map, EnumC4704nm.f6602a);
                Yl.b();
                AbstractC5029zd.a();
                Ml.g.setValue(Boolean.TRUE);
                Eg.a(U1.b);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            xq xqVar = xq.f6826a;
            AbstractC4531hj.c.set(true);
            AbstractC4531hj.b();
            ((C4974xd) AbstractC4674mk.f.getValue()).a(new int[]{2, 1, 100, 151, 150, 152}, AbstractC4531hj.f);
            J4 j4 = AbstractC5020z4.f6856a;
            AbstractC5020z4.a("telemetry", AbstractC4531hj.d);
            Zg zg = Zg.f6313a;
            c4535hn.c = 3;
        }
        Oi oi = Kk.f5990a;
        c4535hn.c = 2;
        Object objA = AbstractC4487g4.a(Kk.f5990a, new Ik(null), c4535hn);
        if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objA = Unit.INSTANCE;
        }
        if (objA != coroutine_suspended) {
            xq xqVar2 = xq.f6826a;
            AbstractC4531hj.c.set(true);
            AbstractC4531hj.b();
            ((C4974xd) AbstractC4674mk.f.getValue()).a(new int[]{2, 1, 100, 151, 150, 152}, AbstractC4531hj.f);
            J4 j42 = AbstractC5020z4.f6856a;
            AbstractC5020z4.a("telemetry", AbstractC4531hj.d);
            Zg zg2 = Zg.f6313a;
            c4535hn.c = 3;
        }
        return coroutine_suspended;
    }
}
