package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.inmobi.media.core.config.models.TelemetryConfig;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Oj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ij f6079a;
    public long b;
    public long c;
    public int d;
    public int e;
    public final AtomicInteger f;
    public final AtomicBoolean g;
    public long h;

    public Oj(Ij renderViewMetaData) {
        Intrinsics.checkNotNullParameter(renderViewMetaData, "renderViewMetaData");
        this.f6079a = renderViewMetaData;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(TelemetryConfig.class, "clazz");
        TelemetryConfig telemetryConfig = (TelemetryConfig) AbstractC5020z4.f6856a.a(TelemetryConfig.class);
        Nj nj = renderViewMetaData.k;
        this.f = new AtomicInteger(nj != null ? nj.f6059a : telemetryConfig.getMaxTemplateEvents());
        this.g = new AtomicBoolean(false);
    }

    public final void a(int i) {
        short s;
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Db.b;
            Db dbA = Cb.a(context, "im_telemetry_prefs");
            String str = U1.b;
            if (str == null) {
                str = "unknown";
            }
            Intrinsics.checkNotNullParameter("last_app_version", "key");
            if (Intrinsics.areEqual(dbA.f5821a.getString("last_app_version", null), str)) {
                String str2 = "App version unchanged: " + str;
                return;
            }
            Map mapA = a();
            switch (i) {
                case 8800:
                    s = 2365;
                    break;
                case 8801:
                default:
                    s = (short) i;
                    break;
                case 8802:
                    s = 2366;
                    break;
                case 8803:
                    s = 2367;
                    break;
                case 8804:
                    s = 2368;
                    break;
            }
            mapA.put("errorCode", Short.valueOf(s));
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("VideoPlayerNotSupported", mapA, EnumC4704nm.f6602a);
            dbA.a("last_app_version", str, false);
        }
    }

    public final void b() {
        String strA = a("WebViewLoadCalled");
        this.c = SystemClock.elapsedRealtime();
        Map mapA = a();
        if (Intrinsics.areEqual(strA, "CompanionWebViewLoadCalled")) {
            long j = this.b;
            CoroutineScope coroutineScope = AbstractC4903un.f6756a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        } else {
            C4824s1 c4824s1 = this.f6079a.j;
            if (c4824s1 != null) {
                long j2 = c4824s1.f6698a.c;
                CoroutineScope coroutineScope2 = AbstractC4903un.f6756a;
                mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
            }
        }
        mapA.put(UnifiedMediationParams.KEY_CREATIVE_ID, this.f6079a.g);
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b(strA, mapA, EnumC4704nm.f6602a);
    }

    public final void b(String priority) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Map mapA = a();
        mapA.put("trigger", priority + "_0");
        AbstractC4868th.a("PingStarted", mapA);
    }

    public final void a(String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (this.g.get()) {
            return;
        }
        if (this.f.decrementAndGet() <= 0) {
            this.g.set(true);
            Map mapA = a();
            long j = this.c;
            CoroutineScope coroutineScope = AbstractC4903un.f6756a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("TemplateEventDropped", mapA, EnumC4704nm.f6602a);
            return;
        }
        if (str != null) {
            try {
            } catch (JSONException e) {
                Log.e(C4589jm.c, "Error parsing JSON: " + e);
            }
            if (new JSONObject(str).length() == 0) {
                str = null;
            }
        }
        String str2 = this.f6079a.l;
        if (str2 == null) {
            str2 = "";
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("trigger", str2), TuplesKt.to("plType", String.valueOf(this.f6079a.f5943a.f)), TuplesKt.to("impressionId", this.f6079a.c), TuplesKt.to("markupType", this.f6079a.b), TuplesKt.to("networkType", Y5.g()));
        if (str != null) {
            mapMutableMapOf.put("payload", str);
        }
        if (this.f6079a.d.length() > 0) {
            mapMutableMapOf.put("metadataBlob", this.f6079a.d);
        }
        C4589jm.b(eventType, mapMutableMapOf, EnumC4704nm.b);
    }

    public final void a(boolean z, short s) {
        String strA = a("WebViewRenderProcessGoneEvent");
        String str = this.f6079a.l;
        if (str == null) {
            str = "";
        }
        Pair pair = TuplesKt.to("trigger", str);
        long j = this.c;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        Map mapMutableMapOf = MapsKt.mutableMapOf(pair, TuplesKt.to("latency", Long.valueOf(SystemClock.elapsedRealtime() - j)), TuplesKt.to("source", "render_view_" + this.f6079a.f5943a.e), TuplesKt.to("isCrashed", Boolean.valueOf(z)), TuplesKt.to(UnifiedMediationParams.KEY_CREATIVE_ID, this.f6079a.g), TuplesKt.to("errorCode", Short.valueOf(s)));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b(strA, mapMutableMapOf, EnumC4704nm.f6602a);
    }

    public final void a(long j, Short sh) {
        Map mapA = a();
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        if (sh != null) {
            mapA.put("errorCode", Short.valueOf(sh.shortValue()));
        }
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("HtmlUrlPrefetchCompleted", mapA, EnumC4704nm.f6602a);
    }

    public final void a(int i, String priority, short s) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Map mapA = a();
        mapA.put("errorCode", Short.valueOf(s));
        mapA.put("trigger", priority + "_" + i);
        AbstractC4868th.a("PingFailed", mapA);
    }

    public final void a(int i, long j, String priority) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Map mapA = a();
        mapA.put("trigger", priority + "_" + i);
        mapA.put("latency", Long.valueOf(j));
        AbstractC4868th.a("PingSuccess", mapA);
    }

    public final void a(short s) {
        Map mapA = a();
        mapA.put("errorCode", Short.valueOf(s));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("RewardFailed", mapA, EnumC4704nm.f6602a);
    }

    public final Map a() {
        String str = this.f6079a.l;
        if (str == null) {
            str = "";
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("trigger", str), TuplesKt.to("plType", String.valueOf(this.f6079a.f5943a.f)), TuplesKt.to("plId", String.valueOf(this.f6079a.f5943a.f6808a)), TuplesKt.to("adType", String.valueOf(this.f6079a.f5943a.e)), TuplesKt.to("markupType", this.f6079a.b), TuplesKt.to("networkType", Y5.g()), TuplesKt.to("retryCount", String.valueOf(this.f6079a.e)), TuplesKt.to("creativeType", this.f6079a.f), TuplesKt.to(UnifiedMediationParams.KEY_CREATIVE_ID, this.f6079a.g), TuplesKt.to("adPosition", String.valueOf(this.f6079a.i)), TuplesKt.to("isRewarded", String.valueOf(this.f6079a.h)), TuplesKt.to("impressionId", this.f6079a.c));
        if (this.f6079a.d.length() > 0) {
            mapMutableMapOf.put("metadataBlob", this.f6079a.d);
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String a(String str) {
        if (Intrinsics.areEqual(this.f6079a.l, "default")) {
            return str;
        }
        switch (str.hashCode()) {
            case -1395724590:
                return !str.equals("PageStarted") ? str : "CompanionWebViewPageStarted";
            case -81019210:
                return !str.equals("FireAdFailed") ? str : "CompanionFireAdFailed";
            case 147127306:
                return !str.equals("FireAdReady") ? str : "CompanionFireAdReady";
            case 260281564:
                return !str.equals("WebViewLoadCalled") ? str : "CompanionWebViewLoadCalled";
            case 520950289:
                return !str.equals("WebViewLoadFinished") ? str : "CompanionWebViewLoadFinished";
            case 570988141:
                return !str.equals("RenderProcessResponsive") ? str : "RenderProcessResponsive";
            case 1001819046:
                return !str.equals("RenderProcessUnResponsive") ? str : "CompanionRenderProcessUnResponsive";
            default:
                return str;
        }
    }
}
