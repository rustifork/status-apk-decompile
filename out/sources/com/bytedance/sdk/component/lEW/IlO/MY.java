package com.bytedance.sdk.component.lEW.IlO;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.vSq;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends vSq implements EO {
    private final HandlerThread MY;

    MY(HandlerThread handlerThread, vSq.IlO ilO) {
        super(handlerThread.getLooper(), ilO);
        this.MY = handlerThread;
    }

    @Override // com.bytedance.sdk.component.lEW.IlO.EO
    public void IlO() {
        removeCallbacksAndMessages(null);
        if (this.IlO != null) {
            this.IlO.clear();
            this.IlO = null;
        }
    }

    public void IlO(vSq.IlO ilO) {
        this.IlO = new WeakReference<>(ilO);
    }

    public void MY() {
        HandlerThread handlerThread = this.MY;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }
}
