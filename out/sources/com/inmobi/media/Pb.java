package com.inmobi.media;

import android.os.SystemClock;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.hermes.intl.Constants;
import com.inmobi.media.core.config.models.TelemetryConfig;
import io.bidmachine.util.network.NetworkUtils;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Pb {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String telemetryEventName, Yb yb, String reason, Long l) {
        Integer numValueOf;
        int i;
        Intrinsics.checkNotNullParameter(telemetryEventName, "telemetryEventName");
        if (yb != null) {
            if (reason != null) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                switch (reason.hashCode()) {
                    case -1519854342:
                        i = !reason.equals("PAGE_COMMIT_VISIBLE") ? 0 : 2404;
                        break;
                    case -404561643:
                        if (reason.equals("LOADER_TIMEOUT")) {
                            i = 2405;
                            break;
                        }
                        break;
                    case -229348854:
                        if (reason.equals("RECEIVED_ERROR")) {
                            i = 2403;
                            break;
                        }
                        break;
                    case 433141802:
                        if (reason.equals("UNKNOWN")) {
                            i = 2407;
                            break;
                        }
                        break;
                    case 1893734552:
                        if (reason.equals("RENDER_PROCESS_GONE")) {
                            i = 2401;
                            break;
                        }
                        break;
                    case 2032004239:
                        if (reason.equals("RECEIVED_HTTP_ERROR")) {
                            i = 2402;
                            break;
                        }
                        break;
                    case 2109630258:
                        if (reason.equals("ACTIVITY_STOP")) {
                            i = 2406;
                            break;
                        }
                        break;
                }
                numValueOf = Integer.valueOf(i);
            } else {
                numValueOf = null;
            }
            LinkedHashMap linkedHashMapA = a(yb, numValueOf);
            if (l != null) {
                linkedHashMapA.put("latency", Long.valueOf(l.longValue()));
            }
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new Ob(linkedHashMapA, telemetryEventName, null), 3, null);
        }
    }

    public static void a(Mb funnelState, Yb yb, Integer num, Function2 function2) {
        Intrinsics.checkNotNullParameter(funnelState, "funnelState");
        if (yb == null || funnelState.c <= yb.e) {
            return;
        }
        LinkedHashMap linkedHashMapA = a(yb, num);
        long j = yb.d;
        if (j != 0) {
            CoroutineScope coroutineScope = AbstractC4903un.f6756a;
            linkedHashMapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        yb.e = funnelState.c;
        BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new Nb(linkedHashMapA, funnelState, null), 3, null);
        int i = yb.c;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(TelemetryConfig.class, "clazz");
        if (i > ((TelemetryConfig) AbstractC5020z4.f6856a.a(TelemetryConfig.class)).getLpConfig().getMaxFunnelsToTrackPerAd() || function2 == null) {
            return;
        }
        String str = funnelState.b;
        String str2 = yb.f;
        if (str2 == null) {
            str2 = yb.f6290a.i;
        }
        function2.invoke(str, MapsKt.mapOf(TuplesKt.to("$OPENMODE", str2), TuplesKt.to("$URLTYPE", yb.b)));
    }

    public static String a(String str) {
        if (str == null || str.length() == 0 || !StringsKt.contains$default((CharSequence) str, (CharSequence) "://", false, 2, (Object) null)) {
            return Constants.COLLATION_INVALID;
        }
        if (StringsKt.startsWith(str, "inmobideeplink://", true)) {
            return "inmobideeplink";
        }
        if (StringsKt.startsWith(str, "inmobinativebrowser://", true)) {
            return "inmobinativebrowser";
        }
        if (StringsKt.startsWith(str, "https://", true)) {
            return "https";
        }
        if (StringsKt.startsWith(str, "http://", true)) {
            return "http";
        }
        return StringsKt.startsWith(str, "market://", true) ? NetworkUtils.PROTOCOL_MARKET : SDKConstants.PARAM_TOURNAMENTS_DEEPLINK;
    }

    public static LinkedHashMap a(Yb yb, Integer num) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("plType", yb.f6290a.c);
        linkedHashMap.put("impressionId", yb.f6290a.b);
        linkedHashMap.put("plId", Long.valueOf(yb.f6290a.f6310a));
        linkedHashMap.put("adType", yb.f6290a.d);
        linkedHashMap.put("markupType", yb.f6290a.e);
        linkedHashMap.put("creativeType", yb.f6290a.f);
        linkedHashMap.put("metadataBlob", yb.f6290a.g);
        linkedHashMap.put("isRewarded", Boolean.valueOf(yb.f6290a.h));
        String str = yb.f;
        if (str == null) {
            str = yb.f6290a.i;
        }
        linkedHashMap.put("trigger", str);
        linkedHashMap.put("urlType", yb.b);
        if (num != null) {
            linkedHashMap.put("errorCode", num);
        }
        return linkedHashMap;
    }
}
