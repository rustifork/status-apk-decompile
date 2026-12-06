package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.rp.MY.vCE;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;

/* JADX INFO: loaded from: classes9.dex */
public class es extends xF implements EO.InterfaceC0204EO, EO.tV {
    boolean Bc;
    int Cc;
    private com.bytedance.sdk.openadsdk.core.rp.MY.vCE DM;
    boolean EO;
    private ea IlO;
    int MY;
    private com.bytedance.sdk.openadsdk.IlO.MY.EO YA;
    private com.bytedance.sdk.openadsdk.multipro.MY.IlO dY;
    int lEW;
    private long lMM;
    private boolean mmj;
    private long nvX;
    boolean tV;
    boolean vCE;

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public void IlO() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public void MY() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public void vCE() {
    }

    public es(Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, AdSlot adSlot, String str, boolean z) {
        super(context, oet, adSlot, str, false, true);
        this.MY = 1;
        this.EO = false;
        this.tV = true;
        this.vCE = true;
        this.Bc = true;
        this.lEW = -1;
        this.mmj = z;
        DmF();
    }

    public boolean lEW() {
        return this.mmj;
    }

    protected void DmF() {
        this.hp = new FrameLayout(this.DmF);
        int iHFV = this.rp != null ? this.rp.hFV() : 0;
        this.Cc = iHFV;
        tV(iHFV);
        oeT();
        addView(this.hp, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.rp.Bc() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.1
            @Override // com.bytedance.sdk.openadsdk.rp.Bc
            public void IlO(final com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
                mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        es.this.IlO(bwl, true);
                    }
                });
            }
        });
    }

    private void oeT() {
        try {
            this.dY = new com.bytedance.sdk.openadsdk.multipro.MY.IlO();
            ea eaVar = new ea(this.DmF, this.rp, this.NV, this.OOq, this.mmj);
            this.IlO = eaVar;
            eaVar.setShouldCheckNetChange(false);
            this.IlO.setControllerStatusCallBack(new vCE.MY() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.2
                @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE.MY
                public void IlO(boolean z, long j, long j2, long j3, boolean z2) {
                    es.this.dY.IlO = z;
                    es.this.dY.Cc = j;
                    es.this.dY.vCE = j2;
                    es.this.dY.Bc = j3;
                    es.this.dY.tV = z2;
                }
            });
            this.IlO.setVideoAdLoadListener(this);
            this.IlO.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.NV)) {
                this.IlO.setIsAutoPlay(this.EO ? this.EV.isAutoPlay() : this.tV);
            } else if ("open_ad".equals(this.NV)) {
                this.IlO.setIsAutoPlay(true);
            } else {
                this.IlO.setIsAutoPlay(this.tV);
            }
            if ("open_ad".equals(this.NV)) {
                this.IlO.IlO(true, "initVideo");
            } else {
                this.kBB = com.bytedance.sdk.openadsdk.core.cl.tV().MY(String.valueOf(this.Cc));
                this.IlO.IlO(this.kBB, "initVideo");
            }
            this.IlO.tV();
        } catch (Exception unused) {
            this.IlO = null;
        }
    }

    void tV(int i) {
        int iMY = com.bytedance.sdk.openadsdk.core.cl.tV().MY(i);
        if (3 == iMY) {
            this.EO = false;
            this.tV = false;
        } else if (4 == iMY) {
            this.EO = true;
        } else {
            int iEO = com.bytedance.sdk.component.utils.xF.EO(com.bytedance.sdk.openadsdk.core.cl.IlO());
            if (1 == iMY) {
                this.EO = false;
                this.tV = zLG.tV(iEO);
            } else if (2 == iMY) {
                if (zLG.Cc(iEO) || zLG.tV(iEO) || zLG.vCE(iEO)) {
                    this.EO = false;
                    this.tV = true;
                }
            } else if (5 == iMY && (zLG.tV(iEO) || zLG.vCE(iEO))) {
                this.EO = false;
                this.tV = true;
            }
        }
        if (this.tV) {
            return;
        }
        this.MY = 3;
    }

    public com.bytedance.sdk.openadsdk.multipro.MY.IlO getVideoModel() {
        return this.dY;
    }

    private void setShowAdInteractionView(boolean z) {
        ea eaVar = this.IlO;
        if (eaVar != null) {
            eaVar.setShowAdInteractionView(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.component.adexpress.MY.ea
    public void IlO(com.bytedance.sdk.component.adexpress.MY.tV<? extends View> tVVar, com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        this.vSq = tVVar;
        this.lEW = tVVar.EO();
        if ((this.vSq instanceof kBB) && ((kBB) this.vSq).zPa() != null) {
            ((kBB) this.vSq).zPa().IlO((bWL) this);
        }
        if (bwl != null && bwl.EO()) {
            MY(bwl);
        }
        super.IlO(tVVar, bwl);
    }

    private void MY(final com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        if (bwl == null) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.3
            @Override // java.lang.Runnable
            public void run() {
                es.this.EO(bwl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IlO(com.bytedance.sdk.component.adexpress.MY.bWL bwl, boolean z) {
        int i;
        double dVCE = bwl.vCE();
        double dBc = bwl.Bc();
        double dLEW = bwl.lEW();
        double dDmF = bwl.DmF();
        if ((dLEW == 0.0d || dDmF == 0.0d) && (i = this.lEW) != 7 && i != 10 && i != 9) {
            return false;
        }
        int iMY = BS.MY(this.DmF, (float) dVCE);
        int iMY2 = BS.MY(this.DmF, (float) dBc);
        int iMY3 = BS.MY(this.DmF, (float) dLEW);
        int iMY4 = BS.MY(this.DmF, (float) dDmF);
        float fMin = Math.min(Math.min(BS.MY(this.DmF, bwl.rp()), BS.MY(this.DmF, bwl.hp())), Math.min(BS.MY(this.DmF, bwl.bWL()), BS.MY(this.DmF, bwl.ea())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.hp.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iMY3, iMY4);
        }
        layoutParams.width = iMY3;
        layoutParams.height = iMY4;
        layoutParams.topMargin = iMY2;
        layoutParams.leftMargin = iMY;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.hp.setLayoutParams(layoutParams);
        BS.MY(this.hp, fMin);
        ea eaVar = this.IlO;
        if (eaVar == null || !z) {
            return true;
        }
        eaVar.IlO(iMY3, iMY4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(com.bytedance.sdk.component.adexpress.MY.bWL bwl) {
        if (IlO(bwl, false)) {
            this.hp.removeAllViews();
            if (this.IlO != null) {
                int i = this.lEW;
                if ((i == 7 || i == 10) && (bwl instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.MY)) {
                    FrameLayout frameLayoutZPa = ((com.bytedance.sdk.openadsdk.core.NV.Cc.MY) bwl).zPa();
                    if (frameLayoutZPa != null) {
                        frameLayoutZPa.removeAllViews();
                        frameLayoutZPa.addView(this.IlO, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (bwl.IlO() != null) {
                    if (this.Bc) {
                        bwl.IlO().setTag(com.bytedance.sdk.component.adexpress.dynamic.IlO.vCE, 1);
                        ((FrameLayout) bwl.IlO()).removeAllViews();
                        ((FrameLayout) bwl.IlO()).addView(this.IlO, new FrameLayout.LayoutParams(-1, -1));
                        this.Bc = false;
                    }
                } else {
                    this.hp.addView(this.IlO);
                }
                this.IlO.IlO(0L, true, false);
                tV(this.Cc);
                if (!com.bytedance.sdk.component.utils.xF.tV(this.DmF) && !this.tV && this.vCE) {
                    this.IlO.Cc();
                }
                if (TextUtils.equals("embeded_ad", this.NV)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public void IlO(boolean z, String str) {
        ea eaVar;
        new Object[]{"onMuteVideo,mute:", Boolean.valueOf(z), str};
        if (this.rp.Tgn() || (eaVar = this.IlO) == null) {
            return;
        }
        eaVar.IlO(z, str);
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public void IlO(int i) {
        ea eaVar = this.IlO;
        if (eaVar == null) {
            return;
        }
        if (i == 1) {
            eaVar.IlO(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            eaVar.setCanInterruptVideoPlay(true);
            this.IlO.performClick();
        } else if (i == 4) {
            eaVar.getNativeVideoController().tV();
        } else {
            if (i != 5) {
                return;
            }
            eaVar.IlO(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.component.adexpress.MY.lEW
    public void IlO(View view, int i, com.bytedance.sdk.component.adexpress.EO eo) {
        if (i == -1 || eo == null) {
            return;
        }
        if (i == 11) {
            try {
                ea eaVar = this.IlO;
                if (eaVar != null) {
                    eaVar.setCanInterruptVideoPlay(true);
                    this.IlO.performClick();
                    if (this.bWL) {
                        this.IlO.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.xJ).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.IlO(view, i, eo);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public long EO() {
        return this.lMM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public long tV() {
        return this.lMM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public int Cc() {
        ea eaVar;
        if (this.MY == 3 && (eaVar = this.IlO) != null) {
            eaVar.tV();
        }
        ea eaVar2 = this.IlO;
        if (eaVar2 == null || !eaVar2.getNativeVideoController().hp()) {
            return this.MY;
        }
        return 1;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void e_() {
        this.vCE = false;
        this.MY = 2;
        com.bytedance.sdk.openadsdk.IlO.MY.EO eo = this.YA;
        if (eo != null) {
            eo.IlO(null);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void f_() {
        this.vCE = false;
        this.bWL = true;
        this.MY = 3;
        com.bytedance.sdk.openadsdk.IlO.MY.EO eo = this.YA;
        if (eo != null) {
            eo.MY(null);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void g_() {
        this.vCE = false;
        this.bWL = false;
        this.MY = 2;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void IlO(long j, long j2) {
        this.vCE = false;
        int i = this.MY;
        if (i != 5 && i != 3 && j > this.lMM) {
            this.MY = 2;
        }
        this.lMM = j;
        this.nvX = j2;
        if (this.oc != null && this.oc.MY() != null) {
            this.oc.MY().setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        if (this.vSq instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.EO) {
            ((com.bytedance.sdk.openadsdk.core.NV.Cc.EO) this.vSq).setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        MY(j, j2);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void h_() {
        this.vCE = false;
        this.MY = 5;
        if (this.oc != null && this.oc.MY() != null) {
            this.oc.MY().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.IlO.MY.EO eo = this.YA;
        if (eo != null) {
            eo.EO(null);
        }
        if (this.vSq instanceof com.bytedance.sdk.openadsdk.core.NV.Cc.EO) {
            ((com.bytedance.sdk.openadsdk.core.NV.Cc.EO) this.vSq).onvideoComplate();
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV
    public void IlO(int i, int i2) {
        this.lMM = this.nvX;
        this.MY = 4;
        com.bytedance.sdk.openadsdk.IlO.MY.EO eo = this.YA;
        if (eo != null) {
            eo.IlO(i, i2);
        }
    }

    public void setBackupVideoView(com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce) {
        this.DM = vce;
    }

    public void NV() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.DM;
        if (vce != null) {
            vce.hp();
            return;
        }
        ea eaVar = this.IlO;
        if (eaVar != null) {
            eaVar.hp();
        }
    }

    public void EV() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.DM;
        if (vce != null) {
            vce.ea();
            return;
        }
        ea eaVar = this.IlO;
        if (eaVar != null) {
            eaVar.ea();
        }
    }

    protected ea getExpressVideoView() {
        return this.IlO;
    }

    public com.bytedance.sdk.openadsdk.core.rp.MY.EO getVideoController() {
        ea eaVar = this.IlO;
        if (eaVar != null) {
            return eaVar.getNativeVideoController();
        }
        return null;
    }

    public void rp() {
        com.bytedance.sdk.openadsdk.core.rp.MY.EO videoController = getVideoController();
        if (videoController instanceof com.bytedance.sdk.openadsdk.core.rp.MY.EO) {
            videoController.IlO(3, true);
        }
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.IlO.MY.EO eo) {
        this.YA = eo;
    }

    public com.bytedance.sdk.openadsdk.IlO.MY.EO getVideoAdListener() {
        return this.YA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.xF, com.bytedance.sdk.openadsdk.core.lEW.bWL
    public void IlO(int i, String str) {
        this.es = i;
        this.xF = str;
    }

    private void MY(long j, long j2) {
        int iAbs = (int) Math.abs(((long) this.es) - j);
        if (this.es < 0 || iAbs > 500 || this.es > j2 || iAbs >= 500 || this.AXM.contains(this.xF)) {
            return;
        }
        if (this.es > j) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.es.4
                @Override // java.lang.Runnable
                public void run() {
                    es.this.IlO.setCanInterruptVideoPlay(true);
                    es.this.IlO.performClick();
                    es esVar = es.this;
                    esVar.MY(esVar.es, es.this.xF);
                }
            }, iAbs);
        } else {
            this.IlO.setCanInterruptVideoPlay(true);
            this.IlO.performClick();
            MY(this.es, this.xF);
        }
        this.AXM.add(this.xF);
    }
}
