package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.sdk.SdkInitializationListener;
import io.ktor.sse.ServerSentEventKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import okhttp3.Interceptor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Ta {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ta f6183a = new Ta();
    public static final Function1 b = new Function1() { // from class: com.inmobi.media.Ta$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Ta.a((Qa) obj);
        }
    };
    public static volatile Qa c;

    public static final C4493ga a(Qa config) {
        Intrinsics.checkNotNullParameter(config, "config");
        long j = config.e;
        return C4436ea.a(new Interceptor[0], null, new Interceptor[0], new Cm(j, j, j), 2);
    }

    public static LinkedHashMap a(long j, short s) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("latency", Long.valueOf(jElapsedRealtime));
        String str = "Start Latency " + linkedHashMap.get("latency");
        linkedHashMap.put("integrationType", "InMobi");
        linkedHashMap.put("trigger", Short.valueOf(s));
        return linkedHashMap;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static short a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        switch (message.hashCode()) {
            case -1999141320:
                return !message.equals(SdkInitializationListener.INIT_IN_PROGRESS) ? (short) 2415 : (short) 2417;
            case 369358835:
                return !message.equals("SDK could not be initialized; Required dependency could not be found. Please check out documentation and include the required dependency.") ? (short) 2415 : (short) 2412;
            case 1262255152:
                return !message.equals(SdkInitializationListener.MISSING_CONTEXT) ? (short) 2415 : (short) 2410;
            case 1340926338:
                return !message.equals(SdkInitializationListener.ACCOUNT_ID_DIFFERENT) ? (short) 2415 : (short) 2416;
            case 1355769922:
                return !message.equals(SdkInitializationListener.MISSING_WEBVIEW_DEPENDENCY) ? (short) 2415 : (short) 2414;
            case 1364970517:
                return !message.equals("Account id cannot be empty. Please provide a valid account id.") ? (short) 2415 : (short) 2411;
            case 2003546830:
                return !message.equals(SdkInitializationListener.ACCOUNT_ID_MISMATCH) ? (short) 2415 : (short) 2413;
            default:
                return (short) 2415;
        }
    }

    public static void a(Context context, String str, Long l, Short sh) {
        Context applicationContext;
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            applicationContext = AbstractC4674mk.f6581a;
        }
        Context context2 = applicationContext;
        if (context2 != null) {
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new Ra(context2, str, l, sh, null), 3, null);
        } else {
            String str2 = "Init telemetry skipped for " + str + "; reason=missing_context hasInputContext=" + (context != null) + " hasSdkContext=" + (AbstractC4674mk.f6581a != null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:12|(3:91|13|14)|89|68|(2:70|71)(5:72|79|(7:81|(2:57|(1:59))|62|85|63|64|65)|82|83)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:81|(2:57|(1:59))|62|85|63|64|65) */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x025e, code lost:
    
        if (r1 >= 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x027d, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r12 * 1000, r3) == r5) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0298, code lost:
    
        if (r0 != r5) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x029a, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02c9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02cb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02cc, code lost:
    
        r2 = r24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02e1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0298 -> B:89:0x029b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x02cc -> B:78:0x02ce). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, String eventType, Long l, Short sh, ContinuationImpl continuationImpl) throws JSONException {
        Sa sa;
        Qa qa;
        int i;
        int i2;
        Mf mf;
        C4493ga c4493ga;
        int iCoerceAtLeast;
        RootConfig.InitTelemetry initTelemetry;
        Qa qa2;
        C4493ga c4493ga2;
        int i3;
        int i4;
        int i5;
        Object objA;
        if (continuationImpl instanceof Sa) {
            sa = (Sa) continuationImpl;
            int i6 = sa.h;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                sa.h = i6 - Integer.MIN_VALUE;
            } else {
                sa = new Sa(this, continuationImpl);
            }
        }
        Object obj = sa.f;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = sa.h;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            qa = c;
            i = 0;
            if (qa == null) {
                Intrinsics.checkNotNullParameter(context, "context");
                Context applicationContext = context.getApplicationContext();
                ConcurrentHashMap concurrentHashMap = Db.b;
                RootConfig.PreInit preInit = null;
                String string = applicationContext.getSharedPreferences(Cb.a("sdk_pre_init_config"), 0).getString("pre_init_config", null);
                if (string != null) {
                    try {
                        JSONObject jsonObject = new JSONObject(string);
                        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                        Intrinsics.checkNotNullParameter(RootConfig.PreInit.class, "type");
                        preInit = (RootConfig.PreInit) RootConfig.PreInit.class.cast(AbstractC4635lb.a(jsonObject, RootConfig.PreInit.class, null, null));
                    } catch (Exception unused) {
                    }
                }
                if (preInit == null || (initTelemetry = preInit.getInitTelemetry()) == null) {
                    initTelemetry = new RootConfig.InitTelemetry();
                }
                Qa qa3 = new Qa(initTelemetry.getEnabled(), initTelemetry.getTelemetryUrl(), initTelemetry.getMaxRetries(), initTelemetry.getRetryInterval(), initTelemetry.getTimeout());
                c = qa3;
                qa = qa3;
            }
            if (!qa.f6112a) {
                String str = "Init telemetry skipped for " + eventType + "; reason=config_disabled urlBlank=" + StringsKt.isBlank(qa.b) + " maxRetries=" + qa.c + " retryInterval=" + qa.d + " timeout=" + qa.e;
                return Unit.INSTANCE;
            }
            if (StringsKt.isBlank(qa.b)) {
                String str2 = "Init telemetry skipped for " + eventType + "; reason=blank_telemetry_url enabled=" + qa.f6112a + " maxRetries=" + qa.c + " retryInterval=" + qa.d + " timeout=" + qa.e;
                return Unit.INSTANCE;
            }
            String url = qa.b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventType", eventType);
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            jSONObject.put("eventId", string2);
            jSONObject.put("dts", System.currentTimeMillis());
            jSONObject.put("samplingRate", 100);
            jSONObject.put("isTemplateEvent", false);
            if (l != null) {
                jSONObject.put("latency", l.longValue());
            }
            if (sh != null) {
                jSONObject.put("errorCode", Short.valueOf(sh.shortValue()));
            }
            String str3 = AbstractC4674mk.c;
            if (str3 == null) {
                str3 = "";
            }
            i2 = 2;
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("im-accid", str3), TuplesKt.to("version", "4.0.0"), TuplesKt.to("mk-version", AbstractC4702nk.a()), TuplesKt.to("u-appbid", context.getPackageName()), TuplesKt.to("tp", AbstractC4702nk.b));
            String str4 = AbstractC4702nk.f6601a;
            if (str4 != null) {
                mapMutableMapOf.put("tp-v", str4);
            }
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            JSONObject jSONObject2 = new JSONObject(mapMutableMapOf);
            jSONObject2.put("payload", new JSONArray().put(jSONObject));
            String payload = jSONObject2.toString();
            Intrinsics.checkNotNullExpressionValue(payload, "toString(...)");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(payload, "payload");
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("payload", payload));
            JSONObject jSONObjectB = AbstractC5023z7.b();
            if (jSONObjectB != null) {
                mapHashMapOf.put("consentObject", jSONObjectB.toString());
            }
            mf = new Mf(url, null, null, new B7(mapHashMapOf, 0), null, 52);
            c4493ga = (C4493ga) b.invoke(qa);
            iCoerceAtLeast = RangesKt.coerceAtLeast(qa.c, 0);
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i5 = sa.e;
                i3 = sa.d;
                c4493ga2 = sa.c;
                mf = sa.b;
                qa2 = sa.f6161a;
                try {
                    ResultKt.throwOnFailure(obj);
                    objA = obj;
                    i4 = 2;
                } catch (Exception e) {
                    Exception e2 = e;
                    i4 = 2;
                    String str5 = "Init telemetry request failed: " + e2.getMessage();
                    c4493ga = c4493ga2;
                    if (i5 != i3) {
                    }
                    return Unit.INSTANCE;
                }
                Of of = (Of) objA;
                if (AbstractC4846sn.a(of)) {
                    return Unit.INSTANCE;
                }
                String str6 = "Init telemetry request failed: " + of.c() + ServerSentEventKt.SPACE + of.e();
                c4493ga = c4493ga2;
                if (i5 != i3) {
                    i = i5 + 1;
                    i2 = i4;
                    iCoerceAtLeast = i3;
                    qa = qa2;
                    if (i > 0) {
                        long j = qa.d;
                        if (j > 0) {
                            sa.f6161a = qa;
                            sa.b = mf;
                            sa.c = c4493ga;
                            sa.d = iCoerceAtLeast;
                            sa.e = i;
                            sa.h = 1;
                        }
                    }
                    i3 = iCoerceAtLeast;
                    qa2 = qa;
                    i5 = i;
                    c4493ga2 = c4493ga;
                    sa.f6161a = qa2;
                    sa.b = mf;
                    sa.c = c4493ga2;
                    sa.d = i3;
                    sa.e = i5;
                    i4 = i2;
                    sa.h = i4;
                    objA = c4493ga2.f6446a.a(mf, sa);
                }
                return Unit.INSTANCE;
            }
            int i8 = sa.e;
            int i9 = sa.d;
            C4493ga c4493ga3 = sa.c;
            Mf mf2 = sa.b;
            Qa qa4 = sa.f6161a;
            ResultKt.throwOnFailure(obj);
            i2 = 2;
            qa2 = qa4;
            mf = mf2;
            c4493ga2 = c4493ga3;
            i3 = i9;
            i5 = i8;
            sa.f6161a = qa2;
            sa.b = mf;
            sa.c = c4493ga2;
            sa.d = i3;
            sa.e = i5;
            i4 = i2;
            sa.h = i4;
            objA = c4493ga2.f6446a.a(mf, sa);
        }
    }
}
