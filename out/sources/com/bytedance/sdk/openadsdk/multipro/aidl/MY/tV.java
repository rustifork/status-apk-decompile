package com.bytedance.sdk.openadsdk.multipro.aidl.MY;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends IRewardAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.IlO.Cc.IlO IlO;

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    public tV(com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO) {
        this.IlO = ilO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO() {
        this.IlO = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV.1
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.IlO != null) {
                    tV.this.IlO.IlO();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV.2
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.IlO != null) {
                    tV.this.IlO.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV.3
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.IlO != null) {
                    tV.this.IlO.MY();
                }
                tV.this.IlO();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean z, final int i, final String str, final int i2, final String str2) throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV.4
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.IlO != null) {
                    tV.this.IlO.IlO(z, i, str, i2, str2);
                }
            }
        });
    }
}
