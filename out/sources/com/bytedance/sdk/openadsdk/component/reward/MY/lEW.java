package com.bytedance.sdk.openadsdk.component.reward.MY;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class lEW extends MY {
    private String cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.component.reward.view.Cc f5380cl;
    private final int ea;
    private ViewGroup zPa;

    public lEW(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        super(ilO);
        this.cL = "fullscreen_interstitial_ad";
        this.ea = this.MY.uI();
    }

    private void oc() {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout frameLayout = new FrameLayout(this.IlO.BS);
        this.zPa = frameLayout;
        frameLayout.setId(zPa.hjY);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        this.zPa.setLayoutParams(layoutParams2);
        View viewEV = this.IlO.DM.EV();
        if (viewEV != null) {
            layoutParams2.bottomMargin = viewEV.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.Cc cc = new com.bytedance.sdk.openadsdk.component.reward.view.Cc(this.IlO.BS);
        this.f5380cl = cc;
        cc.setId(zPa.tN);
        if (this.IlO.MY.BES() == 1) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -1);
        }
        layoutParams.gravity = 17;
        this.f5380cl.setLayoutParams(layoutParams);
        this.zPa.addView(this.f5380cl);
        vSq();
    }

    private void vSq() {
        if (this.zPa == null) {
            return;
        }
        IlO((View) this.f5380cl);
    }

    private void MY(oeT oet) {
        if (oet == null || this.f5380cl == null) {
            return;
        }
        dY();
        IlO((ImageView) this.f5380cl);
    }

    private void dY() {
        com.bytedance.sdk.openadsdk.core.model.zPa zpa;
        List<com.bytedance.sdk.openadsdk.core.model.zPa> listHg = this.MY.Hg();
        if (listHg == null || listHg.size() <= 0 || (zpa = listHg.get(0)) == null) {
            return;
        }
        try {
            int iMY = zpa.MY();
            int iEO = zpa.EO();
            if (iMY != 0 && iEO != 0) {
                this.f5380cl.setRatio(iMY / iEO);
                return;
            }
            int i = this.ea;
            if (i == 33) {
                this.f5380cl.setRatio(1.0f);
            } else if (i == 3) {
                this.f5380cl.setRatio(1.91f);
            } else {
                this.f5380cl.setRatio(0.56f);
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAD.RFTI", e.getMessage());
        }
    }

    private void IlO(ImageView imageView) {
        List<com.bytedance.sdk.openadsdk.core.model.zPa> listHg;
        com.bytedance.sdk.openadsdk.core.model.zPa zpa;
        if (this.MY == null || (listHg = this.MY.Hg()) == null || listHg.size() <= 0 || (zpa = listHg.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.DmF.tV.IlO(listHg.get(0)).EO(1).IlO(com.bytedance.sdk.openadsdk.DmF.EO.IlO(this.MY, zpa.IlO(), imageView));
    }

    protected void IlO(View view) {
        com.bytedance.sdk.openadsdk.core.MY.MY ilO;
        if (view == null || this.IlO.BS == null || this.MY == null) {
            return;
        }
        if (this.rp == null) {
            Activity activity = this.IlO.BS;
            oeT oet = this.MY;
            String str = this.cL;
            ilO = new com.bytedance.sdk.openadsdk.core.MY.IlO(activity, oet, str, zLG.IlO(str));
            ilO.IlO(EO(this.MY));
            HashMap map = new HashMap();
            if (OOq.cL(this.MY)) {
                map.put("click_scence", 3);
            } else {
                map.put("click_scence", 1);
            }
            ilO.IlO(map);
        } else {
            ilO = this.rp;
        }
        if (this.IlO.BS != null) {
            ilO.IlO(this.IlO.BS);
        }
        view.setOnTouchListener(ilO);
        view.setOnClickListener(ilO);
    }

    private com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE EO(oeT oet) {
        if (oet.Jz() == 4) {
            return new com.bytedance.sdk.openadsdk.es.IlO.IlO.tV(cl.IlO(), oet, this.cL);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public void IlO(FrameLayout frameLayout) {
        try {
            oc();
            MY(this.MY);
            frameLayout.addView(this.zPa);
        } catch (Exception e) {
            Log.e("TTAD.RFTI", "bindAd: ", e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public void IlO(com.bytedance.sdk.openadsdk.component.reward.view.Bc bc) {
        if (es.MY(this.MY)) {
            tV.IlO(bc, this.MY);
            this.IlO.ts.IlO((long) (this.IlO.vAh.YA() * 1000.0d));
        } else if (es.tV(this.MY) || es.Cc(this.MY)) {
            tV.MY(bc, this.MY);
            this.IlO.ts.IlO((long) (this.IlO.vAh.YA() * 1000.0d));
        } else {
            super.IlO(bc);
        }
    }

    public static boolean IlO(oeT oet) {
        return !oeT.Cc(oet) && oet.La() == 100.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public boolean Cc() {
        return lMM() || OOq.Bc(this.MY);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public boolean vCE() {
        return lMM();
    }

    private boolean lMM() {
        return this.MY != null && this.MY.oc() == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.MY.MY
    public void Bc() {
        if (es.MY(this.MY)) {
            this.vCE.MY(8);
        }
        this.lEW.EO(false);
        this.lEW.tV(false);
        if (this.MY.oc() == 2) {
            this.lEW.IlO(false);
            this.vCE.Cc(8);
            return;
        }
        this.lEW.IlO(this.MY.uF());
        if (this.IlO.qvT) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.IlO;
            int iYA = (int) (this.IlO.vAh.YA() * 1000.0d);
            ilO.DmF = iYA;
            messageObtain.arg1 = iYA;
            this.IlO.HSR.sendMessage(messageObtain);
        }
    }
}
