package com.bytedance.sdk.openadsdk.component.DmF;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.lEW.Cc;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ea;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends EO {
    IlO hp;

    public interface IlO {
        void IlO(View view, int i);
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO
    public com.bytedance.sdk.openadsdk.core.Cc.tV getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO
    public com.bytedance.sdk.openadsdk.core.Cc.lEW getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO
    public ea getScoreBar() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.DmF.EO
    public View getUserInfo() {
        return null;
    }

    public Cc(Context context, oeT oet) {
        super(context);
        IlO(context, oet);
    }

    private void IlO(Context context, oeT oet) {
        com.bytedance.sdk.openadsdk.core.lEW.Cc cc = new com.bytedance.sdk.openadsdk.core.lEW.Cc(context);
        com.bytedance.sdk.openadsdk.core.lEW.tV.IlO().EO(cc);
        cc.IlO(oet, new Cc.MY() { // from class: com.bytedance.sdk.openadsdk.component.DmF.Cc.1
            @Override // com.bytedance.sdk.openadsdk.core.lEW.Cc.MY
            public void IlO(int i, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.lEW.Cc.MY
            public void i_() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.lEW.Cc.MY
            public View IlO() {
                if (Cc.this.lEW != null) {
                    return Cc.this.lEW.getTopDislike();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.core.lEW.Cc.MY
            public View MY() {
                return Cc.this;
            }

            @Override // com.bytedance.sdk.openadsdk.core.lEW.Cc.MY
            public void IlO(View view, int i) {
                if (Cc.this.hp != null) {
                    Cc.this.hp.IlO(view, i);
                }
            }
        }, "open_ad");
        addView(cc, new ViewGroup.LayoutParams(-1, -1));
        cc.xF();
        int iMY = BS.MY(context, 9.0f);
        int iMY2 = BS.MY(context, 10.0f);
        this.tV = PAGLogoView.createPAGLogoViewByMaterial(context, oet);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, BS.MY(context, 14.0f));
        layoutParams.leftMargin = iMY2;
        layoutParams.bottomMargin = iMY2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.tV, layoutParams);
        this.rp = new com.bytedance.sdk.openadsdk.core.widget.EO(context);
        this.rp.setPadding(iMY, 0, iMY, 0);
        this.rp.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(BS.MY(context, 32.0f), BS.MY(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, iMY2, iMY2);
        addView(this.rp, layoutParams2);
        if (this.lEW != null) {
            addView(this.lEW);
        }
    }

    public void setRenderListener(IlO ilO) {
        this.hp = ilO;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.hp = null;
    }
}
