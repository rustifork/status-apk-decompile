package com.mbridge.msdk.tracker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import io.ktor.sse.ServerSentEventKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ReportManager.java */
/* JADX INFO: loaded from: classes14.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f8203a;
    private final int b;
    private final int c;
    private final int d;
    private final k e;
    private Handler i;
    private HandlerThread j;
    private final AtomicInteger f = new AtomicInteger(0);
    private final AtomicInteger g = new AtomicInteger(0);
    private final Object h = new Object();
    private boolean k = true;
    private long l = 0;
    private volatile boolean m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f8204n = false;

    /* JADX INFO: compiled from: ReportManager.java */
    private static final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f8206a;

        public b(Looper looper, s sVar) {
            super(looper);
            this.f8206a = sVar;
        }

        private void a(String str) {
            Log.d("TrackManager", this.f8206a.e.w() + ServerSentEventKt.SPACE + str + this.f8206a.g.addAndGet(0) + " 数据库记录数：" + this.f8206a.f8203a.b());
        }

        private void b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e) {
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    Log.e("TrackManager", this.f8206a.e.w() + " removeMessages failed ", e);
                }
            }
            if (this.f8206a.g()) {
                return;
            }
            try {
                sendMessageDelayed(Message.obtain(this, 1), y.a(this.f8206a.f.get(), this.f8206a.l, this.f8206a.c));
            } catch (Exception e2) {
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    Log.e("TrackManager", this.f8206a.e.w() + " sendMessageDelayed failed ", e2);
                }
            }
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int i = message.what;
            if (i == 2 || i == 3) {
                b();
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    a("触发上报（report result）当前 Event 数量：");
                }
                a();
                return;
            }
            if (i == 5) {
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    a("触发删除 当前 Event 数量：");
                }
                this.f8206a.a();
                sendMessageDelayed(Message.obtain(this, 5), UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
                return;
            }
            if (i != 6) {
                if (i != 7) {
                    b();
                    if (com.mbridge.msdk.tracker.a.f8151a) {
                        a("触发上报（timer）当前 Event 数量：");
                    }
                    a();
                    return;
                }
                this.f8206a.l();
                b();
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    a("触发上报（flush）当前 Event 数量：");
                }
                a();
                return;
            }
            Object obj = message.obj;
            e eVar = obj instanceof e ? (e) obj : null;
            if (com.mbridge.msdk.tracker.a.f8151a && !y.b(eVar)) {
                a(String.format("收到 Event( %s )，当前 Event 数量：", eVar.g()));
            }
            if (y.a(eVar) || this.f8206a.f()) {
                b();
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    a("触发上报（notice check）当前 Event 数量：");
                }
                a();
            }
        }

        private synchronized void a() {
            try {
                this.f8206a.h();
            } catch (Exception e) {
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    Log.e("TrackManager", this.f8206a.e.w() + " report failed ", e);
                }
            }
        }
    }

    public s(k kVar) {
        this.f8203a = kVar.e();
        this.b = kVar.j();
        this.c = kVar.m();
        this.d = kVar.k();
        this.e = kVar;
    }

    private void m() {
        this.f8203a.c();
    }

    public void k() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        this.j = handlerThread;
        handlerThread.start();
        b bVar = new b(this.j.getLooper(), this);
        this.i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), 5000L);
        Handler handler = this.i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.c);
        this.k = false;
    }

    public void l() {
        synchronized (this.h) {
            if (!this.m) {
                this.m = true;
                m();
            }
            if (!this.f8204n) {
                this.f8204n = true;
                this.g.addAndGet(this.f8203a.b());
            }
        }
    }

    private List<i> c() {
        return this.f8203a.a(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        return this.f.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        List<i> listC = c();
        if (y.b((List<?>) listC)) {
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.d("TrackManager", this.e.w() + " report: 没有可以上报的数据");
                return;
            }
            return;
        }
        a(listC);
        int size = listC.size();
        this.g.addAndGet(-size);
        boolean zA = false;
        if (com.mbridge.msdk.tracker.a.f8151a) {
            Log.d("TrackManager", this.e.w() + " report: 上报的数量 = " + size + " 当前剩余事件数 = " + this.g.addAndGet(0) + " 数据库中剩余事件数 = " + this.f8203a.b());
        }
        try {
            zA = this.e.a();
        } catch (IllegalStateException e) {
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.e("TrackManager", this.e.w() + " report environment check failed ", e);
            }
        }
        if (!zA) {
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.e("TrackManager", this.e.w() + " report 失败，请检查 TrackConfig 配置是否正确");
                return;
            }
            return;
        }
        o oVarN = this.e.n();
        oVarN.a(new a(this.i, this));
        Map<String, String> map = new HashMap<>();
        try {
            map = this.e.g().a(this.e.v(), listC, this.e.p());
        } catch (Exception e2) {
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.e("TrackManager", this.e.w() + " report decorate request params failed ", e2);
            }
        }
        oVarN.b(new t(listC), map, y.a(listC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f.set(0);
    }

    public void b() {
        this.i.removeMessages(1);
        Handler handler = this.i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    public void e() {
        this.g.incrementAndGet();
    }

    protected boolean f() {
        return this.g.addAndGet(0) >= this.b;
    }

    boolean g() {
        return this.k;
    }

    public void j() {
        this.k = true;
        this.i.removeMessages(1);
        this.i.removeMessages(5);
        this.j.quitSafely();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<i> list) {
        if (y.b((List<?>) list)) {
            return;
        }
        this.f8203a.c(list);
    }

    public void a(e eVar) {
        if (this.i.hasMessages(6)) {
            return;
        }
        long jA = y.a(this.f.get(), this.l, this.c);
        if (jA > this.c) {
            Handler handler = this.i;
            handler.sendMessageDelayed(Message.obtain(handler, 6, eVar), (long) (jA * 0.1f));
        } else {
            Handler handler2 = this.i;
            handler2.sendMessage(Message.obtain(handler2, 6, eVar));
        }
    }

    /* JADX INFO: compiled from: ReportManager.java */
    private static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f8205a;
        private final s b;

        public a(Handler handler, s sVar) {
            this.f8205a = handler;
            this.b = sVar;
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar) {
            this.b.b(tVar.a());
            this.b.i();
            this.b.l = 0L;
            if (this.b.f()) {
                Handler handler = this.f8205a;
                handler.sendMessage(Message.obtain(handler, 2));
            }
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.d("TrackManager", this.b.e.w() + " report success " + tVar.a().size() + " 剩余事件数：" + this.b.g.addAndGet(0) + " 个，数据库记录数：" + this.b.f8203a.b() + " 个");
            }
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar, int i, String str) {
            this.b.a(tVar.a(), str);
            this.b.l = System.currentTimeMillis();
            int iD = this.b.d();
            if (iD <= 10) {
                this.f8205a.removeMessages(3);
                Handler handler = this.f8205a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), ((long) iD) * 1000);
            }
            if (com.mbridge.msdk.tracker.a.f8151a) {
                Log.d("TrackManager", this.b.e.w() + " report failed " + tVar.a().size() + " 剩余事件数：" + this.b.g.addAndGet(0) + " 个，数据库记录数：" + this.b.f8203a.b() + " 个 连续失败次数： " + iD);
            }
        }
    }

    private void a(List<i> list) {
        this.f8203a.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (com.mbridge.msdk.tracker.a.f8151a) {
            return;
        }
        int iA = this.f8203a.a();
        if (com.mbridge.msdk.tracker.a.f8151a) {
            Log.d("TrackManager", this.e.w() + " 删除无效数据的数量 = " + iA + " 当前剩余事件数 = " + this.g.addAndGet(0) + " 数据库中剩余事件数 = " + this.f8203a.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<i> list, String str) {
        if (y.b((List<?>) list)) {
            return;
        }
        int i = 0;
        for (i iVar : list) {
            if (!y.b(iVar)) {
                boolean z = !iVar.l() && iVar.h() >= this.d;
                boolean z2 = !iVar.m() && iVar.g() < System.currentTimeMillis();
                if (!z && !z2) {
                    iVar.a(iVar.h() + 1);
                    iVar.b(3);
                    iVar.a(str);
                    i++;
                } else {
                    iVar.b(-1);
                }
            }
        }
        this.f8203a.a(list);
        this.g.addAndGet(i);
    }
}
