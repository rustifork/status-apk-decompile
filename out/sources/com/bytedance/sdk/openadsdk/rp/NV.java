package com.bytedance.sdk.openadsdk.rp;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes9.dex */
public class NV {
    private final AudioManager IlO;
    private int MY = -1;
    private boolean EO = false;

    public NV(Context context) {
        this.IlO = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public int IlO() {
        return this.MY;
    }

    public void IlO(boolean z) {
        IlO(z, false);
    }

    public void IlO(boolean z, boolean z2) {
        if (this.IlO == null) {
            return;
        }
        int i = 0;
        if (z) {
            int iBc = DeviceUtils.Bc();
            if (iBc != 0) {
                this.MY = iBc;
            } else if (!z2) {
                return;
            }
            IlO(3, 0, 0);
            this.EO = true;
            return;
        }
        int iDmF = this.MY;
        if (iDmF == 0) {
            iDmF = DeviceUtils.DmF() / 15;
        } else {
            if (iDmF == -1) {
                if (!z2) {
                    return;
                } else {
                    iDmF = DeviceUtils.DmF() / 15;
                }
            }
            this.MY = -1;
            IlO(3, iDmF, i);
            this.EO = true;
        }
        i = 1;
        this.MY = -1;
        IlO(3, iDmF, i);
        this.EO = true;
    }

    private void IlO(int i, int i2, int i3) {
        try {
            this.IlO.setStreamVolume(i, i2, i3);
        } catch (Throwable unused) {
        }
    }
}
