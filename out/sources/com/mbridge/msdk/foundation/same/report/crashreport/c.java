package com.mbridge.msdk.foundation.same.report.crashreport;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: compiled from: AnrMonitor.java */
/* JADX INFO: loaded from: classes13.dex */
public class c extends Thread {
    private static volatile c e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f7495a;
    private volatile b b;
    private com.mbridge.msdk.foundation.same.report.crashreport.a c;
    private int d;

    /* JADX INFO: compiled from: AnrMonitor.java */
    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f7496a;
        private boolean b;
        private long c;

        private b() {
            this.f7496a = SystemClock.uptimeMillis();
        }

        void b() {
            this.b = false;
            this.c = SystemClock.uptimeMillis();
            c.this.f7495a.postAtFrontOfQueue(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this) {
                this.b = true;
                this.f7496a = SystemClock.uptimeMillis();
            }
        }

        boolean a() {
            return !this.b || this.f7496a - this.c >= ((long) c.this.d);
        }
    }

    private c() {
        super("AnrMonitor-Thread");
        this.f7495a = new Handler(Looper.getMainLooper());
        this.d = 5000;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            if (isInterrupted() || !(this.b == null || this.b.b)) {
                try {
                    Thread.sleep(this.d);
                } catch (Exception unused) {
                }
            } else {
                synchronized (this) {
                    if (this.b == null) {
                        this.b = new b();
                    }
                    this.b.b();
                    long jUptimeMillis = this.d;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    while (jUptimeMillis > 0) {
                        try {
                            wait(jUptimeMillis);
                        } catch (InterruptedException e2) {
                            Log.w("AnrMonitor", e2.toString());
                        }
                        jUptimeMillis = ((long) this.d) - (SystemClock.uptimeMillis() - jUptimeMillis2);
                    }
                    if (!this.b.a()) {
                        com.mbridge.msdk.foundation.same.report.crashreport.a aVar = this.c;
                        if (aVar != null) {
                            aVar.a();
                        }
                    } else if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.c != null) {
                        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                        this.c.a(d.b(stackTrace), stackTrace);
                    }
                }
            }
        }
    }

    public static c a() {
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c();
                }
            }
        }
        return e;
    }

    public c a(int i, com.mbridge.msdk.foundation.same.report.crashreport.a aVar) {
        this.d = i;
        this.c = aVar;
        return this;
    }
}
