package com.bytedance.sdk.openadsdk.core.EO;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.lEW.cl;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.bWL;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.MY.vCE;
import com.bytedance.sdk.openadsdk.core.widget.EV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class DmF extends com.bytedance.sdk.openadsdk.core.lEW.IlO implements EO.InterfaceC0204EO, EO.tV {
    public boolean IlO;
    private com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE bWL;
    private PAGBannerAdWrapperListener cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private long f5384cl;
    private com.bytedance.sdk.openadsdk.core.rp.MY.vCE ea;
    private xF hp;
    private String zPa;

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV
    public void IlO(int i, int i2) {
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void e_() {
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void f_() {
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void g_() {
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void h_() {
    }

    public DmF(Context context) {
        super(context);
        this.IlO = true;
        this.MY = context;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.IlO
    protected void IlO(View view, int i, bWL bwl) {
        xF xFVar = this.hp;
        if (xFVar != null) {
            xFVar.IlO(view, i, bwl);
            com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.ea;
            if (vce == null || !(vce.getNativeVideoController() instanceof com.bytedance.sdk.openadsdk.core.rp.MY.EO)) {
                return;
            }
            this.ea.getNativeVideoController().mmj();
        }
    }

    public void setClosedListenerKey(String str) {
        this.zPa = str;
    }

    public void IlO(oeT oet, xF xFVar, com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce) {
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.EO = oet;
        this.hp = xFVar;
        this.bWL = vce;
        this.vCE = "banner_ad";
        this.hp.addView(this, new ViewGroup.LayoutParams(-2, -2));
        Cc();
    }

    private void Cc() {
        cl clVarIlO = MY.IlO(this.hp.getExpectExpressWidth(), this.hp.getExpectExpressHeight());
        if (this.hp.getExpectExpressWidth() > 0 && this.hp.getExpectExpressHeight() > 0) {
            this.Bc = BS.MY(this.MY, this.hp.getExpectExpressWidth());
            this.lEW = BS.MY(this.MY, this.hp.getExpectExpressHeight());
        } else {
            this.Bc = BS.EO(this.MY);
            this.lEW = Float.valueOf(this.Bc / clVarIlO.MY).intValue();
        }
        if (this.Bc > 0 && this.Bc > BS.EO(this.MY)) {
            this.Bc = BS.EO(this.MY);
            this.lEW = Float.valueOf(this.lEW * (BS.EO(this.MY) / this.Bc)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.Bc, this.lEW);
        }
        layoutParams.width = this.Bc;
        layoutParams.height = this.lEW;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        IlO(clVarIlO);
    }

    private void IlO(cl clVar) {
        if (this.EO != null) {
            int iUI = this.EO.uI();
            IlO ilOMY = MY(clVar);
            if (ilOMY == null || ilOMY.IlO == null) {
                return;
            }
            addView(ilOMY.IlO);
            com.bytedance.sdk.openadsdk.core.Cc.tV tVVar = ilOMY.EO;
            PAGLogoView pAGLogoView = ilOMY.tV;
            com.bytedance.sdk.openadsdk.core.Cc.tV tVVar2 = ilOMY.Cc;
            if (tVVar2 != null && this.EO.bWL()) {
                BS.IlO((View) tVVar2, 0);
                com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO((int) BS.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), 11.0f, true), tVVar2, this.EO);
            }
            com.bytedance.sdk.openadsdk.core.rp.MY.vCE videoView = getVideoView();
            if (videoView instanceof com.bytedance.sdk.openadsdk.core.rp.MY.vCE) {
                this.ea = videoView;
                videoView.setVideoAdLoadListener(this);
                this.ea.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(tVVar, FriendlyObstructionPurpose.CLOSE_AD));
                arrayList.add(new Pair(pAGLogoView, FriendlyObstructionPurpose.OTHER));
                arrayList.add(new Pair(tVVar2, FriendlyObstructionPurpose.OTHER));
                this.ea.IlO(arrayList);
                this.ea.setAdCreativeClickListener(new vCE.IlO() { // from class: com.bytedance.sdk.openadsdk.core.EO.DmF.1
                    @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE.IlO
                    public void IlO(View view, int i) {
                        if (DmF.this.cL != null) {
                            DmF.this.cL.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.EO.DmF.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        TTWebsiteActivity.IlO(DmF.this.MY, DmF.this.EO, DmF.this.vCE);
                    }
                });
            }
            if (tVVar != null) {
                tVVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.EO.DmF.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        DmF.this.IlO();
                    }
                });
                xF xFVar = this.hp;
                if (xFVar != null) {
                    if (xFVar.getClickListener() != null) {
                        this.hp.getClickListener().MY(tVVar);
                    }
                    if (this.hp.getClickCreativeListener() != null) {
                        this.hp.getClickCreativeListener().MY(tVVar);
                    }
                }
            }
            EV ev = ilOMY.MY;
            if (this.EO != null && this.EO.QfH() != null && ev != null) {
                int iRp = this.EO.QfH().rp();
                float fHp = this.EO.QfH().hp();
                if (iRp > 0 && fHp > 0.0f) {
                    ev.setRatio(iRp / fHp);
                } else if (iUI == 15) {
                    ev.setRatio(0.5625f);
                } else if (iUI == 5) {
                    ev.setRatio(1.7777778f);
                } else {
                    ev.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && ev != null) {
                ev.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            IlO((View) videoView, true);
            IlO((View) this, true);
            IlO(ev);
        }
    }

    private IlO MY(cl clVar) {
        IlO ilO = new IlO();
        ilO.IlO = new FrameLayout(this.MY);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        ilO.IlO.setLayoutParams(layoutParams);
        ilO.MY = new EV(this.MY);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        ilO.MY.setLayoutParams(layoutParams2);
        ilO.IlO.addView(ilO.MY);
        int iMY = BS.MY(this.MY, 5.0f);
        if (clVar != null && clVar.IlO == 1) {
            ilO.EO = com.bytedance.sdk.openadsdk.core.widget.vCE.IlO(getContext());
        } else {
            ilO.EO = com.bytedance.sdk.openadsdk.core.widget.vCE.MY(getContext());
        }
        ilO.EO.setId(520093697);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = GravityCompat.END;
        layoutParams3.setMargins(iMY, iMY, iMY, iMY);
        ilO.EO.setLayoutParams(layoutParams3);
        ilO.IlO.addView(ilO.EO);
        ilO.tV = PAGLogoView.createPAGLogoViewByMaterial(this.MY, this.EO);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388691;
        layoutParams4.setMargins(iMY, iMY, iMY, iMY);
        ilO.tV.setLayoutParams(layoutParams4);
        ilO.IlO.addView(ilO.tV);
        ilO.Cc = new com.bytedance.sdk.openadsdk.core.Cc.tV(this.MY);
        int iMY2 = BS.MY(this.MY, 11.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iMY2, iMY2);
        layoutParams5.gravity = 8388693;
        layoutParams5.rightMargin = iMY;
        layoutParams5.bottomMargin = iMY;
        ilO.Cc.setVisibility(8);
        ilO.Cc.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ilO.Cc.setLayoutParams(layoutParams5);
        ilO.IlO.addView(ilO.Cc);
        return ilO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.IlO
    public void IlO() {
        if (this.Cc != null) {
            this.Cc.show();
        } else if (this.tV != null) {
            this.tV.IlO();
        } else {
            TTDelegateActivity.IlO(this.EO, this.zPa);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.InterfaceC0204EO
    public void IlO(long j, long j2) {
        this.f5384cl = j;
    }

    public long getVideoProgress() {
        return this.f5384cl;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.cL = pAGBannerAdWrapperListener;
    }

    private static class IlO {
        public com.bytedance.sdk.openadsdk.core.Cc.tV Cc;
        public com.bytedance.sdk.openadsdk.core.Cc.tV EO;
        public FrameLayout IlO;
        public EV MY;
        public PAGLogoView tV;

        private IlO() {
        }
    }
}
