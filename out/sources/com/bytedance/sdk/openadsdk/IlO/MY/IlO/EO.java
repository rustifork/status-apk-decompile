package com.bytedance.sdk.openadsdk.IlO.MY.IlO;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IlO.MY.lEW;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.NV.tV;
import com.bytedance.sdk.openadsdk.core.lEW.es;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends lEW {
    protected AdSlot DmF;
    protected String EV;
    protected xF NV;
    protected final Context lEW;
    private boolean rp;

    public EO(Context context, oeT oet, AdSlot adSlot) {
        super(context, oet, 5, true);
        this.EV = "embeded_ad";
        this.rp = false;
        this.MY.rp(1);
        this.tV.IlO(this);
        this.lEW = context;
        this.DmF = adSlot;
        IlO();
        MY();
    }

    protected void IlO() {
        this.NV = new xF(this.lEW, this.MY, this.DmF, this.EV);
        EO();
    }

    private void MY() {
        xF xFVar = this.NV;
        if (xFVar != null) {
            xFVar.setBackupListener(new com.bytedance.sdk.component.adexpress.MY.EO() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO.1
                @Override // com.bytedance.sdk.component.adexpress.MY.EO
                public boolean IlO(ViewGroup viewGroup, int i) {
                    IlO ilO = new IlO(EO.this.NV.getContext());
                    ilO.setExtraFuncationHelper(EO.this.tV);
                    ilO.IlO(EO.this.NV);
                    return true;
                }
            });
        }
    }

    protected void EO() {
        xF xFVar = this.NV;
        if (xFVar != null) {
            xFVar.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    if (!EO.this.NV.cL()) {
                        EO.this.IlO(f, f2);
                        if (EO.this.rp) {
                            EO.this.NV.hp();
                            return;
                        }
                        return;
                    }
                    com.bytedance.sdk.openadsdk.IlO.MY.MY my = new com.bytedance.sdk.openadsdk.IlO.MY.MY(EO.this.lEW, EO.this.MY, 5, EO.this.DmF, EO.this.tV, EO.this.IlO);
                    EO eo = EO.this;
                    if (eo instanceof MY) {
                        my.IlO(((es) eo.tV()).getVideoAdListener());
                    }
                    EO.this.tV.IlO((com.bytedance.sdk.openadsdk.core.MY.IlO) EO.this.NV.getClickCreativeListener());
                    PAGMediaView pAGMediaViewDmF = EO.this.tV.DmF();
                    if (pAGMediaViewDmF == null) {
                        pAGMediaViewDmF = new PAGMediaView(EO.this.lEW);
                    }
                    EO.this.NV.addView(pAGMediaViewDmF);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(float f, float f2) {
        xF xFVar = this.NV;
        if (xFVar != null && tV.IlO(xFVar.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.NV.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.NV.setLayoutParams(layoutParams);
            return;
        }
        int iMY = BS.MY(this.lEW, f);
        int iMY2 = BS.MY(this.lEW, f2);
        ViewGroup.LayoutParams layoutParams2 = this.NV.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(iMY, iMY2);
        } else {
            layoutParams2.width = iMY;
            layoutParams2.height = iMY2;
        }
        this.NV.setLayoutParams(layoutParams2);
    }

    public xF tV() {
        return this.NV;
    }

    public void IlO(boolean z) {
        this.rp = z;
    }

    public void Cc() {
        xF xFVar = this.NV;
        if (xFVar != null) {
            xFVar.bWL();
        }
    }
}
