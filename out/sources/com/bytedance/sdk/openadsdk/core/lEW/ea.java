package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class ea extends com.bytedance.sdk.openadsdk.core.rp.MY.vCE implements View.OnClickListener {

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private boolean f5392cl;

    @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE
    protected void IlO(boolean z) {
    }

    public ea(Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, String str, com.bytedance.sdk.openadsdk.tV.Bc bc, boolean z) {
        super(context, oet, false, str, false, false, bc);
        this.f5392cl = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
        setNeedSelfManagerVideo(!z);
    }

    public void IlO(int i, int i2) {
        if (this.MY != null) {
            this.MY.MY(i, i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE
    protected void MY() {
        if (!this.Cc || !kBB.MY(this.rp)) {
            this.tV = false;
        }
        super.MY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE
    protected void EO() {
        if (this.f5392cl) {
            super.EO();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.f5392cl = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        if (this.MY != null) {
            this.MY.Cc(z);
        }
    }

    public void tV() {
        if (this.NV != null) {
            BS.IlO((View) this.NV, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        if (this.DmF != null && this.DmF.getVisibility() == 0) {
            es();
        } else {
            super.onWindowVisibilityChanged(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (this.DmF != null && this.DmF.getVisibility() == 0) {
            es();
        } else {
            super.onWindowFocusChanged(z);
        }
    }

    private void cL() {
        BS.IlO((View) this.Bc, 0);
        BS.IlO((View) this.lEW, 0);
        BS.IlO((View) this.NV, 8);
    }

    private void es() {
        Bc();
        if (this.Bc != null) {
            if (this.Bc.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.IlO.fdM().NV(), this.IlO.fdM().EO(), this.IlO.fdM().MY(), this.lEW, this.IlO);
            }
        }
        cL();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.DmF != null && this.DmF.getVisibility() == 0) {
            BS.Cc(this.Bc);
        }
        EO();
    }

    public void setShowAdInteractionView(boolean z) {
        com.bytedance.sdk.openadsdk.core.rp.MY.Cc ccXF;
        if (this.MY == null || (ccXF = this.MY.EV()) == null) {
            return;
        }
        ccXF.IlO(z);
    }

    protected void Cc() {
        Bc();
        BS.IlO((View) this.Bc, 0);
    }
}
