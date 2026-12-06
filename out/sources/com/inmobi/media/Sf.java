package com.inmobi.media;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import android.os.SystemClock;
import com.inmobi.media.core.config.models.AdConfig;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Sf {
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static B6 a(ConnectivityManager connectivityManager) {
        long nonValidatedExpiry;
        Network network = connectivityManager.getActiveNetwork();
        if (network == null) {
            return B6.j;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities == null) {
            return B6.j;
        }
        Intrinsics.checkNotNullExpressionValue("Sf", "TAG");
        String str = "Network capabilities: " + networkCapabilities;
        if (!networkCapabilities.hasCapability(12)) {
            return B6.j;
        }
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        if (((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getSkipNetworkValidationFeatureEnabled() || networkCapabilities.hasCapability(16)) {
            return null;
        }
        Network network2 = B5.f5779a;
        Intrinsics.checkNotNullParameter(network, "network");
        AdConfig.CustomNetworkValidation customNetworkValidationA = B5.a();
        if (!(customNetworkValidationA != null ? customNetworkValidationA.getEnabled() : false)) {
            return B6.j;
        }
        long j = B5.d;
        if (j != 0) {
            CoroutineScope coroutineScope = AbstractC4903un.f6756a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            AdConfig.CustomNetworkValidation customNetworkValidationA2 = B5.a();
            if (jElapsedRealtime >= (customNetworkValidationA2 != null ? customNetworkValidationA2.getRefreshDebounceTime() : 1000L)) {
                B5.d = SystemClock.elapsedRealtime();
                if (Intrinsics.areEqual(B5.f5779a, network)) {
                    long j2 = B5.c;
                    CoroutineScope coroutineScope2 = AbstractC4903un.f6756a;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
                    if (B5.b) {
                        AdConfig.CustomNetworkValidation customNetworkValidationA3 = B5.a();
                        nonValidatedExpiry = customNetworkValidationA3 != null ? customNetworkValidationA3.getValidatedExpiry() : UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
                    } else {
                        AdConfig.CustomNetworkValidation customNetworkValidationA4 = B5.a();
                        nonValidatedExpiry = customNetworkValidationA4 != null ? customNetworkValidationA4.getNonValidatedExpiry() : 30000L;
                    }
                    if (jElapsedRealtime2 > nonValidatedExpiry) {
                        if (B5.e.compareAndSet(false, true)) {
                            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.e, null, null, new A5(network, null), 3, null);
                        }
                    }
                }
            }
        }
        if (B5.b) {
            return null;
        }
        return B6.o;
    }

    public static boolean b() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return false;
        }
        try {
            Object systemService = context.getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            if (powerManager != null) {
                return powerManager.isDeviceIdleMode();
            }
            return false;
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue("Sf", "TAG");
            String str = "SDK encountered unexpected error in checking idle mode; " + e.getMessage();
            return false;
        }
    }

    public static B6 a() {
        B6 b6A;
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            try {
                Object systemService = context.getSystemService("connectivity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                b6A = a((ConnectivityManager) systemService);
            } catch (Exception e) {
                Intrinsics.checkNotNullExpressionValue("Sf", "TAG");
                String str = "SDK encountered unexpected error in checking network availability; " + e.getMessage();
                b6A = B6.l;
            }
            if (b6A != null) {
                return b6A;
            }
            if (b()) {
                return B6.i;
            }
            return null;
        }
        return B6.h;
    }
}
