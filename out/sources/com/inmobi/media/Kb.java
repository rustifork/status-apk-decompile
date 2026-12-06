package com.inmobi.media;

import android.content.ContentValues;
import com.google.android.gms.measurement.AppMeasurement;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Kb implements Ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CrashConfig f5982a;
    public M6 b;
    public final Da c;
    public final Function1 d;

    public Kb(CrashConfig crashConfig) {
        Intrinsics.checkNotNullParameter(crashConfig, "crashConfig");
        this.f5982a = crashConfig;
        this.c = new Da(crashConfig);
        this.d = new Function1() { // from class: com.inmobi.media.Kb$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Kb.a(this.f$0, (C4458f3) obj);
            }
        };
    }

    public static final Unit a(Kb kb, C4458f3 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.f6425a;
        if (i != 1 && i != 2) {
            switch (i) {
                case 150:
                case 151:
                case 152:
                    Map map = it.c;
                    if (map != null && map.containsKey("data")) {
                        Object obj = it.c.get("data");
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
                        Ca incident = (Ca) obj;
                        kb.getClass();
                        Intrinsics.checkNotNullParameter(incident, "incident");
                        AbstractC4903un.a(new Jb(kb, incident, null));
                    }
                    break;
                default:
                    String str = "unwanted event received - " + i;
                    break;
            }
        } else {
            M6 m6 = kb.b;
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
            kb.b = null;
            ((C4974xd) AbstractC4674mk.f.getValue()).a(kb.d);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00aa, code lost:
    
        if (r13.a(r15, (kotlin.coroutines.jvm.internal.ContinuationImpl) r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ff, code lost:
    
        if (r13 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Kb kb, Ca ca, ContinuationImpl continuationImpl) {
        Fb fb;
        int iIntValue;
        Ca ca2;
        String str;
        Object objA;
        kb.getClass();
        if (continuationImpl instanceof Fb) {
            fb = (Fb) continuationImpl;
            int i = fb.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fb.d = i - Integer.MIN_VALUE;
            } else {
                fb = new Fb(kb, continuationImpl);
            }
        }
        Object objA2 = fb.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fb.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA2);
            long jCurrentTimeMillis = System.currentTimeMillis() - (kb.f5982a.getEventTTL() * ((long) 1000));
            C5026za c5026za = (C5026za) Ba.f5784a.getValue();
            fb.f5866a = ca;
            fb.d = 1;
            if (c5026za.a(jCurrentTimeMillis, fb) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ca = fb.f5866a;
            ResultKt.throwOnFailure(objA2);
        } else if (i2 == 2) {
            ca = fb.f5866a;
            ResultKt.throwOnFailure(objA2);
            iIntValue = (((Number) objA2).intValue() + 1) - kb.f5982a.getMaxEventsToPersist();
            if (iIntValue > 0) {
                C5026za c5026za2 = (C5026za) Ba.f5784a.getValue();
                fb.f5866a = ca;
                fb.d = 3;
            }
            ca2 = ca;
            C5026za c5026za3 = (C5026za) Ba.f5784a.getValue();
            fb.f5866a = null;
            fb.d = 4;
            S9 s9 = c5026za3.b;
            String str2 = c5026za3.f5840a;
            ca2.getClass();
            ContentValues contentValues = new ContentValues();
            contentValues.put("eventId", ca2.e);
            contentValues.put("componentType", ca2.f);
            contentValues.put("eventType", ca2.f5858a);
            str = ca2.b;
            if (str == null) {
            }
            contentValues.put("payload", str);
            contentValues.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(ca2.c));
            objA = s9.a(str2, contentValues, 4, fb);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA2);
                return Unit.INSTANCE;
            }
            ca2 = fb.f5866a;
            ResultKt.throwOnFailure(objA2);
            C5026za c5026za32 = (C5026za) Ba.f5784a.getValue();
            fb.f5866a = null;
            fb.d = 4;
            S9 s92 = c5026za32.b;
            String str22 = c5026za32.f5840a;
            ca2.getClass();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("eventId", ca2.e);
            contentValues2.put("componentType", ca2.f);
            contentValues2.put("eventType", ca2.f5858a);
            str = ca2.b;
            if (str == null) {
                str = "";
            }
            contentValues2.put("payload", str);
            contentValues2.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(ca2.c));
            objA = s92.a(str22, contentValues2, 4, fb);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objA = Unit.INSTANCE;
            }
        }
        C5026za c5026za4 = (C5026za) Ba.f5784a.getValue();
        fb.f5866a = ca;
        fb.d = 2;
        objA2 = c5026za4.a(fb);
        if (objA2 != coroutine_suspended) {
            iIntValue = (((Number) objA2).intValue() + 1) - kb.f5982a.getMaxEventsToPersist();
            if (iIntValue > 0) {
            }
            ca2 = ca;
            C5026za c5026za322 = (C5026za) Ba.f5784a.getValue();
            fb.f5866a = null;
            fb.d = 4;
            S9 s922 = c5026za322.b;
            String str222 = c5026za322.f5840a;
            ca2.getClass();
            ContentValues contentValues22 = new ContentValues();
            contentValues22.put("eventId", ca2.e);
            contentValues22.put("componentType", ca2.f);
            contentValues22.put("eventType", ca2.f5858a);
            str = ca2.b;
            if (str == null) {
            }
            contentValues22.put("payload", str);
            contentValues22.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(ca2.c));
            objA = s922.a(str222, contentValues22, 4, fb);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Kb kb, ContinuationImpl continuationImpl) {
        Ib ib;
        kb.getClass();
        if (continuationImpl instanceof Ib) {
            ib = (Ib) continuationImpl;
            int i = ib.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ib.c = i - Integer.MIN_VALUE;
            } else {
                ib = new Ib(kb, continuationImpl);
            }
        }
        Object objA = ib.f5937a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ib.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            C5026za c5026za = (C5026za) Ba.f5784a.getValue();
            ib.c = 1;
            objA = c5026za.a(ib);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        if (((Number) objA).intValue() > 0) {
            kb.a();
        }
        return Unit.INSTANCE;
    }

    public final void a() {
        Kb kb;
        D6 eventConfig = this.f5982a.getEventConfig();
        eventConfig.k = this.f5982a.getUrl();
        M6 m6 = this.b;
        if (m6 != null) {
            Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
            m6.i = eventConfig;
            kb = this;
        } else {
            kb = this;
            kb.b = new M6(AppMeasurement.CRASH_ORIGIN, (C5026za) Ba.f5784a.getValue(), kb, this.f5982a.getEventConfig(), null);
        }
        M6 m62 = kb.b;
        if (m62 != null) {
            m62.a(false);
        }
    }

    @Override // com.inmobi.media.Ng
    public final Object a(Continuation continuation) {
        int iA;
        String string;
        Y5.f6284a.getClass();
        int iN = Y5.n();
        int i = 1;
        if (iN == 0 || iN != 1) {
            iA = this.f5982a.getMobileConfig().a();
        } else {
            iA = this.f5982a.getWifiConfig().a();
        }
        List<Ca> list = (List) BuildersKt__BuildersKt.runBlocking$default(null, new Eb(iA, null), 1, null);
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Boxing.boxInt(((Ca) it.next()).d));
            }
            try {
                HashMap map = new HashMap(Y5.f6284a.a(false));
                map.put("im-accid", AbstractC4674mk.c);
                map.put("version", "2.0.0");
                map.put("component", AppMeasurement.CRASH_ORIGIN);
                map.put("mk-version", AbstractC4702nk.a());
                map.putAll(U1.d);
                map.put("tp", AbstractC4702nk.b);
                String str = AbstractC4702nk.f6601a;
                if (str == null) {
                    str = "";
                }
                map.put("tpVer", str);
                JSONObject jSONObject = new JSONObject(map);
                JSONArray jSONArray = new JSONArray();
                for (Ca ca : list) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("eventId", ca.e);
                    jSONObject2.put("eventType", ca.f5858a);
                    String str2 = ca.b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    int length = str2.length() - i;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 <= length) {
                        boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i2 : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i2++;
                        } else {
                            z = true;
                        }
                    }
                    if (str2.subSequence(i2, length + 1).toString().length() > 0) {
                        String str3 = ca.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        jSONObject2.put("crash_report", str3);
                    }
                    jSONObject2.put(CampaignEx.JSON_KEY_ST_TS, ca.c);
                    jSONArray.put(jSONObject2);
                    i = 1;
                }
                jSONObject.put(AppMeasurement.CRASH_ORIGIN, jSONArray);
                string = jSONObject.toString();
            } catch (JSONException unused) {
                string = null;
            }
            if (string != null) {
                return new F6(string, arrayList);
            }
        }
        return null;
    }
}
