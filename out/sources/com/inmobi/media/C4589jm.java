package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.media.core.config.models.TelemetryConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4589jm implements Ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4589jm f6516a = new C4589jm();
    public static final Mutex b = MutexKt.Mutex$default(false, 1, null);
    public static final String c;
    public static final List d;
    public static final Lazy e;
    public static final AtomicBoolean f;
    public static M6 g;
    public static volatile C4956wm h;
    public static final Function1 i;
    public static C4845sm j;

    static {
        Intrinsics.checkNotNullExpressionValue("jm", "getSimpleName(...)");
        c = "jm";
        List listMutableListOf = CollectionsKt.mutableListOf("AdLoadCalled", "AdLoadDroppedAtSDK", "AdLoadSuccessful", "AdLoadFailed", "ServerFill", "ServerNoFill", "ServerError", "AssetDownloaded", "AdShowCalled", "AdShowSuccessful", "AdShowFailed", "AdGetSignalsCalled", "AdRequestPayloadCalled", "AdGetSignalsSucceeded", "AdGetSignalsFailed", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "ParseSuccess", "PageStarted", "WebViewLoadFinished", "FireAdReady", "WebViewLoadCalled", "FireAdFailed", "ResourceCacheMiss", "ResourceCacheHit", "ResourceDiskCacheFileMissing", "ResourceDiskCacheFileEvicted", "LowAvailableSpaceForCache", "WebViewRenderProcessGoneEvent", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed", "ImmersiveNotSupported", "AdNotReady", "IAPFetchFailed", "BillingClientConnectionError", "PingFailed", "PingStarted", "PingSuccess", "CompanionWebViewLoadCalled", "CompanionWebViewLoadFailed", "CompanionFireAdReady", "CompanionFireAdFailed", "CompanionWebViewPageStarted", "CompanionWebViewLoadFinished", "AttachedToWindow", "BannerDetachReleased", "BannerDetachObserved", "VideoLoadStarted", "VideoLoadSuccess", "VideoLoadFailure", "VideoStart", "VideoFirstQuartile", "VideoSecondQuartile", "VideoThirdQuartile", "VideoComplete", "VideoDestroyed", "HtmlUrlPrefetchStarted", "HtmlUrlPrefetchCompleted", "InAppBrowserLoaderShown", "InAppBrowserLoaderHidden", "SynapseInit", "SynapsePushSuccess", "SynapsePushFailure", "SynapsePushAborted", "SynapseCollectorTriggered", "SynapseCollectorCompleted", "AppActivityAnalyticsFailure", "RewardReceived", "RewardDelivered", "RewardFailed");
        d = listMutableListOf;
        e = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.jm$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4589jm.c();
            }
        });
        f = new AtomicBoolean(false);
        C4561im c4561im = new C4561im();
        i = new Function1() { // from class: com.inmobi.media.jm$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4589jm.a((C4458f3) obj);
            }
        };
        TelemetryConfig telemetryConfigB = b();
        h = new C4956wm(new C4648lm(telemetryConfigB.getEnabled(), telemetryConfigB.getAssetReporting().isImageEnabled(), telemetryConfigB.getAssetReporting().isGifEnabled(), telemetryConfigB.getAssetReporting().isVideoEnabled(), telemetryConfigB.getDisableAllGeneralEvents(), telemetryConfigB.getPriorityEventsList(), telemetryConfigB.getSamplingFactor()), CollectionsKt.toList(listMutableListOf));
        AbstractC5020z4.a("telemetry", c4561im);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Unit a(C4458f3 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i2 = it.f6425a;
        if (i2 != 1 && i2 != 2) {
            switch (i2) {
                case 150:
                    C4845sm c4845sm = j;
                    if (c4845sm != null) {
                        Map map = it.c;
                        Object obj = map != null ? map.get("data") : null;
                        c4845sm.a("CrashEventOccurred", obj instanceof C4884u5 ? (C4884u5) obj : null);
                    }
                    break;
                case 151:
                    C4845sm c4845sm2 = j;
                    if (c4845sm2 != null) {
                        Map map2 = it.c;
                        Object obj2 = map2 != null ? map2.get("data") : null;
                        C4652lq c4652lq = obj2 instanceof C4652lq ? (C4652lq) obj2 : null;
                        if (c4652lq != null && AbstractC4903un.a(c4652lq)) {
                            Y5.f6284a.getClass();
                            if (!Y5.t()) {
                                c4845sm2.a("MainThreadBlockedEvent", c4652lq);
                            }
                        }
                    }
                    break;
                case 152:
                    C4845sm c4845sm3 = j;
                    if (c4845sm3 != null) {
                        Map map3 = it.c;
                        Object obj3 = map3 != null ? map3.get("data") : null;
                        c4845sm3.a(obj3 instanceof T1 ? (T1) obj3 : null);
                    }
                    break;
                default:
                    String str = "unwanted event received - " + i2;
                    break;
            }
        } else {
            f.set(false);
            M6 m6 = g;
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
            g = null;
            j = null;
            ((C4974xd) AbstractC4674mk.f.getValue()).a(i);
        }
        return Unit.INSTANCE;
    }

    public static final void b(String eventType, Map keyValueMap, EnumC4704nm telemetryEventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(keyValueMap, "keyValueMap");
        Intrinsics.checkNotNullParameter(telemetryEventType, "telemetryEventType");
        BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4534hm(eventType, keyValueMap, telemetryEventType, null), 3, null);
    }

    public static final C4789qm c() {
        return new C4789qm(T9.b());
    }

    public static TelemetryConfig b() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(TelemetryConfig.class, "clazz");
        return (TelemetryConfig) AbstractC5020z4.f6856a.a(TelemetryConfig.class);
    }

    public static boolean a(String eventType, Map keyValueMap, EnumC4704nm telemetryEventType) {
        boolean zA;
        C4956wm c4956wm = h;
        if (c4956wm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTelemetryValidator");
            c4956wm = null;
        }
        c4956wm.getClass();
        Intrinsics.checkNotNullParameter(telemetryEventType, "telemetryEventType");
        Intrinsics.checkNotNullParameter(keyValueMap, "keyValueMap");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (c4956wm.f6801a.f6560a) {
            int iOrdinal = telemetryEventType.ordinal();
            if (iOrdinal == 0) {
                zA = c4956wm.b.a(eventType, keyValueMap);
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                zA = true;
            }
        } else {
            zA = false;
        }
        return !zA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0120, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C4817rm c4817rm, ContinuationImpl continuationImpl) {
        C4477fm c4477fm;
        C4817rm c4817rm2;
        int i2;
        int i3;
        String str;
        Object objA;
        int iA;
        if (continuationImpl instanceof C4477fm) {
            c4477fm = (C4477fm) continuationImpl;
            int i4 = c4477fm.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4477fm.e = i4 - Integer.MIN_VALUE;
            } else {
                c4477fm = new C4477fm(this, continuationImpl);
            }
        }
        Object obj = c4477fm.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c4477fm.e;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            int maxEventsToPersist = b().getMaxEventsToPersist();
            C4789qm c4789qm = (C4789qm) e.getValue();
            c4477fm.f6438a = c4817rm;
            c4477fm.b = maxEventsToPersist;
            c4477fm.e = 1;
            Object objA2 = c4789qm.a(c4477fm);
            if (objA2 != coroutine_suspended) {
                c4817rm2 = c4817rm;
                i2 = maxEventsToPersist;
                obj = objA2;
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            i2 = c4477fm.b;
            c4817rm2 = c4477fm.f6438a;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            i3 = c4477fm.b;
            c4817rm2 = c4477fm.f6438a;
            ResultKt.throwOnFailure(obj);
            String str2 = "deletedEvents: " + i3;
            iA = AbstractC4733om.a() + i3;
            if (iA != -1) {
                AbstractC4733om.b = iA;
                Db db = AbstractC4733om.f6623a;
                if (db != null) {
                    ConcurrentHashMap concurrentHashMap = Db.b;
                    db.a("count", iA, false);
                }
            }
            C4789qm c4789qm2 = (C4789qm) e.getValue();
            c4477fm.f6438a = null;
            c4477fm.e = 3;
            S9 s9 = c4789qm2.b;
            String str3 = c4789qm2.f5840a;
            c4817rm2.getClass();
            ContentValues contentValues = new ContentValues();
            contentValues.put("eventType", c4817rm2.f5858a);
            str = c4817rm2.b;
            if (str == null) {
                str = "";
            }
            contentValues.put("payload", str);
            contentValues.put("eventSource", c4817rm2.e);
            contentValues.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(c4817rm2.c));
            objA = s9.a(str3, contentValues, 4, c4477fm);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objA = Unit.INSTANCE;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        int i6 = (iIntValue + 1) - i2;
        String str4 = "Current event count: " + iIntValue + ", Max events allowed: " + i2 + ", Overflow count: " + i6;
        if (i6 > 0) {
            C4789qm c4789qm3 = (C4789qm) e.getValue();
            c4477fm.f6438a = c4817rm2;
            c4477fm.b = i6;
            c4477fm.e = 2;
            if (c4789qm3.a(i6, (ContinuationImpl) c4477fm) != coroutine_suspended) {
                i3 = i6;
                String str22 = "deletedEvents: " + i3;
                iA = AbstractC4733om.a() + i3;
                if (iA != -1) {
                }
                C4789qm c4789qm22 = (C4789qm) e.getValue();
                c4477fm.f6438a = null;
                c4477fm.e = 3;
                S9 s92 = c4789qm22.b;
                String str32 = c4789qm22.f5840a;
                c4817rm2.getClass();
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("eventType", c4817rm2.f5858a);
                str = c4817rm2.b;
                if (str == null) {
                }
                contentValues2.put("payload", str);
                contentValues2.put("eventSource", c4817rm2.e);
                contentValues2.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(c4817rm2.c));
                objA = s92.a(str32, contentValues2, 4, c4477fm);
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                }
            }
        } else {
            C4789qm c4789qm222 = (C4789qm) e.getValue();
            c4477fm.f6438a = null;
            c4477fm.e = 3;
            S9 s922 = c4789qm222.b;
            String str322 = c4789qm222.f5840a;
            c4817rm2.getClass();
            ContentValues contentValues22 = new ContentValues();
            contentValues22.put("eventType", c4817rm2.f5858a);
            str = c4817rm2.b;
            if (str == null) {
            }
            contentValues22.put("payload", str);
            contentValues22.put("eventSource", c4817rm2.e);
            contentValues22.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(c4817rm2.c));
            objA = s922.a(str322, contentValues22, 4, c4477fm);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            }
        }
        return coroutine_suspended;
    }

    public final void a() {
        if (f.get()) {
            D6 eventConfig = b().getEventConfig();
            eventConfig.k = b().getTelemetryUrl();
            M6 m6 = g;
            if (m6 == null) {
                g = new M6("telemetry", (C4789qm) e.getValue(), this, eventConfig, this);
            } else {
                Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
                m6.i = eventConfig;
            }
            M6 m62 = g;
            if (m62 != null) {
                m62.a(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        C4421dm c4421dm;
        if (continuationImpl instanceof C4421dm) {
            c4421dm = (C4421dm) continuationImpl;
            int i2 = c4421dm.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4421dm.c = i2 - Integer.MIN_VALUE;
            } else {
                c4421dm = new C4421dm(this, continuationImpl);
            }
        }
        Object objA = c4421dm.f6401a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4421dm.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            C4789qm c4789qm = (C4789qm) e.getValue();
            c4421dm.c = 1;
            objA = c4789qm.a(c4421dm);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        if (((Number) objA).intValue() > 0) {
            a();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.inmobi.media.Ng
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        C4449em c4449em;
        int iA;
        char c2;
        char c3;
        char c4;
        String string;
        if (continuation instanceof C4449em) {
            c4449em = (C4449em) continuation;
            int i2 = c4449em.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4449em.c = i2 - Integer.MIN_VALUE;
            } else {
                c4449em = new C4449em(this, (ContinuationImpl) continuation);
            }
        }
        Object objB = c4449em.f6418a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4449em.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            Y5.f6284a.getClass();
            if (Y5.n() == 1) {
                iA = b().getWifiConfig().a();
            } else {
                iA = b().getMobileConfig().a();
            }
            C4789qm c4789qm = (C4789qm) e.getValue();
            c4449em.c = 1;
            objB = c4789qm.b(iA, c4449em);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        List<C4817rm> mutableList = CollectionsKt.toMutableList((Collection) objB);
        if (a("DatabaseMaxLimitReachedV2", MapsKt.emptyMap(), EnumC4704nm.f6602a) || AbstractC4733om.a() <= 0) {
            c2 = 1;
            c3 = 4;
            c4 = 3;
        } else {
            String str = "Adding DB max limit reached event with missed events count: " + AbstractC4733om.a();
            int iA2 = AbstractC4733om.a();
            C4817rm c4817rm = new C4817rm("DatabaseMaxLimitReachedV2", null, "sdk");
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            c2 = 1;
            c3 = 4;
            c4 = 3;
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("eventId", string2), TuplesKt.to("eventType", "DatabaseMaxLimitReachedV2"), TuplesKt.to("samplingRate", 100), TuplesKt.to("isTemplateEvent", Boolean.FALSE), TuplesKt.to("eventLostCount", Integer.valueOf(iA2)));
            Intrinsics.checkNotNull(mapHashMapOf, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            String payload = new JSONObject(mapHashMapOf).toString();
            Intrinsics.checkNotNullExpressionValue(payload, "toString(...)");
            Intrinsics.checkNotNullParameter(payload, "payload");
            c4817rm.b = payload;
            AbstractC4733om.c = Boxing.boxInt(c4817rm.d);
            mutableList.add(c4817rm);
        }
        if (mutableList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            arrayList.add(Boxing.boxInt(((C4817rm) it.next()).d));
        }
        try {
            String str2 = AbstractC4674mk.c;
            if (str2 == null) {
                str2 = "";
            }
            Pair pair = TuplesKt.to("im-accid", str2);
            Pair pair2 = TuplesKt.to("version", "4.0.0");
            Pair pair3 = TuplesKt.to("mk-version", AbstractC4702nk.a());
            Pair pair4 = TuplesKt.to("u-appbid", U1.f6197a);
            Pair pair5 = TuplesKt.to("tp", AbstractC4702nk.b);
            Pair[] pairArr = new Pair[5];
            pairArr[0] = pair;
            pairArr[c2] = pair2;
            pairArr[2] = pair3;
            pairArr[c4] = pair4;
            pairArr[c3] = pair5;
            Map mapMutableMapOf = MapsKt.mutableMapOf(pairArr);
            String str3 = AbstractC4702nk.f6601a;
            if (str3 != null) {
                mapMutableMapOf.put("tp-v", str3);
            }
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            JSONObject jSONObject = new JSONObject(mapMutableMapOf);
            JSONArray jSONArray = new JSONArray();
            for (C4817rm c4817rm2 : mutableList) {
                String str4 = c4817rm2.b;
                if (str4 == null) {
                    str4 = "";
                }
                if (StringsKt.trim((CharSequence) str4).toString().length() > 0) {
                    String str5 = c4817rm2.b;
                    if (str5 == null) {
                        str5 = "";
                    }
                    JSONObject jSONObject2 = new JSONObject(str5);
                    jSONObject2.put("dts", c4817rm2.c);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("payload", jSONArray);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        if (string != null) {
            return new F6(string, arrayList);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(ContinuationImpl continuationImpl) {
        C4505gm c4505gm;
        if (continuationImpl instanceof C4505gm) {
            c4505gm = (C4505gm) continuationImpl;
            int i2 = c4505gm.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4505gm.b = i2 - Integer.MIN_VALUE;
            } else {
                c4505gm = new C4505gm(continuationImpl);
            }
        }
        Object obj = c4505gm.f6455a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4505gm.b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!f.getAndSet(true)) {
                C4589jm c4589jm = f6516a;
                c4505gm.b = 1;
                if (c4589jm.a((ContinuationImpl) c4505gm) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((C4974xd) AbstractC4674mk.f.getValue()).a(new int[]{2, 1, 150, 152, 151}, i);
        j = new C4845sm(b());
        return Unit.INSTANCE;
    }
}
