package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.a3;
import com.applovin.impl.c3;
import com.applovin.impl.f6;
import com.applovin.impl.i;
import com.applovin.impl.k5;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.q7;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t3;
import com.applovin.impl.u3;
import com.applovin.impl.v2;
import com.applovin.impl.v3;
import com.applovin.impl.w3;
import com.applovin.impl.x5;
import com.applovin.impl.z4;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes9.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f4887a;
    private final Map b = new HashMap(4);
    private final Object c = new Object();
    private final Map d = new HashMap(4);
    private final Object e = new Object();
    private final Map f = Collections.synchronizedMap(new HashMap(4));
    private final Map g = new HashMap();
    private final Object h = new Object();

    class a implements r5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f4888a;
        final /* synthetic */ Map b;
        final /* synthetic */ String c;
        final /* synthetic */ c3 d;
        final /* synthetic */ Context e;
        final /* synthetic */ a.InterfaceC0182a f;

        a(long j, Map map, String str, c3 c3Var, Context context, a.InterfaceC0182a interfaceC0182a) {
            this.f4888a = j;
            this.b = map;
            this.c = str;
            this.d = c3Var;
            this.e = context;
            this.f = interfaceC0182a;
        }

        @Override // com.applovin.impl.r5.b
        public void a(JSONArray jSONArray) {
            this.b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.f4888a));
            this.b.put("calfc", Integer.valueOf(e.this.b(this.c)));
            x5 x5Var = new x5(this.d, jSONArray, this.e, e.this.f4887a, this.f);
            if (((Boolean) e.this.f4887a.a(t3.q8)).booleanValue()) {
                e.this.f4887a.s0().a((k5) x5Var, f6.b.MEDIATION);
            } else {
                e.this.f4887a.s0().a(x5Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements a.InterfaceC0182a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f4889a;
        private final WeakReference b;
        private final e c;
        private final c d;
        private final MaxAdFormat e;
        private final Map f;
        private final Map g;
        private final Map h;
        private final int i;
        private long j;
        private long k;

        /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j2, e eVar, l lVar, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j, j2, eVar, lVar, context);
        }

        private void a(MaxAd maxAd) {
            Context contextP = (Context) this.b.get();
            if (contextP == null) {
                contextP = l.p();
            }
            this.j = SystemClock.elapsedRealtime();
            this.k = System.currentTimeMillis();
            this.h.put("art", i.SEQUENTIAL_OR_PRECACHE.b());
            this.c.a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f, this.g, this.h, contextP, this);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(final String str, MaxError maxError) {
            MaxError maxError2;
            this.c.d(str);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                maxError2 = maxError;
                this.f4889a.Z().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, maxError2, this.k, jElapsedRealtime);
            } else {
                maxError2 = maxError;
            }
            boolean z = maxError2.getCode() == -5603 && q7.c(this.f4889a) && ((Boolean) this.f4889a.a(z4.C6)).booleanValue();
            if (this.f4889a.a(t3.k8, this.e) && this.d.c < this.i && !z) {
                c.e(this.d);
                final int iPow = (int) Math.pow(2.0d, this.d.c);
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.e$b$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(iPow, str);
                    }
                }, TimeUnit.SECONDS.toMillis(iPow));
                return;
            }
            this.d.c = 0;
            this.d.b.set(false);
            if (this.d.d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError2;
                maxErrorImpl.setLoadTag(this.d.f4890a);
                maxErrorImpl.setRequestLatencyMillis(jElapsedRealtime);
                v2.a(this.d.d, str, maxError2);
                this.d.d = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            int sizeSafely;
            a3 a3Var = (a3) maxAd;
            a3Var.i(this.d.f4890a);
            a3Var.a(SystemClock.elapsedRealtime() - this.j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) a3Var.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f4889a.Z().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, null, this.k, a3Var.getRequestLatencyMillis());
            }
            this.c.a(maxAd.getAdUnitId());
            this.d.c = 0;
            if (this.d.d == null) {
                this.c.a(a3Var);
                this.d.b.set(false);
                int iO = a3Var.O();
                synchronized (this.c.e) {
                    sizeSafely = CollectionUtils.getSizeSafely((Queue) this.c.d.get(maxAd.getAdUnitId()));
                }
                if (sizeSafely < iO) {
                    int i = sizeSafely + 1;
                    this.f4889a.Q();
                    if (p.a()) {
                        this.f4889a.Q().a("MediationAdLoadManagerV2", "Preloading waterfall " + i + " of " + iO);
                    }
                    a(maxAd);
                    return;
                }
                return;
            }
            a3Var.B().c().a(this.d.d);
            this.d.d.onAdLoaded(a3Var);
            this.c.f.put(maxAd.getAdUnitId(), a3Var);
            if (a3Var.R().endsWith("load")) {
                this.d.d.onAdRevenuePaid(a3Var);
            }
            this.d.d = null;
            if ((!this.f4889a.c(t3.f8).contains(maxAd.getAdUnitId()) && !this.f4889a.a(t3.e8, maxAd.getFormat())) || this.f4889a.u0().c() || this.f4889a.u0().d()) {
                this.d.b.set(false);
                return;
            }
            int iO2 = a3Var.O();
            this.f4889a.Q();
            if (p.a()) {
                this.f4889a.Q().a("MediationAdLoadManagerV2", "Preloading waterfall 1 of " + iO2);
            }
            a(maxAd);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j2, e eVar, l lVar, Context context) {
            this.f4889a = lVar;
            this.b = new WeakReference(context);
            this.c = eVar;
            this.d = cVar;
            this.e = maxAdFormat;
            this.g = map2;
            this.f = map;
            this.h = map3;
            this.j = j;
            this.k = j2;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.i = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.i = Math.min(2, ((Integer) lVar.a(t3.j8)).intValue());
            } else {
                this.i = ((Integer) lVar.a(t3.j8)).intValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i, String str) {
            this.g.put("retry_delay_sec", Integer.valueOf(i));
            this.g.put("retry_attempt", Integer.valueOf(this.d.c));
            Context contextP = (Context) this.b.get();
            if (contextP == null) {
                contextP = l.p();
            }
            this.h.put("art", i.EXPONENTIAL_RETRY.b());
            this.h.put("era", Integer.valueOf(this.d.c));
            this.k = System.currentTimeMillis();
            this.c.a(str, this.e, this.f, this.g, this.h, contextP, this);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4890a;
        private final AtomicBoolean b;
        private int c;
        private volatile a.InterfaceC0182a d;

        /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        static /* synthetic */ int e(c cVar) {
            int i = cVar.c;
            cVar.c = i + 1;
            return i;
        }

        private c(String str) {
            this.b = new AtomicBoolean();
            this.f4890a = str;
        }
    }

    public e(l lVar) {
        this.f4887a = lVar;
    }

    private a3 f(String str) {
        synchronized (this.e) {
            Queue queue = (Queue) this.d.get(str);
            if (CollectionUtils.isEmpty(queue)) {
                return null;
            }
            return (a3) queue.poll();
        }
    }

    public boolean e(String str) {
        boolean z;
        synchronized (this.e) {
            z = !CollectionUtils.isEmpty((Queue) this.d.get(str));
        }
        return z;
    }

    private String b(String str, String str2) {
        return str + (str2 != null ? "-" + str2 : "");
    }

    public Queue c(String str) {
        ArrayDeque arrayDeque = new ArrayDeque();
        a3 a3Var = (a3) this.f.get(str);
        if (a3Var != null) {
            arrayDeque.add(a3Var);
        }
        synchronized (this.c) {
            Queue queue = (Queue) this.d.get(str);
            if (queue != null) {
                arrayDeque.addAll(queue);
            }
        }
        return arrayDeque;
    }

    public void d(String str) {
        synchronized (this.h) {
            this.f4887a.Q();
            if (p.a()) {
                this.f4887a.Q().a("MediationAdLoadManagerV2", "Incrementing ad load failures count for ad unit ID: " + str);
            }
            Integer num = (Integer) this.g.get(str);
            if (num == null) {
                num = 0;
            }
            this.g.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    public int b(String str) {
        int iIntValue;
        synchronized (this.h) {
            Integer num = (Integer) this.g.get(str);
            iIntValue = num != null ? num.intValue() : 0;
        }
        return iIntValue;
    }

    public void a(String str, String str2, MaxAdFormat maxAdFormat, i iVar, Map map, Map map2, Context context, a.InterfaceC0182a interfaceC0182a) {
        a3 a3VarF = (this.f4887a.u0().d() || q7.h(l.p())) ? null : f(str);
        if (a3VarF != null) {
            a3VarF.i(str2);
            a3VarF.B().c().a(interfaceC0182a);
            interfaceC0182a.onAdLoaded(a3VarF);
            this.f.put(str, a3VarF);
            if (a3VarF.R().endsWith("load")) {
                interfaceC0182a.onAdRevenuePaid(a3VarF);
            }
        }
        c cVarA = a(str, str2);
        if (!cVarA.b.compareAndSet(false, true)) {
            if (cVarA.d != null && cVarA.d != interfaceC0182a) {
                p.j("MediationAdLoadManagerV2", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
            }
            cVarA.d = interfaceC0182a;
            return;
        }
        if (a3VarF == null) {
            cVarA.d = interfaceC0182a;
        }
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        mapSynchronizedMap.put("art", iVar.b());
        if (StringUtils.isValidString(str2)) {
            mapSynchronizedMap.put("alt", str2);
        }
        a(str, maxAdFormat, map, map2, mapSynchronizedMap, context, new b(map, map2, mapSynchronizedMap, cVarA, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.f4887a, context, null));
    }

    public void c(String str, String str2) {
        synchronized (this.c) {
            this.b.remove(b(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, a.InterfaceC0182a interfaceC0182a) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c3 c3Var = new c3(str, maxAdFormat, map, map2, map3, a(str, maxAdFormat));
        this.f4887a.s0().a((k5) new r5(c3Var, context, this.f4887a, new a(jElapsedRealtime, map3, str, c3Var, context, interfaceC0182a)), f6.b.MEDIATION);
    }

    private com.applovin.impl.h a(String str, MaxAdFormat maxAdFormat) {
        if (((Boolean) this.f4887a.a(z4.P4)).booleanValue()) {
            w3 w3VarA0 = this.f4887a.a0();
            u3 u3Var = u3.e;
            Map mapA = w3VarA0.a(u3Var, v3.a(str));
            u3.a aVar = u3.a.SESSION;
            int iA = a(mapA, aVar);
            u3.a aVar2 = u3.a.INSTALL;
            int iA2 = a(mapA, aVar2);
            Map mapA2 = this.f4887a.a0().a(u3Var, v3.a(maxAdFormat));
            return new com.applovin.impl.h(iA, iA2, a(mapA2, aVar), a(mapA2, aVar2));
        }
        return new com.applovin.impl.h(-1, -1, -1, -1);
    }

    private int a(Map map, u3.a aVar) {
        Long l;
        if (map == null || (l = (Long) map.get(aVar.b())) == null) {
            return -1;
        }
        return l.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a3 a3Var) {
        synchronized (this.e) {
            Queue arrayDeque = (Queue) this.d.get(a3Var.getAdUnitId());
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                this.d.put(a3Var.getAdUnitId(), arrayDeque);
            }
            arrayDeque.add(a3Var);
        }
    }

    private c a(String str, String str2) {
        c cVar;
        synchronized (this.c) {
            String strB = b(str, str2);
            cVar = (c) this.b.get(strB);
            if (cVar == null) {
                cVar = new c(str2, null);
                this.b.put(strB, cVar);
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.h) {
            this.f4887a.Q();
            if (p.a()) {
                this.f4887a.Q().a("MediationAdLoadManagerV2", "Clearing ad load failures count for ad unit ID: " + str);
            }
            this.g.remove(str);
        }
    }
}
