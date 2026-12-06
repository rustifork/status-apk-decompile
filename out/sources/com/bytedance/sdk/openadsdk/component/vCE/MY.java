package com.bytedance.sdk.openadsdk.component.vCE;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements Handler.Callback {
    private boolean Bc;
    private IlO EO;
    private long EV;
    private final com.bytedance.sdk.openadsdk.component.lEW.IlO MY;
    private long NV;
    private boolean rp;
    private Handler IlO = new Handler(Looper.myLooper(), this);
    private int tV = 0;
    private int Cc = 5;
    private int vCE = 0;
    private final int lEW = 1000;
    private int DmF = 1000;

    public MY(com.bytedance.sdk.openadsdk.component.lEW.IlO ilO) {
        this.MY = ilO;
    }

    public void IlO(int i) {
        this.tV = i;
        int i2 = this.Cc - i;
        this.MY.MY(i2);
        boolean z = true;
        if (i <= 0) {
            IlO ilO = this.EO;
            if (ilO != null && !this.Bc) {
                ilO.MY();
                this.Bc = true;
            }
            i = 0;
        }
        IlO ilO2 = this.EO;
        if (ilO2 != null) {
            int i3 = this.vCE;
            int i4 = i3 - i2;
            if (i != 0 && i2 < i3) {
                z = false;
            }
            ilO2.IlO(i4, z);
        }
    }

    public void IlO(float f) {
        int i = (int) f;
        this.Cc = i;
        if (i <= 0) {
            this.Cc = 5;
        }
    }

    public void IlO(IlO ilO) {
        this.EO = ilO;
    }

    public int IlO() {
        return this.vCE;
    }

    public void MY(int i) {
        this.vCE = Math.min(i, this.Cc);
    }

    public void MY() {
        Handler handler = this.IlO;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.Cc, 0));
        }
    }

    public void EO() {
        if (this.IlO != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = this.tV;
            this.IlO.sendMessage(messageObtain);
        }
    }

    public void tV() {
        Handler handler = this.IlO;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    public void Cc() {
        this.IlO.removeCallbacksAndMessages(null);
        this.IlO = null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 100 && this.IlO != null) {
            int i = message.arg1;
            IlO(i);
            if (i > 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i - 1;
                this.IlO.sendMessageDelayed(messageObtain, this.DmF);
            }
        }
        return true;
    }

    public void IlO(int i, float f, boolean z) {
        com.bytedance.sdk.openadsdk.component.lEW.IlO ilO;
        if ((i == 1 || i == 2) && this.rp != z) {
            this.rp = z;
            if (i == 1 && (ilO = this.MY) != null) {
                ilO.IlO(z);
            }
            if (z) {
                try {
                    this.DmF = (int) (1000.0f / f);
                    this.EV = System.currentTimeMillis();
                    return;
                } catch (Throwable unused) {
                }
            } else {
                long jCurrentTimeMillis = this.NV + (System.currentTimeMillis() - this.EV);
                this.NV = jCurrentTimeMillis;
                com.bytedance.sdk.openadsdk.component.lEW.IlO ilO2 = this.MY;
                if (ilO2 != null) {
                    ilO2.IlO(jCurrentTimeMillis);
                }
            }
            this.DmF = 1000;
        }
    }
}
