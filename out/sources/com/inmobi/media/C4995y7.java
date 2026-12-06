package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Debug;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.y7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4995y7 {
    public static volatile SignalsConfig.FraudSignals c;
    public static final C4344b2 d;
    public static final C4344b2 e;
    public static final C4344b2 f;
    public static final C4344b2 g;
    public static final C4344b2 h;
    public static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(C4995y7.class, "jailBrokenCache", "getJailBrokenCache()Z", 0)), Reflection.property1(new PropertyReference1Impl(C4995y7.class, "debuggerAttachedCache", "getDebuggerAttachedCache()Z", 0)), Reflection.property1(new PropertyReference1Impl(C4995y7.class, "hookedCache", "getHookedCache()Z", 0)), Reflection.property1(new PropertyReference1Impl(C4995y7.class, "installTimeCache", "getInstallTimeCache()J", 0)), Reflection.property1(new PropertyReference1Impl(C4995y7.class, "installerPackageCache", "getInstallerPackageCache()Ljava/lang/String;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4995y7 f6833a = new C4995y7();

    static {
        Boolean bool = Boolean.FALSE;
        d = new C4344b2(bool, new Function0() { // from class: com.inmobi.media.y7$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C4995y7.f());
            }
        }, 12);
        e = new C4344b2(bool, new Function0() { // from class: com.inmobi.media.y7$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C4995y7.a());
            }
        }, 12);
        f = new C4344b2(bool, new Function0() { // from class: com.inmobi.media.y7$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C4995y7.c());
            }
        }, 12);
        g = new C4344b2(0L, new Function0() { // from class: com.inmobi.media.y7$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(C4995y7.d());
            }
        }, 12);
        h = new C4344b2(null, new Function0() { // from class: com.inmobi.media.y7$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4995y7.e();
            }
        }, 12);
    }

    public static final boolean a() {
        Context context;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        C4995y7 c4995y7 = f6833a;
        SignalsConfig.FraudSignals fraudSignalsB = c;
        if (fraudSignalsB == null) {
            c4995y7.getClass();
            fraudSignalsB = b();
        } else {
            c4995y7.getClass();
        }
        if (!fraudSignalsB.getDebuggerAttachedEnabled() || (context = AbstractC4674mk.f6581a) == null || (packageManager = context.getPackageManager()) == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger() || (applicationInfo.flags & 2) != 0;
    }

    public static SignalsConfig.FraudSignals b() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        return ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getFraud();
    }

    public static final boolean c() {
        Object objM15024constructorimpl;
        C4995y7 c4995y7 = f6833a;
        SignalsConfig.FraudSignals config = c;
        if (config == null) {
            c4995y7.getClass();
            config = b();
        } else {
            c4995y7.getClass();
        }
        if (!config.getHookEnabled()) {
            return false;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            Result.Companion companion = Result.INSTANCE;
            List<String> hookClasses = config.getHookClasses();
            if (!(hookClasses instanceof Collection) || !hookClasses.isEmpty()) {
                Iterator<T> it = hookClasses.iterator();
                while (it.hasNext()) {
                    try {
                        Class.forName((String) it.next(), false, AbstractC4968x7.class.getClassLoader());
                        break;
                    } catch (ClassNotFoundException unused) {
                    } catch (Throwable unused2) {
                    }
                }
            }
            boolean z = AbstractC4968x7.a(config.getProcMapsPath(), config.getHookLibs()) || AbstractC4968x7.b(config.getProcStatusPath());
            objM15024constructorimpl = Result.m15024constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = bool;
        }
        return ((Boolean) objM15024constructorimpl).booleanValue();
    }

    public static final long d() {
        Context context;
        PackageManager packageManager;
        String str;
        C4995y7 c4995y7 = f6833a;
        SignalsConfig.FraudSignals fraudSignalsB = c;
        if (fraudSignalsB == null) {
            c4995y7.getClass();
            fraudSignalsB = b();
        } else {
            c4995y7.getClass();
        }
        if (!fraudSignalsB.getAppInstallTimeEnabled() || (context = AbstractC4674mk.f6581a) == null || (packageManager = context.getPackageManager()) == null || (str = U1.f6197a) == null) {
            return 0L;
        }
        return AbstractC4968x7.a(packageManager, str);
    }

    public static final String e() {
        Context context;
        PackageManager packageManager;
        String str;
        C4995y7 c4995y7 = f6833a;
        SignalsConfig.FraudSignals fraudSignalsB = c;
        if (fraudSignalsB == null) {
            c4995y7.getClass();
            fraudSignalsB = b();
        } else {
            c4995y7.getClass();
        }
        if (!fraudSignalsB.getInstallSourceEnabled() || (context = AbstractC4674mk.f6581a) == null || (packageManager = context.getPackageManager()) == null || (str = U1.f6197a) == null) {
            return null;
        }
        return AbstractC4968x7.b(packageManager, str);
    }

    public static final boolean f() {
        Context context;
        PackageManager pm;
        Object objM15024constructorimpl;
        boolean zExists;
        boolean zExists2;
        C4995y7 c4995y7 = f6833a;
        SignalsConfig.FraudSignals config = c;
        if (config == null) {
            c4995y7.getClass();
            config = b();
        } else {
            c4995y7.getClass();
        }
        boolean z = false;
        if (!config.getJailBrokenEnabled() || (context = AbstractC4674mk.f6581a) == null || (pm = context.getPackageManager()) == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(pm, "pm");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = Build.TAGS;
            if (str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) "test-keys", false, 2, (Object) null)) {
                return true;
            }
            List<String> suPaths = config.getSuPaths();
            if (!(suPaths instanceof Collection) || !suPaths.isEmpty()) {
                for (String str2 : suPaths) {
                    if (str2 == null || StringsKt.isBlank(str2)) {
                        zExists = false;
                    } else {
                        try {
                            zExists = new File(str2).exists();
                        } catch (Throwable unused) {
                            zExists = false;
                        }
                    }
                    if (zExists) {
                        return true;
                    }
                }
            }
            List<String> magiskPaths = config.getMagiskPaths();
            if (!(magiskPaths instanceof Collection) || !magiskPaths.isEmpty()) {
                for (String str3 : magiskPaths) {
                    if (str3 == null || StringsKt.isBlank(str3)) {
                        zExists2 = false;
                    } else {
                        try {
                            zExists2 = new File(str3).exists();
                        } catch (Throwable unused2) {
                            zExists2 = false;
                        }
                    }
                    if (zExists2) {
                        return true;
                    }
                }
            }
            if (AbstractC4968x7.a(config.getSelinuxEnforcePath())) {
                return true;
            }
            List<String> rootPackages = config.getRootPackages();
            if (!(rootPackages instanceof Collection) || !rootPackages.isEmpty()) {
                Iterator<T> it = rootPackages.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    try {
                        pm.getPackageInfo((String) it.next(), 0);
                        z = true;
                        break;
                    } catch (Exception unused3) {
                    }
                }
            }
            objM15024constructorimpl = Result.m15024constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = bool;
        }
        return ((Boolean) objM15024constructorimpl).booleanValue();
    }
}
