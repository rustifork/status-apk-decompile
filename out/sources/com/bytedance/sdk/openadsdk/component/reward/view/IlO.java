package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.bWL;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends com.bytedance.sdk.openadsdk.core.lEW.IlO {
    private float IlO;
    private int bWL;
    private View cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private View f5381cl;
    private int ea;
    private FrameLayout es;
    private boolean hp;
    private com.bytedance.sdk.openadsdk.core.MY.Cc xF;
    private int zPa;

    @Override // com.bytedance.sdk.openadsdk.core.lEW.IlO
    protected void IlO(View view, int i, bWL bwl) {
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public IlO(Context context, String str) {
        super(context, str);
        this.zPa = 1;
        this.MY = context;
    }

    public void IlO(oeT oet, float f, int i, int i2, int i3) {
        this.IlO = f;
        this.zPa = i;
        this.EO = oet;
        this.vCE = "fullscreen_interstitial_ad";
        this.bWL = i2;
        this.ea = i3;
        IlO(this.DmF);
        MY();
    }

    private void MY() {
        this.Bc = BS.MY(this.MY, this.bWL);
        this.lEW = BS.MY(this.MY, this.ea);
        int i = (int) (this.IlO * 1000.0f);
        if (this.zPa == 1) {
            if (i == 666) {
                Cc();
                return;
            }
            if (i == 1000) {
                EO();
                return;
            }
            if (i == 1500) {
                EV();
                return;
            } else if (i == 1777) {
                hp();
                return;
            } else {
                IlO(0.562f);
                rp();
                return;
            }
        }
        if (i == 562) {
            DmF();
            return;
        }
        if (i == 666) {
            Bc();
            return;
        }
        if (i == 1000) {
            EO();
        } else if (i == 1500) {
            lEW();
        } else {
            IlO(1.777f);
            NV();
        }
    }

    private void EO() {
        com.bytedance.sdk.openadsdk.bWL.IlO ilO = new com.bytedance.sdk.openadsdk.bWL.IlO(this.MY);
        this.f5381cl = ilO;
        MY(ilO);
        tV();
        vCE();
    }

    private void MY(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private void tV() {
        this.es = (FrameLayout) this.f5381cl.findViewById(zPa.Aw);
        ImageView imageView = (ImageView) this.f5381cl.findViewById(zPa.La);
        com.bytedance.sdk.openadsdk.core.widget.zPa zpa = (com.bytedance.sdk.openadsdk.core.widget.zPa) this.f5381cl.findViewById(zPa.OW);
        TextView textView = (TextView) this.f5381cl.findViewById(zPa.eeU);
        TextView textView2 = (TextView) this.f5381cl.findViewById(zPa.tf);
        View viewFindViewById = this.f5381cl.findViewById(520093739);
        if (!TextUtils.isEmpty(this.EO.aa())) {
            textView2.setText(this.EO.aa());
        }
        IlO(this.es, imageView);
        if (this.EO.HTA() != null && !TextUtils.isEmpty(this.EO.HTA().IlO())) {
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.EO.HTA().IlO(), this.EO.HTA().MY(), this.EO.HTA().EO(), zpa, this.EO);
        }
        textView.setText(getTitle());
        EO(this.es);
        EO(imageView);
        EO(zpa);
        EO(textView);
        EO(textView2);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.EO);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.IlO.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.IlO(IlO.this.MY, IlO.this.EO, IlO.this.vCE);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void Cc() {
        com.bytedance.sdk.openadsdk.bWL.EO eo = new com.bytedance.sdk.openadsdk.bWL.EO(this.MY);
        this.f5381cl = eo;
        MY(eo);
        tV();
        vCE();
    }

    private void vCE() {
        TextView textView = (TextView) this.f5381cl.findViewById(zPa.BES);
        if (textView != null) {
            textView.setText(getDescription());
            EO(textView);
        }
    }

    private void Bc() {
        com.bytedance.sdk.openadsdk.bWL.MY my = new com.bytedance.sdk.openadsdk.bWL.MY(this.MY);
        this.f5381cl = my;
        MY(my);
        tV();
        vCE();
    }

    private void lEW() {
        com.bytedance.sdk.openadsdk.bWL.tV tVVar = new com.bytedance.sdk.openadsdk.bWL.tV(this.MY);
        this.f5381cl = tVVar;
        MY(tVVar);
        tV();
    }

    private void DmF() {
        com.bytedance.sdk.openadsdk.bWL.vCE vce = new com.bytedance.sdk.openadsdk.bWL.vCE(this.MY);
        this.f5381cl = vce;
        MY(vce);
        tV();
        vCE();
    }

    private void NV() {
        com.bytedance.sdk.openadsdk.bWL.lEW lew = new com.bytedance.sdk.openadsdk.bWL.lEW(this.MY);
        this.f5381cl = lew;
        MY(lew);
        tV();
    }

    private void EV() {
        View cc = new com.bytedance.sdk.openadsdk.bWL.Cc(this.MY);
        this.f5381cl = cc;
        MY(cc);
        this.es = (FrameLayout) this.f5381cl.findViewById(zPa.Aw);
        ImageView imageView = (ImageView) this.f5381cl.findViewById(zPa.uF);
        TextView textView = (TextView) this.f5381cl.findViewById(zPa.eDn);
        View viewFindViewById = this.f5381cl.findViewById(520093739);
        IlO(this.es, imageView);
        textView.setText(getDescription());
        EO(this.es);
        EO(imageView);
        EO(textView);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.EO);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.IlO.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.IlO(IlO.this.MY, IlO.this.EO, IlO.this.vCE);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void IlO(FrameLayout frameLayout, ImageView imageView) {
        if (this.EO == null) {
            return;
        }
        boolean zCc = oeT.Cc(this.EO);
        if (this.EO.fdM() != null && zCc) {
            BS.IlO((View) imageView, 8);
            BS.IlO((View) frameLayout, 0);
        } else {
            IlO(imageView);
            BS.IlO((View) imageView, 0);
            BS.IlO((View) frameLayout, 8);
        }
    }

    private void IlO(ImageView imageView) {
        List<com.bytedance.sdk.openadsdk.core.model.zPa> listHg;
        com.bytedance.sdk.openadsdk.core.model.zPa zpa;
        if (this.EO == null || (listHg = this.EO.Hg()) == null || listHg.size() <= 0 || (zpa = listHg.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.DmF.tV.IlO(zpa).EO(1).IlO(com.bytedance.sdk.openadsdk.DmF.EO.IlO(this.EO, zpa.IlO(), imageView));
    }

    private void rp() {
        com.bytedance.sdk.openadsdk.bWL.Bc bc = new com.bytedance.sdk.openadsdk.bWL.Bc(this.MY);
        this.f5381cl = bc;
        MY(bc);
        tV();
    }

    private void hp() {
        com.bytedance.sdk.openadsdk.bWL.DmF dmF = new com.bytedance.sdk.openadsdk.bWL.DmF(this.MY);
        this.f5381cl = dmF;
        MY(dmF);
        tV();
        vCE();
    }

    private void EO(View view) {
        if (view == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.MY.MY ilO = this.xF;
        if (ilO == null) {
            ilO = new com.bytedance.sdk.openadsdk.core.MY.IlO(this.MY, this.EO, this.vCE, zLG.IlO(this.vCE));
            ilO.IlO(IlO(this.EO, this.MY));
        }
        view.setOnTouchListener(ilO);
        view.setOnClickListener(ilO);
    }

    private com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE IlO(oeT oet, Context context) {
        if (oet != null && oet.Jz() == 4) {
            return new com.bytedance.sdk.openadsdk.es.IlO.IlO.tV(context, oet, this.vCE);
        }
        return null;
    }

    public void setIsMute(boolean z) {
        this.hp = z;
        View view = this.cL;
        if (view != null && (view instanceof com.bytedance.sdk.openadsdk.core.rp.MY.vCE)) {
            ((com.bytedance.sdk.openadsdk.core.rp.MY.vCE) view).IlO(z, "interactionStyle");
        }
    }

    public FrameLayout getVideoContainer() {
        return this.es;
    }

    public void setDownloadListener(com.bytedance.sdk.openadsdk.core.MY.Cc cc) {
        this.xF = cc;
    }

    private float getHeightDp() {
        return BS.EO(this.MY, BS.EV(this.MY));
    }

    private float getWidthDp() {
        return BS.EO(this.MY, BS.rp(this.MY));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(float f) {
        float fMin;
        float fMax;
        int iMax;
        int i;
        int iMax2;
        float heightDp = getHeightDp();
        float widthDp = getWidthDp();
        if (this.zPa == 2) {
            fMin = Math.max(heightDp, widthDp);
            fMax = Math.min(heightDp, widthDp);
        } else {
            fMin = Math.min(heightDp, widthDp);
            fMax = Math.max(heightDp, widthDp);
        }
        if (this.zPa != 2 && BS.EO((Activity) this.MY)) {
            fMax -= BS.EO(this.MY, BS.IlO());
        }
        int i2 = 20;
        if (this.zPa != 2) {
            if (f == 0.0f || f == 100.0f) {
                i2 = 0;
                iMax2 = 0;
                iMax = 0;
                i = 0;
            } else {
                iMax2 = (int) Math.max((fMax - (((fMin - 20.0f) - 20.0f) / f)) / 2.0f, 0.0f);
                iMax = 20;
                i = 20;
                i2 = iMax2;
            }
        } else if (f != 0.0f && f != 100.0f) {
            iMax = (int) Math.max((fMin - (((fMax - 20.0f) - 20.0f) * f)) / 2.0f, 0.0f);
            i = iMax;
            iMax2 = 20;
        }
        ((Activity) this.MY).getWindow().getDecorView().setPadding(BS.MY(this.MY, iMax), BS.MY(this.MY, i2), BS.MY(this.MY, i), BS.MY(this.MY, iMax2));
    }
}
