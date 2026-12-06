package com.bytedance.sdk.openadsdk.multipro.aidl.MY;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends IFullScreenVideoAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.IlO.EO.MY IlO;

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    public EO(com.bytedance.sdk.openadsdk.IlO.EO.MY my) {
        this.IlO = my;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO() {
        this.IlO = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.EO.1
            @Override // java.lang.Runnable
            public void run() {
                if (EO.this.IlO != null) {
                    EO.this.IlO.IlO();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.EO.2
            @Override // java.lang.Runnable
            public void run() {
                if (EO.this.IlO != null) {
                    EO.this.IlO.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.IlO == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.MY.EO.3
            @Override // java.lang.Runnable
            public void run() {
                if (EO.this.IlO != null) {
                    EO.this.IlO.MY();
                }
                EO.this.IlO();
            }
        });
    }
}
