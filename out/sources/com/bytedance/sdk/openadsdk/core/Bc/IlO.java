package com.bytedance.sdk.openadsdk.core.Bc;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.settings.vCE;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static volatile long EO;
    private static volatile IlO IlO;
    private static volatile boolean MY;
    private Handler Cc;
    private final Queue<C0264IlO> tV = new LinkedList();
    private final vCE vCE = cl.tV();

    private IlO() {
    }

    public static IlO IlO() {
        if (IlO == null) {
            synchronized (IlO.class) {
                if (IlO == null) {
                    IlO = new IlO();
                }
            }
        }
        return IlO;
    }

    private synchronized boolean MY(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOeT = this.vCE.oeT();
        long jAXM = this.vCE.AXM();
        if (this.tV.size() > 0 && this.tV.size() >= iOeT) {
            long jAbs = Math.abs(jCurrentTimeMillis - this.tV.peek().IlO);
            if (jAbs <= jAXM) {
                MY(jAXM - jAbs);
                return true;
            }
            this.tV.poll();
            this.tV.offer(new C0264IlO(jCurrentTimeMillis, str));
        } else {
            this.tV.offer(new C0264IlO(jCurrentTimeMillis, str));
        }
        return false;
    }

    public synchronized boolean IlO(String str) {
        if (MY(str)) {
            IlO(true);
            IlO(EO);
        } else {
            IlO(false);
        }
        return MY;
    }

    private synchronized void IlO(long j) {
        if (this.Cc == null) {
            this.Cc = new Handler(Looper.getMainLooper());
        }
        this.Cc.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Bc.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                IlO.this.IlO(false);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void IlO(boolean z) {
        MY = z;
    }

    public synchronized boolean MY() {
        return MY;
    }

    private synchronized void MY(long j) {
        EO = j;
    }

    public synchronized String EO() {
        String str;
        HashMap map = new HashMap();
        for (C0264IlO c0264IlO : this.tV) {
            if (map.containsKey(c0264IlO.MY)) {
                map.put(c0264IlO.MY, Integer.valueOf(((Integer) map.get(c0264IlO.MY)).intValue() + 1));
            } else {
                map.put(c0264IlO.MY, 1);
            }
        }
        str = "";
        int i = Integer.MIN_VALUE;
        for (String str2 : map.keySet()) {
            int iIntValue = ((Integer) map.get(str2)).intValue();
            if (i < iIntValue) {
                str = str2;
                i = iIntValue;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Bc.IlO$IlO, reason: collision with other inner class name */
    private static class C0264IlO {
        private final long IlO;
        private final String MY;

        private C0264IlO(long j, String str) {
            this.IlO = j;
            this.MY = str;
        }
    }
}
