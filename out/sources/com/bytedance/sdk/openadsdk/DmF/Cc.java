package com.bytedance.sdk.openadsdk.DmF;

import com.bytedance.sdk.component.Cc.DmF;
import com.bytedance.sdk.component.Cc.xF;

/* JADX INFO: loaded from: classes9.dex */
public class Cc implements xF {
    private static int IlO;
    private final String Cc;
    private long EO;
    private long MY = 0;
    private boolean tV;

    private String EO(String str, DmF dmF) {
        return str;
    }

    public Cc() {
        IlO++;
        this.Cc = "image_request_" + IlO;
    }

    @Override // com.bytedance.sdk.component.Cc.xF
    public void IlO(String str, DmF dmF) {
        if (!this.tV) {
            dmF.IlO();
            dmF.MY();
            dmF.EO();
            this.tV = true;
        }
        this.MY = System.currentTimeMillis();
        EO(str, dmF);
    }

    @Override // com.bytedance.sdk.component.Cc.xF
    public void MY(String str, DmF dmF) {
        this.EO += System.currentTimeMillis() - this.MY;
        EO(str, dmF);
    }
}
