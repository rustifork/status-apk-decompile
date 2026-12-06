package com.bytedance.sdk.openadsdk.core.EO;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.kBB.MY.Cc;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends com.bytedance.sdk.openadsdk.core.Cc.EO {
    protected boolean Bc;
    protected PAGBannerAdWrapperListener Cc;
    private boolean DmF;
    protected oeT EO;
    protected final Context IlO;
    protected xF MY;
    private int lEW;
    protected AdSlot tV;
    protected String vCE;

    public tV(Context context, oeT oet, AdSlot adSlot, boolean z) {
        super(context);
        this.vCE = "banner_ad";
        this.Bc = false;
        this.lEW = -1;
        this.DmF = false;
        if (oet != null && oet.oc() != 2) {
            oet.rp(1);
        }
        this.Bc = z;
        this.IlO = context;
        this.EO = oet;
        this.tV = adSlot;
        EO();
        AdSlot adSlot2 = this.tV;
        if (adSlot2 != null) {
            IlO(adSlot2.getExpressViewAcceptedWidth(), this.tV.getExpressViewAcceptedHeight());
        }
    }

    public void setCurrentIndex(int i) {
        this.lEW = i;
    }

    protected void EO() {
        xF xFVar = new xF(this.IlO, this.EO, this.tV, this.vCE) { // from class: com.bytedance.sdk.openadsdk.core.EO.tV.1
            @Override // com.bytedance.sdk.openadsdk.core.lEW.xF
            protected Cc.IlO EO(int i) {
                return tV.this.IlO(super.EO(i));
            }
        };
        this.MY = xFVar;
        addView(xFVar, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.Cc;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    protected Cc.IlO IlO(Cc.IlO ilO) {
        int i;
        if (this.Bc && (i = this.lEW) >= 0) {
            ilO.MY = i;
        }
        return ilO;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.Cc = pAGBannerAdWrapperListener;
        xF xFVar = this.MY;
        if (xFVar != null) {
            xFVar.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.Cc() { // from class: com.bytedance.sdk.openadsdk.core.EO.tV.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.Cc
                public void IlO() {
                    tV.this.Cc.onAdClicked();
                }
            });
            this.MY.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.EO.tV.3
                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                    if (tV.this.EO == null || !tV.this.EO.Os() || tV.this.Cc == null) {
                        return;
                    }
                    tV.this.Cc.onAdClicked();
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                    if (tV.this.Cc != null) {
                        tV.this.Cc.onRenderFail(tV.this, str, i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    if (tV.this.MY != null) {
                        tV.this.MY.setSoundMute(true);
                    }
                    if (tV.this.MY != null && !com.bytedance.sdk.openadsdk.core.NV.tV.IlO(tV.this.MY.getDynamicShowType())) {
                        tV.this.IlO(f, f2);
                    }
                    if (tV.this.DmF) {
                        tV.this.MY.hp();
                    }
                    if (tV.this.Cc != null) {
                        tV.this.Cc.onRenderSuccess(tV.this, f, f2);
                    }
                }
            });
        }
    }

    protected void IlO(float f, float f2) {
        int iMY = BS.MY(this.IlO, f);
        int iMY2 = BS.MY(this.IlO, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iMY, iMY2);
        }
        layoutParams.width = iMY;
        layoutParams.height = iMY2;
        setLayoutParams(layoutParams);
    }

    public void Cc() {
        xF xFVar = this.MY;
        if (xFVar != null) {
            xFVar.bWL();
        }
    }

    public void tV() {
        if (this.MY != null) {
            com.bytedance.sdk.openadsdk.core.DmF.MY().vCE(this.MY.getClosedListenerKey());
            removeView(this.MY);
            this.MY.zPa();
            this.MY = null;
        }
        com.bytedance.sdk.openadsdk.core.DmF.MY().vAh();
    }

    public xF getCurView() {
        return this.MY;
    }

    public void setIsShow(boolean z) {
        this.DmF = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.MY == null) {
            EO();
        }
        com.bytedance.sdk.openadsdk.utils.tV.IlO(this, this.EO);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
