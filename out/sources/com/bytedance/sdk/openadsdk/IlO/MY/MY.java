package com.bytedance.sdk.openadsdk.IlO.MY;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.amazon.a.a.o.b.f;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.MY.vCE;
import com.bytedance.sdk.openadsdk.core.zPa;
import com.bytedance.sdk.openadsdk.multipro.MY.IlO;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends lEW implements EO.InterfaceC0204EO, EO.tV, IlO.InterfaceC0299IlO {
    private final com.bytedance.sdk.openadsdk.multipro.MY.IlO DmF;
    private boolean EV;
    private boolean NV;
    private long hp;
    private EO lEW;
    private AdSlot rp;

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void g_() {
    }

    public MY(Context context, oeT oet, int i, AdSlot adSlot) {
        super(context, oet, i, true);
        this.NV = false;
        this.EV = true;
        this.Cc = i;
        this.rp = adSlot;
        this.DmF = new com.bytedance.sdk.openadsdk.multipro.MY.IlO();
        IlO(this.vCE);
        IlO("embeded_ad");
        this.tV.IlO(this);
    }

    public MY(Context context, oeT oet, int i, AdSlot adSlot, IlO ilO, zPa zpa) {
        super(context, oet, i, false);
        this.NV = false;
        this.EV = true;
        this.tV = ilO;
        this.IlO = zpa;
        this.Cc = i;
        this.rp = adSlot;
        this.DmF = new com.bytedance.sdk.openadsdk.multipro.MY.IlO();
        IlO(this.vCE);
        IlO("embeded_ad");
        ilO.IlO(this);
    }

    public View Cc() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce;
        if (this.MY != null && this.EO != null) {
            if (oeT.Cc(this.MY)) {
                try {
                    vce = new com.bytedance.sdk.openadsdk.core.rp.MY.vCE(this.EO, this.MY, this.IlO.IlO());
                    if (this.MY != null && this.MY.xJ()) {
                        com.bytedance.sdk.openadsdk.core.EV.vCE vceIlO = vce.IlO((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        if (this.tV != null) {
                            this.tV.IlO(vceIlO);
                        }
                    }
                    this.IlO.IlO(vce.getNativeVideoController());
                    if (this.tV != null) {
                        this.tV.IlO(vce);
                    }
                    vce.setVideoAdClickListenerTTNativeAd(this);
                    vce.setAdCreativeClickListener(new vCE.IlO() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.MY.1
                        @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE.IlO
                        public void IlO(View view, int i) {
                            if (MY.this.IlO != null) {
                                MY.this.IlO.IlO(view, i);
                            }
                        }
                    });
                    vce.setControllerStatusCallBack(new vCE.MY() { // from class: com.bytedance.sdk.openadsdk.IlO.MY.MY.2
                        @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE.MY
                        public void IlO(boolean z, long j, long j2, long j3, boolean z2) {
                            MY.this.DmF.IlO = z;
                            MY.this.DmF.Cc = j;
                            MY.this.DmF.vCE = j2;
                            MY.this.DmF.Bc = j3;
                            MY.this.DmF.tV = z2;
                        }
                    });
                    vce.setVideoAdLoadListener(this);
                    vce.setVideoAdInteractionListener(this);
                    if (5 == this.Cc) {
                        vce.setIsAutoPlay(this.NV ? this.rp.isAutoPlay() : this.EV);
                    } else {
                        vce.setIsAutoPlay(this.EV);
                    }
                    vce.IlO(cl.tV().MY(String.valueOf(this.vCE)), "feedGetAdView");
                } catch (Exception e) {
                    ApmHelper.reportCustomError("", "getAdView null", e);
                    vce = null;
                }
                if (!oeT.Cc(this.MY) && vce != null && vce.IlO(0L, true, false)) {
                    return vce;
                }
                ApmHelper.reportCustomError(this.MY.uI() + f.f4369a + vce, "getAdView null", new RuntimeException());
            } else {
                vce = null;
                if (!oeT.Cc(this.MY)) {
                }
                ApmHelper.reportCustomError(this.MY.uI() + f.f4369a + vce, "getAdView null", new RuntimeException());
            }
        }
        return null;
    }

    private void IlO(int i) {
        int iMY = cl.tV().MY(i);
        int iEO = xF.EO(cl.IlO());
        if (3 == iMY) {
            this.NV = false;
            this.EV = false;
        } else {
            if (1 == iMY && zLG.tV(iEO)) {
                this.NV = false;
            } else if (2 == iMY) {
                if (zLG.Cc(iEO) || zLG.tV(iEO) || zLG.vCE(iEO)) {
                    this.NV = false;
                }
            } else if (4 == iMY) {
                this.NV = true;
            } else if (5 == iMY && (zLG.tV(iEO) || zLG.vCE(iEO))) {
            }
            this.EV = true;
        }
        if (this.tV != null) {
            this.tV.IlO(this.NV);
        }
    }

    public void IlO(EO eo) {
        this.lEW = eo;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV
    public void IlO(int i, int i2) {
        EO eo = this.lEW;
        if (eo != null) {
            eo.IlO(i, i2);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void e_() {
        EO eo = this.lEW;
        if (eo != null) {
            eo.IlO(this);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void f_() {
        EO eo = this.lEW;
        if (eo != null) {
            eo.MY(this);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void IlO(long j, long j2) {
        this.hp = j;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void h_() {
        EO eo = this.lEW;
        if (eo != null) {
            eo.EO(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.MY.IlO.InterfaceC0299IlO
    public com.bytedance.sdk.openadsdk.multipro.MY.IlO vCE() {
        return this.DmF;
    }

    @Override // com.bytedance.sdk.openadsdk.IlO.MY.lEW
    protected void IlO(String str) {
        super.IlO(str);
    }

    @Override // com.bytedance.sdk.openadsdk.IlO.MY.lEW, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        if (this.tV != null) {
            this.tV.rp();
        }
    }
}
