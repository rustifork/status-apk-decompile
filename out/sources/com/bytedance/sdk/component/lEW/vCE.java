package com.bytedance.sdk.component.lEW;

import com.bytedance.sdk.component.lEW.IlO;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends Cc {
    private static volatile ThreadPoolExecutor Bc;
    private static volatile ThreadPoolExecutor Cc;
    private static volatile ThreadPoolExecutor DmF;
    private static volatile ScheduledExecutorService EV;
    public static EO MY;
    private static volatile ThreadPoolExecutor NV;
    private static volatile ThreadPoolExecutor lEW;
    private static volatile ThreadPoolExecutor vCE;
    public static final int IlO = Runtime.getRuntime().availableProcessors();
    public static int EO = 120;
    public static boolean tV = true;

    public static ExecutorService MY() {
        if (Cc == null) {
            synchronized (vCE.class) {
                if (Cc == null) {
                    Cc = new IlO.C0242IlO().IlO("init").IlO(0).MY(10).IlO(5L).IlO(TimeUnit.SECONDS).IlO(new SynchronousQueue()).IlO(lEW()).IlO(IlO().createThreadFactory(10, "init")).IlO();
                }
            }
        }
        return Cc;
    }

    public static void IlO(lEW lew) {
        if (Cc == null) {
            MY();
        }
        if (lew == null || Cc == null) {
            return;
        }
        Cc.execute(lew);
    }

    public static ExecutorService EO() {
        return IlO(10);
    }

    public static ExecutorService IlO(int i) {
        if (vCE == null) {
            synchronized (vCE.class) {
                if (vCE == null) {
                    IlO IlO2 = new IlO.C0242IlO().IlO("io").IlO(2).MY(i).IlO(20L).IlO(TimeUnit.SECONDS).IlO(new LinkedBlockingQueue()).IlO(lEW()).IlO(IlO().createThreadFactory(i, "io")).IlO();
                    vCE = IlO2;
                    IlO2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return vCE;
    }

    public static void MY(lEW lew) {
        if (vCE == null) {
            EO();
        }
        if (vCE != null) {
            vCE.execute(lew);
        }
    }

    public static void IlO(lEW lew, int i) {
        MY(lew);
    }

    public static void IlO(lEW lew, int i, int i2) {
        if (vCE == null) {
            IlO(i2);
        }
        if (lew == null || vCE == null) {
            return;
        }
        lew.setPriority(i);
        vCE.execute(lew);
    }

    public static ExecutorService tV() {
        if (lEW == null) {
            synchronized (vCE.class) {
                if (lEW == null) {
                    IlO IlO2 = new IlO.C0242IlO().IlO("log").MY(10).IlO(4).IlO(20L).IlO(TimeUnit.SECONDS).IlO(new PriorityBlockingQueue()).IlO(lEW()).IlO(IlO().createThreadFactory(10, "log")).IlO();
                    lEW = IlO2;
                    IlO2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return lEW;
    }

    public static void EO(lEW lew) {
        if (lEW == null) {
            tV();
        }
        if (lew == null || lEW == null) {
            return;
        }
        lEW.execute(lew);
    }

    public static void MY(lEW lew, int i) {
        if (lew != null) {
            lew.setPriority(i);
        }
        EO(lew);
    }

    public static ExecutorService Cc() {
        if (NV == null) {
            synchronized (vCE.class) {
                if (NV == null) {
                    IlO IlO2 = new IlO.C0242IlO().IlO("aidl").MY(10).IlO(2).IlO(30L).IlO(TimeUnit.SECONDS).IlO(new PriorityBlockingQueue()).IlO(lEW()).IlO(IlO().createThreadFactory(10, "aidl")).IlO();
                    NV = IlO2;
                    IlO2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return NV;
    }

    public static void tV(lEW lew) {
        if (NV == null) {
            Cc();
        }
        if (lew == null || NV == null) {
            return;
        }
        NV.execute(lew);
    }

    public static void EO(lEW lew, int i) {
        if (lew != null) {
            lew.setPriority(i);
        }
        tV(lew);
    }

    public static ScheduledExecutorService vCE() {
        if (EV == null) {
            synchronized (vCE.class) {
                if (EV == null) {
                    EV = Executors.newSingleThreadScheduledExecutor(IlO().createThreadFactory(5, "scheduled"));
                }
            }
        }
        return EV;
    }

    public static boolean Bc() {
        return tV;
    }

    public static void IlO(boolean z) {
        tV = z;
    }

    public static RejectedExecutionHandler lEW() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.lEW.vCE.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static EO DmF() {
        return MY;
    }

    public static void IlO(EO eo) {
        MY = eo;
    }

    public static ExecutorService MY(int i) {
        if (Bc == null) {
            synchronized (vCE.class) {
                if (Bc == null) {
                    IlO IlO2 = new IlO.C0242IlO().IlO("ad").IlO(2).MY(i).IlO(20L).IlO(TimeUnit.SECONDS).IlO(new LinkedBlockingQueue()).IlO(lEW()).IlO(IlO().createThreadFactory(i, "ad")).IlO();
                    Bc = IlO2;
                    IlO2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return Bc;
    }

    public static void Cc(lEW lew) {
        if (Bc == null) {
            MY(5);
        }
        if (lew == null || Bc == null) {
            return;
        }
        Bc.execute(lew);
    }

    public static ExecutorService NV() {
        if (DmF == null) {
            synchronized (vCE.class) {
                if (DmF == null) {
                    IlO IlO2 = new IlO.C0242IlO().IlO("computation").IlO(3).MY(10).IlO(20L).IlO(TimeUnit.SECONDS).IlO(new PriorityBlockingQueue()).IlO(lEW()).IlO(IlO().createThreadFactory(10, "computation")).IlO();
                    DmF = IlO2;
                    IlO2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return DmF;
    }

    public static void EO(int i) {
        EO = i;
    }
}
