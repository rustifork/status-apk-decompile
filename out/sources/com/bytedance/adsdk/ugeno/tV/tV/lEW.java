package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.adsdk.ugeno.Bc.DmF;

/* JADX INFO: loaded from: classes9.dex */
public class lEW extends IlO implements DmF.IlO {
    private int EV;
    private int bWL;
    private Handler hp;
    private int rp;

    public lEW(Context context) {
        super(context);
        this.rp = 0;
        this.hp = new com.bytedance.adsdk.ugeno.Bc.DmF(Looper.getMainLooper(), this);
        this.bWL = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.tV.tV.IlO
    public boolean IlO(Object... objArr) {
        if (this.Cc != null) {
            int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.Cc.get("loop"), 0);
            this.EV = iIlO;
            if (iIlO <= 0) {
                this.bWL = -1;
            } else {
                this.bWL = iIlO;
            }
            this.rp = com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.Cc.get(TypedValues.TransitionType.S_DURATION), 0);
        }
        this.hp.sendEmptyMessageDelayed(1001, this.rp);
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.Bc.DmF.IlO
    public void IlO(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        Log.d("UGBaseEventMonitor", "handleMsg: execute timer event" + this.bWL);
        this.IlO.IlO(this.MY, this.vCE, this.EO.MY());
        int i3 = this.bWL - 1;
        this.bWL = i3;
        if (i3 < 0 && (i2 = this.rp) != 0) {
            this.hp.sendEmptyMessageDelayed(1001, i2);
        } else if (i3 > 0 && (i = this.rp) != 0) {
            this.hp.sendEmptyMessageDelayed(1001, i);
        } else {
            this.hp.removeMessages(1001);
        }
    }
}
