package com.bytedance.sdk.component.vCE.IlO.MY.EO;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.vCE.IlO.Cc;
import com.bytedance.sdk.component.vCE.IlO.IlO.tV;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private static int f5357cl = 10;
    private static int es = 200;
    private final int AXM;
    private volatile long Bc;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.vCE.IlO.tV.IlO> Cc;
    private final AtomicInteger DmF;
    private final Object EO;
    private final long EV;
    protected tV IlO;
    private volatile boolean MY;
    private final long NV;
    private final List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> bWL;
    private long cL;
    private final AtomicInteger ea;
    private volatile Handler hp;
    private volatile long lEW;
    private final int oeT;
    private final AtomicInteger rp;
    private com.bytedance.sdk.component.vCE.IlO.MY.EO tV;
    private volatile int vCE;
    private final int xF;
    private final AtomicInteger zPa;

    public static void IlO(int i) {
        f5357cl = i;
    }

    public static void MY(int i) {
        es = i;
    }

    public EO(PriorityBlockingQueue<com.bytedance.sdk.component.vCE.IlO.tV.IlO> priorityBlockingQueue) {
        super("csj_log");
        this.MY = true;
        this.EO = new Object();
        this.Bc = 0L;
        this.lEW = 0L;
        this.DmF = new AtomicInteger(0);
        this.NV = 5000L;
        this.EV = 5000000000L;
        this.rp = new AtomicInteger(0);
        this.bWL = new ArrayList();
        this.ea = new AtomicInteger(0);
        this.zPa = new AtomicInteger(0);
        this.cL = 60000L;
        this.xF = 1;
        this.AXM = 2;
        this.oeT = 3;
        this.Cc = priorityBlockingQueue;
        this.IlO = new com.bytedance.sdk.component.vCE.IlO.IlO.MY();
        if (com.bytedance.sdk.component.vCE.IlO.MY.MY()) {
            return;
        }
        long jEa = lEW.Bc().zPa().ea();
        if (jEa > 0) {
            this.cL = jEa;
        }
    }

    public void IlO(boolean z) {
        this.MY = z;
    }

    public boolean IlO() {
        return this.MY;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (i == 1) {
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.DmF(), 1);
            MY();
            IlO(true);
            Cc();
        } else {
            if (i != 2 && i != 3) {
                if (i == 11) {
                    ArrayList arrayList = new ArrayList(this.bWL);
                    this.bWL.clear();
                    IlO((List<com.bytedance.sdk.component.vCE.IlO.tV.IlO>) arrayList, false, "timeout_dispatch");
                    NV();
                }
                return true;
            }
            EO();
        }
        return true;
    }

    private void MY() {
        long jCl = lEW.Bc().cl();
        if (jCl <= 0) {
            return;
        }
        this.IlO.IlO(Integer.MAX_VALUE, jCl);
    }

    private void EO() {
        tV();
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.mmj(), 1);
        EO(1);
    }

    private void tV() {
        if (!isAlive()) {
            com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.tV();
        } else {
            if (IlO()) {
                return;
            }
            EO(6);
        }
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        this.hp = new Handler(getLooper(), this);
        com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.IlO(this.hp);
        this.hp.sendEmptyMessage(1);
    }

    public boolean IlO(int i, boolean z) {
        Cc ccZPa = lEW.Bc().zPa();
        if (ccZPa == null || !ccZPa.IlO(lEW.Bc().vCE())) {
            return false;
        }
        return this.IlO.IlO(i, z);
    }

    public void IlO(com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO, boolean z) {
        if (ilO == null) {
            return;
        }
        ilO.tV();
        if (z) {
            if (this.hp != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ilO);
                IlO((List<com.bytedance.sdk.component.vCE.IlO.tV.IlO>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            return;
        }
        this.Cc.add(ilO);
        Cc(2);
    }

    public void EO(int i) {
        try {
            boolean zIlO = IlO(i, com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY);
            if (i != 6 && !zIlO) {
                return;
            }
            com.bytedance.sdk.component.vCE.IlO.tV.MY my = new com.bytedance.sdk.component.vCE.IlO.tV.MY();
            my.MY(i);
            this.Cc.add(my);
            Cc(3);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void IlO(com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO, int i) {
        this.DmF.set(0);
        if (i == 0) {
            this.vCE = ((com.bytedance.sdk.component.vCE.IlO.tV.MY) ilO).EV();
            if (this.vCE != 6) {
                com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.gQ(), 1);
                MY(ilO);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.vCE.IlO.tV.MY my = (com.bytedance.sdk.component.vCE.IlO.tV.MY) ilO;
        if (my.EV() == 1) {
            this.vCE = 1;
            MY(ilO);
        } else if (my.EV() == 2) {
            Bc();
            this.vCE = 2;
            MY(ilO);
        }
    }

    private void Cc() {
        while (IlO()) {
            try {
                com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.lEW(), 1);
                com.bytedance.sdk.component.vCE.IlO.tV.IlO ilOPoll = this.Cc.poll(this.cL, TimeUnit.MILLISECONDS);
                int size = this.Cc.size();
                if (ilOPoll instanceof com.bytedance.sdk.component.vCE.IlO.tV.MY) {
                    IlO(ilOPoll, size);
                } else if (ilOPoll == null) {
                    int iIncrementAndGet = this.DmF.incrementAndGet();
                    com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.HSR(), 1);
                    if (tV(iIncrementAndGet)) {
                        vCE();
                        return;
                    } else if (iIncrementAndGet < 4) {
                        this.vCE = 1;
                        MY((com.bytedance.sdk.component.vCE.IlO.tV.IlO) null);
                    }
                } else {
                    IlO(ilOPoll);
                    MY(ilOPoll);
                }
            } catch (Throwable th) {
                th.getMessage();
                com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.zLG(), 1);
            }
        }
    }

    private boolean tV(int i) {
        return i >= 4 && this.rp.get() == 0 && !com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY && !com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO;
    }

    private void vCE() {
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.oeT(), 1);
        IlO(false);
        com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO();
    }

    private void Bc() {
        if (this.Cc.size() >= 100) {
            for (int i = 0; i < 100; i++) {
                com.bytedance.sdk.component.vCE.IlO.tV.IlO ilOPoll = this.Cc.poll();
                if (!(ilOPoll instanceof com.bytedance.sdk.component.vCE.IlO.tV.MY) && ilOPoll != null) {
                    IlO(ilOPoll);
                }
            }
        }
    }

    private void IlO(com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO) {
        this.DmF.set(0);
        if (com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY) {
            this.vCE = 5;
        } else if (com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO) {
            this.vCE = 7;
        } else {
            this.vCE = 4;
        }
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.Dxv(), 1);
        this.IlO.IlO(ilO, this.vCE);
        com.bytedance.sdk.component.vCE.IlO.EO.IlO.Bc(ilO);
    }

    private boolean lEW() {
        if (com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY) {
            return this.vCE == 4 || this.vCE == 7 || this.vCE == 6 || this.vCE == 5 || this.vCE == 2;
        }
        return false;
    }

    private void MY(com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO) {
        List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> listIlO;
        if (com.bytedance.sdk.component.vCE.IlO.EO.IlO.MY() && lEW.Bc().IlO()) {
            return;
        }
        int i = 0;
        if (lEW()) {
            com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(this.vCE);
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.rp(), 1);
            if (this.Cc.size() != 0) {
                return;
            }
            if (!this.hp.hasMessages(2)) {
                com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY = false;
                this.lEW = 0L;
                this.Bc = 0L;
                this.ea.set(0);
                this.zPa.set(0);
            } else {
                IlO(false);
                return;
            }
        }
        do {
            boolean zIlO = IlO(this.vCE, com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY);
            com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(zIlO, this.vCE, ilO);
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.hp(), 1);
            if (zIlO && (listIlO = this.IlO.IlO(this.vCE, -1, null)) != null) {
                listIlO.size();
                IlO(listIlO);
            } else {
                DmF();
            }
            i++;
            if (!zIlO) {
                return;
            }
        } while (i <= 6);
    }

    private void DmF() {
        try {
            if (this.Cc.size() == 0 && this.hp.hasMessages(11) && IlO()) {
                IlO(false);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void IlO(List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list, String str) {
        IlO(str);
        IlO(list, false, str);
        NV();
    }

    private void IlO(List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(list, this.Cc.size());
            if (list.size() > 1 || com.bytedance.sdk.component.vCE.IlO.EO.IlO.EO()) {
                IlO(list, "batchRead");
                return;
            }
            com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO = list.get(0);
            if (ilO != null) {
                if (ilO.Cc() == 1) {
                    IlO(list, "highPriority");
                    return;
                }
                if (ilO.tV() == 0 && ilO.Cc() == 2) {
                    if (ilO.MY() == 3) {
                        IlO(list, "version_v3");
                        return;
                    } else {
                        MY(list);
                        return;
                    }
                }
                if (ilO.tV() == 1) {
                    IlO(list, "stats");
                    return;
                } else if (ilO.tV() == 3) {
                    IlO(list, "adType_v3");
                    return;
                } else {
                    if (ilO.tV() == 2) {
                        IlO(list, "other");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        DmF();
    }

    private void MY(List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list) {
        this.bWL.addAll(list);
        this.bWL.size();
        Cc ccZPa = lEW.Bc().zPa();
        if (ccZPa != null && ccZPa.rp() != null) {
            f5357cl = ccZPa.rp().MY();
        }
        if (this.bWL.size() >= f5357cl) {
            if (this.hp.hasMessages(11)) {
                this.hp.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.bWL);
            this.bWL.clear();
            IlO((List<com.bytedance.sdk.component.vCE.IlO.tV.IlO>) arrayList, false, "max_size_dispatch");
            NV();
            return;
        }
        if (this.Cc.size() == 0) {
            IlO(false);
            if (this.hp.hasMessages(11)) {
                this.hp.removeMessages(11);
            }
            if (this.hp.hasMessages(1)) {
                this.hp.removeMessages(1);
            }
            long jIlO = es;
            if (ccZPa != null && ccZPa.rp() != null) {
                jIlO = ccZPa.rp().IlO();
            }
            this.hp.sendEmptyMessageDelayed(11, jIlO);
            return;
        }
        this.bWL.size();
    }

    private void IlO(String str) {
        if (this.hp.hasMessages(11)) {
            this.hp.removeMessages(11);
        }
        if (this.bWL.size() != 0) {
            ArrayList arrayList = new ArrayList(this.bWL);
            this.bWL.clear();
            IlO((List<com.bytedance.sdk.component.vCE.IlO.tV.IlO>) arrayList, false, "before_".concat(String.valueOf(str)));
            NV();
            arrayList.size();
        }
    }

    private void IlO(List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list, boolean z, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(list, this.vCE, str);
        com.bytedance.sdk.component.vCE.IlO.MY.EO eoLEW = lEW.Bc().lEW();
        this.tV = eoLEW;
        if (eoLEW != null) {
            MY(list, z, jCurrentTimeMillis);
        } else {
            IlO(list, z, jCurrentTimeMillis);
        }
    }

    private void IlO(final List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list, final boolean z, final long j) {
        Cc ccZPa = lEW.Bc().zPa();
        if (ccZPa != null) {
            Executor executorCc = ccZPa.Cc();
            if (list.get(0).Cc() == 1) {
                executorCc = ccZPa.tV();
            }
            if (executorCc == null) {
                return;
            }
            this.rp.incrementAndGet();
            executorCc.execute(new com.bytedance.sdk.component.vCE.IlO.Cc.Cc("csj_log_upload") { // from class: com.bytedance.sdk.component.vCE.IlO.MY.EO.EO.1
                @Override // java.lang.Runnable
                public void run() {
                    EO eo = EO.this;
                    eo.IlO((List<com.bytedance.sdk.component.vCE.IlO.tV.IlO>) list, z, j, eo.vCE);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list, boolean z, long j, int i) {
        EO eo;
        Throwable th;
        com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO;
        MY myIlO;
        try {
            ilO = list.get(0);
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.pFe(), 1);
        } catch (Throwable th2) {
            th = th2;
            eo = this;
        }
        try {
            if (ilO.tV() == 0) {
                myIlO = lEW.Cc().IlO(list);
                IlO(myIlO, list);
                if (myIlO != null) {
                    com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(list, myIlO.tV);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<com.bytedance.sdk.component.vCE.IlO.tV.IlO> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().Bc());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e) {
                    e.getMessage();
                }
                myIlO = lEW.Cc().IlO(jSONObject);
            }
            MY my = myIlO;
            this.rp.decrementAndGet();
            eo = this;
            try {
                eo.IlO(z, my, list, j);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                th.getMessage();
                com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.zLG(), 1);
                eo.rp.decrementAndGet();
            }
        } catch (Throwable th4) {
            th = th4;
            eo = this;
            th.getMessage();
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.zLG(), 1);
            eo.rp.decrementAndGet();
        }
    }

    private void MY(List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list, final boolean z, final long j) {
        this.rp.incrementAndGet();
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.pFe(), 1);
        try {
            HashMap map = new HashMap();
            Iterator<com.bytedance.sdk.component.vCE.IlO.tV.IlO> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.vCE.IlO.tV.IlO next = it.next();
                int iNV = next == null ? 0 : next.NV();
                if (map.get(Integer.valueOf(iNV)) == null) {
                    map.put(Integer.valueOf(iNV), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(iNV))).add(next);
            }
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Integer) it2.next()).intValue();
                if (iIntValue == 0 || lEW.Bc().EO() == null || lEW.Bc().EO().get(Integer.valueOf(iIntValue)) == null) {
                    this.tV.IlO(list, new com.bytedance.sdk.component.vCE.IlO.MY.MY() { // from class: com.bytedance.sdk.component.vCE.IlO.MY.EO.EO.2
                        @Override // com.bytedance.sdk.component.vCE.IlO.MY.MY
                        public void IlO(List<IlO> list2) {
                            try {
                                EO.this.rp.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    IlO ilO = list2.get(i);
                                    if (ilO != null) {
                                        EO.this.IlO(z, ilO.IlO(), ilO.MY(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                } else {
                    lEW.Bc().EO().get(Integer.valueOf(iIntValue)).IlO(list, new com.bytedance.sdk.component.vCE.IlO.MY.MY() { // from class: com.bytedance.sdk.component.vCE.IlO.MY.EO.EO.3
                        @Override // com.bytedance.sdk.component.vCE.IlO.MY.MY
                        public void IlO(List<IlO> list2) {
                            try {
                                EO.this.rp.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    IlO ilO = list2.get(i);
                                    if (ilO != null) {
                                        EO.this.IlO(z, ilO.IlO(), ilO.MY(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            e.getMessage();
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.zLG(), 1);
            this.rp.decrementAndGet();
        }
    }

    private void Cc(int i) {
        if (!IlO()) {
            if (this.hp == null) {
                return;
            }
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.EO(), 1);
            if (this.hp.hasMessages(1)) {
                return;
            }
            if (i == 1) {
                com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.vCE(), 1);
            } else if (i == 2) {
                com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.tV(), 1);
            } else if (i == 3) {
                com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.Cc(), 1);
            }
            this.hp.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.IlO(), 1);
    }

    private void IlO(MY my, List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list) {
        if (my == null || !my.IlO) {
            return;
        }
        List<Object> listIlO = com.bytedance.sdk.component.vCE.IlO.MY.IlO();
        if (list == null || listIlO == null || listIlO.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO : list) {
            if (ilO.Cc() == 1) {
                com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(ilO);
                com.bytedance.sdk.component.vCE.IlO.EO.IlO.Cc(ilO);
                Iterator<Object> it = listIlO.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    private void NV() {
        long jNanoTime;
        if (this.hp.hasMessages(11)) {
            DmF();
        } else {
            Cc(1);
        }
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.MY(), 1);
        if (this.vCE == 2) {
            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.Bc(), 1);
            synchronized (this.EO) {
                try {
                    try {
                        long jNanoTime2 = System.nanoTime();
                        this.EO.wait(5000L);
                        jNanoTime = System.nanoTime() - jNanoTime2;
                        if (!com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY) {
                            boolean z = com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO;
                        }
                    } catch (InterruptedException e) {
                        e.getMessage();
                    }
                    if (jNanoTime < 5000000000L && 5000000000L - jNanoTime >= 50000000) {
                        if (!com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY && !com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO) {
                            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.DM(), 1);
                            EO(2);
                            return;
                        }
                        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.EV(), 1);
                        return;
                    }
                    com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.NV(), 1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(boolean z, MY my, List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list, long j) {
        if (z || my == null) {
            return;
        }
        int i = my.MY;
        int i2 = -2;
        if (my.Cc) {
            i = -1;
        } else if (i < 0) {
            i = -2;
        }
        if (i == 510 || i == 511) {
            i = -2;
        }
        if (my.IlO || ((i < 500 || i >= 509) && i <= 513)) {
            i2 = i;
        }
        if (list != null) {
            list.size();
            this.rp.get();
        }
        IlO(i2, list, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069 A[Catch: all -> 0x00fd, TryCatch #0 {, blocks: (B:5:0x0005, B:8:0x000b, B:53:0x00eb, B:55:0x00ef, B:56:0x00f4, B:18:0x0030, B:20:0x0040, B:22:0x0042, B:24:0x004f, B:26:0x0051, B:28:0x005f, B:29:0x0064, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:36:0x0085, B:37:0x008a, B:39:0x0092, B:40:0x0097, B:41:0x00b4, B:43:0x00c4, B:45:0x00c6, B:47:0x00d3, B:49:0x00d5, B:51:0x00e3, B:52:0x00e8, B:59:0x00fb), top: B:64:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4 A[Catch: all -> 0x00fd, TryCatch #0 {, blocks: (B:5:0x0005, B:8:0x000b, B:53:0x00eb, B:55:0x00ef, B:56:0x00f4, B:18:0x0030, B:20:0x0040, B:22:0x0042, B:24:0x004f, B:26:0x0051, B:28:0x005f, B:29:0x0064, B:30:0x0069, B:32:0x006f, B:34:0x0075, B:36:0x0085, B:37:0x008a, B:39:0x0092, B:40:0x0097, B:41:0x00b4, B:43:0x00c4, B:45:0x00c6, B:47:0x00d3, B:49:0x00d5, B:51:0x00e3, B:52:0x00e8, B:59:0x00fb), top: B:64:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(int i, List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list, long j) {
        synchronized (this.EO) {
            if (list != null) {
                if (this.hp != null) {
                    com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(i, list, j);
                    this.IlO.IlO(i, list);
                    lEW.Bc().zPa();
                    if (i == -2) {
                        com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY = false;
                        com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO = true;
                        if (this.hp.hasMessages(3)) {
                            return;
                        }
                        if (System.currentTimeMillis() - this.lEW < 15000) {
                            return;
                        }
                        this.lEW = System.currentTimeMillis();
                        if (this.hp.hasMessages(2)) {
                            this.hp.removeMessages(2);
                        }
                        IlO(3, 15000L);
                    } else if (i == -1) {
                        if (com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY || com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO) {
                            com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY = false;
                            com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO = false;
                            if (this.hp.hasMessages(2)) {
                                this.hp.removeMessages(2);
                            }
                            if (this.hp.hasMessages(3)) {
                                this.hp.removeMessages(3);
                            }
                            this.lEW = 0L;
                            this.Bc = 0L;
                            this.ea.set(0);
                            this.zPa.set(0);
                            com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.BS(), 1);
                            EO(2);
                        }
                    } else if (i != 0) {
                        if (i != 200) {
                            if (i == 509) {
                                com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY = true;
                                com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO = false;
                                if (this.hp.hasMessages(2)) {
                                    return;
                                }
                                if (System.currentTimeMillis() - this.Bc < 30000) {
                                    return;
                                }
                                this.Bc = System.currentTimeMillis();
                                if (this.hp.hasMessages(3)) {
                                    this.hp.removeMessages(3);
                                }
                                IlO(2, 30000L);
                            }
                        }
                    }
                    if (this.vCE == 2) {
                        this.EO.notify();
                    }
                    this.Cc.size();
                }
            }
        }
    }

    public void IlO(int i, long j) {
        if (this.hp == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        if (i == 2) {
            this.hp.sendMessageDelayed(messageObtain, ((long) (((this.ea.incrementAndGet() - 1) % 4) + 1)) * j);
        } else if (i == 3) {
            this.hp.sendMessageDelayed(messageObtain, ((long) (((this.zPa.incrementAndGet() - 1) % 4) + 1)) * j);
        }
    }
}
