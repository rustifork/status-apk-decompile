package com.bytedance.sdk.openadsdk.core.EO;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.lEW.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.kBB.MY.Cc;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends tV {
    private int DmF;
    private int NV;
    private com.bytedance.sdk.openadsdk.IlO.IlO.MY lEW;

    public EO(Context context, oeT oet, AdSlot adSlot, boolean z) {
        super(context, oet, adSlot, z);
        this.DmF = 1;
        this.NV = -1;
    }

    public void IlO(com.bytedance.sdk.openadsdk.IlO.IlO.MY my) {
        if (this.MY != null) {
            ((es) this.MY).EV();
            this.lEW = my;
            this.NV = 3;
        }
    }

    public void IlO() {
        if (this.MY != null) {
            ((es) this.MY).NV();
            this.NV = 2;
        }
    }

    public void MY() {
        if (this.MY != null) {
            ((es) this.MY).rp();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.EO.tV
    protected void EO() {
        this.MY = new es(this.IlO, this.EO, this.tV, this.vCE, this.Bc) { // from class: com.bytedance.sdk.openadsdk.core.EO.EO.1
            @Override // com.bytedance.sdk.openadsdk.core.lEW.xF
            protected Cc.IlO EO(int i) {
                return EO.this.IlO(super.EO(i));
            }
        };
        com.bytedance.sdk.openadsdk.core.rp.MY.EO videoController = ((es) this.MY).getVideoController();
        if (videoController != null) {
            videoController.tV(this.DmF);
        }
        addView(this.MY, new ViewGroup.LayoutParams(-1, -1));
        if (this.Cc != null) {
            setExpressInteractionListener(this.Cc);
        }
        if (this.MY != null) {
            ((es) this.MY).setVideoAdListener(new com.bytedance.sdk.openadsdk.IlO.MY.EO() { // from class: com.bytedance.sdk.openadsdk.core.EO.EO.2
                @Override // com.bytedance.sdk.openadsdk.IlO.MY.EO
                public void IlO(int i, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.IlO.MY.EO
                public void MY(PAGNativeAd pAGNativeAd) {
                }

                @Override // com.bytedance.sdk.openadsdk.IlO.MY.EO
                public void IlO(PAGNativeAd pAGNativeAd) {
                    if (EO.this.NV != 3) {
                        if (EO.this.NV == 2) {
                            EO.this.IlO();
                        }
                    } else {
                        EO eo = EO.this;
                        eo.IlO(eo.lEW);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.IlO.MY.EO
                public void EO(PAGNativeAd pAGNativeAd) {
                    if (EO.this.lEW != null) {
                        EO.this.lEW.IlO();
                    }
                }
            });
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.MY.IlO getVideoModel() {
        if (this.MY != null) {
            return ((es) this.MY).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.EO.tV
    public void tV() {
        com.bytedance.sdk.openadsdk.core.rp.MY.EO videoController;
        if ((this.MY instanceof es) && (videoController = ((es) this.MY).getVideoController()) != null) {
            this.DmF = videoController.zLG();
        }
        super.tV();
    }
}
