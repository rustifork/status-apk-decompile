package com.inmobi.media;

import android.app.NotificationManager;
import android.app.usage.StorageStatsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes13.dex */
public final class Y5 {
    public static String d;
    public static final C4344b2 f;
    public static final C4344b2 g;
    public static final String i;
    public static final Pair j;
    public static final String k;
    public static final String l;
    public static final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile boolean f6285n;
    public static volatile long o;
    public static final Lazy p;
    public static final Lazy q;
    public static final Lazy r;
    public static final JSONArray s;
    public static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Y5.class, "maxDeviceVolume", "getMaxDeviceVolume()I", 0)), Reflection.property1(new PropertyReference1Impl(Y5.class, "curDeviceVolume", "getCurDeviceVolume()I", 0)), Reflection.property1(new PropertyReference1Impl(Y5.class, "asyncNetworkInfo", "getAsyncNetworkInfo()Ljava/lang/String;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y5 f6284a = new Y5();
    public static long c = -1;
    public static final String e = "Y5";
    public static final C4344b2 h = new C4344b2("", new Function0() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Y5.a();
        }
    }, true, true);

    static {
        int i2 = 15;
        f = new C4344b2(i2, new Function0() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(Y5.C());
            }
        }, 12);
        g = new C4344b2(i2, new Function0() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(Y5.c());
            }
        }, 8);
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        i = RELEASE;
        j = new Pair("d-api-lev", new StringBuilder().append(Build.VERSION.SDK_INT).toString());
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        k = MANUFACTURER;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        l = MODEL;
        String HARDWARE = Build.HARDWARE;
        Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
        m = HARDWARE;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        p = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Y5.D();
            }
        });
        q = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(Y5.d());
            }
        });
        Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Y5.b();
            }
        });
        r = lazy;
        s = (JSONArray) lazy.getValue();
    }

    public static boolean A() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean B() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public static final int C() {
        Context context = AbstractC4674mk.f6581a;
        Object systemService = context != null ? context.getSystemService("audio") : null;
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 15;
    }

    public static final W5 D() {
        String str;
        f6284a.getClass();
        try {
            Context context = AbstractC4674mk.f6581a;
            if (context == null) {
                return new W5(null, false);
            }
            PackageManager packageManager = context.getPackageManager();
            boolean z = packageManager.getApplicationEnabledSetting("com.android.vending") >= 2;
            try {
                str = packageManager.getPackageInfo("com.android.vending", 0).versionName;
                if (str == null) {
                    str = "";
                }
            } catch (Exception unused) {
                str = null;
            }
            return new W5(str, z);
        } catch (Exception e2) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e2));
            return new W5(null, false);
        }
    }

    public static void E() {
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Y5.F();
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final void F() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            long availableBytes = statFs.getAvailableBytes();
            long availableBytes2 = statFs2.getAvailableBytes() + availableBytes;
            if (Environment.getExternalStorageState().equals("mounted")) {
                availableBytes = availableBytes2;
            }
            c = availableBytes / ((long) 1048576);
        } catch (Exception e2) {
            U9.a(e2);
        }
    }

    public static void G() {
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                Y5.H();
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final void H() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("storagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManager = (StorageStatsManager) systemService;
        Object systemService2 = context.getSystemService("storage");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        Intrinsics.checkNotNullExpressionValue(storageVolumes, "getStorageVolumes(...)");
        long freeBytes = 0;
        for (StorageVolume storageVolume : storageVolumes) {
            try {
                UUID uuidFromString = UUID.fromString(String.valueOf(storageVolume.getUuid()));
                Intrinsics.checkNotNull(uuidFromString);
                if (storageVolume.getState().equals("mounted")) {
                    try {
                        freeBytes += storageStatsManager.getFreeBytes(uuidFromString);
                    } catch (Exception e2) {
                        C4570j3 c4570j3 = new C4570j3(e2);
                        Lazy lazy = Ba.f5784a;
                        Ba.a(c4570j3);
                    }
                }
            } catch (Exception unused) {
            }
        }
        c = freeBytes / ((long) 1048576);
    }

    public static void I() {
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Y5.J();
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final void J() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("storagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManager = (StorageStatsManager) systemService;
        Object systemService2 = context.getSystemService("storage");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        Intrinsics.checkNotNullExpressionValue(storageVolumes, "getStorageVolumes(...)");
        long freeBytes = 0;
        for (StorageVolume storageVolume : storageVolumes) {
            UUID storageUuid = storageVolume.getStorageUuid();
            if (storageUuid != null && storageVolume.getState().equals("mounted")) {
                try {
                    freeBytes += storageStatsManager.getFreeBytes(storageUuid);
                } catch (Exception e2) {
                    C4570j3 c4570j3 = new C4570j3(e2);
                    Lazy lazy = Ba.f5784a;
                    Ba.a(c4570j3);
                }
            }
        }
        c = freeBytes / ((long) 1048576);
    }

    public static void K() {
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Y5.L();
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final void L() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            float blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            float blockCountLong2 = (statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) + blockCountLong;
            if (Environment.getExternalStorageState().equals("mounted")) {
                blockCountLong = blockCountLong2;
            }
            d = new StringBuilder().append(blockCountLong / 1048576).toString();
        } catch (Exception e2) {
            U9.a(e2);
        }
    }

    public static void M() {
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Y5.N();
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final void N() {
        UUID uuidFromString;
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("storagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManager = (StorageStatsManager) systemService;
        Object systemService2 = context.getSystemService("storage");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        Intrinsics.checkNotNullExpressionValue(storageVolumes, "getStorageVolumes(...)");
        long totalBytes = 0;
        for (StorageVolume storageVolume : storageVolumes) {
            String uuid = storageVolume.getUuid();
            if (uuid == null) {
                uuidFromString = StorageManager.UUID_DEFAULT;
                Intrinsics.checkNotNull(uuidFromString);
            } else {
                try {
                    uuidFromString = UUID.fromString(uuid);
                    Intrinsics.checkNotNull(uuidFromString);
                } catch (Exception unused) {
                }
            }
            if (storageVolume.getState().equals("mounted")) {
                try {
                    totalBytes += storageStatsManager.getTotalBytes(uuidFromString);
                } catch (Exception e2) {
                    C4570j3 c4570j3 = new C4570j3(e2);
                    Lazy lazy = Ba.f5784a;
                    Ba.a(c4570j3);
                }
            }
        }
        d = new StringBuilder().append(totalBytes / ((long) 1048576)).toString();
    }

    public static void O() {
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Y5$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Y5.P();
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final void P() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("storagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManager = (StorageStatsManager) systemService;
        Object systemService2 = context.getSystemService("storage");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List<StorageVolume> storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        Intrinsics.checkNotNullExpressionValue(storageVolumes, "getStorageVolumes(...)");
        long totalBytes = 0;
        for (StorageVolume storageVolume : storageVolumes) {
            UUID storageUuid = storageVolume.getStorageUuid();
            if (storageUuid != null && storageVolume.getState().equals("mounted")) {
                try {
                    totalBytes += storageStatsManager.getTotalBytes(storageUuid);
                } catch (Exception e2) {
                    C4570j3 c4570j3 = new C4570j3(e2);
                    Lazy lazy = Ba.f5784a;
                    Ba.a(c4570j3);
                }
            }
        }
        d = new StringBuilder().append(totalBytes / ((long) 1048576)).toString();
    }

    public static final int c() {
        Context context = AbstractC4674mk.f6581a;
        Object systemService = context != null ? context.getSystemService("audio") : null;
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 15;
    }

    public static final boolean d() {
        f6284a.getClass();
        try {
            String FINGERPRINT = Build.FINGERPRINT;
            Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = FINGERPRINT.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase2 = MODEL.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase3 = MANUFACTURER.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase4 = BRAND.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            String DEVICE = Build.DEVICE;
            Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase5 = DEVICE.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            String HARDWARE = Build.HARDWARE;
            Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase6 = HARDWARE.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            String PRODUCT = Build.PRODUCT;
            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase7 = PRODUCT.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
            if (StringsKt.startsWith$default(lowerCase, "generic", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "unknown", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "google_sdk", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "emu", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "Android SDK built for x86", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "Genymotion", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase7, (CharSequence) "sdk", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase7, (CharSequence) "vbox86p", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase7, (CharSequence) "emu", false, 2, (Object) null) || Intrinsics.areEqual(lowerCase6, "goldfish") || Intrinsics.areEqual(lowerCase6, "ranchu") || Intrinsics.areEqual(lowerCase6, "vbox86p") || StringsKt.contains$default((CharSequence) lowerCase6, (CharSequence) "nox", false, 2, (Object) null)) {
                return true;
            }
            if (StringsKt.startsWith$default(lowerCase4, "generic", false, 2, (Object) null)) {
                if (StringsKt.startsWith$default(lowerCase5, "generic", false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String e() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null || !Og.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return "";
        }
        Object systemService = context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            return "";
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e2) {
            Intrinsics.checkNotNullExpressionValue("Y5", "getSimpleName(...)");
            String str = "Error getting network info " + e2;
        }
        return activeNetworkInfo == null ? "" : Build.VERSION.SDK_INT < 28 ? a(activeNetworkInfo) : a(connectivityManager, activeNetworkInfo);
    }

    public static Pair f() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return null;
        }
        return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? new Pair("d-airplane-m", "1") : new Pair("d-airplane-m", "0");
    }

    public static final String g() {
        Y5 y5 = f6284a;
        y5.getClass();
        String str = (String) h.getValue(y5, b[2]);
        return StringsKt.startsWith$default(str, "0", false, 2, (Object) null) ? "carrier" : StringsKt.startsWith$default(str, "1", false, 2, (Object) null) ? "wifi" : "NIL";
    }

    public static Pair h() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            I();
        } else if (i2 >= 26) {
            G();
        } else {
            E();
        }
        if (c != -1) {
            return new Pair("d-av-disk", String.valueOf(c));
        }
        return null;
    }

    public static Pair i() {
        Context context = AbstractC4674mk.f6581a;
        Integer numValueOf = null;
        if (context == null) {
            return null;
        }
        if (AbstractC4487g4.a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) != null) {
            numValueOf = Integer.valueOf((int) ((r0.getIntExtra("level", -1) * 100) / r0.getIntExtra("scale", -1)));
        }
        return new Pair("d-bat-lev", new StringBuilder().append(numValueOf).toString());
    }

    public static Pair j() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return null;
        }
        Object systemService = context.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isPowerSaveMode() ? new Pair("d-bat-sav", "1") : new Pair("d-bat-sav", "0");
    }

    public static Pair k() {
        String str;
        int i2 = Resources.getSystem().getConfiguration().uiMode & 48;
        if (i2 == 16) {
            str = "0";
        } else {
            if (i2 != 32) {
                return null;
            }
            str = "1";
        }
        return new Pair("d-drk-m", str);
    }

    public static Pair l() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return null;
        }
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        try {
            int currentInterruptionFilter = ((NotificationManager) systemService).getCurrentInterruptionFilter();
            return new Pair("d-dnd", (currentInterruptionFilter == 2 || currentInterruptionFilter == 3 || currentInterruptionFilter == 4) ? "1" : "0");
        } catch (Exception unused) {
            return null;
        }
    }

    public static Pair m() {
        try {
            ArrayList arrayList = new ArrayList();
            Context context = AbstractC4674mk.f6581a;
            if (context == null) {
                return null;
            }
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
            Intrinsics.checkNotNullExpressionValue(enabledInputMethodList, "getEnabledInputMethodList(...)");
            Iterator<InputMethodInfo> it = enabledInputMethodList.iterator();
            while (it.hasNext()) {
                List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true);
                Intrinsics.checkNotNullExpressionValue(enabledInputMethodSubtypeList, "getEnabledInputMethodSubtypeList(...)");
                for (InputMethodSubtype inputMethodSubtype : enabledInputMethodSubtypeList) {
                    if (Intrinsics.areEqual(inputMethodSubtype.getMode(), "keyboard")) {
                        String languageTag = inputMethodSubtype.getLanguageTag();
                        Intrinsics.checkNotNullExpressionValue(languageTag, "getLanguageTag(...)");
                        String language = languageTag.length() > 0 ? Locale.forLanguageTag(inputMethodSubtype.getLanguageTag()).getLanguage() : new Locale(inputMethodSubtype.getLocale()).getLanguage();
                        Intrinsics.checkNotNull(language);
                        if (language.length() > 0) {
                            arrayList.add(language);
                        }
                    }
                }
            }
            return new Pair("d-key-lang", new JSONArray((Collection) arrayList).toString());
        } catch (Exception unused) {
            return new Pair("d-key-lang", new JSONArray((Collection) CollectionsKt.emptyList()).toString());
        }
    }

    public static int n() {
        String strE = e();
        if (StringsKt.startsWith$default(strE, "0", false, 2, (Object) null)) {
            return 0;
        }
        return StringsKt.startsWith$default(strE, "1", false, 2, (Object) null) ? 1 : 2;
    }

    public static final String o() {
        f6284a.getClass();
        int iN = n();
        return iN != 0 ? iN != 1 ? "NIL" : "wifi" : "carrier";
    }

    public static HashMap p() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        boolean enabled = ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getBts().getEnabled();
        HashMap map = new HashMap();
        if (enabled) {
            map.put("d-t1", s.toString());
            return map;
        }
        String TAG = e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        return map;
    }

    public static Pair q() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            O();
        } else if (i2 >= 26) {
            M();
        } else {
            K();
        }
        String str = d;
        if (str != null) {
            return new Pair("d-tot-disk", str);
        }
        return null;
    }

    public static boolean r() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static boolean s() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean t() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean u() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean v() {
        return Build.VERSION.SDK_INT >= 36;
    }

    public static boolean w() {
        return true;
    }

    public static boolean x() {
        return true;
    }

    public static boolean y() {
        return true;
    }

    public static boolean z() {
        return true;
    }

    public final int a(Context context, boolean z) {
        if (context == null || z) {
            return 0;
        }
        C4344b2 c4344b2 = g;
        KProperty[] kPropertyArr = b;
        int iIntValue = ((Number) c4344b2.getValue(this, kPropertyArr[1])).intValue();
        int iIntValue2 = ((Number) f.getValue(this, kPropertyArr[0])).intValue();
        if (iIntValue2 > 0) {
            return (iIntValue * 100) / iIntValue2;
        }
        Intrinsics.checkNotNullExpressionValue("Y5", "getSimpleName(...)");
        return 0;
    }

    public final HashMap b(boolean z) {
        int iAvailableProcessors;
        HashMap map = new HashMap();
        map.put("os-v", i);
        map.put("d-brand-name", Build.BRAND);
        map.put("d-manufacturer-name", k);
        map.put("d-model-name", l);
        map.put("d-nettype-raw", e());
        String string = Locale.getDefault().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        map.put("d-localization", string);
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        map.put("d-language", language);
        map.put("d-devicemachinehw", m);
        if (System.currentTimeMillis() >= o) {
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
            SignalsConfig signalsConfig = (SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class);
            o = (((long) signalsConfig.getLowMemoryFreq()) * 1000) + System.currentTimeMillis();
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new X5(null), 3, null);
        }
        map.put("d-lowmem", String.valueOf(f6285n));
        try {
            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        } catch (Exception e2) {
            Lazy lazy = Ba.f5784a;
            U9.a(e2);
            iAvailableProcessors = 0;
        }
        map.put("d-pcount", String.valueOf(iAvailableProcessors));
        map.put("d-emu", String.valueOf(((Boolean) q.getValue()).booleanValue()));
        Lazy lazy2 = p;
        map.put("d-ps-disabled", String.valueOf(((W5) lazy2.getValue()).f6241a));
        String str = ((W5) lazy2.getValue()).b;
        if (str == null) {
            str = "N/A";
        }
        map.put("d-ps-v", str);
        map.put("d-media-volume", String.valueOf(a(AbstractC4674mk.f6581a, z)));
        return map;
    }

    public static final String a() {
        f6284a.getClass();
        return e();
    }

    public static String a(NetworkInfo networkInfo) {
        int type = networkInfo.getType();
        int subtype = networkInfo.getSubtype();
        if (type == 0) {
            return type + com.amazon.a.a.o.b.f.c + subtype;
        }
        if (type != 1) {
            return String.valueOf(type);
        }
        return "1";
    }

    public static String a(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return "";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "0|" + networkInfo.getSubtype();
        }
        if (networkCapabilities.hasTransport(1)) {
            return "1";
        }
        if (networkCapabilities.hasTransport(2)) {
            return "7";
        }
        if (networkCapabilities.hasTransport(3)) {
            return "9";
        }
        if (networkCapabilities.hasTransport(4)) {
            return "17";
        }
        if (networkCapabilities.hasTransport(5)) {
            return "10";
        }
        return networkCapabilities.hasTransport(6) ? "11" : "8";
    }

    public final HashMap a(boolean z) {
        HashMap map = new HashMap();
        try {
            map.putAll(b(z));
            map.putAll(p());
            return map;
        } catch (Exception e2) {
            Intrinsics.checkNotNullExpressionValue("Y5", "getSimpleName(...)");
            String str = "SDK encountered unexpected error in getting device info; " + e2.getMessage();
            return map;
        }
    }

    public static final JSONArray b() {
        f6284a.getClass();
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            try {
                J4 j4 = AbstractC5020z4.f6856a;
                Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
                SignalsConfig signalsConfig = (SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class);
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "boot_time");
                Intrinsics.checkNotNullParameter("bt", "key");
                JSONArray jSONArray = new JSONArray(dbA.f5821a.getString("bt", "[]"));
                long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                Long lValueOf = jSONArray.length() > 0 ? Long.valueOf(jSONArray.optLong(jSONArray.length() - 1, 0L)) : null;
                if (lValueOf != null) {
                    if (Math.abs(lValueOf.longValue() - jCurrentTimeMillis) <= ((long) signalsConfig.getBts().getThreshold()) * 1000) {
                        return jSONArray;
                    }
                }
                jSONArray.put(jCurrentTimeMillis);
                while (jSONArray.length() > 0 && jSONArray.length() > signalsConfig.getBts().getMaxEntries()) {
                    jSONArray.remove(0);
                }
                dbA.a("bt", jSONArray.toString(), true);
                return jSONArray;
            } catch (Exception e2) {
                Lazy lazy = Ba.f5784a;
                U9.a(e2);
            }
        }
        return new JSONArray();
    }
}
