package com.bytedance.sdk.openadsdk.kBB.IlO;

import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private final oeT MY;
    private int IlO = EO.MY;
    private final AtomicBoolean EO = new AtomicBoolean(false);
    private final AtomicBoolean tV = new AtomicBoolean(true);
    private final AtomicInteger Cc = new AtomicInteger(0);
    private long vCE = 0;
    private long Bc = 0;
    private final Runnable lEW = new Runnable() { // from class: com.bytedance.sdk.openadsdk.kBB.IlO.MY.3
        @Override // java.lang.Runnable
        public void run() {
            MY.this.tV();
        }
    };

    public MY(oeT oet) {
        this.MY = oet;
    }

    public void IlO() {
        if (this.Cc.get() != 0) {
            return;
        }
        this.IlO = this.MY.nu() * 1000;
        this.Cc.set(1);
        this.vCE = SystemClock.elapsedRealtime();
        Handler handlerIlO = IlO.IlO();
        if (handlerIlO != null) {
            handlerIlO.postDelayed(this.lEW, this.IlO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tV() {
        if (this.EO.compareAndSet(false, true)) {
            MY();
            final long jElapsedRealtime = this.Bc + (SystemClock.elapsedRealtime() - this.vCE);
            this.Bc = jElapsedRealtime;
            mmj.EO(new lEW("ev_tracker") { // from class: com.bytedance.sdk.openadsdk.kBB.IlO.MY.1
                @Override // java.lang.Runnable
                public void run() {
                    String strIlO = zLG.IlO(MY.this.MY);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ev_wait_time_server", MY.this.MY.nu() * 1000);
                        jSONObject.put("ev_wait_time_client", jElapsedRealtime);
                    } catch (JSONException e) {
                        com.bytedance.sdk.component.utils.oeT.EO("EvTracker", e.getMessage());
                    }
                    com.bytedance.sdk.openadsdk.tV.EO.MY(MY.this.MY, strIlO, MY.this.MY.VVb(), jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cc() {
        if (this.Cc.get() == 2) {
            this.vCE = SystemClock.elapsedRealtime();
            Handler handlerIlO = IlO.IlO();
            if (handlerIlO != null) {
                handlerIlO.postDelayed(this.lEW, ((long) this.IlO) - this.Bc);
            }
            this.Cc.set(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vCE() {
        if (this.Cc.get() != 1 || this.vCE == 0) {
            return;
        }
        Handler handlerIlO = IlO.IlO();
        if (handlerIlO != null) {
            handlerIlO.removeCallbacks(this.lEW);
        }
        this.Bc += SystemClock.elapsedRealtime() - this.vCE;
        this.vCE = 0L;
        this.Cc.set(2);
    }

    public void MY() {
        this.Cc.set(3);
        Handler handlerIlO = IlO.IlO();
        if (handlerIlO != null) {
            handlerIlO.removeCallbacks(this.lEW);
        }
    }

    public void IlO(final int i) {
        Handler handlerIlO;
        if (this.Cc.get() == 3 || (handlerIlO = IlO.IlO()) == null) {
            return;
        }
        handlerIlO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.kBB.IlO.MY.2
            @Override // java.lang.Runnable
            public void run() {
                if (i == 4 && MY.this.tV.get()) {
                    MY.this.Cc();
                    return;
                }
                int i2 = i;
                if (i2 == 8) {
                    MY.this.vCE();
                } else if (i2 == 5) {
                    MY.this.tV();
                }
            }
        });
    }

    public void IlO(boolean z) {
        this.tV.set(z);
    }

    public boolean EO() {
        return this.Cc.get() == 3;
    }
}
