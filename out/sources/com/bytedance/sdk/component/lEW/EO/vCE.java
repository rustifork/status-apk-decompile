package com.bytedance.sdk.component.lEW.EO;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends ThreadPoolExecutor {
    private boolean Bc;
    private int Cc;
    private int EO;
    private final String IlO;
    private int MY;
    private LinkedHashMap<String, com.bytedance.sdk.component.lEW.EO.IlO.IlO> lEW;
    private int tV;
    private int vCE;

    private vCE(IlO ilO) {
        super(ilO.MY, Integer.MAX_VALUE, ilO.Cc, ilO.Bc, (BlockingQueue<Runnable>) ilO.EV, ilO.rp);
        this.Bc = false;
        new Object[]{"create poolType = ", ilO.IlO, " coreSize=", Integer.valueOf(ilO.MY), " maxSize=", Integer.valueOf(ilO.EO), " keepAlive=", Long.valueOf(ilO.Cc), " createSize=", Integer.valueOf(ilO.tV), "  logTaskCount=", Integer.valueOf(ilO.DmF), " isUseConfig=", Boolean.valueOf(ilO.NV), "  workQueue", ilO.EV};
        this.IlO = ilO.IlO;
        this.tV = ilO.MY;
        this.Cc = ilO.EO;
        this.vCE = ilO.tV;
        allowCoreThreadTimeOut(ilO.vCE);
        this.MY = ilO.lEW;
        this.EO = ilO.DmF;
        this.Bc = ilO.NV;
        if (Bc()) {
            final int i = this.EO + 4;
            this.lEW = new LinkedHashMap<String, com.bytedance.sdk.component.lEW.EO.IlO.IlO>(i, 0.75f, true) { // from class: com.bytedance.sdk.component.lEW.EO.vCE.1
                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry<String, com.bytedance.sdk.component.lEW.EO.IlO.IlO> entry) {
                    return size() > i;
                }
            };
        }
    }

    public void IlO(IlO ilO) {
        try {
            if (ilO.MY >= 0 && this.tV != ilO.MY) {
                int i = ilO.MY;
                this.tV = i;
                setCorePoolSize(i);
            }
            this.Cc = ilO.EO;
            this.vCE = ilO.tV;
            allowCoreThreadTimeOut(ilO.vCE);
            this.MY = ilO.lEW;
            this.EO = ilO.DmF;
            this.Bc = ilO.NV;
        } catch (Throwable th) {
            th.getMessage();
        }
        new Object[]{"update poolType = ", ilO.IlO, " coreSize=", Integer.valueOf(ilO.MY), " maxSize=", Integer.valueOf(ilO.EO), " keepAlive=", Long.valueOf(ilO.Cc), " createSize=", Integer.valueOf(ilO.tV), "  logTaskCount=", Integer.valueOf(ilO.DmF), " isUseConfig=", Boolean.valueOf(ilO.NV), "  workQueue", ilO.EV};
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof MY) {
            ((MY) runnable).MY(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        boolean z = runnable instanceof MY;
        if (z) {
            ((MY) runnable).EO(SystemClock.elapsedRealtime());
            try {
                if (Bc() && this.lEW != null) {
                    IlO((MY) runnable);
                    vCE();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        super.afterExecute(runnable, th);
        if (z) {
            MY my = (MY) runnable;
            new Object[]{"submit  poolType = ", this.IlO, " taskName=", my.MY(), "    ", "priority = ", Integer.valueOf(my.IlO()), " SubmitTimestamp=", Long.valueOf(my.EO()), "  BeforeTimestamp=", Long.valueOf(my.tV()), "  AfterTimestamp=", Long.valueOf(my.Cc())};
        }
        Cc();
    }

    private void tV() {
        int corePoolSize;
        try {
            if (this.tV != 0 && (corePoolSize = getCorePoolSize()) < this.Cc) {
                int size = getQueue().size();
                if (getActiveCount() < this.tV || size < this.vCE) {
                    return;
                }
                setCorePoolSize(this.Cc);
                new Object[]{this.IlO, " increaseToMaxThread  queueSize=", Integer.valueOf(size), "    ", Integer.valueOf(corePoolSize), " --> ", Integer.valueOf(this.Cc)};
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void Cc() {
        int corePoolSize;
        int size;
        try {
            if (this.tV != 0 && (corePoolSize = getCorePoolSize()) > this.tV && (size = getQueue().size()) == 0) {
                setCorePoolSize(this.tV);
                new Object[]{this.IlO, " reduceToCoreThread  queueSize=", Integer.valueOf(size), "    ", Integer.valueOf(corePoolSize), " --> ", Integer.valueOf(this.tV)};
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        int iIlO;
        String strMY;
        runnable.getClass();
        final RunnableFuture runnableFutureNewTaskFor = newTaskFor(runnable, null);
        if (!(runnable instanceof MY)) {
            iIlO = 6;
            strMY = "";
        } else {
            MY my = (MY) runnable;
            iIlO = my.IlO();
            strMY = my.MY();
        }
        if (iIlO == 0 || TextUtils.isEmpty(strMY)) {
            new RuntimeException();
        }
        execute(new MY(iIlO, strMY) { // from class: com.bytedance.sdk.component.lEW.EO.vCE.2
            @Override // java.lang.Runnable
            public void run() {
                runnableFutureNewTaskFor.run();
            }
        });
        return runnableFutureNewTaskFor;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bytedance.sdk.component.lEW.EO.IlO ilOMY;
        if (!(runnable instanceof MY)) {
            runnable = new MY("unknown", runnable) { // from class: com.bytedance.sdk.component.lEW.EO.vCE.3
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnableLEW = lEW();
                    if (runnableLEW != null) {
                        runnableLEW.run();
                    }
                }
            };
        }
        if (!"cache".equals(this.IlO)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(tV.IlO(this.IlO)) && (ilOMY = EO.MY()) != null) {
                ilOMY.IlO(this, (MY) runnable);
            }
        }
        ((MY) runnable).IlO(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable);
            tV();
        } catch (Throwable th) {
            IlO(runnable, th);
        }
    }

    private void IlO(Runnable runnable, Throwable th) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Handler handlerEO = EO.EO();
                if (handlerEO != null) {
                    handlerEO.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
        } catch (Throwable unused) {
        }
    }

    private void IlO(MY my) {
        LinkedHashMap<String, com.bytedance.sdk.component.lEW.EO.IlO.IlO> linkedHashMap = this.lEW;
        if (linkedHashMap != null) {
            com.bytedance.sdk.component.lEW.EO.IlO.IlO ilO = linkedHashMap.get(my.MY());
            if (ilO == null) {
                synchronized (linkedHashMap) {
                    ilO = linkedHashMap.get(my.MY());
                    if (ilO == null) {
                        ilO = new com.bytedance.sdk.component.lEW.EO.IlO.IlO();
                        linkedHashMap.put(my.MY(), ilO);
                    }
                }
            }
            ilO.IlO(my);
        }
    }

    public LinkedHashMap<String, com.bytedance.sdk.component.lEW.EO.IlO.IlO> IlO() {
        return this.lEW;
    }

    private void vCE() {
        if (getCompletedTaskCount() > this.MY) {
            Cc ccIlO = EO.IlO();
            if (ccIlO != null) {
                ccIlO.IlO(this);
            }
            this.MY = -1;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("aidl".equals(this.IlO)) {
            return Collections.emptyList();
        }
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.IlO)) {
            return;
        }
        super.shutdown();
    }

    public String MY() {
        return this.IlO;
    }

    private boolean Bc() {
        return this.MY > 0;
    }

    public boolean EO() {
        return this.Bc;
    }

    public static class IlO {
        private String IlO = "cache";
        private int MY = 4;
        private int EO = 100;
        private int tV = 0;
        private long Cc = 30000;
        private boolean vCE = false;
        private TimeUnit Bc = TimeUnit.MILLISECONDS;
        private int lEW = -1;
        private int DmF = 20;
        private boolean NV = false;
        private BlockingQueue<Runnable> EV = new PriorityBlockingQueue();
        private ThreadFactory rp = null;

        public IlO IlO(String str) {
            this.IlO = str;
            return this;
        }

        public IlO IlO(int i) {
            this.MY = i;
            return this;
        }

        public IlO MY(int i) {
            this.EO = i;
            return this;
        }

        public IlO EO(int i) {
            this.tV = i;
            return this;
        }

        public IlO IlO(long j) {
            this.Cc = j;
            return this;
        }

        public IlO IlO(boolean z) {
            this.vCE = z;
            return this;
        }

        public IlO tV(int i) {
            this.DmF = i;
            return this;
        }

        public IlO Cc(int i) {
            this.lEW = i;
            return this;
        }

        public IlO MY(boolean z) {
            this.NV = z;
            return this;
        }

        public vCE IlO() {
            if (this.rp == null) {
                this.rp = new tV(this.IlO);
            }
            if (this.MY < 0) {
                this.MY = 8;
            }
            if (this.MY == 0) {
                this.EV = new SynchronousQueue();
            }
            if (this.EV == null) {
                this.EV = new LinkedBlockingQueue();
            }
            if (this.EO > 100) {
                this.EO = 100;
            }
            int i = this.EO;
            int i2 = this.MY;
            if (i < i2) {
                this.EO = i2;
            }
            if (this.DmF < 0) {
                this.DmF = 20;
            }
            if (this.DmF > 100) {
                this.DmF = 100;
            }
            return new vCE(this);
        }
    }
}
