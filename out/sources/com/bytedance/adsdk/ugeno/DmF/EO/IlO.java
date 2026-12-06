package com.bytedance.adsdk.ugeno.DmF.EO;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.DmF.tV.EO;

/* JADX INFO: loaded from: classes9.dex */
public abstract class IlO extends EO {
    private int La;

    public abstract String Bc(String str);

    public IlO(Context context) {
        super(context);
        this.La = ViewCompat.MEASURED_STATE_MASK;
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.tV.EO, com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        this.IlO = DmF(this.IlO);
        super.MY();
        ((com.bytedance.adsdk.ugeno.DmF.tV.IlO) this.Cc).setColorFilter(this.La);
        ((com.bytedance.adsdk.ugeno.DmF.tV.IlO) this.Cc).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    private String DmF(String str) {
        String strBc = Bc(str);
        if (TextUtils.isEmpty(strBc)) {
            return "";
        }
        return "local://".concat(String.valueOf(strBc));
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.tV.EO, com.bytedance.adsdk.ugeno.MY.EO
    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        str.hashCode();
        if (str.equals("textColor")) {
            this.La = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
        }
    }
}
