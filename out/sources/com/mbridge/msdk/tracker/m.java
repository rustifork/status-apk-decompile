package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: MBridgeTrackManager.java */
/* JADX INFO: loaded from: classes14.dex */
public final class m {
    private static final ConcurrentHashMap<String, m> b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f8162a;

    /* JADX INFO: compiled from: MBridgeTrackManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                u.a().b();
                m.this.f8162a.q().b();
            } catch (Exception e) {
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    Log.e("TrackManager", "flush error", e);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MBridgeTrackManager.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f8164a;
        final /* synthetic */ JSONObject b;

        b(e eVar, JSONObject jSONObject) {
            this.f8164a = eVar;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m.this.f8162a.h().a(this.f8164a);
                JSONObject jSONObject = this.b;
                if (jSONObject != null) {
                    jSONObject.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, m.this.d());
                    long[] jArrE = m.this.e();
                    this.b.put("track_time", jArrE[0]);
                    this.b.put("track_count", jArrE[1]);
                    this.f8164a.a(this.b);
                }
                this.f8164a.b(m.this.f8162a.c().f);
                m.this.f8162a.h().b(this.f8164a);
            } catch (Exception e) {
                Log.d("TrackManager", "trackEvent error", e);
            }
        }
    }

    private m(String str, Context context, x xVar) {
        k kVar = new k(str, this);
        this.f8162a = kVar;
        kVar.a(context);
        kVar.a(xVar);
    }

    public static m[] b() {
        ConcurrentHashMap<String, m> concurrentHashMap = b;
        m[] mVarArr = new m[concurrentHashMap.size()];
        try {
            Iterator<Map.Entry<String, m>> it = concurrentHashMap.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                mVarArr[i] = it.next().getValue();
                i++;
            }
        } catch (Exception e) {
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.e("TrackManager", "getAllTrackManager error", e);
            }
        }
        return mVarArr;
    }

    public JSONObject c() {
        return this.f8162a.p();
    }

    public String d() {
        return this.f8162a.t();
    }

    public long[] e() {
        return this.f8162a.h().a();
    }

    public String f() {
        return this.f8162a.w();
    }

    public boolean g() {
        return !this.f8162a.x();
    }

    public String h() {
        if (!g()) {
            return this.f8162a.y();
        }
        if (com.mbridge.msdk.tracker.a.f8151a) {
            Log.e("TrackManager", "MBridgeTrackManager is already running");
        }
        return d();
    }

    public void i() {
        this.f8162a.b();
    }

    public static m a(String str, Context context, x xVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, m> concurrentHashMap = b;
        m mVar = concurrentHashMap.get(str);
        if (!y.b(mVar)) {
            return mVar;
        }
        m mVar2 = new m(str, context, xVar);
        concurrentHashMap.put(str, mVar2);
        return mVar2;
    }

    public void c(e eVar) {
        d(eVar);
    }

    public void d(e eVar) {
        if (this.f8162a.x()) {
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.d("TrackManager", "SDK is shutdown, track event will not be processed");
                return;
            }
            return;
        }
        if (eVar != null && b(eVar)) {
            JSONObject jSONObjectI = eVar.i();
            if (jSONObjectI != null && !jSONObjectI.has(CampaignEx.JSON_KEY_ST_TS)) {
                try {
                    jSONObjectI.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
                } catch (Exception e) {
                    Log.e("TrackManager", "trackEvent error", e);
                }
            }
            try {
                this.f8162a.i().a(new b(eVar, jSONObjectI));
            } catch (Exception e2) {
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    Log.e("TrackManager", "trackEvent error", e2);
                }
            }
        }
    }

    public void a() {
        try {
            this.f8162a.i().a(new a());
        } catch (Exception e) {
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.e("TrackManager", "flush error", e);
            }
        }
    }

    public static m b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return b.remove(str);
        } catch (Exception e) {
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.e("TrackManager", "removeTrackManager error", e);
            }
            return null;
        }
    }

    private boolean b(e eVar) {
        if (y.b(eVar) || TextUtils.isEmpty(eVar.g())) {
            return false;
        }
        return this.f8162a.a(eVar);
    }

    public void a(JSONObject jSONObject) {
        this.f8162a.a(jSONObject);
    }

    public boolean a(String str) {
        return a(new e(str));
    }

    public boolean a(e eVar) {
        try {
            return b(eVar);
        } catch (Exception unused) {
            return false;
        }
    }
}
