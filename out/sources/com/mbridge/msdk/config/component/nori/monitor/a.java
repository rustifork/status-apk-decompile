package com.mbridge.msdk.config.component.nori.monitor;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MonitorNetworkRequestLink.java */
/* JADX INFO: loaded from: classes13.dex */
public class a {
    private static boolean H = MBridgeConstans.DEBUG;
    private static final AtomicInteger I = new AtomicInteger(0);
    private static final AtomicInteger J = new AtomicInteger(0);
    private Map<String, Object> F;
    private Map<String, Integer> G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7122a;
    private int b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f7123n = 0;
    private long o = 0;
    private long p = 0;
    private long q = 0;
    private long r = 0;
    private long s = 0;
    private long t = 0;
    private long u = 0;
    private long v = 0;
    private long w = 0;
    private long x = 0;
    private long y = 0;
    private long z = 0;
    private long A = 0;
    private long B = 0;
    private long C = 0;
    private long D = 0;
    private long E = 0;

    public void a(int i, int i2, int i3) {
        if (this.f7122a) {
            return;
        }
        HashMap map = new HashMap();
        this.G = map;
        map.put("threadPoolSize", Integer.valueOf(i));
        this.G.put("activeThreads", Integer.valueOf(i2));
        this.G.put("queuedTasks", Integer.valueOf(i3));
    }

    public void b() {
        if (this.f7122a) {
            return;
        }
        l();
    }

    public void c() {
        if (this.f7122a) {
            return;
        }
        this.g = (System.nanoTime() - this.q) / 1000000;
    }

    public void d() {
    }

    public void e() {
        if (this.f7122a) {
            return;
        }
        this.q = System.nanoTime();
    }

    public void f() {
    }

    public void g() {
    }

    public void h() {
        if (this.f7122a) {
            return;
        }
        this.f = (System.nanoTime() - this.o) / 1000000;
    }

    public void i() {
        if (this.f7122a) {
            return;
        }
        this.o = System.nanoTime();
    }

    public Map<String, Object> j() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("isRetry", Boolean.valueOf(this.f7122a));
        map2.put("retryCount", Integer.valueOf(this.b));
        map2.put("requestBodySize", Long.valueOf(this.c));
        map2.put("responseBodySize", Long.valueOf(this.d));
        map.put("basicInfo", map2);
        HashMap map3 = new HashMap();
        map3.put("totalTime", Long.valueOf(this.e));
        map3.put("dnsTime", Long.valueOf(this.f));
        map3.put("connectionTime", Long.valueOf(this.g));
        map3.put("requestTime", Long.valueOf(this.h));
        map3.put("serverTime", Long.valueOf(this.i));
        map3.put("responseTime", Long.valueOf(this.j));
        map3.put("queueTime", Long.valueOf(this.k));
        map3.put("parsingTime", Long.valueOf(this.l));
        map.put("timingInfo", map3);
        map.put("connectionInfo", this.F);
        map.put("threadPoolInfo", this.G);
        return map;
    }

    public void k() {
        if (this.f7122a) {
            return;
        }
        this.e = (System.nanoTime() - this.m) / 1000000;
    }

    public void l() {
        if (this.f7122a) {
            return;
        }
        this.k = (System.nanoTime() - this.m) / 1000000;
    }

    public void m() {
        if (this.f7122a) {
            return;
        }
        this.m = System.nanoTime();
    }

    public void n() {
        if (this.f7122a) {
            return;
        }
        this.w = System.nanoTime();
    }

    public void o() {
        if (this.f7122a) {
            return;
        }
        this.v = System.nanoTime();
    }

    public void p() {
        if (this.f7122a) {
            return;
        }
        this.u = System.nanoTime();
    }

    public void q() {
        if (this.f7122a) {
            return;
        }
        this.A = System.nanoTime();
    }

    public void r() {
        if (this.f7122a) {
            return;
        }
        this.z = System.nanoTime();
    }

    public void s() {
        if (this.f7122a) {
            return;
        }
        long jNanoTime = System.nanoTime();
        this.y = jNanoTime;
        this.i = (jNanoTime - this.x) / 1000000;
    }

    public void t() {
        if (this.f7122a) {
            return;
        }
        this.s = System.nanoTime();
    }

    public void u() {
        if (this.f7122a) {
            return;
        }
        this.r = System.nanoTime();
    }

    public void b(long j) {
        if (this.f7122a) {
            return;
        }
        this.j = (System.nanoTime() - this.y) / 1000000;
        this.d = j;
    }

    public void a(boolean z) {
        this.f7122a = z;
        if (z) {
            this.b++;
        }
    }

    public void a(long j) {
        if (this.f7122a) {
            return;
        }
        this.h = (System.nanoTime() - this.u) / 1000000;
        this.c = j;
    }

    public void a() {
        if (this.f7122a) {
            return;
        }
        k();
    }

    public void a(IOException iOException) {
        if (this.f7122a) {
            return;
        }
        k();
    }

    public void a(String str) {
        if (H) {
            try {
                int iH = m0.h();
                int iX = m0.x();
                HashMap map = new HashMap();
                map.put("reason", str);
                map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                map.put("available_memory_mb", Integer.valueOf(iH));
                map.put("total_memory_mb", Integer.valueOf(iX));
                j().put("task_rejection", map);
            } catch (Exception e) {
                q0.b("NetworkRequestMonitor", "Failed to record task rejection: " + e.getMessage());
            }
        }
    }
}
