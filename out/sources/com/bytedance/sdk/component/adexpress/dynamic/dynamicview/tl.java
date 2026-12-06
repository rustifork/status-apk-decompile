package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public class tl extends vCE {
    public tl(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.lEW += 6;
        if (this.rp.zLG()) {
            this.ea = new com.bytedance.sdk.component.adexpress.vCE.IlO(context, this.rp.Bc(), this.rp.Cc(), 1, this.rp.lEW());
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) this.ea).setMaxLines(1);
        } else {
            this.ea = new TextView(context);
            ((TextView) this.ea).setIncludeFontPadding(false);
        }
        this.ea.setTag(Integer.valueOf(getClickArea()));
        addView(this.ea, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        int i;
        double d;
        super.DmF();
        if (TextUtils.isEmpty(getText())) {
            this.ea.setVisibility(4);
            return true;
        }
        if (this.rp.zLG()) {
            EV();
            return true;
        }
        ((TextView) this.ea).setText(this.rp.vCE());
        ((TextView) this.ea).setTextDirection(5);
        this.ea.setTextAlignment(this.rp.lEW());
        ((TextView) this.ea).setTextColor(this.rp.Bc());
        ((TextView) this.ea).setTextSize(this.rp.Cc());
        if (!this.rp.oeT()) {
            ((TextView) this.ea).setMaxLines(1);
            ((TextView) this.ea).setGravity(17);
            ((TextView) this.ea).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int iVAh = this.rp.vAh();
            if (iVAh > 0) {
                ((TextView) this.ea).setLines(iVAh);
                ((TextView) this.ea).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        if (this.hp != null && this.hp.NV() != null) {
            if (com.bytedance.sdk.component.adexpress.tV.MY() && IlO() && (TextUtils.equals(this.hp.NV().MY(), "text_star") || TextUtils.equals(this.hp.NV().MY(), "score-count") || TextUtils.equals(this.hp.NV().MY(), "score-count-type-1") || TextUtils.equals(this.hp.NV().MY(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.hp.NV().MY(), "score-count") || TextUtils.equals(this.hp.NV().MY(), "score-count-type-2")) {
                try {
                    try {
                        i = Integer.parseInt(getText());
                    } catch (Exception unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i = -1;
                }
                if (i < 0) {
                    if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                        setVisibility(8);
                        return true;
                    }
                    this.ea.setVisibility(0);
                }
                if (TextUtils.equals(this.hp.NV().MY(), "score-count-type-2")) {
                    ((TextView) this.ea).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                    ((TextView) this.ea).setGravity(17);
                    return true;
                }
                IlO((TextView) this.ea, i, getContext(), "tt_comment_num");
            } else if (TextUtils.equals(this.hp.NV().MY(), "text_star")) {
                try {
                    d = Double.parseDouble(getText());
                } catch (Exception unused3) {
                    d = -1.0d;
                }
                if (d < 0.0d || d > 5.0d) {
                    if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                        setVisibility(8);
                        return true;
                    }
                    this.ea.setVisibility(0);
                }
                ((TextView) this.ea).setIncludeFontPadding(false);
                ((TextView) this.ea).setText(String.format("%.1f", Double.valueOf(d)));
            } else if (TextUtils.equals("privacy-detail", this.hp.NV().MY())) {
                ((TextView) this.ea).setText("Permission list | Privacy policy");
            } else if (TextUtils.equals(this.hp.NV().MY(), "development-name")) {
                ((TextView) this.ea).setText(com.bytedance.sdk.component.utils.pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_text_privacy_development") + getText());
            } else if (TextUtils.equals(this.hp.NV().MY(), "app-version")) {
                ((TextView) this.ea).setText(com.bytedance.sdk.component.utils.pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.ea).setText(getText());
            }
            this.ea.setTextAlignment(this.rp.lEW());
            ((TextView) this.ea).setGravity(this.rp.DmF());
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                NV();
            }
        }
        return true;
    }

    private boolean IlO() {
        return (this.bWL == null || this.bWL.getRenderRequest() == null || this.bWL.getRenderRequest().NV() == 4) ? false : true;
    }

    private void NV() {
        int iIlO;
        if (TextUtils.equals(this.hp.NV().MY(), "source") || TextUtils.equals(this.hp.NV().MY(), "title") || TextUtils.equals(this.hp.NV().MY(), "text_star")) {
            int[] iArrMY = com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY(this.rp.vCE(), this.rp.Cc(), true);
            int iIlO2 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), this.rp.MY());
            int iIlO3 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), this.rp.EO());
            int iIlO4 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), this.rp.tV());
            int iIlO5 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), this.rp.IlO());
            int iMin = Math.min(iIlO2, iIlO5);
            if (TextUtils.equals(this.hp.NV().MY(), "source") && (iIlO = ((this.lEW - ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), this.rp.Cc()))) - iIlO2) - iIlO5) > 1 && iIlO <= iMin * 2) {
                int i = iIlO / 2;
                this.ea.setPadding(iIlO3, iIlO2 - i, iIlO4, iIlO5 - (iIlO - i));
                return;
            }
            int i2 = (((iArrMY[1] + iIlO2) + iIlO5) - this.lEW) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= iMin * 2) {
                int i3 = i2 / 2;
                this.ea.setPadding(iIlO3, iIlO2 - i3, iIlO4, iIlO5 - (i2 - i3));
            } else if (i2 > iIlO2 + iIlO5) {
                final int i4 = (i2 - iIlO2) - iIlO5;
                this.ea.setPadding(iIlO3, 0, iIlO4, 0);
                if (i4 <= ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), 1.0f)) + 1) {
                    ((TextView) this.ea).setTextSize(this.rp.Cc() - 1.0f);
                } else if (i4 <= (((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.ea).setTextSize(this.rp.Cc() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.tl.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = tl.this.ea.getLayoutParams();
                                layoutParams.height = tl.this.lEW + i4;
                                tl.this.ea.setLayoutParams(layoutParams);
                                tl.this.ea.setTranslationY(-i4);
                                ViewGroup viewGroup = (ViewGroup) tl.this.ea.getParent();
                                viewGroup.setClipChildren(false);
                                ViewGroup viewGroup2 = (ViewGroup) tl.this.ea.getParent().getParent();
                                viewGroup2.setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iIlO2 > iIlO5) {
                this.ea.setPadding(iIlO3, iIlO2 - (i2 - iMin), iIlO4, iIlO5 - iMin);
            } else {
                this.ea.setPadding(iIlO3, iIlO2 - iMin, iIlO4, iIlO5 - (i2 - iMin));
            }
        }
        if (TextUtils.equals(this.hp.NV().MY(), "fillButton")) {
            this.ea.setTextAlignment(2);
            ((TextView) this.ea).setGravity(17);
        }
    }

    public String getText() {
        String strVCE = this.rp.vCE();
        if (TextUtils.isEmpty(strVCE)) {
            if (!com.bytedance.sdk.component.adexpress.tV.MY() && TextUtils.equals(this.hp.NV().MY(), "text_star")) {
                strVCE = CampaignEx.CLICKMODE_ON;
            }
            if (!com.bytedance.sdk.component.adexpress.tV.MY() && TextUtils.equals(this.hp.NV().MY(), "score-count")) {
                strVCE = "6870";
            }
        }
        return (TextUtils.equals(this.hp.NV().MY(), "title") || TextUtils.equals(this.hp.NV().MY(), "subtitle")) ? strVCE.replace("\n", "") : strVCE;
    }

    public void IlO(TextView textView, int i, Context context, String str) {
        textView.setText("(" + String.format(com.bytedance.sdk.component.utils.pP.IlO(context, str), Integer.valueOf(i)) + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }

    private void EV() {
        if (this.ea instanceof com.bytedance.sdk.component.adexpress.vCE.IlO) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException unused) {
                arrayList.add(text);
            }
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) this.ea).setMaxLines(1);
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) this.ea).setTextColor(this.rp.Bc());
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) this.ea).setTextSize(this.rp.Cc());
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) this.ea).setAnimationText(arrayList);
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) this.ea).setAnimationType(this.rp.ssS());
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) this.ea).setAnimationDuration(this.rp.BS() * 1000);
            ((com.bytedance.sdk.component.adexpress.vCE.IlO) this.ea).IlO();
        }
    }
}
