package com.bytedance.sdk.openadsdk.xF.IlO;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.rp.vCE;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends IlO {
    private FrameLayout Cc;
    private vCE EO;
    private volatile boolean MY;
    private final FrameLayout tV;
    private String vCE;

    public MY(Context context, oeT oet, int i, boolean z, FrameLayout frameLayout, String str) {
        super(context, oet, i, z, frameLayout);
        this.tV = frameLayout;
        this.vCE = str;
        MY(false);
        int iEO = BS.EO(context);
        int iCc = BS.Cc(context);
        if (i == 1) {
            if (iEO <= iCc) {
                this.IlO.layout(0, 0, iEO, iCc);
                return;
            }
        } else {
            if (i != 2) {
                return;
            }
            if (iEO > iCc) {
                this.IlO.layout(0, 0, iEO, iCc);
                return;
            }
        }
        this.IlO.layout(0, 0, iCc, iEO);
    }

    public void Bc() {
        super.IlO(true, new vCE() { // from class: com.bytedance.sdk.openadsdk.xF.IlO.MY.1
            @Override // com.bytedance.sdk.openadsdk.rp.vCE
            public void IlO() {
                if (MY.this.EO != null) {
                    MY.this.EO.IlO();
                } else {
                    MY.this.MY = true;
                }
            }
        });
    }

    public void IlO(FrameLayout frameLayout, vCE vce) {
        this.Cc = frameLayout;
        frameLayout.addView(this.tV);
        this.EO = vce;
        if (this.MY) {
            this.EO.IlO();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.xF.IlO.IlO
    public void IlO() {
        this.Cc.setVisibility(0);
        super.IlO();
    }

    public String lEW() {
        return this.vCE;
    }
}
